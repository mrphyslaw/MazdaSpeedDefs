# MazdaSpeedDefs

Definition files for Mazda engine control computers, for use with the RomRaider ECU Editor.

These definition files are experimental and provided without warranty.

Definition filenames identify the ECU software they support. ROM files are not included.

Nested lookup axes use Latitude Tuner's readable labels. Engine-speed axis labels include rpm where the definition has no separate axis-unit field; parent table names, scaling and lookup values are unchanged.

## How to use

1. Install [RomRaider](https://github.com/RomRaider/RomRaider/releases).
2. Download or clone this repository. Copy its files into the RomRaider installation folder, beside `RomRaider.jar`. Keep the `checksum` folder intact.
3. Double-click `Open_RomRaider_Mazda.cmd`.
4. Add the definition through RomRaider's ECU Definition Manager.
5. Open your ROM. Save your changes under a new filename.

The launcher uses Java from the RomRaider folder, `JAVA_HOME`, or `PATH`. It prints a message if RomRaider, Java, or a checksum module is missing.

## Reviewing edits from older definitions

On L33XEH000, L35HEH000 and L37JEF000, the ECU selects between two sets of fuel transition thresholds. Earlier definitions used the same addresses for both sets. The separate controls are back with corrected addresses.

| Earlier combined control | First set | Second set |
| --- | --- | --- |
| APP thresholds 2 and 4 | APP threshold 2 | APP threshold 4 |
| APP thresholds 3 and 5 | APP threshold 3 | APP threshold 5 |
| Load limit 2 and open-loop load threshold 3 | Closed Loop Load Limit 2 | Open Loop Load Threshold 3 |

Earlier edits went to the second set. Updating the definition leaves the ROM unchanged. Compare both sets against your original backup before reusing an edited ROM.

On L3CGEE000 and L3ECEA000, the two shared enrichment tables still have one editor each. Their descriptions include the earlier names.

## Checksum support

Use the supplied launcher so RomRaider can load the included checksum modules. They validate supported ROMs when opened and automatically correct checksums when edited ROMs are saved. No separate checksum repair step is needed. Edits outside a checksum's coverage leave its correction word unchanged. See the [support notes](support) for details.

Automatic correction through RomRaider's normal save path is a [required release check](checksum/tests) for every definition.

Java source is included under `checksum/source`. To rebuild the modules, run `checksum/Build_Checksum.cmd` with a JDK on `PATH`, after placing the repository files in the RomRaider folder.

## License

Released under the [MIT License](LICENSE).
