package com.ss.avframework.livestreamv2.c.b;

import android.opengl.GLES20;
import android.os.Handler;
import com.ss.avframework.livestreamv2.p;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.utils.AVLog;

/* compiled from: InteractVideoSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class j implements com.ss.avframework.livestreamv2.c.b.h.g {
    private final f a;
    private final Handler b;
    private String c;

    /* renamed from: d, reason: collision with root package name */
    private com.ss.avframework.livestreamv2.d f687d;

    /* renamed from: e, reason: collision with root package name */
    private p f688e;

    /* renamed from: f, reason: collision with root package name */
    private int[] f689f;

    /* renamed from: g, reason: collision with root package name */
    private com.ss.avframework.buffer.a f690g;
    private GlRenderDrawer h;
    private boolean i;
    private boolean j;
    private boolean k;
    private long l;

    private void h() {
    }

    private void d() {
        g();
        GlRenderDrawer glRenderDrawer = this.h;
        if (glRenderDrawer != null) {
            glRenderDrawer.a();
            this.h = null;
        }
        com.ss.avframework.buffer.a aVar = this.f690g;
        if (aVar != null) {
            aVar.e();
            this.f690g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        AVLog.e("InteractVideoSink", "begin release [" + this + "]");
        this.i = true;
        this.k = false;
        this.l = 0L;
        if (this.h != null || this.f690g != null) {
            com.ss.avframework.utils.h.a(this.b, new Runnable() { // from class: com.ss.avframework.livestreamv2.c.b.-$$Lambda$j$jE7exB4D282WRO7zPBzk72nDSzw
                @Override // java.lang.Runnable
                public final void run() {
                    j.this.i();
                }
            });
        }
        p pVar = this.f688e;
        if (pVar != null) {
            pVar.a();
            this.f688e = null;
        }
        f();
        h();
        AVLog.e("InteractVideoSink", "end release [" + this + "]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        AVLog.e("InteractVideoSink", "Release Yuv texture on InteractVideoSink.");
        d();
    }

    public com.ss.avframework.livestreamv2.d b() {
        e();
        return this.f687d;
    }

    private void e() {
        com.ss.avframework.livestreamv2.c.j a;
        if (this.f687d != null || (a = this.a.a()) == null) {
            return;
        }
        com.ss.avframework.livestreamv2.d m = a.m();
        this.f687d = m;
        if (m != null) {
            m.a();
        }
    }

    private void f() {
        com.ss.avframework.livestreamv2.d dVar = this.f687d;
        if (dVar != null) {
            dVar.c();
            this.f687d.g();
            this.f687d = null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.b.h.g
    public String c() {
        return this.c;
    }

    @Override // com.ss.avframework.livestreamv2.c.b.h.g
    public void a(boolean z) {
        AVLog.e("InteractVideoSink", "render old state:" + this.j + ", new state:" + z);
        this.j = z;
    }

    private void g() {
        int[] iArr = this.f689f;
        if (iArr[0] <= 0) {
            return;
        }
        GLES20.glDeleteTextures(iArr.length, iArr, 0);
        int i = 0;
        while (true) {
            int[] iArr2 = this.f689f;
            if (i >= iArr2.length) {
                return;
            }
            iArr2[i] = 0;
            i++;
        }
    }
}
