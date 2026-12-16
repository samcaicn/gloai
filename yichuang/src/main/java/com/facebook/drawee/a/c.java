package com.facebook.drawee.a;

/* compiled from: RetryManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private boolean a;
    private int b;
    private int c;

    public c() {
        a();
    }

    public void a() {
        this.a = false;
        this.b = 4;
        b();
    }

    public void b() {
        this.c = 0;
    }

    public void a(boolean z) {
        this.a = z;
    }

    public boolean c() {
        return this.a && this.c < this.b;
    }

    public void d() {
        this.c++;
    }
}
