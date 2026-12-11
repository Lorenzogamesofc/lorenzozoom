package br.lorenzogamesofc.lorenzozoom.client;

public class ZoomController {
    private static boolean zoomEnabled = false;
    private static float zoomLevel = 1.0f;
    private static final float EASING_SPEED = 0.12f;
    private static final float MIN_ZOOM = 0.10f;
    private static final float MAX_ZOOM = 1.0f;
    private static final float ZOOM_STEP = 0.05f;
    private static float targetZoom = 0.25f;

    public static boolean isZoomEnabled() {
        return zoomEnabled;
    }

    public static void toggleZoom() {
        zoomEnabled = !zoomEnabled;
    }

    public static void updateZoom() {
        float target = zoomEnabled ? targetZoom : 1.0f;

        zoomLevel += (target - zoomLevel) * EASING_SPEED;

        if (Math.abs(target - zoomLevel) < 0.001f) {
            zoomLevel = target;
        }
    }

    public static float getZoomLevel() {
        return zoomLevel;
    }

    public static void adjustZoom(double scroll) {
        float newZoom = targetZoom - (float) Math.signum(scroll) * ZOOM_STEP;
        targetZoom = Math.max(MIN_ZOOM, Math.min(MAX_ZOOM, newZoom));
    }
}