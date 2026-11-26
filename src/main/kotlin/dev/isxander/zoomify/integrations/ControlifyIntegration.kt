/*
 * Copyright (C) 2026 isXander
 * This file is part of Zoomify.
 *
 * SPDX-License-Identifier: LGPL-3.0-or-later
 */
package dev.isxander.zoomify.integrations

//? if controlify {
import dev.isxander.controlify.api.ControlifyEntrypoint
import dev.isxander.controlify.api.ingame.look.LookEvents
import dev.isxander.controlify.api.ingame.look.LookScaler
import dev.isxander.yacl3.config.v3.value
import dev.isxander.zoomify.Zoomify
import dev.isxander.zoomify.config.ZoomifySettings
import net.minecraft.resources.Identifier
import net.minecraft.util.Mth

/**
 * Loaded by Controlify through `META-INF/services/dev.isxander.controlify.api.ControlifyEntrypoint`,
 * so it must be a class with a public no-arg constructor.
 */
class ControlifyIntegration : ControlifyEntrypoint {
	override fun onControlifyInitialize() {
		LookEvents.REGISTER.subscribeForever { registry ->
			registry.registerScaler(Identifier.fromNamespaceAndPath("zoomify", "zoom_sensitivity")) {
				LookScaler { _, scales ->
					val scale = 1.0 / Mth.lerp(ZoomifySettings.relativeSensitivity.value / 100.0, 1.0, Zoomify.previousZoomDivisor)
					scales.rate(scale, scale)
					scales.direct(scale, scale)
				}
			}
		}
	}
}
//?}
