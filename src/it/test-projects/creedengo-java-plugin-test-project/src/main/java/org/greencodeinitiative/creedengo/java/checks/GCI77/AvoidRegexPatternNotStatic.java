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

public class AvoidRegexPatternNotStatic {

    private static final String REGEX_CONSTANT = "foo";

    public boolean constantRegex() {
        final Pattern pattern = Pattern.compile("foo"); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        final Pattern pattern2 = Pattern.compile("foo" + "bar"); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        final Pattern pattern3 = Pattern.compile("foo" + "bar" + "baz"); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        final Pattern pattern4 = Pattern.compile(REGEX_CONSTANT); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        final Pattern pattern5 = Pattern.compile(REGEX_CONSTANT + "bar"); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        final Pattern pattern6 = Pattern.compile("foo" + 1); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        final Pattern pattern7 = Pattern.compile(("foo")); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        // Noncompliant@+1 {{Avoid using Pattern.compile() in a non-static context.}}
        final Pattern pattern8 = Pattern.compile("""
                foo""");
        return pattern.matcher("foo").find()
            && pattern2.matcher("foo").find()
            && pattern3.matcher("foo").find()
            && pattern4.matcher("foo").find()
            && pattern5.matcher("foo").find()
            && pattern6.matcher("foo").find()
            && pattern7.matcher("foo").find()
            && pattern8.matcher("foo").find();
    }

    public boolean constantRegexWithFlags() {
        final Pattern pattern = Pattern.compile("foo", Pattern.CASE_INSENSITIVE); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        return pattern.matcher("foo").find();
    }

    public boolean constantRegexNestedInAnotherCall() {
        return Pattern.compile("foo").matcher("bar").find(); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
    }

    public boolean constantRegexNestedInAReportedCall() {
        // Both calls are reported : the subtree of a reported call is walked as well.
        final Pattern pattern = Pattern.compile("foo", // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
                Pattern.compile("bar").flags()); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        return pattern.matcher("foo").find();
    }

    public boolean constantRegexFromFinalLocalVariable() {
        final String regex = "foo";
        final String regex2 = "foo" + "bar";
        final String regex3 = REGEX_CONSTANT + "bar";
        final Pattern pattern = Pattern.compile(regex); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        final Pattern pattern2 = Pattern.compile(regex2); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        final Pattern pattern3 = Pattern.compile(regex3); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        final Pattern pattern4 = Pattern.compile(regex, Pattern.CASE_INSENSITIVE); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        final Pattern pattern5 = Pattern.compile((regex)); // Noncompliant {{Avoid using Pattern.compile() in a non-static context.}}
        return pattern.matcher("foo").find()
            && pattern2.matcher("foo").find()
            && pattern3.matcher("foo").find()
            && pattern4.matcher("foo").find()
            && pattern5.matcher("foo").find();
    }
}
