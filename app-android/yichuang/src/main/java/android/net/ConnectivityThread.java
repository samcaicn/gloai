package android.net;

import android.os.HandlerThread;
import android.os.Looper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class ConnectivityThread extends HandlerThread {
    /* renamed from: -$$Nest$smcreateInstance, reason: not valid java name */
    static /* bridge */ /* synthetic */ ConnectivityThread m23$$Nest$smcreateInstance() {
        return createInstance();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private static class Singleton {
        private static final ConnectivityThread INSTANCE = ConnectivityThread.m23$$Nest$smcreateInstance();

        private Singleton() {
        }
    }

    private ConnectivityThread() {
        super("ConnectivityThread");
    }

    private static ConnectivityThread createInstance() {
        ConnectivityThread t = new ConnectivityThread();
        t.start();
        return t;
    }

    public static ConnectivityThread get() {
        return Singleton.INSTANCE;
    }

    public static Looper getInstanceLooper() {
        return Singleton.INSTANCE.getLooper();
    }
}
