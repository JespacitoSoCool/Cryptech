cryptech corrupt 4

execute as @a[distance=0..3] at @s run damage @s 2 minecraft:starve by @s

playsound minecraft:entity.enderman.scream ambient @a[distance=0..12] ~ ~ ~ 1 0.1

effect give @a[distance=0..4] minecraft:blindness 1

effect give @a[distance=0..4] minecraft:slowness 1



particle dust_color_transition{from_color:[0.87,0.45,0.49],to_color:[0.46,0.0,0.11],scale:4} ~ ~1 ~ 1.5 1.5 1.5 1 1 normal

