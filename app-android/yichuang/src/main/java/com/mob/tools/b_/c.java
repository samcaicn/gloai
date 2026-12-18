package com.mob.tools.b_;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {
    private static c a = new c();
    private volatile Context b;
    private volatile a c;
    private volatile a d;
    private volatile a e;

    /* renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f288f = new AtomicBoolean(false);

    public static c a(Context context) {
        if (a.b == null && context != null) {
            a.b = context.getApplicationContext();
        }
        return a;
    }

    public void b() {
        if (this.f288f.compareAndSet(false, true)) {
            d();
            c();
            e.a(this.b);
        }
    }

    public a c() {
        if (this.c == null) {
            this.c = new i(this.b);
        }
        return this.c;
    }

    public a d() {
        if (this.d == null) {
            this.d = new g(this.b);
        }
        return this.d;
    }

    public a e() {
        if (this.e == null) {
            return c();
        }
        return this.e;
    }

    public CountDownLatch a() {
        b();
        return d.a(this.b).a();
    }

    public boolean a(a aVar) {
        this.e = aVar;
        return true;
    }
}
