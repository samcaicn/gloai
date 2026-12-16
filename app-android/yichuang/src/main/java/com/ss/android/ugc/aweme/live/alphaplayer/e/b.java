package com.ss.android.ugc.aweme.live.alphaplayer.e;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import com.ss.android.ugc.aweme.live.alphaplayer.c.a;
import com.ss.android.ugc.aweme.live.alphaplayer.c.c;
import com.ss.android.ugc.aweme.live.alphaplayer.e;
import com.ss.android.ugc.aweme.live.alphaplayer.e.a;
import com.ss.android.ugc.aweme.live.alphaplayer.f.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: VideoRenderer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b implements a {
    public static int a = 36197;
    private com.ss.android.ugc.aweme.live.alphaplayer.b.a A;
    private Map<String, Map<String, a.c>> B;
    private c C;
    private float[] b;
    private float[] c;

    /* renamed from: d, reason: collision with root package name */
    private float[] f298d;

    /* renamed from: e, reason: collision with root package name */
    private FloatBuffer f299e;

    /* renamed from: f, reason: collision with root package name */
    private FloatBuffer f300f;

    /* renamed from: g, reason: collision with root package name */
    private FloatBuffer f301g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private SurfaceTexture m;
    private AtomicBoolean n;
    private AtomicBoolean o;
    private AtomicInteger p;
    private a.InterfaceC0014a q;
    private e r;
    private a.d s;
    private a.C0011a t;
    private a.C0011a u;
    private a.C0011a v;
    private int w;
    private int x;
    private int y;
    private int z;

    public b(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        this.b = new float[8];
        this.c = new float[8];
        this.f298d = new float[8];
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
        this.p = new AtomicInteger(0);
        this.s = a.d.ScaleAspectFill;
        this.C = new c();
        this.r = eVar2;
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e.a
    public void a(a.b bVar) {
        this.s = bVar.b();
        this.w = bVar.g();
        this.x = bVar.h();
        this.y = bVar.i();
        this.z = bVar.j();
        if (bVar.l()) {
            this.u = bVar.f().a(bVar.g(), bVar.h());
            this.t = bVar.e().a(bVar.g(), bVar.h());
        } else {
            this.u = new a.C0011a(0.5f, 0.0f, 1.0f, 1.0f);
            this.t = new a.C0011a(0.0f, 0.0f, 0.5f, 1.0f);
        }
        this.v = new a.C0011a(0.0f, 0.0f, 1.0f, 1.0f);
        if (bVar.m()) {
            this.B = bVar.k();
        } else {
            this.B = null;
        }
        c();
        h();
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e.a
    public void a(float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        float f9 = 0.0f;
        if (f2 <= 0.0f || f3 <= 0.0f || f4 <= 0.0f || f5 <= 0.0f) {
            return;
        }
        Log.i("dzy", "measureInternal: videoWidth = " + f4 + ", videoHeight = " + f5);
        float f10 = f2 / f3;
        float f11 = f4 / f5;
        if (f10 > f11) {
            f7 = (1.0f - (f3 / (f2 / f11))) / 2.0f;
            f6 = 0.0f;
        } else {
            f6 = (1.0f - (f2 / (f3 * f11))) / 2.0f;
            f7 = 0.0f;
        }
        switch (AnonymousClass1.a[this.s.ordinal()]) {
            case 1:
                c(0.0f, 0.0f, 0.0f, 0.0f);
                return;
            case 2:
                if (f10 > f11) {
                    f9 = (1.0f - ((f3 * f11) / f2)) / 2.0f;
                    f8 = 0.0f;
                } else {
                    f8 = (1.0f - ((f2 / f11) / f3)) / 2.0f;
                }
                b(f9, f8, f9, f8);
                return;
            case 3:
                c(f6, f7, f6, f7);
                return;
            case 4:
                c(f6, 0.0f, f6, f7 * 2.0f);
                return;
            case 5:
                c(f6, f7 * 2.0f, f6, 0.0f);
                return;
            case 6:
                c(0.0f, f7, f6 * 2.0f, f7);
                return;
            case 7:
                c(f6 * 2.0f, f7, 0.0f, f7);
                return;
            case 8:
                b(0.0f, 0.0f, 0.0f, ((1.0f - ((f2 / f11) / f3)) / 2.0f) * 2.0f);
                return;
            case 9:
                b(0.0f, ((1.0f - ((f2 / f11) / f3)) / 2.0f) * 2.0f, 0.0f, 0.0f);
                return;
            case 10:
                b(0.0f, 0.0f, ((1.0f - ((f3 * f11) / f2)) / 2.0f) * 2.0f, 0.0f);
                return;
            case 11:
                b(((1.0f - ((f3 * f11) / f2)) / 2.0f) * 2.0f, 0.0f, 0.0f, 0.0f);
                return;
            default:
                return;
        }
    }

    /* compiled from: VideoRenderer.java */
    /* renamed from: com.ss.android.ugc.aweme.live.alphaplayer.e.b$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.d.values().length];
            a = iArr;
            try {
                iArr[a.d.ScaleToFill.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[a.d.ScaleAspectFitCenter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[a.d.ScaleAspectFill.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[a.d.TopFill.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[a.d.BottomFill.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[a.d.LeftFill.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[a.d.RightFill.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[a.d.TopFit.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[a.d.BottomFit.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[a.d.LeftFit.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[a.d.RightFit.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e.a
    public void a(List<com.ss.android.ugc.aweme.live.alphaplayer.c.b> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.B == null || list2 == null || list2.isEmpty()) {
            return;
        }
        this.A = new com.ss.android.ugc.aweme.live.alphaplayer.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.r.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), list2);
        if (this.r.c()) {
            Log.d("VideoRender", "init mask render");
            this.A.a();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer, com.ss.android.ugc.aweme.live.alphaplayer.d.m
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        d();
        e();
        if (this.A != null) {
            Log.d("VideoRender", "init mask render");
            this.A.a();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer, com.ss.android.ugc.aweme.live.alphaplayer.d.m
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    private void c() {
        com.ss.android.ugc.aweme.live.alphaplayer.f.b.a(this.v);
        com.ss.android.ugc.aweme.live.alphaplayer.f.b.a(this.b, this.v.a, this.v.b, this.v.c, this.v.f248d);
        FloatBuffer put = ByteBuffer.allocateDirect(this.b.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.b);
        this.f299e = put;
        put.position(0);
        com.ss.android.ugc.aweme.live.alphaplayer.f.b.a(this.c, this.u.a, this.u.b, this.u.c, this.u.f248d);
        FloatBuffer put2 = ByteBuffer.allocateDirect(this.c.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.c);
        this.f300f = put2;
        put2.position(0);
        com.ss.android.ugc.aweme.live.alphaplayer.f.b.a(this.f298d, this.t.a, this.t.b, this.t.c, this.t.f248d);
        FloatBuffer put3 = ByteBuffer.allocateDirect(this.f298d.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.f298d);
        this.f301g = put3;
        put3.position(0);
        this.C.b();
    }

    private void b(float f2, float f3, float f4, float f5) {
        if (this.f299e == null) {
            return;
        }
        this.C.a(f2, f3, f4, f5);
        com.ss.android.ugc.aweme.live.alphaplayer.f.b.a(this.b, this.v.a + (f2 * 2.0f), this.v.b - (f3 * 2.0f), this.v.c - (f4 * 2.0f), this.v.f248d + (f5 * 2.0f));
        this.f299e.position(0);
        this.f299e.put(this.b);
    }

    private void c(float f2, float f3, float f4, float f5) {
        if (this.f300f == null || this.u == null || this.f301g == null || this.t == null) {
            return;
        }
        float f6 = (1.0f - f4) - f2;
        float f7 = (1.0f - f3) - f5;
        this.C.a((-f2) / f6, (-f3) / f7, (-f4) / f6, (-f5) / f7);
        com.ss.android.ugc.aweme.live.alphaplayer.f.b.a(this.c, this.u.a + (this.u.a() * f2), this.u.b + (this.u.b() * f3), this.u.c - (this.u.a() * f4), this.u.f248d - (this.u.b() * f5));
        this.f300f.position(0);
        this.f300f.put(this.c);
        com.ss.android.ugc.aweme.live.alphaplayer.f.b.a(this.f298d, this.t.a + (f2 * this.t.a()), this.t.b + (f3 * this.t.b()), this.t.c - (f4 * this.t.a()), this.t.f248d - (f5 * this.t.b()));
        this.f301g.position(0);
        this.f301g.put(this.f298d);
    }

    private void d() {
        int a2 = d.a(d.a("video/video_vertex.sh", this.r.getResources()), d.a("video/video_frag.sh", this.r.getResources()));
        this.i = a2;
        if (a2 == 0) {
            return;
        }
        this.j = GLES20.glGetAttribLocation(a2, "aPosition");
        a("glGetAttribLocation aPosition");
        if (this.j == -1) {
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        this.k = GLES20.glGetAttribLocation(this.i, "aTextureCoord");
        a("glGetAttribLocation aTextureCoord");
        if (this.k == -1) {
            throw new RuntimeException("Could not get attrib location for aTextureCoord");
        }
        this.l = GLES20.glGetAttribLocation(this.i, "aAlphaTextureCoord");
        a("glGetAttribLocation aAlphaTextureCoord");
        if (this.l == -1) {
            throw new RuntimeException("Could not get attrib location for aAlphaTextureCoord");
        }
    }

    private void e() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i = iArr[0];
        this.h = i;
        GLES20.glBindTexture(a, i);
        a("glBindTexture textureID");
        GLES20.glTexParameterf(a, 10241, 9728.0f);
        GLES20.glTexParameterf(a, 10240, 9729.0f);
        this.m = new SurfaceTexture(this.h);
        if (Build.VERSION.SDK_INT >= 15) {
            this.m.setDefaultBufferSize(this.r.getMeasuredWidth(), this.r.getMeasuredHeight());
        }
        this.m.setOnFrameAvailableListener(this);
        Surface surface = new Surface(this.m);
        a.InterfaceC0014a interfaceC0014a = this.q;
        if (interfaceC0014a != null) {
            interfaceC0014a.a(surface);
        }
        this.n.compareAndSet(true, false);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.n.compareAndSet(false, true);
        this.r.requestRender();
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e.a
    public void a(a.InterfaceC0014a interfaceC0014a) {
        this.q = (a.InterfaceC0014a) ZeusTransformUtils.wrapperContextForParams(interfaceC0014a, a.InterfaceC0014a.class, "com.byted.broadcast.lite");
    }

    @Override // android.opengl.GLSurfaceView.Renderer, com.ss.android.ugc.aweme.live.alphaplayer.d.m
    public void onDrawFrame(GL10 gl10) {
        if (this.n.compareAndSet(true, false)) {
            try {
                this.m.updateTexImage();
            } catch (Exception unused) {
            }
        }
        GLES20.glClear(16640);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        if (!this.o.get()) {
            Log.i("Alpha#VideoRender", "onDrawFrame: clear color and finish.");
            GLES20.glFinish();
            return;
        }
        this.p.addAndGet(1);
        f();
        if (this.A != null) {
            g();
        }
        GLES20.glFinish();
    }

    private void f() {
        if (this.f299e == null || this.f300f == null || this.f301g == null) {
            Log.d("VideoRender", "setConfigParams not called");
            return;
        }
        GLES20.glUseProgram(this.i);
        a("glUseProgram");
        this.f299e.position(0);
        GLES20.glVertexAttribPointer(this.j, 2, 5126, false, 0, (Buffer) this.f299e);
        a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.j);
        a("glEnableVertexAttribArray aPositionHandle");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(a, this.h);
        this.f300f.position(0);
        GLES20.glVertexAttribPointer(this.k, 2, 5126, false, 0, (Buffer) this.f300f);
        a("glVertexAttribPointer aTextureHandle");
        GLES20.glEnableVertexAttribArray(this.k);
        a("glEnableVertexAttribArray aTextureHandle");
        this.f301g.position(0);
        GLES20.glVertexAttribPointer(this.l, 2, 5126, false, 0, (Buffer) this.f301g);
        a("glVertexAttribPointer aAlphaTextureHandle");
        GLES20.glEnableVertexAttribArray(this.l);
        a("glEnableVertexAttribArray aAlphaTextureHandle");
        GLES20.glDrawArrays(5, 0, 4);
        a("glDrawArrays");
    }

    private void g() {
        int i = this.p.get();
        int b = this.q.b();
        if (b > i + 2) {
            Log.i("VideoRender", "lose Frame: current frame = " + b + "; render frame = " + i);
            this.p.set(b);
            i = b;
        }
        Log.i("VideoRender", "curFrame = " + i);
        Map<String, Map<String, a.c>> map = this.B;
        if (map == null) {
            return;
        }
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(map.get(String.valueOf(i)), Map.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            Log.i("VideoRender", "no current frame");
            return;
        }
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            com.ss.android.ugc.aweme.live.alphaplayer.b.a aVar = this.A;
            if (aVar != null) {
                aVar.a(this.h, this.w, this.x, this.y, this.z, this.C, i, b, (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (a.c) ZeusTransformUtils.preCheckCast(entry.getValue(), a.c.class, "com.byted.broadcast.lite"));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e.a
    public void a() {
        this.p.set(0);
        this.o.compareAndSet(false, true);
        Log.i("VideoRender", "onFirstFrame:    canDraw = " + this.o.get());
        this.r.requestRender();
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e.a
    public void b() {
        this.o.compareAndSet(true, false);
        Log.i("VideoRender", "onCompletion:   canDraw = " + this.o.get());
        this.r.requestRender();
        h();
        this.B = null;
    }

    private void h() {
        Log.d("VideoRender", "reset mask render");
        com.ss.android.ugc.aweme.live.alphaplayer.b.a aVar = this.A;
        if (aVar != null) {
            aVar.b();
            this.A = null;
        }
    }

    private void a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Log.e("VideoRender", str + ": glError " + glGetError);
        }
    }
}
