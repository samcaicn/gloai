package com.ss.avframework.livestreamv2;

import android.opengl.Matrix;
import android.os.Handler;
import android.view.View;
import com.ss.avframework.buffer.c;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.a;
import com.ss.avframework.utils.AVLog;

/* compiled from: RenderView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class l extends com.ss.avframework.opengl.a implements c.a, p, a.InterfaceC0039a {
    protected int a;
    protected int b;
    protected q c;

    /* renamed from: g, reason: collision with root package name */
    private GlRenderDrawer f871g;
    private boolean i;
    private o j;
    private float[] k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private long p;
    private int q;
    private boolean r;
    private int[] s;

    public l(View view, boolean z) {
        this(view, null, z);
    }

    public l(View view, Handler handler, boolean z) {
        super(view, handler);
        this.i = false;
        float[] fArr = new float[16];
        this.k = fArr;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = 0L;
        this.q = 0;
        this.r = true;
        this.s = null;
        Matrix.setIdentityM(fArr, 0);
        this.j = new o();
        if (z) {
            this.c = new q(1000);
        }
    }

    @Override // com.ss.avframework.opengl.a
    public void b() {
        super.b();
        a((a.InterfaceC0039a) this);
        AVLog.f("RenderView", this + " setRenderer");
    }

    public float c() {
        q qVar = this.c;
        if (qVar != null) {
            return qVar.b();
        }
        return -1.0f;
    }

    public void a(boolean z, boolean z2) {
        if (z2) {
            this.m = z;
        } else {
            this.n = z;
        }
        this.i = true;
    }

    public void a(boolean z) {
        this.l = z;
        this.i = true;
    }

    public void d() {
        AVLog.g("RenderView", this + " onSurfaceCreated");
        this.f871g = new GlRenderDrawer();
        this.j = new o();
    }

    public void a(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.i = true;
        AVLog.g("RenderView", this + " onSurfaceChanged (" + i + "," + i2 + ")");
    }

    public void e() {
        AVLog.g("RenderView", this + " onSurfaceDestroy");
        GlRenderDrawer glRenderDrawer = this.f871g;
        if (glRenderDrawer != null) {
            glRenderDrawer.a();
            this.f871g = null;
        }
        o oVar = this.j;
        if (oVar != null) {
            oVar.a();
            this.j = null;
        }
    }

    @Override // com.ss.avframework.opengl.a, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        AVLog.g("RenderView", "RenderView released.");
        super.a();
    }
}
