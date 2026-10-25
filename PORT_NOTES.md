# PORT_NOTES — Extra Additions Revamped: Minecraft 26.1.2 / NeoForge 26.1.2 port

Port of `extra_additions_revamped` **0.6.0** (Modrinth, MIT, NeoForge 1.21.1, MCreator-generated)
to **Minecraft 26.1.2 / NeoForge 26.1.2.81+ / Java 25**.

Build stack (proven Colonial Compendium family): ModDevGradle 2.0.147, Gradle 9.2.1 wrapper,
Java 25, NeoForge 26.1.2.122 build dep. Artifacts: `extra-additions-revamped-26.1.2-0.6.0-port1.jar`.

## Upstream content inventory (0.6.0) and port parity

Items (6, same ids/order; creative tab `extra_additions_revamped:extra_additions_revamped`,
icon amethyst hammer):

| Item | Upstream behavior | Port |
|---|---|---|
| iron_rod | plain item, stack 64 | identical (flattened to plain `Item`) |
| diamond_nugget | plain item, stack 64 | identical |
| stone_stick | plain item, stack 64 | identical |
| flattened_rotten_flesh | edible: nutrition **-4**, saturationModifier **-0.3**, stack 64 | identical numbers; on 26.1.2 `FoodProperties` stores the final saturation → `new FoodProperties(-4, 2.4F, false)` = `saturationByModifier(-4,-0.3)=2.4` (runtime-identical) |
| copper_hammer | axe-class tool: 200 uses, speed 4.0, dmg +3.0/0.0 bonus, atk speed 1.0, wrong-for-iron tier, enchantability 2, crafting remainder (+1 damage, gone at max) | identical numbers via `ToolMaterial` + vanilla `AxeItem`; dynamic remainder via NeoForge `getCraftingRemainder(ItemInstance)` override (see deviation D3) |
| amethyst_hammer | same with 1000 uses, wrong-for-diamond tier | identical |

Recipes: **31 files** ported of 32 upstream JSONs (= upstream minus `prismarine_recipe_3.json`,
skipped — see deviations). Ids, shapes, counts, cooking times, experience and category preserved
verbatim; ingredients/result format modernized to the 26.1.2 codecs:
`{"item":"x"}`→`"x"`, `{"tag":"t"}`→`"#t"`, results `{"id":..., "count":N}` (same as upstream).
`cookingtime` lowercase already matched. `category:"misc"` kept (optional field, default MISC).

Upstream tags: `#extraadditionsrevamped:hammer` (legacy namespace, `tags/item`+`tags/items`
MCreator doubling) → canonicalized to `extra_additions_revamped:hammer` in `tags/item/hammer.json`
(all references live in this repository, no compat surface lost); `minecraft:axes` item tag kept
(`tags/item`, singular layout — 1.21.1 `tags/items` dir era is over).

Mechanics checklist (from the task):
- ✔ Iron Rod (trident material), Stone Stick (rack + nothing else), Diamond Nugget
  (diamond ↔ 9 nuggets).
- ✔ Copper & Amethyst Hammer: crafting recipes, tool behavior, crafting-remainder degradation.
- ✔ Flattened Rotten Flesh: two hammer recipes; three cooking paths → leather
  (smoker 100t / campfire 600t / furnace 500t, exp 1).
- ✔ Trident, leather, paper (1 sugarcane → 1 paper; 1 bamboo → 1 paper; 3 bamboo → 3 paper)
  and the other material recipes (bell, bundle, glow item frame, torches from glowstone,
  cobweb ↔ string ×5, dead bush → 2 sticks, stone⇄cobblestone/cracked stone bricks via hammer,
  string from feathers via hammer, prismarine shard from hammer+nugget+stone, diamond from nuggets).
- ✔ MineColonies compatibility: `rack_recipe.json` (3 wooden slabs on top, stone sticks +
  structurize gold scepter inside, 3 slabs below → `minecolonies:blockminecoloniesrack`) —
  item ids verified present in the fleet ports (`minecolonies:blockminecoloniesrack`,
  `structurize:sceptergold` in `ModItems`/`ModBlocksInitializer`); gated by
  `neoforge:registered` conditions for both referenced items so the mod works without
  MineColonies (BWMC-proven condition syntax, ANDed list).
- ✔ Correct tags / localizations / models / textures: new `items/*.json` definitions,
  `minecraft:`-namespaced parents, copied textures, `en_us.json` + **new `ru_ru.json`**
  (user request 2026-10-25).

## Deliberate deviations (modernization, all documented)

1. **`create:mixing` recipe skipped** (`prismarine_recipe_3.json`, upstream also broken:
   ingredient referenced nonexistent tag `#extra_additions_revamped:diamond_nugget`, and the
   old `"item": "minecraft:prismarine"` result shape is pre-codec). Per user decision 2026-10-25
   it stays skipped until the official Create port ships; the port gains no Create dependency.
