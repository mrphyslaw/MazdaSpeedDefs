# Changelog

## Unreleased

- Aligned seven nested axis label forms with Latitude Tuner across all 16 definitions. Engine speed, idle speed deviation, mass airflow voltage, air conditioning pressure, and idle-target difference labels now use consistent names and units; lookup values and table scaling are unchanged.
- Added L3M7EH000 for the European Mazda6 MPS with automatic checksum correction on save.
- Added L37GEC000 and L37LED000 definitions for the CX-7 2.3 DISI Turbo, with automatic checksum correction on save.
- Added pedal-requested load compensation for enrichment and a transient load reduction weight by intake temperature and barometric pressure on all 13 definitions.
- Added the shared injector fuel quantity scale in raw counts on all 13 definitions. It also affects the injector capacity load limit.
- Added four idle spark compensation curves by coolant temperature and two RPM multipliers under Idle on both Gen2 definitions.
- Added coolant- and vehicle-speed-indexed fuel storage limit multipliers to the L38K definitions.
- Added verified engine displacement controls to all supported stock layouts.
- Added RPM-indexed accumulated wastegate-correction reset threshold and hysteresis controls to all supported stock layouts.
- Added the verified High BAT/ECT retard RPM multiplier on L3M6EG000 and L3M7EF000.
- Added alternate and priority accelerator-pedal maps on the two Gen2 layouts.

## 0.27 - 2026-12-26

- Added the companion closed-loop lambda target on all eleven earlier definitions. Both fuel targets now appear together under Fueling.
- Added six long-term fuel trim airflow hysteresis settings, the load threshold and its hysteresis under Fueling on every definition. Clarified when each airflow range changes.
- Fixed Closed Loop Load Limit 2 and Closed Loop Open Loop APP Thresholds 2 and 3 on L33XEH000, L35HEH000 and L37JEF000. The two threshold banks were combined in 0.26. Earlier edits affected APP thresholds 4 and 5 and open-loop load threshold 3. Review existing edits to these controls before reusing a calibration.
- Clarified the two shared supplemental enrichment entries on the second-generation Mazdaspeed3. Both keep their combined names.
- Added hot-start enrichment amounts and decrements on every definition, including both banks on the second-generation Mazdaspeed3. These tables replace the corresponding curves at 203 degF coolant and above.
- Added ignition coil dwell by RPM and battery voltage, per-cylinder ignition timing offsets and their factory enable switch under Ignition on every definition.
- Added after-start idle increases and decay rates to the Mazdaspeed3 and CX-7 definitions. Decay is displayed in RPM per second.
- Corrected the Mazda6 fan duty settings from ceilings to minimums. Added the corresponding fan minimums on the earlier Mazdaspeed3 and CX-7, plus the two A/C fan request grids on the second-generation Mazdaspeed3.
- Added the three coolant-switch fan duty curves and their on/off thresholds for L33XEH000, L35HEH000, L37JEF000, L39SED000, L39SEE000, and L39SEF000. Each curve is a four-point percent duty table indexed by engine coolant temperature. The switch turns on at or below its on threshold and off above its off threshold.

## 0.26 - 2026-12-23

- Combined 13 pairs of duplicate maps across five layouts. Each pair now has one table. Its description names both former entries and explains that one edit changes both. Storage, numeric axes, scaling and checksum behavior are unchanged.
- The two Gen 1 Mazdaspeed3 layouts and the CX-7 each have three shared threshold tables. The two Gen 2 Mazdaspeed3 layouts each have two shared enrichment tables. The Mazdaspeed6 files are unchanged.

## 0.25 - 2026-12-23

