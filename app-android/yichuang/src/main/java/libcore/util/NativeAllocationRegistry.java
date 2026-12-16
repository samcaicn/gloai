package libcore.util;

import android.annotation.SystemApi;
import dalvik.system.VMRuntime;
import java.lang.ref.Reference;
import sun.misc.Cleaner;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class NativeAllocationRegistry {
    private static final long DEFAULT_SIZE = 98;
    private static final long IS_MALLOCED = 1;
    private final ClassLoader classLoader;
    private final long freeFunction;
    private final long size;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void applyFreeFunction(long j, long j2);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static NativeAllocationRegistry createNonmalloced(ClassLoader classLoader, long freeFunction, long size) {
        return new NativeAllocationRegistry(classLoader, freeFunction, size, false);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static NativeAllocationRegistry createMalloced(ClassLoader classLoader, long freeFunction, long size) {
        return new NativeAllocationRegistry(classLoader, freeFunction, size, true);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static NativeAllocationRegistry createMalloced(ClassLoader classLoader, long freeFunction) {
        return new NativeAllocationRegistry(classLoader, freeFunction, DEFAULT_SIZE, true);
    }

    private NativeAllocationRegistry(ClassLoader classLoader, long freeFunction, long size, boolean mallocAllocation) {
        if (size < 0) {
            throw new IllegalArgumentException("Invalid native allocation size: " + size);
        }
        this.classLoader = classLoader;
        this.freeFunction = freeFunction;
        this.size = mallocAllocation ? IS_MALLOCED | size : (-2) & size;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public NativeAllocationRegistry(ClassLoader classLoader, long freeFunction, long size) {
        this(classLoader, freeFunction, size, size == 0);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public Runnable registerNativeAllocation(Object referent, long nativePtr) {
        if (referent == null) {
            throw new IllegalArgumentException("referent is null");
        }
        if (nativePtr == 0) {
            throw new IllegalArgumentException("nativePtr is null");
        }
        try {
            CleanerThunk thunk = new CleanerThunk();
            Cleaner cleaner = Cleaner.create(referent, thunk);
            CleanerRunner result = new CleanerRunner(cleaner);
            registerNativeAllocation(this.size);
            thunk.setNativePtr(nativePtr);
            Reference.reachabilityFence(referent);
            return result;
        } catch (VirtualMachineError vme) {
            applyFreeFunction(this.freeFunction, nativePtr);
            throw vme;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    private class CleanerThunk implements Runnable {
        private long nativePtr = 0;

        public CleanerThunk() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.nativePtr != 0) {
                NativeAllocationRegistry.applyFreeFunction(NativeAllocationRegistry.this.freeFunction, this.nativePtr);
                NativeAllocationRegistry.registerNativeFree(NativeAllocationRegistry.this.size);
            }
        }

        public void setNativePtr(long nativePtr) {
            this.nativePtr = nativePtr;
        }

        public String toString() {
            return super.toString() + "(freeFunction = 0x" + Long.toHexString(NativeAllocationRegistry.this.freeFunction) + ", nativePtr = 0x" + Long.toHexString(this.nativePtr) + ", size = " + NativeAllocationRegistry.this.size + ")";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    private static class CleanerRunner implements Runnable {
        private final Cleaner cleaner;

        public CleanerRunner(Cleaner cleaner) {
            this.cleaner = cleaner;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.cleaner.clean();
        }
    }

    private static void registerNativeAllocation(long size) {
        VMRuntime runtime = VMRuntime.getRuntime();
        if ((IS_MALLOCED & size) == 0) {
            runtime.registerNativeAllocation(size);
        } else if (size >= 300000) {
            runtime.notifyNativeAllocationsInternal();
        } else {
            runtime.notifyNativeAllocation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void registerNativeFree(long size) {
        if ((IS_MALLOCED & size) == 0) {
            VMRuntime.getRuntime().registerNativeFree(size);
        }
    }
}
