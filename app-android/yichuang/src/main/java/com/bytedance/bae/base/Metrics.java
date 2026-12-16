package com.bytedance.bae.base;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Metrics {
    public final Map<String, Object> a = new HashMap();

    private static native void nativeEnable();

    private static native Metrics nativeGetAndReset();

    Metrics() {
    }
}
