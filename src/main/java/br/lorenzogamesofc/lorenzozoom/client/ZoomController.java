package br.lorenzogamesofc.lorenzozoom.client;

public class ZoomController {
    private static boolean zoomEnabled = false;
    private static float zoomLevel = 1.0f;
    private static final float ZOOM_SPEED = 0.15f;

    public static boolean isZoomEnabled() {
        return zoomEnabled;
    }

    public static void toggleZoom() {
        zoomEnabled = !zoomEnabled;
    }

    public static void updateZoom() {
        float targetZoom = zoomEnabled ? 0.25f : 1.0f;

        if (zoomLevel < targetZoom) {
            zoomLevel = Math.min(zoomLevel + ZOOM_SPEED, targetZoom);
        } else if (zoomLevel > targetZoom) {
            zoomLevel = Math.max(zoomLevel - ZOOM_SPEED, targetZoom);
        }
    }

    public static float getZoomLevel() {
        return zoomLevel;
    }
}