package com.ss.avframework.livestreamv2.c_.b_;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.Log;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.avframework.livestreamv2.c_.b_;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.ss.avframework.livestreamv2.c_.b_.f_.e;
import com.ss.avframework.livestreamv2.k_.a;
import com.ss.avframework.livestreamv2.sdkparams.o;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.c_.e;
import com.ss.bytertc.engine.h;
import com.ss.bytertc.engine.handler.a;
import com.ss.bytertc.engine.utils.c;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ClientImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a implements com.ss.avframework.livestreamv2.c_.b {
    private com.ss.avframework.livestreamv2.c_.b_.f_.a A;
    private com.ss.avframework.livestreamv2.c_.b_.e_.b B;
    private com.ss.avframework.livestreamv2.c_.b_.d_.d C;
    private RunnableC0027a D;
    private boolean E;
    private o F;
    private com.ss.avframework.livestreamv2.c_.b_.h_.e G;
    private com.ss.avframework.livestreamv2.c_.b_.a_.c H;
    private com.ss.avframework.livestreamv2.c_.b_.h_.h I;
    private com.ss.avframework.livestreamv2.c_.b_.a_.e J;
    private AtomicLong K;
    private Map<String, Boolean> L;
    private long M;
    private volatile boolean N;
    private int O;
    private b.d P;
    private com.ss.avframework.livestreamv2.c_.b_.h_.b Q;
    private int R;
    private String S;
    private String T;
    private JSONObject U;
    private JSONObject V;
    private JSONObject W;
    private final boolean X;
    private b.c Y;
    private boolean Z;
    public boolean a;
    private b.e aa;
    private com.ss.avframework.livestreamv2.c_.b_.c_.a ab;
    private com.ss.bytertc.engine.b ac;
    private b.e ad;
    private com.ss.bytertc.engine.handler.a ae;
    private com.ss.bytertc.engine.handler.a af;
    private com.ss.avframework.livestreamv2.c_.b_.h_.a ag;
    private com.ss.avframework.livestreamv2.c_.b_.h_.c ah;
    private com.ss.avframework.livestreamv2.c_.b_.a_.a ai;
    public boolean b;
    protected com.ss.avframework.livestreamv2.c_.b_.h_.d c;

    /* renamed from: d, reason: collision with root package name */
    protected Map<String, com.ss.avframework.livestreamv2.c_.b_.h_.i> f548d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f549e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f550f;

    /* renamed from: g, reason: collision with root package name */
    protected com.ss.avframework.livestreamv2.c_.b_.a_.b f551g;
    protected com.ss.avframework.livestreamv2.c_.b_.a_.f h;
    protected b.InterfaceC0028b i;
    protected int j;
    protected int k;
    protected Map<String, Long> l;
    protected List<String> m;
    public boolean n;
    protected boolean o;
    protected Runnable p;
    protected boolean q;
    public String r;
    public boolean s;
    protected VideoMixer.VideoMixerDescription t;
    private final String u;
    private f v;
    private g w;
    private com.ss.bytertc.engine.e_.c x;
    private com.ss.bytertc.engine.e_.d y;
    private com.ss.avframework.livestreamv2.c_.b_.f_.b z;

    public a(com.ss.bytertc.engine.e_.c cVar, com.ss.avframework.livestreamv2.c_.b_.e_.b bVar, com.ss.avframework.livestreamv2.c_.b_.h_.e eVar, com.ss.avframework.livestreamv2.c_.b_.h_.h hVar, com.ss.avframework.livestreamv2.c_.b_.a_.c cVar2, com.ss.avframework.livestreamv2.c_.b_.a_.e eVar2, com.ss.avframework.livestreamv2.c_.b_.c_.a aVar, g gVar) {
        com.ss.avframework.livestreamv2.c_.b_.h_.e eVar3 = (com.ss.avframework.livestreamv2.c_.b_.h_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.avframework.livestreamv2.c_.b_.h_.e.class, "com.byted.broadcast.lite");
        com.ss.avframework.livestreamv2.c_.b_.h_.h hVar2 = (com.ss.avframework.livestreamv2.c_.b_.h_.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.ss.avframework.livestreamv2.c_.b_.h_.h.class, "com.byted.broadcast.lite");
        com.ss.avframework.livestreamv2.c_.b_.a_.c cVar3 = (com.ss.avframework.livestreamv2.c_.b_.a_.c) ZeusTransformUtils.wrapperContextForParams(cVar2, com.ss.avframework.livestreamv2.c_.b_.a_.c.class, "com.byted.broadcast.lite");
        com.ss.avframework.livestreamv2.c_.b_.a_.e eVar4 = (com.ss.avframework.livestreamv2.c_.b_.a_.e) ZeusTransformUtils.wrapperContextForParams(eVar2, com.ss.avframework.livestreamv2.c_.b_.a_.e.class, "com.byted.broadcast.lite");
        this.u = "ClientImpl";
        this.f548d = new ConcurrentHashMap();
        this.f549e = true;
        this.f550f = false;
        this.l = new ConcurrentHashMap();
        this.K = new AtomicLong();
        this.m = new ArrayList();
        this.L = new ConcurrentHashMap();
        this.M = 0L;
        this.N = false;
        this.O = 0;
        this.R = -1;
        this.S = "";
        this.T = "";
        this.V = null;
        this.W = null;
        this.q = false;
        this.Y = null;
        this.Z = true;
        this.s = false;
        this.t = null;
        this.ac = new com.ss.bytertc.engine.b() { // from class: com.ss.avframework.livestreamv2.c_.b_.a_.7
            private long b = 0;
        };
        this.ad = new AnonymousClass8();
        this.ae = new com.ss.bytertc.engine.handler.a() { // from class: com.ss.avframework.livestreamv2.c_.b_.a_.9
        };
        this.af = new com.ss.bytertc.engine.handler.a() { // from class: com.ss.avframework.livestreamv2.c_.b_.a_.10
            @Override // com.ss.bytertc.engine.handler.a
            public void a(int i) {
                AVLog.a(Integer.valueOf(i));
                a.this.ae.a(i);
                a.this.ad.a(a.this, -3, i, new Exception("onError, code: " + i));
            }

            @Override // com.ss.bytertc.engine.handler.a
            public void a(a.C0045a c0045a) {
                AVLog.a(new Object[0]);
                a.this.ae.a(c0045a);
                a.this.z.b();
                a.this.A.e();
                long[] jArr = new long[2];
                a.this.A.a(jArr);
                a.this.z.a(jArr);
            }

            @Override // com.ss.bytertc.engine.handler.a
            public void a(String str, JSONObject jSONObject) {
                a.this.ae.a(str, jSONObject);
                a.this.w.a(str, jSONObject);
            }

            @Override // com.ss.bytertc.engine.handler.a
            public void a(c.a aVar2, String str, Throwable th) {
                a.this.ae.a(aVar2, str, th);
                int i = AnonymousClass5.b[aVar2.ordinal()];
                int i2 = 4;
                if (i == 1) {
                    i2 = 2;
                } else if (i == 2) {
                    i2 = 3;
                } else if (i != 3) {
                    if (i == 4) {
                        i2 = 5;
                    } else if (i != 5) {
                        return;
                    } else {
                        i2 = 6;
                    }
                }
                AVLog.a c = AVLog.c();
                if (c == null || i2 < a.this.F.h) {
                    return;
                }
                c.a(5, "BYTE_RTC", "[" + i2 + "] " + str, th);
            }
        };
        this.ag = new com.ss.avframework.livestreamv2.c_.b_.h_.a() { // from class: com.ss.avframework.livestreamv2.c_.b_.a_.2
        };
        this.ah = new com.ss.avframework.livestreamv2.c_.b_.h_.c() { // from class: com.ss.avframework.livestreamv2.c_.b_.a_.3
            long a = 0;
            int b = 0;
        };
        this.ai = new com.ss.avframework.livestreamv2.c_.b_.a_.a() { // from class: com.ss.avframework.livestreamv2.c_.b_.a_.4
            long a = 0;
            int b = 0;
        };
        AVLog.a(new Object[0]);
        AVLog.e("ClientImpl", "<init> " + this);
        f d2 = gVar.d();
        this.v = d2;
        this.a = false;
        this.b = false;
        this.w = gVar;
        this.B = bVar;
        this.ab = aVar;
        this.F = d2.g();
        this.x = cVar;
        cVar.d(bVar.u());
        f(bVar.u());
        this.x.a(this.af);
        com.ss.bytertc.engine.e_.d k = this.x.k();
        this.y = k;
        this.r = k.f967f;
        this.z = new com.ss.avframework.livestreamv2.c_.b_.f_.b(this.y, this.B, this.w);
        com.ss.avframework.livestreamv2.c_.b_.f_.c cVar4 = new com.ss.avframework.livestreamv2.c_.b_.f_.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.B.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.B);
        this.A = cVar4;
        this.C = new com.ss.avframework.livestreamv2.c_.b_.d_.d(this, bVar, cVar, this.z, cVar4, this.F, this.af, this.y, gVar, this.ad);
        this.G = eVar3;
        this.H = cVar3;
        this.I = hVar2;
        this.J = eVar4;
        this.X = this.B.s();
        if (this.R == -1) {
            o oVar = this.F;
            if (oVar != null && oVar.f849d) {
                this.R = 1;
            } else {
                this.R = 0;
            }
        }
        this.Q = new com.ss.avframework.livestreamv2.c_.b_.h_.b();
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void a() {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$1PeVxDap_wd-4-M1EuyWg2LYZtQ
            @Override // java.lang.Runnable
            public final void run() {
                a.this.F();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() {
        AVLog.e("ClientImpl", "start()" + this);
        this.z.b("start", "" + this + " ,TimeStamp:" + System.currentTimeMillis());
        if (this.n) {
            AVLog.g("ClientImpl", "client already started start again, why?");
            return;
        }
        this.n = true;
        this.A.c();
        this.s = false;
        o();
        this.z.a();
        StringBuilder sb = new StringBuilder();
        sb.append("optimize open: ");
        sb.append(this.F.f852g);
        sb.append(" mixStreamType: ");
        sb.append(this.v.b() == a.g.SERVER_MIX);
        sb.append(" isAnchor: ");
        sb.append(this.B.f() == a.d.ANCHOR);
        AVLog.f("ClientImpl", sb.toString());
        if (this.F.f852g && this.v.b() == a.g.SERVER_MIX && this.B.f() == a.d.ANCHOR) {
            AVLog.f("ClientImpl", "start interact with optimize");
            a.b bVar = new a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$PkupGHAW8x2wCU-DX_T4YGy_G7A
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.G();
                }
            }, new int[]{1});
            this.p = bVar;
            this.C.a(bVar);
            p();
            return;
        }
        AVLog.f("ClientImpl", "start interact without optimize");
        this.w.b(this);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        this.w.b(this);
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void b() {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$lCixonrWlfTzSuuc2Dq0efkLn54
            @Override // java.lang.Runnable
            public final void run() {
                a.this.E();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        AVLog.e("ClientImpl", "joinChannel()" + this);
        this.z.b("joinChannel", "" + this + " ,TimeStamp:" + System.currentTimeMillis());
        if (this.n) {
            AVLog.g("ClientImpl", "client already started, joinChannel again, why?");
            return;
        }
        this.n = true;
        this.s = false;
        g gVar = this.w;
        if (gVar != null) {
            gVar.a();
        }
        this.z.a();
        x();
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void c() {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$CMOnkZa038vOEGMj4D82BE3NDTQ
            @Override // java.lang.Runnable
            public final void run() {
                a.this.D();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        AVLog.e("ClientImpl", "startPushData()" + this);
        this.z.b("startPushData", "" + this + " ,TimeStamp:" + System.currentTimeMillis());
        if (!this.n) {
            AVLog.g("ClientImpl", "client not joinChannel before startPushData!");
            return;
        }
        if (this.o) {
            AVLog.g("ClientImpl", "client already push data, need not call again");
            return;
        }
        this.w.c(this);
        boolean z = this.B.n() && this.Z;
        AVLog.g("ClientImpl", "LiveRtcEngine.enableLocalAudio(" + z + ")");
        g(z);
        this.o = true;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void d() {
        AVLog.e("ClientImpl", "startInteract()" + this);
        this.z.b("startInteract", "" + this + " ,TimeStamp:" + System.currentTimeMillis());
        if (!this.n) {
            AVLog.g("ClientImpl", "client not joinChannel before startInteract!");
            return;
        }
        this.A.c();
        o();
        this.w.d(this);
        this.C.f();
        this.z.a(0);
        b.d dVar = this.P;
        if (dVar != null) {
            dVar.a(this);
        }
        g();
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void e() {
        q();
        AVLog.e("ClientImpl", "begin release [" + this + "]");
        this.z.b("stop", "" + this + " ,TimeStamp:" + System.currentTimeMillis());
        if (!this.n) {
            AVLog.g("ClientImpl", "client already stopped stop again, why?");
            return;
        }
        this.n = false;
        com.ss.avframework.livestreamv2.c_.j a = this.v.a();
        if (a != null && a.q() != null) {
            this.w.a(a.q().V(), a.q().W());
        }
        this.A.d();
        o();
        StringBuilder sb = new StringBuilder();
        sb.append("optimize open: ");
        sb.append(this.F.f852g);
        sb.append(" mixStreamType: ");
        sb.append(this.v.b() == a.g.SERVER_MIX);
        sb.append(" isAnchor : ");
        sb.append(this.B.f() == a.d.ANCHOR);
        AVLog.f("ClientImpl", sb.toString());
        if (this.F.f852g && this.v.b() == a.g.SERVER_MIX && this.B.f() == a.d.ANCHOR) {
            AVLog.f("ClientImpl", "stop interact with optimize");
            this.w.a(this, this.B, new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$NsHDWkd8qvkGbyVCCVUK1T5-_c8
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.B();
                }
            });
        } else {
            AVLog.f("ClientImpl", "stop interact without optimize");
            r();
            this.w.a(this, this.B, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$IzVSpnbVuKN30WPVs7ajNZsTNSE
            @Override // java.lang.Runnable
            public final void run() {
                a.this.C();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        r();
        g();
        if (this.B.q() == a.g.CLIENT_MIX || this.B.q() == a.g.RTC_CLIENT_MIX) {
            s();
        }
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void f() {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$PtBAkfj-I2pzOeoe7Sf5zAfBSUA
            @Override // java.lang.Runnable
            public final void run() {
                a.this.A();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        AVLog.e("ClientImpl", "dispose " + this);
        this.z.b("dispose", "" + this + " ,TimeStamp:" + System.currentTimeMillis());
        if (this.w.a(this)) {
            this.a = true;
            this.b = true;
            this.o = false;
            AVLog.a(new Object[0]);
            this.P = null;
            this.z = new com.ss.avframework.livestreamv2.c_.b_.f_.b(new com.ss.bytertc.engine.e_.d(), new com.ss.avframework.livestreamv2.c_.b_.e_.a(), null);
            this.i = null;
            this.ai = null;
            this.ah = null;
            if (l()) {
                this.w.e();
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void g() {
        AVLog.a(new Object[0]);
        boolean f2 = f(true);
        this.z.b("invalidateSei", "" + this + " mixStreamDone: " + f2);
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void a(final JSONObject jSONObject, final b.a aVar) {
        if (jSONObject == null || aVar.ordinal() == 0) {
            return;
        }
        if (this.B.a() != null && Thread.currentThread() != this.B.a().getLooper().getThread()) {
            this.B.a().post(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.a_.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(jSONObject, aVar);
                }
            });
            return;
        }
        if (this.B.q() == a.g.SERVER_MIX) {
            try {
                if (this.U == null) {
                    this.U = jSONObject;
                }
                this.U.put("dynamicLabel", "TTLive");
                this.U.put("frameType", aVar.ordinal());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (this.C.i()) {
                f(false);
            }
        }
        this.C.a(this.U);
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void a(final boolean z) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$iJ3CKtPwNfp3YQMRwlvdYYu92Bo
            @Override // java.lang.Runnable
            public final void run() {
                a.this.l(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(boolean z) {
        AVLog.a(Boolean.valueOf(z));
        this.z.b("switchAudio", "" + this + ", enable " + z);
        com.ss.bytertc.engine.e_.c cVar = this.x;
        if (cVar != null) {
            cVar.a(z ? com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF : com.ss.bytertc.engine.c_.f.MUTE_STATE_ON);
        }
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void b(final boolean z) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$4xdIlsN-UY8bda3Xig5699pzsu0
            @Override // java.lang.Runnable
            public final void run() {
                a.this.k(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(boolean z) {
        this.q = z;
        this.z.b("muteLocalVideoStream", "mute " + z);
        this.x.c(z ? com.ss.bytertc.engine.c_.f.MUTE_STATE_ON : com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void c(final boolean z) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$3GGnFrARbl67UgOu2Is_bt1J9wU
            @Override // java.lang.Runnable
            public final void run() {
                a.this.j(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(boolean z) {
        AVLog.a(Boolean.valueOf(z));
        this.z.b("muteAllRemoteAudioStreams", "" + this + ", mute " + z);
        this.x.b(z ? com.ss.bytertc.engine.c_.f.MUTE_STATE_ON : com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
    }

    public void e(final boolean z) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$2dnj5WYYYUUDwM5LWEEEsXwzB7A
            @Override // java.lang.Runnable
            public final void run() {
                a.this.i(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(boolean z) {
        AVLog.a(Boolean.valueOf(z));
        this.z.b("muteAllRemoteVideoStreams", "" + this + ", mute " + z);
        this.x.d(z ? com.ss.bytertc.engine.c_.f.MUTE_STATE_ON : com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void a(final String str, final boolean z) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$yqaG9fUJ1Hpx5yE0q_mLc10ZaUM
            @Override // java.lang.Runnable
            public final void run() {
                a.this.d(str, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(String str, boolean z) {
        AVLog.a(str, Boolean.valueOf(z));
        this.z.b("muteRemoteAudioStream", "" + this + ", interactId " + str + ", mute " + z);
        this.x.a(str, z ? com.ss.bytertc.engine.c_.f.MUTE_STATE_ON : com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
        f(false);
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void b(final String str, final boolean z) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$Zz-FjiW7G5HWu88ELxE89Ks4-vQ
            @Override // java.lang.Runnable
            public final void run() {
                a.this.c(str, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str, boolean z) {
        AVLog.a(str, Boolean.valueOf(z));
        this.z.b("muteRemoteVideoStream", "" + this + ", interactId " + str + ", mute " + z);
        this.x.b(str, z ? com.ss.bytertc.engine.c_.f.MUTE_STATE_ON : com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
        f(true);
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void h() {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$dQWujYTvVjyz9X_2Dl8wRDd2p-8
            @Override // java.lang.Runnable
            public final void run() {
                a.this.z();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        this.z.b("enableRtcPhoneListener", "" + this);
        this.x.n();
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void i() {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$mHaFjcNxJnftV3IiG5hPDdf4mjI
            @Override // java.lang.Runnable
            public final void run() {
                a.this.y();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        this.z.b("disableRtcPhoneListener", "" + this);
        this.x.o();
    }

    public void a(final a.g gVar) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$jamq91_PiGfLTDcNMp9hb694a8M
            @Override // java.lang.Runnable
            public final void run() {
                a.this.b(gVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(a.g gVar) {
        if (this.B.f() == a.d.ANCHOR) {
            this.z.b("switchMixType", "serverMode:" + gVar);
            this.w.a(gVar);
            f(true);
            this.C.b(gVar);
        }
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void a(final a.e eVar) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.a_.6
            @Override // java.lang.Runnable
            public void run() {
                a.this.B.a(eVar);
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void a(final String str) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$yZMT7NfjTh11Y9TDuLLbcCmLXwk
            @Override // java.lang.Runnable
            public final void run() {
                a.this.i(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(String str) {
        AVLog.a(str);
        this.z.b("updateRtcExtInfo", "" + this + ", config " + str);
        this.B.g(str);
        f(str);
        this.x.e(str);
        this.y = this.x.k();
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void b(final String str) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$3rsPyRUVc503AK-O0_LgytoGe2A
            @Override // java.lang.Runnable
            public final void run() {
                a.this.h(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(17:1|2|3|(1:7)|9|10|11|(2:15|(10:19|20|21|22|(1:26)|27|(2:35|36)|(1:43)|44|45))|49|21|22|(2:24|26)|27|(5:29|31|33|35|36)|(3:39|41|43)|44|45) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void h(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r0 = "fps"
            java.lang.String r1 = "height"
            java.lang.String r2 = "defaultBitrate"
            java.lang.String r3 = "width"
            java.lang.String r4 = "mixOnClient"
            java.lang.String r5 = "PushBase"
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L26
            r6.<init>(r11)     // Catch: org.json.JSONException -> L26
            org.json.JSONObject r6 = r6.getJSONObject(r5)     // Catch: org.json.JSONException -> L26
            boolean r7 = r6.isNull(r4)     // Catch: org.json.JSONException -> L26
            if (r7 != 0) goto L26
            com.ss.avframework.livestreamv2.c_.b_.g r7 = r10.w     // Catch: org.json.JSONException -> L26
            if (r7 == 0) goto L26
            org.json.JSONObject r4 = r6.getJSONObject(r4)     // Catch: org.json.JSONException -> L26
            r7.a(r4)     // Catch: org.json.JSONException -> L26
        L26:
            r4 = 4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "update Sdk Params:"
            r6.append(r7)
            r6.append(r11)
            java.lang.String r6 = r6.toString()
            r8 = 0
            java.lang.String r9 = "ClientImpl"
            com.ss.avframework.utils.AVLog.b(r4, r9, r6, r8)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r7)
            r4.append(r11)
            java.lang.String r4 = r4.toString()
            com.ss.avframework.utils.AVLog.e(r9, r4)
            com.ss.avframework.livestreamv2.c_.b_.e_.b r4 = r10.B
            com.ss.avframework.livestreamv2.c_.b_.e_.a$f r4 = r4.r()
            r6 = 0
            r7 = 1
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb5
            r8.<init>(r11)     // Catch: java.lang.Exception -> Lb5
            org.json.JSONObject r11 = r8.getJSONObject(r5)     // Catch: java.lang.Exception -> Lb5
            boolean r5 = r11.isNull(r3)     // Catch: java.lang.Exception -> Lb5
            if (r5 != 0) goto L86
            boolean r5 = r11.isNull(r1)     // Catch: java.lang.Exception -> Lb5
            if (r5 != 0) goto L86
            int r3 = r11.getInt(r3)     // Catch: java.lang.Exception -> Lb5
            int r1 = r11.getInt(r1)     // Catch: java.lang.Exception -> Lb5
            int r5 = r4.a()     // Catch: java.lang.Exception -> Lb5
            if (r5 != r3) goto L81
            int r5 = r4.b()     // Catch: java.lang.Exception -> Lb5
            if (r5 == r1) goto L86
        L81:
            r4.a(r3, r1)     // Catch: java.lang.Exception -> Lb5
            r1 = 1
            goto L87
        L86:
            r1 = 0
        L87:
            boolean r3 = r11.isNull(r2)     // Catch: java.lang.Exception -> Lb3
            if (r3 != 0) goto L98
            int r2 = r11.getInt(r2)     // Catch: java.lang.Exception -> Lb3
            r3 = 10000(0x2710, float:1.4013E-41)
            if (r2 <= r3) goto L98
            r4.a(r2)     // Catch: java.lang.Exception -> Lb3
        L98:
            boolean r2 = r11.isNull(r0)     // Catch: java.lang.Exception -> Lb3
            if (r2 != 0) goto Lb6
            int r11 = r11.getInt(r0)     // Catch: java.lang.Exception -> Lb3
            if (r11 <= 0) goto Lb6
            r0 = 60
            if (r11 > r0) goto Lb6
            int r0 = r4.d()     // Catch: java.lang.Exception -> Lb3
            if (r0 == r11) goto Lb6
            r4.b(r11)     // Catch: java.lang.Exception -> Lb3
            r1 = 1
            goto Lb6
        Lb3:
            goto Lb6
        Lb5:
            r1 = 0
        Lb6:
            if (r1 == 0) goto Led
            com.ss.avframework.livestreamv2.c_.b_.e_.b r11 = r10.B
            com.ss.avframework.livestreamv2.c_.b_.e_.a$g r11 = r11.q()
            com.ss.avframework.livestreamv2.c_.b_.e_.a$g r0 = com.ss.avframework.livestreamv2.c_.b_.e_.a.g.SERVER_MIX
            if (r11 != r0) goto Led
            boolean r11 = r10.b
            if (r11 != 0) goto Led
            com.ss.bytertc.engine.e_.c r11 = r10.x
            r11.b()
            com.ss.avframework.livestreamv2.c_.b_.f_.b r11 = r10.z
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            r0.append(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "disableLiveTranscoding"
            r11.b(r1, r0)
            com.ss.avframework.livestreamv2.c_.b_.d_.d r11 = r10.C
            r11.f()
            com.ss.avframework.livestreamv2.c_.b_.f_.b r11 = r10.z
            r11.a(r6)
        Led:
            r10.f(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.c_.b_.a_.h(java.lang.String):void");
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void c(final String str) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$tuoL3e9WsKfUfUDhVFroWnnuG9M
            @Override // java.lang.Runnable
            public final void run() {
                a.this.g(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.isNull(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE) || !"push".equals(jSONObject.getString(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE))) {
                return;
            }
            a(jSONObject.getString("command"), new JSONObject(jSONObject.getString("params")));
        } catch (Exception e2) {
            AVLog.h("ClientImpl", "sendSdkControlMsg error:" + e2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void d(final boolean z) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$JdZ_4EvDFfsuy-KEAFRp5dzX6ug
            @Override // java.lang.Runnable
            public final void run() {
                a.this.h(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(boolean z) {
        a(z, true);
    }

    public void a(final boolean z, final boolean z2) {
        if (this.v != null) {
            com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$VkZOkMluZzdT-qV8DiS8LCaTDow
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.b(z, z2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z, boolean z2) {
        AVLog.e("ClientImpl", "enableAllRemoteRender, canRender: " + z + ", enableAllSubscribeRemoteVideo: " + z2 + this);
        this.z.b("enableAllRemoteRender", "canRender: " + z + " , enableAllSubscribeRemoteVideo: " + z2 + this + " ,TimeStamp:" + System.currentTimeMillis());
        if (z2) {
            this.f549e = z;
            Iterator<com.ss.avframework.livestreamv2.c_.b_.h_.i> it = this.f548d.values().iterator();
            while (it.hasNext()) {
                com.ss.avframework.livestreamv2.c_.b_.h_.i iVar = (com.ss.avframework.livestreamv2.c_.b_.h_.i) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.c_.b_.h_.i.class, "com.byted.broadcast.lite");
                iVar.a(z);
                iVar.b();
            }
            this.x.b(z ? com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF : com.ss.bytertc.engine.c_.f.MUTE_STATE_ON);
            c(!z);
            return;
        }
        this.f549e = z;
        Iterator<com.ss.avframework.livestreamv2.c_.b_.h_.i> it2 = this.f548d.values().iterator();
        while (it2.hasNext()) {
            com.ss.avframework.livestreamv2.c_.b_.h_.i iVar2 = (com.ss.avframework.livestreamv2.c_.b_.h_.i) ZeusTransformUtils.preCheckCast(it2.next(), com.ss.avframework.livestreamv2.c_.b_.h_.i.class, "com.byted.broadcast.lite");
            iVar2.a(z);
            iVar2.b();
        }
        this.x.d(z ? com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF : com.ss.bytertc.engine.c_.f.MUTE_STATE_ON);
        e(!z);
        this.x.b(z ? com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF : com.ss.bytertc.engine.c_.f.MUTE_STATE_ON);
        c(!z);
    }

    public com.ss.bytertc.engine.e_.c k() {
        return this.x;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public com.ss.avframework.livestreamv2.c_.b_.e_.a j() {
        return this.B;
    }

    /* compiled from: ClientImpl.java */
    /* renamed from: com.ss.avframework.livestreamv2.c_.b_.a$8, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class AnonymousClass8 implements b.e {
@Override // com.ss.avframework.livestreamv2.c_.b_.e
        public void a(com.ss.avframework.livestreamv2.c_.b bVar, int i, long j, Object... objArr) {
            com.ss.avframework.livestreamv2.c_.b bVar2 = (com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite");
            Handler b = com.ss.avframework.livestreamv2.c_.b_.g.a.b();
            if (b == null || b.getLooper().getThread() == Thread.currentThread()) {
                b.e eVar = a.this.aa;
                if (eVar != null) {
                    eVar.a(bVar2, i, j, objArr);
                    return;
                }
                return;
            }
            b.post(new Runnable(this, bVar2, i, j, objArr) { // from class: com.ss.avframework.livestreamv2.c_.b_.a_.8.1
                final /* synthetic */ com.ss.avframework.livestreamv2.c_.b a;
                final /* synthetic */ int b;
                final /* synthetic */ long c;

                /* renamed from: d, reason: collision with root package name */
                final /* synthetic */ Object[] f552d;

                /* renamed from: e, reason: collision with root package name */
                final /* synthetic */ AnonymousClass8 f553e;

                {
                    com.ss.avframework.livestreamv2.c_.b bVar3 = (com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite");
                    this.f553e = this;
                    this.a = bVar3;
                    this.b = i;
                    this.c = j;
                    this.f552d = objArr;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.f553e.a(this.a, this.b, this.c, this.f552d);
                }
            });
        }

        @Override // com.ss.avframework.livestreamv2.c_.b_.e
        public void a(com.ss.avframework.livestreamv2.c_.b bVar, int i, long j, Exception exc) {
            com.ss.avframework.livestreamv2.c_.b bVar2 = (com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite");
            Handler b = com.ss.avframework.livestreamv2.c_.b_.g.a.b();
            if (b != null && b.getLooper().getThread() != Thread.currentThread()) {
                b.post(new Runnable(this, bVar2, i, j, exc) { // from class: com.ss.avframework.livestreamv2.c_.b_.a_.8.2
                    final /* synthetic */ com.ss.avframework.livestreamv2.c_.b a;
                    final /* synthetic */ int b;
                    final /* synthetic */ long c;

                    /* renamed from: d, reason: collision with root package name */
                    final /* synthetic */ Exception f554d;

                    /* renamed from: e, reason: collision with root package name */
                    final /* synthetic */ AnonymousClass8 f555e;

                    {
                        com.ss.avframework.livestreamv2.c_.b bVar3 = (com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite");
                        this.f555e = this;
                        this.a = bVar3;
                        this.b = i;
                        this.c = j;
                        this.f554d = exc;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f555e.a(this.a, this.b, this.c, this.f554d);
                    }
                });
                return;
            }
            AVLog.a(Integer.valueOf(i), Long.valueOf(j), exc.toString());
            String str = "code2: " + j + ". Message: " + exc.getMessage() + ". Stack: " + Log.getStackTraceString(exc);
            com.ss.avframework.livestreamv2.c_.b_.f_.b bVar3 = a.this.z;
            if (bVar3 != null) {
                bVar3.a(i, str);
            }
            b.e eVar = a.this.aa;
            if (eVar != null) {
                eVar.a(bVar2, i, j, exc);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void a(b.e eVar) {
        final b.e eVar2 = (b.e) ZeusTransformUtils.wrapperContextForParams(eVar, b.e.class, "com.byted.broadcast.lite");
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$hCUR5DoSwf3eHCjeskhRrD__0Ow
            @Override // java.lang.Runnable
            public final void run() {
                a.this.b(eVar2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(b.e eVar) {
        b.e eVar2 = (b.e) ZeusTransformUtils.wrapperContextForParams(eVar, b.e.class, "com.byted.broadcast.lite");
        AVLog.a(eVar2);
        this.aa = eVar2;
    }

    /* compiled from: ClientImpl.java */
    /* renamed from: com.ss.avframework.livestreamv2.c_.b_.a$5, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[e.a.values().length];
            c = iArr;
            try {
                iArr[e.a.FORWARD_STREAM_STATE_IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[e.a.FORWARD_STREAM_STATE_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[e.a.FORWARD_STREAM_STATE_FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[c.a.values().length];
            b = iArr2;
            try {
                iArr2[c.a.LOG_LEVEL_TRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[c.a.LOG_LEVEL_DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[c.a.LOG_LEVEL_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[c.a.LOG_LEVEL_WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[c.a.LOG_LEVEL_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[b.f.values().length];
            a = iArr3;
            try {
                iArr3[b.f.PERFORMANCE_PROFILE_HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[b.f.PERFORMANCE_PROFILE_MID.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[b.f.PERFORMANCE_PROFILE_LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public boolean l() {
        return this.B.f() == a.d.GUEST;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b
    public void a(b.d dVar) {
        final b.d dVar2 = (b.d) ZeusTransformUtils.wrapperContextForParams(dVar, b.d.class, "com.byted.broadcast.lite");
        com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$a$jBR-ujy3lmhr97uAivpjhNX8bg8
            @Override // java.lang.Runnable
            public final void run() {
                a.this.b(dVar2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(b.d dVar) {
        this.P = (b.d) ZeusTransformUtils.wrapperContextForParams(dVar, b.d.class, "com.byted.broadcast.lite");
    }

    public com.ss.avframework.livestreamv2.c_.b_.h_.h m() {
        return this.I;
    }

    private boolean o() {
        a.C0038a a = com.ss.avframework.livestreamv2.k_.a.a().a(1);
        if (a == null) {
            return true;
        }
        try {
            a.a();
            return true;
        } catch (Exception e2) {
            AVLog.c(6, "ClientImpl", "Method \"" + a.c + "\" check audio cert failed.", e2);
            return false;
        }
    }

    private void p() {
        this.E = false;
        AVLog.e("ClientImpl", "start() " + this);
        this.z.a(com.ss.bytertc.engine.e_.c.h(), com.ss.bytertc.engine.e_.c.h());
        int a = this.x.a(true);
        if (a < 0) {
            this.ad.a(this, -1, a, new Exception("setClientRole failed"));
            return;
        }
        if (this.B.m() > 0) {
            this.x.a(this.B.m());
        }
        this.x.a(com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
        this.x.b(com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
        w();
        u();
        boolean z = this.B.n() && this.Z;
        AVLog.g("ClientImpl", "LiveRtcEngine.enableLocalAudio(" + z + ")");
        g(z);
        this.x.a(com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
        this.x.b(com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
        if (this.B.getType() == a.h.VIDEO) {
            if (this.G == null) {
                throw new AndroidRuntimeException("External video capturer should be set.");
            }
            this.x.c(this.q ? com.ss.bytertc.engine.c_.f.MUTE_STATE_ON : com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
            this.x.d(com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
            this.x.a(com.ss.bytertc.engine.c_.i.VIDEO_SOURCE_TYPE_EXTERNAL);
            com.ss.avframework.livestreamv2.c_.b_.h_.d a2 = this.G.a();
            this.c = a2;
            a2.a(this.ah);
        } else {
            AVLog.g("ClientImpl", "LiveRtcEngine.enableLocalVideo(false)");
        }
        this.x.a(new com.ss.bytertc.engine.e_.b((j() == null || j().q() != a.g.CLIENT_MIX) ? 0 : 1), this.af);
        a.l h = this.B.h();
        int a3 = this.x.a(Arrays.asList(new com.ss.bytertc.engine.h(h.a(), h.b(), h.e(), h.f(), h.c.SCALE_MODE_FIT_WITH_FILLING.a())));
        if (a3 < 0) {
            this.aa.a(this, -1, a3, new Exception("setVideoResolution failed"));
            return;
        }
        com.ss.bytertc.engine.h q = this.x.q();
        if (q != null && ((Integer) ZeusTransformUtils.preCheckCast(q.a.first, Integer.class, "com.byted.broadcast.lite")).intValue() > 0 && ((Integer) ZeusTransformUtils.preCheckCast(q.a.second, Integer.class, "com.byted.broadcast.lite")).intValue() > 0) {
            this.B.a(new a.l(((Integer) ZeusTransformUtils.preCheckCast(q.a.first, Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(q.a.second, Integer.class, "com.byted.broadcast.lite")).intValue(), q.b > 0 ? q.b : h.e(), q.c > 0 ? q.c : h.f()));
        }
        this.z.a(0);
        if (this.y.f965d == null || this.y.f965d.equals("0")) {
            this.aa.a(this, -1, 0L, new Exception("channel name illegal"));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("external_audio", this.H != null);
            if (!z) {
                jSONObject.put("enable_local_audio", false);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        int h2 = this.x.h(null);
        this.z.a(h2, this.y.a, this.x.p(), jSONObject.toString());
        if (h2 < 0) {
            this.aa.a(this, -1, h2, new Exception("joinChannel failed"));
        }
        this.C.f();
        b.d dVar = this.P;
        if (dVar != null) {
            dVar.a(this);
        }
        this.o = true;
    }

    private boolean f(boolean z) {
        AVLog.a(new Object[0]);
        if (this.B.f() != a.d.ANCHOR || this.B.q() == a.g.NONE || this.B.E() == null) {
            return false;
        }
        return this.C.a(z, n());
    }

    private void a(String str, JSONObject jSONObject) throws JSONException {
        if (!"switch_mix_type".equalsIgnoreCase(str) || jSONObject.isNull("mix_type")) {
            return;
        }
        String string = jSONObject.getString("mix_type");
        if ("server".equalsIgnoreCase(string)) {
            a(a.g.SERVER_MIX);
        } else if ("client".equalsIgnoreCase(string)) {
            a(a.g.CLIENT_MIX);
        } else if ("rtc_client".equalsIgnoreCase(string)) {
            a(a.g.RTC_CLIENT_MIX);
        }
    }

    private void q() {
        RunnableC0027a runnableC0027a = this.D;
        if (runnableC0027a != null) {
            runnableC0027a.a();
        }
        this.D = null;
    }

    private void r() {
        com.ss.avframework.livestreamv2.c_.b_.h_.d dVar;
        this.b = true;
        this.o = false;
        AVLog.a(new Object[0]);
        if ((this.B.q() == a.g.CLIENT_MIX || this.B.q() == a.g.RTC_CLIENT_MIX) && this.B.f() == a.d.ANCHOR && this.B.g() == a.e.PK && this.P != null) {
            com.ss.bytertc.engine.h v = v();
            b.d dVar2 = this.P;
            if (dVar2 != null) {
                dVar2.a(this, true, ((Integer) ZeusTransformUtils.preCheckCast(v.a.first, Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(v.a.second, Integer.class, "com.byted.broadcast.lite")).intValue());
            }
        }
        if (this.B.getType() == a.h.VIDEO && this.G != null && (dVar = this.c) != null) {
            synchronized (dVar) {
                this.c.a();
                this.c.b();
                this.G.a(this.c);
                this.c = null;
            }
        }
        t();
        Iterator<String> it = this.l.keySet().iterator();
        while (it.hasNext()) {
            Long l = (Long) ZeusTransformUtils.preCheckCast(this.l.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")), Long.class, "com.byted.broadcast.lite");
            if (l != null) {
                long currentTimeMillis = System.currentTimeMillis() - l.longValue();
                if (currentTimeMillis > 0) {
                    this.K.addAndGet(currentTimeMillis);
                }
            }
        }
        this.l.clear();
        com.ss.avframework.livestreamv2.c_.b_.a_.b bVar = this.f551g;
        if (bVar != null) {
            synchronized (bVar) {
                this.f551g.a();
                this.f551g.b();
                this.H.a(this.f551g);
                this.f551g = null;
            }
        }
        com.ss.avframework.livestreamv2.c_.b_.a_.f fVar = this.h;
        if (fVar != null) {
            synchronized (fVar) {
                this.h.a();
                this.h.b();
                this.h = null;
            }
        }
        this.i = null;
        u();
        this.x.a(com.ss.bytertc.engine.c_.f.MUTE_STATE_ON);
        this.x.b(com.ss.bytertc.engine.c_.f.MUTE_STATE_ON);
        g(false);
        this.C.g();
        this.C.h();
        AVLog.g("ClientImpl", "Check remote yuv color range average cost " + this.Q.a() + "ms per frame");
        this.z.a(this.K.get(), this.Q.b(), this.Q.c());
        this.x.g();
        this.m.clear();
        AVLog.g("ClientImpl", "LeaveChannel cost " + (System.currentTimeMillis() - System.currentTimeMillis()) + "ms");
        this.ad.a(this, 5, 0L, new Object[0]);
        b.d dVar3 = this.P;
        if (dVar3 != null) {
            dVar3.b(this);
        }
        if (this.B.y()) {
            try {
                this.w.d().a().t().a().a(VideoMixer.VideoMixerDescription.b().b(2).a(0));
            } catch (Exception e2) {
                AVLog.b(6, "ClientExt", "Stop interact without reset layour.", e2);
            }
        }
        AVLog.e("ClientImpl", "end release [" + this + "]");
        g();
        if (this.B.q() == a.g.CLIENT_MIX || this.B.q() == a.g.RTC_CLIENT_MIX) {
            s();
        }
    }

    private void s() {
        this.s = true;
        com.ss.avframework.livestreamv2.c_.j a = this.v.a();
        if (a == null) {
            return;
        }
        a.a("app_data", (Object) null, -1);
        a.a("canvas", (Object) null, -1);
        a.a("source", (Object) null, -1);
    }

    private boolean d(String str) {
        if (this.L.containsKey(str)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(this.L.get(str), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        return false;
    }

    public List<com.ss.avframework.livestreamv2.c_.b_.e_.c> n() {
        ArrayList arrayList;
        synchronized (this.m) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(this.r);
            arrayList2.addAll(this.m);
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                com.ss.avframework.livestreamv2.c_.b_.e_.c a = new com.ss.avframework.livestreamv2.c_.b_.e_.c().a(str).a(d(str));
                if (e(str) || str.equalsIgnoreCase(this.r)) {
                    arrayList.add(a);
                }
            }
        }
        return arrayList;
    }

    private boolean e(String str) {
        if (!this.f548d.containsKey(str) || this.B.g() != a.e.PK) {
            return true;
        }
        com.ss.avframework.livestreamv2.c_.b_.h_.i iVar = (com.ss.avframework.livestreamv2.c_.b_.h_.i) ZeusTransformUtils.preCheckCast(this.f548d.get(str), com.ss.avframework.livestreamv2.c_.b_.h_.i.class, "com.byted.broadcast.lite");
        return iVar != null && iVar.c();
    }

    private synchronized void t() {
        AVLog.e("ClientImpl", "current video sink wrappers count:" + this.f548d.size() + ",[" + this + "]");
        Iterator<com.ss.avframework.livestreamv2.c_.b_.h_.i> it = this.f548d.values().iterator();
        while (it.hasNext()) {
            com.ss.avframework.livestreamv2.c_.b_.h_.i iVar = (com.ss.avframework.livestreamv2.c_.b_.h_.i) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.c_.b_.h_.i.class, "com.byted.broadcast.lite");
            AVLog.g("ClientImpl", "release " + iVar);
            iVar.a();
        }
        this.f548d.clear();
    }

    private void u() {
        if (this.i != null) {
            this.x.a(this.j, this.k);
            this.x.a(this.ac);
        } else {
            this.x.a((com.ss.bytertc.engine.b) null);
        }
    }

    private com.ss.bytertc.engine.h v() {
        com.ss.bytertc.engine.e_.c cVar = this.x;
        if (cVar != null) {
            return cVar.q();
        }
        return null;
    }

    private void w() {
        com.ss.avframework.livestreamv2.c_.b_.a_.c cVar = this.H;
        if (cVar != null && this.J != null) {
            int b = cVar.b();
            int c = this.H.c();
            int a = this.J.a();
            int b2 = this.J.b();
            if (b != a) {
                this.aa.a(this, -1, 0L, new Exception("External AudioClient and AudioSink should have same sample rate."));
                return;
            }
            AVLog.g("ClientImpl", "LiveRtcEngine.setExternalAudioSource(true) and LiveRtcEngine.setExternalAudioSink(true)");
            this.x.a(a(c, b), a(b2, a));
            com.ss.avframework.livestreamv2.c_.b_.a_.b a2 = this.H.a();
            this.f551g = a2;
            a2.a(this.ai);
            this.h = new com.ss.avframework.livestreamv2.c_.b_.a_.f(this.J, this.x);
            return;
        }
        AVLog.g("ClientImpl", "LiveRtcEngine.setExternalAudioSource(false) and LiveRtcEngine.setExternalAudioSink(false)");
        this.x.j();
    }

    private com.ss.bytertc.engine.c_.b a(int i, int i2) {
        com.ss.bytertc.engine.c_.d dVar;
        com.ss.bytertc.engine.c_.a aVar = com.ss.bytertc.engine.c_.a.AUDIO_CHANNEL_MONO;
        if (i == 1) {
            aVar = com.ss.bytertc.engine.c_.a.AUDIO_CHANNEL_MONO;
        } else if (i == 2) {
            aVar = com.ss.bytertc.engine.c_.a.AUDIO_CHANNEL_STEREO;
        }
        com.ss.bytertc.engine.c_.d dVar2 = com.ss.bytertc.engine.c_.d.AUDIO_SAMPLE_RATE_8000;
        if (i2 == 8000) {
            dVar = com.ss.bytertc.engine.c_.d.AUDIO_SAMPLE_RATE_8000;
        } else if (i2 == 16000) {
            dVar = com.ss.bytertc.engine.c_.d.AUDIO_SAMPLE_RATE_16000;
        } else if (i2 == 32000) {
            dVar = com.ss.bytertc.engine.c_.d.AUDIO_SAMPLE_RATE_32000;
        } else if (i2 == 44100) {
            dVar = com.ss.bytertc.engine.c_.d.AUDIO_SAMPLE_RATE_44100;
        } else if (i2 == 48000) {
            dVar = com.ss.bytertc.engine.c_.d.AUDIO_SAMPLE_RATE_48000;
        } else {
            dVar = com.ss.bytertc.engine.c_.d.AUDIO_SAMPLE_RATE_44100;
            AVLog.h("ClientImpl", "generateAudioForamt audio sample rate error samples:" + i2);
        }
        return new com.ss.bytertc.engine.c_.b(dVar, aVar);
    }

    private void g(boolean z) {
        if (!this.w.d().c() || (this.H == null && this.J == null)) {
            if (z) {
                this.x.e();
            } else {
                this.x.f();
            }
        }
    }

    private void x() {
        this.z.a(com.ss.bytertc.engine.e_.c.h(), com.ss.bytertc.engine.e_.c.h());
        if (this.B.w()) {
            this.x.a(com.ss.bytertc.engine.c_.c.AUDIO_PLAYBACK_DEVICE_SPEAKERPHONE);
        }
        boolean z = true;
        int a = this.x.a(true);
        if (a < 0) {
            this.aa.a(this, -1, a, new Exception("setClientRole failed"));
            return;
        }
        if (this.B.m() > 0) {
            this.x.a(this.B.m());
        }
        this.x.a(com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
        this.x.b(com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
        w();
        u();
        g(false);
        this.x.a(com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
        this.x.b(this.f549e ? com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF : com.ss.bytertc.engine.c_.f.MUTE_STATE_ON);
        if (this.B.getType() == a.h.VIDEO) {
            if (this.G == null) {
                throw new AndroidRuntimeException("External video capturer should be set.");
            }
            this.x.c(com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
            this.x.d(com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF);
            this.x.a(com.ss.bytertc.engine.c_.i.VIDEO_SOURCE_TYPE_EXTERNAL);
            com.ss.avframework.livestreamv2.c_.b_.h_.d a2 = this.G.a();
            this.c = a2;
            a2.a(this.ah);
        }
        this.x.a(new com.ss.bytertc.engine.e_.b((j() == null || j().q() != a.g.CLIENT_MIX) ? 0 : 1), this.af);
        a.l h = this.B.h();
        int a3 = this.x.a(Arrays.asList(new com.ss.bytertc.engine.h(h.a(), h.b(), h.e(), h.f(), h.b.MaintainQuality.a())));
        if (a3 < 0) {
            this.aa.a(this, -1, a3, new Exception("setVideoResolution failed"));
            return;
        }
        com.ss.bytertc.engine.h q = this.x.q();
        if (q != null && ((Integer) ZeusTransformUtils.preCheckCast(q.a.first, Integer.class, "com.byted.broadcast.lite")).intValue() > 0 && ((Integer) ZeusTransformUtils.preCheckCast(q.a.second, Integer.class, "com.byted.broadcast.lite")).intValue() > 0) {
            this.B.a(new a.l(((Integer) ZeusTransformUtils.preCheckCast(q.a.first, Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(q.a.second, Integer.class, "com.byted.broadcast.lite")).intValue(), q.b > 0 ? q.b : h.e(), q.c > 0 ? q.c : h.f()));
        }
        if (this.y.f965d == null || this.y.f965d.equals("0")) {
            this.aa.a(this, -1, 0L, new Exception("channel name illegal"));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.H == null) {
                z = false;
            }
            jSONObject.put("external_audio", z);
            if (!this.B.n()) {
                jSONObject.put("enable_local_audio", false);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        int h2 = this.x.h(null);
        this.z.a(h2, this.y.a, this.x.p(), jSONObject.toString());
        if (h2 < 0) {
            AVLog.e("ClientImpl", "joinChannel() failed= code:" + h2);
            this.aa.a(this, -1, (long) h2, new Exception("joinChannel failed"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ClientImpl.java */
    /* renamed from: com.ss.avframework.livestreamv2.c_.b_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class RunnableC0027a implements Runnable {
        final /* synthetic */ a a;
        private boolean b;

        @Override // java.lang.Runnable
        public void run() {
            if (this.b) {
                AVLog.a(this);
                e.a a = this.a.A.a(this.a.w.d().a());
                b(a);
                if (this.a.o) {
                    a(a);
                    this.a.z.a(a, this.a.A.a(), this.a.A.b());
                } else {
                    AVLog.a(5, "ClientImpl", "Did not report status,needPublishFrame = " + this.a.o, null, "InteractLogService.onInteractStatus", 10000);
                }
                if (!this.b || com.ss.avframework.livestreamv2.c_.b_.g.a.c() == null) {
                    return;
                }
                com.ss.avframework.livestreamv2.c_.b_.g.a.a(this, this.a.B.p() * 1000);
            }
        }

        private void a(e.a aVar) {
            int i;
            com.ss.avframework.livestreamv2.c_.b_.f_.i c;
            com.ss.avframework.livestreamv2.c_.b_.f_.i c2;
            com.ss.avframework.livestreamv2.c_.b_.h_.d dVar = this.a.c;
            int i2 = 0;
            if (dVar == null || (c2 = dVar.c()) == null) {
                i = 0;
            } else {
                i = (int) (c2.a() + 0.5d);
                aVar.l = c2.b();
                if (i > 9999) {
                    i = AVMDLDataLoader.KeyIsEnableEventInfo;
                }
            }
            com.ss.avframework.livestreamv2.c_.b_.a_.b bVar = this.a.f551g;
            if (bVar != null && (c = bVar.c()) != null) {
                i2 = (int) (c.a() + 0.5d);
                aVar.m = c.b();
                if (i2 > 9999) {
                    i2 = AVMDLDataLoader.KeyIsEnableEventInfo;
                }
            }
            aVar.t = (i * 10000) + i2;
        }

        private void b(e.a aVar) {
            aVar.u = this.a.S + "|" + this.a.T;
            this.a.S = "";
            this.a.T = "";
        }

        public void a() {
            AVLog.a(this, Boolean.valueOf(this.b));
            if (this.b) {
                this.b = false;
                if (this.a.B.a() != null) {
                    com.ss.avframework.livestreamv2.c_.b_.g.a.c(this);
                }
            }
        }
    }

    public void a(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        this.B = bVar;
    }

    private void f(String str) {
        if (str == null || "".equals(str)) {
            return;
        }
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("live_core_ext_info");
            if (optJSONObject != null) {
                this.v.a().c(optJSONObject.toString());
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
            AVLog.g("ClientImpl", "updateLiveRxtInfo happen exception:" + e2.toString());
        }
    }
}
