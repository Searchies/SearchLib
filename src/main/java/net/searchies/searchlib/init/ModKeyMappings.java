package net.searchies.searchlib.init;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.searchies.searchlib.SearchLib;

public class ModKeyMappings {
    public static void init() {

    }
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            SearchLib.id("category")
    );

    public static KeyMapping disableParticlesKey = KeyBindingHelper.registerKeyBinding(
        new KeyMapping(
                "key.searchlib.disable_particles", // The translation key for the key mapping.
                InputConstants.Type.KEYSYM, // The type of the keybinding.
                InputConstants.KEY_J, // The keycode of the key.
                CATEGORY // The category of the mapping.
        ));
}
