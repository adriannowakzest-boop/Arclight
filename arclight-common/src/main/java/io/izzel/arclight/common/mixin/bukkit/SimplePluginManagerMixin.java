package io.izzel.arclight.common.mixin.bukkit;

import org.bukkit.plugin.SimplePluginManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = SimplePluginManager.class, remap = false)
public abstract class SimplePluginManagerMixin {

    @ModifyConstant(
        method = {
            "loadPlugins",
            "loadPlugin",
            "getPlugin",
            "getPlugins",
            "isPluginEnabled",
            "enablePlugin",
            "disablePlugins",
            "disablePlugin",
            "clearPlugins",
            "callEvent",
            "registerEvents",
            "registerEvent",
            "getPermission",
            "addPermission",
            "getDefaultPermissions",
            "removePermission",
            "recalculatePermissionDefaults",
            "subscribeToPermission",
            "unsubscribeFromPermission",
            "getPermissionSubscriptions",
            "subscribeToDefaultPerms",
            "unsubscribeFromDefaultPerms",
            "getDefaultPermSubscriptions",
            "getPermissions",
            "useTimings",
            "clearPermissions"
        },
        constant = @Constant(intValue = 1, ordinal = 0)
    )
    private int arclight$useLegacyPluginManager(int value) {
        return 0;
    }
}
