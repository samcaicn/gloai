package com.ss.android.videoshop.api;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoShop {
    private static boolean debug;
    private static boolean headsetButtonEnable;
    public static boolean onlyHDRUseSurfaceView;
    private static Context sAppContext;
    private static boolean useRefControllerEnable;

    public static void setAppContext(Context context) {
        sAppContext = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
    }

    public static Context getAppContext() {
        return sAppContext;
    }

    public static void setDebug(boolean z) {
        debug = z;
    }

    public static boolean isDebug() {
        return debug;
    }

    public static void setHeadsetButtonEnable(boolean z) {
        headsetButtonEnable = z;
    }

    public static boolean isHeadsetButtonEnable() {
        return headsetButtonEnable;
    }

    public static boolean isUseRefControllerEnable() {
        return useRefControllerEnable;
    }

    public static void setUseRefControllerEnable(boolean z) {
        useRefControllerEnable = z;
    }
}
