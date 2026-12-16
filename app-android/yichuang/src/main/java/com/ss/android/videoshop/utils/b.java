package com.ss.android.videoshop.utils;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.android.videoshop.fullscreen.FullscreenConfig;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoImmersedUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    public static void a(Activity activity, FullscreenConfig fullscreenConfig) {
        Window window;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || (window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite")) == null) {
            return;
        }
        int i = (fullscreenConfig == null || fullscreenConfig.isHideNavigationBar()) ? MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE : 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 16) {
            if (a(window)) {
                return;
            }
            window.addFlags(MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION);
        } else if (i2 < 19) {
            a(window, window.getDecorView(), 0);
        } else {
            a(window, window.getDecorView(), i);
        }
    }

    public static void a(Window window, View view, int i) {
        if (window == null || view == null || Build.VERSION.SDK_INT < 16) {
            return;
        }
        if (a(window)) {
            window.clearFlags(MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION);
        }
        int systemUiVisibility = view.getSystemUiVisibility();
        int i2 = Build.VERSION.SDK_INT >= 19 ? 5124 : 1028;
        if (i != 0) {
            i2 |= i;
        }
        if (systemUiVisibility != i2) {
            view.setSystemUiVisibility(i2);
        }
    }

    public static boolean a(Window window) {
        return (window == null || window.getAttributes() == null || (window.getAttributes().flags & MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION) != 1024) ? false : true;
    }
}
