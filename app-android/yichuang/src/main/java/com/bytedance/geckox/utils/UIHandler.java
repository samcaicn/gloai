package com.bytedance.geckox.utils;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UIHandler {
    private static Handler sHandler = new Handler(Looper.getMainLooper());
    private static Looper mMainLooper = Looper.getMainLooper();

    public static void runOnUIThread(Runnable runnable) throws NullPointerException {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Objects.requireNonNull(runnable2);
        if (Looper.myLooper() == mMainLooper) {
            runnable2.run();
        } else {
            sHandler.post(runnable2);
        }
    }
}
