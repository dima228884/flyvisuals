package com.example.flyvisuals.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;

public class TargetHud {
    public static LivingEntity target;
    private static long lastHitTime;
    private static float shownHealth;

    public static void onAttack(LivingEntity entity) {
        if (entity != null) {
            target = entity;
            lastHitTime = System.currentTimeMillis();
            shownHealth = entity.getHealth();
        }
    }

    public void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (target == null || mc.player == null) return;

        if (System.currentTimeMillis() - lastHitTime > 5000 || !target.isAlive()) {
            target = null;
            return;
        }

        String name = target.getName().getString();
        float maxHp = Math.max(1.0F, target.getMaxHealth());
        float hp = Math.max(0.0F, target.getHealth());
        shownHealth += (hp - shownHealth) * 0.2F;

        int w = 110, h = 34;
        int x = ctx.getScaledWindowWidth() / 2 - w / 2;
        int y = 6;

        ctx.fill(x, y, x + w, y + h, 0xC0101010);
        ctx.fill(x, y, x + w, y + 1, 0xFF37A7FF);
        ctx.drawText(mc.textRenderer, name, x + 5, y + 5, 0xFFFFFF, true);

        int barX = x + 5, barY = y + 18, barW = w - 10, barH = 8;
        ctx.fill(barX, barY, barX + barW, barY + barH, 0xFF2B2B2B);
        ctx.fill(barX, barY, barX + (int)(barW * (shownHealth / maxHp)), barY + barH, 0xFFE53935);

        String hpText = (int) shownHealth + " HP";
        ctx.drawText(mc.textRenderer, hpText, barX + barW - mc.textRenderer.getWidth(hpText), barY - 5, 0xFFFFFF, true);
    }
}
