package com.bytedance.ies.web.jsbridge2;

/* compiled from: Lazy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class ab<T> {
    private volatile boolean a = false;
    private volatile boolean b = false;
    private T c;

    public abstract T b();

    public T c() {
        if (this.c != null || this.a) {
            return this.c;
        }
        return a();
    }

    private T a() {
        if (this.b) {
            return this.c;
        }
        synchronized (this) {
            if (this.b) {
                return this.c;
            }
            this.c = b();
            this.b = true;
            return this.c;
        }
    }
}
