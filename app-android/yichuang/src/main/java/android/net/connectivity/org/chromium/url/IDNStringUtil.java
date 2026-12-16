package android.net.connectivity.org.chromium.url;

import android.net.connectivity.org.jni_zero.JNINamespace;
import java.net.IDN;

@JNINamespace("url::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class IDNStringUtil {
    private static String idnToASCII(String src) {
        try {
            return IDN.toASCII(src, 2);
        } catch (Exception e) {
            return null;
        }
    }
}
