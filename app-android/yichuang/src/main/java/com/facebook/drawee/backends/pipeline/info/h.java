package com.facebook.drawee.backends.pipeline.info;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: ImagePerfState.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {

    @Nullable
    private String a;

    @Nullable
    private String b;

    @Nullable
    private com.facebook.imagepipeline.k.b c;

    @Nullable
    private Object d;

    @Nullable
    private com.facebook.imagepipeline.g.f e;
    private boolean n;
    private long f = -1;
    private long g = -1;
    private long h = -1;
    private long i = -1;
    private long j = -1;
    private long k = -1;
    private long l = -1;
    private int m = -1;
    private int o = -1;
    private int p = -1;
    private int q = -1;
    private int r = -1;
    private long s = -1;
    private long t = -1;

    public void a() {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = -1L;
        this.h = -1L;
        this.i = -1L;
        this.j = -1L;
        this.k = -1L;
        this.l = -1L;
        this.m = 1;
        this.n = false;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = -1;
        this.s = -1L;
        this.t = -1L;
    }

    public void a(int i) {
        this.q = i;
    }

    public int b() {
        return this.q;
    }

    public void a(@Nullable String str) {
        this.a = str;
    }

    public void b(@Nullable String str) {
        this.b = str;
    }

    public void a(@Nullable com.facebook.imagepipeline.k.b bVar) {
        this.c = bVar;
    }

    public void a(@Nullable Object obj) {
        this.d = obj;
    }

    public void a(long j) {
        this.f = j;
    }

    public void b(long j) {
        this.g = j;
    }

    public void c(long j) {
        this.h = j;
    }

    public void d(long j) {
        this.i = j;
    }

    public void e(long j) {
        this.j = j;
    }

    public void f(long j) {
        this.k = j;
    }

    public void g(long j) {
        this.l = j;
    }

    public void h(long j) {
        this.s = j;
    }

    public void i(long j) {
        this.t = j;
    }

    public void b(int i) {
        this.m = i;
    }

    public void a(boolean z) {
        this.n = z;
    }

    public void a(@Nullable com.facebook.imagepipeline.g.f fVar) {
        this.e = (com.facebook.imagepipeline.g.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.g.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void c(int i) {
        this.o = i;
    }

    public void d(int i) {
        this.p = i;
    }

    public void b(boolean z) {
        this.r = z ? 1 : 2;
    }

    public e c() {
        return new e(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.r, this.s, this.t);
    }
}
