package com.mumu17.crossbow_tweaks;

import com.mojang.logging.LogUtils;
import dev.architectury.event.events.client.ClientTickEvent;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import org.slf4j.Logger;


public final class CrossbowTweaks {

    public static final String MOD_ID = "crossbow_tweaks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static KeyMapping leftClickKeyMapping;
    public static KeyMapping rightClickKeyMapping;

    public int startTickCount = 0;
    public boolean isQuickShotMode = false;
    public boolean lastCharged = false;
    public boolean lastIsDown = false;

    public void clientTickEvent(Minecraft client) {
        LocalPlayer localPlayer = client.player;
        leftClickKeyMapping = client.options.keyAttack;
        rightClickKeyMapping = client.options.keyUse;
        if (localPlayer == null) return;
        if (client.hitResult instanceof BlockHitResult blockHit) {
            BlockPos lookingAt = blockHit.getBlockPos();
            if (localPlayer.level().getBlockState(lookingAt).getBlock() != Blocks.AIR) {
                rightClickKeyMapping.setDown(false);
                return;
            }
        }
        if (localPlayer.level().isClientSide) {
            ItemStack itemStack = localPlayer.getMainHandItem();
            if (itemStack.getItem() instanceof CrossbowItem crossbowItem) {
                if (rightClickKeyMapping.consumeClick() && !CrossbowItem.isCharged(itemStack)) {
                    isQuickShotMode = !isQuickShotMode;
                    rightClickKeyMapping.setDown(true);
                }
                if (leftClickKeyMapping.isDown()) {
                    leftClickKeyMapping.setDown(false);
                }
                if (CrossbowItem.isCharged(itemStack) && isQuickShotMode) {
                    if (!rightClickKeyMapping.isDown()) {
                        rightClickKeyMapping.setDown(true);
                        startTickCount = localPlayer.tickCount;
                    }
                }
                if (startTickCount > 0 && Math.abs(localPlayer.tickCount - startTickCount) == crossbowItem.getUseDuration(itemStack) + 1 && !CrossbowItem.isCharged(itemStack)) {
                    if (rightClickKeyMapping.isDown()) {
                        rightClickKeyMapping.setDown(false);
                    }
                } else if (startTickCount <= 1 || (!CrossbowItem.isCharged(itemStack) && ((!rightClickKeyMapping.isDown())))) {
                    rightClickKeyMapping.setDown(true);
                    if (Math.abs(localPlayer.tickCount - startTickCount) > crossbowItem.getUseDuration(itemStack) + 1) {
                        startTickCount = localPlayer.tickCount;
                    }
                }
                lastCharged = CrossbowItem.isCharged(itemStack);
                lastIsDown = rightClickKeyMapping.isDown();
            }
        }
    }
}
