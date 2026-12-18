package com.facebook.imagepipeline.common;

import android.graphics.Bitmap;
import javax.annotation.Nullable;

/* compiled from: ImageDecodeOptionsBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private boolean b;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;

    @Nullable
    private com.facebook.imagepipeline.e.c i;

    @Nullable
    private com.facebook.imagepipeline.m.a j;

    @Nullable
    private Object k;
    private int a = 100;
    private int c = com.facebook.imagepipeline.a_.b.b.b();
    private Bitmap.Config h = Bitmap.Config.ARGB_8888;

    public c a(b bVar) {
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.h = bVar.h;
        this.i = bVar.i;
        this.g = bVar.g;
        this.j = bVar.j;
        this.k = bVar.k;
        return this;
    }

    public int a() {
        return this.a;
    }

    public boolean b() {
        return this.b;
    }

    public c a(int i) {
        this.c = i;
        return this;
    }

    public int c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public boolean e() {
        return this.e;
    }

    public c a(boolean z) {
        this.e = z;
        return this;
    }

    @Nullable
    public com.facebook.imagepipeline.e.c f() {
        return this.i;
    }

    public boolean g() {
        return this.f;
    }

    public Bitmap.Config h() {
        return this.h;
    }

    public c a(Bitmap.Config config) {
        this.h = config;
        return this;
    }

    public boolean i() {
        return this.g;
    }

    @Nullable
    public com.facebook.imagepipeline.m.a j() {
        return this.j;
    }

    @Nullable
    public Object k() {
        return this.k;
    }

    public void a(@Nullable Object obj) {
        this.k = obj;
    }

    public b l() {
        return new b(this);
    }
}
