package com.bytedance.sdk.open.aweme.f;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ExecutorService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    private static ExecutorService a;

    private static ExecutorService a() {
        if (a == null) {
            synchronized (i.class) {
                if (a == null) {
                    a = PThreadExecutorsUtils.newCachedThreadPool(new DefaultThreadFactory("s/ThreadUtils"));
                }
            }
        }
        return a;
    }

    public static void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ExecutorService a2 = a();
        if (a2 != null) {
            a2.submit(runnable2);
        }
    }
}
