package android.hardware.camera2.utils;

import android.hardware.camera2.OplusCameraManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SurfaceUtilsExtImpl implements ISurfaceUtilsExt {
    private static final String TAG = "SurfaceUtilsExtImpl";

    public SurfaceUtilsExtImpl(Object base) {
    }

    public boolean extendSession() {
        return OplusCameraManager.getInstance().isCameraUnitSession();
    }

    public boolean isPrivilegedApp(String packageName) {
        return OplusCameraManager.getInstance().isPrivilegedApp(packageName);
    }
}
