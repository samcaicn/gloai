package org.chromium.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ThreadUtils {
    public static final Object a = new Object();
    public static volatile boolean b;
    public static volatile Handler c;

    public static void a() {
        if (f()) {
        } else {
            throw new IllegalStateException("Must be called on the UI thread.");
        }
    }

    public static Handler b() {
        if (c != null) {
            return c;
        }
        if (!b) {
            g(Looper.getMainLooper());
            return c;
        }
        throw new RuntimeException("Did not yet override the UI thread");
    }

    public static Looper c() {
        return b().getLooper();
    }

    public static void d(Runnable runnable) {
        PostTask.c(7, runnable);
    }

    public static void e(Runnable runnable) {
        PostTask.d(7, runnable);
    }

    public static boolean f() {
        if (b().getLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, java.lang.Runnable] */
    public static void g(Looper looper) {
        synchronized (a) {
            try {
                if (c == null) {
                    c = new Handler(looper);
                    TraceEvent.c = true;
                    if (TraceEvent.b) {
                        PostTask.d(7, new Object());
                    }
                } else if (c.getLooper() != looper) {
                    throw new RuntimeException("UI thread looper is already set to " + String.valueOf(c.getLooper()) + " (Main thread looper is " + String.valueOf(Looper.getMainLooper()) + "), cannot set to new looper " + String.valueOf(looper));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean isThreadPriorityAudio(int i) {
        if (Process.getThreadPriority(i) == -16) {
            return true;
        }
        return false;
    }

    public static void setThreadPriorityAudio(int i) {
        Process.setThreadPriority(i, -16);
    }
}
