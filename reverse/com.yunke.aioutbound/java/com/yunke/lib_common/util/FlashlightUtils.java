package com.yunke.lib_common.util;
public final class FlashlightUtils {
    public static final com.yunke.lib_common.util.FlashlightUtils INSTANCE;
    private static boolean isFlashlightOn;

    static FlashlightUtils()
    {
        com.yunke.lib_common.util.FlashlightUtils.INSTANCE = new com.yunke.lib_common.util.FlashlightUtils();
        return;
    }

    private FlashlightUtils()
    {
        return;
    }

    public static synthetic void a(int p0, android.hardware.camera2.CameraManager p1, String p2, long p3, long p5)
    {
        com.yunke.lib_common.util.FlashlightUtils.blinkFlashlight$lambda$0(p0, p1, p2, p3, p5);
        return;
    }

    public static synthetic void blinkFlashlight$default(com.yunke.lib_common.util.FlashlightUtils p2, android.content.Context p3, long p4, int p6, long p7, int p9, Object p10)
    {
        if ((p9 & 2) != 0) {
            p4 = 200;
        }
        if ((p9 & 4) != 0) {
            p6 = 3;
        }
        if ((p9 & 8) != 0) {
            p7 = 200;
        }
        p2.blinkFlashlight(p3, p4, p6, p7);
        return;
    }

    private static final void blinkFlashlight$lambda$0(int p3, android.hardware.camera2.CameraManager p4, String p5, long p6, long p8)
    {
        int v1 = 0;
        while (v1 < p3) {
            try {
                p4.setTorchMode(p5, 1);
                Thread.sleep(p6);
                p4.setTorchMode(p5, 0);
            } catch (Throwable v3_1) {
                v3_1.printStackTrace();
                com.yunke.lib_common.util.FlashlightUtils.isFlashlightOn = 0;
                return;
            } catch (Throwable v3_3) {
                com.yunke.lib_common.util.FlashlightUtils.isFlashlightOn = 0;
                throw v3_3;
            }
            if (v1 < (p3 - 1)) {
                Thread.sleep(p8);
            }
            v1++;
        }
        com.yunke.lib_common.util.FlashlightUtils.isFlashlightOn = 0;
        return;
    }

    private final String getCameraIdWithFlash(android.hardware.camera2.CameraManager p7)
    {
        try {
            String[] v0 = p7.getCameraIdList();
            v0.getClass();
            int v1 = v0.length;
            int v2 = 0;
        } catch (android.hardware.camera2.CameraAccessException) {
            return 0;
        }
        while (v2 < v1) {
            String v3 = v0[v2];
            boolean v4_0 = p7.getCameraCharacteristics(v3);
            v4_0.getClass();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((Boolean) v4_0.get(android.hardware.camera2.CameraCharacteristics.FLASH_INFO_AVAILABLE)), Boolean.TRUE)) {
                v2++;
            } else {
                return v3;
            }
        }
        return 0;
    }

    public final void blinkFlashlight(android.content.Context p9, long p10, int p12, long p13)
    {
        p9.getClass();
        if (this.isFlashlightAvailable(p9)) {
            Object v9_1 = p9.getSystemService("camera");
            v9_1.getClass();
            android.hardware.camera2.CameraManager v2_1 = ((android.hardware.camera2.CameraManager) v9_1);
            String v3 = this.getCameraIdWithFlash(v2_1);
            if (v3 != null) {
                Thread v8_1 = new Thread;
                v8_1(new gk1(p12, v2_1, v3, p10, p13));
                v8_1.start();
                return;
            }
        }
        return;
    }

    public final boolean isFlashlightAvailable(android.content.Context p1)
    {
        p1.getClass();
        return p1.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    public final boolean isFlashlightOn()
    {
        return com.yunke.lib_common.util.FlashlightUtils.isFlashlightOn;
    }

    public final void safeTurnOff(android.content.Context p2)
    {
        p2.getClass();
        if (com.yunke.lib_common.util.FlashlightUtils.isFlashlightOn) {
            this.setFlashlight(p2, 0);
        }
        return;
    }

    public final boolean setFlashlight(android.content.Context p3, boolean p4)
    {
        p3.getClass();
        if (this.isFlashlightAvailable(p3)) {
            android.hardware.camera2.CameraManager v3_1 = p3.getSystemService("camera");
            v3_1.getClass();
            android.hardware.camera2.CameraManager v3_2 = ((android.hardware.camera2.CameraManager) v3_1);
            try {
                int v2_1 = this.getCameraIdWithFlash(v3_2);
            } catch (int v2_4) {
                v2_4.printStackTrace();
                return 0;
            } catch (int v2_3) {
                v2_3.printStackTrace();
                return 0;
            } catch (int v2_2) {
                v2_2.printStackTrace();
                return 0;
            }
            if (v2_1 == 0) {
                return 0;
            } else {
                v3_2.setTorchMode(v2_1, p4);
                com.yunke.lib_common.util.FlashlightUtils.isFlashlightOn = p4;
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final boolean toggleFlashlight(android.content.Context p2)
    {
        p2.getClass();
        return this.setFlashlight(p2, (com.yunke.lib_common.util.FlashlightUtils.isFlashlightOn ^ 1));
    }
}
