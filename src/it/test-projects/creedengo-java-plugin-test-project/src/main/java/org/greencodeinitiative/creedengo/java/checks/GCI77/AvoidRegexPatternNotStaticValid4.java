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

import java.util.regex.Pattern;

public class AvoidRegexPatternNotStaticValid4 {

    private static final String REGEX_CONSTANT = "foo";

    private String buildRegex() {
        return "foo";
    }

    public boolean regexFromParameter(String inputRegex) {
        final Pattern pattern = Pattern.compile("\"key\"\\s*:\\s" + inputRegex + ","); // Compliant : the regex depends on a parameter
        final Pattern pattern2 = Pattern.compile(inputRegex); // Compliant : the regex is a parameter
        final Pattern pattern3 = Pattern.compile(inputRegex, Pattern.CASE_INSENSITIVE); // Compliant : same, with flags
        return pattern.matcher("foo").find() && pattern2.matcher("foo").find() && pattern3.matcher("foo").find();
    }

    public boolean regexFromMethodCall() {
        final Pattern pattern = Pattern.compile(buildRegex()); // Compliant : the regex is computed at runtime
        final Pattern pattern2 = Pattern.compile(REGEX_CONSTANT + buildRegex()); // Compliant : one operand is computed
        return pattern.matcher("foo").find() && pattern2.matcher("foo").find();
    }

    public boolean regexFromTernary(boolean flag) {
        final Pattern pattern = Pattern.compile(flag ? "foo" : "bar"); // Compliant : not a compile-time constant
        return pattern.matcher("foo").find();
    }

    public boolean regexFromReassignedLocalVariable() {
        String regex = "foo";
        regex = regex + "bar";
        final Pattern pattern = Pattern.compile(regex); // Compliant : the local variable is reassigned
        return pattern.matcher("foo").find();
    }

    public boolean regexFromNonConstantFinalLocalVariable(final String inputRegex) {
        final String regex = buildRegex();
        final Pattern pattern = Pattern.compile(regex); // Compliant : the initializer is computed at runtime
        final Pattern pattern2 = Pattern.compile(inputRegex); // Compliant : a final parameter is not a constant variable
        final String regex3;
        regex3 = "foo";
        final Pattern pattern3 = Pattern.compile(regex3); // Compliant : not initialized at its declaration
        String regex4 = "foo";
        final Pattern pattern4 = Pattern.compile(regex4); // Compliant : the local variable is not final
        final Pattern pattern5 = Pattern.compile((inputRegex)); // Compliant : parentheses do not make a parameter constant
        return pattern.matcher("foo").find()
            && pattern2.matcher("foo").find()
            && pattern3.matcher("foo").find()
            && pattern4.matcher("foo").find()
            && pattern5.matcher("foo").find();
    }

    public boolean regexNestedInAnotherCall(String inputRegex) {
        return Pattern.compile(inputRegex, Pattern.compile(inputRegex).flags()).matcher("foo").find(); // Compliant : neither the outer call nor the nested one uses a compile-time constant
    }

    public boolean regexFromTransitiveFinalLocalVariable() {
        final String prefix = "foo";
        final String regex = prefix + "bar";
        // Known limitation : the regex is a compile-time constant, but a final local variable is
        // resolved only when it is the argument itself, not when it appears inside the initializer
        // of another one. Folding such a concatenation by hand is exactly what this check delegates
        // to the semantic API, so the case is knowingly left unreported.
        final Pattern pattern = Pattern.compile(regex); // Compliant : known limitation, the transitive final local variable is not resolved
        return pattern.matcher("foo").find();
    }
}
