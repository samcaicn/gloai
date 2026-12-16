package com.ss.avframework.livestreamv2.c.b.g;

import android.os.Handler;
import android.os.HandlerThread;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InteractThreadUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private static HandlerThread a;
    private static HandlerThread b;
    private static Handler c;

    /* renamed from: d, reason: collision with root package name */
    private static Handler f671d;

    public static synchronized void a() {
        synchronized (a.class) {
            if (a == null && b == null) {
                HandlerThread handlerThread = new HandlerThread("InteractWorkThread");
                a = handlerThread;
                handlerThread.start();
                c = new Handler(a.getLooper());
                HandlerThread handlerThread2 = new HandlerThread("InteractLogUploadThread");
                b = handlerThread2;
                handlerThread2.start();
                f671d = new Handler(b.getLooper());
            }
        }
    }

    public static synchronized void a(Runnable runnable) {
        synchronized (a.class) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            Handler handler = c;
            if (handler != null) {
                handler.post(runnable2);
            }
        }
    }

    public static synchronized void b(Runnable runnable) {
        synchronized (a.class) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            Handler handler = f671d;
            if (handler != null) {
                handler.post(runnable2);
            }
        }
    }

    public static synchronized void a(Runnable runnable, long j) {
        synchronized (a.class) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            Handler handler = f671d;
            if (handler != null) {
                handler.postDelayed(runnable2, j);
            }
        }
    }

    public static synchronized void c(Runnable runnable) {
        synchronized (a.class) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            if (a != null) {
                c.removeCallbacks(runnable2);
            }
        }
    }

    public static synchronized Handler b() {
        Handler handler;
        synchronized (a.class) {
            handler = c;
        }
        return handler;
    }

    public static synchronized Handler c() {
        Handler handler;
        synchronized (a.class) {
            handler = f671d;
        }
        return handler;
    }
}
