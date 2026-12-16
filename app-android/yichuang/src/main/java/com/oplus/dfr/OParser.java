package com.oplus.dfr;

import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OParser {
    public static native HashMap<String, String> nativeAnalysis(String str, String str2, String str3);

    static {
        System.loadLibrary("OParser_jni");
    }

    public static HashMap<String, String> analysis(String path, String config, String type) {
        return nativeAnalysis(path, config, type);
    }
}
