package android.view;

import android.os.IBinder;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Objects;
import libcore.util.NativeAllocationRegistry;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public abstract class SurfaceControlEdrLayerInfoListener {
    private static final NativeAllocationRegistry sRegistry = NativeAllocationRegistry.createMalloced(SurfaceControlEdrLayerInfoListener.class.getClassLoader(), nGetDestructor());
    private ArrayMap<IBinder, Runnable> mRegisteredListeners = new ArrayMap<>();

    private static native long nGetDestructor();

    private native long nRegister(IBinder iBinder);

    public abstract void onEdrInfoChanged(IBinder iBinder, ArrayList<EdrLayerInfo> arrayList);

    public void register(IBinder displayToken) {
        Objects.requireNonNull(displayToken);
        synchronized (this) {
            if (this.mRegisteredListeners.containsKey(displayToken)) {
                return;
            }
            long nativePtr = nRegister(displayToken);
            Runnable destructor = sRegistry.registerNativeAllocation(this, nativePtr);
            this.mRegisteredListeners.put(displayToken, destructor);
        }
    }

    public void unregister(IBinder displayToken) {
        Runnable destructor;
        Objects.requireNonNull(displayToken);
        synchronized (this) {
            destructor = this.mRegisteredListeners.remove(displayToken);
        }
        if (destructor != null) {
            destructor.run();
        }
    }

    public void unregisterAll() {
        ArrayMap<IBinder, Runnable> toDestroy;
        synchronized (this) {
            toDestroy = this.mRegisteredListeners;
            this.mRegisteredListeners = new ArrayMap<>();
        }
        for (Runnable destructor : toDestroy.values()) {
            destructor.run();
        }
    }
}
