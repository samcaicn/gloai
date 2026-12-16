package com.lynx.fresco;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: FrescoDispatchThread.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class a {
    private static volatile Executor a;

    a() {
    }

    public static Executor a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = b();
                }
            }
        }
        return a;
    }

    private static Executor b() {
        try {
            PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.lynx.fresco.a.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "lynx-fresco-dispatch-thread");
                    thread.setPriority(3);
                    return thread;
                }
            }, new ThreadPoolExecutor.AbortPolicy());
            pThreadPoolExecutor.allowCoreThreadTimeOut(true);
            return pThreadPoolExecutor;
        } catch (Throwable th) {
            Log.e("Lynx-Fresco", th.toString());
            return new Executor() { // from class: com.lynx.fresco.a.2
                @Override // java.util.concurrent.Executor
                public void execute(Runnable runnable) {
                    Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    StringBuilder sb = new StringBuilder();
                    sb.append("can not execute: ");
                    sb.append(runnable2);
                    Log.e("Lynx-Fresco", sb.toString() == null ? "known" : runnable2.getClass().getName());
                }
            };
        }
    }
}