- Identified linked pedal and load thresholds in L33XEH000 and L35HEH000, and linked enrichment multipliers in L3CGEE000 and L3ECEA000. Each description names the other table that reads and writes the same bytes. Addresses, axes and scaling are unchanged.
- Added the 70, 60, and 40 fan duty ceilings for L38KEG000, L38KEH000, L3M6EG000, L3M7EF000, and L3P4EM000. Each is a percent float. The ECU keeps the lower of the ceiling and the coolant-switch duty curve. The 70 ceiling is used while the A/C-on idle switch and its enabling hold are on. The 60 and 40 ceilings follow two selector bytes these ROMs never write.
- Named the fan duty input as the engine coolant thermistor and the 65 C and 120 C gates as intake-air temperature. The 0-5 V reading is that coolant sensor, not refrigerant pressure.
- Added the fan qualification load and vehicle-speed gates, the three sensor-voltage duty curves, and their on/off switches for L38KEG000, L38KEH000, L3M6EG000, L3M7EF000 and L3P4EM000. Load is absolute load. Speed is stored in km/h and shown in mph. Sensor voltage is the 0-5 V fan input.
- Added the low and high fan coolant qualifications for L38KEG000, L38KEH000, L3M6EG000, L3M7EF000 and L3P4EM000. Each has a Celsius threshold shown in Fahrenheit, a Fahrenheit hysteresis, and a hold that counts down every 400 ms.
- Added the four stock after-start idle RPM decay steps for L38KEG000, L38KEH000, L3M6EG000, L3M7EF000 and L3P4EM000. Each step is removed every 100 ms after the matching increase is captured, shown in RPM per second, and held at zero.
- Added the four stock after-start idle RPM increases for L38KEG000, L38KEH000, L3M6EG000, L3M7EF000 and L3P4EM000. Each curve is the initial adder for one driveline state and one decay step. Coolant breakpoints are 0 to 60 C. The matching decay step is applied every 100 ms.
- Added L3ECEA000 Gen2 support with verified stock-layout maps, diagnostic reporting controls and automatic checksum correction on save.
- Added coolant-based in-gear and neutral idle RPM targets for L37JEF000 and clarified which requested-load limit its original configuration uses.
- Added CX-7 L37JEF000 support with verified stock-layout maps, diagnostic controls and automatic checksum correction on save.
- Added L38KEG000 support with the existing Mazdaspeed6 map coverage and automatic program-checksum correction on save.
- Aligned front wideband fuel feedback names and help across all definitions.
- Added rear O2 feedback gain and response period to the Gen 1 definitions under Fueling.

## 0.24 - 2026-11-10

- Added the primary wideband fuel feedback gain and response period to L3CGEE000. Labeled the existing rear O2 curves separately under Fueling.

## 0.23 - 2026-11-02

- Added experimental L3M6EG000 definition with existing tuner-focused coverage and target-specific diagnostic controls.
- Added automatic program-checksum correction on ordinary RomRaider save, launcher support, and a checksum rebuild target.
- Verified target map locations, geometry, axes, timing and the layout-specific deceleration fuel-cut code patch.

## 0.22 - 2026-10-27

- Made automatic checksum correction on normal RomRaider save a mandatory release requirement. Added an all-definition save audit, independent checksum verification, exact restoration, disk reopen checks, and validation-only negative controls.
- Added six L3CGEE000 MAP scaling controls under Sensor Calibration. The control and diagnostic paths share coefficients; logging has its own set. Named the offset as subtractive and documented the standard OBD pressure limit.
- Added automatic code-checksum correction on save using the existing correction word at 0x3FFC0. Calibration-only edits remain unchanged by that code sum.
- Verified native MAP conversions, checksum sweeps, each independent edit and combined MAP/calibration disk save/reopen with exact original restoration.

## 0.21 - 2026-10-26

- Added experimental L3CGEE000 Gen2 Mazdaspeed3 / Mazda3 MPS definition and dedicated checksum validation support.
- Verified native map geometry, bank selection, units and consumer-specific timing; retained only supported controls and documented reference exclusions in the support notes.
- Added launcher and checksum rebuild support using ordinary RomRaider.
- Passed native instruction checks and RomRaider cell, axis, edit/save/restore, DTC preset and checksum-loading checks. No ROM image is included.

