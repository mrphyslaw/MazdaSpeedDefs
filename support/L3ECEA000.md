# Gen2 definition support notes

This experimental definition supports the stock calibration layout identified by its filename. The reference vehicle's identifier indicates model year 2012. Its sales market has not been independently established.

Use the supplied launcher with RomRaider. Update the definition and checksum module together.

## Map coverage

The definition includes 336 distinct tuning entries and 156 diagnostic reporting controls. Idle includes four spark curves by coolant temperature and two multipliers by RPM. Load Targeting includes an enrichment multiplier and a transient load reduction weight. Injector Fuel Quantity Scale is under Fueling / Injector Characterization and also affects the injector capacity load limit. These additions retain the factory axes and storage widths. Native code references, lookup arguments, table dimensions and axes were checked against the matching image. The tuning categories, units and help follow the existing definitions.

The primary wideband and rear O2 fuel-feedback curves are listed separately under Fueling. Injection characterization, fuel pressure, load, wastegate, throttle, ignition, VVT, idle and protection controls retain their existing category names.

## Checksum behavior

The checksum module validates the software identifier, image size, native checksum routine and validity markers. Saving an edited image automatically corrects the native application sum through the existing big-endian word at `0x3FFC0`.

The sum covers `0x4000` through `0x1BFFF` and `0x20000` through `0xBFFFF`, with a required result of `0x5AA55AA5`. Calibration data at `0xC0000` through `0xFFFFD` lies outside that sum. An ordinary calibration edit leaves the correction word unchanged. The final validity marker remains protected.

MAP sensor coefficients under Sensor Calibration include constants in the application region. Applying these edits requires writing the affected application areas and the area containing the correction word. A calibration-only write cannot apply those edits.

The original checksum instructions were exercised with the reference image, a calibration edit, an uncorrected application edit and a corrected application edit. RomRaider save checks cover no-edit saves, covered-region edits, table and switch edits, disk save/reopen, repeated saves and restoration.

Transfer verification and diagnostic CVN calculation are separate. No additional stored calibration checksum rule is established. Vehicle operation and flashing have not been tested with this definition.

## Diagnostic reporting controls

Each included DTC offers Disabled, Internal Reporting, OBD Reporting with MIL Suppressed, and OBD Reporting with MIL Permitted. Fault detection, failsafe behavior and readiness remain subject to their native logic. These controls do not force readiness complete.

P1260 and U3000 have runtime-controlled reporting levels and have no editable ROM reporting level.
