package com.facebook.imagepipeline.g;

import java.io.Closeable;

/* compiled from: CloseableImage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class c implements f, h, Closeable {
    protected com.facebook.d.c a;
    private boolean b = false;
    private boolean c = false;
    private boolean d = false;

    public abstract boolean c();

    public abstract void close();

    public abstract int d();

    public boolean e() {
        return false;
    }

    public i h() {
        return g.a;
    }

    @Override // com.facebook.imagepipeline.g.h
    public void i() {
        this.d = true;
        this.c = false;
        this.b = false;
    }

    public void a(e eVar) {
        this.b = eVar.e();
        this.c = eVar.g();
        this.d = eVar.i();
    }

    public com.facebook.d.c j() {
        com.facebook.d.c cVar = this.a;
        return cVar == null ? com.facebook.d.c.a : cVar;
    }

    public void finalize() throws Throwable {
        if (c()) {
            return;
        }
        com.facebook.common.d.a_.a("CloseableImage", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
