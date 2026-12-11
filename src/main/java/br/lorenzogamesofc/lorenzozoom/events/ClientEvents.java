package br.lorenzogamesofc.lorenzozoom.events;

import br.lorenzogamesofc.lorenzozoom.client.ZoomController;
import br.lorenzogamesofc.lorenzozoom.client.ZoomKeyMappings;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.client.event.InputEvent;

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
    }

    @SubscribeEvent
    public static void onComputeFov(ViewportEvent.ComputeFov event) {
        ZoomController.updateZoom();
        event.setFOV(event.getFOV() * ZoomController.getZoomLevel());
    }

    @SubscribeEvent
    public static boolean onMouseScroll(InputEvent.MouseScrollingEvent event) {
        if (!ZoomController.isZoomEnabled()) {
            return false;
        }

        ZoomController.adjustZoom(event.getDeltaY());
        return true;
    }
}