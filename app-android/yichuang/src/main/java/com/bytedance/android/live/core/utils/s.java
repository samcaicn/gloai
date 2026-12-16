package com.bytedance.android.live.core.utils;

import android.content.Context;
import android.view.Display;
import android.view.WindowManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FpsUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    public static int f3680a = 1000;

    /* renamed from: b, reason: collision with root package name */
    public static int f3681b = 60;

    /* renamed from: c, reason: collision with root package name */
    public static float f3682c = 16.666668f;
    private static long d = -1;
    private static long e = -1;

    public static float a() {
        int i;
        WindowManager windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("window"), WindowManager.class, "com.byted.broadcast.lite");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay != null) {
                return defaultDisplay.getRefreshRate();
            }
            i = f3681b;
        } else {
            i = f3681b;
        }
        return i;
    }

    public static float b() {
        if (a() > 0.0f) {
            return f3680a / a();
        }
        return f3682c;
    }
}
