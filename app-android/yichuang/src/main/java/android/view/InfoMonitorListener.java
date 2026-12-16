package android.view;

import android.util.Log;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public abstract class InfoMonitorListener {
    private final Executor mExecutor;
    private long mNativeListener = nativeCreate(this);

    private static native long nativeCreate(InfoMonitorListener infoMonitorListener);

    private static native void nativeDestroy(long j);

    private static native void nativeRegister(long j, int i, String str);

    private static native void nativeUnregister(long j);

    public abstract void onLayerStatus(String str);

    public InfoMonitorListener(Executor executor) {
        this.mExecutor = executor;
    }

    public void destroy() {
        if (this.mNativeListener == 0) {
            return;
        }
        unregister(this);
        nativeDestroy(this.mNativeListener);
        this.mNativeListener = 0L;
    }

    protected void finalize() throws Throwable {
        try {
            destroy();
        } finally {
            super.finalize();
        }
    }

    public static void register(InfoMonitorListener listener, int type, String message) {
        nativeRegister(listener.mNativeListener, type, message);
    }

    public static void unregister(InfoMonitorListener listener) {
        if (listener.mNativeListener == 0) {
            return;
        }
        nativeUnregister(listener.mNativeListener);
    }

    private static void dispatchonLayerStatus(final InfoMonitorListener listener, final String status) {
        Log.d("InfoMonitor onLayerStatus", status);
        listener.mExecutor.execute(new Runnable() { // from class: android.view.InfoMonitorListener$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                InfoMonitorListener.this.onLayerStatus(status);
            }
        });
    }
}
