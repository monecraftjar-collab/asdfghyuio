package dev.darger.client;

import dev.darger.DargerMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class DargerClient implements ClientModInitializer {
    private static KeyBinding cyclePower;
    private static KeyBinding usePower;
    private static KeyBinding openQuests;

    @Override
    public void onInitializeClient() {
        cyclePower = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.darger.cycle_power", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_Z,
                KeyBinding.Category.MISC));
        usePower = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.darger.use_power", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_X,
                KeyBinding.Category.MISC));
        openQuests = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.darger.open_quests", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_KP_0,
                KeyBinding.Category.MISC));
        DargerMod.LOGGER.info("Darger client keybindings registered.");
    }
}
