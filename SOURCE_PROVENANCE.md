# Source provenance — Extra Additions Revamped (port/26.1)

Date: 2026-10-25. Author: OpenCode agent (MehanikTMYT fleet, NL build node).

## Upstream project

- Modrinth project: https://modrinth.com/mod/extra-additions-revamped (project id `bd0l1tFG`)
- Title: **Extra Additions Revamped** ("Revamped version of Extra Additions, will add numerous
  recipes and lots of mod compatibility")
- Team (Modrinth `/members`): MrGibbo, GalacticGlitch, flamingman54 — role **DualFusion Owner**;
  KerbalMissile — **Director & Lead Developer**.
- Loaders: Forge/NeoForge; latest version for distribution: **0.6.0** (NeoForge 1.21.1, 2025-10-11).
- Modrinth project body quote: *"Extra Additions Revamped is a better version of Extra Additions,
  I KerbalMissile made Extra Additions and Extra Additions Revamped, but this mod is owned and
  published by DualFusion studios under the MIT license."*

## Public sources: NONE (checked 2026-10-25)

- Modrinth project `source_url`: **null** (no repository declared).
- GitHub search (api.github.com/search/repositories): `extra additions revamped` → 0;
  `ExtraAdditionsRevamped` → 0; `DualFusion minecraft` → 0.
- No GitHub/GitLab links on the Modrinth page or in the shipped JAR metadata.
- CurseForge: the upstream page does not link a CF mirror (only the MineColonies recommendation).

## What the port was built from

The port is a rebuild from the **licensed distributed JARs** (Modrinth CDN, MIT — see
LICENSE_AUDIT.md). Local audit copies with verified hashes were kept and archived.

| Version | File | sha1 (Modrinth-declared, verified) | Size |
|---|---|---|---|
| 0.6.0 (port base) | extra_additions_revamped-0.6.0-neoforge-1.21.1.jar | 2ba0ca502e9110988a790a6b86e555e490c067d6 | 35467 |
| 0.5.1 (reference) | extra_additions_revamped-0.5.1-neoforge-1.21.1.jar | b83abe14dd741ff387aa000b568deb7f6a0cc53d | 33752 |
| 0.4.1 (history) | extra_additions_revamped-0.4.1-forge-1.20.1.jar | 2034cbea7d7a810b93d868860de299b1dce9fe67 | 31172 |

Audit copies archived at `fi:/root/home/exports/extra-additions-audit/jars/` (original Modrinth
download locations recorded above for re-download).

## Extraction & reconstruction method

1. JARs unpacked (sha1 verified against Modrinth `files[].hashes.sha1`).
2. Classes decompiled with **Vineflower 1.11.2** (present in the NL NeoForge toolchain cache):
   `net/mcreator/extraadditionsrevamped/{ExtraAdditionsRevampedMod, init/*, item/*}`.
3. The mod is **MCreator-generated** (package `net.mcreator.extraadditionsrevamped`, credits
   string in mods.toml). Item classes, registry, creative tab, remainder behaviour were manually
   re-expressed idiomatically on Minecraft 26.1.2 / NeoForge 26.1.2.122 (decompiled vanilla
   sources `nl:/root/home/forks/mc-sources-26.1.2`), replacing removed API (`Tier`, `DiggerItem`,
   per-stack remainder overrides) with their modern equivalents.
4. Recipe JSONs: 32 of 33 files of 0.6.0 re-emitted onto the 26.1.2 codecs
   (string ingredients, `#tag` form, `{"id": ...}` results, `cookingtime`).
   `prismarine_recipe_3.json` (`create:mixing`) is intentionally not ported — skipped until the
   official Create port ships (user decision 2026-10-25); it also referenced an invalid
   ingredient tag upstream. See PORT_NOTES.md for the full deviation list.
5. Assets (6 textures, 6 model JSONs, de lang): copied byte-exact from the 0.6.0 JAR where
   applicable; item-model **definitions** (`assets/<ns>/items/*.json`, required since 1.21.4)
   and namespaced model parents (`minecraft:item/generated|handheld`) were added for 26.1.2.
6. Tags: `extraadditionsrevamped:hammer` (upstream legacy namespace, no mod id) renamed to the
   canonical `extra_additions_revamped:hammer`; `minecraft:axes` item tag kept (`tags/item`,
   singular, 26.1.2 layout); hammer repair-tag JSONs added for the new `ToolMaterial.repairItems`.
