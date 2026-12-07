package com.yunke.home.ui.liveStream.quicklive;
public abstract synthetic class CameraUIHelper$observeCameraState$1$a {
    public static final synthetic int[] a;

    static CameraUIHelper$observeCameraState$1$a()
    {
        int[] v0_2 = new int[androidx.camera.core.CameraState$Type.values().length];
        androidx.camera.core.CameraState$Type.PENDING_OPEN.ordinal()[int v1_8] = 1;
        androidx.camera.core.CameraState$Type.OPENING.ordinal()[int v1_0] = 2;
        androidx.camera.core.CameraState$Type.OPEN.ordinal()[int v1_2] = 3;
        androidx.camera.core.CameraState$Type.CLOSING.ordinal()[int v1_4] = 4;
        try {
            androidx.camera.core.CameraState$Type.CLOSED.ordinal()[int v1_6] = 5;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$observeCameraState$1$a.a = v0_2;
        return;
    }
}
