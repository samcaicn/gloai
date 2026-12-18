package glide.a_.c_;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.os.OplusManager;
import com.LanSongSDK.box.LSOAIMattingType;
import com.LanSongSDK.box.LSOGreenMattingType;
import com.LanSongSDK.box.LSOLayerPosition;
import com.LanSongSDK.box.LSOScaleType;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class o {
    public r0 B;
    public int C;
    public int D;
    public int F;
    public int G;
    public boolean H;
    public l2 I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f75486J;
    public boolean K;
    public boolean L;
    public AtomicBoolean M;
    public AtomicInteger N;
    public boolean O;
    public boolean P;
    public float Q;
    public Object R;
    public List<c0> S;
    public List<c0> T;
    public List<c0> U;
    public boolean V;
    public c0 W;
    public q X;
    public int Y;
    public AtomicBoolean Z;

    /* renamed from: a, reason: collision with root package name */
    public int f75487a;
    public o4 a0;
    public o b0;

    /* renamed from: c, reason: collision with root package name */
    public Context f75489c;
    public c0 c0;
    public Object d0;
    public Bitmap e0;
    public int f0;
    public boolean g0;

    /* renamed from: h, reason: collision with root package name */
    public int f75494h;

    /* renamed from: i, reason: collision with root package name */
    public int f75495i;

    /* renamed from: j, reason: collision with root package name */
    public int f75496j;

    /* renamed from: k, reason: collision with root package name */
    public int f75497k;

    /* renamed from: l, reason: collision with root package name */
    public int f75498l;

    /* renamed from: m, reason: collision with root package name */
    public int f75499m;

    /* renamed from: n, reason: collision with root package name */
    public long f75500n;

    /* renamed from: q, reason: collision with root package name */
    public float f75503q;

    /* renamed from: r, reason: collision with root package name */
    public float f75504r;

    /* renamed from: s, reason: collision with root package name */
    public float f75505s;

    /* renamed from: t, reason: collision with root package name */
    public float f75506t;
    public float u;
    public float v;
    public float w;
    public int y;
    public boolean z;

    /* renamed from: b, reason: collision with root package name */
    public LSOScaleType f75488b = LSOScaleType.NONE;

    /* renamed from: d, reason: collision with root package name */
    public w f75490d = null;

    /* renamed from: e, reason: collision with root package name */
    public g f75491e = null;

    /* renamed from: f, reason: collision with root package name */
    public w f75492f = null;

    /* renamed from: g, reason: collision with root package name */
    public String f75493g = null;

    /* renamed from: o, reason: collision with root package name */
    public long f75501o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f75502p = "(null)";
    public AtomicBoolean x = new AtomicBoolean(false);
    public LSOLayerPosition A = LSOLayerPosition.NONE;
    public AtomicBoolean E = new AtomicBoolean(true);

    public o(int i2, Context context) {
        this.f75487a = 0;
        new AtomicBoolean(false);
        this.F = -1;
        this.G = -1;
        this.H = false;
        this.f75486J = false;
        this.M = new AtomicBoolean(false);
        this.N = new AtomicInteger(0);
        this.Q = 1.0f;
        this.R = new Object();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.V = false;
        this.W = null;
        this.X = null;
        this.Y = -1;
        this.Z = new AtomicBoolean(false);
        LSOAIMattingType lSOAIMattingType = LSOAIMattingType.NONE;
        LSOGreenMattingType lSOGreenMattingType = LSOGreenMattingType.NONE;
        this.c0 = null;
        this.d0 = new Object();
        this.e0 = null;
        this.f0 = 0;
        this.g0 = false;
        this.f75487a = i2;
        this.f75489c = context;
    }

    public boolean A() {
        return true;
    }

    public boolean B() {
        return this.f75491e == null;
    }

    public final void C() {
        this.H = false;
    }

    public final void D() {
        w wVar = this.f75490d;
        if (wVar != null) {
            if (this.f75486J) {
                wVar.a(this.K, this.L);
            } else {
                wVar.f();
            }
        }
    }

    public final void E() {
        w wVar = this.f75490d;
        if (wVar != null) {
            wVar.e();
        }
    }

    public final boolean F() {
        if (B()) {
            s.c(G() + "LSOCamLayer drawOnGPU error. has released...");
            return false;
        }
        if (this.N.get() != 4) {
            return true;
        }
        if (this.M.get()) {
            this.M.set(false);
        }
        return false;
    }

    public final String G() {
        int i2 = this.f75487a;
        if (i2 == 1) {
            return "BITMAP";
        }
        if (i2 == 2) {
            return "MV";
        }
        if (i2 == 3) {
            return "GIF";
        }
        if (i2 == 4) {
            return "VIDEO";
        }
        if (i2 == 5) {
            return OplusManager.CAMERA_TAG;
        }
        if (i2 == 6) {
            return "YUV";
        }
        if (i2 == 9) {
            return "SURFACE";
        }
        if (i2 == 10) {
            return "PLAYER";
        }
        if (i2 == 11) {
            return "RGBA";
        }
        if (i2 == 12) {
            return "COPY_LAYER";
        }
        if (i2 == 13) {
            return "LAYER_TYPE_BG_VIDEO";
        }
        if (i2 == 14) {
            return "LAYER_TYPE_BG_BITMAP";
        }
        if (i2 == 15) {
            return "LAYER_TYPE_GREEN_VIDEO";
        }
        return "unknown type(value=" + this.f75487a + ")";
    }

    public void H() {
    }

    public void I() {
        this.f75498l = this.C;
        this.f75499m = this.D;
    }

    public void J(glide.a_.b_.c cVar) {
        List<c0> list;
        c0 c0Var;
        synchronized (this.R) {
            if (this.U.size() > 0) {
                this.T.addAll(this.U);
                this.U.clear();
            }
            if (cVar != null) {
                if (cVar instanceof glide.a_.b_.d) {
                    glide.a_.b_.d dVar = (glide.a_.b_.d) cVar;
                    this.S.add(new c0(this.f75489c, dVar.t()));
                    list = this.S;
                    c0Var = new c0(this.f75489c, dVar.u());
                } else if (cVar instanceof glide.a_.b_.b) {
                    glide.a_.b_.b bVar = (glide.a_.b_.b) cVar;
                    this.S.add(new c0(this.f75489c, bVar.t()));
                    list = this.S;
                    c0Var = new c0(this.f75489c, bVar.u());
                } else {
                    list = this.S;
                    c0Var = new c0(this.f75489c, cVar);
                }
                list.add(c0Var);
            }
        }
    }

    public void K(int i2) {
        q qVar = this.X;
        if (qVar != null) {
            qVar.g(i2);
        } else {
            s.d("setGreenMattingLevel error. green matting object is null");
        }
    }

    public void L(LSOGreenMattingType lSOGreenMattingType) {
        int i2 = this.f75487a;
        if (i2 == 2 || i2 == 3) {
            s.d("setGreenMattingType error. " + G() + " not support green matting");
            return;
        }
        synchronized (this.R) {
            if (lSOGreenMattingType == LSOGreenMattingType.RED_MATTING || lSOGreenMattingType == LSOGreenMattingType.GREEN_MATTING || lSOGreenMattingType == LSOGreenMattingType.BLUE_MATTING) {
                if (this.X == null) {
                    this.X = new q();
                }
                this.X.l(lSOGreenMattingType);
                this.Z.set(true);
            } else {
                i();
            }
        }
    }

    public void M(boolean z, boolean z2) {
        g gVar = this.f75491e;
        if (gVar != null) {
            this.O = z;
            this.P = z2;
            gVar.e(z, z2);
        }
    }

    public void N(boolean z) {
        this.x.set(z);
    }

    public void O(float f2) {
        q qVar = this.X;
        if (qVar != null) {
            qVar.j(f2);
        }
    }

    public void P(String str) {
        this.f75502p = str;
    }

    public void Q(float f2) {
        g gVar = this.f75491e;
        if (gVar != null) {
            this.Q = f2;
            gVar.f(f2);
        }
    }

    public void R(float f2, float f3) {
        g gVar = this.f75491e;
        if (gVar != null) {
            this.v = f2;
            this.w = f3;
            this.A = LSOLayerPosition.NONE;
            gVar.g(f2, this.f75497k - f3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void S(com.LanSongSDK.box.LSOLayerPosition r7) {
        /*
            r6 = this;
            int r0 = r6.f75497k
            float r1 = (float) r0
            r6.A = r7
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.LEFT_TOP
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1
            if (r7 != r2) goto L15
            float r7 = r6.f75505s
        Lf:
            float r3 = r7 / r4
        L11:
            float r7 = r6.f75506t
        L13:
            float r7 = r7 / r4
            goto L6e
        L15:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.LEFT_BOTTOM
            if (r7 != r2) goto L23
            float r7 = r6.f75505s
        L1b:
            float r3 = r7 / r4
        L1d:
            float r7 = r6.f75506t
            float r7 = r7 / r4
            float r7 = r1 - r7
            goto L6e
        L23:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.RIGHT_TOP
            if (r7 != r2) goto L30
            int r7 = r6.f75496j
            float r7 = (float) r7
            float r1 = r6.f75505s
            float r1 = r1 / r4
            float r3 = r7 - r1
            goto L11
        L30:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.RIGHT_BOTTOM
            if (r7 != r2) goto L3d
            int r7 = r6.f75496j
            float r7 = (float) r7
            float r2 = r6.f75505s
            float r2 = r2 / r4
            float r3 = r7 - r2
            goto L1d
        L3d:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.LEFT
            if (r7 != r2) goto L47
            float r7 = r6.f75505s
        L43:
            float r3 = r7 / r4
        L45:
            float r7 = (float) r0
            goto L13
        L47:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.RIGHT
            if (r7 != r2) goto L54
            int r7 = r6.f75496j
            float r7 = (float) r7
            float r1 = r6.f75505s
            float r1 = r1 / r4
            float r3 = r7 - r1
            goto L45
        L54:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.TOP
            if (r7 != r2) goto L5c
            int r7 = r6.f75496j
            float r7 = (float) r7
            goto Lf
        L5c:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.BOTTOM
            if (r7 != r2) goto L64
            int r7 = r6.f75496j
            float r7 = (float) r7
            goto L1b
        L64:
            com.LanSongSDK.box.LSOLayerPosition r1 = com.LanSongSDK.box.LSOLayerPosition.CENTER
            if (r7 != r1) goto L6c
            int r7 = r6.f75496j
            float r7 = (float) r7
            goto L43
        L6c:
            r5 = 0
            r7 = 0
        L6e:
            if (r5 == 0) goto L7d
            r6.v = r3
            r6.w = r7
            glide.a_.c_.g r1 = r6.f75491e
            if (r1 == 0) goto L7d
            float r0 = (float) r0
            float r0 = r0 - r7
            r1.g(r3, r0)
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.a_.c_.o.S(com.LanSongSDK.box.LSOLayerPosition):void");
    }

    public void T(int i2, int i3) {
        this.C = this.f75498l;
        this.D = this.f75499m;
        this.f75498l = i2;
        this.f75499m = i3;
    }

    public void U(float f2) {
        this.u = f2;
        while (f2 >= 360.0f) {
            f2 -= 360.0f;
        }
        while (f2 < 0.0f) {
            f2 += 360.0f;
        }
        g gVar = this.f75491e;
        if (gVar != null) {
            gVar.c(f2);
        }
    }

    public void V(LSOScaleType lSOScaleType) {
        this.f75488b = lSOScaleType;
        this.z = false;
        l2 n2 = lSOScaleType == LSOScaleType.VIDEO_SCALE_TYPE ? c5.n(this.f75494h, this.f75495i, this.f75496j, this.f75497k) : lSOScaleType == LSOScaleType.CROP_FILL_COMPOSITION ? c5.d(this.f75494h, this.f75495i, this.f75496j, this.f75497k) : lSOScaleType == LSOScaleType.PIP_TYPE ? c5.k(this.f75494h, this.f75495i, this.f75496j, this.f75497k) : lSOScaleType == LSOScaleType.FILL_COMPOSITION ? new l2(this.f75496j, this.f75497k) : new l2(this.f75494h, this.f75495i);
        float f2 = n2.f75407a;
        this.f75505s = f2;
        float f3 = n2.f75408b;
        this.f75506t = f3;
        g gVar = this.f75491e;
        if (gVar != null) {
            gVar.d(f2, f3);
        }
    }

    public void W(float f2, float f3) {
        g gVar = this.f75491e;
        if (gVar != null) {
            this.z = true;
            this.f75488b = LSOScaleType.NONE;
            gVar.d(f2, f3);
            this.f75503q = f2;
            this.f75504r = f3;
            this.f75505s = f2;
            this.f75506t = f3;
        }
    }

    public int a() {
        if (this.f75491e == null) {
            this.f75491e = new g(this.f75494h, this.f75495i, this.f75496j, this.f75497k);
        }
        this.f75490d.c(this.f75498l, this.f75499m);
        s.c("create one layer. type is:" + G() + " path:" + t() + " size:" + u() + " x " + s());
        return 0;
    }

    public final void b(int i2) {
        this.F = i2;
        this.G = i2;
    }

    public final void c(int i2, int i3, int i4, int i5) {
        this.f75496j = i2;
        this.f75497k = i3;
        this.v = i2 / 2.0f;
        this.w = i3 / 2.0f;
        this.f75498l = i4;
        this.f75499m = i5;
        if (this.f75491e == null) {
            this.f75491e = new g(this.f75494h, this.f75495i, i2, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(int r3, int r4, java.lang.String r5) {
        /*
            r2 = this;
            r2.f75494h = r3
            r2.f75495i = r4
            r2.f75493g = r5
            float r3 = (float) r3
            r2.f75503q = r3
            float r3 = (float) r4
            r2.f75504r = r3
            glide.a_.c_.g r3 = r2.f75491e
            if (r3 == 0) goto L13
            r3.b()
        L13:
            glide.a_.c_.g r3 = new glide.a_.c_.g
            int r4 = r2.f75494h
            int r5 = r2.f75495i
            int r0 = r2.f75496j
            int r1 = r2.f75497k
            r3.<init>(r4, r5, r0, r1)
            r2.f75491e = r3
            com.LanSongSDK.box.LSOScaleType r3 = r2.f75488b
            com.LanSongSDK.box.LSOScaleType r4 = com.LanSongSDK.box.LSOScaleType.NONE
            if (r3 == r4) goto L2c
        L28:
            r2.V(r3)
            goto L45
        L2c:
            boolean r3 = r2.z
            if (r3 == 0) goto L42
            float r3 = r2.f75505s
            int r4 = r2.f75494h
            float r5 = (float) r4
            float r3 = r3 / r5
            float r4 = (float) r4
            float r4 = r4 * r3
            int r5 = r2.f75495i
            float r5 = (float) r5
            float r5 = r5 * r3
            r2.W(r4, r5)
            goto L45
        L42:
            com.LanSongSDK.box.LSOScaleType r3 = com.LanSongSDK.box.LSOScaleType.CROP_FILL_COMPOSITION
            goto L28
        L45:
            com.LanSongSDK.box.LSOLayerPosition r3 = r2.A
            com.LanSongSDK.box.LSOLayerPosition r4 = com.LanSongSDK.box.LSOLayerPosition.NONE
            if (r3 == r4) goto L4f
            r2.S(r3)
            goto L56
        L4f:
            float r3 = r2.v
            float r4 = r2.w
            r2.R(r3, r4)
        L56:
            float r3 = r2.u
            r2.U(r3)
            boolean r3 = r2.O
            boolean r4 = r2.P
            r2.M(r3, r4)
            float r3 = r2.Q
            r2.Q(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.a_.c_.o.d(int, int, java.lang.String):void");
    }

    public final void e(String str, int i2, int i3, long j2) {
        this.f75493g = str;
        this.f75494h = i2;
        this.f75495i = i3;
        this.f75503q = i2;
        this.f75504r = i3;
        this.u = 0.0f;
        this.f75490d = new w();
    }

    public final boolean f(long j2) {
        this.f75501o = j2;
        return true;
    }

    public void finalize() {
        super.finalize();
        s.c("LSOCamLayer finalize." + toString());
    }

    public final void g(int i2) {
        if (this.f75490d == null || this.G == -1) {
            return;
        }
        if (i2 == 3) {
            z();
            return;
        }
        if (this.f75492f == null) {
            w wVar = new w();
            this.f75492f = wVar;
            wVar.c(this.f75498l, this.f75499m);
            l2 d2 = c5.d(this.f75494h, this.f75495i, this.f75498l, this.f75499m);
            this.I = d2;
            this.f75492f.g((int) d2.f75407a, (int) d2.f75408b);
        }
        if (i2 == 1) {
            this.f75492f.b(this.G);
        } else if (i2 == 2) {
            this.f75492f.b(this.Y);
        }
    }

    public final int h(int i2) {
        Bitmap bitmap;
        int i3;
        q qVar;
        q qVar2;
        c0 c0Var;
        q qVar3;
        synchronized (this.R) {
            bitmap = null;
            if (!this.Z.get() && (qVar3 = this.X) != null) {
                qVar3.c();
                this.X = null;
            }
            if (this.T.size() > 0) {
                for (c0 c0Var2 : this.T) {
                    if (this.U.contains(c0Var2)) {
                        this.U.remove(c0Var2);
                    }
                    c0Var2.c();
                }
                this.T.clear();
            }
            if (this.S.size() > 0) {
                for (c0 c0Var3 : this.S) {
                    if (!this.U.contains(c0Var3)) {
                        this.U.add(c0Var3);
                    }
                }
                this.S.clear();
            }
        }
        synchronized (this.d0) {
            if (this.f0 == 1 && this.e0 != null) {
                c0 c0Var4 = this.c0;
                if (c0Var4 != null) {
                    c0Var4.c();
                    this.c0 = null;
                }
                glide.a_.b_.a aVar = new glide.a_.b_.a();
                aVar.v(this.e0, this.g0);
                this.c0 = new c0(this.f75489c, aVar);
                this.e0 = null;
            }
            if (this.f0 == 2 && (c0Var = this.c0) != null) {
                c0Var.c();
                this.c0 = null;
            }
            this.f0 = 0;
        }
        synchronized (this.R) {
            if (this.V || (qVar2 = this.X) == null) {
                i3 = i2;
            } else {
                int d2 = qVar2.d(this.f75489c, i2, this.f75494h, this.f75495i);
                this.Y = d2;
                i3 = d2;
            }
            r0 r0Var = this.B;
            if (r0Var != null) {
                try {
                    int b2 = r0Var.b(i3, this.f75494h, this.f75495i);
                    if (b2 != -1) {
                        i3 = b2;
                    }
                } catch (Exception e2) {
                    s.e("LSOCamLayer onLayerTextureOutListener  error. exception is ", e2);
                }
            }
            if (this.U.size() > 0) {
                for (c0 c0Var5 : this.U) {
                    i3 = c0Var5.a(this.f75494h, this.f75495i, i3, this.W);
                    this.W = c0Var5;
                }
            }
            if (this.V && (qVar = this.X) != null) {
                i3 = qVar.d(this.f75489c, i3, this.f75494h, this.f75495i);
                this.Y = i3;
            }
            c0 c0Var6 = this.c0;
            if (c0Var6 != null) {
                i3 = c0Var6.a(this.f75494h, this.f75495i, i3, this.W);
                this.W = this.c0;
            }
            o4 o4Var = this.a0;
            if (o4Var != null) {
                int i4 = this.f75494h;
                int i5 = this.f75495i;
                o4Var.f75516d.set(true);
                o4Var.f75514b.f75596o.b(true);
                if (o4Var.f75513a > 0) {
                    float f2 = 1.0f;
                    if (o4Var.f75515c == -1) {
                        o4Var.f75515c = System.currentTimeMillis() * 1000;
                        f2 = 0.0f;
                    } else {
                        float currentTimeMillis = ((float) ((System.currentTimeMillis() * 1000) - o4Var.f75515c)) / ((float) o4Var.f75513a);
                        if (currentTimeMillis >= 1.0f) {
                            o4Var.f75517e = true;
                        } else {
                            f2 = currentTimeMillis;
                        }
                    }
                    int a2 = (int) (f2 * ((o4Var.f75514b.f75596o != null ? r10.a() : 0) - 1));
                    q4 q4Var = o4Var.f75514b;
                    glide.a_.b_.e eVar = q4Var.f75595n;
                    if (eVar == null || !eVar.f75014j) {
                        if (q4Var.f75590i == -1 && !eVar.f75014j) {
                            if (eVar.g()) {
                                q4Var.f75590i = q4Var.f75595n.d();
                            } else {
                                int vf1 = LSONativeShaderLib.vf1();
                                q4Var.f75590i = vf1;
                                q4Var.f75595n.f(vf1);
                                q4Var.f75595n.n(q4Var.f75593l, q4Var.f75594m);
                            }
                            q4Var.f75591j = i1.b(q4Var.f75590i, "position");
                            q4Var.f75592k = i1.b(q4Var.f75590i, "inputTextureCoordinate");
                        }
                        if (q4Var.f75594m != i5 || q4Var.f75593l != i4) {
                            q4Var.f75593l = i4;
                            q4Var.f75594m = i5;
                            q4Var.a();
                            int i6 = q4Var.f75593l;
                            int i7 = q4Var.f75594m;
                            int[] iArr = q4Var.f75587f;
                            if (iArr != null) {
                                GLES20.glDeleteFramebuffers(1, iArr, 0);
                                q4Var.f75587f = null;
                            }
                            int[] iArr2 = q4Var.f75588g;
                            if (iArr2 != null) {
                                i1.j(1, iArr2);
                                q4Var.f75588g = null;
                            }
                            int[] iArr3 = q4Var.f75589h;
                            if (iArr3 != null) {
                                GLES20.glDeleteRenderbuffers(1, iArr3, 0);
                                q4Var.f75589h = null;
                            }
                            int[] iArr4 = new int[1];
                            q4Var.f75587f = iArr4;
                            q4Var.f75588g = new int[1];
                            q4Var.f75589h = new int[1];
                            i1.l(iArr4, 0);
                            i1.k(q4Var.f75589h);
                            i1.r(q4Var.f75588g, 0);
                            i1.w(q4Var.f75587f[0]);
                            i1.n(33984);
                            i1.p(3553, q4Var.f75588g[0]);
                            i1.g(6408, i6, i7, 6408, 5121, null);
                            LSONativeShaderLib.gio1(i6, i7, q4Var.f75588g[0], q4Var.f75589h[0]);
                        }
                        l4 l4Var = q4Var.f75596o;
                        if (l4Var != null) {
                            if (l4Var.f75416f == null && l4Var.f75411a.size() > 0) {
                                if (q4Var.f75596o.a() <= a2) {
                                    a2 = q4Var.f75596o.a() - 1;
                                }
                                l4 l4Var2 = q4Var.f75596o;
                                l4Var2.d();
                                List<Bitmap> list = l4Var2.f75411a;
                                if (list != null && list.size() > a2) {
                                    bitmap = l4Var2.f75411a.get(a2);
                                }
                                if (bitmap != null) {
                                    q4Var.f75595n.v(bitmap, false);
                                    LSONativeShaderLib.gio2(q4Var.f75587f[0]);
                                    LSONativeShaderLib.gxo2(q4Var.f75593l, q4Var.f75594m);
                                    FloatBuffer floatBuffer = q4.f75580r;
                                    int i8 = q4Var.f75583b;
                                    int i9 = q4Var.f75584c;
                                    int i10 = q4Var.f75585d;
                                    FloatBuffer floatBuffer2 = q4Var.f75582a;
                                    int i11 = q4Var.f75586e;
                                    i1.d(q4Var.f75590i);
                                    glide.a_.b_.e eVar2 = q4Var.f75595n;
                                    if (eVar2 != null) {
                                        eVar2.o();
                                    }
                                    i1.n(33984);
                                    i1.p(3553, i3);
                                    i1.D(q4Var.f75591j);
                                    GLES20.glVertexAttribPointer(q4Var.f75591j, i9, 5126, false, i10, (Buffer) floatBuffer);
                                    i1.D(q4Var.f75592k);
                                    GLES20.glVertexAttribPointer(q4Var.f75592k, 4, 5126, false, i11, (Buffer) floatBuffer2);
                                    glide.a_.b_.e eVar3 = q4Var.f75595n;
                                    if (eVar3 != null) {
                                        eVar3.n(q4Var.f75593l, q4Var.f75594m);
                                        q4Var.f75595n.k();
                                    }
                                    LSONativeShaderLib.h(0, i8);
                                    glide.a_.b_.e eVar4 = q4Var.f75595n;
                                    if (eVar4 != null) {
                                        eVar4.j();
                                    }
                                    i1.t(q4Var.f75591j);
                                    i1.t(q4Var.f75592k);
                                    i1.p(3553, 0);
                                    i1.d(0);
                                    LSONativeShaderLib.gio3();
                                    i3 = q4Var.f75588g[0];
                                }
                            }
                        }
                        s.f("live animation is not ready. return input texture.");
                    }
                }
            }
        }
        return i3;
    }

    public void i() {
        this.Z.set(false);
    }

    public boolean j() {
        o4 o4Var = this.a0;
        return o4Var != null && o4Var.f75517e;
    }

    public void k() {
    }

    public void l() {
    }

    public void m() {
        int i2 = this.F;
        if (i2 == -1) {
            return;
        }
        int h2 = h(i2);
        this.F = h2;
        if (h2 != -1) {
            int a2 = this.f75491e.a(h2);
            this.F = a2;
            if (a2 != -1) {
                c0 c0Var = this.W;
                if (c0Var != null) {
                    c0Var.b();
                    return;
                }
                return;
            }
        }
        c5.g(toString());
    }

    public int n() {
        return this.f75497k;
    }

    public v o() {
        float f2 = this.f75498l / this.f75496j;
        float f3 = this.f75499m / this.f75497k;
        float f4 = this.v;
        float f5 = this.f75503q;
        float f6 = f4 - (f5 / 2.0f);
        float f7 = this.w;
        float f8 = this.f75504r;
        return new v(f6 * f2, (f7 - (f8 / 2.0f)) * f3, f5 * f2, f8 * f3);
    }

    public float p() {
        return this.f75504r;
    }

    public String q() {
        return this.f75502p;
    }

    public o r() {
        return this.b0;
    }

    public int s() {
        return this.f75495i;
    }

    public String t() {
        return this.f75493g;
    }

    public String toString() {
        return "Layer info: type=" + G() + "; path=" + t() + " size=" + u() + " x " + s();
    }

    public int u() {
        return this.f75494h;
    }

    public float v() {
        return this.f75506t;
    }

    public float w() {
        return this.f75505s;
    }

    public boolean x() {
        return this.E.get();
    }

    public void y() {
        synchronized (this.R) {
            o6.b().e(this.f75494h, this.f75495i);
            q qVar = this.X;
            if (qVar != null) {
                qVar.c();
                this.X = null;
            }
            o4 o4Var = this.a0;
            if (o4Var != null) {
                q4 q4Var = o4Var.f75514b;
                if (q4Var != null) {
                    int i2 = q4Var.f75590i;
                    if (i2 != -1) {
                        GLES20.glDeleteProgram(i2);
                        q4Var.f75590i = -1;
                    }
                    q4Var.a();
                    glide.a_.b_.e eVar = q4Var.f75595n;
                    if (eVar != null) {
                        eVar.i();
                    }
                    q4Var.f75595n = null;
                    l4 l4Var = q4Var.f75596o;
                    if (l4Var != null) {
                        l4Var.b(false);
                        l4 l4Var2 = q4Var.f75596o;
                        if (l4Var2.f75415e) {
                            l4Var2.c();
                        }
                        q4Var.f75596o = null;
                    }
                    o4Var.f75514b = null;
                }
                this.a0 = null;
            }
            Iterator<c0> iterator2 = this.T.iterator2();
            while (iterator2.getHasNext()) {
                iterator2.next().c();
            }
            this.T.clear();
            Iterator<c0> iterator22 = this.U.iterator2();
            while (iterator22.getHasNext()) {
                iterator22.next().c();
            }
            this.U.clear();
            g gVar = this.f75491e;
            if (gVar != null) {
                gVar.b();
                this.f75491e = null;
            }
            w wVar = this.f75492f;
            if (wVar != null) {
                wVar.d();
                this.f75492f = null;
            }
            w wVar2 = this.f75490d;
            if (wVar2 != null) {
                wVar2.d();
                this.f75490d = null;
            }
            r0 r0Var = this.B;
            if (r0Var != null) {
                r0Var.a();
                this.B = null;
            }
            s.f("release one layer." + toString());
        }
    }

    public void z() {
        int i2 = this.F;
        if (i2 == -1 || !this.H) {
            c5.g(toString());
            return;
        }
        w wVar = this.f75490d;
        if (wVar != null) {
            wVar.b(i2);
        }
    }
}
