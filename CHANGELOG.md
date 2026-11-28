# Changelog

## [0.6.0](https://github.com/groundsgg/library-i18n/compare/v0.5.0...v0.6.0) (2026-11-28)


### Features

* share readable language names and player wording rules ([#24](https://github.com/groundsgg/library-i18n/issues/24)) ([c003db1](https://github.com/groundsgg/library-i18n/commit/c003db1d0d30d17e5200a7362ffd137bb896a0a0))

## [0.5.0](https://github.com/groundsgg/library-i18n/compare/v0.4.4...v0.5.0) (2026-11-27)


### Features

* render localized system chat badges ([#22](https://github.com/groundsgg/library-i18n/issues/22)) ([cc2ddc7](https://github.com/groundsgg/library-i18n/commit/cc2ddc77e1179a698c2805575e96998144ac905e))

## [0.4.4](https://github.com/groundsgg/library-i18n/compare/v0.4.3...v0.4.4) (2026-10-17)


### Bug Fixes

* **i18n:** separate context colors from message level colors ([#19](https://github.com/groundsgg/library-i18n/issues/19)) ([69c33f5](https://github.com/groundsgg/library-i18n/commit/69c33f52f4c4d868653993d2f4c529eeef9fd533))

## [0.4.3](https://github.com/groundsgg/library-i18n/compare/v0.4.2...v0.4.3) (2026-10-17)


### Bug Fixes

* **i18n:** share the system layout with named categories ([#18](https://github.com/groundsgg/library-i18n/issues/18)) ([c45ec38](https://github.com/groundsgg/library-i18n/commit/c45ec384e605303df2484f3da623aeb494783b2b))

## [0.4.2](https://github.com/groundsgg/library-i18n/compare/v0.4.1...v0.4.2) (2026-10-15)


### Bug Fixes

* **chat:** separate system context with a vertical bar ([#14](https://github.com/groundsgg/library-i18n/issues/14)) ([c8a36b3](https://github.com/groundsgg/library-i18n/commit/c8a36b36c34c300a3b186e8ea8e4bfbc33488407))

## [0.4.1](https://github.com/groundsgg/library-i18n/compare/v0.4.0...v0.4.1) (2026-10-15)


### Bug Fixes

* **chat:** omit duplicate brand beside the system logo ([#12](https://github.com/groundsgg/library-i18n/issues/12)) ([2eeb98c](https://github.com/groundsgg/library-i18n/commit/2eeb98c49596acdd597065ce03d9ba0e63c7b731))

## [0.4.0](https://github.com/groundsgg/library-i18n/compare/v0.3.0...v0.4.0) (2026-10-14)


### Features

* **i18n:** centralize localized Minecraft chat layouts ([#10](https://github.com/groundsgg/library-i18n/issues/10)) ([bbbfd97](https://github.com/groundsgg/library-i18n/commit/bbbfd973993e4e76698e75c218b21370e4d43ca7))

## [0.3.0](https://github.com/groundsgg/library-i18n/compare/v0.2.0...v0.3.0) (2026-10-14)


### Features

* add BundleCheck and SupportedLocales for in-repo translations ([#8](https://github.com/groundsgg/library-i18n/issues/8)) ([602b1ab](https://github.com/groundsgg/library-i18n/commit/602b1abadb4953c1f4ceb75b415973c4e786db1b))

## [0.2.0](https://github.com/groundsgg/library-i18n/compare/v0.1.1...v0.2.0) (2026-08-02)


### ⚠ BREAKING CHANGES

* `send` prefixes its output. Consumers that already emit conversation lines through a bundle must construct with `prefix = Prefix.NONE` or switch those call sites to `sendUnprefixed`.

### Features

* prefix every system message with [Grounds] ([#6](https://github.com/groundsgg/library-i18n/issues/6)) ([616cfdd](https://github.com/groundsgg/library-i18n/commit/616cfddce33d56d1c811f5703df60d4acfd5daf0))

## [0.1.1](https://github.com/groundsgg/library-i18n/compare/v0.1.0...v0.1.1) (2026-07-30)


### Bug Fixes

* target Java 21 bytecode so plugins can consume it ([#4](https://github.com/groundsgg/library-i18n/issues/4)) ([15f501b](https://github.com/groundsgg/library-i18n/commit/15f501b166f6d2cfb6b3afd41d58577c67f287c5))

## 0.1.0 (2026-07-30)


### ⚠ BREAKING CHANGES

* the reusable crowdin-sync workflow and templates/ are gone. No plugin consumes them yet, so nothing breaks in practice.

### Features

* manage translations in self-hosted Weblate, not Crowdin ([#3](https://github.com/groundsgg/library-i18n/issues/3)) ([2f07de2](https://github.com/groundsgg/library-i18n/commit/2f07de2aaa72610124fafa2a5225927014d84b0a))
* message keys resolved into the player's own language ([9eaabde](https://github.com/groundsgg/library-i18n/commit/9eaabde9a9c28fd627cd01391e21d510a37bc0cd))
