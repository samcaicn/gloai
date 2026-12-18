package glide.a_.c_;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import com.LanSongSDK.box.LSOAIMattingType;
import com.LanSongSDK.box.LSOColorNative;
import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSOGreenMattingType;
import com.LanSongSDK.box.LSOLayerPosition;
import com.LanSongSDK.box.LSOScaleType;
import com.LanSongSDK.box.R;
import com.LanSongSDK.box.decoder.LSONativeGifDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m1 {
    public boolean A;
    public r0 L;
    public boolean T;
    public u6 U;
    public LinkedList<Runnable> V;
    public AtomicBoolean W;
    public long X;
    public c6 Y;
    public boolean Z;
    public boolean a0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f75425b;
    public boolean b0;

    /* renamed from: c, reason: collision with root package name */
    public Context f75426c;
    public boolean c0;

    /* renamed from: d, reason: collision with root package name */
    public int f75427d;
    public AtomicInteger d0;

    /* renamed from: e, reason: collision with root package name */
    public int f75428e;
    public boolean e0;

    /* renamed from: f, reason: collision with root package name */
    public w f75429f;
    public boolean f0;
    public float g0;

    /* renamed from: h, reason: collision with root package name */
    public int f75431h;
    public String h0;

    /* renamed from: i, reason: collision with root package name */
    public int f75432i;
    public String i0;

    /* renamed from: j, reason: collision with root package name */
    public r3 f75433j;
    public AtomicBoolean j0;

    /* renamed from: k, reason: collision with root package name */
    public int f75434k;

    /* renamed from: l, reason: collision with root package name */
    public int f75435l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f75436m;

    /* renamed from: p, reason: collision with root package name */
    public float f75439p;

    /* renamed from: q, reason: collision with root package name */
    public float f75440q;

    /* renamed from: r, reason: collision with root package name */
    public float f75441r;

    /* renamed from: s, reason: collision with root package name */
    public float f75442s;

    /* renamed from: t, reason: collision with root package name */
    public float f75443t;
    public int w;

    /* renamed from: a, reason: collision with root package name */
    public LSOScaleType f75424a = LSOScaleType.NONE;

    /* renamed from: g, reason: collision with root package name */
    public String f75430g = null;

    /* renamed from: n, reason: collision with root package name */
    public int f75437n = -1;

    /* renamed from: o, reason: collision with root package name */
    public g f75438o = null;
    public LSOLayerPosition u = LSOLayerPosition.NONE;
    public AtomicBoolean v = new AtomicBoolean(true);
    public int x = -1;
    public b6 y = null;
    public i4 z = null;
    public c0 B = null;
    public c0 C = null;
    public Object D = new Object();
    public Bitmap E = null;
    public int F = 0;
    public boolean G = false;
    public Object H = new Object();
    public List<c0> I = new ArrayList();

    /* renamed from: J, reason: collision with root package name */
    public List<c0> f75423J = new ArrayList();
    public List<c0> K = new ArrayList();
    public boolean M = false;
    public q N = null;
    public int O = -1;
    public int P = -1;
    public int Q = -1;
    public int R = -1;
    public AtomicBoolean S = new AtomicBoolean(false);

    public m1(Context context, int i2, int i3, int i4, int i5) {
        LSOAIMattingType lSOAIMattingType = LSOAIMattingType.NONE;
        LSOGreenMattingType lSOGreenMattingType = LSOGreenMattingType.NONE;
        this.T = true;
        this.U = null;
        this.V = new LinkedList<>();
        this.W = new AtomicBoolean(false);
        this.X = 0L;
        this.Y = null;
        this.Z = false;
        this.a0 = false;
        this.d0 = new AtomicInteger(0);
        this.g0 = 1.0f;
        this.h0 = "(null)";
        this.i0 = "";
        this.j0 = new AtomicBoolean(false);
        this.f75426c = context;
        this.f75433j = new r3();
        this.f75431h = i2;
        this.f75432i = i3;
        this.f75442s = i2 / 2.0f;
        this.f75443t = i3 / 2.0f;
        this.f75427d = i4;
        this.f75428e = i5;
        this.f75429f = new w();
    }

    public static boolean p(int i2, int i3) {
        return i2 > 0 && i3 > 0 && i2 % 4 == 0 && i3 % 4 == 0;
    }

    public glide.a_.a_.a A() {
        i4 i4Var = this.z;
        if (!(i4Var instanceof e5)) {
            s.d("getAiMattingCamera error, current only support Camera type");
            return null;
        }
        f fVar = ((e5) i4Var).C;
        if (fVar != null) {
            return fVar.f75229a;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A0(com.LanSongSDK.box.LSOLayerPosition r7) {
        /*
            r6 = this;
            int r0 = r6.f75432i
            float r1 = (float) r0
            r6.u = r7
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.LEFT_TOP
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1
            if (r7 != r2) goto L15
            float r7 = r6.f75439p
        Lf:
            float r3 = r7 / r4
        L11:
            float r7 = r6.f75440q
        L13:
            float r7 = r7 / r4
            goto L6e
        L15:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.LEFT_BOTTOM
            if (r7 != r2) goto L23
            float r7 = r6.f75439p
        L1b:
            float r3 = r7 / r4
        L1d:
            float r7 = r6.f75440q
            float r7 = r7 / r4
            float r7 = r1 - r7
            goto L6e
        L23:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.RIGHT_TOP
            if (r7 != r2) goto L30
            int r7 = r6.f75431h
            float r7 = (float) r7
            float r1 = r6.f75439p
            float r1 = r1 / r4
            float r3 = r7 - r1
            goto L11
        L30:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.RIGHT_BOTTOM
            if (r7 != r2) goto L3d
            int r7 = r6.f75431h
            float r7 = (float) r7
            float r2 = r6.f75439p
            float r2 = r2 / r4
            float r3 = r7 - r2
            goto L1d
        L3d:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.LEFT
            if (r7 != r2) goto L47
            float r7 = r6.f75439p
        L43:
            float r3 = r7 / r4
        L45:
            float r7 = (float) r0
            goto L13
        L47:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.RIGHT
            if (r7 != r2) goto L54
            int r7 = r6.f75431h
            float r7 = (float) r7
            float r1 = r6.f75439p
            float r1 = r1 / r4
            float r3 = r7 - r1
            goto L45
        L54:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.TOP
            if (r7 != r2) goto L5c
            int r7 = r6.f75431h
            float r7 = (float) r7
            goto Lf
        L5c:
            com.LanSongSDK.box.LSOLayerPosition r2 = com.LanSongSDK.box.LSOLayerPosition.BOTTOM
            if (r7 != r2) goto L64
            int r7 = r6.f75431h
            float r7 = (float) r7
            goto L1b
        L64:
            com.LanSongSDK.box.LSOLayerPosition r1 = com.LanSongSDK.box.LSOLayerPosition.CENTER
            if (r7 != r1) goto L6c
            int r7 = r6.f75431h
            float r7 = (float) r7
            goto L43
        L6c:
            r5 = 0
            r7 = 0
        L6e:
            if (r5 == 0) goto L7d
            r6.f75442s = r3
            r6.f75443t = r7
            glide.a_.c_.g r1 = r6.f75438o
            if (r1 == 0) goto L7d
            float r0 = (float) r0
            float r0 = r0 - r7
            r1.g(r3, r0)
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.a_.c_.m1.A0(com.LanSongSDK.box.LSOLayerPosition):void");
    }

    public u B() {
        return new u((this.f75442s * this.f75427d) / this.f75431h, (this.f75443t * this.f75428e) / this.f75432i);
    }

    public void B0(float f2) {
        this.f75441r = f2;
        while (f2 >= 360.0f) {
            f2 -= 360.0f;
        }
        while (f2 < 0.0f) {
            f2 += 360.0f;
        }
        g gVar = this.f75438o;
        if (gVar != null) {
            gVar.c(f2);
        }
    }

    public int C() {
        return this.f75432i;
    }

    public void C0(LSOScaleType lSOScaleType) {
        this.f75424a = lSOScaleType;
        this.f75425b = false;
        l2 n2 = lSOScaleType == LSOScaleType.VIDEO_SCALE_TYPE ? c5.n(this.f75434k, this.f75435l, this.f75431h, this.f75432i) : lSOScaleType == LSOScaleType.CROP_FILL_COMPOSITION ? c5.d(this.f75434k, this.f75435l, this.f75431h, this.f75432i) : lSOScaleType == LSOScaleType.PIP_TYPE ? c5.k(this.f75434k, this.f75435l, this.f75431h, this.f75432i) : lSOScaleType == LSOScaleType.FILL_COMPOSITION ? new l2(this.f75431h, this.f75432i) : new l2(this.f75434k, this.f75435l);
        float f2 = n2.f75407a;
        float f3 = n2.f75408b;
        this.f75439p = f2;
        this.f75440q = f3;
        g gVar = this.f75438o;
        if (gVar != null) {
            gVar.d(f2, f3);
        }
    }

    public v D() {
        float f2 = this.f75427d / this.f75431h;
        float f3 = this.f75428e / this.f75432i;
        float f4 = this.f75442s;
        float f5 = this.f75439p;
        float f6 = f4 - (f5 / 2.0f);
        float f7 = this.f75443t;
        float f8 = this.f75440q;
        return new v(f6 * f2, (f7 - (f8 / 2.0f)) * f3, f5 * f2, f8 * f3);
    }

    public void D0(float f2, float f3) {
        this.f75424a = LSOScaleType.NONE;
        this.f75425b = true;
        this.f75439p = f2;
        this.f75440q = f3;
        g gVar = this.f75438o;
        if (gVar != null) {
            gVar.d(f2, f3);
        }
    }

    public q E() {
        return this.N;
    }

    public void E0(String str) {
        this.i0 = str;
    }

    public int F() {
        q qVar = this.N;
        return qVar != null ? qVar.a() : LSOColorNative.a();
    }

    public void F0(int i2) {
        if (i2 == 0 || i2 == 4) {
            this.d0.set(i2);
        } else {
            this.d0.set(4);
        }
    }

    public LSOGreenMattingType G() {
        q qVar = this.N;
        return qVar != null ? qVar.b() : LSOGreenMattingType.NONE;
    }

    public void G0(boolean z) {
        F0(z ? 0 : 4);
    }

    public float H() {
        return R();
    }

    public void H0(u6 u6Var) {
        this.U = u6Var;
    }

    public float I() {
        return S();
    }

    public void I0(j jVar, y0 y0Var) {
        if (l("switchSurface", null)) {
            if (y0Var != null) {
                y0Var.onError("is switching. error");
            }
        } else if (jVar == null) {
            if (y0Var != null) {
                y0Var.onError("framePool is null.switchFramePool error");
            }
        } else if (jVar.getWidth() <= 0 || jVar.getHeight() <= 0) {
            y0Var.onError("switchFramePool error.");
        } else {
            h0();
            h(new x3(this, jVar, y0Var));
        }
    }

    public String J() {
        return this.h0;
    }

    public void J0(String str, AudioAttributes audioAttributes, y0 y0Var) {
        if (l("switchGreenFilePath".concat(String.valueOf(str)), y0Var)) {
            return;
        }
        if (!this.f75436m) {
            j(str, true, audioAttributes, y0Var);
        } else if (y0Var != null) {
            y0Var.onError("copy layer not support switch action ");
        }
    }

    public float K() {
        return this.g0;
    }

    public void K0(byte[] bArr, int i2, int i3, int i4, y0 y0Var) {
        if (l("switchNv21Data", y0Var)) {
            return;
        }
        k(bArr, i2, i3, i4, LSODataFormatType.NV21, y0Var);
    }

    public int L() {
        return this.f75435l;
    }

    public void L0(String str, y0 y0Var) {
        if (l("switchPath".concat(String.valueOf(str)), y0Var)) {
            return;
        }
        if (!this.f75436m) {
            j(str, false, null, y0Var);
        } else if (y0Var != null) {
            y0Var.onError("copy layer not support switch action ");
        }
    }

    public String M() {
        return this.f75430g;
    }

    public void M0(int i2, int i3, boolean z, z0 z0Var) {
        if (l("switchSurface", null)) {
            if (z0Var != null) {
                z0Var.d("is switching. error");
            }
        } else {
            if (i2 > 0 && i3 > 0) {
                h0();
                h(new v3(this, i2, i3, z0Var, z));
                return;
            }
            z0Var.d("addSurfaceLayer error. width height is " + i2 + " x " + i3);
        }
    }

    public int N() {
        return this.f75434k;
    }

    public float O() {
        return this.f75442s;
    }

    public float P() {
        return this.f75443t;
    }

    public float Q() {
        return this.f75441r;
    }

    public float R() {
        return this.f75440q;
    }

    public float S() {
        return this.f75439p;
    }

    public String T() {
        return this.i0;
    }

    public boolean U() {
        return this.v.get();
    }

    public k V() {
        i4 i4Var = this.z;
        if (i4Var instanceof c6) {
            return ((c6) i4Var).f75164i;
        }
        s.d("getVideoController is null. current input is not video input. " + ((Object) this.z));
        return null;
    }

    public int W() {
        return this.d0.get();
    }

    public final void X() {
        w wVar = this.f75429f;
        if (wVar != null) {
            wVar.e();
        }
    }

    public final boolean Y() {
        return this.d0.get() != 4;
    }

    public boolean Z() {
        return this.f75436m;
    }

    public final int a(int i2) {
        c0 c0Var;
        q qVar;
        this.O = i2;
        synchronized (this.H) {
            if (!this.S.get() && (qVar = this.N) != null) {
                qVar.c();
                this.N = null;
            }
            if (this.f75423J.size() > 0) {
                for (c0 c0Var2 : this.f75423J) {
                    if (this.K.contains(c0Var2)) {
                        this.K.remove(c0Var2);
                    }
                    c0Var2.c();
                }
                this.f75423J.clear();
            }
            if (this.I.size() > 0) {
                for (c0 c0Var3 : this.I) {
                    if (!this.K.contains(c0Var3)) {
                        this.K.add(c0Var3);
                    }
                }
                this.I.clear();
            }
        }
        synchronized (this.D) {
            if (this.F == 1 && this.E != null) {
                c0 c0Var4 = this.C;
                if (c0Var4 != null) {
                    c0Var4.c();
                    this.C = null;
                }
                glide.a_.b_.a aVar = new glide.a_.b_.a();
                aVar.v(this.E, this.G);
                this.C = new c0(this.f75426c, aVar);
                this.E = null;
            }
            if (this.F == 2 && (c0Var = this.C) != null) {
                c0Var.c();
                this.C = null;
            }
            this.F = 0;
        }
        synchronized (this.H) {
            q qVar2 = this.N;
            if (qVar2 != null) {
                i2 = qVar2.d(this.f75426c, i2, this.f75434k, this.f75435l);
            }
            this.P = i2;
            r0 r0Var = this.L;
            if (r0Var != null) {
                try {
                    int b2 = r0Var.b(i2, this.f75434k, this.f75435l);
                    if (b2 != -1) {
                        i2 = b2;
                    }
                } catch (Exception e2) {
                    s.e("LSOCamLayer onLayerTextureOutListener  error. exception is ", e2);
                }
            }
            this.Q = i2;
            if (this.K.size() > 0) {
                for (c0 c0Var5 : this.K) {
                    i2 = c0Var5.a(this.f75434k, this.f75435l, i2, this.B);
                    this.B = c0Var5;
                }
            }
            c0 c0Var6 = this.C;
            if (c0Var6 != null) {
                i2 = c0Var6.a(this.f75434k, this.f75435l, i2, this.B);
                this.B = this.C;
            }
            this.R = i2;
        }
        return i2;
    }

    public boolean a0() {
        return this.z == null;
    }

    public boolean b0() {
        return this.e0;
    }

    public boolean c0() {
        return this.f0;
    }

    public void d() {
        z0 z0Var;
        if (this.f75436m) {
            int i2 = this.f75437n;
            if (i2 == -1 || this.f75438o == null) {
                s.d("ZSLayer drawFBO ERROR.  copy layer link error.");
                return;
            }
            this.x = i2;
            int a2 = a(i2);
            this.x = a2;
            this.x = this.f75438o.a(a2);
            return;
        }
        r3 r3Var = this.f75433j;
        b6 a3 = !r3Var.f75634a.isEmpty() ? r3Var.f75634a.get(0).a() : null;
        if (a3 == null) {
            s.c("ZSLayer is empty, layer name:" + this.h0);
            return;
        }
        if (a3 != this.y || this.f75438o == null || this.f75434k != a3.f75121b || this.f75435l != a3.f75122c) {
            this.y = a3;
            g gVar = this.f75438o;
            if (gVar != null) {
                gVar.b();
                this.f75438o = null;
            }
            this.f75438o = new g(a3.f75121b, a3.f75122c, this.f75431h, this.f75432i);
            this.f75434k = a3.f75121b;
            this.f75435l = a3.f75122c;
            long j2 = a3.f75123d;
            this.f75429f.c(this.f75427d, this.f75428e);
            LSOScaleType lSOScaleType = this.f75424a;
            if (lSOScaleType != LSOScaleType.NONE) {
                C0(lSOScaleType);
            } else if (this.f75425b) {
                float f2 = this.f75439p;
                int i3 = this.f75434k;
                float f3 = f2 / i3;
                D0(i3 * f3, this.f75435l * f3);
            } else {
                g0();
            }
            LSOLayerPosition lSOLayerPosition = this.u;
            if (lSOLayerPosition != LSOLayerPosition.NONE) {
                A0(lSOLayerPosition);
            } else {
                z0(this.f75442s, this.f75443t);
            }
            B0(this.f75441r);
            q0(this.e0, this.f0);
            y0(this.g0);
            r3 r3Var2 = this.f75433j;
            i4 i4Var = r3Var2.f75634a.isEmpty() ? null : r3Var2.f75634a.get(0);
            this.z = i4Var;
            this.f75430g = i4Var.f75331a;
            if (a3.f75124e) {
                p0(LSOGreenMattingType.GREEN_MATTING);
                n0(0);
                u0(0.0f);
                m0(a3.f75125f);
            }
            i0();
            i4 i4Var2 = this.z;
            y0 y0Var = i4Var2.f75333c;
            if (y0Var != null) {
                y0Var.a(this, this.f75434k, this.f75435l);
            } else if ((i4Var2 instanceof z5) && (z0Var = ((z5) i4Var2).f75874l) != null) {
                z0Var.e(this);
            }
        }
        int i4 = a3.f75120a;
        this.x = i4;
        if (i4 == -1) {
            s.d("get texture id =-1");
            return;
        }
        int a4 = a(i4);
        this.x = a4;
        this.x = this.f75438o.a(a4);
    }

    public boolean d0() {
        return this.j0.get();
    }

    public final void e(int i2, int i3) {
        this.f75434k = i2;
        this.f75435l = i3;
    }

    public boolean e0() {
        return this.W.get();
    }

    public final void f(int i2, int i3, int i4, int i5) {
        this.f75431h = i2;
        this.f75432i = i3;
        this.f75442s = i2 / 2.0f;
        this.f75443t = i3 / 2.0f;
        this.f75427d = i4;
        this.f75428e = i5;
    }

    public boolean f0() {
        return this.d0.get() == 0;
    }

    public void finalize() {
        super.finalize();
        s.c("ZSLayer finalize." + toString());
    }

    public final void g0() {
        C0(this.A ? LSOScaleType.CROP_FILL_COMPOSITION : this.f75435l * this.f75434k < (this.f75431h * this.f75432i) / 4 ? LSOScaleType.ORIGINAL : LSOScaleType.PIP_TYPE);
    }

    public final void h(Runnable runnable) {
        synchronized (this.V) {
            this.V.addLast(runnable);
        }
    }

    public final void h0() {
        this.W.set(true);
        this.X = System.currentTimeMillis();
    }

    public final void i(String str, y0 y0Var, boolean z, AudioAttributes audioAttributes) {
        h0();
        h(new s3(this, str, audioAttributes, y0Var, z));
    }

    public final void i0() {
        this.W.set(false);
        this.X = 0L;
    }

    public final void j(String str, boolean z, AudioAttributes audioAttributes, y0 y0Var) {
        if (str == null) {
            s.d("doSwitchPath error. input path is null");
            if (y0Var != null) {
                y0Var.onError("doSwitchPath error. input path is null");
                return;
            }
            return;
        }
        if (!c5.s(str)) {
            if (c5.u(str)) {
                i(str, y0Var, z, audioAttributes);
                return;
            }
            a aVar = new a(str);
            if (!aVar.f()) {
                i(str, y0Var, z, null);
                return;
            } else {
                h0();
                h(new b4(this, aVar, z, y0Var));
                return;
            }
        }
        if (d0()) {
            if (y0Var != null) {
                y0Var.onError("layer is released.");
                return;
            }
            return;
        }
        long openFile = LSONativeGifDecoder.openFile(str);
        if (openFile == 0) {
            if (y0Var != null) {
                y0Var.onError("switchGifPath error. maybe not support this file:".concat(String.valueOf(str)));
                return;
            }
            return;
        }
        R r2 = new R(str);
        if (r2.a(this.f75426c, openFile)) {
            h0();
            r2.a(new z3(this, r2, y0Var));
        } else if (y0Var != null) {
            y0Var.onError("gif file is error. file path ".concat(String.valueOf(str)));
        }
    }

    public void j0() {
        z0(this.f75431h / 2.0f, this.f75432i / 2.0f);
        g0();
        B0(0.0f);
        y0(1.0f);
    }

    public final void k(byte[] bArr, int i2, int i3, int i4, LSODataFormatType lSODataFormatType, y0 y0Var) {
        if (!d0() && p(i2, i3)) {
            h(new y3(this, i2, i3, i4, lSODataFormatType, bArr, y0Var));
            return;
        }
        if (y0Var != null) {
            y0Var.onError("switchYuvData error. width and height must be 4x;, input is :" + i2 + " x " + i3 + "_type:" + ((Object) lSODataFormatType));
        }
    }

    public void k0(float f2, float f3) {
        z0((f2 * this.f75431h) / this.f75427d, (f3 * this.f75432i) / this.f75428e);
    }

    public final boolean l(String str, y0 y0Var) {
        if (e0()) {
            s.d(str + " info switch error. switching...");
            if (y0Var != null) {
                y0Var.onError(" info is switching. error");
            }
            return true;
        }
        if (Y()) {
            return false;
        }
        String str2 = str + " error. this layer is not display.";
        s.d(str2);
        if (y0Var != null) {
            y0Var.onError(str2);
        }
        return true;
    }

    public void l0(glide.a_.b_.c cVar) {
        List<c0> list;
        c0 c0Var;
        synchronized (this.H) {
            if (this.K.size() > 0) {
                this.f75423J.addAll(this.K);
                this.K.clear();
            }
            if (cVar != null) {
                if (cVar instanceof glide.a_.b_.d) {
                    glide.a_.b_.d dVar = (glide.a_.b_.d) cVar;
                    this.I.add(new c0(this.f75426c, dVar.t()));
                    list = this.I;
                    c0Var = new c0(this.f75426c, dVar.u());
                } else if (cVar instanceof z) {
                    z zVar = (z) cVar;
                    this.I.add(new c0(this.f75426c, zVar.t()));
                    list = this.I;
                    c0Var = new c0(this.f75426c, zVar.u());
                } else if (cVar instanceof glide.a_.b_.b) {
                    glide.a_.b_.b bVar = (glide.a_.b_.b) cVar;
                    this.I.add(new c0(this.f75426c, bVar.t()));
                    list = this.I;
                    c0Var = new c0(this.f75426c, bVar.u());
                } else {
                    list = this.I;
                    c0Var = new c0(this.f75426c, cVar);
                }
                list.add(c0Var);
            }
        }
    }

    public void m(i4 i4Var) {
        this.f75433j.a(i4Var);
    }

    public void m0(boolean z) {
        q qVar = this.N;
        if (qVar != null) {
            qVar.e(z);
        }
    }

    public void n0(int i2) {
        q qVar = this.N;
        if (qVar != null) {
            qVar.g(i2);
        }
    }

    public void o() {
        int i2;
        if (this.f75429f != null) {
            if ((!a0() || this.f75436m) && (i2 = this.x) != -1) {
                this.f75429f.b(i2);
            }
        }
    }

    public void o0(float f2, float f3, float f4, float f5) {
        if (this.N != null) {
            if (this.T) {
                if (b0()) {
                    float f6 = 1.0f - f3;
                    f3 = 1.0f - f2;
                    f2 = f6;
                }
                if (c0()) {
                    float f7 = 1.0f - f5;
                    f5 = 1.0f - f4;
                    f4 = f7;
                }
            }
            this.N.f(f2, f3, f4, f5);
        }
    }

    public void p0(LSOGreenMattingType lSOGreenMattingType) {
        synchronized (this.H) {
            if (lSOGreenMattingType == LSOGreenMattingType.RED_MATTING || lSOGreenMattingType == LSOGreenMattingType.GREEN_MATTING || lSOGreenMattingType == LSOGreenMattingType.BLUE_MATTING) {
                if (this.N == null) {
                    this.N = new q();
                }
                this.N.l(lSOGreenMattingType);
                m0(true);
                this.S.set(true);
            } else {
                s();
            }
        }
    }

    public void q0(boolean z, boolean z2) {
        g gVar = this.f75438o;
        if (gVar != null) {
            this.e0 = z;
            this.f0 = z2;
            gVar.e(z, z2);
        }
    }

    public void r() {
        i0();
        synchronized (this.H) {
            this.j0.set(true);
            o6.b().e(this.f75434k, this.f75435l);
            q qVar = this.N;
            if (qVar != null) {
                qVar.c();
                this.N = null;
            }
            Iterator<c0> iterator2 = this.f75423J.iterator2();
            while (iterator2.getHasNext()) {
                iterator2.next().c();
            }
            this.f75423J.clear();
            Iterator<c0> iterator22 = this.K.iterator2();
            while (iterator22.getHasNext()) {
                iterator22.next().c();
            }
            this.K.clear();
            g gVar = this.f75438o;
            if (gVar != null) {
                gVar.b();
                this.f75438o = null;
            }
            r3 r3Var = this.f75433j;
            if (r3Var != null) {
                Iterator<i4> iterator23 = r3Var.f75634a.iterator2();
                while (iterator23.getHasNext()) {
                    iterator23.next().c();
                }
                r3Var.f75634a.clear();
                this.f75433j = null;
            }
            r0 r0Var = this.L;
            if (r0Var != null && !this.M) {
                r0Var.a();
            }
            s.f("release layer." + toString());
        }
    }

    public void r0(Bitmap bitmap, boolean z) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        synchronized (this.D) {
            this.E = bitmap;
            this.F = 1;
            this.G = z;
        }
    }

    public void s() {
        this.S.set(false);
    }

    public void s0(float f2) {
        q qVar = this.N;
        if (qVar != null) {
            qVar.h(f2);
        }
    }

    public void t() {
        synchronized (this.D) {
            this.F = 2;
        }
    }

    public void t0(float f2) {
        q qVar = this.N;
        if (qVar != null) {
            qVar.i(f2);
        }
    }

    public String toString() {
        return "Layer info: path=" + (this.f75436m ? "copy Layer" : M()) + " original size=" + N() + " x " + L();
    }

    public final int u() {
        if (!this.A) {
            b6 b6Var = this.y;
            if (b6Var != null) {
                return b6Var.f75120a;
            }
            s.d("ZSLayer getOriginalId  ERROR. return -1");
            return -1;
        }
        e5 e5Var = (e5) this.z;
        int i2 = e5Var.f75224s;
        if (i2 != -1) {
            return i2;
        }
        int i3 = e5Var.f75212g;
        if (i3 != -1) {
            return e5Var.x.a(i3, e5Var.f75209d, e5Var.f75210e, e5Var.n(), e5Var.f75221p, e5Var.f75222q);
        }
        return -1;
    }

    public void u0(float f2) {
        q qVar = this.N;
        if (qVar != null) {
            qVar.j(f2);
        }
    }

    public void v0(float f2) {
        q qVar;
        if (this.S.get() && (qVar = this.N) != null) {
            qVar.k(f2);
            return;
        }
        s.d("setMattingRedMinThreshold  error .enable:" + this.S.get());
    }

    public void w0(String str) {
        this.h0 = str;
    }

    public final void x() {
        c6 c6Var;
        synchronized (this.V) {
            while (!this.V.isEmpty()) {
                this.V.removeFirst().run();
            }
        }
        c6 c6Var2 = this.Y;
        if (c6Var2 != null) {
            v6 v6Var = c6Var2.f75164i;
            if ((v6Var != null && v6Var.f75737b.get()) && (c6Var = this.Y) != null && !c6Var.f75172q.get()) {
                this.f75433j.a(this.Y);
                this.Y = null;
            }
        }
        if (!this.W.get() || this.X <= 0 || System.currentTimeMillis() - this.X <= 6500) {
            return;
        }
        i0();
    }

    public void x0(r0 r0Var) {
        this.L = r0Var;
    }

    public final void y() {
        this.Z = false;
    }

    public void y0(float f2) {
        g gVar = this.f75438o;
        if (gVar != null) {
            this.g0 = f2;
            gVar.f(f2);
        }
    }

    public final void z() {
        w wVar = this.f75429f;
        if (wVar != null) {
            if (this.a0) {
                wVar.a(this.b0, this.c0);
            } else {
                wVar.f();
            }
        }
    }

    public void z0(float f2, float f3) {
        this.f75442s = f2;
        this.f75443t = f3;
        this.u = LSOLayerPosition.NONE;
        g gVar = this.f75438o;
        if (gVar != null) {
            gVar.g(f2, this.f75432i - f3);
        }
    }
}
