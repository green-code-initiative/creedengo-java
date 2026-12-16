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
package org.greencodeinitiative.creedengo.java.checks.GCI77;

import org.greencodeinitiative.creedengo.java.checks.AvoidRegexPatternNotStatic;
import org.junit.jupiter.api.Test;
import org.sonar.java.checks.verifier.CheckVerifier;

class AvoidRegexPatternNotStaticTest {

    @Test
    void testHasIssues() {
        CheckVerifier.newVerifier()
                .onFile(System.getProperty("testfiles.path") + "/GCI77/AvoidRegexPatternNotStatic.java")
                .withCheck(new AvoidRegexPatternNotStatic())
                .verifyIssues();
    }

    @Test
    void testHasNoIssues() {
        CheckVerifier.newVerifier()
                .onFiles(
                        System.getProperty("testfiles.path") + "/GCI77/AvoidRegexPatternNotStaticValid1.java",
                        System.getProperty("testfiles.path") + "/GCI77/AvoidRegexPatternNotStaticValid2.java",
                        System.getProperty("testfiles.path") + "/GCI77/AvoidRegexPatternNotStaticValid3.java",
                        System.getProperty("testfiles.path") + "/GCI77/AvoidRegexPatternNotStaticValid4.java"
                )
                .withCheck(new AvoidRegexPatternNotStatic())
                .verifyNoIssues();
    }
}
