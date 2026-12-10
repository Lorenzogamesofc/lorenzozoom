package br.lorenzogamesofc.lorenzozoom.events;

import br.lorenzogamesofc.lorenzozoom.client.ZoomKeyMappings;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;

@Mod.EventBusSubscriber(
    modid = "lorenzozoom",
    value = Dist.CLIENT,
    bus = Mod.EventBusSubscriber.Bus.MOD
)
public class ClientModEvents {
    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(ZoomKeyMappings.ZOOM_KEY);
    }
}
