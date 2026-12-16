package com.lynx.tasm;

import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.ReadableArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxGetUIResult {
    private final int a;
    private final JavaOnlyArray b;
    private final String c;

    private LynxGetUIResult(JavaOnlyArray javaOnlyArray, int i, String str) {
        this.b = javaOnlyArray;
        this.a = i;
        this.c = str;
    }

    public boolean a() {
        return this.a == 0;
    }

    public ReadableArray b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public String d() {
        return this.c;
    }

    private static LynxGetUIResult create(JavaOnlyArray javaOnlyArray, int i, String str) {
        return new LynxGetUIResult(javaOnlyArray, i, str);
    }
}
