package com.bytedance.vmsdk.jsbridge;

/* compiled from: ParamWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private String a;
    private Class<? extends JSModule> b;
    private Object c;

    public String a() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }

    public Class<? extends JSModule> b() {
        return this.b;
    }

    public void a(Class<? extends JSModule> cls) {
        this.b = cls;
    }

    public Object c() {
        return this.c;
    }

    public void a(Object obj) {
        this.c = obj;
    }

    public String toString() {
        return "[" + this.b.getSimpleName() + " - " + this.a + "]";
    }
}
