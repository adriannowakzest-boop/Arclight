package io.izzel.arclight.common.mixin.bukkit;

import org.objectweb.asm.Opcodes;
import org.spigotmc.CustomTimingsHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "org.bukkit.craftbukkit.v1_20_R1.SpigotTimings", remap = false)
public abstract class SpigotTimingsMixin {

    @Redirect(
        method = "<clinit>",
        at = @At(
            value = "NEW",
            target = "Lorg/spigotmc/CustomTimingsHandler;",
            ordinal = 20
        )
    )
    private static CustomTimingsHandler arclight$parentedTimer(String name, CustomTimingsHandler parent) {
        return new CustomTimingsHandler(name);
    }

    @Redirect(
        method = {"getPluginTaskTimings", "getEntityTimings", "getTileEntityTimings"},
        at = @At(
            value = "NEW",
            target = "Lorg/spigotmc/CustomTimingsHandler;",
            ordinal = 0
        )
    )
    private static CustomTimingsHandler arclight$parentedRuntimeTimer(String name, CustomTimingsHandler parent) {
        return new CustomTimingsHandler(name);
    }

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
