package dalvik.system;

import android.annotation.SystemApi;
import dalvik.annotation.optimization.CriticalNative;
import dalvik.annotation.optimization.FastNative;
import dalvik.system.DexFile;
import java.lang.ref.FinalizerReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class VMRuntime {
    private static final long ALLOW_TEST_API_ACCESS = 166236554;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int CODE_PATH_TYPE_PRIMARY_APK = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int CODE_PATH_TYPE_SECONDARY_DEX = 4;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int CODE_PATH_TYPE_SPLIT_APK = 2;
    private static final long HIDE_MAXTARGETSDK_P_HIDDEN_APIS = 149997251;
    private static final long HIDE_MAXTARGETSDK_Q_HIDDEN_APIS = 149994052;
    private static final long PREVENT_META_REFLECTION_BLOCKLIST_ACCESS = 142365358;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int SDK_VERSION_CUR_DEVELOPMENT = 10000;
    static HiddenApiUsageLogger hiddenApiUsageLogger;
    private static Consumer<String> nonSdkApiUsageConsumer;
    private int notifyNativeInterval;
    private static final VMRuntime THE_ONE = new VMRuntime();
    private static final Map<String, String> ABI_TO_INSTRUCTION_SET_MAP = new HashMap(16);
    private int targetSdkVersion = 10000;
    private final AtomicInteger allocationCount = new AtomicInteger(0);
    private long[] disabledCompatChanges = new long[0];

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public interface HiddenApiUsageLogger {

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public static final int ACCESS_METHOD_JNI = 2;

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public static final int ACCESS_METHOD_LINKING = 3;

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public static final int ACCESS_METHOD_NONE = 0;

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public static final int ACCESS_METHOD_REFLECTION = 1;

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        void hiddenApiUsed(int i, String str, String str2, int i2, boolean z);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    @CriticalNative
    public static native void DesupressionGC(int i);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    @CriticalNative
    public static native void SupressionGC(int i, int i2);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void bootCompleted();

    public static native DexFile.OptimizationInfo getBaseApkOptimizationInfo();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native String getCurrentInstructionSet();

    private static native int getNotifyNativeInterval();

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static native int getSdkVersionNative(int i);

    public static native boolean isBootClassPathOnDisk(String str);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native boolean isValidClassLoaderContext(String str);

    private native void nativeSetTargetHeapUtilization(float f);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void registerAppInfo(String str, String str2, String str3, String[] strArr, int i);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void registerSensitiveThread();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void resetJitCounters();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void setDedupeHiddenApiWarnings(boolean z);

    private native void setDisabledCompatChangesNative(long[] jArr);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void setProcessDataDirectory(String str);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void setProcessPackageName(String str);

    public static native void setSystemDaemonThreadPriority();

    private native void setTargetSdkVersionNative(int i);

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native long addressOf(Object obj);

    public native String bootClassPath();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native void clampGrowthLimit();

    public native String classPath();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native void clearGrowthLimit();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native void enlargeHeapGrowthLimit();

    public native long getFinalizerTimeoutMs();

    public native float getTargetHeapUtilization();

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native boolean is64Bit();

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native boolean isCheckJniEnabled();

    public native boolean isJavaDebuggable();

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native boolean isNativeDebuggable();

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native Object newNonMovableArray(Class<?> cls, int i);

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native Object newUnpaddedArray(Class<?> cls, int i);

    public native void notifyNativeAllocationsInternal();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native void notifyStartupCompleted();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native void preloadDexCaches();

    public native String[] properties();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native void registerNativeAllocation(long j);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native void registerNativeFree(long j);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native void requestConcurrentGC();

    public native void requestHeapTrim();

    public native void runHeapTasks();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native void setHiddenApiAccessLogSamplingRate(int i);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native void setHiddenApiExemptions(String[] strArr);

    public native void startHeapTaskProcessor();

    public native void stopHeapTaskProcessor();

    public native void trimHeap();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native void updateProcessState(int i);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native void updateProcessValue(int i, int i2, int i3);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native String vmInstructionSet();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public native String vmLibrary();

    public native String vmVersion();

    static {
        ABI_TO_INSTRUCTION_SET_MAP.put("armeabi", "arm");
        ABI_TO_INSTRUCTION_SET_MAP.put("armeabi-v7a", "arm");
        ABI_TO_INSTRUCTION_SET_MAP.put("x86", "x86");
        ABI_TO_INSTRUCTION_SET_MAP.put("x86_64", "x86_64");
        ABI_TO_INSTRUCTION_SET_MAP.put("arm64-v8a", "arm64");
        ABI_TO_INSTRUCTION_SET_MAP.put("arm64-v8a-hwasan", "arm64");
        ABI_TO_INSTRUCTION_SET_MAP.put("riscv64", "riscv64");
        nonSdkApiUsageConsumer = null;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setHiddenApiUsageLogger(HiddenApiUsageLogger hiddenApiUsageLogger2) {
        hiddenApiUsageLogger = hiddenApiUsageLogger2;
    }

    private static void hiddenApiUsed(int sampledValue, String appPackageName, String signature, int accessType, boolean accessDenied) {
        if (hiddenApiUsageLogger != null) {
            hiddenApiUsageLogger.hiddenApiUsed(sampledValue, appPackageName, signature, accessType, accessDenied);
        }
    }

    private VMRuntime() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static VMRuntime getRuntime() {
        return THE_ONE;
    }

    public float setTargetHeapUtilization(float newTarget) {
        float newTarget2;
        float oldTarget;
        if (newTarget <= 0.0f || newTarget >= 1.0f) {
            throw new IllegalArgumentException(newTarget + " out of range (0,1)");
        }
        if (newTarget >= 0.1f) {
            newTarget2 = newTarget;
        } else {
            newTarget2 = 0.1f;
        }
        synchronized (this) {
            oldTarget = getTargetHeapUtilization();
            nativeSetTargetHeapUtilization(newTarget2);
        }
        return oldTarget;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public synchronized void setTargetSdkVersion(int targetSdkVersion) {
        this.targetSdkVersion = targetSdkVersion;
        setTargetSdkVersionNative(this.targetSdkVersion);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public synchronized void setDisabledCompatChanges(long[] disabledCompatChanges) {
        this.disabledCompatChanges = disabledCompatChanges;
        setDisabledCompatChangesNative(this.disabledCompatChanges);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    private static class SdkVersionContainer {
        private static final int sdkVersion = VMRuntime.getSdkVersionNative(0);

        private SdkVersionContainer() {
        }
    }

    public static int getSdkVersion() {
        return SdkVersionContainer.sdkVersion;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public synchronized int getTargetSdkVersion() {
        return this.targetSdkVersion;
    }

    @Deprecated
    public long getMinimumHeapSize() {
        return 0L;
    }

    @Deprecated
    public long setMinimumHeapSize(long size) {
        return 0L;
    }

    @Deprecated
    public void gcSoftReferences() {
    }

    @Deprecated
    public void runFinalizationSync() {
        System.runFinalization();
    }

    @Deprecated
    public boolean trackExternalAllocation(long size) {
        return true;
    }

    @Deprecated
    public void trackExternalFree(long size) {
    }

    @Deprecated
    public long getExternalBytesAllocated() {
        return 0L;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    @Deprecated
    public void registerNativeAllocation(int bytes) {
        registerNativeAllocation(bytes);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    @Deprecated
    public void registerNativeFree(int bytes) {
        registerNativeFree(bytes);
    }

    public void notifyNativeAllocation() {
        int myNotifyNativeInterval = this.notifyNativeInterval;
        if (myNotifyNativeInterval == 0) {
            int notifyNativeInterval = getNotifyNativeInterval();
            this.notifyNativeInterval = notifyNativeInterval;
            myNotifyNativeInterval = notifyNativeInterval;
        }
        if (this.allocationCount.addAndGet(1) % myNotifyNativeInterval == 0) {
            notifyNativeAllocationsInternal();
        }
    }

    public static void runFinalization(long timeout) {
        try {
            FinalizerReference.finalizeAllEnqueued(timeout);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static String getInstructionSet(String abi) {
        String instructionSet = ABI_TO_INSTRUCTION_SET_MAP.get(abi);
        if (instructionSet == null) {
            throw new IllegalArgumentException("Unsupported ABI: " + abi);
        }
        return instructionSet;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static boolean is64BitInstructionSet(String instructionSet) {
        return instructionSet != null && instructionSet.contains("64");
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static boolean is64BitAbi(String abi) {
        return is64BitInstructionSet(getInstructionSet(abi));
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setNonSdkApiUsageConsumer(Consumer<String> consumer) {
        nonSdkApiUsageConsumer = consumer;
    }
}
