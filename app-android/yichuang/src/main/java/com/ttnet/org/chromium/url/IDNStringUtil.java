package com.ttnet.org.chromium.url;

import com.ttnet.org.chromium.base.annotations.JNINamespace;
import java.net.IDN;

@JNINamespace("url::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class IDNStringUtil {
    private static String idnToASCII(String str) {
        try {
            return IDN.toASCII(str, 2);
        } catch (Exception unused) {
            return null;
        }
    }
}
