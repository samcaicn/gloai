package com.bytedance.framwork.core.fg;

/* compiled from: HttpResponseException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class d extends Exception {
    public int a;
    public String b;

    public d(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public int a() {
        return this.a;
    }
}
