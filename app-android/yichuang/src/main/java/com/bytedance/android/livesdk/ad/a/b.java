package com.bytedance.android.livesdk.ad.a;

import android.content.Context;
import android.hardware.Camera;
import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;

/* compiled from: CameraChecker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements d {
    private static com.bytedance.android.livesdk.ad.b.a a;

    public static com.bytedance.android.livesdk.ad.b.a a() {
        return a;
    }

    @Override // com.bytedance.android.livesdk.ad.a.d
    public boolean a(Context context, String str) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public static boolean a(Context context) {
        if (a != null) {
            return com.bytedance.android.livesdk.ad.c.e.c().b() && a().a();
        }
        return b();
    }

    public static boolean b() {
        Camera c = c();
        if (c == null) {
            return false;
        }
        Field field = null;
        try {
            field = c.getClass().getDeclaredField("mHasPermission");
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
        if (field == null) {
            return true;
        }
        try {
            field.setAccessible(true);
            return field.getBoolean(c);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return true;
        } finally {
            c.release();
        }
    }

    private static Camera a(int i) {
        Camera camera;
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i2 = 0; i2 < numberOfCameras; i2++) {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i2, cameraInfo);
            if (cameraInfo.facing == i || numberOfCameras == 1) {
                try {
                    try {
                        camera = Camera.open(i2);
                        if (camera != null) {
                            try {
                                camera.setParameters(camera.getParameters());
                            } catch (RuntimeException e) {
                                e = e;
                                Log.e("Your_TAG", "Camera failed to open: " + e.getLocalizedMessage());
                                if (camera == null) {
                                    return null;
                                }
                                try {
                                    camera.release();
                                    return null;
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                    return null;
                                }
                            }
                        }
                        return camera;
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        return null;
                    }
                } catch (RuntimeException e4) {
                    e = e4;
                    camera = null;
                }
            }
        }
        return null;
    }

    private static Camera c() {
        try {
            return a(1);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
