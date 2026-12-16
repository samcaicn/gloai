package com.ss.avframework.livestreamv2.d;

import android.content.Context;
import android.content.res.AssetManager;
import android.opengl.GLES20;
import android.os.Handler;
import android.util.Log;
import android.view.OrientationEventListener;
import com.ss.avframework.buffer.c;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.effect.b;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.VideoProcessor;
import com.ss.avframework.livestreamv2.d.b;
import com.ss.avframework.livestreamv2.d.c;
import com.ss.avframework.livestreamv2.d.e;
import com.ss.avframework.livestreamv2.d.h;
import com.ss.avframework.livestreamv2.e;
import com.ss.avframework.livestreamv2.k.e;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.YuvConverter;
import com.ss.avframework.utils.AVLog;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: FilterManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends VideoProcessor implements c.a, e, h.c, e.b {
    private boolean A;
    private com.ss.avframework.livestreamv2.d.a.a B;
    private h C;
    private h D;
    private int E;
    private e.a F;
    private float G;
    private boolean H;
    private e.f I;
    private boolean J;
    private boolean K;
    private e.a L;
    private e.b M;
    private int N;
    private String O;
    private int P;
    private int Q;
    private int R;
    private boolean S;
    private int T;
    private int U;
    private int V;
    private int W;
    private int X;
    private int Y;
    protected boolean a;
    private c b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private com.ss.avframework.opengl.b f720d;

    /* renamed from: e, reason: collision with root package name */
    private Handler f721e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f722f;

    /* renamed from: g, reason: collision with root package name */
    private GlRenderDrawer f723g;
    private YuvConverter i;
    private com.ss.avframework.opengl.b j;
    private Handler k;
    private com.ss.avframework.effect.b l;
    private boolean m;
    private long n;
    private int o;
    private int p;
    private boolean q;
    private boolean r;
    private int s;
    private com.ss.avframework.livestreamv2.c t;
    private a u;
    private b.a v;
    private e.d w;
    private int[] x;
    private final e.a[] y;
    private boolean z;

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
    }

    public void a(JSONObject jSONObject) {
    }

    public int c() {
        return -1;
    }

    static /* synthetic */ b.a a(b bVar, b.a aVar) {
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        bVar.v = aVar2;
        return aVar2;
    }

    static /* synthetic */ com.ss.avframework.effect.b a(b bVar, com.ss.avframework.effect.b bVar2) {
        com.ss.avframework.effect.b bVar3 = (com.ss.avframework.effect.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.ss.avframework.effect.b.class, "com.byted.broadcast.lite");
        bVar.l = bVar3;
        return bVar3;
    }

    static /* synthetic */ e.d a(b bVar, e.d dVar) {
        e.d dVar2 = (e.d) ZeusTransformUtils.wrapperContextForParams(dVar, e.d.class, "com.byted.broadcast.lite");
        bVar.w = dVar2;
        return dVar2;
    }

    static {
        try {
            System.loadLibrary("effect");
        } catch (Throwable th) {
            Log.w("FilterManager", th);
        }
    }

    public static e a(com.ss.avframework.livestreamv2.c cVar, Context context, Handler handler, com.ss.avframework.effect.b bVar, AudioDeviceModule audioDeviceModule, boolean z) {
        return new b((com.ss.avframework.livestreamv2.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.avframework.livestreamv2.c.class, "com.byted.broadcast.lite"), (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), handler, (com.ss.avframework.effect.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.effect.b.class, "com.byted.broadcast.lite"), audioDeviceModule, z);
    }

    public static e b() {
        return new e() { // from class: com.ss.avframework.livestreamv2.d.b.1
            @Override // com.ss.avframework.livestreamv2.d.e
            public com.ss.avframework.effect.a a(AudioDeviceModule.AudioRenderSink audioRenderSink, int i, int i2) {
                return null;
            }

            @Override // com.ss.avframework.livestreamv2.d.e
            public void a(float f2) {
            }

            @Override // com.ss.avframework.livestreamv2.d.e
            public void a(e.c cVar) {
            }

            @Override // com.ss.avframework.livestreamv2.d.e
            public void a(e.InterfaceC0032e interfaceC0032e) {
            }

            @Override // com.ss.avframework.livestreamv2.d.e
            public void a(e.f fVar) {
            }

            @Override // com.ss.avframework.livestreamv2.d.e
            public void a(String str) {
            }

            @Override // com.ss.avframework.livestreamv2.d.e
            public void b(long j) {
            }

            @Override // com.ss.avframework.livestreamv2.d.e
            public void c(boolean z) {
            }

            @Override // com.ss.avframework.livestreamv2.d.e
            public boolean d() {
                return true;
            }

            @Override // com.ss.avframework.livestreamv2.d.e
            public void e(boolean z) {
            }

            @Override // com.ss.avframework.livestreamv2.d.e
            public boolean e() {
                return false;
            }
        };
    }

    public b(com.ss.avframework.livestreamv2.c cVar, Context context, Handler handler, com.ss.avframework.effect.b bVar, AudioDeviceModule audioDeviceModule, boolean z) {
        com.ss.avframework.livestreamv2.c cVar2 = (com.ss.avframework.livestreamv2.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.avframework.livestreamv2.c.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.ss.avframework.effect.b bVar2 = (com.ss.avframework.effect.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.effect.b.class, "com.byted.broadcast.lite");
        this.c = 4;
        this.n = 0L;
        this.o = 0;
        this.p = 0;
        this.y = new e.a[2];
        this.z = false;
        this.A = false;
        this.G = 1.0f;
        this.H = false;
        this.I = null;
        this.J = false;
        this.K = true;
        this.L = null;
        this.M = null;
        this.N = 1;
        this.O = "";
        this.P = 2;
        this.Q = -1;
        this.R = 0;
        this.S = false;
        this.T = 4;
        this.U = 10;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.f721e = handler;
        this.f722f = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        Handler handler2 = this.f721e;
        if (handler2 != null) {
            com.ss.avframework.utils.h.a(handler2, new Runnable() { // from class: com.ss.avframework.livestreamv2.d.b.2
                @Override // java.lang.Runnable
                public void run() {
                    if (GlUtil.nativeIsOpenGlThread()) {
                        return;
                    }
                    b.this.f721e = null;
                }
            });
        }
        if (this.f721e == null) {
            com.ss.avframework.opengl.b b = com.ss.avframework.utils.g.b("LiveFilterThread");
            this.f720d = b;
            b.start();
            this.f721e = this.f720d.e();
        }
        this.t = cVar2;
        this.u = new a(this, context2);
        this.w = new e.d() { // from class: com.ss.avframework.livestreamv2.d.-$$Lambda$b$e0nmnYlqM3FtktGrEddB0261_mM
            public final void onError(int i, String str) {
                b.d(i, str);
            }
        };
        com.ss.avframework.utils.h.a(this.f721e, new Runnable(this, bVar2, audioDeviceModule, z) { // from class: com.ss.avframework.livestreamv2.d.b.3
            final /* synthetic */ com.ss.avframework.effect.b a;
            final /* synthetic */ AudioDeviceModule b;
            final /* synthetic */ boolean c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ b f724d;

            {
                com.ss.avframework.effect.b bVar3 = (com.ss.avframework.effect.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.ss.avframework.effect.b.class, "com.byted.broadcast.lite");
                this.f724d = this;
                this.a = bVar3;
                this.b = audioDeviceModule;
                this.c = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.ss.avframework.effect.b bVar3 = this.a;
                if (bVar3 != null) {
                    b.a(this.f724d, bVar3);
                } else {
                    b.a(this.f724d, new EffectWrapper(this.b, this.c));
                }
                if (!this.f724d.l.b()) {
                    this.f724d.l.a();
                    b.a(this.f724d, (com.ss.avframework.effect.b) null);
                    return;
                }
                AudioDeviceModule.AudioRenderSink e2 = this.f724d.l.e();
                if (e2 != null && this.f724d.t != null) {
                    e2.a(this.f724d.t.f());
                    e2.a(this.f724d.G);
                    this.f724d.t.d().a = this.f724d.G;
                    this.f724d.t.a();
                }
                AVLog.g("FilterManager", "Using Effect info " + this.f724d.l.c() + " " + this.f724d.l.d());
                this.f724d.f723g = new GlRenderDrawer();
            }
        });
        this.b = new c(this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(int i, String str) {
        AVLog.h("FilterManager", "Effect api return error: " + i + ". Calling info: " + str);
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        if (this.r) {
            return;
        }
        boolean z = false;
        if (this.J) {
            a(false, (String) null);
        }
        AVLog.e("FilterManager", "Release filterManager " + this);
        this.r = true;
        c();
        final YuvConverter yuvConverter = this.i;
        this.i = null;
        if (yuvConverter != null) {
            Handler handler = this.k;
            if (handler != null && this.j != null) {
                z = handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.d.-$$Lambda$b$NUvGxhm_EPjQrfSKGNsYsszfgLU
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.a(YuvConverter.this);
                    }
                });
            }
            if (!z) {
                AVLog.h("FilterManager", "YuvConverter mem leak!");
            }
        }
        com.ss.avframework.opengl.b bVar = this.j;
        if (bVar != null) {
            com.ss.avframework.utils.g.a(bVar);
            this.j = null;
        }
        this.f721e.post(new AnonymousClass6());
        com.ss.avframework.opengl.b bVar2 = this.f720d;
        if (bVar2 != null) {
            com.ss.avframework.utils.g.a(bVar2);
            this.f720d = null;
        } else {
            com.ss.avframework.utils.h.a(this.f721e, new Runnable() { // from class: com.ss.avframework.livestreamv2.d.b.8
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }
        a aVar = this.u;
        if (aVar != null) {
            aVar.disable();
            this.u = null;
        }
        com.ss.avframework.livestreamv2.c cVar = this.t;
        if (cVar != null) {
            cVar.e();
            this.t = null;
        }
        if (this.I != null) {
            this.I = null;
        }
        if (this.L != null) {
            this.L = null;
        }
        super.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(YuvConverter yuvConverter) {
        yuvConverter.a();
        AVLog.g("FilterManager", "YuvConverter release");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FilterManager.java */
    /* renamed from: com.ss.avframework.livestreamv2.d.b$6, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class AnonymousClass6 implements Runnable {
        AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.c(-100, "Video catching is interrupted.");
            if (b.this.l != null) {
                b.this.l.a();
                b.this.l.a((b.a) null);
                b.a(b.this, (com.ss.avframework.effect.b) null);
                b.a aVar = b.this.v;
                if (aVar != null) {
                    aVar.a(2139095042, 0, 0, null);
                }
            }
            b.a(b.this, (b.a) null);
            b.a(b.this, new e.d() { // from class: com.ss.avframework.livestreamv2.d.-$$Lambda$b$6$EDSmC__DKewLc2FP89v-6SUzit4
                public final void onError(int i, String str) {
                    b.AnonymousClass6.a(i, str);
                }
            });
            if (b.this.f723g != null) {
                b.this.f723g.a();
                b.this.f723g = null;
            }
            if (b.this.b != null) {
                c.a a = b.this.b.a();
                while (a != null) {
                    if (a.b() != 0) {
                        AVLog.d("FilterManager", "Texture buffer(" + a.toString() + ") not release");
                    }
                    com.ss.avframework.buffer.a d2 = a.d();
                    a.c();
                    d2.e();
                    if (a.e() != null) {
                        a.e().a(a.e());
                    }
                    a = b.this.b.a();
                }
            }
            if (b.this.x != null) {
                GLES20.glDeleteTextures(b.this.x.length, b.this.x, 0);
                b.this.x = null;
            }
            b.this.g();
            if (b.this.B != null) {
                b.this.B.a();
                b.this.B = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(int i, String str) {
            AVLog.h("FilterManager", "Effect api return error: " + i + ". Calling info: " + str);
        }
    }

    public void a(final int i, final int i2, final String str, final String str2, final boolean z, final boolean z2, final String str3, final AssetManager assetManager, final Object obj) {
        this.f721e.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.d.b.9
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.e()) {
                    if (obj != null) {
                        b.this.l.a(obj);
                    }
                    if (assetManager != null) {
                        b.this.l.a(assetManager);
                    }
                    b.this.l.a(i, i2, str, str2, z, z2, str3);
                    b.a aVar = b.this.v;
                    if (aVar != null) {
                        aVar.a(2139095041, 0, 0, null);
                    }
                }
            }
        });
    }

    public void a(final boolean z) {
        this.f721e.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.d.b.10
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.e()) {
                    b.this.l.a(z);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.d.e
    public void a(e.c cVar) {
        e.c cVar2 = (e.c) ZeusTransformUtils.wrapperContextForParams(cVar, e.c.class, "com.byted.broadcast.lite");
        this.v = cVar2;
        this.f721e.post(new Runnable(this, cVar2) { // from class: com.ss.avframework.livestreamv2.d.b.4
            final /* synthetic */ e.c a;
            final /* synthetic */ b b;

            {
                e.c cVar3 = (e.c) ZeusTransformUtils.wrapperContextForParams(cVar2, e.c.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = cVar3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.b.l != null) {
                    this.b.l.a((b.a) this.a);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.d.e
    public void a(e.InterfaceC0032e interfaceC0032e) {
        this.f721e.post(new Runnable(this, (e.InterfaceC0032e) ZeusTransformUtils.wrapperContextForParams(interfaceC0032e, e.InterfaceC0032e.class, "com.byted.broadcast.lite")) { // from class: com.ss.avframework.livestreamv2.d.b.5
            final /* synthetic */ e.InterfaceC0032e a;
            final /* synthetic */ b b;

            {
                e.InterfaceC0032e interfaceC0032e2 = (e.InterfaceC0032e) ZeusTransformUtils.wrapperContextForParams(r4, e.InterfaceC0032e.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = interfaceC0032e2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.b.l != null) {
                    this.b.l.a((b.c) this.a);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.d.e
    public com.ss.avframework.effect.a a(AudioDeviceModule.AudioRenderSink audioRenderSink, int i, int i2) {
        com.ss.avframework.effect.b bVar = this.l;
        if (bVar == null || !ZeusTransformUtils.instanceOf(bVar, EffectWrapper.class)) {
            return null;
        }
        return new com.ss.avframework.livestreamv2.d.a(audioRenderSink, (EffectWrapper) ZeusTransformUtils.preCheckCast(this.l, EffectWrapper.class, "com.byted.broadcast.lite"), i, i2);
    }

    @Override // com.ss.avframework.livestreamv2.d.e
    public void b(long j) {
        com.ss.avframework.effect.b bVar = this.l;
        AudioDeviceModule.AudioRenderSink e2 = bVar != null ? bVar.e() : null;
        if (e2 != null) {
            e2.b(j & 3);
        }
    }

    @Override // com.ss.avframework.livestreamv2.d.e
    public void a(float f2) {
        com.ss.avframework.effect.b bVar = this.l;
        AudioDeviceModule.AudioRenderSink e2 = bVar != null ? bVar.e() : null;
        if (e2 != null) {
            this.G = f2;
            e2.a(f2);
        }
        com.ss.avframework.livestreamv2.c cVar = this.t;
        if (cVar != null) {
            AudioMixer.AudioMixerDescription d2 = cVar.d();
            d2.a = f2;
            cVar.a(d2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.d.e
    public void a(e.f fVar) {
        this.I = (e.f) ZeusTransformUtils.wrapperContextForParams(fVar, e.f.class, "com.byted.broadcast.lite");
    }

    public int a(boolean z, String str) {
        if (!this.K) {
            return -2;
        }
        int a2 = e() ? this.l.a(z, str) : -1;
        if (a2 == 0) {
            this.J = z;
            a(8L, this.N - 1);
            AVLog.e("FilterManager", "enableFindContour. enable = " + z);
        }
        return a2;
    }

    public void b(boolean z) {
        this.K = z;
        AVLog.e("FilterManager", "setEnableVpassEnableFindContour. enable = " + z);
    }

    @Override // com.ss.avframework.livestreamv2.d.e
    public void a(String str) {
        this.O = str;
        this.l.a(str);
    }

    @Override // com.ss.avframework.livestreamv2.d.e
    public void c(boolean z) {
        AVLog.f("FilterManager", "enable " + this.m + " -> " + z);
        this.m = z;
        if (!z) {
            f(false);
        }
        com.ss.avframework.effect.b bVar = this.l;
        AudioDeviceModule.AudioRenderSink e2 = bVar != null ? bVar.e() : null;
        if (e2 != null) {
            e2.a(!z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.d.e
    public boolean d() {
        return this.m;
    }

    public void d(boolean z) {
        this.a = z;
    }

    public void a(long j, int i) {
        this.n |= j;
        if (i >= 0 && i < this.o) {
            this.o = i;
        }
        this.o = i;
        AVLog.f("FilterManager", "enableExtData " + j + " gop " + i);
    }

    @Override // com.ss.avframework.livestreamv2.d.e
    public void e(boolean z) {
        this.q = z;
    }

    @Override // com.ss.avframework.livestreamv2.d.e
    public boolean e() {
        com.ss.avframework.effect.b bVar = this.l;
        return bVar != null && bVar.b();
    }

    @Override // com.ss.avframework.livestreamv2.d.h.c
    public void a(int i, String str) {
        b(i, str);
    }

    private void b(int i, String str) {
        c(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(final int i, final String str) {
        if (Thread.currentThread() != this.f721e.getLooper().getThread()) {
            this.f721e.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.d.b.7
                @Override // java.lang.Runnable
                public void run() {
                    b.this.c(i, str);
                }
            });
            return;
        }
        h hVar = this.C;
        if (hVar != null) {
            hVar.a(i);
            this.C = null;
        }
        h hVar2 = this.D;
        if (hVar2 != null) {
            hVar2.a(i);
            this.D = null;
        }
        e.a aVar = this.F;
        if (aVar != null) {
            if (i == 0) {
                aVar.a();
            } else {
                aVar.a(i, str);
            }
            this.F = null;
        }
        this.E = 0;
    }

    public void a(Context context, final JSONObject jSONObject) {
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (Thread.currentThread() != this.f721e.getLooper().getThread()) {
            this.f721e.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.d.-$$Lambda$b$liPx1Da9npgT-N5_oWulKgP-aSo
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.b(context2, jSONObject);
                }
            });
        } else if (this.B == null) {
            this.B = com.ss.avframework.livestreamv2.d.a.a.a(context2, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Context context, JSONObject jSONObject) {
        a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), jSONObject);
    }

    public void f(boolean z) {
        com.ss.avframework.livestreamv2.d.a.a aVar = this.B;
        if (aVar != null) {
            aVar.a(z);
        }
    }

    public JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.ss.avframework.livestreamv2.d.a.a aVar = this.B;
            if (aVar != null) {
                jSONObject.put("auto_brighten", aVar.b());
            } else {
                jSONObject.put("auto_brighten", "null");
            }
        } catch (Exception unused) {
        }
        if (jSONObject.length() <= 0) {
            return null;
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FilterManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a extends OrientationEventListener {
        final /* synthetic */ b a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(com.ss.avframework.livestreamv2.d.b r4, android.content.Context r5) {
            /*
                r3 = this;
                java.lang.String r0 = "FilterManager"
                java.lang.Class<android.content.Context> r1 = android.content.Context.class
                java.lang.String r2 = "com.byted.broadcast.lite"
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r1, r2)
                android.content.Context r5 = (android.content.Context) r5
                r3.a = r4
                r3.<init>(r5)
                boolean r4 = r3.canDetectOrientation()     // Catch: java.lang.Exception -> L21
                if (r4 == 0) goto L1b
                r3.enable()     // Catch: java.lang.Exception -> L21
                goto L28
            L1b:
                java.lang.String r4 = "Can't Detect Orientation"
                com.ss.avframework.utils.AVLog.d(r0, r4)     // Catch: java.lang.Exception -> L21
                goto L28
            L21:
                r4 = move-exception
                r5 = 6
                java.lang.String r1 = "AlbumOrientationEventListener register failed:"
                com.ss.avframework.utils.AVLog.b(r5, r0, r1, r4)
            L28:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.d.b.a.<init>(com.ss.avframework.livestreamv2.d.b, android.content.Context):void");
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            int i2;
            if (i == -1 || (i2 = (((i + 45) / 90) * 90) % MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUXER_STALL) == this.a.s) {
                return;
            }
            this.a.s = i2;
        }
    }
}
