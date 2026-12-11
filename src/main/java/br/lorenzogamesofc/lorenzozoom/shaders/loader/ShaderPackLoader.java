package br.lorenzogamesofc.lorenzozoom.shaders.loader;

import br.lorenzogamesofc.lorenzozoom.shaders.pack.ShaderPackManager;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ShaderPackLoader {
    public static List<Path> findShaderPacks() throws IOException {
        Path directory = ShaderPackManager.getShaderPacksDirectory();
        if (directory == null || !Files.isDirectory(directory)) {
            return List.of();
        }
        try (var paths = Files.list(directory)) {
            return paths.filter(Files::isDirectory).toList();
        }
    }
}