# License audit — Extra Additions Revamped (port/26.1)

Date: 2026-10-25. Procedure per task: find sources → check MIT; if no sources → verify the
license of the distributed JAR and the admissibility of modification; no third-party assets
without confirmed rights.

## Result: PORTING PERMITTED. Verification chain:

1. **Modrinth project license field**: `MIT` (api `license.id`), for the whole project
   incl. all versions and files. Modrinth requires the declared license to govern the uploaded
   content; distribution via the Modrinth CDN is licensed redistribution.
2. **In-jar license metadata**: every audited JAR (0.4.1 Forge, 0.5.1 NeoForge, 0.6.0 NeoForge)
   sets `license="MIT License"` in `META-INF/(neoforge.)mods.toml`. No `LICENSE` text file and
   no contradicting "All Rights Reserved" statements inside any JAR.
3. **Project body confirmation**: the Modrinth description explicitly states the mod is
   *"owned and published by DualFusion studios under the MIT license"* with KerbalMissile as
   the author. Team members carry the "DualFusion Owner" role (3 owners) and the author role
   "Director & Lead Developer" — authority structure consistent.
4. **Distributor correctness**: `flamingman54` is both the Modrinth submitter and one of the
   three "DualFusion Owner" members.
5. **Modification rights**: MIT grants use/copy/modify/merge/publish/distribute/sublicense.
   A port — including a hand-rewritten (non-MCreator) implementation — is a derivative work
   permitted under MIT provided the copyright notice + license text accompany distribution:
   satisfied by `LICENSE` + `NOTICE` + this document.

## Asset audit (no third-party assets without confirmed rights)

All 6 shipped textures were compared against vanilla Minecraft 26.1.2 assets (item palette):

| Textur | 16×16 px, RGBA | Relation to vanilla |
|---|---|---|
| ironrodtexture.png | original art (no vanilla match found) | mod-authors' own — covered by project MIT |
| stonesticktexture.png | original art | mod-authors' own — covered by project MIT |
| amethyst_hammer_texture.png | original art | mod-authors' own — covered by project MIT |
| copper_hammer_texture.png | original art | mod-authors' own — covered by project MIT |
| diamond_nugget.png | **derivative recolor** of vanilla `gold_nugget.png` (219/256 pixels identical incl. alpha, 37 recolored gold→diamond palette) | reinterpreted asset shipped by the upstream mod inside its MIT-licensed distribution; port reuses the mod's file, not Mojang's |
| rotten_flesh.png ("flattened") | **derivative recolor** of vanilla `rotten_flesh.png` (53/256 pixels differ in RGB) | same as above |

- No texture is a byte-identical copy of a Mojang file, so the port never ships Mojang assets
  verbatim; Mojang-derived recolors come only through the upstream MIT-licensed distribution
  (the upstream authors' warranty), which is the standard MCreator-era practice and recorded here
  for the record.
- No sounds, blockstates, GUI textures, fonts or third-party brand assets exist in the upstream JARs.
- Upstream declares **no** bundled third-party code/asset dependencies (mods.toml lists only
  neoforge + minecraft; descriptions mention Polymorph/Create/MineColonies/Twigs as runtime
  *helper* mods, and none of them is required by the shipped data).

## Incompatible/unknown-license items checked and excluded

- Upstream `Extra Additions` (slug `extra-additions`, separate KerbalMissile mod) — not part of
  this port (its content is a strict historical subset; nothing is taken from it).
- Twigs-compat recipe (`twig_to_stick`, Forge 1.20.1-only in 0.4.x) was **removed upstream**
  in 0.5+ and replaced by `dead_bush_stick_recipe`; nothing is ported from the Twigs line.

## Constraints accepted for this port

- Ship MIT (this repo) + NOTICE crediting KerbalMissile / DualFusion studios and Modrinth URL.
- Do not imply endorsement by DualFusion studios; naming keeps the original mod id and display name.
- The `create:mixing` recipe is skipped (user decision) until the official Create port —
  no Create API/data is included meanwhile.
