package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.tags.ItemTags;

public class SpearFly extends Module {
    public SpearFly() {
        super(AddonTemplate.CATEGORY, "spear-fly", "Зажми прыжок: частые рывки копьём.");
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (mc.player == null || mc.level == null || mc.screen != null) return;
        if (!mc.options.keyJump.isDown()) return;

        // В руке должна быть не копьё: от этого предмета берётся быстрый откат
        if (mc.player.getMainHandItem().is(ItemTags.SPEARS)) return;
        if (mc.player.getAttackStrengthScale(0) < 1) return;

        FindItemResult spear = InvUtils.findInHotbar(stack -> stack.is(ItemTags.SPEARS));
        if (!spear.found()) return;

        InvUtils.swap(spear.slot(), true);
        Utils.leftClick();
        InvUtils.swapBack();
    }
}