2. **Hammers repairable & shield-stun**: 26.1.2 vanilla `properties.axe(...)` (via `AxeItem`
   ctor) additionally yields the `WEAPON` component (5 s shield disable) and anvil repair
   against the material's repair tag (`extra_additions_revamped:{copper,amethyst}_hammer_repair_items`
   — added tag JSONs, values copper ingot / amethyst shard matching the upstream repair
   ingredients). Upstream MCreator was contradictory here (Tier declared repair ingredients but
   `isRepairable()` returned false); the port goes vanilla-parity. Numbers (damage/speed/
   durability/enchantability/incorrect-for tiers) are preserved exactly.
3. **Crafting remainder**: MCreator's per-stack remainder (`getCraftingRemainingItem` /
   `hasCraftingRemainingItem`) is gone on 26.1.2; the NeoForge extension point
   `Item#getCraftingRemainder(ItemInstance)` returns a `ItemStackTemplate` with `DAMAGE = old+1`
   or `null` (= consumed) at max damage — runtime-behavior equal to upstream.
4. **Legacy template code dropped**: networking registry + server tick work-queue from
   MCreator templates registered nothing (empty `MESSAGES` map / `workQueue`) — not carried.
5. **Namespace fixes**: legacy data tag namespace `extraadditionsrevamped` → `extra_additions_revamped`;
   `tags/items/*` double dirs (1.20.1/1.21.1 MCreator form) → singular `tags/item` (26.1.2).
6. `pack.mcmeta` not shipped (NeoForge 26.1 family mods don't; BWMC-proven).

## Recipe conflicts / no double-registration (cross-check vs fleet packs)

- All recipe registry ids live in `extra_additions_revamped:*` — no collision with
  `betterwithminecolonies:*` (BWMC) or vanilla ids.
- Compared against **Better With Minecolonies 1.12.13-port1** (78 recipes): no overlapping
  (input-set → different output) pairs. Closest pairs are distinct:
  - EAR torch = glowstone dust + stick → 4 (vanilla & BWMC use coal/charcoal/sapling);
  - EAR diamond = 9 diamond nuggets → 1 diamond (BWMC coal_to_diamond = 9 coal blocks);
  - EAR leather chain ≠ BWMC (BWMC has no leather path);
  - EAR paper variants: single-cane/bamboo paths (vanilla/BWMC 3-cane row → 3 paper —
    different input counts).
- Yours MineColonies content: cover that EAR's rack recipe can only exist on installs with the
  fleet MineColonies (ids verified); with MineColonies absent it is skipped by condition instead
  of erroring.
- **Polymorph+**: no same-input/different-output collisions inside this mod (the two hammer
  variants produce the same output); if Polymorph is in the pack it has no conflicting pair to
  arbitrate for these recipes; the upstream "Polymorph is a dependency" note refers to upstream's
  own duplicates (which the port keeps as same-output pairs → invisible to Polymorph).
- Never assume the two hammers break each other's shapeless recipes: both
  `flattened_rotten_flesh` and both `prismarine_shard` and both `string` recipe pairs keep
  identical outputs by design (upstream).

## Build & QA

- Artifact: `extra-additions-revamped-26.1.2-0.6.0-port1.jar` (86 entries, 31 recipe JSONs;
  manifest `Implementation-Version: 0.6.0-port1` — fixed so `${file.jarVersion}` is not `0.0NONE`).
- Dedicated server boot QA (2026-10-25, fleet `qa_server.sh`, several passes): result
  `STARTED saved=yes errors=0`; world saved and stopped cleanly over RCON;
  mod line `Extra Additions Revamped (extra_additions_revamped)` loaded.
- Recipes: `Loaded 1545 recipes` = 1515 vanilla (26.1.2 server jar) + **30 of ours**; the 31st
  (`rack_recipe`) is skipped by design — its `neoforge:registered` conditions are false because
  MineColonies is absent in the dev environment — with **zero** Syntax-error/duplicate errors.
- RCON registry probe: `/give` argument-parse check — all six items resolve
  (`No player was found` = item parsed, just no player online); control
  `extra_additions_revamped:no_such_item_xx` returns `Unknown item` as expected.
- Client QA (Xvfb :99, ffmpeg x11grab shots, samples archived on fi): dev client boots with
  **zero ERROR lines**; item textures bake into `minecraft:textures/atlas/items.png-atlas`
  without missing-texture or model-definition errors; creative-tab visual pass below (qa log).


## Codex small fixes — 2026-10-25

Crafting remainder fix: preserve all registered item components (including custom names, enchantments, custom max durability and explicitly removed default components), then increase damage by one. Previously the remainder rebuilt the item from defaults plus damage only. Gradle build passed. Dedicated regression evidence is recorded in /root/home/scratch/opencode-simple-fixes.

Dedicated NeoForge regression passed: 16 checks across copper and amethyst hammers (custom name, custom maximum durability, one damage per use, removed default components, unchanged input, ItemStackTemplate parity and break threshold). Server saved and stopped cleanly. Log: /root/home/scratch/opencode-simple-fixes/hammer-runtime-passed.log. This exercises remainder methods, not full GUI crafting.
