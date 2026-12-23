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
                "key.searchlib.disable_particles",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_J,
                CATEGORY
        ));

    public static KeyMapping mutedMessageWarningKey = KeyBindingHelper.registerKeyBinding(
        new KeyMapping(
                "key.searchlib.muted_message_warning",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_MINUS,
                CATEGORY
        ));

    public static KeyMapping mutedGlobalWarningKey = KeyBindingHelper.registerKeyBinding(
        new KeyMapping(
                "key.searchlib.muted_global_warning",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_EQUALS,
                CATEGORY
        ));
}
