package br.lorenzogamesofc.lorenzozoom.shaders.pack;

import net.minecraft.client.Minecraft;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ShaderPackManager {
    private static Path shaderPacksDirectory;

    public static void initialize() {
        Path gameDirectory = Minecraft.getInstance().gameDirectory.toPath();
        shaderPacksDirectory = gameDirectory.resolve("shaderpacks");

        try {
            Files.createDirectories(shaderPacksDirectory);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Path getShaderPacksDirectory() {
        return shaderPacksDirectory;
    }
}