## 0.20 - 2026-10-24

- Added L3P4EM000 support for the 2006 Australian-market Mazda 6 MPS, matching existing factory-definition coverage.
- Verified target map locations, dimensions, axes, timing compatibility and diagnostic configuration controls against the supplied stock dump.
- Added a dedicated checksum module, launcher support and rebuild instructions.
- Passed native lookup, diagnostic and checksum checks plus RomRaider load, edit, save and restore checks.

## 0.19 - 2026-10-21

- Identified the two alternate RPM ceilings as Cold Coolant Rev Limiter - 1 and - 2; documented their temperature hysteresis, priority and countdown qualification.
- Renamed the alternate knock table to Knock Retard Gain - Alternate Strategy and made its factory-strategy bypass explicit.
- Applied the verified names, concise help and related-map ordering to all seven definitions; preserved addresses, units, axes, values and checksum support.

## 0.18 - 2026-10-20

- Removed Disable Fuel Correction Accumulators from all seven definitions.
- Renamed the retained option to Disable Decel Fuel Cut - Code Patch and clarified that it changes ECU code.
- Verified RomRaider loading, both patch states, checksum repair and exact stock restoration.

## 0.17 - 2026-10-20

- Added separate Disable Decel Fuel Cut and Disable Fuel Correction Accumulators controls to all seven definitions under Options.
- Verified the deceleration selector or ramp and accumulator-reset paths independently for each ROM, including all four switch combinations and retained fuel-cut protection paths.
- Checked stock and edited saves in RomRaider with existing checksum support; retained all other maps, units, axes and settings.

## 0.16 - 2026-10-20

- Renamed the accumulator-reset option to Disable Fuel Correction Accumulators in L33XEH, L35HEH and L39SED/SEE/SEF.
- Retained Disable Decel Fuel Cut in L38KEH and L3M7EF, where the native switch controls the deceleration fuel-cut ramp; clarified that other fuel-cut protections remain active.
- Verified each ROM independently; preserved switch addresses, encoded byte states, table data, axes and checksum support.

## 0.15 - 2026-10-19

- Documented verified stock lookup ranges and edge-holding behavior in tuner help.
- Clarified fuel, ignition, load and throttle bank priorities and blending.
- Renamed temperature-retard banks to Normal Mode and Abnormal Mode to match ignition selection.
- Clarified VVT target weighting and state/high-RPM overrides.
- Distinguished additive duty points from percentages of base duty; clarified error-axis signs and selector values.
- Preserved numeric conversions and breakpoints; gave boost-mode selectors integer editing increments.
- Passed native-code and RomRaider display/edit/save/checksum checks; approved for publication.

## 0.14 - 2026-10-19

- Added separate accumulated wastegate duty-correction limits across all seven definitions.
- Clarified the existing combined wastegate correction limits and final duty range.
- Corrected the injector-capacity margin unit label to load; numeric scaling is unchanged.
- Clarified overall requested-load arbitration and the corrected-load input to the three throttle maps.
- Renamed the base overboost pressure threshold to match its verified function.
- Passed native-code and RomRaider load/edit/save/checksum checks; approved for publication.

## 0.13 - 2026-10-19

- Added pressure-target temperature correction and its RPM/load multiplier where supported.
- Added the stock deceleration pressure target and verified its qualification and RPM hysteresis.
- Added three pump base-phase banks, pressure-blending anchors and valve delay/peak/hold timing controls.
- Corrected pressure-feedback scaling and help to additive fuel-demand units.
- Preserved the earlier stock strategy, including voltage-only pump delay and peak-duration curves.
- Pump phase uses native counts and fuel demand uses the ECU lookup index; absolute crank-angle and physical fuel-quantity units remain unconfirmed.
- Passed native-code and RomRaider load/edit/save/checksum checks; approved for publication.

