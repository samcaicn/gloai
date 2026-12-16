package android.graphics;

import libcore.util.NativeAllocationRegistry;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class ColorFilter {
    private long mNativeInstance;

    /* renamed from: -$$Nest$smnativeGetFinalizer, reason: not valid java name */
    static /* bridge */ /* synthetic */ long m1228$$Nest$smnativeGetFinalizer() {
        return nativeGetFinalizer();
    }

    private static native long nativeGetFinalizer();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    private static class NoImagePreloadHolder {
        public static final NativeAllocationRegistry sRegistry = NativeAllocationRegistry.createMalloced(ColorFilter.class.getClassLoader(), ColorFilter.m1228$$Nest$smnativeGetFinalizer());

        private NoImagePreloadHolder() {
        }
    }

    @Deprecated
    public ColorFilter() {
    }

    long createNativeInstance() {
        return 0L;
    }

    public final synchronized long getNativeInstance() {
        if (this.mNativeInstance == 0) {
            this.mNativeInstance = createNativeInstance();
            if (this.mNativeInstance != 0) {
                NoImagePreloadHolder.sRegistry.registerNativeAllocation(this, this.mNativeInstance);
            }
        }
        return this.mNativeInstance;
    }
}
