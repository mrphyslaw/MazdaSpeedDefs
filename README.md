# MazdaSpeedDefs

Definition files for Mazda engine control computers, for use with the RomRaider ECU Editor.

These definition files are experimental and provided without warranty.

Definition filenames identify the ECU software they support. ROM files are not included.

## How to use

1. Install [RomRaider](https://github.com/RomRaider/RomRaider/releases).
2. Download or clone this repository. Copy its files into the RomRaider installation folder, beside `RomRaider.jar`. Keep the `checksum` folder intact.
3. Double-click `Open_RomRaider_Mazda.cmd`.
4. Add the definition through RomRaider's ECU Definition Manager.
5. Open your ROM. Save your changes under a new filename.

The launcher uses Java from the RomRaider folder, `JAVA_HOME`, or `PATH`. It prints a message if RomRaider, Java, or a checksum module is missing.

## Shared tables

Each confirmed pair has one editable table. For example, on L33XEH000, the former APP thresholds 2 and 4 both used the same 14 values starting at `0xA718`. Look for **Closed Loop Open Loop APP Thresholds 2 and 4**. The description lists both old names. Changing a value changes it for both names, and one undo restores it.

| Layout | Combined tables |
| --- | --- |
| L33XEH000, L35HEH000, L37JEF000 | APP thresholds 2 and 4, APP thresholds 3 and 5, load limit 2 and open-loop load threshold 3 |
| L3CGEE000, L3ECEA000 | Cold-start/warmup and supplemental enrichment, alternate load multiplier 1 and load multiplier 2 |

The names describe shared storage. Which operating conditions use each value depends on the ECU logic. Independent tables and individual switch bits remain separate.

## Checksum support

Use the supplied launcher so RomRaider can load the included checksum modules. They validate supported ROMs when opened and automatically correct checksums when edited ROMs are saved. No separate checksum repair step is needed. Edits outside a checksum's coverage leave its correction word unchanged. See the [support notes](support) for details.

Automatic correction through RomRaider's normal save path is a [required release check](checksum/tests) for every definition.

Java source is included under `checksum/source`. To rebuild the modules, run `checksum/Build_Checksum.cmd` with a JDK on `PATH`, after placing the repository files in the RomRaider folder.

## License

Released under the [MIT License](LICENSE).
