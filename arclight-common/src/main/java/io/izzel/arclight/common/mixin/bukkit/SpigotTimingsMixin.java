package io.izzel.arclight.common.mixin.bukkit;

import org.bukkit.craftbukkit.v1_20_R1.SpigotTimings;
import org.objectweb.asm.Opcodes;
import org.spigotmc.CustomTimingsHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = SpigotTimings.class, remap = false)
public abstract class SpigotTimingsMixin {

    @Redirect(
        method = "<clinit>",
        at = @At(
            value = "FIELD",
            target = "Lorg/bukkit/plugin/java/JavaPluginLoader;pluginParentTimer:Lorg/spigotmc/CustomTimingsHandler;",
            opcode = Opcodes.GETSTATIC
        )
    )
    private static CustomTimingsHandler arclight$pluginParentTimer() {
        return new CustomTimingsHandler("** Plugins");
    }
}
