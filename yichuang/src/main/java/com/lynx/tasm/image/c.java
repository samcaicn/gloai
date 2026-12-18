package com.lynx.tasm.image;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ImageConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements Cloneable {
    private float[] a;
    private b b = b.SCALE_TO_FILL;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private int f18d;

    /* renamed from: e, reason: collision with root package name */
    private int f19e;

    /* renamed from: f, reason: collision with root package name */
    private String f20f;

    /* renamed from: g, reason: collision with root package name */
    private String f21g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int[] l;
    private int m;
    private int n;
    private int o;
    private int p;
    private a q;
    private com.lynx.tasm.image.a_.a r;

    public float[] a() {
        return this.a;
    }

    public void a(float[] fArr) {
        this.a = fArr;
    }

    public void a(int[] iArr) {
        this.l = iArr;
    }

    public int[] b() {
        return this.l;
    }

    public int c() {
        return this.m;
    }

    public void a(int i) {
        this.m = i;
    }

    public int d() {
        return this.n;
    }

    public void b(int i) {
        this.n = i;
    }

    public int e() {
        return this.o;
    }

    public void c(int i) {
        this.o = i;
    }

    public int f() {
        return this.p;
    }

    public void d(int i) {
        this.p = i;
    }

    public b g() {
        return this.b;
    }

    public void a(b bVar) {
        this.b = bVar;
    }

    public int h() {
        return this.c;
    }

    public void e(int i) {
        this.c = i;
    }

    public int i() {
        return this.f18d;
    }

    public void f(int i) {
        this.f18d = i;
    }

    public int j() {
        return this.f19e;
    }

    public void g(int i) {
        this.f19e = i;
    }

    public void h(int i) {
        this.h = i;
    }

    public void i(int i) {
        this.i = i;
    }

    public void j(int i) {
        this.j = i;
    }

    public void k(int i) {
        this.k = i;
    }

    public int k() {
        return this.h;
    }

    public int l() {
        return this.i;
    }

    public int m() {
        return this.j;
    }

    public int n() {
        return this.k;
    }

    public void a(a aVar) {
        this.q = aVar;
    }

    public a o() {
        return this.q;
    }

    public void a(String str) {
        this.f20f = str;
    }

    public void b(String str) {
        this.f21g = str;
    }

    public String p() {
        return this.f21g;
    }

    public String q() {
        return this.f20f;
    }

    public void a(com.lynx.tasm.image.a_.a aVar) {
        this.r = aVar;
    }

    public com.lynx.tasm.image.a_.a r() {
        return this.r;
    }

    /* compiled from: ImageConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum b {
        ASPECT_FIT,
        ASPECT_FILL,
        SCALE_TO_FILL,
        CENTER;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: ImageConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a implements Cloneable {
        final int a;
        final int b;
        final int c;

        /* renamed from: d, reason: collision with root package name */
        final int f22d;

        public a(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.f22d = i4;
        }

        public int a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }

        public int c() {
            return this.c;
        }

        public int d() {
            return this.f22d;
        }
    }

    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public c clone() throws CloneNotSupportedException {
        return (c) ZeusTransformUtils.preCheckCast(super.clone(), c.class, "com.byted.broadcast.lite");
    }
}
