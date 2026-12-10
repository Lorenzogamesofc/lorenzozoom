package br.lorenzogamesofc.lorenzozoom.client;

public class ZoomController {
    private static boolean zoomEnabled = false;

    public static boolean isZoomEnabled() {
        return zoomEnabled;
    }

    public static void toggleZoom() {
        zoomEnabled = !zoomEnabled;
    }
}