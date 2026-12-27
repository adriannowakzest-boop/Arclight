package io.izzel.arclight.boot.asm;

import cpw.mods.modlauncher.serviceapi.ILaunchPluginService;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;

import java.lang.reflect.Modifier;
import java.util.Set;

public class EnumDefinalizer implements Implementer {

    static final Set<String> ENUM = Set.of(
        "org/bukkit/Material",
        "org/bukkit/potion/PotionType",
        "org/bukkit/entity/EntityType",
        "org/bukkit/entity/Villager$Profession",
        "org/bukkit/block/Biome",
        "org/bukkit/Art",
        "org/bukkit/Statistic",
        "org/bukkit/inventory/CreativeCategory",
        "org/bukkit/entity/SpawnCategory",
        "org/bukkit/entity/EnderDragon$Phase",
        "org/bukkit/inventory/recipe/CookingBookCategory",
        "org/bukkit/Fluid",
        "org/bukkit/entity/Spellcaster$Spell",
        "org/bukkit/entity/Pose"
    );

    @Override
    public boolean processClass(ClassNode node, ILaunchPluginService.ITransformerLoader transformerLoader) {
        if (ENUM.contains(node.name)) {
            var find = false;
            String valuesDescriptor = "[L" + node.name + ";";
            FieldNode valuesField = null;
            for (FieldNode field : node.fields) {
                if (Modifier.isStatic(field.access) && Modifier.isFinal(field.access)
                    && field.desc.equals(valuesDescriptor)) {
                    field.access &= ~Opcodes.ACC_FINAL;
                    ArclightImplementer.LOGGER.debug("Definalize enum class {} values field {}", node.name, field.name);
                    if (find) {
                        throw new IllegalStateException("Duplicate static final field found for " + node.name + ": " + field.name);
                    } else {
                        find = true;
                        valuesField = field;
                    }
                }
            }
            if (!find) {
                throw new IllegalStateException("No static final enum values field found for " + node.name
                    + " with descriptor " + valuesDescriptor);
            }
            if (!valuesField.name.equals("ENUM$VALUES")) {
                String originalName = valuesField.name;
                for (FieldNode field : node.fields) {
                    if (field != valuesField && field.name.equals("ENUM$VALUES")) {
                        throw new IllegalStateException("Enum values field name already exists for " + node.name);
                    }
                }
                valuesField.name = "ENUM$VALUES";
                for (var method : node.methods) {
                    for (AbstractInsnNode instruction : method.instructions) {
                        if (instruction instanceof FieldInsnNode fieldInsn
                            && fieldInsn.owner.equals(node.name)
                            && fieldInsn.name.equals(originalName)
                            && fieldInsn.desc.equals(valuesDescriptor)) {
                            fieldInsn.name = "ENUM$VALUES";
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
