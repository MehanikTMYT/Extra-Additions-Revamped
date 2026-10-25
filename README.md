# Extra Additions Revamped — Minecraft 26.1.2 / NeoForge port

Fleet port of **Extra Additions Revamped** 0.6.0 (Modrinth, MIT — KerbalMissile /
DualFusion studios) to Minecraft **26.1.2**, NeoForge **26.1.2.81+**, Java **25**.

- Base branch: `port/26.1` (upstream base is the 0.6.0 distribution; no public VCS upstream).
- Mod id: `extra_additions_revamped` (unchanged, recipe/data namespace preserved).
- Version scheme: `0.6.0-port<N>`.
- Build: ModDevGradle 2.0.147 / Gradle 9.2.1 / NeoForge 26.1.2.122 build dep.

## Contents

Six items (Iron Rod, Stone Stick, Diamond Nugget, Copper Hammer, Amethyst Hammer,
Flattened Rotten Flesh), one creative tab, 31 recipes (upstream 32 minus the
`create:mixing` one — skipped until the official Create port ships), plus tags,
en/ru localizations, item-model definitions and the original textures.

Optional MineColonies compatibility (rack recipe) is data-level only and gated by
`neoforge:registered` conditions — no code dependency on MineColonies, Structurize or Create.

## Documentation

- `LICENSE_AUDIT.md` — rights chain, asset audit, porting verdict.
- `SOURCE_PROVENANCE.md` — upstream inventory, hashes, extraction method.
- `PORT_NOTES.md` — port engineering notes, parity matrix, deviations.
- `NOTICE` — attribution text shipped with the artifact.
- `CHANGELOG.md` — port history.

## Multi-agent etiquette

- Do not push to Modrinth/CurseForge/GitLab — this is an internal fleet port.
- Never install the distributed upstream JAR (0.6.0) alongside this port: same mod id,
  NeoForge refuses duplicate ids.
