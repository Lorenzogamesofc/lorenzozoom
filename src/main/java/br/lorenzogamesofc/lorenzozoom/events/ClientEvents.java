package br.lorenzogamesofc.lorenzozoom.events;

import br.lorenzogamesofc.lorenzozoom.client.ZoomController;
import br.lorenzogamesofc.lorenzozoom.client.ZoomKeyMappings;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.client.event.ViewportEvent;

@Mod.EventBusSubscriber(
    modid = "lorenzozoom",
    value = Dist.CLIENT,
    bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class ClientEvents {
    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent.Post event) {
        while (ZoomKeyMappings.ZOOM_KEY.consumeClick()) {
            ZoomController.toggleZoom();
        }
        ZoomController.updateZoom();
    }

    @SubscribeEvent
    public static void onComputeFov(ViewportEvent.ComputeFov event) {
        event.setFOV(event.getFOV() * ZoomController.getZoomLevel());
    }
}