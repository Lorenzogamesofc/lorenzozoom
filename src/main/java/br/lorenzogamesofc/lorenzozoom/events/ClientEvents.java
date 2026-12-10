package br.lorenzogamesofc.lorenzozoom.events;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.api.distmarker.Dist;

@Mod.EventBusSubscriber(
    modid = "lorenzozoom",
    value = Dist.CLIENT,
    bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class ClientEvents {

}