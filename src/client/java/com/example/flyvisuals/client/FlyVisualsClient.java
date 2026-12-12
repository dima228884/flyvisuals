package com.example.flyvisuals.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.ActionResult;

public class FlyVisualsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        TargetHud hud = new TargetHud();
        HudRenderCallback.EVENT.register((context, tickCounter) -> hud.render(context));
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hit) -> {
            if (entity instanceof LivingEntity living) TargetHud.onAttack(living);
            return ActionResult.PASS;
        });
    }
}
