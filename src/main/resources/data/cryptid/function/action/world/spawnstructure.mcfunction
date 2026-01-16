setblock ~ ~-4 ~ minecraft:structure_block{posX:-3,posY:1,posZ:-3,mode:"LOAD",name:"cryptid:spawntemple"}
setblock ~ ~-5 ~ redstone_block
setblock ~ ~-5 ~ air
setblock ~ ~-4 ~ air
setblock ~ ~-3 ~ air
setworldspawn ~ ~ ~
scoreboard players set .init cryptid.worldtimer 1

fill ~14 ~14 ~14 ~-14 ~-14 ~-14 cryptech:fleshstone replace #minecraft:logs
fill ~14 ~14 ~14 ~-14 ~-14 ~-14 cryptech:fleshstone replace #minecraft:moss_replaceable
fill ~14 ~14 ~14 ~-14 ~-14 ~-14 cryptech:congelated_water replace water