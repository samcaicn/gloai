package android.net.connectivity.com.android.net.module.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class JniUtil {
    public static String getJniLibraryName(Package pkg) {
        String libPrefix = pkg.getName().replaceAll("\\.", "_");
        return libPrefix + "_jni";
    }
}
