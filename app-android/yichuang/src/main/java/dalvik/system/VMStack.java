package dalvik.system;

import android.annotation.SystemApi;
import dalvik.annotation.optimization.FastNative;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class VMStack {
    @FastNative
    public static native int fillStackTraceElements(Thread thread, StackTraceElement[] stackTraceElementArr);

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native AnnotatedStackTraceElement[] getAnnotatedThreadStackTrace(Thread thread);

    @FastNative
    @Deprecated
    public static native ClassLoader getCallingClassLoader();

    @FastNative
    public static native ClassLoader getClosestUserClassLoader();

    @FastNative
    public static native Class<?> getStackClass2();

    @FastNative
    public static native StackTraceElement[] getThreadStackTrace(Thread thread);

    private VMStack() {
    }

    @Deprecated
    public static Class<?> getStackClass1() {
        return getStackClass2();
    }
}