## 0.12 - 2026-10-19

- Confirmed the nominal electrical end-of-injection reference before compression TDC; updated phase units and tuner help.
- Added the injector-capacity load margin and verified its link to common load and boost control.
- Added fuel-pressure controller, cold-limit hold/recovery, pressure-monitor, sensor-fault substitute and target-blending controls.
- Added the separate after-start pressure target where present; preserved each stock selector.
- Corrected the cold pressure-limit temperature label to stored intake-air temperature.
- Passed native-code and RomRaider edit/save/checksum checks; approved after local manual review.

## 0.11 - 2026-10-18

- Added verified stock injection-window limits and coolant/after-start phase corrections across all seven definitions.
- Added warm-mode temperature and hysteresis controls where supported; preserved the earlier ROM strategy.
- Converted verified timers and rates to seconds-based units; documented engine-event timing and RPM dependence.
- Clarified phase selection, blending, pulsewidth interaction and tuner help.
- Passed native-code and RomRaider edit/save/checksum checks; approved after local manual review.
- Injection phase retains ECU degrees; the absolute BTDC/ATDC reference remains unconfirmed.

## 0.10 - 2026-10-18

- Extended stock injection-phase controls to the remaining five definitions.
- Preserved each stock strategy, including the earlier two-map phase calculation.
- Passed target-native code, axis/unit and RomRaider edit/save/checksum checks; approved for publication.
- Injection phase uses ECU degrees; the absolute BTDC/ATDC reference remains unconfirmed.

## 0.9 - 2026-10-18

- Added stock injection-phase maps, temperature correction, blending and fixed-value controls to two definitions.
- Retained existing injector characterization and checksum support.
- Passed native-code and RomRaider edit/save checks, followed by user manual review.
- Injection phase uses ECU degrees; the absolute BTDC/ATDC reference remains unconfirmed.

## 0.8 - 2026-10-18

- Added the L39SED000 first-draft definition and checksum module.
- Updated the portable launcher and build command for all seven definitions.
- Passed native-code and RomRaider validation, followed by user manual review.

Vehicle and flashing validation have not been performed.

## 0.7 - 2026-10-18

- Added the L35HEH000 and L33XEH000 first-draft definitions and checksum modules.
- Updated the portable launcher and build command for all six definitions.
- Passed native-code and RomRaider validation, followed by user manual review.

Vehicle and flashing validation have not been performed.

## 0.6 - 2026-10-18

- Added the L39SEF000 first-draft definition and checksum module.
- Updated the portable launcher and build command for all four definitions.
- Passed native-code and RomRaider validation, followed by user manual review.

Vehicle and flashing validation have not been performed.

## 0.5 - 2026-10-18

- Added the L39SEE000 first-draft definition and checksum module.
- Included the verified minimum-lambda RPM curve and base deceleration-RPM offset.
- Renamed Injector Pulsewidth Floor to Injector Pulsewidth Minimum in all definitions.
- Updated the portable launcher and build command for all three definitions.
- Passed software validation; the initial L39 draft also passed manual RomRaider spot checks.

Vehicle and flashing validation have not been performed.

## 0.4 - 2026-10-18

- Added the L3M7EF000 first-draft definition and checksum module.
- Updated the portable launcher and build command to support both definitions.
- Passed software validation and manual RomRaider map spot checks.

Vehicle and flashing validation have not been performed.

## 0.3 - 2026-10-18

Initial repository publication of the L38KEH000 first draft.

- 243 tuning tables and 592 DTC control tables.
- Injector base pulsewidth and related injector characterization controls.
- Calibration identity and reference SHA-256 for matching a user-supplied ROM.
- RomRaider checksum module with source and build instructions.
- Portable Windows launcher and installation instructions.

The draft has passed software validation against the reference image. Vehicle
and flashing validation have not been performed.
