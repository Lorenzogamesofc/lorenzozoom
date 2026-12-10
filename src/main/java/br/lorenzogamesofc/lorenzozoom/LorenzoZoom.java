package br.lorenzogamesofc.lorenzozoom;

import net.minecraftforge.fml.common.Mod;

import com.mojang.logging.LogUtils;

import org.slf4j.Logger;

@Mod("lorenzozoom")
public class LorenzoZoom {
    public LorenzoZoom() {
        LOGGER.info("lorenzozoom iniciado!");
    }

    private static final Logger LOGGER = LogUtils.getLogger();
}
