package com.lynx.jsbridge;

/* compiled from: ParamWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private String a;
    private Class<? extends LynxModule> b;
    private Object c;

    public String a() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }

    public Class<? extends LynxModule> b() {
        return this.b;
    }

    public void a(Class<? extends LynxModule> cls) {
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
