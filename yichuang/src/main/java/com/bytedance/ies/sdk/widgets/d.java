package com.bytedance.ies.sdk.widgets;

/* compiled from: KVData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private String a;
    private Object b;

    public d(String str, Object obj) {
        this.a = str;
        this.b = obj;
    }

    public String a() {
        return this.a;
    }

    public <T> T b() {
        T t = (T) this.b;
        if (t == null) {
            return null;
        }
        return t;
    }

    public <T> T a(T t) {
        return (T) a.a(this.b, t);
    }
}
