package android.net.connectivity.org.chromium.net;

import android.net.connectivity.org.jni_zero.JNINamespace;

@JNINamespace("net")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class GURLUtils {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface Natives {
        String getOrigin(String str);
    }

    public static String getOrigin(String url) {
        return GURLUtilsJni.get().getOrigin(url);
    }
}
