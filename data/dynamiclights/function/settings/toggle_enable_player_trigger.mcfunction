##by Tschipcraft

# Make sure the advancement wasn't triggered by something else
execute if score @s ts.dl.toggle matches 1.. run function dynamiclights:settings/toggle_enable_player

advancement revoke @a only dynamiclights:toggle_enable
