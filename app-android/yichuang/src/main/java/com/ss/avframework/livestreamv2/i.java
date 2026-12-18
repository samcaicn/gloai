package com.ss.avframework.livestreamv2;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.sdkparams.NodeOptParams;
import com.ss.avframework.livestreamv2.sdkparams.QuicParams;
import com.ss.avframework.livestreamv2.sdkparams.ReconnectConfig;
import com.ss.avframework.livestreamv2.sdkparams.RtmpCacheConfig;
import com.ss.avframework.livestreamv2.sdkparams.SandboxParams;
import com.ss.avframework.livestreamv2.sdkparams.a;
import com.ss.avframework.livestreamv2.sdkparams.h;
import com.ss.avframework.livestreamv2.tinyjson.NumberInitializer;
import com.ss.avframework.livestreamv2.tinyjson.TinyJson;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.YuvConverter;
import com.ss.avframework.transport.ContextUtils;
import com.ss.avframework.transport.JNIUtils;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: LiveStreamBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i {
    private Object A;
    private boolean B;
    private String C;
    private Intent D;
    private Context E;
    protected JSONObject b;
    protected com.ss.avframework.livestreamv2.f_.a c;
    private JSONObject h;
    private boolean j;
    private String k;
    private String t;
    private String w;
    private boolean x;
    private boolean y;
    private Object z;

    /* renamed from: e, reason: collision with root package name */
    private final com.ss.avframework.livestreamv2.sdkparams.e f798e = new com.ss.avframework.livestreamv2.sdkparams.e();
    public String a = null;

    /* renamed from: f, reason: collision with root package name */
    private String f799f = "";

    /* renamed from: g, reason: collision with root package name */
    private int f800g = -1;
    private boolean i = true;
    private int l = 0;
    private int m = 720;
    private int n = 1280;
    private int o = 2;
    private int p = 0;
    private boolean q = false;
    private int r = 16;
    private int s = 3;
    private int u = MediaPlayer.MEDIA_PLAYER_OPTION_SET_MDL_PROTOCOL_HANDLE;
    private int v = DownloadErrorCode.ERROR_CRONET_HTTP_ERROR_BASE;

    /* renamed from: d, reason: collision with root package name */
    boolean f797d = false;

    public boolean aS() {
        return false;
    }

    @Deprecated
    public i b(boolean z) {
        return this;
    }

    public int a() {
        return A().t;
    }

    public int b() {
        return A().u;
    }

    public int c() {
        return A().y;
    }

    public int d() {
        return A().z;
    }

    public boolean e() {
        return A().A;
    }

    public int f() {
        return A().B;
    }

    public boolean g() {
        return A().r;
    }

    public int h() {
        return A().v;
    }

    public double i() {
        return A().w;
    }

    public double j() {
        return A().x;
    }

    public double k() {
        return A().s;
    }

    public boolean l() {
        return D().f808g;
    }

    public void a(boolean z) {
        D().f808g = z;
    }

    public int m() {
        return D().h;
    }

    public int n() {
        return D().q;
    }

    public boolean o() {
        return D().v;
    }

    public boolean p() {
        return A().S;
    }

    public int q() {
        return C().h;
    }

    public int r() {
        return C().i;
    }

    public boolean s() {
        return C().f804g;
    }

    public void a(int i) {
        A().c = i;
    }

    public void b(int i) {
        A().f822d = i;
    }

    public int t() {
        return A().c;
    }

    public int u() {
        return A().f822d;
    }

    public int v() {
        return A().f823e;
    }

    public int w() {
        return this.u;
    }

    public i c(int i) {
        this.u = i;
        return this;
    }

    public int x() {
        return this.v;
    }

    public i d(int i) {
        this.v = i;
        return this;
    }

    public boolean y() {
        return A().f824f;
    }

    public com.ss.avframework.livestreamv2.sdkparams.e z() {
        return this.f798e;
    }

    public com.ss.avframework.livestreamv2.sdkparams.h A() {
        return this.f798e.o;
    }

    public com.ss.avframework.livestreamv2.sdkparams.o B() {
        return this.f798e.p;
    }

    public a.C0037a C() {
        return this.f798e.n.a;
    }

    public a.b D() {
        return this.f798e.n.b;
    }

    public int E() {
        return D().a;
    }

    public i e(int i) {
        D().a = i;
        return this;
    }

    public int F() {
        return D().b;
    }

    public i f(int i) {
        D().b = i;
        return this;
    }

    public int G() {
        return D().c;
    }

    public i g(int i) {
        D().c = i;
        return this;
    }

    public int H() {
        return D().f805d;
    }

    public i h(int i) {
        D().f805d = i;
        return this;
    }

    public int I() {
        return D().f806e;
    }

    public int J() {
        return D().f807f;
    }

    public int K() {
        return D().w;
    }

    public int L() {
        return D().x;
    }

    public boolean M() {
        return D().y;
    }

    public boolean N() {
        return D().z;
    }

    public int O() {
        return C().a;
    }

    public i i(int i) {
        C().a = i;
        return this;
    }

    public int P() {
        return C().f801d;
    }

    public int Q() {
        return C().b;
    }

    public int R() {
        return C().f802e;
    }

    public i j(int i) {
        C().f802e = i;
        return this;
    }

    public int S() {
        return this.l;
    }

    public i k(int i) {
        this.l = i;
        return this;
    }

    public int T() {
        return C().f803f;
    }

    public int U() {
        return A().F;
    }

    public i l(int i) {
        A().F = i;
        return this;
    }

    public int V() {
        return this.m;
    }

    public i m(int i) {
        this.m = i;
        return this;
    }

    public int W() {
        return this.n;
    }

    public i n(int i) {
        this.n = i;
        return this;
    }

    public int X() {
        return A().h;
    }

    public i o(int i) {
        A().h = i;
        return this;
    }

    public int Y() {
        return A().k;
    }

    public i p(int i) {
        A().k = i;
        return this;
    }

    public int Z() {
        return A().i;
    }

    public int aa() {
        return A().j;
    }

    public i q(int i) {
        A().i = i;
        return this;
    }

    public int ab() {
        return A().o;
    }

    public i r(int i) {
        if (i == 0 || i == 1 || i == 2) {
            A().o = i;
        }
        return this;
    }

    public int ac() {
        return A().X;
    }

    public i s(int i) {
        A().X = i;
        return this;
    }

    public int ad() {
        return A().V;
    }

    public int ae() {
        return A().l;
    }

    public i t(int i) {
        A().l = i;
        return this;
    }

    @Deprecated
    public int af() {
        return this.p;
    }

    @Deprecated
    public i u(int i) {
        this.p = i;
        return this;
    }

    public float ag() {
        return A().n;
    }

    public i a(float f2) {
        A().n = f2;
        return this;
    }

    public boolean ah() {
        return A().m;
    }

    public i c(boolean z) {
        A().m = z;
        return this;
    }

    public boolean ai() {
        return A().I;
    }

    public int aj() {
        return A().Z;
    }

    public i v(int i) {
        A().Z = i;
        return this;
    }

    public int ak() {
        return C().f801d;
    }

    public i w(int i) {
        C().f801d = i;
        return this;
    }

    public int al() {
        return A().ae;
    }

    public i x(int i) {
        A().ae = i;
        return this;
    }

    public int am() {
        return this.r;
    }

    public int an() {
        return A().ab;
    }

    public i y(int i) {
        A().ab = i;
        return this;
    }

    public i z(int i) {
        A().f825g = i;
        return this;
    }

    public String ao() {
        return this.w;
    }

    public i a(String str) {
        this.w = str;
        return this;
    }

    public boolean ap() {
        return this.x;
    }

    public boolean aq() {
        return this.y;
    }

    public i d(boolean z) {
        this.y = z;
        return this;
    }

    public Object ar() {
        return this.z;
    }

    public i a(Object obj) {
        this.z = obj;
        return this;
    }

    public Object as() {
        return this.A;
    }

    public i b(Object obj) {
        this.A = obj;
        return this;
    }

    public boolean at() {
        return this.B;
    }

    public i e(boolean z) {
        this.B = z;
        return this;
    }

    public String au() {
        return this.C;
    }

    public i b(String str) {
        this.C = str;
        return this;
    }

    public TEBundle av() {
        return b(A().F, A().H, A().J);
    }

    private TEBundle b(int i, boolean z, boolean z2) {
        TEBundle tEBundle = new TEBundle();
        tEBundle.a("roi_on", 0);
        synchronized (A().aj) {
            h.a a = A().aj.a(i, z, z2);
            if (a != null) {
                tEBundle.a("roi_on", a.a);
                tEBundle.a("roi_qp", a.b);
                if (a.c != null) {
                    tEBundle.a("roi_asset_dir", a.c);
                }
                if (NumberInitializer.a(Double.valueOf(a.f826d))) {
                    tEBundle.a("roi_bitrate_ratio", a.f826d);
                }
                tEBundle.a("roi_stretch", A().aj.f829f);
            }
        }
        return tEBundle;
    }

    public int aw() {
        return a(A().F, A().H, A().J);
    }

    public int a(int i, boolean z, boolean z2) {
        synchronized (A().aj) {
            h.a a = A().aj.a(i, z, z2);
            if (a == null) {
                return 0;
            }
            return a.a;
        }
    }

    @Deprecated
    public i a(int i, boolean z) {
        if (z) {
            a(i, 1, true, false);
            a(i, 2, true, false);
        } else {
            a(i, 1, false, false);
            a(i, 1, false, true);
            a(i, 2, false, false);
        }
        return this;
    }

    private i a(int i, int i2, boolean z, boolean z2) {
        synchronized (A().aj) {
            h.a a = A().aj.a(i2, z, z2);
            if (a == null) {
                a = new h.a();
            }
            a.a = i;
            A().aj.a(i2, z, z2, a);
        }
        return this;
    }

    @Deprecated
    public i c(String str) {
        return a(str, 1, false, false);
    }

    private i a(String str, int i, boolean z, boolean z2) {
        synchronized (A().aj) {
            h.a a = A().aj.a(i, z, z2);
            if (a == null) {
                a = new h.a();
            }
            a.c = str;
            A().aj.a(i, z, z2, a);
        }
        return this;
    }

    public boolean ax() {
        return A().H;
    }

    public i f(boolean z) {
        A().H = z;
        return this;
    }

    public i g(boolean z) {
        A().J = z;
        return this;
    }

    public boolean ay() {
        return A().J;
    }

    public boolean az() {
        return (!A().C || A().D == null || A().D.isEmpty()) ? false : true;
    }

    public List<String> aA() {
        return A().D;
    }

    public boolean aB() {
        return this.q;
    }

    public int aC() {
        return A().aP;
    }

    public i A(int i) {
        A().aP = i;
        return this;
    }

    public int aD() {
        return A().af;
    }

    public i B(int i) {
        A().af = i;
        return this;
    }

    public i C(int i) {
        this.s = i;
        return this;
    }

    public boolean aE() {
        return A().ak;
    }

    public Intent aF() {
        return this.D;
    }

    public i a(Intent intent) {
        this.D = intent;
        return this;
    }

    public com.ss.avframework.livestreamv2.f_.a aG() {
        return this.c;
    }

    public i a(long j) {
        A().ap = (int) j;
        return this;
    }

    public long aH() {
        return A().ap;
    }

    public boolean aI() {
        return A().aq;
    }

    public boolean aJ() {
        return A().ar;
    }

    public i d(String str) {
        this.a = str;
        return this;
    }

    public com.ss.avframework.livestreamv2.sdkparams.d aK() {
        return this.f798e.f817f;
    }

    public QuicParams aL() {
        return this.f798e.f818g;
    }

    public RtmpCacheConfig aM() {
        return this.f798e.k;
    }

    public ReconnectConfig aN() {
        return this.f798e.j;
    }

    public NodeOptParams aO() {
        return this.f798e.h;
    }

    public SandboxParams aP() {
        return this.f798e.i;
    }

    public String aQ() {
        return A().al;
    }

    public i e(String str) {
        String str2;
        if (str == null || str.length() <= 32) {
            str2 = str;
        } else {
            str2 = str.substring(0, 32) + "...";
        }
        AVLog.c(4, "LiveStreamBuilder", "set metadata_encoder: " + str2, new Throwable());
        this.t = str;
        return this;
    }

    public String aR() {
        return this.t;
    }

    public boolean aT() {
        return A().aN;
    }

    public JSONObject aU() {
        return this.h;
    }

    private void bR() {
        String str = this.f798e.l;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 106008:
                if (str.equals("kcp")) {
                    c = 0;
                    break;
                }
                break;
            case 114657:
                if (str.equals("tcp")) {
                    c = 1;
                    break;
                }
                break;
            case 114939:
                if (str.equals("tls")) {
                    c = 2;
                    break;
                }
                break;
            case 3482174:
                if (str.equals("quic")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.f799f = "rtmpk://";
                this.f800g = ((Integer) ZeusTransformUtils.preCheckCast(this.f798e.m.get("kcp"), Integer.class, "com.byted.broadcast.lite")).intValue();
                return;
            case 1:
                this.f799f = "rtmp://";
                this.f800g = ((Integer) ZeusTransformUtils.preCheckCast(this.f798e.m.get("tcp"), Integer.class, "com.byted.broadcast.lite")).intValue();
                return;
            case 2:
                this.f799f = "rtmps://";
                this.f800g = ((Integer) ZeusTransformUtils.preCheckCast(this.f798e.m.get("tls"), Integer.class, "com.byted.broadcast.lite")).intValue();
                return;
            case 3:
                this.f799f = "rtmpq://";
                this.f800g = ((Integer) ZeusTransformUtils.preCheckCast(this.f798e.m.get("quic"), Integer.class, "com.byted.broadcast.lite")).intValue();
                return;
            default:
                return;
        }
    }

    public String aV() {
        return z().f815d.getA();
    }

    public String aW() {
        if (!TextUtils.isEmpty(this.k)) {
            return this.k;
        }
        if (!TextUtils.isEmpty(aV())) {
            this.k = aV();
        } else {
            this.k = UUID.randomUUID().toString().replace("-", "");
        }
        return this.k;
    }

    public boolean aX() {
        try {
            RtmpCacheConfig aM = aM();
            if (NumberInitializer.a(Integer.valueOf(aM.getN()))) {
                return aM.getN() > 0;
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            AVLog.b(6, "TinyJson", "parse sdkParams json failed", e2);
            return false;
        }
    }

    public JSONObject aY() {
        return this.b;
    }

    public i f(String str) {
        boolean z;
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                TinyJson.a(jSONObject, com.ss.avframework.livestreamv2.sdkparams.e.class, this.f798e);
                this.b = jSONObject;
                bR();
                com.ss.avframework.livestreamv2.sdkparams.h hVar = this.f798e.o;
                if (NumberInitializer.a(Integer.valueOf(hVar.a)) && NumberInitializer.a(Integer.valueOf(hVar.b))) {
                    if (this.m > this.n) {
                        this.m = Math.max(hVar.a, hVar.b);
                        this.n = Math.min(hVar.a, hVar.b);
                    } else {
                        this.m = Math.min(hVar.a, hVar.b);
                        this.n = Math.max(hVar.a, hVar.b);
                    }
                }
                int i = hVar.q;
                if (i == 0 || i == 1) {
                    YuvConverter.a(i);
                }
                if (!TextUtils.isEmpty(hVar.G)) {
                    hVar.F = TextUtils.equals(hVar.G, "bytevc1") ? 2 : 1;
                }
                if (hVar.L != null || hVar.K != null) {
                    boolean z2 = hVar.K != null && hVar.K.booleanValue();
                    boolean z3 = hVar.L != null && hVar.L.booleanValue();
                    if (!z2 && !z3) {
                        z = false;
                        hVar.J = z;
                    }
                    z = true;
                    hVar.J = z;
                }
                if (TextUtils.equals(hVar.W, "CQ")) {
                    hVar.V = 0;
                } else if (TextUtils.equals(hVar.W, "VBR")) {
                    hVar.V = 1;
                } else if (TextUtils.equals(hVar.W, "CBR")) {
                    hVar.V = 2;
                }
                if (TextUtils.equals(hVar.Y, "baseline")) {
                    hVar.X = 1;
                } else if (TextUtils.equals(hVar.Y, "high")) {
                    hVar.X = 3;
                } else if (TextUtils.equals(hVar.Y, "main")) {
                    hVar.X = 2;
                }
                if (com.ss.avframework.livestreamv2.k_.b.a(hVar.aa, "MediaCodec")) {
                    hVar.Z = 2;
                } else if (com.ss.avframework.livestreamv2.k_.b.a(hVar.aa, "ffmpeg")) {
                    hVar.Z = 3;
                } else if (com.ss.avframework.livestreamv2.k_.b.a(hVar.aa, "fdk-aac")) {
                    hVar.Z = 1;
                }
                if (!TextUtils.isEmpty(hVar.ac)) {
                    if (com.ss.avframework.livestreamv2.k_.b.a(hVar.ac, "AAC-HEv2")) {
                        hVar.ab = 3;
                    } else if (com.ss.avframework.livestreamv2.k_.b.a(hVar.ac, "AAC-HE")) {
                        hVar.ab = 2;
                    } else {
                        hVar.ab = 1;
                    }
                }
                if (hVar.ah != null) {
                    a(hVar.ah.booleanValue() ? 1 : 0, false);
                }
                if (hVar.ai != null) {
                    a(hVar.ai.booleanValue() ? 1 : 0, true);
                }
                if (hVar.ap > 0 && hVar.ap < 180) {
                    hVar.ap *= 1000;
                }
                GLThreadManager.a(hVar.aD);
                com.ss.avframework.utils.c.a(hVar.aE);
                com.ss.avframework.utils.g.a(hVar.aI, hVar.aJ, hVar.aG, hVar.aH, hVar.aK);
                if (this.f798e.k.getA() == Integer.MAX_VALUE) {
                    this.f798e.k.a(ae());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                AVLog.b(6, "TinyJson", "parse sdkParams json failed", e2);
            }
        }
        return this;
    }

    public e a(Handler handler, Handler handler2, AudioDeviceModule audioDeviceModule, com.ss.avframework.effect.b bVar) {
        return new h(this, handler, handler2, audioDeviceModule, (com.ss.avframework.effect.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.effect.b.class, "com.byted.broadcast.lite"));
    }

    public Context getContext() {
        return this.E;
    }

    public i a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.E = ZeusTransformUtils.wrapperContext(context2 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null, "com.byted.broadcast.lite");
        ContextUtils.initApplicationContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        JNIUtils.setClassLoader(this.E.getClassLoader());
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void aZ() {
        this.E = ZeusTransformUtils.wrapperContext(null, "com.byted.broadcast.lite");
        this.A = null;
        this.z = null;
        this.c = new com.ss.avframework.livestreamv2.f_.a() { // from class: com.ss.avframework.livestreamv2.i.1
            @Override // com.ss.avframework.livestreamv2.f_.a
            public void a(JSONObject jSONObject) {
            }
        };
        this.D = null;
    }

    public boolean ba() {
        return A().N;
    }

    public int bb() {
        return this.f800g;
    }

    public String bc() {
        return this.f799f;
    }

    public boolean bd() {
        return A().O;
    }

    public boolean be() {
        return D().i;
    }

    public int bf() {
        return D().j;
    }

    public int bg() {
        return D().k;
    }

    public boolean bh() {
        return D().l;
    }

    public boolean bi() {
        return D().m;
    }

    public boolean bj() {
        return D().n;
    }

    public int bk() {
        return D().s;
    }

    public boolean bl() {
        return D().t;
    }

    public boolean bm() {
        return D().o;
    }

    public boolean bn() {
        return D().r;
    }

    public int bo() {
        return D().p;
    }

    public String bp() {
        return D().u;
    }

    public boolean bq() {
        return A().ao;
    }

    public boolean br() {
        return A().R;
    }

    public double bs() {
        return A().Q;
    }

    public boolean bt() {
        return z().s != null && z().s.getA();
    }

    public int bu() {
        if (z().s != null) {
            return z().s.getB();
        }
        return 30;
    }

    public int bv() {
        if (z().s != null) {
            return z().s.getC();
        }
        return 20;
    }

    public boolean bw() {
        return z().u;
    }

    public boolean bx() {
        return A().P;
    }

    public boolean by() {
        return z().f815d.getB();
    }

    public int bz() {
        return z().f815d.getC();
    }

    public int bA() {
        return A().aW;
    }

    public int bB() {
        return A().aX;
    }

    public int bC() {
        return A().aY;
    }

    public int bD() {
        return A().aZ;
    }

    public int bE() {
        return A().ba;
    }

    public String bF() {
        return A().bb;
    }

    public boolean bG() {
        return z().f816e.getB();
    }

    public boolean bH() {
        return z().f816e.getC();
    }

    public boolean bI() {
        return z().f816e.getF845d();
    }

    public int bJ() {
        return z().f816e.getF846e();
    }

    public boolean bK() {
        return z().f816e.getF847f();
    }

    public boolean bL() {
        return z().f816e.getF848g();
    }

    public boolean bM() {
        return A().aF;
    }

    public boolean bN() {
        return A().M;
    }

    public boolean bO() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean bP() {
        return A().p;
    }

    private int a(TEBundle tEBundle, String str, int i, Boolean[] boolArr) {
        int a;
        if (!tEBundle.d(str) || i == (a = tEBundle.a(str))) {
            return i;
        }
        boolArr[0] = Boolean.TRUE;
        return a;
    }

    private int a(int i, int i2) {
        return (((i + i2) - 1) / i2) * i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(TEBundle tEBundle) {
        com.ss.avframework.livestreamv2.sdkparams.h A = A();
        Boolean[] boolArr = {false};
        Boolean[] boolArr2 = {false};
        this.m = a(tEBundle, "width", this.m, boolArr);
        this.n = a(tEBundle, "height", this.n, boolArr);
        if (tEBundle.d("capWidthRate") && tEBundle.d("capHeightRate")) {
            int c = (int) (tEBundle.c("capWidthRate") * this.m);
            int c2 = (int) (tEBundle.c("capHeightRate") * this.n);
            if (c > 0 && c2 > 0) {
                A.c = a(c, 2);
                A.f822d = a(c2, 2);
            }
        } else {
            A.c = a(tEBundle, "cap_adapted_width", A.c, boolArr2);
            A.f822d = a(tEBundle, "cap_adapted_height", A.f822d, boolArr2);
        }
        A.f823e = a(tEBundle, "cap_adapted_quirks", A.f823e, boolArr2);
        A.l = a(tEBundle, "fps", A.l, boolArr);
        A.h = a(tEBundle, "defaultBitrate", A.h, boolArr);
        A.i = a(tEBundle, "minBitrate", A.i, boolArr);
        A.k = a(tEBundle, "maxBitrate", A.k, boolArr);
        if (aX()) {
            RtmpCacheConfig aM = aM();
            aM.a(a(tEBundle, "initFps", aM.getA(), boolArr));
            aM.b(a(tEBundle, "minFps", aM.getB(), boolArr));
            aM.c(a(tEBundle, "maxFps", aM.getC(), boolArr));
        }
        return boolArr[0].booleanValue();
    }

    public boolean bQ() {
        return this.j;
    }
}
