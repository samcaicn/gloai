package android.view;

import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.HandlerThread;
import android.os.Looper;
import android.telephony.TelephonyManagerWrapper;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class OplusViewBackgroundThread extends HandlerThread {
    private static final long SLOW_DELIVERY_THRESHOLD_MS = 30000;
    private static final long SLOW_DISPATCH_THRESHOLD_MS = 10000;
    private static volatile Handler sHandler;
    private static HandlerExecutor sHandlerExecutor;
    private static volatile OplusViewBackgroundThread sInstance;

    private OplusViewBackgroundThread() {
        super("oplus.view.bg", 10);
    }

    private static void ensureThreadLocked() {
        if (sInstance == null) {
            sInstance = new OplusViewBackgroundThread();
            sInstance.start();
        }
        if (sHandler == null) {
            Looper looper = sInstance.getLooper();
            looper.setTraceTag(TelephonyManagerWrapper.NETWORK_CLASS_BITMASK_5G);
            looper.setSlowLogThresholdMs(SLOW_DISPATCH_THRESHOLD_MS, SLOW_DELIVERY_THRESHOLD_MS);
            sHandler = new Handler(sInstance.getLooper());
            sHandlerExecutor = new HandlerExecutor(sHandler);
        }
    }

    public static void init() {
        synchronized (OplusViewBackgroundThread.class) {
            if (sInstance == null) {
                sInstance = new OplusViewBackgroundThread();
                sInstance.start();
            }
        }
    }

    public static OplusViewBackgroundThread get() {
        OplusViewBackgroundThread oplusViewBackgroundThread;
        synchronized (OplusViewBackgroundThread.class) {
            ensureThreadLocked();
            oplusViewBackgroundThread = sInstance;
        }
        return oplusViewBackgroundThread;
    }

    public static Handler getHandler() {
        Handler handler;
        synchronized (OplusViewBackgroundThread.class) {
            ensureThreadLocked();
            handler = sHandler;
        }
        return handler;
    }

    public static Executor getExecutor() {
        HandlerExecutor handlerExecutor;
        synchronized (OplusViewBackgroundThread.class) {
            ensureThreadLocked();
            handlerExecutor = sHandlerExecutor;
        }
        return handlerExecutor;
    }
}
