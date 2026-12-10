package br.lorenzogamesofc.lorenzozoom.client;

public class ZoomController {
    private static boolean zoomEnabled = false;
    private static float zoomLevel = 1.0f;
    private static final float EASING_SPEED = 0.12f;

    public static boolean isZoomEnabled() {
        return zoomEnabled;
    }

    public static void toggleZoom() {
        zoomEnabled = !zoomEnabled;
    }

    public static void updateZoom() {
        float targetZoom = zoomEnabled ? 0.25f : 1.0f;

        zoomLevel += (targetZoom - zoomLevel) * EASING_SPEED;

        if (Math.abs(targetZoom - zoomLevel) < 0.001f) {
            zoomLevel = targetZoom;
        }
    }

    public static float getZoomLevel() {
        return zoomLevel;
    }
}