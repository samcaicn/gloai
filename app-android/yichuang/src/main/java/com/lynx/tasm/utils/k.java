package com.lynx.tasm.utils;

import android.os.Handler;
import android.os.Looper;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UIThreadUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class k {
    private static Handler a;

    public static boolean a() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void b() {
        com.lynx.tasm.base.b.a(a(), "Expected to run on UI thread!");
    }

    public static void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        synchronized (k.class) {
            if (a == null) {
                a = new Handler(Looper.getMainLooper());
            }
        }
        a.post(runnable2);
    }

    public static void b(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (a()) {
            runnable2.run();
        } else {
            a(runnable2);
        }
    }

    public static void a(Runnable runnable, Object obj, long j) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        synchronized (k.class) {
            if (a == null) {
                a = new Handler(Looper.getMainLooper());
            }
        }
        a.postAtTime(runnable2, obj, j);
    }

    public static void a(Runnable runnable, Object obj) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        synchronized (k.class) {
            if (a == null) {
                a = new Handler(Looper.getMainLooper());
            }
        }
        a.removeCallbacks(runnable2, obj);
    }
}
