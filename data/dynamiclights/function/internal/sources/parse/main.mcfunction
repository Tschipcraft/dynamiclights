##by Tschipcraft
# @overlay overlay_pre_119, overlay_pre_62

summon armor_stand ~ -65 ~ {UUID:[I;-1030365714,1276464731,-2084950084,-395075115],NoGravity:1b,Silent:1b,Invulnerable:1b,Small:1b,Marker:1b,Invisible:1b,NoBasePlate:1b,Tags:["ts.dl.i.parser"],equipment:{mainhand:{id:"minecraft:structure_void",count:1}},DisabledSlots:4144959}

# Copy NBT data (default block states are stored as a plain block ID)
execute as @s[type=minecraft:falling_block] run data modify entity c295ddee-4c15-4e5b-83ba-2fbce873a1d5 equipment.mainhand.id set from entity @s BlockState.id
execute as @s[type=minecraft:falling_block] unless data entity @s BlockState.id run data modify entity c295ddee-4c15-4e5b-83ba-2fbce873a1d5 equipment.mainhand.id set from entity @s BlockState
execute as @s[type=minecraft:block_display] run data modify entity c295ddee-4c15-4e5b-83ba-2fbce873a1d5 equipment.mainhand.id set from entity @s block_state.id
execute as @s[type=minecraft:block_display] unless data entity @s block_state.id run data modify entity c295ddee-4c15-4e5b-83ba-2fbce873a1d5 equipment.mainhand.id set from entity @s block_state
execute as @s[type=minecraft:ominous_item_spawner] run data modify entity c295ddee-4c15-4e5b-83ba-2fbce873a1d5 equipment.mainhand set from entity @s item

execute as c295ddee-4c15-4e5b-83ba-2fbce873a1d5 run function dynamiclights:internal/sources/parse/main_exec

# Transfer scores
scoreboard players operation @s ts.dl.i.type = .global ts.dl.i.type
scoreboard players operation @s ts.dl.i.is_ench = .global ts.dl.i.is_ench
scoreboard players operation @s ts.dl.i.is_ameth = .global ts.dl.i.is_ameth
scoreboard players operation @s ts.dl.i.is_firea = .global ts.dl.i.is_firea
scoreboard players operation @s ts.dl.i.is_ript = .global ts.dl.i.is_ript
scoreboard players operation @s ts.dl.i.is_chann = .global ts.dl.i.is_chann

# Item frame checking is not necessary anymore
