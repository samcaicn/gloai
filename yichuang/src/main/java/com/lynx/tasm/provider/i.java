package com.lynx.tasm.provider;

/* compiled from: LynxResourceResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i<T> {
    private Throwable a;
    private int b;
    private T c;

    public Throwable a() {
        return this.a;
    }

    private i(int i, Throwable th) {
        this.b = i;
        this.a = th;
    }

    private i(T t) {
        this.c = t;
    }

    public static i a(int i, Throwable th) {
        return new i(i, th);
    }

    public static <T> i<T> a(T t) {
        i<T> iVar = new i<>(t);
        ((i) iVar).b = 0;
        return iVar;
    }

    public T b() {
        return this.c;
    }

    public boolean c() {
        return this.c != null;
    }

    public int d() {
        return this.b;
    }
}
