package com.bytedance.android.livesdk.open.utils;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SystemUiUtils {
    public static boolean hasSystemUiFlags(Window window, int i) {
        View decorView;
        return (window == null || (decorView = window.getDecorView()) == null || (decorView.getSystemUiVisibility() & i) != i) ? false : true;
    }

    public static void appendSystemUiFlags(Activity activity, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        appendSystemUiFlags(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"), i);
    }

    public static void appendSystemUiFlags(Window window, int i) {
        View decorView;
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if ((systemUiVisibility & i) == i) {
            return;
        }
        decorView.setSystemUiVisibility(i | systemUiVisibility);
    }

    public static void clearSystemUiFlags(Activity activity, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        clearSystemUiFlags(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"), i);
    }

    public static void clearSystemUiFlags(Window window, int i) {
        View decorView;
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if ((systemUiVisibility & i) == 0) {
            return;
        }
        decorView.setSystemUiVisibility((~i) & systemUiVisibility);
    }
}
