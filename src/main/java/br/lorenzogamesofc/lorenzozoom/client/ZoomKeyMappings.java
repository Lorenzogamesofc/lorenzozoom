package br.lorenzogamesofc.lorenzozoom.client;

import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

import com.mojang.blaze3d.platform.InputConstants;

public class ZoomKeyMappings {
    public static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("lorenzozoom", "main"));
    public static final KeyMapping ZOOM_KEY = new KeyMapping(
        "key.lorenzozoom.zoom",
        InputConstants.KEY_C,
        CATEGORY
    );
}