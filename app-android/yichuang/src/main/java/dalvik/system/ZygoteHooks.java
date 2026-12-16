package dalvik.system;

import android.annotation.SystemApi;
import android.icu.util.ULocale;
import java.io.FileDescriptor;
import java.lang.reflect.Method;
import java.util.Locale;
import libcore.icu.DecimalFormatData;
import libcore.icu.ICU;
import libcore.icu.SimpleDateFormatData;
import sun.util.locale.BaseLocale;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class ZygoteHooks {
    private static Method enableMemoryMappedDataMethod;
    private static boolean inZygoteProcess = true;
    private static long token;

    private static native void nativePostForkChild(long j, int i, boolean z, boolean z2, String str);

    private static native void nativePostForkSystemServer(int i);

    private static native void nativePostZygoteFork();

    private static native long nativePreFork();

    private static native boolean nativeZygoteLongSuspendOk();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void startZygoteNoThreadCreation();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native void stopZygoteNoThreadCreation();

    private ZygoteHooks() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void onBeginPreload() {
        com.android.i18n.system.ZygoteHooks.onBeginPreload();
        ICU.initializeCacheInZygote();
        DecimalFormatData.initializeCacheInZygote();
        SimpleDateFormatData.initializeCacheInZygote();
        try {
            Class<?> jacocoOfflineClass = Class.forName("org.jacoco.agent.rt.internal.Offline");
            enableMemoryMappedDataMethod = jacocoOfflineClass.getMethod("enableMemoryMappedData", new Class[0]);
        } catch (ClassNotFoundException e) {
        } catch (NoSuchMethodException e2) {
            throw new RuntimeException(e2);
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void onEndPreload() {
        com.android.i18n.system.ZygoteHooks.onEndPreload();
        FileDescriptor.in.cloneForFork();
        FileDescriptor.out.cloneForFork();
        FileDescriptor.err.cloneForFork();
    }

    private static void cleanLocaleCaches() {
        BaseLocale.cleanCache();
        Locale.cleanCache();
        new ULocale.Builder().setLanguage("en").setRegion("US").build();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void gcAndFinalize() {
        VMRuntime runtime = VMRuntime.getRuntime();
        System.gc();
        runtime.runFinalizationSync();
        cleanLocaleCaches();
        System.gc();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void preFork() {
        Daemons.stop();
        token = nativePreFork();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void postForkSystemServer(int runtimeFlags) {
        nativePostForkSystemServer(runtimeFlags);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void postForkChild(int runtimeFlags, boolean isSystemServer, boolean isChildZygote, String instructionSet) {
        nativePostForkChild(token, runtimeFlags, isSystemServer, isChildZygote, instructionSet);
        if (!isChildZygote) {
            inZygoteProcess = false;
        }
        Math.setRandomSeedInternal(System.currentTimeMillis());
        if (enableMemoryMappedDataMethod != null) {
            try {
                enableMemoryMappedDataMethod.invoke(null, new Object[0]);
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void postForkCommon() {
        nativePostZygoteFork();
        Daemons.startPostZygoteFork();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static boolean isIndefiniteThreadSuspensionSafe() {
        return nativeZygoteLongSuspendOk();
    }

    public static boolean inZygote() {
        return inZygoteProcess;
    }
}
