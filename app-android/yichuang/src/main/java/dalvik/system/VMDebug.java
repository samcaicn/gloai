package dalvik.system;

import android.annotation.SystemApi;
import dalvik.annotation.optimization.FastNative;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class VMDebug {
    private static final int KIND_ALLOCATED_BYTES = 2;
    private static final int KIND_ALLOCATED_OBJECTS = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int KIND_ALL_COUNTS = -1;
    private static final int KIND_CLASS_INIT_COUNT = 32;
    private static final int KIND_CLASS_INIT_TIME = 64;
    private static final int KIND_EXT_ALLOCATED_BYTES = 8192;
    private static final int KIND_EXT_ALLOCATED_OBJECTS = 4096;
    private static final int KIND_EXT_FREED_BYTES = 32768;
    private static final int KIND_EXT_FREED_OBJECTS = 16384;
    private static final int KIND_FREED_BYTES = 8;
    private static final int KIND_FREED_OBJECTS = 4;
    private static final int KIND_GC_INVOCATIONS = 16;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int KIND_GLOBAL_ALLOCATED_BYTES = 2;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int KIND_GLOBAL_ALLOCATED_OBJECTS = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int KIND_GLOBAL_CLASS_INIT_COUNT = 32;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int KIND_GLOBAL_CLASS_INIT_TIME = 64;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int KIND_GLOBAL_FREED_BYTES = 8;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int KIND_GLOBAL_FREED_OBJECTS = 4;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int KIND_GLOBAL_GC_INVOCATIONS = 16;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int KIND_THREAD_ALLOCATED_BYTES = 131072;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int KIND_THREAD_ALLOCATED_OBJECTS = 65536;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int KIND_THREAD_GC_INVOCATIONS = 1048576;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int TRACE_COUNT_ALLOCS = 1;
    private static final HashMap<String, Integer> runtimeStatsMap = new HashMap<>();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void addApplication(String str);

    public static native void allowHiddenApiReflectionFrom(Class<?> cls);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native long countInstancesOfClass(Class cls, boolean z);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native long[] countInstancesOfClasses(Class[] clsArr, boolean z);

    private static native void dumpHprofData(String str, int i) throws IOException;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void dumpHprofDataDdms();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void dumpReferenceTables();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native int getAllocCount(int i);

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native int getLoadedClassCount();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native int getMethodTracingMode();

    private static native String getRuntimeStatInternal(int i);

    private static native String[] getRuntimeStatsInternal();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native String[] getVmFeatureList();

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native boolean isDebuggerConnected();

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native boolean isDebuggingEnabled();

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native long lastDebuggerActivity();

    private static native void nativeAttachAgent(String str, ClassLoader classLoader) throws IOException;

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void printLoadedClasses(int i);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void removeApplication(String str);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void resetAllocCount(int i);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void setAllocTrackerStackDepth(int i);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void setCurrentProcessName(String str);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void setUserId(int i);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void setWaitingForDebugger(boolean z);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void startAllocCounting();

    private static native void startMethodTracingDdmsImpl(int i, int i2, boolean z, int i3);

    private static native void startMethodTracingFd(String str, int i, int i2, int i3, boolean z, int i4, boolean z2);

    private static native void startMethodTracingFilename(String str, int i, int i2, boolean z, int i3);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void stopAllocCounting();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void stopMethodTracing();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void suspendAllAndSendVmStart();

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native long threadCpuTimeNanos();

    private VMDebug() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void startMethodTracing(String traceFileName, int bufferSize, int flags, boolean samplingEnabled, int intervalUs) {
        startMethodTracingFilename(traceFileName, checkBufferSize(bufferSize), flags, samplingEnabled, intervalUs);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void startMethodTracing(String traceFileName, FileDescriptor fd, int bufferSize, int flags, boolean samplingEnabled, int intervalUs, boolean streamingOutput) {
        if (fd == null) {
            throw new NullPointerException("fd == null");
        }
        startMethodTracingFd(traceFileName, fd.getInt$(), checkBufferSize(bufferSize), flags, samplingEnabled, intervalUs, streamingOutput);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void startMethodTracingDdms(int bufferSize, int flags, boolean samplingEnabled, int intervalUs) {
        startMethodTracingDdmsImpl(checkBufferSize(bufferSize), flags, samplingEnabled, intervalUs);
    }

    private static int checkBufferSize(int bufferSize) {
        if (bufferSize == 0) {
            bufferSize = 8388608;
        }
        if (bufferSize < 1024) {
            throw new IllegalArgumentException("buffer size < 1024: " + bufferSize);
        }
        return bufferSize;
    }

    @Deprecated
    public static int setAllocationLimit(int limit) {
        return -1;
    }

    @Deprecated
    public static int setGlobalAllocationLimit(int limit) {
        return -1;
    }

    @Deprecated
    public static void startInstructionCounting() {
    }

    @Deprecated
    public static void stopInstructionCounting() {
    }

    @Deprecated
    public static void getInstructionCount(int[] counts) {
    }

    @Deprecated
    public static void resetInstructionCount() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void dumpHprofData(String filename) throws IOException {
        if (filename == null) {
            throw new NullPointerException("filename == null");
        }
        dumpHprofData(filename, (FileDescriptor) null);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void dumpHprofData(String fileName, FileDescriptor fd) throws IOException {
        dumpHprofData(fileName, fd != null ? fd.getInt$() : -1);
    }

    static {
        runtimeStatsMap.put("art.gc.gc-count", 0);
        runtimeStatsMap.put("art.gc.gc-time", 1);
        runtimeStatsMap.put("art.gc.bytes-allocated", 2);
        runtimeStatsMap.put("art.gc.bytes-freed", 3);
        runtimeStatsMap.put("art.gc.blocking-gc-count", 4);
        runtimeStatsMap.put("art.gc.blocking-gc-time", 5);
        runtimeStatsMap.put("art.gc.gc-count-rate-histogram", 6);
        runtimeStatsMap.put("art.gc.blocking-gc-count-rate-histogram", 7);
        runtimeStatsMap.put("art.gc.objects-allocated", 8);
        runtimeStatsMap.put("art.gc.total-time-waiting-for-gc", 9);
        runtimeStatsMap.put("art.gc.pre-oome-gc-count", 10);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static String getRuntimeStat(String statName) {
        if (statName == null) {
            throw new NullPointerException("statName == null");
        }
        Integer statId = runtimeStatsMap.get(statName);
        if (statId != null) {
            return getRuntimeStatInternal(statId.intValue());
        }
        return null;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static Map<String, String> getRuntimeStats() {
        HashMap<String, String> map = new HashMap<>();
        String[] values = getRuntimeStatsInternal();
        for (String name : runtimeStatsMap.keySet()) {
            int id = runtimeStatsMap.get(name).intValue();
            String value = values[id];
            map.put(name, value);
        }
        return map;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void attachAgent(String agent, ClassLoader classLoader) throws IOException {
        nativeAttachAgent(agent, classLoader);
    }
}
