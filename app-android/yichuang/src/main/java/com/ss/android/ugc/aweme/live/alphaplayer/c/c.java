package com.ss.android.ugc.aweme.live.alphaplayer.c;

/* compiled from: Radio.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    public float a;
    public float b;
    public float c;

    /* renamed from: d, reason: collision with root package name */
    public float f262d;

    public void a(float f2, float f3, float f4, float f5) {
        this.a = f2;
        this.b = f3;
        this.c = f4;
        this.f262d = f5;
    }

    public boolean a() {
        return (this.a == 0.0f || this.b == 0.0f || this.c == 0.0f || this.f262d == 0.0f) ? false : true;
    }

    public void b() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.f262d = 0.0f;
    }

    public String toString() {
        return this.a + " " + this.b + " " + this.c + " " + this.f262d;
    }
}
