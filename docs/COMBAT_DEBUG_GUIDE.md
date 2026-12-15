# Combat debugging & tuning

## Live state

Use `/ninjin debug [radius]` in-game. Each row shows:

```
ClassName#entityId dist=12.4 target=PlayerName active=true anger=400
  mentality=CONTEMPT arrogance=DISMISSIVE profile=SNIPER stance=ORBIT
  phase=1 charge=0 barrage=0+0 taunts=true
```

- active: anger level > 0 or the mob is AGGRESSIVE
- charge: ticks remaining in the current telegraphed wind-up
- barrage: shots left after the first orb + cooldown until the next orb
- taunts: cached result of the taunt entity filter

## Log and calculations

Set `Combat: debug log` to true to log mentality changes and the first six evaluations per
entity: `ratio`, `atkRatio`, `hpRatio`, raw attack/health, player HP% and player ki.
The math is implemented in `NinjinCombatMath.powerRatio` and is covered by JUnit tests.

## Tuning knobs

| Knob | Effect |
|---|---|
| `Combat: npc power bias` | Higher = NPC sees the player as weaker more easily |
| `Combat: even attack ratio` / `even health ratio` | Baseline considered an even fight (defaults 2 and 3) |
| `Combat: arrogant trigger player HP %` | How wounded the player must be to start the arrogance loop |
| `Combat: arrogant recover player HP %` | HP point at which the NPC gets serious again |
| `Combat: arrogant patience seconds` | How long the player must survive DISMISSIVE before ANNOYED |
| `Combat: charge-up telegraph ticks` | Wind-up length before volleys (0 disables) |
| `Combat: barrage shots (min,max)` | Shots after the first one for attack type 6 |
| `Combat: small ki damage divisor` | Lower = each small orb hurts more |

Presets: `CUSTOM` (default, use all knobs as written), `EASY`, `NORMAL`, `HARD`.
Preset overrides the three volley-related knobs: charge ticks, barrage min/max and
small-orb damage divisor.
