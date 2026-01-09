package com.shehz;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;

public class ShehzJetpackClient implements ClientModInitializer {
    private static final float JETPACK_THRUST = 0.3f;

    @Override
    public void onInitializeClient() {
        // Register client tick event for jetpack flight logic
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            ClientPlayerEntity player = client.player;
            
            // Check if player exists and is not in creative/spectator mode
            if (player == null || player.isCreative() || player.isSpectator()) {
                return;
            }

            // Check if player is wearing the jetpack in chest slot
            ItemStack chestStack = player.getEquippedStack(EquipmentSlot.CHEST);
            if (chestStack.getItem() != ShehzJetpack.JETPACK) {
                return;
            }

            // Check if jump key (SPACE) is pressed
            if (client.options.keyJump.isPressed()) {
                // Apply upward velocity
                player.setVelocity(player.getVelocity().x, JETPACK_THRUST, player.getVelocity().z);
                player.velocityModified = true;
                
                // Reset fall distance to prevent fall damage
                player.fallDistance = 0.0f;
            }
        });
    }
}
