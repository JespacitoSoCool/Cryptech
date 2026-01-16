execute store result score @s cryptid.player.random run random value 1..40

setblock ~ ~-1 ~ cryptech:fleshstone


execute if score @s cryptid.player.random matches 1 run function cryptid:events/quietkill