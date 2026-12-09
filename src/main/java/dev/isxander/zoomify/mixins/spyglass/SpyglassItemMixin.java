/*
 * Copyright (C) 2026 isXander
 * This file is part of Zoomify.
 *
 * SPDX-License-Identifier: LGPL-3.0-or-later
 */
package dev.isxander.zoomify.mixins.spyglass;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.isxander.zoomify.config.OverlayVisibility;
import dev.isxander.zoomify.config.SoundBehaviour;
import dev.isxander.zoomify.config.ZoomifySettings;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.SpyglassItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SpyglassItem.class)
public class SpyglassItemMixin {
    //? if >=26.4 {
    @WrapWithCondition(
            method = "use",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/player/Player;playSound(Lnet/minecraft/sounds/SoundEvent;)V"
            )
    )
    private boolean shouldPlaySpyglassUseSound(Player instance, SoundEvent event) {
        return zoomify$shouldPlaySpyglassSound();
    }

    @WrapWithCondition(
            method = "stopUsing",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;playSound(Lnet/minecraft/sounds/SoundEvent;)V"
            )
    )
    private boolean shouldPlaySpyglassStopSound(LivingEntity instance, SoundEvent event) {
        return zoomify$shouldPlaySpyglassSound();
    }
    //?} else {
    /*@WrapWithCondition(
            method = {"use", "stopUsing"},
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/player/Player;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"
            )
    )
    private boolean shouldPlaySpyglassSound(Player instance, SoundEvent event, float volume, float pitch) {
        return zoomify$shouldPlaySpyglassSound();
    }
    *///?}

    @Unique
    private static boolean zoomify$shouldPlaySpyglassSound() {
        if (ZoomifySettings.Companion.getSpyglassSoundBehaviour().get() == SoundBehaviour.NEVER)
            return false;

        if (ZoomifySettings.Companion.getSpyglassSoundBehaviour().get() == SoundBehaviour.WITH_OVERLAY
            && ZoomifySettings.Companion.getSpyglassOverlayVisibility().get() == OverlayVisibility.NEVER) {
            return false;
        }

        return true;
    }
}
