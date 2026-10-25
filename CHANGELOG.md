# Changelog

## 0.6.0-port1 (2026-10-25)

- Initial port of Extra Additions Revamped 0.6.0 (Modrinth, MIT) to
  Minecraft 26.1.2 / NeoForge 26.1.2.81+ / Java 25 (ModDevGradle 2.0.147).
- Items: Iron Rod, Stone Stick, Diamond Nugget, Copper Hammer, Amethyst Hammer,
  Flattened Rotten Flesh (same ids, stats and behavior).
- 31 recipes ported onto the 26.1.2 codecs; `create:mixing` recipe skipped
  until the official Create port (upstream file also had an invalid tag).
- MineColonies rack recipe conditioned on `minecolonies:blockminecoloniesrack`
  and `structurize:sceptergold` (both verified in the fleet ports).
- Legacy data-tag namespace `extraadditionsrevamped` normalized to the mod id;
  singular `tags/item` directory layout.
- New: Russian localization (`ru_ru.json`).
- Upstream MCreator networking/tick templates dropped (registered nothing).
