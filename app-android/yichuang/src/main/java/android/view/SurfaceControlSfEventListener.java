package android.view;

import android.util.Slog;
import libcore.util.NativeAllocationRegistry;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class SurfaceControlSfEventListener {
    private static final String TAG = "OplusSurfaceflingerEvent";
    private long mNativeListener;

    private static native long nativeCreate(SurfaceControlSfEventListener surfaceControlSfEventListener);

    private static native long nativeGetFinalizer();

    private static native void nativeRegister(long j);

    private static native void nativeUnregister(long j);

    public abstract void onOplusSurfaceflingerEvent(int i, int[] iArr);

    public SurfaceControlSfEventListener() {
        NativeAllocationRegistry registry = NativeAllocationRegistry.createMalloced(SurfaceControlSfEventListener.class.getClassLoader(), nativeGetFinalizer());
        this.mNativeListener = nativeCreate(this);
        registry.registerNativeAllocation(this, this.mNativeListener);
    }

    public void register() {
        Slog.d(TAG, "register OplusSurfaceflingerEvent");
        nativeRegister(this.mNativeListener);
    }

    public void unregister() {
        nativeUnregister(this.mNativeListener);
    }
}
