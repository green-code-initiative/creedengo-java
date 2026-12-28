# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

### Changed

- upgrade internal librairies versions
- fix vulnerability issues

### Deleted

## [2.4.0] - 2026-12-27

### Changed

- [#234](https://github.com/green-code-initiative/creedengo-java/pull/234) Fix Maven CI compatibility with Maven 3.10 by using the pinned wrapper for builds and dependency submission, isolating integration-test Maven roots and the Failsafe classpath.
- compatibility updates for SonarQube up to 26.11.0
- upgrade internal librairies versions
- [#194](https://github.com/green-code-initiative/creedengo-java/pull/194) add container manager detection for tools
- [#186](https://github.com/green-code-initiative/creedengo-java/pull/186) Use correct path for PGDATA variable in docker-compose
- [#125](https://github.com/green-code-initiative/creedengo-java/issues/125) GCI82 : fix false positive on catch parameters (extracted from #194)
- [#125](https://github.com/green-code-initiative/creedengo-java/issues/125) GCI82 : fix false positive on arrays created by their size (extracted from #194)
- [#125](https://github.com/green-code-initiative/creedengo-java/issues/125) GCI82 : fix false positive on variables initialized from a field (extracted from #194)
- [#125](https://github.com/green-code-initiative/creedengo-java/issues/125) GCI82 : add non-regression tests on enums (extracted from #194)
- [#197](https://github.com/green-code-initiative/creedengo-java/issues/197) GCI67 : deletion of deprecated java rule (IncrementCheck)
- [#3](https://github.com/green-code-initiative/creedengo-java/issues/3) GCI77 - reduce false positives: only flag `Pattern.compile()` when SonarJava recognizes the regex as a constant, so runtime regexes built from parameters or method calls are no longer flagged
- [#3](https://github.com/green-code-initiative/creedengo-java/issues/3) GCI77 - reduce false negatives: `Pattern.compile()` is flagged again when the regex is a `final` local variable initialized with a compile-time constant, such a variable being a constant variable in the JLS sense and the pattern remaining extractable into a `static final Pattern`
- [#3](https://github.com/green-code-initiative/creedengo-java/issues/3) GCI77 - reduce false negatives: a `Pattern.compile()` nested inside another reported `Pattern.compile()` is now reported too, the subtree of a reported call being walked instead of skipped
- [#3](https://github.com/green-code-initiative/creedengo-java/issues/3) GCI77 - add non-regression tests on the two-argument `Pattern.compile(String, int)` overload and on a `Pattern.compile()` nested in another call

## [2.3.0] - 2026-09-23

### Changed

- compatibility updates for SonarQube up to 26.7.0
- update default CI JDK from 17 to 21
- upgrade internal librairies versions
- fix vulnerability issues in dependencies (upgrade some libraries versions)
- add CI check for JDK17 and JDK21
- [#198](https://github.com/green-code-initiative/creedengo-java/pull/198) GCI82 : fix rule to handle record types and adjust test cases
- [#199](https://github.com/green-code-initiative/creedengo-java/pull/199) GCI82 : fix rule to handle Lombok generated setters (`@Setter`, `@Data`, `@Setter(AccessLevel.NONE)`), including fully qualified annotations used without any `lombok` import
- [#200](https://github.com/green-code-initiative/creedengo-java/pull/200) GCI82 : fix rule to accept instanceof pattern
- [#201](https://github.com/green-code-initiative/creedengo-java/pull/201) GCI82 : fix rule on abstract methods
- [#193](https://github.com/green-code-initiative/creedengo-java/pull/193) GCI27 - reduce false positives for System.arraycopy suggestions inside conditional and try/catch blocks

## [2.2.0] - 2026-06-16

### Changed

- [#119](https://github.com/green-code-initiative/creedengo-java/issues/119) GCI94 - reduce false positives: rule no longer flags `orElse()` when argument is a constant, literal, static field or null; detection extended to Optional variables (semantic type check) and to computed arguments nested inside concatenation, ternary or object instantiation
- [#69](https://github.com/green-code-initiative/creedengo-java/issues/69) correction of NullPointer in GCI79 rule + technical refactoring of GCI79
- update integration tests system to use the new component "creedengo-integration-test"
- compatibility updates for SonarQube up to 26.6.0
- upgrade internal libraries versions - non retro-compatibility upgrades
- refacto to have all the test files in the same place (for UT and IT), to avoid maintaining 2 test directories
- refacto all test files to add sub-directories for each rule, to be more clear and to be able to add more tests for each rule in the future
- fix integration test system run + fix TI GCI82
- upgrade delivery process to be dynamic

## [2.1.2] - 2026-01-11

### Changed

- [#103](https://github.com/green-code-initiative/creedengo-java/pull/103) GCI69 Java : calls to hasMoreElements() and nextElement() methods from java.util.Enumeration interface aren't flagged anymore when called in a for loop
- [#110](https://github.com/green-code-initiative/creedengo-java/pull/110) GCI82 - remove false positives with reassignment using this and with passing a variable to a function it can be reassigned in
- compatibility updates for SonarQube 25.12.0
- upgrade libraries versions
- correction of technical problem with Integration tests (because of Maven format in technical answer to "sonar-orchestrator-junit5" library)
- upgrade JDK from 11 to 17
- [#4](https://github.com/green-code-initiative/creedengo-java/issues/4) Improvement: "++i" statement is not so bad

## [2.1.1] - 2025-03-13

### Changed

- compatibility updates for SonarQube 25.1.0, 25.2.0 and 25.3.0 compatibility
- upgrade creedengo-rules-specifications lib to 2.2.2

## [2.1.0] - 2025-01-07

### Added

- [#88](https://github.com/green-code-initiative/creedengo-java/pull/88) Add new Java rule GCI94 - Use orElseGet instead of orElse
- [#89](https://github.com/green-code-initiative/creedengo-java/pull/89) Add new Java rule GCI82 - Make non reassigned variables constants

### Changed

- upgrade some libraries versions
- improve Integration Tests system to be more flexible (add new IT for each rule)
- [#21](https://github.com/green-code-initiative/creedengo-java/issues/21) Improvement: some method calls are legitimate in a for loop expression
- check compatibility with SonarQube 10.7.0 and 24.12.0
- upgrade actions/upload-artifact and actions/download-artifact from v3 to v4)

## [2.0.0] - 2024-12-18

### Added

- [#59](https://github.com/green-code-initiative/creedengo-java/pull/59) Add builtin profile `ecoCode way` to aggregate all implemented ecoCode rules by this plugin
- [#53](https://github.com/green-code-initiative/creedengo-java/issues/53) Improve integration tests
- Rename rules ECXXX to the new Green Code Initiative naming convention GCIXXX
- migration from ecocode to creedengo - all over the code

### Changed

- [#49](https://github.com/green-code-initiative/creedengo-java/pull/49) Add test to ensure all Rules are registered
- [#336](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/336) [Adds Maven Wrapper](https://github.com/green-code-initiative/creedengo-java/pull/67)

## [1.6.2] - 2024-07-21

### Changed

- [#60](https://github.com/green-code-initiative/creedengo-java/issues/60) Check + update for SonarQube 10.6.0 compatibility
- refactoring docker system
- upgrade ecocode-rules-specifications to 1.6.2

## [1.6.1] - 2024-05-15

### Changed

- [#15](https://github.com/green-code-initiative/creedengo-java/issues/15) correction NullPointer in EC2 rule
- check Sonarqube 10.5.1 compatibility + update docker files and README.md

## [1.6.0] - 2024-02-02

### Added

- [#12](https://github.com/green-code-initiative/creedengo-java/issues/12) Add support for SonarQube 10.4 "DownloadOnlyWhenRequired" feature

### Deleted

- [#6](https://github.com/green-code-initiative/creedengo-java/pull/6) Delete deprecated java rules EC4, EC53, EC63 and EC75

## [1.5.2] - 2024-01-23

### Changed

- [#9](https://github.com/green-code-initiative/creedengo-java/issues/9) EC2 rule : correction no block statement use case

## [1.5.1] - 2024-01-23

### Changed

- [#7](https://github.com/green-code-initiative/creedengo-java/issues/7) EC2 rule : correction NullPointer with interface

## [1.5.0] - 2024-01-06

### Added

- Java rules moved from `ecoCode` repository to current repository
- Add 10.3 SonarQube compatibility

### Changed

- Update ecocode-rules-specifications to 1.4.6

[unreleased](https://github.com/green-code-initiative/creedengo-java/compare/2.4.0...HEAD)
[2.4.0](https://github.com/green-code-initiative/creedengo-java/compare/2.3.0...2.4.0)
[2.3.0](https://github.com/green-code-initiative/creedengo-java/compare/2.2.0...2.3.0)
[2.2.0](https://github.com/green-code-initiative/creedengo-java/compare/2.1.2...2.2.0)
[2.1.2](https://github.com/green-code-initiative/creedengo-java/compare/2.1.1...2.1.2)
[2.1.1](https://github.com/green-code-initiative/creedengo-java/compare/2.1.0...2.1.1)
[2.1.0](https://github.com/green-code-initiative/creedengo-java/compare/2.0.0...2.1.0)
[2.0.0](https://github.com/green-code-initiative/creedengo-java/compare/1.6.2...2.0.0)
[1.6.2](https://github.com/green-code-initiative/creedengo-java/compare/1.6.1...1.6.2)
[1.6.1](https://github.com/green-code-initiative/creedengo-java/compare/1.6.0...1.6.1)
[1.6.0](https://github.com/green-code-initiative/creedengo-java/compare/1.5.2...1.6.0)
[1.5.2](https://github.com/green-code-initiative/creedengo-java/compare/1.5.1...1.5.2)
[1.5.1](https://github.com/green-code-initiative/creedengo-java/compare/1.5.0...1.5.1)
[1.5.0](https://github.com/green-code-initiative/creedengo-java/releases/tag/1.5.0)
