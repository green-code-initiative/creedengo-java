/*
 * creedengo - Java language - Provides rules to reduce the environmental footprint of your Java programs
 * Copyright © 2024 Green Code Initiative (https://green-code-initiative.org/)
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <http://www.gnu.org/licenses/>.
 */
package org.greencodeinitiative.creedengo.java.checks;

import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

import javax.annotation.Nonnull;

import org.sonar.check.Rule;
import org.sonar.plugins.java.api.IssuableSubscriptionVisitor;
import org.sonar.plugins.java.api.semantic.MethodMatchers;
import org.sonar.plugins.java.api.semantic.Symbol;
import org.sonar.plugins.java.api.tree.Arguments;
import org.sonar.plugins.java.api.tree.BaseTreeVisitor;
import org.sonar.plugins.java.api.tree.ExpressionTree;
import org.sonar.plugins.java.api.tree.IdentifierTree;
import org.sonar.plugins.java.api.tree.MethodInvocationTree;
import org.sonar.plugins.java.api.tree.MethodTree;
import org.sonar.plugins.java.api.tree.ParenthesizedTree;
import org.sonar.plugins.java.api.tree.Tree;
import org.sonar.plugins.java.api.tree.VariableTree;
import org.sonarsource.analyzer.commons.annotations.DeprecatedRuleKey;

@Rule(key = "GCI77")
@DeprecatedRuleKey(repositoryKey = "ecocode-java", ruleKey = "EC77")
@DeprecatedRuleKey(repositoryKey = "greencodeinitiative-java", ruleKey = "S77")
public class AvoidRegexPatternNotStatic extends IssuableSubscriptionVisitor {

    public static final String MESSAGE_RULE = "Avoid using Pattern.compile() in a non-static context.";

    private static final MethodMatchers PATTERN_COMPILE = MethodMatchers.create()
            .ofTypes(Pattern.class.getName())
            .names("compile")
            .withAnyParameters()
            .build();

    private final AvoidRegexPatternNotStaticVisitor visitor = new AvoidRegexPatternNotStaticVisitor();

    @Override
    public List<Tree.Kind> nodesToVisit() {
        return Collections.singletonList(Tree.Kind.METHOD);
    }

    @Override
    public void visitNode(@Nonnull Tree tree) {
        if (tree instanceof MethodTree) {
            final MethodTree methodTree = (MethodTree) tree;

            if (!methodTree.is(Tree.Kind.CONSTRUCTOR)) {
                methodTree.accept(visitor);
            }
        }
    }

    private class AvoidRegexPatternNotStaticVisitor extends BaseTreeVisitor {

        @Override
        public void visitMethodInvocation(@Nonnull MethodInvocationTree tree) {
            if (PATTERN_COMPILE.matches(tree) && isConstantRegex(tree.arguments())) {
                reportIssue(tree, MESSAGE_RULE);
            }

            // The subtree is always walked, reported call included: a reported Pattern.compile()
            // can hold another one, typically in its flags argument, and stopping at the outer
            // call would silently drop the inner issue.
            super.visitMethodInvocation(tree);
        }

        /**
         * A regex is worth extracting into a static {@link Pattern} only when it is known at compile
         * time. {@code asConstant} resolves string literals, text blocks, constant fields and any
         * concatenation of those, while returning empty as soon as the regex depends on a parameter,
         * a variable or a method call (see issue #3).
         */
        private boolean isConstantRegex(Arguments arguments) {
            if (arguments.isEmpty()) {
                return false;
            }

            final ExpressionTree regex = arguments.get(0);

            return regex.asConstant(String.class).isPresent() || isConstantLocalVariable(regex);
        }

        /**
         * Covers the single case {@code asConstant} leaves out: a {@code final} local variable
         * initialized with a compile-time constant. Such a variable is a <em>constant variable</em>
         * in the JLS sense, so the pattern can be extracted into a {@code static final} field, but
         * {@code asConstant} only resolves fields and does not look at local variable declarations.
         * <p>
         * The initializer is deliberately evaluated with {@code asConstant} and nothing else: the
         * resolution is applied once, to the argument itself, and is not repeated on the identifiers
         * the initializer may contain. Folding {@code final String b = a + "y";} would mean
         * re-implementing constant expression evaluation by hand, which is exactly what this check
         * delegates to the semantic API. That transitive case is therefore knowingly left unreported.
         */
        private boolean isConstantLocalVariable(ExpressionTree regex) {
            // asConstant sees through parentheses, so this complement has to as well, otherwise
            // Pattern.compile((regex)) would be missed while Pattern.compile(("foo")) is reported.
            final ExpressionTree identifier = skipParentheses(regex);

            if (!identifier.is(Tree.Kind.IDENTIFIER)) {
                return false;
            }

            final Symbol symbol = ((IdentifierTree) identifier).symbol();

            if (!symbol.isVariableSymbol() || !symbol.isLocalVariable() || !symbol.isFinal()) {
                return false;
            }

            // Null when the variable is declared outside the file being analyzed.
            final Tree declaration = symbol.declaration();

            if (!(declaration instanceof VariableTree)) {
                return false;
            }

            // Null for a variable assigned after its declaration, or for a loop or lambda parameter.
            final ExpressionTree initializer = ((VariableTree) declaration).initializer();

            return initializer != null && initializer.asConstant(String.class).isPresent();
        }

        private ExpressionTree skipParentheses(ExpressionTree expression) {
            ExpressionTree unwrapped = expression;

            while (unwrapped.is(Tree.Kind.PARENTHESIZED_EXPRESSION)) {
                unwrapped = ((ParenthesizedTree) unwrapped).expression();
            }

            return unwrapped;
        }

    }
}
