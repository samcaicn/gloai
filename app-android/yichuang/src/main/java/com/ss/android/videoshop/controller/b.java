package com.ss.android.videoshop.controller;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BasePlayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
abstract class b {
    protected f a;

    abstract void a(e eVar);

    abstract void a(k kVar);

    abstract boolean d();

    public void a(f fVar) {
        this.a = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, "com.byted.broadcast.lite");
    }

    public boolean a() {
        if (!d()) {
            return false;
        }
        this.a.a();
        k b = this.a.b();
        a(b);
        this.a.e();
        a(this.a.a(false));
        if (b.a() == 2 ? this.a.a(b.d()) : false) {
            return true;
        }
        this.a.g();
        return true;
    }

    public void b() {
        this.a.a();
        k b = this.a.b();
        a(b);
        if (b.a() == 2) {
            this.a.a(b.d());
        }
        a(this.a.a(true));
        this.a.h();
    }

    public void c() {
        this.a.f();
        this.a.g();
    }
}
