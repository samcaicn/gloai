package com.ss.videoarch.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.ttm.player.AudioProcessor;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.NativeAudioProcessor;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.videoarch.a.d_;
import com.ss.videoarch.a.f_.a;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.ttnet.org.chromium.base.TimeUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.annotations.SchedulerSupport;
import java.lang.ref.WeakReference;
import java.lang.reflect.Proxy;
import java.net.URI;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VideoLiveManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class i {
    private static int cH = 900;
    private static int cI = 600;
    private static int cJ = -1;
    private static int cy = 500;
    private static int cz = 200;
    private static boolean dl = false;
    private static JSONObject dm;
    private final com.ss.videoarch.a.d_.a A;
    private final com.ss.videoarch.a.f_.a B;
    private final com.ss.videoarch.a.e_.b C;
    private final com.ss.videoarch.a.c_.a D;
    private MediaPlayer E;
    private com.ss.videoarch.a.d_.c F;
    private SurfaceHolder G;
    private p H;
    private Surface I;
    private Surface J;
    private SurfaceHolder K;
    private TextureRenderManager L;
    private VideoSurface M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private boolean R;
    private int S;
    private String T;
    private String U;
    private String V;
    private String W;
    private boolean X;
    private int Y;
    private boolean Z;
    public boolean a;
    private int aA;
    private int aB;
    private int aC;
    private int aD;
    private float aE;
    private int aF;
    private float aG;
    private int aH;
    private String aI;
    private String aJ;
    private boolean aK;
    private String aL;
    private String aM;
    private int aN;
    private boolean aO;
    private boolean aP;
    private String aQ;
    private boolean aR;
    private int aS;
    private boolean aT;
    private String aU;
    private long aV;
    private boolean aW;
    private boolean aX;
    private boolean aY;
    private boolean aZ;
    private boolean aa;
    private o ab;
    private c ac;
    private boolean ad;
    private boolean ae;
    private boolean af;
    private boolean ag;
    private boolean ah;
    private int ai;
    private int aj;
    private int ak;
    private int al;
    private int am;
    private int an;
    private int ao;
    private int ap;
    private int aq;
    private int ar;
    private int as;
    private int at;
    private int au;
    private int av;
    private int aw;
    private int ax;
    private int ay;
    private int az;
    public int b;
    private int bA;
    private int bB;
    private long bC;
    private int bD;
    private int bE;
    private int bF;
    private int bG;
    private int bH;
    private int bI;
    private int bJ;
    private int bK;
    private Object bL;
    private com.ss.videoarch.a.g bM;
    private String bN;
    private boolean bO;
    private long bP;
    private String bQ;
    private int bR;
    private String bS;
    private String bT;
    private String bU;
    private String bV;
    private String bW;
    private String bX;
    private boolean bY;
    private String bZ;
    private int ba;
    private boolean bb;
    private int bc;
    private int bd;
    private int be;
    private int bf;
    private int bg;
    private int bh;
    private int bi;
    private int bj;
    private int bk;
    private int bl;
    private int bm;
    private int bn;
    private int bo;
    private int bp;
    private long bq;
    private long br;
    private long bs;
    private String bt;
    private int bu;
    private int bv;
    private int bw;
    private int bx;
    private int by;
    private int bz;
    public int c;
    private int cA;
    private int cB;
    private long cC;
    private long cD;
    private boolean cE;
    private int cF;
    private int cG;
    private int cK;
    private int cL;
    private int cM;
    private int cN;
    private int cO;
    private int cP;
    private int cQ;
    private com.ss.optimizer.live.sdk.dns.e cR;
    private long cS;
    private long cT;
    private long cU;
    private int cV;
    private int cW;
    private boolean cX;
    private boolean cY;
    private boolean cZ;
    private String ca;
    private String cb;
    private String cc;
    private String cd;
    private String ce;
    private String cf;
    private int cg;
    private int ch;
    private int ci;
    private int cj;
    private int ck;
    private int cl;
    private int cm;
    private int cn;
    private int co;
    private int cp;
    private int cq;
    private int cr;
    private int cs;
    private int ct;
    private int cu;
    private int cv;
    private int cw;
    private int cx;

    /* renamed from: d, reason: collision with root package name */
    public String f1309d;
    private String dA;
    private int dB;
    private boolean dC;
    private boolean dD;
    private String dE;
    private String dF;
    private String dG;
    private int dH;
    private String dI;
    private int dJ;
    private int dK;
    private int dL;
    private boolean dM;
    private boolean dN;
    private boolean dO;
    private boolean dP;
    private int dQ;
    private int dR;
    private int dS;
    private int dT;
    private int dU;
    private int dV;
    private int dW;
    private int dX;
    private int dY;
    private int dZ;
    private int da;
    private int db;
    private int dc;
    private int dd;
    private int de;
    private int df;
    private int dg;
    private int dh;
    private int di;
    private int dj;
    private int dk;
    private long dn;

    /* renamed from: do, reason: not valid java name */
    private boolean f1do;
    private boolean dp;
    private long dq;
    private long dr;
    private int ds;
    private int dt;
    private int du;
    private int dv;
    private int dw;
    private int dx;
    private JSONObject dy;
    private int dz;

    /* renamed from: e, reason: collision with root package name */
    public int f1310e;
    private List<String> eA;
    private List<String> eB;
    private JSONObject eC;
    private boolean eD;
    private int eE;
    private boolean eF;
    private int eG;
    private float eH;
    private float eI;
    private float eJ;
    private float eK;
    private float eL;
    private int eM;
    private int eN;
    private int eO;
    private int eP;
    private int eQ;
    private int eR;
    private int eS;
    private int eT;
    private int eU;
    private int eV;
    private int eW;
    private int eX;
    private float eY;
    private float eZ;
    private int ea;
    private int eb;
    private int ec;
    private int ed;
    private int ee;
    private int ef;
    private int eg;
    private int eh;
    private int ei;
    private int ej;
    private int ek;
    private String el;
    private String em;
    private int en;
    private int eo;
    private int ep;
    private int eq;
    private int er;
    private int es;
    private boolean et;
    private String eu;
    private boolean ev;
    private int ew;
    private boolean ex;
    private boolean ey;
    private int ez;

    /* renamed from: f, reason: collision with root package name */
    public long f1311f;
    private int fA;
    private int fB;
    private int fC;
    private int fD;
    private int fE;
    private int fF;
    private int fG;
    private int fH;
    private int fI;
    private int fJ;
    private int fK;
    private int fL;
    private int fM;
    private int fN;
    private int fO;
    private int fP;
    private int fQ;
    private int fR;
    private int fS;
    private int fT;
    private int fU;
    private String fV;
    private String fW;
    private JSONObject fX;
    private String fY;
    private String fZ;
    private float fa;
    private float fb;
    private float fc;
    private float fd;
    private float fe;
    private float ff;
    private float fg;
    private int fh;
    private int fi;
    private int fj;
    private int fk;
    private int fl;
    private int fm;
    private int fn;
    private boolean fo;
    private long fp;
    private int fq;
    private String fr;
    private String fs;
    private int ft;
    private int fu;
    private HandlerThread fv;
    private Handler fw;
    private final q fx;
    private final Object fy;
    private volatile boolean fz;

    /* renamed from: g, reason: collision with root package name */
    public boolean f1312g;
    private int gA;
    private int gB;
    private ExecutorService gC;
    private int gD;
    private boolean gE;
    private int gF;
    private int gG;
    private int gH;
    private int gI;
    private float gJ;
    private float gK;
    private float gL;
    private int gM;
    private JSONObject gN;
    private JSONObject gO;
    private int gP;
    private int gQ;
    private int gR;
    private boolean gS;
    private boolean gT;
    private int gU;
    private int gV;
    private String gW;
    private JSONObject gX;
    private String gY;
    private int gZ;
    private int ga;
    private String gb;
    private String gc;
    private AudioProcessor gd;
    private int ge;
    private int gf;
    private int gg;
    private boolean gh;
    private boolean gi;
    private int gj;
    private int gk;
    private int gl;
    private int gm;
    private long gn;
    private long go;
    private boolean gp;
    private int gq;
    private boolean gr;
    private int gs;
    private int gt;
    private int gu;
    private int gv;
    private int gw;
    private int gx;
    private b gy;
    private int gz;
    public int h;
    private String hA;
    private boolean hB;
    private boolean hC;
    private String hD;
    private String hE;
    private String hF;
    private com.ss.videoarch.a.h hG;
    private boolean hH;
    private int hI;
    private JSONObject hJ;
    private int hK;
    private boolean hL;
    private boolean hM;
    private boolean hN;
    private boolean hO;
    private int ha;
    private int hb;
    private String hc;
    private boolean hd;
    private Queue<Bundle> he;
    private int hf;
    private int hg;
    private int hh;
    private int hi;
    private int hj;
    private int hk;
    private int hl;
    private int hm;
    private int hn;
    private int ho;
    private String hp;
    private int hq;
    private int hr;
    private boolean hs;
    private Map<String, String> ht;
    private int hu;
    private int hv;
    private boolean hw;
    private float hx;
    private float hy;
    private boolean hz;
    public long i;
    public boolean j;
    public int k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public int p;
    private int q;
    private String r;
    private final Handler s;
    private com.ss.videoarch.a.a_.b t;
    private final Context u;
    private final com.ss.videoarch.a.d v;
    private final com.ss.videoarch.a.b w;
    private final com.ss.videoarch.a.a x;
    private final com.ss.videoarch.a.c y;
    private final int z;

    /* JADX INFO: Access modifiers changed from: private */
    public String e(int i) {
        switch (i) {
            case 1:
                return "IOSHWCodec";
            case 2:
                return "hardware_codec";
            case 3:
                return "ff_H264_codec";
            case 4:
                return "ff_ByteVC1_codec";
            case 5:
                return "KS_ByteVC1_codec";
            case 6:
                return "JX_ByteVC1_codec";
            default:
                return "none_codec";
        }
    }

    static /* synthetic */ void a(i iVar, Runnable runnable) {
        iVar.b((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ void a(i iVar, Runnable runnable, long j2) {
        iVar.a((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), j2);
    }

    static /* synthetic */ int ah(i iVar) {
        int i = iVar.aN;
        iVar.aN = i + 1;
        return i;
    }

    public int a() {
        if (this.fB == 1) {
            return 2;
        }
        return this.fA;
    }

    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum o {
        IDLE,
        INITIALIZED,
        PREPARING,
        PREPARED;

        public static o valueOf(String str) {
            return (o) ZeusTransformUtils.preCheckCast(Enum.valueOf(o.class, str), o.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum c {
        IDLE,
        PLAYED,
        PAUSED,
        STOPPED;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class m implements ThreadFactory {
        private m() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), "VideoLiveManager");
            thread.setPriority(10);
            return thread;
        }
    }

    private void a(Runnable runnable) {
        this.s.post((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    private void a(Runnable runnable, long j2) {
        this.s.postDelayed((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), j2);
    }

    private void b(Runnable runnable) {
        this.s.postAtFrontOfQueue((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    private i(a aVar) {
        this.q = 0;
        this.s = new Handler(Looper.myLooper());
        this.D = new com.ss.videoarch.a.c_.a();
        this.H = null;
        this.M = null;
        this.a = false;
        this.N = 0;
        this.O = 0;
        this.b = 0;
        this.c = 0;
        this.P = -1;
        this.Q = -1;
        this.R = true;
        this.S = 0;
        this.T = SchedulerSupport.NONE;
        this.U = "test";
        this.V = "test";
        this.W = null;
        this.X = true;
        this.Y = 0;
        this.Z = false;
        this.aa = false;
        this.ab = o.IDLE;
        this.ac = c.IDLE;
        this.ad = false;
        this.ae = false;
        this.af = false;
        this.ag = false;
        this.ah = false;
        this.ai = 0;
        this.aj = 0;
        this.ak = 0;
        this.al = 0;
        this.am = 3;
        this.an = 0;
        this.ao = 0;
        this.ap = 0;
        this.aq = -1;
        this.ar = -1;
        this.as = -1;
        this.at = -1;
        this.au = 1;
        this.av = -1;
        this.aw = -1;
        this.ax = -1;
        this.ay = 0;
        this.az = 0;
        this.aA = -1;
        this.aB = 0;
        this.aC = -1;
        this.aD = 0;
        this.aE = -1.0f;
        this.aF = -1;
        this.aG = -1.0f;
        this.aH = -1;
        this.aI = null;
        this.aJ = null;
        this.aK = false;
        this.aL = null;
        this.aM = null;
        this.aN = 0;
        this.aO = false;
        this.aP = false;
        this.aQ = "rad";
        this.aR = false;
        this.aS = -1;
        this.aT = false;
        this.aU = SchedulerSupport.NONE;
        this.aV = -1L;
        this.aW = false;
        this.aX = false;
        this.aY = false;
        this.aZ = false;
        this.f1309d = "origin";
        this.ba = 4;
        this.bb = true;
        this.bc = 1;
        this.bd = 0;
        this.be = 0;
        this.bf = 0;
        this.bg = 1;
        this.bh = 0;
        this.bi = 0;
        this.bj = 0;
        this.bk = 10;
        this.bl = -1;
        this.bm = -1;
        this.bn = 0;
        this.bo = 0;
        this.bp = 0;
        this.bq = 10000L;
        this.br = -1L;
        this.bs = -1L;
        this.bt = null;
        this.bu = 0;
        this.bv = 0;
        this.bw = 4;
        this.bx = 0;
        this.by = 0;
        this.bz = 0;
        this.bA = 0;
        this.bB = 0;
        this.bC = 0L;
        this.bD = -1;
        this.bE = -1;
        this.bF = -1;
        this.bG = -1;
        this.bH = -1;
        this.bI = -1;
        this.bJ = 0;
        this.bK = 5000000;
        this.bL = null;
        this.bM = null;
        this.bN = null;
        this.bO = false;
        this.bP = -1L;
        this.bQ = "origin";
        this.bR = -1;
        this.bS = "main";
        this.bT = "flv";
        this.bU = SchedulerSupport.NONE;
        this.bV = SchedulerSupport.NONE;
        this.bW = SchedulerSupport.NONE;
        this.bX = "tcp";
        this.bY = false;
        this.bZ = SchedulerSupport.NONE;
        this.ca = SchedulerSupport.NONE;
        this.cb = "";
        this.cc = "";
        this.cd = "";
        this.ce = "";
        this.cf = "";
        this.cg = 0;
        this.ch = 0;
        this.ci = 0;
        this.cj = 15;
        this.ck = 0;
        this.cl = 2000000;
        this.cm = 4096;
        this.cn = 100000;
        this.co = 4096;
        this.cp = 100000;
        this.cq = 1;
        this.cr = 10000;
        this.cs = 1;
        this.ct = 0;
        this.cu = 15000;
        this.cv = 100;
        this.cw = 1;
        this.cx = 0;
        this.cA = 1;
        this.cB = 0;
        this.cC = -1L;
        this.cD = -1L;
        this.cE = false;
        this.cF = 1;
        this.cG = 1;
        this.cK = -1;
        this.cL = -1;
        this.cM = 0;
        this.cN = DownloadErrorCode.ERROR_CRONET_ERROR_BASE;
        this.cO = 0;
        this.cP = 0;
        this.cQ = 1;
        this.cR = null;
        this.cS = 0L;
        this.cT = 0L;
        this.cU = 0L;
        this.cV = 0;
        this.cW = 0;
        this.cX = true;
        this.cY = true;
        this.cZ = false;
        this.da = 0;
        this.db = 0;
        this.dc = -1;
        this.dd = 0;
        this.de = 1;
        this.df = 1;
        this.dg = 1;
        this.dh = 3;
        this.di = 0;
        this.dj = 1;
        this.dk = 1;
        this.dn = 8000L;
        this.f1do = false;
        this.dp = false;
        this.dq = 0L;
        this.dr = 0L;
        this.ds = 0;
        this.dt = 0;
        this.du = 0;
        this.dv = 0;
        this.dw = 0;
        this.dx = 0;
        this.dy = null;
        this.dz = 0;
        this.dB = 1;
        this.dC = false;
        this.dD = false;
        this.dE = null;
        this.dF = null;
        this.dG = null;
        this.dH = 0;
        this.dI = null;
        this.dJ = 0;
        this.dK = 1;
        this.dL = 0;
        this.dM = false;
        this.dN = false;
        this.dO = false;
        this.dP = false;
        this.dQ = 39;
        this.dR = 1200;
        this.dS = 0;
        this.dT = 1;
        this.dU = 1;
        this.dV = 1;
        this.dW = 50;
        this.dX = 1;
        this.dY = 1;
        this.dZ = 1;
        this.ea = 0;
        this.eb = 0;
        this.ec = 0;
        this.ed = 0;
        this.ee = 0;
        this.ef = 0;
        this.eg = 0;
        this.eh = -1;
        this.ei = -1;
        this.ej = 0;
        this.ek = 0;
        this.el = SchedulerSupport.NONE;
        this.em = SchedulerSupport.NONE;
        this.en = 0;
        this.eo = 0;
        this.ep = 10000;
        this.eq = 0;
        this.er = 0;
        this.es = 0;
        this.et = false;
        this.eu = null;
        this.ev = false;
        this.ew = -1;
        this.ex = false;
        this.ey = false;
        this.ez = 1;
        this.eA = null;
        this.eB = null;
        this.eC = null;
        this.eD = false;
        this.eE = 0;
        this.eF = true;
        this.f1310e = 0;
        this.f1311f = 0L;
        this.f1312g = false;
        this.eG = 0;
        this.eH = -1.0f;
        this.eI = -1.0f;
        this.eJ = -1.0f;
        this.eK = -1.0f;
        this.eL = -1.0f;
        this.eM = -1;
        this.eN = 0;
        this.eO = 0;
        this.eP = 0;
        this.eQ = 0;
        this.eR = 0;
        this.eS = 0;
        this.eT = 0;
        this.eU = 1000;
        this.eV = -1;
        this.eW = -1;
        this.eX = TimeUtils.NANOSECONDS_PER_MILLISECOND;
        this.eY = 0.0f;
        this.eZ = 0.0f;
        this.fa = 0.0f;
        this.fb = 0.0f;
        this.fc = 0.0f;
        this.fd = 0.0f;
        this.fe = 0.0f;
        this.ff = 0.0f;
        this.fg = 0.0f;
        this.fh = -1;
        this.fi = -1;
        this.fj = -1;
        this.fk = 0;
        this.fl = 0;
        this.fm = -1;
        this.fn = 60;
        this.fo = false;
        this.fp = -1L;
        this.fq = -3;
        this.fr = null;
        this.fs = null;
        this.ft = -1;
        this.h = 0;
        this.fu = 0;
        this.i = 10000L;
        this.j = false;
        this.k = 0;
        this.l = false;
        this.fv = null;
        this.fw = null;
        this.fx = new q();
        this.fy = new Object();
        this.fz = false;
        this.fA = 0;
        this.fB = 0;
        this.fC = 0;
        this.fD = 5000;
        this.fE = 1;
        this.fF = 1;
        this.fG = 300;
        this.fH = 300;
        this.fI = 300;
        this.fJ = 300;
        this.fK = DownloadErrorCode.ERROR_CRONET_ERROR_BASE;
        this.fL = 0;
        this.fM = 0;
        this.fN = 0;
        this.fO = 0;
        this.fP = 0;
        this.fQ = 0;
        this.fR = 5000;
        this.fS = 0;
        this.fT = 0;
        this.fU = 0;
        this.fV = "";
        this.fW = "";
        this.fX = null;
        this.m = 0;
        this.ga = 0;
        this.gb = "";
        this.gc = "";
        this.ge = -1;
        this.gf = -1;
        this.gg = 0;
        this.gh = false;
        this.gi = false;
        this.gj = 0;
        this.gk = 0;
        this.gl = 0;
        this.gm = 0;
        this.gn = 0L;
        this.go = 0L;
        this.gp = false;
        this.gq = 0;
        this.gr = false;
        this.gs = 0;
        this.gt = 0;
        this.gu = 0;
        this.gv = 0;
        this.gw = 0;
        this.gx = 0;
        this.gy = new b();
        this.gz = 5000;
        this.gA = MediaPlayer.MEDIA_PLAYER_OPTION_LOADER_TYPE;
        this.gB = 0;
        this.gC = null;
        this.n = 0;
        this.gD = 0;
        this.gE = false;
        this.gF = -1;
        this.gG = 1920;
        this.gH = DownloadErrorCode.ERROR_TTNET_NOT_MODIFIED;
        this.gI = 0;
        this.gJ = -1.0f;
        this.gK = -1.0f;
        this.gL = 6.0f;
        this.gM = 1;
        this.gN = null;
        this.gO = null;
        this.gP = 0;
        this.gQ = 0;
        this.gR = 0;
        this.gS = false;
        this.gT = false;
        this.gU = 0;
        this.gV = 5;
        this.gW = "";
        this.gX = null;
        this.gY = "";
        this.gZ = 0;
        this.ha = 0;
        this.hb = -1;
        this.hc = null;
        this.o = 0;
        this.p = 0;
        this.hd = false;
        this.he = new LinkedList();
        this.hf = -1;
        this.hg = 1;
        this.hh = 0;
        this.hi = -1;
        this.hj = 1;
        this.hk = 0;
        this.hl = 0;
        this.hm = 0;
        this.hn = 0;
        this.ho = 0;
        this.hp = "1.0.28.4";
        this.hq = 0;
        this.hr = 0;
        this.hs = false;
        this.hu = 5000;
        this.hv = 50;
        this.hw = false;
        this.hx = -1.0f;
        this.hy = -1.0f;
        this.hz = true;
        this.hB = false;
        this.hC = false;
        this.hD = "";
        this.hE = "";
        this.hF = "";
        this.hI = 0;
        this.hJ = null;
        this.hK = 0;
        this.hL = false;
        this.hM = false;
        this.hN = false;
        this.hO = false;
        Context wrapperContext = ZeusTransformUtils.wrapperContext(aVar.a, "com.byted.broadcast.lite");
        this.u = wrapperContext;
        com.ss.videoarch.a.b bVar = aVar.b;
        this.w = bVar;
        this.x = aVar.c;
        com.ss.videoarch.a.c cVar = aVar.f1315f;
        this.y = cVar;
        aVar.a(this.i);
        if (cVar != null) {
            this.gl = ((Integer) ZeusTransformUtils.preCheckCast(cVar.a("live_sdk_should_report_session_stop", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.gB = ((Integer) ZeusTransformUtils.preCheckCast(cVar.a("live_sdk_enable_use_live_threadpool", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        }
        com.ss.videoarch.a.a_.b bVar2 = new com.ss.videoarch.a.a_.b(this, bVar, aVar.p, aVar.o, wrapperContext, this.gl);
        this.t = bVar2;
        bVar2.n(aVar.f1313d);
        if (this.gB == 1 && aVar.s != null) {
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "use live threadpool");
            this.gC = aVar.s;
            this.t.cw = 1;
        } else {
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "create new threadpool");
            this.gC = new PThreadPoolExecutor(1, 3, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new m() { // from class: com.ss.videoarch.a.i.1
            });
        }
        this.B = new com.ss.videoarch.a.f_.a(new l(this), aVar.i, aVar.o, this.t);
        this.C = new com.ss.videoarch.a.e_.b(wrapperContext, null);
        boolean z = aVar.f1316g;
        this.et = z;
        this.t.R = z;
        com.ss.videoarch.a.d dVar = aVar.f1314e;
        this.v = dVar;
        com.ss.videoarch.a.d_.a aVar2 = new com.ss.videoarch.a.d_.a(wrapperContext, this.gC, dVar);
        this.A = aVar2;
        aVar2.b();
        this.z = aVar.j;
        this.bT = aVar.l;
        this.bQ = aVar.k;
        this.aN = 0;
        this.aP = aVar.m;
        this.bb = aVar.n;
        this.dn = aVar.r;
        this.hb = hashCode();
        this.hG = new com.ss.videoarch.a.h(wrapperContext, this, this.t);
        this.hH = false;
    }

    public void a(SurfaceHolder surfaceHolder) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
        o("setSurfaceHolder");
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setSurfaceHolder: " + surfaceHolder2);
        this.w.onReportALog(4, "setSurfaceHolder: " + surfaceHolder2);
        if (this.G != null && this.H != null) {
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "remove callback:" + this.H + ", surfaceholder:" + surfaceHolder2 + ", mSurface:" + this.I + ", mSurfaceHolder:" + this.G);
            this.H.a();
            this.G.removeCallback(this.H);
            this.H = null;
        }
        this.G = surfaceHolder2;
        if (this.E != null) {
            this.t.ad = System.currentTimeMillis();
            if (this.G != null) {
                if (this.H == null) {
                    p pVar = new p(this);
                    this.H = pVar;
                    this.G.addCallback(pVar);
                }
                a(this.G.getSurface());
            }
            this.t.ac = System.currentTimeMillis() - this.t.ad;
        }
    }

    public void a(Surface surface) {
        VideoSurface videoSurface;
        o("setSurface");
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setSurface: " + surface);
        this.w.onReportALog(4, "setSurface: " + surface);
        this.I = surface;
        if (surface != null && (videoSurface = this.M) != null && this.L != null) {
            videoSurface.updateRenderSurface(surface);
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "update render surface " + surface);
        }
        if (this.E != null) {
            this.t.ad = System.currentTimeMillis();
            if (this.N == 1 && this.M != null) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setSurface texturerender");
                this.t.ah = true;
                this.E.setSurface(this.M);
            } else {
                this.E.setSurface(surface);
            }
            this.t.ac = System.currentTimeMillis() - this.t.ad;
        }
    }

    public void b(Surface surface) {
        VideoSurface videoSurface;
        o("setSurface");
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setExtraSurface: " + surface);
        this.w.onReportALog(4, "setExtraSurface: " + surface);
        this.J = surface;
        if (surface == null || (videoSurface = this.M) == null || this.L == null) {
            return;
        }
        videoSurface.setExtraRenderSurface(surface, 1);
    }

    public void b(SurfaceHolder surfaceHolder) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
        o("setSurface");
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setExtraSurfaceHolder: " + surfaceHolder2);
        this.w.onReportALog(4, "setExtraSurfaceHolder: " + surfaceHolder2);
        this.K = surfaceHolder2;
        if (surfaceHolder2 == null || this.M == null || this.L == null) {
            return;
        }
        Surface surface = surfaceHolder2.getSurface();
        this.J = surface;
        b(surface);
    }

    public Map<String, String> b() {
        HashMap hashMap = new HashMap();
        com.ss.videoarch.a.a_.b bVar = this.t;
        long j2 = 0;
        if (bVar != null && bVar.aW > 0) {
            if (!this.cE && this.E != null) {
                j2 = this.t.aW + this.E.getLongOption(45, 0L);
            } else {
                j2 = this.t.aW;
            }
        } else {
            MediaPlayer mediaPlayer = this.E;
            if (mediaPlayer != null) {
                j2 = mediaPlayer.getLongOption(45, 0L);
            }
        }
        hashMap.put("download_size", Long.toString(j2));
        hashMap.put("play_url", this.r);
        hashMap.put("codec", this.t.c);
        hashMap.put("decode_type", this.t.f1271d ? "hardware_decode" : "software_decode");
        hashMap.put("enable_off_screen_render", this.t.ah ? "yes" : "no");
        hashMap.put("enable_sr", X() ? "yes" : "no");
        hashMap.put("stream_type", this.t.E());
        return hashMap;
    }

    public void a(com.ss.optimizer.live.sdk.dns.e eVar) {
        this.cR = (com.ss.optimizer.live.sdk.dns.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.optimizer.live.sdk.dns.e.class, "com.byted.broadcast.lite");
        this.t.d(this.cY);
    }

    public void a(com.ss.videoarch.a.c_.d[] dVarArr) {
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setPlayUrls, sdkParam:" + dVarArr[0].c);
        o("setPlayURLS");
        this.D.a(dVarArr);
        this.ew = 0;
        if (this.aL == null || this.D.i().a == this.aL) {
            return;
        }
        j("setPlayURLs");
    }

    public boolean a(String str) {
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "playResolution:" + str);
        o("playResolution");
        if (this.ac == c.PAUSED && this.M != null) {
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "resume texturerender");
            this.M.pause(false);
        }
        if (this.D.k() != 2 || this.ab != o.PREPARED) {
            return false;
        }
        if (this.bQ.equals(str)) {
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "playResolution: same res=" + str);
            return true;
        }
        this.B.d();
        this.bR = -1;
        this.aN = 0;
        this.t.a(this.aL, SchedulerSupport.NONE, "setting_" + this.bQ + "_to_" + str, 0);
        this.t.aS = "manual_abr_" + this.bQ + "_to_" + str;
        bb();
        this.bQ = str;
        if (this.aQ.equals("abr_bb_4live") || (this.aQ.equals("rad") && !str.equals("auto"))) {
            String a2 = this.D.a(this.bQ.equals("auto") ? this.D.a() : this.bQ, this.bT, this.bS);
            if (TextUtils.isEmpty(a2)) {
                com.ss.videoarch.a.a_.d.c("VideoLiveManager", "" + str + " playUrl not exist");
                return false;
            }
            ba();
            this.t.k();
            T();
            this.cE = true;
            aQ();
            aT();
            this.t.c(a2);
            this.ex = true;
            this.t.bY = System.currentTimeMillis();
            n(a2);
        }
        return true;
    }

    public void b(String str) {
        JSONObject jSONObject;
        if (this.hL) {
            com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", " is preloading now, should not call setStreamInfo");
            return;
        }
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setStreamInfo:" + str);
        this.t.ae = str;
        this.hA = str;
        if (e(str)) {
            aL();
        }
        o("setStreamInfo");
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e2) {
            jSONObject = null;
            e2.printStackTrace();
        }
        if (jSONObject == null) {
            return;
        }
        j("setStreamInfo");
        this.D.a(new com.ss.videoarch.a.c_.c(jSONObject));
        this.ew = 1;
        aq();
    }

    int c() {
        if (!this.hN) {
            return -1;
        }
        if (this.hw) {
            return 0;
        }
        return this.hO ? 1 : 0;
    }

    private boolean e(String str) {
        return !TextUtils.isEmpty(str) && str.contains("EnableRtsSDK");
    }

    public boolean d() {
        return this.hL && !this.hM;
    }

    private void aq() {
        com.ss.videoarch.a.c_.a aVar = this.D;
        if (aVar == null) {
            return;
        }
        String d2 = aVar.d(this.bQ, this.bS);
        if (TextUtils.isEmpty(d2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(d2);
            if (jSONObject.has("ForceDecodeSwitch")) {
                this.cg = jSONObject.optInt("ForceDecodeSwitch");
            }
            if (jSONObject.has("ForceDecodeMsGaps")) {
                this.ch = jSONObject.optInt("ForceDecodeMsGaps");
            }
            if (jSONObject.has("ForceRenderMsGaps")) {
                this.ci = jSONObject.optInt("ForceRenderMsGaps");
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void ar() {
        this.fA = 0;
        this.fB = 0;
        this.fC = 0;
    }

    private void as() {
        String str;
        boolean at;
        String f2 = this.D.f(this.bQ, this.bS);
        int i = -1;
        if (this.h == 1 && this.bx == 1) {
            i = ((Integer) ZeusTransformUtils.preCheckCast(LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(0, 17, -1, null), Integer.class, "com.byted.broadcast.lite")).intValue();
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "strategy udpProbeResult:" + i);
        }
        this.t.cV = i;
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "udpProbeResult:" + i);
        ar();
        if (f2 != null) {
            if (f2.equals("cmaf") && !this.dC) {
                try {
                    com.ss.videoarch.a.e_.a("ttmcmaf");
                    this.dC = true;
                    com.ss.videoarch.a.a_.d.b("VideoLiveManager", "cmaf lib is load success");
                } catch (Throwable unused) {
                    this.D.a(1);
                    this.dC = false;
                    com.ss.videoarch.a.a_.d.b("VideoLiveManager", "cmaf lib is load failed. change default format");
                    str = "flv";
                }
            }
            str = f2;
            if (f2.equals("lls")) {
                this.fA = 1;
                aL();
                if (this.fS == 1 && !Q()) {
                    com.ss.videoarch.a.b bVar = this.w;
                    if (bVar != null) {
                        bVar.onReportALog(5, "turn rts off");
                    }
                    av();
                }
                if (this.fA == 1 && i != 0) {
                    if (this.hw) {
                        av();
                    } else {
                        com.ss.videoarch.a.b bVar2 = this.w;
                        if (bVar2 != null) {
                            bVar2.onReportALog(4, "load rts library begin");
                        }
                        if (this.q == 1) {
                            at = au();
                        } else {
                            at = at();
                        }
                        com.ss.videoarch.a.b bVar3 = this.w;
                        if (bVar3 != null) {
                            bVar3.onReportALog(4, "load rts library done result:" + at);
                        }
                        if (!at) {
                            this.D.a(2);
                            av();
                        }
                    }
                } else {
                    av();
                }
            }
            if (!TextUtils.isEmpty(this.bT) && this.bT.equals("flv")) {
                e();
                if (!this.cb.isEmpty() && !this.cc.isEmpty() && !this.cd.isEmpty() && this.cb.equals("true") && this.cc.equals("only_video=1") && this.cd.equals("only_audio=1")) {
                    f2 = "avph";
                    str = f2;
                }
            }
            this.bT = str;
            this.t.b(f2, str);
            if (TextUtils.isEmpty(this.bT) && this.bT.equals("avph")) {
                ax();
                return;
            }
        }
        f2 = SchedulerSupport.NONE;
        str = "flv";
        if (!TextUtils.isEmpty(this.bT)) {
            e();
            if (!this.cb.isEmpty()) {
                f2 = "avph";
                str = f2;
            }
        }
        this.bT = str;
        this.t.b(f2, str);
        if (TextUtils.isEmpty(this.bT)) {
        }
    }

    private boolean at() {
        try {
            System.loadLibrary("byteaudio");
            System.loadLibrary("bytenn");
            System.loadLibrary("volcenginertc");
            System.loadLibrary("byterts");
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            com.ss.videoarch.a.a_.d.d("VideoLiveManager", "fail msg:" + th.getMessage());
            return false;
        }
    }

    private boolean au() {
        com.ss.videoarch.a.a_.d.c("VideoLiveManager", "begin rts plugin load");
        String[] strArr = {"bytenn", "lens", "byteaudio", "volcenginertc", "byterts"};
        boolean z = false;
        for (int i = 0; i < 5; i++) {
            try {
                String str = strArr[i];
                boolean a2 = com.ss.videoarch.a.e_.a(str, "m.l.plugin.veffect_engine");
                Object[] objArr = new Object[2];
                objArr[0] = str;
                objArr[1] = a2 ? "true" : "false";
                com.ss.videoarch.a.a_.d.c("VideoLiveManager", String.format("after load %s:loadSuccess %s", objArr));
                if (!a2) {
                    return false;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                com.ss.videoarch.a.a_.d.d("VideoLiveManager", "fail msg:" + th.getMessage());
            }
        }
        z = true;
        com.ss.videoarch.a.a_.d.c("VideoLiveManager", "end rts plugin load, result:" + z);
        return z;
    }

    private void av() {
        com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", "rtsStartFailed()");
        this.fA = 0;
        this.fB = 0;
        com.ss.videoarch.a.c_.a aVar = this.D;
        if (aVar != null) {
            aVar.b(1);
        }
    }

    private void aw() {
        String a2 = this.D.a(this.bQ.equals("auto") ? this.D.a() : this.bQ, this.bT, this.bS);
        if (a2 != null) {
            this.t.b(a2);
            if (a2.startsWith("http")) {
                this.bX = "tcp";
            }
            if (a2.startsWith("https")) {
                this.bX = "tls";
            }
            this.bZ = this.bX;
            this.ca = a2;
        }
        this.bU = this.D.g(this.bQ, this.bS);
        String h2 = this.D.h(this.bQ, this.bS);
        this.bV = h2;
        String str = this.bU;
        if (str != null) {
            boolean z = true;
            if (h2 == null || h2.equals(this.bW)) {
                if ((this.bU.equals("quic") || this.bU.equals("quicu") || this.bU.equals("h2") || this.bU.equals("h2q") || this.bU.equals("h2qu")) && !this.dD) {
                    try {
                        com.ss.videoarch.a.e_.a("ttmcmaf");
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    try {
                        com.ss.videoarch.a.e_.a("ttffmpeg");
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    try {
                        com.ss.videoarch.a.e_.a("ttquic");
                        this.dD = true;
                        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "ttquic lib is load success");
                        this.t.a(1);
                    } catch (Throwable unused) {
                        str = this.bX;
                        this.dD = false;
                        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "ttquic lib is load failed. change default protocol");
                        this.t.a(0);
                    }
                }
                this.bX = str;
                z = false;
            }
            this.t.b(z);
        } else {
            this.bU = SchedulerSupport.NONE;
        }
        if (this.bV == null) {
            this.bV = SchedulerSupport.NONE;
        }
        if (TextUtils.isEmpty(this.bU) || TextUtils.isEmpty(this.bX) || TextUtils.isEmpty(this.bV)) {
            return;
        }
        this.t.a(this.bU, this.bX, this.bV);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void ax() {
        /*
            r7 = this;
            com.ss.videoarch.a.c r0 = r7.y
            java.lang.String r1 = "live_sdk_low_latency_flv_default_strategy_map"
            java.lang.String r2 = ""
            java.lang.Object r0 = r0.a(r1, r2)
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r3)
            java.lang.String r0 = (java.lang.String) r0
            int r1 = r0.length()
            r4 = 0
            if (r1 <= 0) goto L25
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L21
            r1.<init>(r0)     // Catch: org.json.JSONException -> L21
            goto L26
        L21:
            r0 = move-exception
            r0.printStackTrace()
        L25:
            r1 = r4
        L26:
            if (r1 != 0) goto L29
            return
        L29:
            java.lang.String r0 = "net_effective_connection_type_strategy"
            boolean r5 = r1.has(r0)
            if (r5 == 0) goto L95
            org.json.JSONObject r1 = r1.getJSONObject(r0)     // Catch: org.json.JSONException -> L36
            goto L3b
        L36:
            r1 = move-exception
            r1.printStackTrace()
            r1 = r4
        L3b:
            if (r1 != 0) goto L3e
            return
        L3e:
            int r5 = r7.h
            r6 = 1
            if (r5 != r6) goto L5c
            int r5 = r7.fu
            if (r5 != r6) goto L5c
            com.ss.videoarch.strategy.LiveStrategyManager r0 = com.ss.videoarch.strategy.LiveStrategyManager.inst()
            r1 = 0
            r5 = 14
            java.lang.Object r0 = r0.getConfigAndStrategyByKeyInt(r1, r5, r4, r2)
            java.lang.Class<org.json.JSONObject> r1 = org.json.JSONObject.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r3)
            r4 = r0
            org.json.JSONObject r4 = (org.json.JSONObject) r4
            goto L79
        L5c:
            com.ss.optimizer.live.sdk.dns.e r2 = r7.cR
            if (r2 == 0) goto L79
            com.ss.videoarch.a.a_.b r4 = r7.t
            int r4 = r4.f()
            com.ss.videoarch.a.a_.b r5 = r7.t
            int r5 = r5.e()
            java.lang.Object r0 = r2.a(r0, r1, r4, r5)
            java.lang.Class<org.json.JSONObject> r1 = org.json.JSONObject.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r3)
            r4 = r0
            org.json.JSONObject r4 = (org.json.JSONObject) r4
        L79:
            if (r4 != 0) goto L7c
            return
        L7c:
            java.lang.String r0 = "avph_enable"
            boolean r1 = r4.has(r0)
            if (r1 == 0) goto L88
            int r6 = r4.optInt(r0)
        L88:
            if (r6 != 0) goto L95
            java.lang.String r0 = "flv"
            r7.bT = r0
            com.ss.videoarch.a.a_.b r1 = r7.t
            java.lang.String r2 = "avph"
            r1.b(r2, r0)
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.i.ax():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e() {
        /*
            r6 = this;
            java.lang.String r0 = "AudioOnly"
            java.lang.String r1 = "VideoOnly"
            java.lang.String r2 = "IsEnable"
            com.ss.videoarch.a.c_.a r3 = r6.D
            java.lang.String r4 = r6.bQ
            java.lang.String r5 = r6.bS
            java.lang.String r3 = r3.a(r4, r5)
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 == 0) goto L17
            return
        L17:
            r4 = 0
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L46
            r5.<init>(r3)     // Catch: org.json.JSONException -> L46
            boolean r3 = r5.has(r2)     // Catch: org.json.JSONException -> L46
            if (r3 == 0) goto L28
            java.lang.String r2 = r5.optString(r2)     // Catch: org.json.JSONException -> L46
            goto L29
        L28:
            r2 = r4
        L29:
            boolean r3 = r5.has(r1)     // Catch: org.json.JSONException -> L43
            if (r3 == 0) goto L34
            java.lang.String r1 = r5.optString(r1)     // Catch: org.json.JSONException -> L43
            goto L35
        L34:
            r1 = r4
        L35:
            boolean r3 = r5.has(r0)     // Catch: org.json.JSONException -> L41
            if (r3 == 0) goto L4c
            java.lang.String r0 = r5.optString(r0)     // Catch: org.json.JSONException -> L41
            r4 = r0
            goto L4c
        L41:
            r0 = move-exception
            goto L49
        L43:
            r0 = move-exception
            r1 = r4
            goto L49
        L46:
            r0 = move-exception
            r1 = r4
            r2 = r1
        L49:
            r0.printStackTrace()
        L4c:
            if (r2 == 0) goto L50
            r6.cb = r2
        L50:
            if (r1 == 0) goto L54
            r6.cc = r1
        L54:
            if (r4 == 0) goto L58
            r6.cd = r4
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.i.e():void");
    }

    public String a(String str, String str2) {
        try {
            URL url = new URL(str);
            String protocol = url.getProtocol();
            String host = url.getHost();
            int port = url.getPort();
            String file = url.getFile();
            if (this.h == 1 && this.bG == 1 && file.indexOf("/") < file.lastIndexOf("/")) {
                this.cf = file.substring(file.indexOf("/") + 1, file.lastIndexOf("/"));
            }
            Log.d("VideoLiveManager", "parse url\nprotocol : " + protocol + ";\nhost : " + host + ";\nport : " + port + ";\nfile : " + file);
            if (2 == this.D.k()) {
                if (!this.bX.equals("quic") && !this.bX.equals("quicu")) {
                    if (this.bX.equals("tls")) {
                        protocol = "https";
                    } else if (this.bX.equals("tcp")) {
                        protocol = "http";
                    } else if (TextUtils.equals(this.bX, "h2") || TextUtils.equals(this.bX, "h2q") || TextUtils.equals(this.bX, "h2qu")) {
                        protocol = "httpx";
                    }
                }
                protocol = "httpq";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(protocol);
            sb.append("://");
            sb.append(host);
            if (TextUtils.isEmpty(str2)) {
                sb.append(file);
            } else {
                sb.append(":");
                sb.append(str2);
                sb.append(file);
            }
            Log.d("VideoLiveManager", "set_url_port_scheme: " + sb.toString());
            return sb.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            Log.w("VideoLiveManager", "call set_url_port_scheme error!");
            return str;
        }
    }

    public void c(String str) {
        o("setLocalURL");
        if (str != null && !str.equals(this.bN) && this.bN != null) {
            j();
        }
        this.bN = str;
        this.bO = true;
    }

    public void a(boolean z) {
        this.ah = z;
        if (this.E == null || !this.bO || TextUtils.isEmpty(this.bN)) {
            return;
        }
        this.E.setLooping(this.ah);
    }

    public void b(boolean z) {
        com.ss.videoarch.a.a_.b bVar = this.t;
        if (bVar != null) {
            if (bVar.s() && !z) {
                this.t.ce = System.currentTimeMillis();
            }
            this.t.c(z);
        }
    }

    public void d(String str) {
        this.t.n(str);
    }

    public void f() {
        this.cZ = true;
        this.t.V = true;
    }

    private void ay() {
        this.E.setOnPreparedListener(new j(this));
        this.E.setOnErrorListener(new e(this));
        this.E.setOnInfoListener(new g(this));
        this.E.setOnCompletionListener(new d(this));
        this.E.setOnExternInfoListener(new f(this));
        this.E.setOnVideoSizeChangedListener(new C0059i(this));
        if (ZeusTransformUtils.instanceOf(this.E, com.ss.videoarch.a.e_.a.class)) {
            this.bM = new com.ss.videoarch.a.g(this);
            try {
                Class forName = ZeusTransformUtils.forName("com.ss.ttm.player.FrameMetadataListener", "com.byted.broadcast.lite");
                this.bL = Proxy.newProxyInstance(forName.getClassLoader(), new Class[]{forName}, this.bM);
                ((com.ss.videoarch.a.e_.a) ZeusTransformUtils.preCheckCast(this.E, com.ss.videoarch.a.e_.a.class, "com.byted.broadcast.lite")).a(this.bL);
            } catch (Throwable th) {
                th.printStackTrace();
                Log.e("VideoLiveManager", "reflect failed, " + th.toString());
            }
        }
        if (this.gd == null || !ZeusTransformUtils.instanceOf(this.E, com.ss.videoarch.a.e_.a.class)) {
            return;
        }
        ((com.ss.videoarch.a.e_.a) ZeusTransformUtils.preCheckCast(this.E, com.ss.videoarch.a.e_.a.class, "com.byted.broadcast.lite")).a(this.gd);
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "configPlayerEventHandler setAudioProcess " + this.gd);
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0862  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x08bb  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x08c4  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0963  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x090f  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0710  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void az() {
        /*
            Method dump skipped, instructions count: 2509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.i.az():void");
    }

    private void a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("hw_dec")) == null || !optJSONObject.has("enable")) {
            return;
        }
        this.ao = optJSONObject.optBoolean("enable") ? 1 : 0;
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setRtsHWDecodeParams mHardwareRTCDecodeEnable:" + this.ao);
        boolean z = this.an == 1 && this.ao == 1;
        if (!z) {
            com.ss.videoarch.a.a_.d.c("VideoLiveManager", "setRtsHWDecodeParams turn oes off");
            this.ap = 0;
        }
        try {
            optJSONObject.put("enable", z);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void aA() {
        MediaPlayer mediaPlayer;
        if (this.ga != 1 || (mediaPlayer = this.E) == null) {
            return;
        }
        mediaPlayer.setStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_NAME, this.gb);
    }

    private void aB() {
        String str;
        this.t.a(this.bU, this.bX, this.bV);
        this.t.r(this.D.d(this.bQ, this.bS));
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer != null && (str = this.bT) != null) {
            mediaPlayer.setStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_STREAM_FORMAT, str);
        }
        MediaPlayer mediaPlayer2 = this.E;
        if (mediaPlayer2 == null || this.eG != 1) {
            return;
        }
        mediaPlayer2.setIntOption(302, 1);
        float f2 = this.eH;
        if (f2 != -1.0f) {
            this.E.setFloatOption(303, f2);
        }
        float f3 = this.eI;
        if (f3 != -1.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_THRESHOLD, f3);
        }
        float f4 = this.eJ;
        if (f4 != -1.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_RATIO, f4);
        }
        float f5 = this.eK;
        if (f5 != -1.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREDELAY, f5);
        }
        int i = this.eM;
        if (i != -1) {
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE, i);
            this.t.w = this.eM;
        }
        float f6 = this.eL;
        if (f6 != -1.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, f6);
            this.t.x = this.eL;
        }
        this.t.v = 1;
    }

    private void aC() {
        com.ss.videoarch.a.c cVar = this.y;
        if (cVar == null) {
            return;
        }
        this.cP = ((Integer) ZeusTransformUtils.preCheckCast(cVar.a("live_enable_check_drop_audio", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.am = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_option_render_type", 3), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.bd = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_enable_cmaf_fast_mode", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.dr = ((Long) ZeusTransformUtils.preCheckCast(this.y.a("live_start_play_buffer_thres", 0L), Long.class, "com.byted.broadcast.lite")).longValue();
        this.ds = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_check_buffering_end_ignore_video", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.dt = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_direct_start_after_prepared", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.du = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_check_buffering_end_advance", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (!this.aR) {
            this.aP = ((Boolean) ZeusTransformUtils.preCheckCast(this.y.a("live_enable_resolution_degrade", Boolean.FALSE), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            this.ba = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stall_count_thres_for_degrade", 4), Integer.class, "com.byted.broadcast.lite")).intValue();
        }
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "mEnableResolutionAutoDegrade:" + this.aP + " mStallCountThresOfResolutionDegrade:" + this.ba);
        this.Y = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_open_mdl_enable", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        StringBuilder sb = new StringBuilder();
        sb.append("enable mdl:");
        sb.append(this.Y);
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", sb.toString());
        this.dv = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_enable_tcp_fast_open", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "enable tfo:" + this.dv);
        this.dw = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_enable_check_packet_corrupt", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.er = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_enable_flv_abr", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.et = ((Boolean) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_http_dns_enabled", Boolean.FALSE), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.eu = (String) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_http_dns_server_host", "null"), String.class, "com.byted.broadcast.lite");
        this.t.R = this.et;
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "enable http dns:" + this.et + " http dns server: " + this.eu);
        this.t.E = (String) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_ntp_server_name", "null"), String.class, "com.byted.broadcast.lite");
        this.ev = ((Boolean) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_cancel_sdk_dns_fail_retry", Boolean.FALSE), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.cO = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_enable_close_play_retry", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.eE = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_optimize_backup_enabled", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "enable optimize backup ip:" + this.eE);
        this.ez = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_stall_retry_instantly_enabled", 1), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.eG = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_audio_volume_balance_enable", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.eH = ((Float) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_audio_volume_balance_pregain", Float.valueOf(-1.0f)), Float.class, "com.byted.broadcast.lite")).floatValue();
        this.eI = ((Float) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_audio_volume_balance_threshold", Float.valueOf(-1.0f)), Float.class, "com.byted.broadcast.lite")).floatValue();
        this.eJ = ((Float) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_audio_volume_balance_ratio", Float.valueOf(-1.0f)), Float.class, "com.byted.broadcast.lite")).floatValue();
        this.eK = ((Float) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_audio_volume_balance_predelay", Float.valueOf(-1.0f)), Float.class, "com.byted.broadcast.lite")).floatValue();
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "audio balance:" + this.eG + "," + this.eH + "," + this.eI + "," + this.eJ + "," + this.eK);
        this.eN = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_enable_sei_pts_synced", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("enable sei pts sync:");
        sb2.append(this.eN);
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", sb2.toString());
        this.i = ((Long) ZeusTransformUtils.preCheckCast(this.y.a("stall_retry_time_interval_manager", 10000L), Long.class, "com.byted.broadcast.lite")).longValue();
        this.eO = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_enable_decode_multi_sei", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.m = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_enable_radiolive_disable_render", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.gq = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_enable_liveio", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.eP = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_enable_decode_sei_once", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.eR = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_notify_sei_immediately_before_first_frame_enabled", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.dz = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_dropping_dts_rollback_frame_enabled", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.gP = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_enable_ignore_background_renderstall", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.gQ = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_enable_ignore_background_avnosync", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.ha = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_enable_save_frame", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.h = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_sdk_enable", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.bx = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_open_optimizer_enable", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.by = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_enable_httpdns", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.bz = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_send_httpdns_by_localdns_timeout", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.bA = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_enable_ipv6", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.hq = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_enable_ipv6_probe", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.fu = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_enable_flv_strategy", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.bB = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_enable_performance_optimization", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.bC = ((Long) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_start_up_delay", 0L), Long.class, "com.byted.broadcast.lite")).longValue();
        this.bF = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_enable_listener", 1), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.bE = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_enable_refresh", 1), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.bD = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_enable_thread_timeout", 1), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.bG = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_enable_trans_params", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.bH = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_enable_use_pty", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.bI = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_enable_init_pty_by_strategy", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        String str = (String) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_low_latency_flv_default_strategy_map", ""), String.class, "com.byted.broadcast.lite");
        if (str.length() > 0) {
            try {
                this.dy = new JSONObject(str);
            } catch (JSONException e2) {
                this.dy = null;
                e2.printStackTrace();
                com.ss.videoarch.a.a_.d.d("VideoLiveManager", "strategy settings invalid");
            }
        }
        this.ge = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_bytevc1_software_decode_forbiden", Integer.valueOf(this.ge)), Integer.class, "com.byted.broadcast.lite")).intValue();
        com.ss.videoarch.a.a_.d.a("VideoLiveManager", "live_sdk_bytevc1_software_decode_forbiden:" + this.ge);
    }

    private void aD() {
        com.ss.videoarch.a.c cVar;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        int optInt;
        com.ss.videoarch.a.a_.b bVar;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String d2 = this.D.d(this.bQ, this.bS);
        if (d2 != null) {
            try {
                JSONObject jSONObject4 = new JSONObject(d2);
                int i = 1;
                if (!this.aR && jSONObject4.has("Auto") && (jSONObject2 = jSONObject4.getJSONObject("Auto")) != null) {
                    if (jSONObject2.has("Enable")) {
                        this.aP = jSONObject2.optInt("Enable") == 1;
                    }
                    if (jSONObject2.has("Demotion") && (jSONObject3 = jSONObject2.getJSONObject("Demotion")) != null && jSONObject3.has("StallCount")) {
                        this.ba = jSONObject3.getInt("StallCount");
                    }
                }
                if (jSONObject4.has("SocketReceiveBufferSize")) {
                    this.E.setIntOption(25, jSONObject4.optInt("SocketReceiveBufferSize"));
                }
                if (jSONObject4.has("DurationOfStartAutoSpeed")) {
                    this.dJ = jSONObject4.optInt("DurationOfStartAutoSpeed");
                }
                if (jSONObject4.has("EnableChangeStartPlayBufferAdvance")) {
                    this.hm = jSONObject4.optInt("EnableChangeStartPlayBufferAdvance");
                }
                if (jSONObject4.has("AudioEffectCompressor")) {
                    JSONObject optJSONObject4 = jSONObject4.optJSONObject("AudioEffectCompressor");
                    if (optJSONObject4.has("Enable")) {
                        this.eG = optJSONObject4.optInt("Enable");
                    }
                    if (optJSONObject4.has("Type")) {
                        this.eM = optJSONObject4.optInt("Type");
                    }
                    int i2 = this.eM;
                    if (i2 == 2) {
                        if (optJSONObject4.has("TargetLufs")) {
                            this.eL = Float.parseFloat(optJSONObject4.optString("TargetLufs"));
                        }
                    } else if (i2 == 0) {
                        if (optJSONObject4.has("Predelay")) {
                            this.eK = Float.parseFloat(optJSONObject4.optString("Predelay"));
                        }
                        if (optJSONObject4.has("Pregain")) {
                            this.eH = Float.parseFloat(optJSONObject4.optString("Pregain"));
                        }
                        if (optJSONObject4.has("Ratio")) {
                            this.eJ = Float.parseFloat(optJSONObject4.optString("Ratio"));
                        }
                        if (optJSONObject4.has("Threshold")) {
                            this.eI = Float.parseFloat(optJSONObject4.optString("Threshold"));
                        }
                    }
                }
                if (jSONObject4.has("vbitrate")) {
                    this.aS = jSONObject4.optInt("vbitrate");
                }
                if (jSONObject4.has("FramesDrop")) {
                    this.cj = jSONObject4.optInt("FramesDrop");
                }
                if (jSONObject4.has("TTMPDnsParseEnable")) {
                    this.bJ = jSONObject4.optInt("TTMPDnsParseEnable");
                }
                if (jSONObject4.has("TTMPDnsParseTimeout")) {
                    this.bK = jSONObject4.optInt("TTMPDnsParseTimeout");
                }
                if (jSONObject4.has("AVPHDnsParseEnable")) {
                    this.ck = jSONObject4.optInt("AVPHDnsParseEnable");
                }
                if (jSONObject4.has("AVPHDnsTimeout")) {
                    this.cl = jSONObject4.optInt("AVPHDnsTimeout");
                }
                if (jSONObject4.has("AVPHVideoProbesize")) {
                    this.cm = jSONObject4.optInt("AVPHVideoProbesize");
                }
                if (jSONObject4.has("AVPHVideoMaxDuration")) {
                    this.cn = jSONObject4.optInt("AVPHVideoMaxDuration");
                }
                if (jSONObject4.has("AVPHAudioProbesize")) {
                    this.co = jSONObject4.optInt("AVPHAudioProbesize");
                }
                if (jSONObject4.has("AVPHAudioMaxDuration")) {
                    this.cp = jSONObject4.optInt("AVPHAudioMaxDuration");
                }
                if (jSONObject4.has("AVPHOpenVideoFirst")) {
                    this.cq = jSONObject4.optInt("AVPHOpenVideoFirst");
                }
                if (jSONObject4.has("AVPHMaxAVDiff")) {
                    this.cr = jSONObject4.optInt("AVPHMaxAVDiff");
                }
                if (jSONObject4.has("AVPHAutoExit")) {
                    this.cs = jSONObject4.optInt("AVPHAutoExit");
                }
                if (jSONObject4.has("AVPHAutoReopen")) {
                    this.ct = jSONObject4.optInt("AVPHAutoReopen");
                }
                if (jSONObject4.has("AVPHVideoDiffThreshold")) {
                    this.cu = jSONObject4.optInt("AVPHVideoDiffThreshold");
                }
                if (jSONObject4.has("AVPHReadRetryCount")) {
                    this.cv = jSONObject4.optInt("AVPHReadRetryCount");
                }
                if (jSONObject4.has("AVPHReadErrorExit")) {
                    this.cw = jSONObject4.optInt("AVPHReadErrorExit");
                }
                if (jSONObject4.has("EnableSkipFindUnnecessaryStream")) {
                    this.cx = jSONObject4.optInt("EnableSkipFindUnnecessaryStream");
                }
                if (jSONObject4.has("EnableRenderStall")) {
                    this.cA = jSONObject4.optInt("EnableRenderStall");
                }
                if (jSONObject4.has("EnableTextureRenderRenderStall")) {
                    this.cB = jSONObject4.optInt("EnableTextureRenderRenderStall");
                }
                if (jSONObject4.has("VideoRenderStallThreshold")) {
                    cy = jSONObject4.optInt("VideoRenderStallThreshold");
                }
                if (jSONObject4.has("AudioRenderStallThreshold")) {
                    cz = jSONObject4.optInt("AudioRenderStallThreshold");
                }
                if (jSONObject4.has("EnableDemuxerStall")) {
                    this.cF = jSONObject4.optInt("EnableDemuxerStall");
                }
                if (jSONObject4.has("EnableDecoderStall")) {
                    this.cG = jSONObject4.optInt("EnableDecoderStall");
                }
                if (jSONObject4.has("DemuxerStallThreshold")) {
                    cH = jSONObject4.optInt("DemuxerStallThreshold");
                }
                if (jSONObject4.has("DecoderStallThreshold")) {
                    cI = jSONObject4.optInt("DecoderStallThreshold");
                }
                if (jSONObject4.has("StallCounter") && (jSONObject = jSONObject4.getJSONObject("StallCounter")) != null) {
                    if (jSONObject.has("Enable")) {
                        this.cM = jSONObject.optInt("Enable");
                    }
                    if (jSONObject.has("TimeInterval")) {
                        this.cN = jSONObject.optInt("TimeInterval");
                    }
                }
                if (jSONObject4.has("DTSCheckEnabled")) {
                    this.bo = jSONObject4.optInt("DTSCheckEnabled");
                }
                if (jSONObject4.has("DroppingRepeatingDataEnabled")) {
                    this.bp = jSONObject4.optInt("DroppingRepeatingDataEnabled");
                }
                if (jSONObject4.has("DroppingRepeatingDataDTSMaxDiff")) {
                    this.bq = jSONObject4.optLong("DroppingRepeatingDataDTSMaxDiff");
                }
                if (jSONObject4.has("EnableSaveSCFG")) {
                    this.dN = jSONObject4.optInt("EnableSaveSCFG") == 1;
                }
                if (jSONObject4.has("EnableNetworkClass")) {
                    this.dM = jSONObject4.optInt("EnableNetworkClass") == 1;
                }
                if (jSONObject4.has("EnableVideoMpdRefresh")) {
                    this.bc = jSONObject4.optInt("EnableVideoMpdRefresh");
                }
                if (jSONObject4.has("TransInfoCheck")) {
                    JSONObject optJSONObject5 = jSONObject4.optJSONObject("TransInfoCheck");
                    if (optJSONObject5.has("Enabled")) {
                        this.bu = optJSONObject5.optInt("Enabled");
                    }
                }
                if (jSONObject4.has("SEICheck")) {
                    JSONObject optJSONObject6 = jSONObject4.optJSONObject("SEICheck");
                    if (optJSONObject6.has("Enabled")) {
                        this.bv = optJSONObject6.optInt("Enabled");
                        if (optJSONObject6.optInt("Enabled") == 1 || this.t != null) {
                            this.t.t();
                        }
                    }
                }
                if (jSONObject4.has("EnableCacheSei")) {
                    this.eN = jSONObject4.optInt("EnableCacheSei");
                }
                if (jSONObject4.has("EnableNotifySeiBeforeFirstFrame")) {
                    this.eR = jSONObject4.optInt("EnableNotifySeiBeforeFirstFrame");
                }
                if (jSONObject4.has("EnableReceiveBinarySei")) {
                    this.eS = jSONObject4.optInt("EnableReceiveBinarySei");
                }
                if (jSONObject4.has("gop")) {
                    this.bw = jSONObject4.optInt("gop");
                }
                if (jSONObject4.has("EnableLLASHFastOpen")) {
                    this.es = jSONObject4.optInt("EnableLLASHFastOpen");
                }
                if (jSONObject4.has("EnableABRCheckEnhance")) {
                    this.eT = jSONObject4.optInt("EnableABRCheckEnhance");
                }
                if (jSONObject4.has("ABRCheckInterval")) {
                    this.eU = jSONObject4.optInt("ABRCheckInterval");
                }
                if (jSONObject4.has("ABRMethod")) {
                    this.eV = jSONObject4.optInt("ABRMethod");
                }
                if (jSONObject4.has("ABRBufferThreshold")) {
                    this.eW = jSONObject4.optInt("ABRBufferThreshold");
                }
                if (jSONObject4.has("ABRBitrate4UpCeiling")) {
                    this.eX = jSONObject4.optInt("ABRBitrate4UpCeiling");
                }
                if (jSONObject4.has("ABRLowThreshold")) {
                    this.eY = (float) jSONObject4.optDouble("ABRLowThreshold");
                }
                if (jSONObject4.has("ABRHighThreshold")) {
                    this.eZ = (float) jSONObject4.optDouble("ABRHighThreshold");
                }
                if (jSONObject4.has("ABROptimumStartupBiterateEnabled")) {
                    this.fl = jSONObject4.optInt("ABROptimumStartupBiterateEnabled");
                }
                if (jSONObject4.has("ABRRebufferPenalty")) {
                    this.fa = (float) jSONObject4.optDouble("ABRRebufferPenalty");
                }
                if (jSONObject4.has("ABRTargetBuffer")) {
                    this.fb = (float) jSONObject4.optDouble("ABRTargetBuffer");
                }
                if (jSONObject4.has("ABRSafeBuffer")) {
                    this.fc = (float) jSONObject4.optDouble("ABRSafeBuffer");
                }
                if (jSONObject4.has("ABRKpForPID")) {
                    this.fd = (float) jSONObject4.optDouble("ABRKpForPID");
                }
                if (jSONObject4.has("ABRKiForPID")) {
                    this.fe = (float) jSONObject4.optDouble("ABRKiForPID");
                }
                if (jSONObject4.has("ABRKdForPID")) {
                    this.ff = (float) jSONObject4.optDouble("ABRKdForPID");
                }
                if (jSONObject4.has("ABRBandwidthDownParameter")) {
                    this.fg = (float) jSONObject4.optDouble("ABRBandwidthDownParameter");
                }
                if (jSONObject4.has("ABRCounterThreshold")) {
                    this.fh = jSONObject4.optInt("ABRCounterThreshold");
                }
                if (jSONObject4.has("ABRShouldUsePenalized")) {
                    this.fi = jSONObject4.optInt("ABRShouldUsePenalized");
                }
                if (jSONObject4.has("ABRUpgradeTimeThresholdInMilliseconds")) {
                    this.fj = jSONObject4.optInt("ABRUpgradeTimeThresholdInMilliseconds");
                }
                if (jSONObject4.has("ABREnableDegradeWhenStallTimeOut")) {
                    this.fk = jSONObject4.optInt("ABREnableDegradeWhenStallTimeOut");
                }
                if (jSONObject4.has("MaxCacheSeconds")) {
                    this.dc = jSONObject4.optInt("MaxCacheSeconds");
                }
                if (jSONObject4.has("MainBackupSwitch")) {
                    JSONObject optJSONObject7 = jSONObject4.optJSONObject("MainBackupSwitch");
                    if (optJSONObject7.has("Enabled")) {
                        if (optJSONObject7.optInt("Enabled") == 0) {
                            this.bb = false;
                        } else {
                            this.bb = true;
                        }
                    }
                }
                if (jSONObject4.has("MinTimeShift")) {
                    this.fn = jSONObject4.optInt("MinTimeShift");
                }
                if (jSONObject4.has("HASSessionPath")) {
                    this.fr = jSONObject4.optString("HASSessionPath");
                }
                if (jSONObject4.has("DecodeSEIEnabled")) {
                    this.dk = jSONObject4.optInt("DecodeSEIEnabled");
                }
                if (jSONObject4.has("NetworkAdapt")) {
                    JSONObject jSONObject5 = new JSONObject(jSONObject4.optString("NetworkAdapt"));
                    if (jSONObject5.has("Enabled")) {
                        int optInt2 = jSONObject5.optInt("Enabled");
                        this.aH = optInt2;
                        if (optInt2 == 1) {
                            this.aC = 0;
                        }
                        if (jSONObject5.has("HurryTime")) {
                            int optInt3 = jSONObject5.optInt("HurryTime");
                            this.aD = optInt3;
                            this.E.setIntOption(15, optInt3);
                        }
                        if (jSONObject5.has("HurryMillisecond")) {
                            int optInt4 = jSONObject5.optInt("HurryMillisecond");
                            this.aD = optInt4;
                            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_MILLISECOND, optInt4);
                        }
                        if (jSONObject5.has("HurrySpeed")) {
                            this.aE = Float.parseFloat(jSONObject5.optString("HurrySpeed"));
                        }
                        if (jSONObject5.has("SlowTime")) {
                            int optInt5 = jSONObject5.optInt("SlowTime");
                            this.aF = optInt5;
                            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME, optInt5);
                        }
                        if (jSONObject5.has("SlowMillisecond")) {
                            int optInt6 = jSONObject5.optInt("SlowMillisecond");
                            this.aF = optInt6;
                            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND, optInt6);
                        }
                        if (jSONObject5.has("SlowSpeed")) {
                            this.aG = Float.parseFloat(jSONObject5.optString("SlowSpeed"));
                        }
                    }
                }
                if (jSONObject4.has("StartPlayAudioBufferThreshold")) {
                    this.dr = jSONObject4.optInt("StartPlayAudioBufferThreshold");
                }
                if (jSONObject4.has("EnableCertVerify")) {
                    this.dO = jSONObject4.optInt("EnableCertVerify") == 1;
                }
                if (jSONObject4.has("ProtocolDowngrade")) {
                    this.di = jSONObject4.optInt("ProtocolDowngrade") == 1 ? 1 : 0;
                }
                if (jSONObject4.has("ProtocolRetryTimes")) {
                    this.dh = jSONObject4.optInt("ProtocolRetryTimes");
                }
                if (jSONObject4.has("EnableClosePlayRetry")) {
                    this.cO = jSONObject4.optInt("EnableClosePlayRetry");
                }
                if (jSONObject4.has("EnableDnsOptimizer")) {
                    boolean z = jSONObject4.optInt("EnableDnsOptimizer") == 1;
                    this.cY = z;
                    this.t.d(z);
                }
                if (jSONObject4.has("UdpRealSpeed")) {
                    this.dK = jSONObject4.optInt("UdpRealSpeed", 1);
                }
                if (jSONObject4.has("CacheAJFrame")) {
                    this.dL = jSONObject4.optInt("CacheAJFrame", 0);
                }
                if (jSONObject4.has("EnableMTUDiscovery")) {
                    this.dS = jSONObject4.optInt("EnableMTUDiscovery");
                }
                if (jSONObject4.has("InitMTU")) {
                    this.dR = jSONObject4.optInt("InitMTU");
                }
                if (jSONObject4.has("InitRtt")) {
                    this.ea = jSONObject4.optInt("InitRtt");
                }
                if (jSONObject4.has("MaxCryptoRetransmissions")) {
                    this.eb = jSONObject4.optInt("MaxCryptoRetransmissions");
                }
                if (jSONObject4.has("MaxCryptoRetransmissionTimeMs")) {
                    this.ec = jSONObject4.optInt("MaxCryptoRetransmissionTimeMs");
                }
                if (jSONObject4.has("MaxRetransmissions")) {
                    this.ed = jSONObject4.optInt("MaxRetransmissions");
                }
                if (jSONObject4.has("MaxRetransmissionTimeMs")) {
                    this.ee = jSONObject4.optInt("MaxRetransmissionTimeMs");
                }
                if (jSONObject4.has("MaxAckDelay")) {
                    this.ef = jSONObject4.optInt("MaxAckDelay");
                }
                if (jSONObject4.has("MinReceivedBeforeAckDecimation")) {
                    this.eg = jSONObject4.optInt("MinReceivedBeforeAckDecimation");
                }
                if (jSONObject4.has("QuicVersion")) {
                    this.dQ = jSONObject4.optInt("QuicVersion", 39);
                }
                if (jSONObject4.has("PadHello")) {
                    this.dT = jSONObject4.optInt("PadHello", 1);
                }
                if (jSONObject4.has("FixWillingAndAbleToWrite")) {
                    this.dU = jSONObject4.optInt("FixWillingAndAbleToWrite", 1);
                }
                if (jSONObject4.has("FixProcessTimer")) {
                    this.dV = jSONObject4.optInt("FixProcessTimer", 1);
                }
                if (jSONObject4.has("QuicReadBlockTimeout")) {
                    this.dW = jSONObject4.optInt("QuicReadBlockTimeout", 50);
                }
                if (jSONObject4.has("QuicReadBlockMode")) {
                    this.dX = jSONObject4.optInt("QuicReadBlockMode", 1);
                }
                if (jSONObject4.has("FixStreamFinAndRst")) {
                    this.dY = jSONObject4.optInt("FixStreamFinAndRst", 1);
                }
                if (jSONObject4.has("QuicTimerVersion")) {
                    this.dZ = jSONObject4.optInt("QuicTimerVersion", 1);
                }
                if (jSONObject4.has("QuicSessionReceiveWindow")) {
                    this.eh = jSONObject4.optInt("QuicSessionReceiveWindow", 1);
                }
                if (jSONObject4.has("QuicStreamReceiveWindow")) {
                    this.ei = jSONObject4.optInt("QuicStreamReceiveWindow", 1);
                }
                if (jSONObject4.has("audioTimeout")) {
                    this.ej = jSONObject4.optInt("audioTimeout", 0);
                }
                if (jSONObject4.has("videoTimeout")) {
                    this.ek = jSONObject4.optInt("videoTimeout", 0);
                }
                if (jSONObject4.has("audioTimeoutNet")) {
                    this.el = jSONObject4.optString("audioTimeoutNet", "");
                }
                if (jSONObject4.has("videoTimeoutNet")) {
                    this.em = jSONObject4.optString("videoTimeoutNet", "");
                }
                if (jSONObject4.has("demuxerSynDuration")) {
                    this.en = jSONObject4.optInt("demuxerSynDuration", 0);
                }
                if (jSONObject4.has("durationCache")) {
                    this.eo = jSONObject4.optInt("durationCache", 0);
                }
                if (jSONObject4.has("quicuLevel1")) {
                    this.t.cb = jSONObject4.optInt("quicuLevel1", 0);
                }
                if (jSONObject4.has("quicuLevel2")) {
                    this.t.cc = jSONObject4.optInt("quicuLevel2", 0);
                }
                if (jSONObject4.has("quicuLevel3")) {
                    this.t.cd = jSONObject4.optInt("quicuLevel3", 0);
                }
                if (jSONObject4.has("EnableCheckDropAudio")) {
                    this.cP = jSONObject4.optInt("EnableCheckDropAudio");
                }
                if (jSONObject4.has("AVNoSyncThreshold")) {
                    this.ep = jSONObject4.optInt("AVNoSyncThreshold");
                }
                if (jSONObject4.has("AlwaysDoAVSync")) {
                    this.eq = jSONObject4.optInt("AlwaysDoAVSync");
                }
                if (jSONObject4.has("StallRetryTimeIntervalManager")) {
                    this.i = jSONObject4.optLong("StallRetryTimeIntervalManager");
                }
                if (jSONObject4.has("RetryCountLimit")) {
                    this.hu = jSONObject4.optInt("RetryCountLimit");
                }
                if (jSONObject4.has("RetryTimeInterval")) {
                    this.hv = jSONObject4.optInt("RetryTimeInterval");
                }
                if (jSONObject4.has("FastOpenDuration")) {
                    cJ = jSONObject4.optInt("FastOpenDuration");
                }
                if (jSONObject4.has("CmafFastOpenDuration")) {
                    this.bm = jSONObject4.optInt("CmafFastOpenDuration");
                }
                if (jSONObject4.has("LLSConfig") && (optJSONObject2 = jSONObject4.optJSONObject("LLSConfig")) != null) {
                    if (optJSONObject2.has("FallbackThreshold")) {
                        int optInt7 = optJSONObject2.optInt("FallbackThreshold");
                        this.fD = optInt7;
                        com.ss.videoarch.a.a_.b bVar2 = this.t;
                        if (bVar2 != null) {
                            bVar2.bs = optInt7;
                        }
                    }
                    if (optJSONObject2.has("EnableDtls")) {
                        this.fE = optJSONObject2.optInt("EnableDtls");
                    }
                    if (optJSONObject2.has("EnableUnsyncInfo")) {
                        this.fF = optJSONObject2.optInt("EnableUnsyncInfo");
                    }
                    if (optJSONObject2.has("AvunsyncDiffMs")) {
                        this.fG = optJSONObject2.optInt("AvunsyncDiffMs");
                    }
                    if (optJSONObject2.has("AvunsyncDurationMs")) {
                        this.fH = optJSONObject2.optInt("AvunsyncDurationMs");
                    }
                    if (optJSONObject2.has("AvsyncDurationMs")) {
                        this.fI = optJSONObject2.optInt("AvsyncDurationMs");
                    }
                    if (optJSONObject2.has("MinJitterBuffer")) {
                        this.fJ = optJSONObject2.optInt("MinJitterBuffer");
                    }
                    if (optJSONObject2.has("MaxJitterBuffer")) {
                        this.fK = optJSONObject2.optInt("MaxJitterBuffer");
                    }
                    if (optJSONObject2.has("EnableSDKDns")) {
                        this.fM = optJSONObject2.optInt("EnableSDKDns");
                    }
                    if (optJSONObject2.has("EnableEarlyInitRender")) {
                        this.fN = optJSONObject2.optInt("EnableEarlyInitRender");
                    }
                    if (optJSONObject2.has("MaxRetryCount") && (bVar = this.t) != null) {
                        bVar.br = optJSONObject2.optInt("MaxRetryCount");
                    }
                    if (optJSONObject2.has("RetryInterval") && this.t != null && (optInt = optJSONObject2.optInt("RetryInterval")) > 100 && optInt < 5000) {
                        this.t.bt = optInt;
                    }
                    if (optJSONObject2.has("EnableRTCOes")) {
                        this.ap = optJSONObject2.optInt("EnableRTCOes");
                    }
                    if (optJSONObject2.has("EnableMiniSdp")) {
                        this.fP = optJSONObject2.optInt("EnableMiniSdp");
                    }
                    if (optJSONObject2.has("EnableQuicSdp")) {
                        this.fO = optJSONObject2.optInt("EnableQuicSdp");
                    }
                    if (optJSONObject2.has("PlayingLogInterval")) {
                        int optInt8 = optJSONObject2.optInt("PlayingLogInterval");
                        this.fR = optInt8;
                        com.ss.videoarch.a.a_.b bVar3 = this.t;
                        if (bVar3 != null) {
                            bVar3.d(optInt8);
                        }
                    }
                    if (optJSONObject2.has("EnableRTSFixDeadlock")) {
                        this.fT = optJSONObject2.optInt("EnableRTSFixDeadlock");
                    }
                    if (optJSONObject2.has("EnableHttpInRTS")) {
                        this.fU = optJSONObject2.optInt("EnableHttpInRTS");
                    }
                    if (optJSONObject2.has("EngineParams")) {
                        this.fX = optJSONObject2.optJSONObject("EngineParams");
                    }
                    if (optJSONObject2.has("EnableRtsSDK")) {
                        this.fB = optJSONObject2.optInt("EnableRtsSDK");
                    }
                    if (optJSONObject2.has("RtcProfileParameter") && (optJSONObject3 = optJSONObject2.optJSONObject("RtcProfileParameter")) != null) {
                        optJSONObject3.put("enable_preload", 1);
                        this.fW = optJSONObject3.toString();
                        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "mRtcEnginePlayProfileParams:" + this.fW);
                    }
                    if (optJSONObject2.has("RtcPluginPath")) {
                        this.fY = optJSONObject2.optString("RtcPluginPath");
                    }
                    if (optJSONObject2.has("RtcPluginPkg")) {
                        this.fZ = optJSONObject2.optString("RtcPluginPkg");
                    }
                    if (optJSONObject2.has("EnableCustomLog")) {
                        this.fL = optJSONObject2.optInt("EnableCustomLog");
                    }
                }
                if (jSONObject4.has("NetWorkTimeoutMs")) {
                    this.ax = jSONObject4.optInt("NetWorkTimeoutMs");
                }
                if (jSONObject4.has("EnableCheckPacketCorrupt")) {
                    this.dw = jSONObject4.optInt("EnableCheckPacketCorrupt");
                }
                if (jSONObject4.has("AudioTimescaleEnable")) {
                    this.ft = jSONObject4.optInt("AudioTimescaleEnable");
                }
                if (jSONObject4.has("EnableTcpFastOpen")) {
                    this.dv = jSONObject4.optInt("EnableTcpFastOpen");
                }
                if (jSONObject4.has("HlsLiveStartIndex")) {
                    this.fq = jSONObject4.optInt("HlsLiveStartIndex");
                }
                if (jSONObject4.has("CmafOptimizeRetry")) {
                    this.be = jSONObject4.optInt("CmafOptimizeRetry");
                }
                if (jSONObject4.has("EnableAsync")) {
                    this.bf = jSONObject4.optInt("EnableAsync");
                }
                if (jSONObject4.has("CmafSkipInitSection")) {
                    this.bg = jSONObject4.optInt("CmafSkipInitSection");
                }
                if (jSONObject4.has("CmafUpdateMpdAsync")) {
                    this.bi = jSONObject4.optInt("CmafUpdateMpdAsync");
                }
                if (jSONObject4.has("CmafSkipFindAudioStreamInfo")) {
                    this.bh = jSONObject4.optInt("CmafSkipFindAudioStreamInfo");
                }
                if (jSONObject4.has("CmafSegmentSyncThreshold")) {
                    this.bj = jSONObject4.optInt("CmafSegmentSyncThreshold");
                }
                if (jSONObject4.has("CmafSegNumDiffThreshold")) {
                    this.bk = jSONObject4.optInt("CmafSegNumDiffThreshold");
                }
                if (jSONObject4.has("CmafStartSegmentOffset")) {
                    this.bl = jSONObject4.optInt("CmafStartSegmentOffset");
                }
                if (jSONObject4.has("CmafEnableFastOpen")) {
                    this.bd = jSONObject4.optInt("CmafEnableFastOpen");
                }
                if (jSONObject4.has("NotifyCompletedImmediately")) {
                    this.bn = jSONObject4.optInt("NotifyCompletedImmediately");
                }
                if (jSONObject4.has("EnableFastOpen")) {
                    this.dj = jSONObject4.optInt("EnableFastOpen");
                }
                if (jSONObject4.has("EnableLowLatencyFLV")) {
                    this.dx = jSONObject4.optInt("EnableLowLatencyFLV");
                    Log.d("VideoLiveManager", "enable low latency:" + this.dx);
                    int i3 = this.dx;
                    if (i3 == 1 && this.h == 1 && this.fu == 1) {
                        c(this.dy);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("stallTotalCount", this.t.f());
                        jSONObject6.put("retryTotalCount", this.t.e());
                        this.dr = ((Long) ZeusTransformUtils.preCheckCast(LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(0, 12, Long.valueOf(this.dr), jSONObject6.toString()), Long.class, "com.byted.broadcast.lite")).longValue();
                        Log.d("VideoLiveManager", "start_play_buffer: " + this.dr + " fast_open_gop_cache:" + cJ);
                    } else if (i3 == 1 && this.cR != null) {
                        c(this.dy);
                        this.dr = ((Long) ZeusTransformUtils.preCheckCast(this.cR.a("live_start_play_buffer_thres", Long.valueOf(this.dr), this.t.f(), this.t.e()), Long.class, "com.byted.broadcast.lite")).longValue();
                        Log.d("VideoLiveManager", "start_play_buffer: " + this.dr + " fast_open_gop_cache:" + cJ);
                    }
                }
                if (jSONObject4.has("RulesOfAdaptiveGopCacheForCmaf")) {
                    JSONObject jSONObject7 = jSONObject4.getJSONObject("RulesOfAdaptiveGopCacheForCmaf");
                    if (jSONObject7 != null) {
                        b(jSONObject7);
                    }
                    Log.d("VideoLiveManager", "enable adaptive gop cache for cmaf with abr_pts = " + this.bm);
                }
                if (jSONObject4.has("EnableSkipFlvNullTag")) {
                    this.eQ = jSONObject4.optInt("EnableSkipFlvNullTag");
                    Log.d("VideoLiveManager", "enable skip flv null tag:" + this.eQ);
                }
                if (jSONObject4.has("LiveIOConfig") && (optJSONObject = jSONObject4.optJSONObject("LiveIOConfig")) != null) {
                    if (optJSONObject.has("EnableLiveIO")) {
                        this.gs = optJSONObject.optInt("EnableLiveIO");
                    }
                    if (optJSONObject.has("EnableP2P")) {
                        this.gt = optJSONObject.optInt("EnableP2P");
                    }
                    if (optJSONObject.has("EnableHttpPrepare")) {
                        this.gu = optJSONObject.optInt("EnableHttpPrepare");
                    }
                    if (optJSONObject.has("EnableP2pUp")) {
                        this.gw = optJSONObject.optInt("EnableP2pUp");
                    }
                    if (optJSONObject.has("LiveIOABGroupID")) {
                        this.gx = optJSONObject.optInt("LiveIOABGroupID");
                        if (this.t.cB == null) {
                            this.t.cB = new ArrayList<>();
                        }
                        this.t.cB.add(Integer.valueOf(this.gx));
                    }
                    if (optJSONObject.has("PcdnIOType")) {
                        this.gZ = optJSONObject.optInt("PcdnIOType");
                    }
                    if (optJSONObject.has("EnableQuic")) {
                        this.ho = optJSONObject.optInt("EnableQuic");
                    }
                    if (optJSONObject.has("EnableQuicMinVersion")) {
                        this.hp = optJSONObject.optString("EnableQuicMinVersion");
                    }
                }
                if (jSONObject4.has("QuicDisableIpv6")) {
                    int optInt9 = jSONObject4.optInt("QuicDisableIpv6");
                    this.hg = optInt9;
                    this.hh = optInt9;
                }
                if (jSONObject4.has("EnableBackupOriginInDecodeError")) {
                    this.hk = jSONObject4.optInt("EnableBackupOriginInDecodeError");
                }
                if (jSONObject4.has("DrmRequestMaxCount")) {
                    this.gV = jSONObject4.optInt("DrmRequestMaxCount");
                }
                if (jSONObject4.has("StreamVoiceDBEnable")) {
                    this.hl = jSONObject4.optInt("StreamVoiceDBEnable");
                }
                if (jSONObject4.has("EnableNTPByApp")) {
                    int optInt10 = jSONObject4.optInt("EnableNTPByApp");
                    this.cV = optInt10;
                    this.t.F = optInt10;
                    if (this.cV == 1 && (cVar = this.y) != null) {
                        this.t.H = ((Long) ZeusTransformUtils.preCheckCast(cVar.a("time_diff_server_and_client", 0L), Long.class, "com.byted.broadcast.lite")).longValue();
                        com.ss.videoarch.a.a_.d.a("ntp", "time_diff:" + this.t.H);
                    }
                }
                if (jSONObject4.has("NoSyncReportMinDuration")) {
                    this.gz = jSONObject4.optInt("NoSyncReportMinDuration");
                }
                if (jSONObject4.has("NoSyncReportReportThres")) {
                    this.gA = jSONObject4.optInt("NoSyncReportReportThres");
                }
                if (jSONObject4.has("avph")) {
                    this.dF = jSONObject4.optString("avph");
                    this.t.am = a(jSONObject4, "avph");
                }
                if (jSONObject4.has("quic")) {
                    this.dE = jSONObject4.optString("quic");
                    this.t.al = a(jSONObject4, "quic");
                }
                if (jSONObject4.has("httpx")) {
                    this.dG = jSONObject4.optString("httpx");
                    this.t.ak = a(jSONObject4, "httpx");
                }
                if (jSONObject4.has("httpxRedirectIP")) {
                    int optInt11 = jSONObject4.optInt("httpxRedirectIP", 0);
                    this.dH = optInt11;
                    this.t.an = optInt11;
                }
                if (jSONObject4.has("cmaf")) {
                    this.dI = jSONObject4.optString("cmaf");
                    this.t.ao = a(jSONObject4, "cmaf");
                }
                if (jSONObject4.has("EnableUsePreconnResult")) {
                    this.hn = jSONObject4.optInt("EnableUsePreconnResult");
                }
                if (jSONObject4.has("EnableNoReachCrash")) {
                    this.hr = jSONObject4.optInt("EnableNoReachCrash") == 1 ? 1 : 0;
                }
                if (jSONObject4.has("LivePreloadConfig")) {
                    this.hF = jSONObject4.optString("LivePreloadConfig");
                    JSONObject jSONObject8 = new JSONObject(this.hF);
                    if (jSONObject8.has("Enable")) {
                        if (jSONObject8.optInt("Enable") != 1) {
                            i = 0;
                        }
                        this.hI = i;
                    }
                }
                if (jSONObject4.has("LiveNetworkConfig")) {
                    Object opt = jSONObject4.opt("LiveNetworkConfig");
                    if (opt != null && ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                        JSONObject jSONObject9 = (JSONObject) ZeusTransformUtils.preCheckCast(opt, JSONObject.class, "com.byted.broadcast.lite");
                        if (jSONObject9.has("net_" + m())) {
                            Object opt2 = jSONObject9.opt("net_" + m());
                            if (opt2 != null && ZeusTransformUtils.instanceOf(opt2, JSONObject.class)) {
                                this.hJ = (JSONObject) ZeusTransformUtils.preCheckCast(opt2, JSONObject.class, "com.byted.broadcast.lite");
                            } else {
                                Log.d("VideoLiveManager", "net_" + m() + " config is not a jsonObject");
                            }
                        } else {
                            Log.d("VideoLiveManager", "no net_" + m() + " config");
                        }
                    } else {
                        Log.d("VideoLiveManager", "LiveNetworkConfig is no jsonObj");
                    }
                }
                if (jSONObject4.has("BufferDataMs")) {
                    this.av = jSONObject4.optInt("BufferDataMs", -1);
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        this.t.aD = this.aS;
    }

    public JSONObject a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        try {
            Object obj = jSONObject.get(str);
            if (ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
                return (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                return new JSONObject((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            }
            return null;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private void b(JSONObject jSONObject) {
        int aE = aE();
        if (aE == -1) {
            com.ss.videoarch.a.a_.d.a("VideoLiveManager", "network_connect_type: " + aE + ", can't get network type from TTNet_NQE_INFO module");
            return;
        }
        try {
            int optInt = jSONObject.getJSONObject(String.valueOf(aE)).optInt("live_start_fs_time_cmaf");
            this.bm = optInt;
            if (optInt < -60000 || optInt > 0) {
                this.bm = -1;
            }
            com.ss.videoarch.a.a_.d.a("VideoLiveManager", "network_connect_type: " + aE + ", and abr_pts is set as" + this.bm);
        } catch (JSONException e2) {
            com.ss.videoarch.a.a_.d.a("VideoLiveManager", "_configWithAdaptiveGopCacheForCmaf failed");
            e2.printStackTrace();
        }
    }

    private int aE() {
        JSONObject jSONObject = null;
        String str = (this.y == null || this.h != 1) ? null : (String) ZeusTransformUtils.preCheckCast(LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(0, 18, SchedulerSupport.NONE, null), String.class, "com.byted.broadcast.lite");
        if (str.length() == 0 || TextUtils.equals(str, SchedulerSupport.NONE)) {
            return -1;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if (jSONObject == null) {
            return -1;
        }
        return jSONObject.optInt("net_effective_connection_type");
    }

    private void c(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject != null && jSONObject.has("net_effective_connection_type_strategy")) {
            JSONObject jSONObject3 = null;
            try {
                jSONObject2 = jSONObject.getJSONObject("net_effective_connection_type_strategy");
            } catch (JSONException e2) {
                e2.printStackTrace();
                jSONObject2 = null;
            }
            if (this.h == 1 && this.fu == 1) {
                jSONObject3 = (JSONObject) ZeusTransformUtils.preCheckCast(LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(0, 14, null, ""), JSONObject.class, "com.byted.broadcast.lite");
            } else {
                com.ss.optimizer.live.sdk.dns.e eVar = this.cR;
                if (eVar != null) {
                    jSONObject3 = (JSONObject) ZeusTransformUtils.preCheckCast(eVar.a("net_effective_connection_type_strategy", jSONObject2, this.t.f(), this.t.e()), JSONObject.class, "com.byted.broadcast.lite");
                }
            }
            if (jSONObject3 == null) {
                return;
            }
            if (jSONObject3.has("live_start_fs_time")) {
                cJ = jSONObject3.optInt("live_start_fs_time");
            }
            if (jSONObject3.has("hurry_millisecond")) {
                int optInt = jSONObject3.optInt("hurry_millisecond");
                this.aD = optInt;
                this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_MILLISECOND, optInt);
                this.t.f1274g = this.aD;
            }
            if (jSONObject3.has("catch_speed")) {
                float parseFloat = Float.parseFloat(jSONObject3.optString("catch_speed"));
                this.aE = parseFloat;
                this.E.setFloatOption(80, parseFloat);
                this.t.h = this.aE;
            }
            if (jSONObject3.has("slow_play_millisecond")) {
                int optInt2 = jSONObject3.optInt("slow_play_millisecond");
                this.aF = optInt2;
                this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND, optInt2);
                this.t.i = this.aF;
            }
            if (jSONObject3.has("slow_play_speed")) {
                float parseFloat2 = Float.parseFloat(jSONObject3.optString("slow_play_speed"));
                this.aG = parseFloat2;
                this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, parseFloat2);
                this.t.j = this.aG;
            }
        }
    }

    private void aF() {
        String d2 = this.D.d(this.bQ, this.bS);
        if (d2 != null) {
            try {
                JSONObject jSONObject = new JSONObject(d2);
                if (jSONObject.has("NetworkAdapt")) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString("NetworkAdapt"));
                    if (jSONObject2.has("Enabled")) {
                        int optInt = jSONObject2.optInt("Enabled");
                        this.aH = optInt;
                        if (optInt == 1) {
                            this.aC = 0;
                        }
                        if (jSONObject2.has("HurryTime")) {
                            int optInt2 = jSONObject2.optInt("HurryTime");
                            this.aD = optInt2;
                            this.E.setIntOption(15, optInt2);
                            this.t.f1274g = this.aD;
                        }
                        if (jSONObject2.has("HurryMillisecond")) {
                            int optInt3 = jSONObject2.optInt("HurryMillisecond");
                            this.aD = optInt3;
                            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_MILLISECOND, optInt3);
                            this.t.f1274g = this.aD;
                        }
                        if (jSONObject2.has("HurrySpeed")) {
                            float parseFloat = Float.parseFloat(jSONObject2.optString("HurrySpeed"));
                            this.aE = parseFloat;
                            this.E.setFloatOption(80, parseFloat);
                            this.t.h = this.aE;
                        }
                        if (jSONObject2.has("SlowTime")) {
                            int optInt4 = jSONObject2.optInt("SlowTime");
                            this.aF = optInt4;
                            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME, optInt4);
                            this.t.i = this.aF;
                        }
                        if (jSONObject2.has("SlowMillisecond")) {
                            int optInt5 = jSONObject2.optInt("SlowMillisecond");
                            this.aF = optInt5;
                            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND, optInt5);
                            this.t.i = this.aF;
                        }
                        if (jSONObject2.has("SlowSpeed")) {
                            float parseFloat2 = Float.parseFloat(jSONObject2.optString("SlowSpeed"));
                            this.aG = parseFloat2;
                            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, parseFloat2);
                            this.t.j = this.aG;
                        }
                    }
                }
                if (jSONObject.has("FastOpenDuration")) {
                    cJ = jSONObject.optInt("FastOpenDuration");
                }
                if (jSONObject.has("EnableLowLatencyFLV")) {
                    this.dx = jSONObject.optInt("EnableLowLatencyFLV");
                    com.ss.videoarch.a.a_.d.a("VideoLiveManager", "enable low latency:" + this.dx + " stallTotalCount:" + this.t.f() + " retryTotalCount:" + this.t.e());
                    int i = this.dx;
                    if (i == 1 && this.h == 1 && this.fu == 1) {
                        c(this.dy);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("stallTotalCount", this.t.f());
                        jSONObject3.put("retryTotalCount", this.t.e());
                        this.dr = ((Long) ZeusTransformUtils.preCheckCast(LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(0, 12, Long.valueOf(this.dr), jSONObject3.toString()), Long.class, "com.byted.broadcast.lite")).longValue();
                        Log.d("VideoLiveManager", "start_play_buffer: " + this.dr + " fast_open_gop_cache:" + cJ);
                        return;
                    }
                    if (i != 1 || this.cR == null) {
                        return;
                    }
                    c(this.dy);
                    this.dr = ((Long) ZeusTransformUtils.preCheckCast(this.cR.a("live_start_play_buffer_thres", Long.valueOf(this.dr), this.t.f(), this.t.e()), Long.class, "com.byted.broadcast.lite")).longValue();
                    com.ss.videoarch.a.a_.d.a("VideoLiveManager", "start_play_buffer: " + this.dr + " fast_open_gop_cache:" + cJ);
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    private void aG() {
        String configAndStrategyBundle = LiveStrategyManager.inst().getConfigAndStrategyBundle(0, "liveplayer");
        com.ss.videoarch.a.a_.d.c("VideoLiveManager", "livePlayerSettingsBundle: " + configAndStrategyBundle);
        if (configAndStrategyBundle != null) {
            try {
                JSONObject jSONObject = new JSONObject(configAndStrategyBundle);
                if (jSONObject.has("DropFrameParam")) {
                    this.cK = jSONObject.getJSONObject("DropFrameParam").optInt("ProtectedDuration");
                    this.cL = jSONObject.getJSONObject("DropFrameParam").optInt("GopKeepDuration");
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    private void aH() {
        int i;
        if (this.ae && (i = this.es) == 1) {
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LLASH_FAST_OPEN, i);
        }
        if (this.eT == 1) {
            this.t.bm = 1;
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_CHECK_ENHANCE, this.eT);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_CHECK_INTERVAL, this.eU);
        }
        int i2 = this.eV;
        if (i2 >= 0) {
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_METHOD, i2);
        }
        int i3 = this.eW;
        if (i3 > 0) {
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_NON_KEY_FRAME_SWITCH_BUFFER_THRESHOLD, i3);
        }
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_BITRATE_4UP_CEILING, this.eX);
        float f2 = this.eY;
        if (f2 > 0.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_LOW_THRESHOLD, f2);
        }
        float f3 = this.eZ;
        if (f3 > 0.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_HIGH_THRESHOLD, f3);
        }
        if (this.fl == 1) {
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_ENABLE_STARTUP_BITRATE, 1);
            if (!TextUtils.isEmpty(this.t.aq)) {
                try {
                    JSONObject jSONObject = new JSONObject(this.t.aq);
                    if (jSONObject.has("recommend_bitrate")) {
                        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_STARTUP_DOWNLOAD_SPEED, jSONObject.optInt("recommend_bitrate"));
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            this.t.aI = 1;
        }
        float f4 = this.fa;
        if (f4 > 0.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_REBUFF_PENALTY, f4);
        }
        float f5 = this.fb;
        if (f5 > 0.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_TARGET_BUFFER, f5);
        }
        float f6 = this.fc;
        if (f6 > 0.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SAFE_BUFFER, f6);
        }
        float f7 = this.fd;
        if (f7 > 0.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_PID_KP, f7);
        }
        float f8 = this.fe;
        if (f8 > 0.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_PID_KI, f8);
        }
        float f9 = this.ff;
        if (f9 > 0.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_PID_KD, f9);
        }
        float f10 = this.fg;
        if (f10 > 0.0f) {
            this.E.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_BANDWIDTH_DOWN_PARAMETER, f10);
        }
        int i4 = this.fh;
        if (i4 > 0) {
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_COUNTER_THRESHOLD, i4);
        }
        int i5 = this.fi;
        if (i5 > 0) {
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SHOULD_USE_PENALIZED, i5);
        }
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_UPGRADE_TIME_THRESHOLD, !this.ae ? this.fj : -1);
    }

    private void aI() {
        this.t.bH = true;
        if ((this.D.k() != 2 || this.D.f(this.bS)) && !this.gC.isShutdown()) {
            this.gC.submit(new Runnable() { // from class: com.ss.videoarch.a.i.2
                @Override // java.lang.Runnable
                public void run() {
                    i.this.aJ();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aJ() {
        MediaPlayer mediaPlayer;
        String stringOption;
        if (TextUtils.isEmpty(this.fr) || TextUtils.isEmpty(this.fs) || this.fs.equals(this.bQ) || (mediaPlayer = this.E) == null || (stringOption = mediaPlayer.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_RES_HEADERS)) == null) {
            return;
        }
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "responseHeaders: " + stringOption);
        String str = null;
        for (String str2 : stringOption.split("\r\n")) {
            if (str2.startsWith("X-Has-Token: ")) {
                str = str2.split(": ", 2)[1];
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(this.t.z)) {
                jSONObject.put("live_stream_session_id", this.t.z);
            }
            String a2 = this.D.a(this.fs, "flv", this.bS);
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            jSONObject.put("play_url", a2);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("token", str);
            }
            String substring = a2.substring(a2.indexOf("//") + 2);
            String substring2 = substring.substring(substring.indexOf("/"));
            if (!this.fr.startsWith("/")) {
                this.fr = "/" + this.fr;
            }
            String str3 = a2.substring(0, a2.indexOf(substring2)) + this.fr;
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "sending 'POST' request to URL : " + str3);
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "httpBody: " + jSONObject);
            d.a b2 = this.v.b(str3, jSONObject.toString());
            if (b2 != null) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "response: " + b2.a);
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "code: " + b2.f1289d);
                this.t.bI = b2.f1289d;
                if (b2.f1289d == 200 && b2.a.has("code")) {
                    this.t.bI = b2.a.optInt("code");
                    if (this.t.bI == 0) {
                        this.bQ = this.fs;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void aK() {
        boolean z;
        if (this.D == null) {
            return;
        }
        boolean z2 = false;
        if (this.bQ.equals("auto") && (!this.aQ.equals("abr_bb_4live") || !this.aP)) {
            com.ss.videoarch.a.a_.d.c("VideoLiveManager", "ABR configuration is lost");
            String a2 = this.D.a();
            this.bQ = a2;
            if (TextUtils.isEmpty(a2)) {
                this.bQ = "origin";
            }
            this.aQ = "rad";
            this.aP = false;
            return;
        }
        this.D.a(this.fo);
        if (this.aP && this.D.k() == 2 && this.aQ.equals("abr_bb_4live")) {
            String a3 = this.D.a();
            this.t.az = a3;
            if (!TextUtils.isEmpty(a3)) {
                if (this.aW) {
                    if (this.aT) {
                        if (!this.bQ.equals("auto")) {
                            a3 = this.bQ;
                        }
                        if (TextUtils.isEmpty(this.aU) || !this.D.d(a3, this.aU, this.bS) || !this.D.c(this.aU)) {
                            this.aW = false;
                            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "not switch to lower res because external res is lower than target res");
                        } else {
                            this.aY = true;
                            this.t.ax = true;
                        }
                    }
                    if (this.aU.equals(SchedulerSupport.NONE)) {
                        if (!this.bQ.equals("auto")) {
                            if (!this.D.d(this.bQ, a3, this.bS) || !this.D.c(a3)) {
                                this.aW = false;
                                a3 = this.bQ;
                                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "use external res because external res is lower than target res");
                            } else {
                                this.aU = this.bQ;
                                this.aZ = true;
                                this.t.ay = true;
                            }
                        } else {
                            this.aW = false;
                            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "low res start play not work because external res is auto");
                        }
                    }
                }
                if (!this.fo && a3.equals("origin")) {
                    f("uhd");
                } else {
                    f(a3);
                }
            }
            if (this.D.f(this.bS)) {
                z = true;
            } else {
                this.bQ = this.D.a();
                this.aQ = "rad";
                this.aP = false;
                com.ss.videoarch.a.a_.d.c("VideoLiveManager", "ABR code not same");
                this.t.bF = 1;
                z = false;
            }
            if (this.D.a(this.bT, this.bS, this.fp)) {
                this.bQ = this.D.a();
                this.aQ = "rad";
                this.aP = false;
                com.ss.videoarch.a.a_.d.c("VideoLiveManager", "ABR vbitrate is abnormal");
                this.t.bE = 1;
            } else {
                z2 = z;
            }
            if (this.aW) {
                if (z2) {
                    this.bQ = "auto";
                } else if (this.aZ) {
                    this.bQ = this.f1309d;
                }
            }
        }
    }

    private void f(String str) {
        char c2;
        char c3;
        if (this.aQ.equals("abr_bb_4live") && this.aP && !TextUtils.isEmpty(str)) {
            String str2 = str;
            while (!TextUtils.isEmpty(str2)) {
                if (!TextUtils.isEmpty(this.D.a(str2, this.bT, this.bS))) {
                    this.D.e(str2);
                    this.t.aA = this.D.a();
                    return;
                }
                str2.hashCode();
                switch (str2.hashCode()) {
                    case -1008619738:
                        if (str2.equals("origin")) {
                            c3 = 0;
                            break;
                        }
                        break;
                    case 3324:
                        if (str2.equals("hd")) {
                            c3 = 1;
                            break;
                        }
                        break;
                    case 3448:
                        if (str2.equals("ld")) {
                            c3 = 2;
                            break;
                        }
                        break;
                    case 3665:
                        if (str2.equals("sd")) {
                            c3 = 3;
                            break;
                        }
                        break;
                    case 115761:
                        if (str2.equals("uhd")) {
                            c3 = 4;
                            break;
                        }
                        break;
                }
                c3 = 65535;
                switch (c3) {
                    case 0:
                        str2 = "uhd";
                        break;
                    case 1:
                        str2 = "sd";
                        break;
                    case 2:
                    default:
                        str2 = null;
                        break;
                    case 3:
                        str2 = "ld";
                        break;
                    case 4:
                        str2 = "hd";
                        break;
                }
            }
            String str3 = str;
            while (!TextUtils.isEmpty(str3)) {
                if (!TextUtils.isEmpty(this.D.a(str3, this.bT, this.bS))) {
                    this.D.e(str3);
                    this.t.aA = this.D.a();
                    return;
                }
                str3.hashCode();
                switch (str3.hashCode()) {
                    case -1008619738:
                        if (str3.equals("origin")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case 3324:
                        if (str3.equals("hd")) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case 3448:
                        if (str3.equals("ld")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case 3665:
                        if (str3.equals("sd")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 115761:
                        if (str3.equals("uhd")) {
                            c2 = 4;
                            break;
                        }
                        break;
                }
                c2 = 65535;
                switch (c2) {
                    case 0:
                    default:
                        str3 = null;
                        break;
                    case 1:
                        str3 = "uhd";
                        break;
                    case 2:
                        str3 = "sd";
                        break;
                    case 3:
                        str3 = "hd";
                        break;
                    case 4:
                        str3 = "origin";
                        break;
                }
            }
            if (TextUtils.isEmpty(str3)) {
                com.ss.videoarch.a.a_.d.c("VideoLiveManager", str3 + " not found");
            }
        }
    }

    private void aL() {
        JSONObject optJSONObject;
        if (!e(this.hA)) {
            com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", "not rts room info");
            return;
        }
        if (this.hC) {
            com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", "already configured");
            return;
        }
        com.ss.videoarch.a.c_.a aVar = new com.ss.videoarch.a.c_.a();
        try {
            aVar.a(new com.ss.videoarch.a.c_.c(new JSONObject(this.hA)));
            JSONObject jSONObject = new JSONObject(aVar.d(this.bQ, this.bS));
            if (!jSONObject.has("LLSConfig") || (optJSONObject = jSONObject.optJSONObject("LLSConfig")) == null) {
                return;
            }
            if (optJSONObject.has("RtsOn32BitOff")) {
                this.fS = optJSONObject.optInt("RtsOn32BitOff");
            }
            com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", "mRtcPlayOn32PlatformOff:" + this.fS);
            if (optJSONObject.has("EnableRtsSDK")) {
                this.fB = optJSONObject.optInt("EnableRtsSDK");
            }
            com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", "mEnableNewRtcPlay:" + this.fB);
            if (optJSONObject.has("EnableRtsPluginLoad")) {
                this.q = optJSONObject.optInt("EnableRtsPluginLoad");
            }
            com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", "mEnableRtsPluginLoad:" + this.q);
            if (optJSONObject.has("EnableRtsOffScreen")) {
                this.hz = optJSONObject.optInt("EnableRtsOffScreen") != 0;
            }
            com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", "mRtcEnableTextureRender:" + this.hz);
            if (optJSONObject.has("EnablePreload")) {
                this.hB = optJSONObject.optInt("EnablePreload") != 0;
            }
            com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", "mRtcEnablePreload:" + this.hB);
            this.hC = true;
        } catch (Exception e2) {
            com.ss.videoarch.a.a_.d.d("RTS_PLAYER_LOG", "fail msg:" + e2.getMessage());
        }
    }

    private void aM() {
        String d2;
        JSONObject jSONObject;
        JSONObject b2 = this.D.b();
        boolean z = true;
        if (b2 != null) {
            this.aR = true;
            try {
                if (b2.has("enable")) {
                    this.aP = b2.optInt("enable") == 1;
                }
                if (b2.has("strategy")) {
                    this.aQ = b2.getString("strategy");
                }
                if (b2.has("enable_origin_resolution")) {
                    this.fo = b2.optInt("enable_origin_resolution") == 1;
                }
                if (b2.has("demotion") && (jSONObject = b2.getJSONObject("demotion")) != null && jSONObject.has("stall_count")) {
                    this.ba = jSONObject.getInt("stall_count");
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
                this.aR = false;
                this.aP = false;
                this.aQ = "rad";
                this.fo = false;
                this.ba = 4;
            }
        } else {
            this.aR = false;
            this.aP = false;
            this.fo = false;
            this.aQ = "rad";
            this.ba = 4;
        }
        if (!this.aR || (d2 = this.D.d(this.bQ, this.bS)) == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(d2);
            if (jSONObject2.has("enable_smooth_switch")) {
                this.aW = jSONObject2.optInt("enable_smooth_switch") == 1;
            }
            if (jSONObject2.has("use_external_resolution_as_default")) {
                if (jSONObject2.optInt("use_external_resolution_as_default") != 1) {
                    z = false;
                }
                this.aT = z;
            }
            if (jSONObject2.has("smooth_switch_interval")) {
                this.aV = jSONObject2.optLong("smooth_switch_interval");
            }
            if (jSONObject2.has("target_resolution")) {
                this.aU = jSONObject2.optString("target_resolution");
            }
            if (jSONObject2.has("disable_algorithm")) {
                this.gg = jSONObject2.optInt("disable_algorithm");
            }
            if (jSONObject2.has("TargetOriginBitRate")) {
                this.fp = jSONObject2.optInt("TargetOriginBitRate");
            }
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean aN() {
        return this.D.k() == 2 && this.aQ.equals("abr_bb_4live") && this.bQ.equals("auto");
    }

    public void a(int i, String str) {
        String str2 = "";
        if (i == 26) {
            String str3 = "cacheFilePath:" + str;
            this.aI = str;
            if (this.E != null) {
                String str4 = System.currentTimeMillis() + "";
                this.aJ = str4;
                this.E.setStringOption(17, str4);
                this.E.setIntOption(14, 1);
                this.E.setCacheFile(str, 1);
            }
            str2 = str3;
        } else if (i == 43) {
            this.t.aw = str;
            this.f1309d = str;
            str2 = "set resolution:" + str;
            bb();
            this.bQ = str;
        } else if (i == 60) {
            str2 = "set stream format:" + str;
            this.bT = str;
            this.t.b(str, str);
            if (this.E != null && (this.bT.equals("avph") || this.bT.equals("cmaf"))) {
                this.E.setStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_STREAM_FORMAT, str);
            }
        } else if (i == 81) {
            str2 = "toB module id:" + str;
            this.gb = str;
        } else if (i == 86) {
            str2 = "switch resolution of cdn abr:" + str;
            this.fs = str;
            aI();
        } else if (i == 89) {
            str2 = "set url_host:" + str;
            this.gc = str;
        } else if (i != 91) {
            switch (i) {
                case 63:
                    this.t.a = str;
                    break;
                case 64:
                    this.t.b = str;
                    break;
                case 65:
                    str2 = " abr strategy:" + str;
                    this.aQ = str;
                    break;
                case MediaPlayer.MEDIA_PLAYER_OPTION_TEST_NET_SPEED_DIFF /* 66 */:
                    str2 = "set transport protocol:" + str;
                    if (str.equals("tcp") || str.equals("quic")) {
                        this.bX = str;
                    }
                    this.dP = true;
                    break;
                default:
                    switch (i) {
                        case 72:
                            str2 = "set sr kernal bin path:" + str;
                            this.T = str;
                            break;
                        case 73:
                            str2 = "set sr ocl module path:" + str;
                            this.U = str;
                            break;
                        case 74:
                            str2 = "set sr dsp module path:" + str;
                            this.V = str;
                            break;
                    }
            }
        } else {
            str2 = "set drm verify license request info" + str;
            g(str);
        }
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setStringOption " + str2);
    }

    public String b(int i, String str) {
        if (i == 57) {
            str = this.aL;
        } else if (i == 58) {
            str = this.bQ;
        } else if (i == 60) {
            str = this.bT;
        } else if (i == 65) {
            str = this.aQ;
        }
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "getStringOption: " + str);
        return str;
    }

    public void a(int i, int i2) {
        String str = "";
        switch (i) {
            case 1:
                str = "image_enhancement:" + i2;
                this.aj = i2;
                MediaPlayer mediaPlayer = this.E;
                if (mediaPlayer != null) {
                    mediaPlayer.setIntOption(37, i2);
                    break;
                }
                break;
            case 2:
                str = "image_scale:" + i2;
                this.ak = i2;
                MediaPlayer mediaPlayer2 = this.E;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setIntOption(38, i2);
                    break;
                }
                break;
            case 3:
                str = "forbid_os_player:" + i2;
                TTPlayerConfiger.setValue(11, i2);
                break;
            case 4:
                str = "image_layout:" + i2;
                this.al = i2;
                MediaPlayer mediaPlayer3 = this.E;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.setIntOption(36, i2);
                    break;
                }
                break;
            case 5:
                str = "render_type:" + i2;
                this.am = i2;
                MediaPlayer mediaPlayer4 = this.E;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.setIntOption(56, i2);
                    break;
                }
                break;
            case 7:
                str = "hard_decode:" + i2;
                this.an = i2;
                MediaPlayer mediaPlayer5 = this.E;
                if (mediaPlayer5 != null) {
                    mediaPlayer5.setIntOption(59, i2);
                    break;
                }
                break;
            case 8:
                str = "enable_cache_file:" + i2;
                this.aq = i2;
                MediaPlayer mediaPlayer6 = this.E;
                if (mediaPlayer6 != null) {
                    mediaPlayer6.setIntOption(14, 1);
                    break;
                }
                break;
            case 9:
                str = "bytevc1_decoder_type:" + i2;
                this.au = i2;
                MediaPlayer mediaPlayer7 = this.E;
                if (mediaPlayer7 != null) {
                    mediaPlayer7.setIntOption(67, i2);
                    break;
                }
                break;
            case 10:
                str = "buffering_millSeconds:" + i2;
                this.av = i2;
                MediaPlayer mediaPlayer8 = this.E;
                if (mediaPlayer8 != null) {
                    mediaPlayer8.setIntOption(86, i2);
                    break;
                }
                break;
            case 11:
                str = "buffering_timeout:" + i2;
                this.aw = i2;
                MediaPlayer mediaPlayer9 = this.E;
                if (mediaPlayer9 != null) {
                    mediaPlayer9.setIntOption(81, i2);
                    break;
                }
                break;
            case 12:
                str = "network_timeout:" + i2;
                this.ax = i2;
                MediaPlayer mediaPlayer10 = this.E;
                if (mediaPlayer10 != null) {
                    mediaPlayer10.setIntOption(9, i2 * TimeUtils.NANOSECONDS_PER_MILLISECOND);
                    break;
                }
                break;
            case 15:
                str = "use_external_dir:" + i2;
                this.as = i2;
                break;
            case 16:
                str = "use_test_action:" + i2;
                this.ar = i2;
                MediaPlayer mediaPlayer11 = this.E;
                if (mediaPlayer11 != null) {
                    mediaPlayer11.setIntOption(83, i2);
                    break;
                }
                break;
            case 17:
                if (this.dx == 1) {
                    str = "invalid settings on low latency flv, hurry_time:" + i2;
                    break;
                } else {
                    str = "hurry_time:" + i2;
                    this.aD = i2;
                    MediaPlayer mediaPlayer12 = this.E;
                    if (mediaPlayer12 != null) {
                        mediaPlayer12.setIntOption(15, i2);
                        this.t.f1274g = i2;
                        break;
                    }
                }
                break;
            case 18:
                str = "hurry_type:" + i2;
                this.aC = i2;
                MediaPlayer mediaPlayer13 = this.E;
                if (mediaPlayer13 != null) {
                    mediaPlayer13.setIntOption(84, i2);
                    break;
                }
                break;
            case 21:
                if (this.dx == 1) {
                    str = "invalid settings on low latency flv, slow_play_time:" + i2;
                    break;
                } else {
                    str = "slow_play_time:" + i2;
                    this.aF = i2;
                    MediaPlayer mediaPlayer14 = this.E;
                    if (mediaPlayer14 != null) {
                        mediaPlayer14.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME, i2);
                        this.t.i = i2;
                        break;
                    }
                }
                break;
            case 22:
                str = "check side data" + i2;
                this.de = i2;
                MediaPlayer mediaPlayer15 = this.E;
                if (mediaPlayer15 != null) {
                    mediaPlayer15.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, i2);
                    break;
                }
                break;
            case 25:
                str = "player_degrade_mode:" + i2;
                this.ay = i2;
                break;
            case 31:
                str = "url_ability:" + i2;
                this.cQ = i2;
                if (i2 != 1) {
                    if (i2 == 2) {
                        this.t.U = "bytevc1";
                        break;
                    }
                } else {
                    this.t.U = "h264";
                    break;
                }
                break;
            case 32:
                str = "enable_sharp:" + i2;
                this.az = i2;
                break;
            case 33:
                str = "asyncInit:" + i2;
                this.aB = i2;
                MediaPlayer mediaPlayer16 = this.E;
                if (mediaPlayer16 != null && this.an == 1) {
                    mediaPlayer16.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ASYNC_INIT_CODEC, i2);
                    this.t.S = i2;
                    break;
                }
                break;
            case 34:
                str = "defaultCodecID:" + i2;
                this.aA = i2;
                MediaPlayer mediaPlayer17 = this.E;
                if (mediaPlayer17 != null) {
                    mediaPlayer17.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_DEFAULT_CODEC_ID, i2);
                    this.t.T = i2;
                    break;
                }
                break;
            case TextureRenderKeys.TEXTURE_OPTION_SET_EXTRA_RENDER_CROP_PARAM /* 35 */:
                str = "enable 264 hardware decode " + i2;
                this.da = i2;
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_IMAGE_LAYOUT /* 36 */:
                str = "enable bytevc1 hardware decode " + i2;
                this.db = i2;
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_IMAGE_ENHANCEMENT /* 37 */:
                str = "set max cache" + i2;
                this.dc = i2;
                MediaPlayer mediaPlayer18 = this.E;
                if (mediaPlayer18 != null) {
                    mediaPlayer18.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_STREAM_MAX_CACHE_SECONDS, i2);
                    this.t.W = i2;
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_IMAGE_SCALE /* 38 */:
                str = "enable test split " + i2;
                this.dd = i2;
                MediaPlayer mediaPlayer19 = this.E;
                if (mediaPlayer19 != null) {
                    mediaPlayer19.setIntOption(87, i2);
                    this.t.X = i2;
                    break;
                }
                break;
            case 39:
                str = "enable httpk degrade:" + i2;
                this.df = i2;
                break;
            case 40:
                str = "enable fast open:" + i2;
                this.dj = i2;
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_HOST_CACHE_MILLSEC /* 41 */:
                str = "enable upload sei:" + i2;
                this.dk = i2;
                break;
            case 42:
                str = "enable NTP:" + i2;
                this.cW = i2;
                break;
            case 44:
                str = "set in main looper:" + i2;
                this.dB = i2;
                break;
            case 46:
                str = "buffering end ignore video:" + i2;
                this.ds = i2;
                MediaPlayer mediaPlayer20 = this.E;
                if (mediaPlayer20 != null) {
                    mediaPlayer20.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_BUFFERING_END_IGNORE_VIDEO, i2);
                    this.t.q = i2;
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_COMMENT /* 47 */:
                str = "start direct:" + i2;
                this.dt = i2;
                MediaPlayer mediaPlayer21 = this.E;
                if (mediaPlayer21 != null) {
                    mediaPlayer21.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_START_DIRECTLLY_AFTER_PREPARED, i2);
                    this.t.r = i2;
                    break;
                }
                break;
            case 48:
                str = "enable mediaLoader:" + i2;
                this.Y = i2;
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_MAX_VOLUME /* 54 */:
                str = "check buffering end advance:" + i2;
                this.du = i2;
                MediaPlayer mediaPlayer22 = this.E;
                if (mediaPlayer22 != null) {
                    mediaPlayer22.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ADVANCE_CHECK_BUFFERING_END, i2);
                    this.t.s = i2;
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_MIN_FRAME_DURATION /* 55 */:
                str = "set stall count thre:" + i2;
                this.ba = i2;
                break;
            case 56:
                str = "enable resolution degrade:" + i2;
                this.aP = i2 == 1;
                break;
            case MediaPlayer.MEDIA_PLAYER_AUDIO_TRACK_ENABLE_OPTION /* 61 */:
                str = "enable tcp fast open:" + i2;
                this.dv = i2;
                MediaPlayer mediaPlayer23 = this.E;
                if (mediaPlayer23 != null) {
                    mediaPlayer23.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_TCP_FAST_OPEN, i2);
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_VIDEO_TRACK_ENABLE_OPTION /* 62 */:
                str = "enable check packet corrupt:" + i2;
                this.dw = i2;
                MediaPlayer mediaPlayer24 = this.E;
                if (mediaPlayer24 != null) {
                    mediaPlayer24.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CHECK_PACKET_CORRUPT, i2);
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_BYTEVC1_CODEC_TYPE /* 67 */:
                str = "enable flv abr:" + i2;
                this.er = i2;
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_TRAN_CONNECT_TIME /* 69 */:
                str = "enable texture render:" + i2;
                this.N = i2;
                break;
            case 70:
                str = "enable texture sr:" + i2;
                this.O = i2;
                break;
            case 71:
                str = "sr algorithm:" + i2;
                this.S = i2;
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_RECEIVE_FIRST_VIDEO_FRAME_TIME /* 75 */:
                str = "sr mode:" + i2;
                VideoSurface videoSurface = this.M;
                if (videoSurface != null) {
                    if (i2 == 1) {
                        if (this.O == 1 && this.j) {
                            this.f1310e = 1;
                            videoSurface.setSuperResolutionMode(1);
                            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "SUPER_RES_OPEN");
                            break;
                        }
                    } else {
                        this.f1310e = 0;
                        videoSurface.setSuperResolutionMode(0);
                        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "SUPER_RES_CLOSE");
                        break;
                    }
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_RECEIVE_FIRST_AUDIO_FRAME_TIME /* 76 */:
                str = "sr support scene" + i2;
                this.k = i2;
                if (i2 == 0) {
                    a(75, 0);
                    if (this.b == 1 && this.h == 1) {
                        LiveStrategyManager.inst().setSupportSRScene(this.k == 1);
                        break;
                    }
                } else {
                    int i3 = this.P;
                    if (i3 == -1) {
                        if (this.j) {
                            if (this.b == 1 && this.h == 1) {
                                LiveStrategyManager.inst().setSupportSRScene(this.k == 1);
                                if (!this.a && this.M != null) {
                                    this.a = true;
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("textureSurface", this.M);
                                        jSONObject.put("width", this.t.P);
                                        jSONObject.put("height", this.t.Q);
                                    } catch (Exception e2) {
                                        e2.printStackTrace();
                                    }
                                    LiveStrategyManager.inst().triggerSRPredict(jSONObject);
                                    break;
                                }
                            } else {
                                a(75, 1);
                                break;
                            }
                        } else {
                            a(75, 0);
                            break;
                        }
                    } else {
                        a(75, i3);
                        break;
                    }
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_DECODE_FIRST_VIDEO_FRAME_TIME /* 77 */:
                str = "tsl time shift:" + i2;
                this.fm = i2;
                this.t.Y = i2;
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_CATCHUP_SPEED /* 80 */:
                str = "toB switch :" + i2;
                this.ga = i2;
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_FAIL_TRY_AGINE /* 82 */:
                str = "enable mult_sei:" + i2;
                this.eO = i2;
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_TEST_ACTION /* 83 */:
                this.aD = i2;
                str = "hurry_time:" + i2;
                MediaPlayer mediaPlayer25 = this.E;
                if (mediaPlayer25 != null) {
                    mediaPlayer25.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_MILLISECOND, i2);
                    this.t.f1274g = i2;
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_TYPE /* 84 */:
                str = "slow_play_time:" + i2;
                this.aF = i2;
                MediaPlayer mediaPlayer26 = this.E;
                if (mediaPlayer26 != null) {
                    mediaPlayer26.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND, i2);
                    this.t.i = i2;
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_TEST_WINDOW_CHNAGE_TYPE /* 85 */:
                str = "enable free flow:" + i2;
                this.gv = i2;
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_PLAY_SPLIT_STREAM /* 87 */:
                str = "sharpen mode: " + i2;
                VideoSurface videoSurface2 = this.M;
                if (videoSurface2 != null) {
                    if (i2 == 1 && this.gE) {
                        this.gD = 1;
                        videoSurface2.setIntOption(16, 1);
                        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "open sharpen mode");
                        break;
                    } else {
                        this.gD = 0;
                        videoSurface2.setIntOption(16, 0);
                        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "close sharpen mode");
                        break;
                    }
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_RENDER /* 88 */:
                str = "sharpen support scene: " + i2;
                this.gF = i2;
                a(87, i2);
                break;
            case 90:
                str = "set background status:" + i2;
                this.gR = i2;
                if (i2 == 1) {
                    this.gS = true;
                }
                this.t.cx = i2;
                MediaPlayer mediaPlayer27 = this.E;
                if (mediaPlayer27 != null) {
                    mediaPlayer27.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, i2);
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_OUTLET_DROP_FRAME_TYPE /* 92 */:
                str = "set forbid bytevc1:" + i2;
                this.ge = i2;
                MediaPlayer mediaPlayer28 = this.E;
                if (mediaPlayer28 != null) {
                    mediaPlayer28.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_BYTEVC1_SW_FORBIDDEN, i2);
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME /* 93 */:
                str = "set enable fallback dec:" + i2;
                this.gf = i2;
                MediaPlayer mediaPlayer29 = this.E;
                if (mediaPlayer29 != null) {
                    mediaPlayer29.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FALLBACK_SW_DEC, i2);
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME /* 94 */:
                str = "set global textureredner: " + i2;
                this.hf = i2;
                break;
            case 96:
                str = "set set voice:" + i2;
                this.hi = i2;
                MediaPlayer mediaPlayer30 = this.E;
                if (mediaPlayer30 != null) {
                    mediaPlayer30.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE, i2);
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_USE_MEDIA_CODEC_AUDIO /* 97 */:
                str = "set dummy audio sleep:" + i2;
                this.hj = i2;
                MediaPlayer mediaPlayer31 = this.E;
                if (mediaPlayer31 != null) {
                    mediaPlayer31.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DUMMY_VOICE_SLEEP, i2);
                    break;
                }
                break;
            case 100:
                str = " performance support sr: " + i2;
                this.P = i2;
                if (i2 == 0) {
                    a(75, 0);
                    break;
                } else {
                    a(75, this.k);
                    break;
                }
        }
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setIntOption " + str);
    }

    public long a(int i, long j2) {
        MediaPlayer mediaPlayer;
        if (i == 0) {
            MediaPlayer mediaPlayer2 = this.E;
            return mediaPlayer2 != null ? (mediaPlayer2.getLongOption(63, 0L) * 8) / 1000 : j2;
        }
        if (i == 68) {
            MediaPlayer mediaPlayer3 = this.E;
            return mediaPlayer3 != null ? (mediaPlayer3.getLongOption(63, 0L) * 8) / 1000 : j2;
        }
        if (i == 78) {
            return this.E != null ? r9.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUEUE_MAX_FULL, 0) : j2;
        }
        if (i == 79) {
            return this.fn;
        }
        if (i != 98) {
            return (i == 99 && (mediaPlayer = this.E) != null) ? mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_CODEC_NAME, -1) : j2;
        }
        return this.E != null ? r9.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID, -1) : j2;
    }

    public void b(int i, long j2) {
        String str = "";
        if (i == 45) {
            str = "startPlayBufferThreshold:" + j2;
            this.dr = j2;
            MediaPlayer mediaPlayer = this.E;
            if (mediaPlayer != null && j2 > 0) {
                mediaPlayer.setLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_START_PLAY_BUFFER_THRES, j2);
                this.t.n = j2;
            }
        } else if (i == 59) {
            str = "set alog func:" + j2;
            this.bP = j2;
        } else if (i == 95) {
            NativeAudioProcessor nativeAudioProcessor = new NativeAudioProcessor();
            this.gd = nativeAudioProcessor;
            ((NativeAudioProcessor) ZeusTransformUtils.preCheckCast(nativeAudioProcessor, NativeAudioProcessor.class, "com.byted.broadcast.lite")).setNativeWrapper(j2);
            if (this.E != null && this.gd != null) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setAudioProcess " + this.gd);
                if (ZeusTransformUtils.instanceOf(this.E, com.ss.videoarch.a.e_.a.class)) {
                    ((com.ss.videoarch.a.e_.a) ZeusTransformUtils.preCheckCast(this.E, com.ss.videoarch.a.e_.a.class, "com.byted.broadcast.lite")).a(this.gd);
                }
            }
        }
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setLongOptin " + str);
    }

    public void a(int i, float f2) {
        String str = "";
        if (i != 19) {
            if (i == 20) {
                if (this.dx == 1) {
                    str = "invalid settings on low latency flv, slow_speed:" + f2;
                } else {
                    str = "slow_speed:" + f2;
                    this.aG = f2;
                    MediaPlayer mediaPlayer = this.E;
                    if (mediaPlayer != null) {
                        mediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, f2);
                        this.t.j = f2;
                    }
                }
            }
        } else if (this.dx == 1) {
            str = "invalid settings on low latency flv, catch_speed:" + f2;
        } else {
            str = "catch_speed:" + f2;
            this.aE = f2;
            MediaPlayer mediaPlayer2 = this.E;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setFloatOption(80, f2);
                this.t.h = f2;
            }
        }
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setFloatOption " + str);
    }

    private void g(String str) {
        JSONObject optJSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("DRM") || (optJSONObject = jSONObject.optJSONObject("DRM")) == null) {
                return;
            }
            boolean optBoolean = optJSONObject.optBoolean("isEnabled");
            this.gT = optBoolean;
            if (optBoolean) {
                int optInt = optJSONObject.optInt("drmType");
                this.gU = optInt;
                if (optInt == 0) {
                    String optString = optJSONObject.optString("verifyServerUrl");
                    this.gW = optString;
                    if (optString != null) {
                        this.gX = optJSONObject.optJSONObject("verifyRequestPara");
                    }
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void aO() {
        TTPlayerConfiger.setValue(1, this.z != 0);
        TTPlayerConfiger.setValue(2, this.z == 2);
        TTPlayerConfiger.setValue(6, false);
        TTPlayerConfiger.setValue(11, true);
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer != null) {
            if (mediaPlayer.isOSPlayer() ^ (this.z == 0)) {
                this.E.releaseAsync();
                this.E = null;
            }
        }
        if (this.E == null) {
            this.E = com.ss.videoarch.a.e_.a.a(this.u, this.ay);
            com.ss.videoarch.a.b_.c.a().a(this.E);
            if (this.E.getPlayerType() != 1 && this.E.getPlayerType() != 2) {
                this.an = 0;
                this.da = 0;
                this.db = 0;
            }
            az();
            ay();
        }
        if (this.E.isOSPlayer()) {
            this.t.o("-1");
        } else {
            this.t.o(TTPlayerConfiger.getValue(14, "0"));
        }
        this.A.a(this.et, this.eu);
        if (this.F == null) {
            this.F = new com.ss.videoarch.a.d_.c(this.gC, this.v);
        }
        this.C.a(this.E);
    }

    public void g() {
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "pause -- " + this.hb);
        o("pause");
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        VideoSurface videoSurface = this.M;
        if (videoSurface != null) {
            videoSurface.pause(true);
        }
        this.ac = c.PAUSED;
        this.E.pause();
    }

    public void h() {
        this.hM = true;
        aP();
    }

    private void aP() {
        String str;
        com.ss.videoarch.a.d_.a aVar;
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "play -- " + this.hb);
        this.w.onReportALog(4, "play start -- " + this.hb);
        o("play");
        if (this.ac == c.PLAYED) {
            if (this.hL) {
                MediaPlayer mediaPlayer = this.E;
                if (mediaPlayer == null || mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_PRELOADING, 0L) == 0) {
                    return;
                }
                this.hO = true;
                com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", String.format("[%d]%s", Integer.valueOf(this.hb), "real play()"));
                if (this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_PRELOAD_RESULT, 0L) != 0) {
                    com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", String.format("[%d]%s", Integer.valueOf(this.hb), "prepareAsync()"));
                    this.E.prepareAsync();
                    com.ss.videoarch.a.a_.b bVar = this.t;
                    if (bVar != null && (aVar = this.A) != null) {
                        bVar.a(this.bO ? this.bN : this.r, aVar.c());
                    }
                }
                c(false);
                return;
            }
            this.t.l("play");
            this.w.onReportALog(6, "illegal call: play -- " + this.hb);
            return;
        }
        if (this.ac == c.PAUSED) {
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "resume -- " + this.hb);
            this.w.onReportALog(4, "play resume -- " + this.hb);
            this.ac = c.PLAYED;
            MediaPlayer mediaPlayer2 = this.E;
            if (mediaPlayer2 != null) {
                mediaPlayer2.start();
            }
            VideoSurface videoSurface = this.M;
            if (videoSurface != null) {
                videoSurface.pause(false);
                return;
            }
            return;
        }
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "play");
        k();
        aC();
        if (this.D.k() == 2) {
            aM();
            as();
            aw();
            aK();
        }
        if (this.y != null && ak()) {
            this.N = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_texture_render_enable", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.gi = ((Boolean) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_texturerender_use_player_renderstart", Boolean.FALSE), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            if (((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_super_resolution_enable", 0), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                JSONObject j2 = this.D.j(this.bQ, this.bS);
                this.gO = j2;
                if (j2 != null) {
                    this.O = j2.optInt("Enabled");
                    com.ss.videoarch.a.a_.d.b("VideoLiveManager", "enable texture sr: " + this.O);
                    if (this.O == 1) {
                        this.b = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_enable_dynamic_sr", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
                        this.c = ((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_stream_strategy_enable_sr_asyncinit", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
                    }
                }
            }
            if (((Integer) ZeusTransformUtils.preCheckCast(this.y.a("live_sdk_sharpen_enable", 0), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                JSONObject k2 = this.D.k(this.bQ, this.bS);
                this.gN = k2;
                if (k2 != null) {
                    this.n = k2.optInt("Enabled");
                }
            }
        }
        int i = this.hf;
        if (i == 1 || (i == -1 && this.N == 1)) {
            this.N = 1;
        }
        if (this.N == 1 && this.M == null) {
            U();
        }
        this.ac = c.PLAYED;
        this.br = -1L;
        this.bs = -1L;
        String str2 = null;
        com.ss.videoarch.a.c_.a aVar2 = this.D;
        if (aVar2 != null) {
            if (aVar2.k() == 1 && this.D.i() != null) {
                str2 = this.D.i().a;
                String str3 = this.bO ? this.bN : str2;
                if (str3 != null) {
                    if (str3.startsWith("http")) {
                        this.bX = "tcp";
                    }
                    if (str3.startsWith("https")) {
                        this.bX = "tls";
                    }
                    this.bZ = this.bX;
                    this.ca = str3;
                }
                if (this.dP) {
                    try {
                        com.ss.videoarch.a.e_.a("ttmcmaf");
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    try {
                        com.ss.videoarch.a.e_.a("ttffmpeg");
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    try {
                        com.ss.videoarch.a.e_.a("ttquic");
                        this.dD = true;
                        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "ttquic lib is load success");
                        this.t.a(1);
                        str = "quic";
                    } catch (Throwable unused) {
                        String str4 = this.bX;
                        this.dD = false;
                        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "ttquic lib is load failed. change default protocol");
                        this.t.a(0);
                        str = str4;
                    }
                } else {
                    str = "";
                }
                if (str.isEmpty()) {
                    str = this.bX;
                }
                this.bX = str;
            } else if (this.D.k() == 2) {
                str2 = this.D.a(this.bQ.equals("auto") ? this.D.a() : this.bQ, this.bT, this.bS);
            }
        }
        if (this.bO) {
            str2 = this.bN;
        }
        if (str2 != null) {
            String f2 = this.D.f();
            this.dA = f2;
            if (TextUtils.isEmpty(f2)) {
                this.dA = UUID.randomUUID().toString().replace("-", "").toLowerCase();
            }
            this.t.a(this.bU, this.bX, this.bV);
            this.t.o();
            this.t.z = this.dA + "." + System.currentTimeMillis();
            com.ss.videoarch.a.a_.b bVar2 = this.t;
            bVar2.A = bVar2.z;
            this.t.y = this.D.e();
            this.t.av = this.bQ;
            this.t.aA = this.D.a();
            this.r = str2;
            if (this.hM) {
                this.t.a(this.bO ? this.bN : str2, this.A.c());
            }
            h(str2);
            this.B.b();
        } else {
            HashMap hashMap = new HashMap();
            hashMap.put("url", "no playurl found while play");
            this.B.a(new com.ss.videoarch.a.a_.a(-100002, "playURL is null", hashMap), this.ae);
        }
        if (this.cM == 1) {
            aR();
        }
        this.w.onReportALog(4, "play end -- " + this.hb);
    }

    private void h(String str) {
        if (this.ab == o.PREPARED && this.E != null) {
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "_play resume -- " + this.hb);
            String str2 = this.aM;
            if (str2 != null) {
                this.t.a(str2, false);
            }
            this.E.start();
        } else if (this.ab == o.IDLE || this.E == null) {
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "_play start -- " + this.hb);
            aO();
            this.ab = o.INITIALIZED;
            if (this.bO && !TextUtils.isEmpty(this.bN)) {
                this.t.g();
                a(this.bN, (String) null, (String) null, (String) null);
            } else {
                n(str);
            }
        } else {
            az();
            if (this.bO && !TextUtils.isEmpty(this.bN)) {
                a(this.bN, (String) null, (String) null, (String) null);
            } else {
                n(str);
            }
        }
        VideoSurface videoSurface = this.M;
        if (videoSurface != null) {
            videoSurface.pause(false);
        }
        this.ad = false;
    }

    public void i() {
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "stop -- " + this.hb);
        c(false);
        this.w.onReportALog(4, "stop start -- " + this.hb);
        o("stop");
        a(true, "stop");
        ac();
        this.B.c();
        this.w.onReportALog(4, "stop end-- " + this.hb);
    }

    private void a(boolean z, String str) {
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "_stop -- " + this.hb);
        if (this.ac != c.PLAYED && this.ac != c.PAUSED) {
            this.t.l(str);
            this.w.onReportALog(6, "illegal call: " + str + " -- " + this.hb);
            return;
        }
        if (z) {
            aQ();
        } else {
            this.ab = o.INITIALIZED;
        }
        i(str);
        this.ac = c.STOPPED;
        this.k = 0;
        this.f1310e = 0;
        this.gl = 0;
        this.o = 0;
        this.hd = false;
        this.gT = false;
        this.hf = -1;
        this.t.bO = -1;
        this.t.bP = -1.0f;
        this.t.bQ = -1.0f;
        this.t.cB.clear();
        this.eA = null;
        this.eB = null;
        this.ht = null;
        this.dH = 0;
        this.f1309d = "origin";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aQ() {
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "_stopPlayer -- " + this.hb);
        if (this.E != null && (this.ab == o.PREPARED || this.ab == o.PREPARING)) {
            com.ss.videoarch.a.a_.b bVar = this.t;
            if (bVar != null) {
                bVar.u();
                this.t.v();
                if (this.bu == 1 || this.bv == 1) {
                    this.t.C();
                }
            }
            Log.d("VideoLiveManager", "call player stop");
            if (this.ac != c.PAUSED) {
                this.E.stop();
                k();
            } else {
                this.E.reset();
            }
        }
        if (this.aa && this.bt != null) {
            com.ss.videoarch.a.b_.c.a().a(AVMDLDataLoader.KeyIsLiveSetTaskFinish, this.bt, 0);
        }
        if (this.gr && this.hc != null) {
            if (this.t.s()) {
                com.ss.videoarch.live.h.a().a(1006, this.hc, -1L);
            }
            if (!this.ae) {
                this.gy.a();
            }
            com.ss.videoarch.live.h.a().b(this.hc, null);
        }
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "prepareState: " + this.ab + " to: " + o.INITIALIZED + " -- " + this.hb);
        this.ab = o.INITIALIZED;
    }

    private void i(String str) {
        VideoSurface videoSurface;
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "_stopLiveManager -- " + this.hb);
        com.ss.videoarch.a.d_.c cVar = this.F;
        if (cVar != null) {
            cVar.a();
        }
        com.ss.videoarch.a.d_.a aVar = this.A;
        if (aVar != null) {
            aVar.a();
        }
        if (this.ac == c.PLAYED || this.ac == c.PAUSED) {
            Log.d("VideoLiveManager", "check render stall when play stop");
            R();
            if (this.aO) {
                this.t.c(0);
            }
            VideoSurface videoSurface2 = this.M;
            if (videoSurface2 != null) {
                videoSurface2.pause(true);
                a(75, 0);
            }
            if (this.h == 1) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("sessionId", this.dA + "." + System.currentTimeMillis());
                    jSONObject.put("stallTotalCount", this.t.f());
                    jSONObject.put("retryTotalCount", this.t.e());
                    if (this.O == 1 && this.b == 1 && (videoSurface = this.M) != null) {
                        jSONObject.put("textureSurface", videoSurface);
                    }
                    if (this.bG == 1) {
                        jSONObject.put("downloadSpeed", this.t.d());
                        jSONObject.put("nqeInfo", this.t.ar);
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                LiveStrategyManager.inst().stopSession(jSONObject);
            }
            com.ss.optimizer.live.sdk.dns.e eVar = this.cR;
            if (eVar != null && this.dx == 1) {
                eVar.a(this.dA + "." + System.currentTimeMillis(), this.t.f(), this.t.e());
            }
            this.t.a(this.bY);
            this.t.a(str);
        }
        a(75, 0);
        this.t.o();
        this.B.d();
        if (str.equals("reset")) {
            this.D.l();
        }
        this.ae = false;
        this.af = false;
        this.f1312g = false;
        this.R = true;
        this.j = false;
        this.cS = 0L;
        this.cT = 0L;
        this.aN = 0;
        this.ad = true;
        this.ac = c.STOPPED;
        this.dp = false;
        this.dq = 0L;
        this.aO = false;
        this.cE = false;
        this.ag = false;
        this.eF = true;
        this.ew = -1;
        this.bo = 0;
        this.bp = 0;
        this.bu = 0;
        this.ey = false;
        this.cb = "";
        this.dN = false;
        this.bT = "flv";
        this.bX = "tcp";
        this.bU = SchedulerSupport.NONE;
        this.bV = SchedulerSupport.NONE;
        this.bc = 1;
        this.dO = false;
        this.f1310e = 0;
        this.k = 0;
        this.O = 0;
        this.N = 0;
        this.dQ = 39;
        this.dR = 1200;
        this.dS = 0;
        this.ea = 0;
        this.eb = 0;
        this.ec = 0;
        this.ed = 0;
        this.ee = 0;
        this.ef = 0;
        this.eg = 0;
        this.dT = 1;
        this.dU = 1;
        this.dV = 1;
        this.dW = 50;
        this.dX = 1;
        this.dY = 1;
        this.cP = 0;
        this.aa = false;
        this.ep = 10000;
        this.eq = 0;
        this.eD = false;
        this.eT = 0;
        this.eU = 1000;
        this.eV = -1;
        this.aM = null;
        this.fE = 0;
        this.fD = 5000;
        this.fJ = 300;
        this.fC = 0;
        this.fA = 0;
        this.fM = 0;
        this.fN = 0;
        this.gv = 0;
        this.gg = 0;
        this.gh = false;
        this.gi = false;
        cJ = -1;
        this.bm = -1;
        this.s.removeCallbacksAndMessages(null);
        if (this.cM == 1) {
            aS();
        }
        this.gz = 5000;
        this.gA = MediaPlayer.MEDIA_PLAYER_OPTION_LOADER_TYPE;
        this.dK = 1;
        this.dL = 0;
        this.hg = 1;
        this.hh = 0;
        this.hi = -1;
        this.hj = 1;
        this.hk = 0;
        this.hl = 0;
        this.ho = 0;
        this.a = false;
        this.b = 0;
        this.c = 0;
        this.Q = -1;
        this.hu = 50;
        this.hv = 5000;
        this.hx = -1.0f;
        this.hy = -1.0f;
        this.hJ = null;
        this.aW = false;
        this.aU = SchedulerSupport.NONE;
        this.aV = -1L;
        this.gg = 0;
        this.aX = false;
        this.aZ = false;
        this.t.ax = false;
        this.t.ay = false;
    }

    private void aR() {
        synchronized (this.fy) {
            if (this.fz) {
                return;
            }
            if (this.fv == null) {
                HandlerThread handlerThread = new HandlerThread("stallCounter");
                this.fv = handlerThread;
                handlerThread.start();
            }
            if (this.fw == null) {
                this.fw = new Handler(this.fv.getLooper());
            }
            this.fw.post(this.fx);
            this.fz = true;
        }
    }

    private void aS() {
        synchronized (this.fy) {
            Handler handler = this.fw;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.fw = null;
            }
            HandlerThread handlerThread = this.fv;
            if (handlerThread != null) {
                handlerThread.quit();
                this.fv = null;
            }
            this.fz = false;
        }
    }

    public void j() {
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "reset -- " + this.hb);
        o("reset");
        if (this.E == null) {
            return;
        }
        j("reset");
        this.t.o();
        this.aJ = null;
        this.aI = null;
        this.aP = false;
        this.fo = false;
        this.bb = true;
        this.O = 0;
        this.N = 0;
        this.f1310e = 0;
        this.bQ = "origin";
        this.bR = -1;
        this.bT = "flv";
        this.bX = "tcp";
        this.bU = SchedulerSupport.NONE;
        this.bV = SchedulerSupport.NONE;
        this.bS = "main";
        this.bN = null;
        this.bO = false;
        this.aH = 0;
        this.aC = -1;
        this.cb = "";
        this.dN = false;
        this.ae = false;
        this.af = false;
        this.es = 0;
        this.fA = 0;
        this.fB = 0;
        this.hL = false;
        this.hC = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aT() {
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "_resetPlayer -- " + this.hb);
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
        this.ab = o.INITIALIZED;
    }

    private void j(String str) {
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "_reset -- " + this.hb);
        aQ();
        aT();
        i(str);
        this.bR = -1;
        this.ac = c.IDLE;
    }

    public void k() {
        String P = P();
        String str = this.bW;
        if (str != SchedulerSupport.NONE && !str.equals(P)) {
            this.bY = true;
        }
        this.bW = P;
    }

    void c(boolean z) {
        if (this.hL != z) {
            this.hL = z;
            MediaPlayer mediaPlayer = this.E;
            if (mediaPlayer != null && !z) {
                mediaPlayer.setLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_PRELOADING, 0L);
            }
        }
        int c2 = c();
        com.ss.videoarch.a.a_.b bVar = this.t;
        if (bVar != null) {
            bVar.h(c2);
        }
        com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", String.format("[%d] setPreloadingState(%s) preload state:%d", Integer.valueOf(this.hb), String.valueOf(z), Integer.valueOf(c2)));
        com.ss.videoarch.a.b bVar2 = this.w;
        if (bVar2 != null) {
            bVar2.onReportALog(4, String.format("[%d] setPreloadingState(%s)", Integer.valueOf(this.hb), String.valueOf(z)));
        }
    }

    public String l() {
        if (TextUtils.isEmpty(this.hD)) {
            this.hD = com.ss.videoarch.a.d_.d.b(this.u) + "";
        }
        return this.hD;
    }

    public String m() {
        return this.hE;
    }

    public void n() {
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "release start -- " + this.hb);
        c(false);
        this.w.onReportALog(4, "release start -- " + this.hb);
        o("release");
        if (this.ac == c.PLAYED || this.ac == c.PAUSED) {
            a(true, "release");
        }
        ac();
        this.gC.shutdown();
        this.s.removeCallbacksAndMessages(null);
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.prevClose();
        this.E.release();
        this.E = null;
        this.t.o();
        this.ab = o.IDLE;
        this.ac = c.IDLE;
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "release end");
        this.hc = null;
        com.ss.videoarch.a.h hVar = this.hG;
        if (hVar != null) {
            hVar.b();
            this.hG = null;
        }
        this.hH = false;
        this.hI = 0;
        this.w.onReportALog(4, "release end -- " + this.hb);
        this.hb = -1;
    }

    public void o() {
        c(false);
        this.w.onReportALog(4, "releaseAsync start -- " + this.hb);
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "releaseAsync -- " + this.hb);
        o("releaseAsync");
        if (this.ac == c.PLAYED || this.ac == c.PAUSED) {
            a(false, "releaseAsync");
        }
        this.gC.shutdown();
        this.s.removeCallbacksAndMessages(null);
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer == null) {
            return;
        }
        if ((this.N != 1 || this.M == null) && this.G != null) {
            mediaPlayer.setDisplay(null);
        }
        ac();
        MediaPlayer mediaPlayer2 = this.E;
        this.E = null;
        this.t.o();
        this.ab = o.IDLE;
        this.ac = c.IDLE;
        com.ss.videoarch.a.g.a.a(new k(mediaPlayer2));
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "releaseAsync end");
        this.w.onReportALog(4, "releaseAsync end -- " + this.hb);
    }

    public boolean p() {
        MediaPlayer mediaPlayer = this.E;
        return mediaPlayer != null && mediaPlayer.isOSPlayer();
    }

    public boolean q() {
        MediaPlayer mediaPlayer;
        return this.hM && (mediaPlayer = this.E) != null && mediaPlayer.isPlaying();
    }

    public c r() {
        return this.ac;
    }

    public o s() {
        return this.ab;
    }

    public JSONObject t() {
        JSONObject jSONObject = new JSONObject();
        this.t.a(jSONObject);
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer != null) {
            try {
                if (!this.gr) {
                    jSONObject.put("player_dns_analysis_end", mediaPlayer.getLongOption(68, -1L)).put("tcp_connect_end", this.E.getLongOption(69, -1L)).put("tcp_first_package_end", this.E.getLongOption(70, -1L));
                } else {
                    jSONObject.put("player_dns_analysis_end", this.gy.b()).put("tcp_connect_end", this.gy.c()).put("tcp_first_package_end", this.gy.d());
                }
                jSONObject.put("first_video_package_end", this.E.getLongOption(75, -1L)).put("first_video_frame_decode_end", this.E.getLongOption(77, -1L)).put("has_first_frame", this.ae);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return jSONObject;
    }

    public int u() {
        return this.t.P;
    }

    public int v() {
        return this.t.Q;
    }

    public int w() {
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer == null) {
            return 0;
        }
        int intOption = mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_STREAM_VOICE_DB_VALUE, 0);
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "get voice db: " + intOption);
        return intOption;
    }

    public void a(float f2) {
        this.C.a(f2);
        this.t.bP = f2;
    }

    public float x() {
        return this.C.c();
    }

    public void b(float f2) {
        this.C.b(f2);
        this.t.bQ = f2;
    }

    public void a(Boolean bool) {
        this.C.a(bool.booleanValue());
        this.t.bO = bool.booleanValue() ? 1 : 0;
    }

    public void b(Boolean bool) {
        MediaPlayer mediaPlayer;
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setDisableVideoRender: " + bool);
        this.t.bN = bool.booleanValue() ? 1 : 0;
        if (this.m != 1 || (mediaPlayer = this.E) == null) {
            return;
        }
        mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE, bool.booleanValue() ? 1 : 0);
    }

    public Bitmap y() {
        VideoSurface videoSurface;
        if (this.ha == 0 || this.N == 0 || (videoSurface = this.M) == null) {
            return null;
        }
        try {
            return videoSurface.saveFrame();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String z() {
        return this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_PLAY_LOG_INFO);
    }

    public JSONObject A() {
        com.ss.videoarch.a.a_.b bVar = this.t;
        if (bVar == null) {
            return null;
        }
        return bVar.w();
    }

    public void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        com.ss.videoarch.a.a_.d.a("VideoLiveManager", "setTextureRenderEffect: " + bundle);
        this.w.onReportALog(4, "setTextureRenderEffect: " + bundle);
        if (bundle.containsKey(TextureRenderKeys.KEY_IS_EFFECT_TYPE)) {
            int i = bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE);
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "set effect type: " + i);
            if (i == 10) {
                this.o = 1;
                if (bundle.containsKey(TextureRenderKeys.KEY_IS_STRENGTH_FLOAT)) {
                    this.t.cD = bundle.getFloat(TextureRenderKeys.KEY_IS_STRENGTH_FLOAT);
                }
                if (bundle.containsKey(TextureRenderKeys.KEY_IS_FLOAT_VALUE)) {
                    this.t.cD = bundle.getFloat(TextureRenderKeys.KEY_IS_FLOAT_VALUE);
                }
            } else if (i == 2) {
                this.p = 1;
            } else if (i == 11 && bundle.containsKey(TextureRenderKeys.KEY_IS_ACTION) && bundle.getInt(TextureRenderKeys.KEY_IS_ACTION) == 21) {
                this.hx = bundle.getFloat("width");
                float f2 = bundle.getFloat("height");
                this.hy = f2;
                if (this.hx > 0.0f && f2 > 0.0f) {
                    this.t.cZ = true;
                }
            }
        }
        VideoSurface videoSurface = this.M;
        if (videoSurface != null) {
            videoSurface.setEffect(bundle);
            if (bundle.containsKey(TextureRenderKeys.KEY_IS_ACTION) && bundle.getInt(TextureRenderKeys.KEY_IS_ACTION) == 19) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "force draw");
                this.M.setIntOption(25, 1);
                return;
            }
            return;
        }
        this.he.offer(bundle);
    }

    public void a(Bundle bundle, VideoSurface.SaveFrameCallback saveFrameCallback) {
        VideoSurface videoSurface;
        VideoSurface.SaveFrameCallback saveFrameCallback2 = (VideoSurface.SaveFrameCallback) ZeusTransformUtils.wrapperContextForParams(saveFrameCallback, VideoSurface.SaveFrameCallback.class, "com.byted.broadcast.lite");
        if (this.ha == 0 || this.N == 0 || (videoSurface = this.M) == null) {
            return;
        }
        videoSurface.saveFrame(bundle, saveFrameCallback2);
    }

    public Surface B() {
        return this.I;
    }

    public void C() {
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer == null || this.t == null) {
            return;
        }
        int intOption = mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID, -1);
        if (intOption == 0) {
            this.t.q("h264");
        } else if (intOption == 1) {
            this.t.q("bytevc1");
        }
    }

    public int D() {
        return this.ew;
    }

    public boolean E() {
        return this.O == 1 && this.M != null && !this.R && this.j && this.t.af == 0;
    }

    public boolean F() {
        return this.n == 1 && this.M != null && this.gE && this.t.af == 0;
    }

    public long G() {
        com.ss.videoarch.a.c cVar = this.y;
        if (cVar != null) {
            return ((Long) ZeusTransformUtils.preCheckCast(cVar.a("time_diff_server_and_client", 0L), Long.class, "com.byted.broadcast.lite")).longValue();
        }
        return 0L;
    }

    public int H() {
        return this.N;
    }

    public int I() {
        return this.O;
    }

    public int J() {
        return this.S;
    }

    public String K() {
        return this.hc;
    }

    public void a(com.ss.videoarch.a.a_.c cVar) {
        MediaPlayer mediaPlayer;
        if (cVar == null || (mediaPlayer = this.E) == null) {
            return;
        }
        cVar.f1275d = mediaPlayer.getLongOption(68, -1L);
        cVar.y = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_TFO_FALL_BACK_TIME, -1L);
        cVar.Z = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_PTS, -1L);
        cVar.aa = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_COST_TIME, -1L);
        cVar.f1277f = this.E.getLongOption(69, -1L);
        cVar.l = this.E.getLongOption(70, -1L);
        cVar.m = this.E.getLongOption(75, -1L);
        cVar.n = this.E.getLongOption(76, -1L);
        cVar.o = this.E.getLongOption(77, -1L);
        cVar.p = this.E.getLongOption(78, -1L);
        cVar.u = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_OPEN_TIME, -1L);
        cVar.v = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_OPENED_TIME, -1L);
        cVar.w = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_AUDIO_DEVICE_OPEN_TIME, -1L);
        cVar.x = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_AUDIO_DEVICE_OPENED_TIME, -1L);
        cVar.aj = (this.E.getLongOption(63, 0L) * 8) / 1000;
        cVar.am = this.E.getLongOption(73, 0L);
        cVar.al = this.E.getLongOption(72, 0L);
        cVar.aF = this.bQ;
        cVar.ax = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_PARAM_SEND_OUTLET_TIME, 0L);
        cVar.ay = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_FIRST_VIDEO_SEND_OUTLET_TIME, 0L);
        cVar.az = this.E.getVideoType();
        cVar.aA = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AVFORMAT_OPEN_TIME, 0L);
        cVar.aB = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_STREAM_INFO_FIND_END_TIME, 0L);
        cVar.aC = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME, 0L);
        cVar.aD = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_END_TIME, 0L);
        cVar.V = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_POS, -1L);
        cVar.W = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_PTS, -1L);
        cVar.X = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_POS, -1L);
        cVar.Y = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, -1L);
        cVar.ab = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_REQ_FINSIH_TIME, 0L);
        cVar.ac = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_RES_FINSIH_TIME, 0L);
        cVar.ad = this.E.getLongOption(45, 0L);
    }

    public void b(com.ss.videoarch.a.a_.c cVar) {
        MediaPlayer mediaPlayer;
        if (cVar == null || (mediaPlayer = this.E) == null) {
            return;
        }
        cVar.bc = mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_INITED_TIME, -1L);
        cVar.bd = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTM_SIGNAL_OFFER_CREATED_TIME, -1L);
        cVar.be = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTM_DNS_TIME, -1L);
        cVar.bf = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTM_SIGNAL_TRANSPORT_CONNECTED_TIME, -1L);
        cVar.bg = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTM_TLS_HANDSHAKE_TIME, -1L);
        cVar.bh = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_OFFER_SEND_TIME, -1L);
        cVar.bi = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ANSWER_RECV_TIME, -1L);
        cVar.bj = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTM_SIGNAL_ANSWER_UPDATED_TIME, -1L);
        cVar.bk = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTM_DATA_ICE_CONNECT_START_TIME, -1L);
        cVar.bl = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ICE_CONNECTED_TIME, -1L);
        cVar.m = this.E.getLongOption(75, -1L);
        cVar.n = this.E.getLongOption(76, -1L);
        cVar.o = this.E.getLongOption(77, -1L);
    }

    public int L() {
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer != null) {
            return mediaPlayer.getIntOption(25, -1);
        }
        return -1;
    }

    public void a(com.ss.videoarch.a.a_.c cVar, int i) {
        MediaPlayer mediaPlayer;
        long j2;
        long j3;
        if (cVar == null || (mediaPlayer = this.E) == null) {
            return;
        }
        cVar.aO = mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SOCKET_ERR_CODE, 0);
        cVar.aN = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SOCKET_ERR_TYPE, -1);
        cVar.br = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_IS_TOO_LARGE_AV_DIFF, 0);
        if (TextUtils.equals(this.bX, "h2") || TextUtils.equals(this.bX, "h2q") || TextUtils.equals(this.bX, "h2qu")) {
            cVar.aV = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP2_CONTEXT_START_COST, -1);
            cVar.aW = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP2_REUSED, -1);
        }
        if (i == 0 || i == 2 || i == 10) {
            cVar.f1275d = this.E.getLongOption(68, -1L);
            cVar.y = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_TFO_FALL_BACK_TIME, -1L);
            cVar.Z = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_PTS, -1L);
            cVar.aa = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_COST_TIME, -1L);
            cVar.ad = this.E.getLongOption(45, 0L);
            if (this.h == 1 && this.hq == 1) {
                cVar.bt = ((Integer) ZeusTransformUtils.preCheckCast(LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(0, 16, -1, null), Integer.class, "com.byted.broadcast.lite")).intValue();
            }
            if (TextUtils.equals(this.bT, "cmaf")) {
                String stringOption = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_REQUEST_LOG);
                String stringOption2 = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_AUDIO_REQUEST_LOG);
                if (!TextUtils.isEmpty(stringOption)) {
                    cVar.I = stringOption;
                    com.ss.videoarch.a.a_.d.a("VideoLiveManager", "cmafVideoRequestLog: " + cVar.I);
                }
                if (!TextUtils.isEmpty(stringOption2)) {
                    cVar.J = stringOption2;
                    com.ss.videoarch.a.a_.d.a("VideoLiveManager", "cmafAudioRequestLog: " + cVar.J);
                }
            }
            if (!TextUtils.isEmpty(this.bX) && (this.bX.equals("quic") || this.bX.equals("quicu"))) {
                cVar.aR = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT, -1);
                cVar.aT = this.E.getIntOption(1006, -1);
                String stringOption3 = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_REPORT_INFO);
                if (!TextUtils.isEmpty(stringOption3)) {
                    cVar.aU = stringOption3;
                }
                Log.d("VideoLiveManager", "tt_quic_report: " + stringOption3);
            }
            if (!TextUtils.isEmpty(this.bX) && (this.bX.equals("quic") || this.bX.equals("quicu") || this.bX.equals("h2q") || this.bX.equals("h2qu"))) {
                String stringOption4 = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_TTQUIC_SDK_VERSION);
                if (!TextUtils.isEmpty(stringOption4)) {
                    cVar.aI = stringOption4;
                }
                Log.d("VideoLiveManager", "tt_quic_sdk_version: " + cVar.aI);
                cVar.aK = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_REJ_COUNT, -1);
                cVar.aP = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_CACHED, -1);
                String stringOption5 = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_REJ_REASONS);
                if (!TextUtils.isEmpty(stringOption5)) {
                    cVar.aJ = stringOption5;
                }
                Log.d("VideoLiveManager", "quicRejReasons: " + cVar.aJ);
            }
            if (!TextUtils.isEmpty(this.bX) && (this.bX.equals("h2") || this.bX.equals("h2q") || this.bX.equals("h2qu"))) {
                cVar.aM = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTPX_RACE_RESULT, -1);
                String stringOption6 = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTPX_NEGOTIATE_PROTOCOL);
                if (!TextUtils.isEmpty(stringOption6)) {
                    cVar.aL = stringOption6;
                }
                Log.d("VideoLiveManager", "h2RaceResult: " + cVar.aM + ", h2NegotiateProtocol: " + cVar.aL);
            }
            String str = this.bT;
            if (str != null && (str.equals("cmaf") || this.bT.equals("avph"))) {
                cVar.N = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME, -1L);
                cVar.O = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, -1L);
                cVar.L = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TRAN_CONNECT_TIME, -1L);
                cVar.M = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRAN_CONNECT_TIME, -1L);
                cVar.Q = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_PACKET_TIME, -1L);
                cVar.P = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_FIRST_PACKET_TIME, -1L);
                cVar.R = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME, -1L);
                cVar.S = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_REQ_FINSIH_TIME, -1L);
                cVar.T = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME, -1L);
                cVar.U = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_RES_FINSIH_TIME, -1L);
                if (this.bT.equals("cmaf")) {
                    cVar.z = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_DNS_TIME, -1L);
                    cVar.A = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, -1L);
                    cVar.C = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_PACKET_RECV_TIME, -1L);
                    cVar.E = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_CONNECT_TIME, -1L);
                    cVar.D = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, -1L);
                    cVar.F = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_AUDIO_FIRSTSEG_CONNECT_TIME, -1L);
                    cVar.G = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME, -1L);
                    cVar.B = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_REQ_FINISH_TIME, -1L);
                    cVar.H = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VERSION);
                    cVar.K = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_START_SEQ_DIFF, 0);
                }
            }
            if (aj()) {
                j2 = -1;
                cVar.bc = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_INITED_TIME, -1L);
                cVar.bh = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_OFFER_SEND_TIME, -1L);
                cVar.bi = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ANSWER_RECV_TIME, -1L);
                cVar.bm = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, -1L);
                cVar.bl = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ICE_CONNECTED_TIME, -1L);
            } else {
                j2 = -1;
            }
            cVar.f1277f = this.E.getLongOption(69, j2);
            cVar.l = this.E.getLongOption(70, j2);
            cVar.m = this.E.getLongOption(75, j2);
            cVar.n = this.E.getLongOption(76, j2);
            cVar.o = this.E.getLongOption(77, j2);
            cVar.p = this.E.getLongOption(78, j2);
            cVar.u = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_OPEN_TIME, j2);
            cVar.v = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_OPENED_TIME, j2);
            cVar.w = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_AUDIO_DEVICE_OPEN_TIME, j2);
            cVar.x = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_AUDIO_DEVICE_OPENED_TIME, j2);
            cVar.aj = (this.E.getLongOption(63, 0L) * 8) / 1000;
            cVar.am = this.E.getLongOption(73, 0L);
            cVar.al = this.E.getLongOption(72, 0L);
            cVar.aF = this.bQ;
            cVar.ax = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_PARAM_SEND_OUTLET_TIME, 0L);
            cVar.ay = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_FIRST_VIDEO_SEND_OUTLET_TIME, 0L);
            cVar.az = this.E.getVideoType();
            cVar.aA = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AVFORMAT_OPEN_TIME, 0L);
            cVar.aB = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_STREAM_INFO_FIND_END_TIME, 0L);
            cVar.aC = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME, 0L);
            cVar.aD = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_END_TIME, 0L);
            cVar.V = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_POS, -1L);
            cVar.W = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_PTS, -1L);
            cVar.X = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_POS, -1L);
            cVar.Y = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, -1L);
            cVar.ab = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_REQ_FINSIH_TIME, 0L);
            cVar.ac = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_RES_FINSIH_TIME, 0L);
            cVar.f1278g = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_OPEN_START_TIME, 0L);
            cVar.h = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_TRANS_OPEN_START_TIME, 0L);
            cVar.i = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_DNS_START_TIME, 0L);
            cVar.j = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_SOCKET_CREATE_SUCCESS_TIME, 0L);
            cVar.k = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_3XX_HAPPEN_TIME, 0L);
            this.hs = cVar.k != 0;
            if (i == 0) {
                cVar.bq = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, -1);
                cVar.an = cVar.aj;
                cVar.ao = cVar.al;
                cVar.ap = cVar.am;
                cVar.ar = this.E.getIntOption(25, -1);
                cVar.aE = this.A.c();
                cVar.s = this.E.getLongOption(210, -1L);
                cVar.q = System.currentTimeMillis();
                cVar.ak = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_ABR_CURRENT_BITRATE, 0);
                j3 = 0;
                cVar.f1276e = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_INPUT_TIME, 0L);
                d(cVar);
            } else {
                j3 = 0;
            }
            if (!this.ag && i == 2) {
                cVar.aq = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_WAIT_TIME_AFTER_FIRST_FRAME, j3);
            }
            if (i == 0) {
                cVar.aS = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT, -1);
            }
            if (this.gr) {
                if (i == 0) {
                    this.gy.a();
                }
                if (this.gy.b() != -1) {
                    cVar.f1275d = this.gy.b();
                }
                if (this.gy.c() != -1) {
                    cVar.f1277f = this.gy.c();
                }
                if (this.gy.d() != -1) {
                    cVar.l = this.gy.d();
                }
                if (this.bX.equals("quic") || this.bX.equals("quicu")) {
                    if (i == 0) {
                        cVar.aS = (int) com.ss.videoarch.live.h.a().a(this.hc, 1106);
                    }
                    cVar.aR = (int) com.ss.videoarch.live.h.a().a(this.hc, 1105);
                    cVar.aQ = (int) com.ss.videoarch.live.h.a().a(this.hc, 1106);
                    cVar.aP = (int) com.ss.videoarch.live.h.a().a(this.hc, 1107);
                    com.ss.videoarch.a.a_.d.b("VideoLiveManager", "liveio quicOpenResult: " + cVar.aR + ", quicCHLOCount:" + cVar.aQ + ", quicConfigCached: " + cVar.aP);
                }
            }
            if (10 == i) {
                cVar.bu = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_LIVE_OPEN_TIME, 0L);
                cVar.bv = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_LIVE_OPEN_TIME, 0L);
                cVar.bw = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_LIVE_CONNECT_TIME, 0L);
                cVar.bx = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_LIVE_CONNECT_TIME, 0L);
                cVar.by = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_LIVE_PACKET_READ_TIME, 0L);
                cVar.bz = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_FIRST_LIVE_PACKET_READ_TIME, 0L);
                cVar.bB = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_FIRST_LIVE_FRAME_RENDER_TIME, 0L);
                Log.d("VideoLiveManager", "audioLiveOpenTime : " + cVar.bu + "\tvideoLiveOpenTime : " + cVar.bv + "\taudioLiveConnectTime : " + cVar.bw + "\tvideoLiveConnectTime : " + cVar.bx + "\taudioFirstLivePacketReadTime : " + cVar.by + "\tvideoFirstLivePacketReadTime : " + cVar.bz + "\taudioFirstLiveFrameRenderTime : " + cVar.bA + "\tvideoFirstLiveFrameRenderTime : " + cVar.bB);
            }
        } else if (i == 1) {
            cVar.ad = this.E.getLongOption(45, 0L);
            cVar.ae = this.E.getLongOption(46, 0L);
            cVar.ai = this.E.getFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS, 0.0f);
            cVar.aj = (this.E.getLongOption(63, 0L) * 8) / 1000;
            cVar.am = this.E.getLongOption(73, 0L);
            cVar.al = this.E.getLongOption(72, 0L);
            cVar.ah = this.E.getCurrentPosition();
            cVar.af = System.currentTimeMillis();
            cVar.aE = this.A.c();
            cVar.aF = this.bQ;
            if (aj()) {
                cVar.bn = M();
                c(cVar);
            }
        } else if (i == 3) {
            cVar.ai = this.E.getFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS, 0.0f);
            cVar.aj = (this.E.getLongOption(63, 0L) * 8) / 1000;
            cVar.am = this.E.getLongOption(73, 0L);
            cVar.aF = this.bQ;
        } else if (i == 4) {
            cVar.am = this.E.getLongOption(73, 0L);
            cVar.al = this.E.getLongOption(72, 0L);
        } else if (i == 5) {
            cVar.aY = this.E.getLongOption(73, -1L);
            cVar.aX = this.E.getLongOption(72, -1L);
        } else if (i == 6) {
            cVar.ba = this.E.getLongOption(73, -1L);
            cVar.aZ = this.E.getLongOption(72, -1L);
        } else if (i == 7) {
            int intOption = this.E.getIntOption(61, -1);
            int intOption2 = this.E.getIntOption(62, -1);
            if (intOption == 1) {
                if (intOption2 == 1) {
                    cVar.bo = 2;
                } else {
                    cVar.bo = 1;
                }
            } else if (intOption2 == 1) {
                cVar.bo = 0;
            }
            if (TextUtils.equals(this.bT, "cmaf")) {
                String stringOption7 = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_REQUEST_LOG);
                String stringOption8 = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_AUDIO_REQUEST_LOG);
                if (!TextUtils.isEmpty(stringOption7)) {
                    cVar.I = stringOption7;
                    com.ss.videoarch.a.a_.d.a("VideoLiveManager", "cmafVideoRequestLog: " + cVar.I);
                }
                if (!TextUtils.isEmpty(stringOption8)) {
                    cVar.J = stringOption8;
                    com.ss.videoarch.a.a_.d.a("VideoLiveManager", "cmafAudioRequestLog: " + cVar.J);
                }
            }
            if (!TextUtils.isEmpty(this.bX) && (this.bX.equals("quic") || this.bX.equals("quicu"))) {
                String stringOption9 = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_TTQUIC_SDK_VERSION);
                if (!TextUtils.isEmpty(stringOption9)) {
                    cVar.aI = stringOption9;
                }
                Log.d("VideoLiveManager", "tt_quic_sdk_version: " + cVar.aI);
                cVar.aR = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT, -1);
            }
            if (!TextUtils.isEmpty(this.bX) && (this.bX.equals("quic") || this.bX.equals("quicu") || this.bX.equals("h2q") || this.bX.equals("h2qu"))) {
                cVar.aK = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_REJ_COUNT, -1);
                cVar.aP = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_CACHED, -1);
                String stringOption10 = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_REJ_REASONS);
                if (!TextUtils.isEmpty(stringOption10)) {
                    cVar.aJ = stringOption10;
                }
                Log.d("VideoLiveManager", "quicRejReasons: " + cVar.aJ + ", count: " + cVar.aK);
            }
            if (!TextUtils.isEmpty(this.bX) && (this.bX.equals("h2") || this.bX.equals("h2q") || this.bX.equals("h2qu"))) {
                cVar.aM = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTPX_RACE_RESULT, -1);
                String stringOption11 = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTPX_NEGOTIATE_PROTOCOL);
                if (!TextUtils.isEmpty(stringOption11)) {
                    cVar.aL = stringOption11;
                }
                Log.d("VideoLiveManager", "h2RaceResult: " + cVar.aM + ", h2NegotiateProtocol: " + cVar.aL);
            }
        } else if (i == 8) {
            String stringOption12 = this.E.getStringOption(147);
            if (stringOption12 != null) {
                cVar.bp = m(stringOption12);
            }
        } else if (i == 9) {
            String stringOption13 = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_STREAM_INFO);
            if (!TextUtils.isEmpty(stringOption13)) {
                cVar.bs = l(stringOption13);
            }
        }
        if (cVar.aQ == -1) {
            cVar.aQ = this.E.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT, -1);
        }
    }

    public String M() {
        MediaPlayer mediaPlayer;
        if (!aj() || (mediaPlayer = this.E) == null) {
            return null;
        }
        return mediaPlayer.getStringOption(810);
    }

    public String N() {
        MediaPlayer mediaPlayer;
        if (!aj() || (mediaPlayer = this.E) == null) {
            return null;
        }
        return mediaPlayer.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_AVUNSYNC_INFO);
    }

    private void c(com.ss.videoarch.a.a_.c cVar) {
        String str = cVar.bn;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("video_codec_impl_name")) {
                String optString = jSONObject.optString("video_codec_impl_name");
                if (!TextUtils.isEmpty(optString)) {
                    if ("MediaCodec".equals(optString)) {
                        this.t.f1272e = "hardware_codec";
                        this.t.f1271d = true;
                    } else {
                        this.t.f1272e = "software_codec";
                        this.t.f1271d = false;
                    }
                }
            }
            if (jSONObject.has("video_codec_name")) {
                String optString2 = jSONObject.optString("video_codec_name");
                if (!TextUtils.isEmpty(optString2)) {
                    if ("ByteVC1".equalsIgnoreCase(optString2)) {
                        this.t.c = "bytevc1";
                    } else {
                        this.t.c = "h264";
                    }
                }
            }
            if (jSONObject.has("video_recv_media_bps")) {
                cVar.aj = jSONObject.getLong("video_recv_media_bps") / 1000;
            }
            int optInt = jSONObject.optInt("video_framerate_decoder_input");
            int optInt2 = jSONObject.optInt("video_framerate_decoder_output");
            com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", String.format("[%d]->[%d,%d]->[%d]->[%d,%d]", Integer.valueOf(jSONObject.optInt("recv_rtp_interval")), Integer.valueOf(jSONObject.optInt("frame_buffer_in_interval")), Integer.valueOf(jSONObject.optInt("frame_buffer_out_interval")), Integer.valueOf(jSONObject.optInt("nextframe_invoke_interval")), Integer.valueOf(optInt), Integer.valueOf(optInt2)));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aU() {
        if (this.t.bW == null || this.E == null) {
            return;
        }
        this.t.bW.an = (this.E.getLongOption(63, 0L) * 8) / 1000;
        this.t.bW.ao = this.E.getLongOption(72, 0L);
        this.t.bW.ap = this.E.getLongOption(73, 0L);
    }

    private JSONObject k(String str) {
        String[] strArr;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9 = "audio_find_stream_info_cost";
        String str10 = "audio_open_input_cost";
        String str11 = "av_dts_diff";
        String str12 = "audio_cur_dts";
        String str13 = "video_last_dts";
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            String str14 = "video_find_stream_info_cost";
            String[] split = str.split(",");
            int length = split.length;
            String str15 = "video_open_input_cost";
            int i = 0;
            while (i < length) {
                int i2 = length;
                String str16 = split[i];
                if (str16.startsWith("video_key")) {
                    strArr = split;
                    jSONObject.put("video_key", Integer.parseInt(str16.substring(10)));
                } else {
                    strArr = split;
                    if (str16.startsWith(str13)) {
                        jSONObject.put(str13, Integer.parseInt(str16.substring(15)));
                    } else {
                        str2 = str13;
                        if (str16.startsWith("video_cur_dts")) {
                            jSONObject.put("video_cur_dts", Integer.parseInt(str16.substring(14)));
                        } else if (str16.startsWith("vv_dts_diff")) {
                            jSONObject.put("vv_dts_diff", Integer.parseInt(str16.substring(12)));
                        } else if (str16.startsWith(str12)) {
                            jSONObject.put(str12, Integer.parseInt(str16.substring(14)));
                        } else if (str16.startsWith(str11)) {
                            jSONObject.put(str11, Integer.parseInt(str16.substring(12)));
                        } else {
                            if (str16.startsWith("audio_first_pkt_ts")) {
                                str3 = str11;
                                str4 = str12;
                                jSONObject.put("audio_first_pkt_ts", Long.parseLong(str16.substring(19)));
                            } else {
                                str3 = str11;
                                str4 = str12;
                                if (str16.startsWith("audio_first_pkt_dts")) {
                                    jSONObject.put("audio_first_pkt_dts", Long.parseLong(str16.substring(20)));
                                } else if (str16.startsWith("video_first_pkt_ts")) {
                                    jSONObject.put("video_first_pkt_ts", Long.parseLong(str16.substring(19)));
                                } else if (str16.startsWith("video_first_pkt_dts")) {
                                    jSONObject.put("video_first_pkt_dts", Long.parseLong(str16.substring(20)));
                                } else if (str16.startsWith(str10)) {
                                    jSONObject.put(str10, Long.parseLong(str16.substring(22)));
                                } else if (str16.startsWith(str9)) {
                                    jSONObject.put(str9, Long.parseLong(str16.substring(28)));
                                } else {
                                    str5 = str15;
                                    if (str16.startsWith(str5)) {
                                        jSONObject.put(str5, Long.parseLong(str16.substring(22)));
                                        str7 = str9;
                                        str8 = str10;
                                        str6 = str14;
                                    } else {
                                        str6 = str14;
                                        if (str16.startsWith(str6)) {
                                            String substring = str16.substring(28);
                                            str7 = str9;
                                            str8 = str10;
                                            jSONObject.put(str6, Long.parseLong(substring));
                                        } else {
                                            str7 = str9;
                                            str8 = str10;
                                        }
                                    }
                                    i++;
                                    str15 = str5;
                                    str14 = str6;
                                    str9 = str7;
                                    str10 = str8;
                                    length = i2;
                                    str13 = str2;
                                    str11 = str3;
                                    str12 = str4;
                                    split = strArr;
                                }
                            }
                            str7 = str9;
                            str8 = str10;
                            str6 = str14;
                            str5 = str15;
                            i++;
                            str15 = str5;
                            str14 = str6;
                            str9 = str7;
                            str10 = str8;
                            length = i2;
                            str13 = str2;
                            str11 = str3;
                            str12 = str4;
                            split = strArr;
                        }
                        str7 = str9;
                        str8 = str10;
                        str3 = str11;
                        str4 = str12;
                        str6 = str14;
                        str5 = str15;
                        i++;
                        str15 = str5;
                        str14 = str6;
                        str9 = str7;
                        str10 = str8;
                        length = i2;
                        str13 = str2;
                        str11 = str3;
                        str12 = str4;
                        split = strArr;
                    }
                }
                str8 = str10;
                str3 = str11;
                str4 = str12;
                str2 = str13;
                str6 = str14;
                str5 = str15;
                str7 = str9;
                i++;
                str15 = str5;
                str14 = str6;
                str9 = str7;
                str10 = str8;
                length = i2;
                str13 = str2;
                str11 = str3;
                str12 = str4;
                split = strArr;
            }
            return jSONObject;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    private JSONArray l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (str.contains(";")) {
            for (String str2 : str.split(";")) {
                JSONObject k2 = k(str2);
                if (k2 != null) {
                    arrayList.add(k2);
                }
            }
        } else {
            JSONObject k3 = k(str);
            if (k3 != null) {
                arrayList.add(k3);
            }
        }
        return new JSONArray((Collection) arrayList);
    }

    private JSONArray m(String str) {
        if (str == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            while (true) {
                JSONObject jSONObject = new JSONObject();
                int indexOf = str.indexOf("index:");
                int indexOf2 = str.indexOf(",pts_diff:");
                if (indexOf < 0 || indexOf2 < 0 || indexOf >= indexOf2) {
                    break;
                }
                jSONObject.put("index", Integer.parseInt(str.substring(indexOf + 6, indexOf2)));
                String substring = str.substring(indexOf2);
                int indexOf3 = substring.indexOf(",drop_dur:");
                if (indexOf3 < 0 || 10 >= indexOf3) {
                    break;
                }
                jSONObject.put("pts_diff", Long.parseLong(substring.substring(10, indexOf3)));
                String substring2 = substring.substring(indexOf3);
                int indexOf4 = substring2.indexOf(",key:");
                if (indexOf4 < 0 || 10 >= indexOf4) {
                    break;
                }
                jSONObject.put("drop_dur", Long.parseLong(substring2.substring(10, indexOf4)));
                String substring3 = substring2.substring(indexOf4);
                int indexOf5 = substring3.indexOf(",index:");
                if (indexOf5 == -1) {
                    if (substring3.length() != 0) {
                        String substring4 = substring3.substring(5);
                        jSONObject.put("key_frame", Integer.parseInt(substring4));
                        arrayList.add(jSONObject);
                        Log.i("VideoLiveManager", "key: " + substring4);
                    }
                } else {
                    if (5 >= indexOf5) {
                        break;
                    }
                    jSONObject.put("key_frame", Integer.parseInt(substring3.substring(5, indexOf5)));
                    arrayList.add(jSONObject);
                    str = substring3.substring(indexOf5 + 1);
                }
            }
            return new JSONArray((Collection) arrayList);
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private void d(com.ss.videoarch.a.a_.c cVar) {
        String stringOption = this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_RES_HEADERS);
        if (stringOption == null) {
            return;
        }
        for (String str : stringOption.split("\r\n")) {
            if (str.startsWith("X-Server-Ip: ")) {
                cVar.aG = str.split(": ", 2)[1];
            } else if (str.startsWith("Via: ")) {
                cVar.aH = str.split(": ", 2)[1];
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02ca, code lost:
    
        if (r9 == 0) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if (r6.equals("tcp") == false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void n(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 1264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.i.n(java.lang.String):void");
    }

    public static boolean b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        int min = Math.min(split.length, split2.length);
        int i = 0;
        for (int i2 = 0; i2 < min; i2++) {
            i = split[i2].length() - split2[i2].length();
            if (i != 0 || (i = split[i2].compareTo(split2[i2])) != 0) {
                break;
            }
        }
        return i == 0 ? split.length - split2.length > 0 : i > 0;
    }

    public boolean O() {
        boolean z = false;
        boolean z2 = (!this.bT.equals("flv") || this.aP || TextUtils.isEmpty(this.bt)) ? false : true;
        if (this.bX.equals("tcp") || ((this.bX.equals("quic") || this.bX.equals("quicu")) && this.ho == 1 && b(this.t.cj, this.hp))) {
            z = z2;
        }
        if (!z) {
            String str = "proxy not support format: " + this.bT + ", protocol: " + this.bX + ", liveio support quic: " + this.ho + " ,abr: " + this.aP + ", session id invalid: " + TextUtils.isEmpty(this.bt) + ", liveio version: " + this.t.cj;
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", str);
            this.t.ch = str;
        }
        return z;
    }

    private String a(String str, String str2, String str3, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "prepareProxy play url: " + str + ", host: " + str3 + ", ip: " + str2);
        if (this.gq == 1 && this.gs == 1) {
            this.t.cj = com.ss.videoarch.live.h.a().b(AVMDLDataLoader.KeyIsSetAlogFuncPtr);
        }
        if (O() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str3)) {
            boolean z = !TextUtils.isEmpty(str2) ? !com.ss.videoarch.a.d_.a.a(str2) : false;
            String a2 = com.ss.videoarch.a.d_.a.a(str, str3, z);
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "prepareProxy proxy url: " + a2);
            if (this.gt == 1 && (this.bX.equals("quic") || this.bX.equals("quicu"))) {
                this.gt = 0;
            }
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "enable liveio:" + this.gq + " enable liveio play:" + this.gs + " enable p2p: " + this.gt);
            if (this.gq == 1 && this.gs == 1) {
                return a(a2, str2, map2, z);
            }
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "live mdl enable_from_sdk:" + this.Y + " enable_from_app:" + com.ss.videoarch.a.b_.c.a().a(AVMDLDataLoader.KeyIsLiveLoaderEnable) + " is_running:" + com.ss.videoarch.a.b_.c.a().b());
            if (this.Y == 1 && com.ss.videoarch.a.b_.c.a().a(AVMDLDataLoader.KeyIsLiveLoaderEnable) == 1 && !com.ss.videoarch.a.d_.a.b(str2) && com.ss.videoarch.a.b_.c.a().b() && this.Z) {
                if (this.bP != -1) {
                    com.ss.videoarch.a.b_.c.a().a(59, this.bP);
                }
                this.aa = true;
                a(new n(this, this.bt, false));
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setup mdl play cache sync runner of :" + this.bt);
                String a3 = com.ss.videoarch.a.b_.c.a().a(a2, Boolean.valueOf(this.Z));
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "proxyUrl: " + a3);
                if (a3 != null && !a3.isEmpty()) {
                    map2.put("Stream-Type", "live");
                    String str4 = this.bt;
                    if (str4 != null) {
                        map2.put("X-Tt-Traceid", str4);
                    }
                    if (str2 != null && !str2.equals(SchedulerSupport.NONE)) {
                        if (str2.startsWith("[")) {
                            str2 = str2.substring(1, str2.length() - 1);
                        }
                        map2.put("X-Given-IPs", str2);
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (a3 != null) {
                            jSONObject.put("url", a3);
                        }
                        if (str2 != null) {
                            jSONObject.put("ip", str2);
                        }
                        String str5 = this.bt;
                        if (str5 != null) {
                            jSONObject.put("traceId", str5);
                        }
                        com.ss.videoarch.a.b_.c.a().a(AVMDLDataLoader.KeyIsLiveSetPrepareTask, jSONObject.toString());
                    } catch (Exception unused) {
                        com.ss.videoarch.a.a_.d.c("VideoLiveManager", "set play info to mdl failed");
                    }
                    return a3;
                }
            }
        }
        return null;
    }

    private String a(String str, String str2, Map<String, String> map, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (!this.gp) {
            this.t.ch = "liveio protocol register fail";
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "liveio protocol register fail");
            return null;
        }
        if (!com.ss.videoarch.live.h.a().d()) {
            this.t.ch = "liveio not running";
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "liveio not running");
            return null;
        }
        String a2 = com.ss.videoarch.live.h.a().a(str);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        String str3 = this.bt;
        if (str3 != null) {
            if (this.hb != -1) {
                this.hc = this.bt + "." + this.hb;
            } else {
                this.hc = str3;
            }
            map2.put("X-Session-ID", this.hc);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (str2 != null && !str2.equals(SchedulerSupport.NONE)) {
                if (z) {
                    str2 = String.format("[%s]", str2);
                }
                jSONObject.put("given_ips", str2);
            }
            jSONObject.put("url", str);
            jSONObject.put("http_is_enable_prepare", this.gu);
            jSONObject.put("is_pcdn", this.gt);
            jSONObject.put("is_pcdn_up", this.gw);
            jSONObject.put("ab_group_id", this.gx);
            jSONObject.put("pcdn_io_type", this.gZ);
            jSONObject.put("fastopen", this.dv);
            if (this.bX.equals("quicu")) {
                jSONObject.put("suggest_protocol", "quic");
            } else {
                jSONObject.put("suggest_protocol", this.bX);
            }
            jSONObject.put("is_freeflow", this.gv);
            jSONObject.put("task_start_time", System.currentTimeMillis());
            jSONObject.put("is_low_latency_flv", this.dx);
            jSONObject.put("ttnet_nqe_info", this.t.aq);
            com.ss.videoarch.live.h.a().a(this.hc, jSONObject.toString());
            this.gr = true;
            this.t.cf = 1;
            if (this.gt == 1) {
                this.t.cg = 1;
            }
            a(new n(this, this.hc, true));
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setup liveio play cache sync runner of :" + this.hc);
            return a2;
        } catch (Exception unused) {
            com.ss.videoarch.a.a_.d.c("VideoLiveManager", "prepare play info to liveio failed");
            this.t.ch = "liveio prepare fail";
            return null;
        }
    }

    private String a(String str, String str2, String str3) {
        if (!str.equals("")) {
            str = str + "&";
        }
        return ((str + str2) + "=") + str3;
    }

    private void aV() {
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FRAMES_DROP, this.cj);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_FIND_UNNECESSARY_STREAM, this.cx);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_AVPH_DNS_PARSE, this.ck);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AVPH_DNS_PARSE_TIMEOUT, this.cl);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_PROBESIZE, this.cm);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_MAXDURATION, this.cn);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_PROBESIZE, this.co);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_MAXDURATION, this.cp);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_OPEN_VIDEO_FIRST, this.cq);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_MAX_AV_DIFF, this.cr);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUTO_REOPEN, this.ct);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUTO_EXIT, this.cs);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_VIDEO_DIFF_THRESHOLD, this.cu);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_READ_RETRY_COUNT, this.cv);
        this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_READ_ERROR_EXIT, this.cw);
        String str = new String();
        String str2 = new String();
        if (this.cd.equals("only_audio=1")) {
            str = a(str, "only_audio", "1");
        }
        if (this.cc.equals("only_video=1")) {
            str2 = a(str2, "only_video", "1");
        }
        this.E.setStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_QUERY, str);
        this.E.setStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, str2);
        String str3 = this.dF;
        if (str3 != null) {
            this.E.setStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_AVPH_PARAMS, str3);
        }
    }

    private String c(String str, String str2) {
        String replaceAll;
        if (this.hh == 0 || str.isEmpty() || !TextUtils.equals(this.bX, "quic") || com.ss.videoarch.a.d_.a.a(str)) {
            return null;
        }
        if (this.bZ.equals("tls")) {
            this.bX = "tls";
            replaceAll = str2.replaceAll("httpq", "https");
        } else {
            this.bX = "tcp";
            replaceAll = str2.replaceAll("httpq", "http");
        }
        String a2 = a(replaceAll, "");
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "QuicIPv6Degrade, fallbackURL: " + a2);
        this.aL = a2;
        this.t.f("ipv6 degrade");
        this.t.cT = 1;
        this.t.a(this.bU, this.bX, this.bV);
        return a2;
    }

    private void aW() {
        if (this.hJ == null || !TextUtils.equals(this.bX, "quicu")) {
            return;
        }
        int i = 1;
        if (this.hJ.has("quicuDegradeQuic") && this.hJ.optInt("quicuDegradeQuic", 0) == 1) {
            this.bX = "quic";
            this.t.f("network");
            Log.d("VideoLiveManager", "quicu prepare degrade to quic");
            return;
        }
        if (this.hJ.has("audioTimeout")) {
            this.ej = this.hJ.optInt("audioTimeout", 0);
            Log.d("VideoLiveManager", "get audio timeout from QuicuNetworkDegrade: " + this.ej);
        } else {
            i = 0;
        }
        if (this.hJ.has("videoTimeout")) {
            this.ek = this.hJ.optInt("videoTimeout", 0);
            i += 2;
            Log.d("VideoLiveManager", "get video timeout from QuicuNetworkDegrade: " + this.ek);
        }
        if (this.hJ.has("demuxerSynDuration")) {
            this.en = this.hJ.optInt("demuxerSynDuration", 0);
        }
        if (this.hJ.has("durationCache")) {
            this.eo = this.hJ.optInt("durationCache", 0);
        }
        this.t.bg = this.ej;
        this.t.bh = this.ek;
        this.t.bi = i;
    }

    private void a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            return;
        }
        if (this.bX.equals("quic") || this.bX.equals("quicu")) {
            map2.put("suggest_protocol", "quic");
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_VERSION, this.dQ);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY, this.dO ? 1 : 0);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_MTU_DISCOVERY, this.dS);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, this.dR);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT, this.ea);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSIONS, this.eb);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSION_TIME_MS, this.ec);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSIONS, this.ed);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSION_TIME_MS, this.ee);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY, this.ef);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MIN_RECEIVED_BEFORE_ACK_DECIMATION, this.eg);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO, this.dT);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_WILLING_AND_ABLE_TO_WRITE, this.dU);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_PROCESS_TIMER, this.dV);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_TIMEOUT, this.dW);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_MODE, this.dX);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_STREAM_FIN_AND_RST, this.dY);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_TIMER_VERSION, this.dZ);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, this.eQ);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE, this.bX.equals("quicu") ? 1 : 0);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SESSION_RECEIVED_WINDOW, this.eh);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_STREAM_RECEIVED_WINDOW, this.ei);
            String str = this.dE;
            if (str != null) {
                this.E.setStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PARAMS, str);
            }
            int i = 0;
            if (!TextUtils.isEmpty(this.t.aq) && !TextUtils.equals(SchedulerSupport.NONE, this.t.aq) && TextUtils.equals("quicu", this.bX)) {
                try {
                    Log.d("VideoLiveManager", "quicu prepare, TTNET: " + this.t.aq);
                    JSONObject jSONObject = new JSONObject(this.t.aq);
                    if (jSONObject.has("net_effective_connection_type")) {
                        String optString = jSONObject.optString("net_effective_connection_type", "0");
                        Log.d("VideoLiveManager", "quicu prepare level:" + optString);
                        if (!TextUtils.isEmpty(optString) && !TextUtils.equals("0", optString)) {
                            JSONObject jSONObject2 = new JSONObject(this.el);
                            JSONObject jSONObject3 = new JSONObject(this.em);
                            if (jSONObject2.has(optString)) {
                                this.ej = jSONObject2.getInt(optString);
                                Log.d("VideoLiveManager", "quicu prepare new mAudioTimeout:" + this.ej);
                                i = 1;
                            }
                            if (jSONObject3.has(optString)) {
                                this.ek = jSONObject3.getInt(optString);
                                Log.d("VideoLiveManager", "quicu prepare new mVideoTimeout:" + this.ek);
                                i = 2;
                            }
                        }
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            this.t.bd = this.dR;
            this.t.bc = this.dN ? 1 : 0;
            this.t.be = this.dT;
            this.t.bf = this.dZ;
            this.t.bg = this.ej;
            this.t.bh = this.ek;
            this.t.bi = i;
        }
        aW();
    }

    public String P() {
        com.ss.videoarch.a.c cVar = this.y;
        if (cVar == null) {
            return "NONE";
        }
        String str = (String) ZeusTransformUtils.preCheckCast(cVar.a("network_type", "NONE"), String.class, "com.byted.broadcast.lite");
        return (TextUtils.isEmpty(str) || str.equals("NONE")) ? str : str.toUpperCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x046a A[Catch: Exception -> 0x0d48, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x049a A[Catch: Exception -> 0x0d48, TRY_ENTER, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x04f1 A[Catch: Exception -> 0x0d48, TRY_ENTER, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0516 A[Catch: Exception -> 0x0d48, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0528 A[Catch: Exception -> 0x0d48, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0553 A[Catch: Exception -> 0x0d48, TRY_ENTER, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0593 A[Catch: Exception -> 0x0d48, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0673 A[Catch: Exception -> 0x0d48, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0701 A[Catch: Exception -> 0x0d48, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0812 A[Catch: Exception -> 0x0d48, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0bd3 A[Catch: Exception -> 0x0d48, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0bfd  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0c07 A[Catch: Exception -> 0x0d48, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0bff  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0c4f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0ca4  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0ccb  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0cd4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0cd5  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0ca8  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0c7f A[Catch: Exception -> 0x0d48, TRY_LEAVE, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0b70 A[Catch: Exception -> 0x0d48, TryCatch #2 {Exception -> 0x0d48, blocks: (B:112:0x0466, B:114:0x046a, B:116:0x0476, B:117:0x048d, B:120:0x049a, B:122:0x049e, B:123:0x04b3, B:125:0x04b8, B:126:0x04cd, B:128:0x04d2, B:129:0x04e7, B:132:0x04f1, B:134:0x04f6, B:135:0x050b, B:136:0x0512, B:138:0x0516, B:141:0x051e, B:142:0x051c, B:143:0x0523, B:145:0x0528, B:147:0x0530, B:149:0x0538, B:151:0x0540, B:152:0x0547, B:155:0x0553, B:157:0x0569, B:158:0x0572, B:160:0x0576, B:161:0x0589, B:163:0x0593, B:165:0x059d, B:166:0x05b2, B:168:0x05b6, B:169:0x05cb, B:171:0x05cf, B:172:0x05e4, B:174:0x05e8, B:175:0x05fd, B:177:0x0605, B:179:0x060f, B:180:0x0623, B:182:0x0627, B:183:0x063b, B:185:0x063f, B:186:0x0653, B:188:0x0657, B:189:0x066b, B:191:0x0673, B:193:0x0677, B:195:0x0681, B:197:0x068a, B:199:0x0694, B:203:0x06e3, B:204:0x06ec, B:205:0x06fc, B:207:0x0701, B:209:0x0705, B:211:0x070a, B:212:0x0723, B:214:0x073d, B:215:0x0743, B:217:0x0749, B:219:0x075d, B:220:0x0761, B:222:0x0769, B:224:0x0778, B:227:0x0792, B:228:0x07bc, B:229:0x07de, B:231:0x080a, B:233:0x0812, B:235:0x088c, B:236:0x088f, B:239:0x08c6, B:241:0x08d1, B:242:0x08f0, B:244:0x08f8, B:245:0x0917, B:247:0x091f, B:253:0x0939, B:254:0x093c, B:256:0x0944, B:257:0x0963, B:259:0x096f, B:260:0x0980, B:262:0x0985, B:263:0x099e, B:267:0x09b6, B:268:0x09d1, B:391:0x09e9, B:388:0x09fd, B:271:0x0a0a, B:273:0x0a10, B:275:0x0a15, B:276:0x0a1d, B:278:0x0a22, B:279:0x0a2a, B:281:0x0a2f, B:291:0x0ab1, B:293:0x0ab7, B:294:0x0ade, B:296:0x0ae3, B:297:0x0b05, B:298:0x0ac3, B:300:0x0ac9, B:302:0x0acf, B:303:0x0adb, B:304:0x0b6a, B:305:0x0bce, B:307:0x0bd3, B:309:0x0bd7, B:312:0x0c00, B:314:0x0c07, B:316:0x0c2c, B:318:0x0c4a, B:321:0x0c51, B:365:0x0c7f, B:368:0x0a92, B:369:0x0b16, B:372:0x0b1d, B:374:0x0b23, B:375:0x0b40, B:376:0x0b2f, B:378:0x0b35, B:379:0x0b51, B:395:0x09de, B:398:0x0b70, B:400:0x0b89, B:401:0x0bb2, B:402:0x0b8e, B:419:0x0720, B:421:0x06cf, B:383:0x09e1, B:249:0x0924, B:381:0x09d6, B:386:0x09ec, B:283:0x0a33, B:285:0x0a3b, B:286:0x0a66, B:288:0x0a6e), top: B:111:0x0466, inners: #1, #4, #7, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0d64  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0d6a  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 3442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.i.a(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static boolean Q() {
        if (Build.VERSION.SDK_INT >= 23) {
            return Process.is64Bit();
        }
        return false;
    }

    public String a(String str, boolean z) {
        List<String> list;
        String str2;
        if (this.hg != 1) {
            return str;
        }
        if ((!TextUtils.equals(this.bX, "quic") && !TextUtils.equals(this.bX, "quicu") && !TextUtils.equals(this.bX, "h2q") && !TextUtils.equals(this.bX, "h2qu")) || com.ss.videoarch.a.d_.a.a(str)) {
            return str;
        }
        if (z) {
            list = this.eA;
        } else {
            list = this.eB;
        }
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (com.ss.videoarch.a.d_.a.a(str2)) {
                    com.ss.videoarch.a.a_.d.b("VideoLiveManager", "quic not support ipv6: " + str + ", fallback ipv4: " + str2);
                    break;
                }
                it.remove();
            }
        }
        str2 = str;
        return TextUtils.equals(str2, str) ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean aX() {
        String a2;
        String a3 = this.D.a();
        if (this.bR == -1) {
            int i = 0;
            while (true) {
                if (i >= com.ss.videoarch.a.f_.a.length) {
                    break;
                }
                if (com.ss.videoarch.a.f_.a[i].equals(a3)) {
                    this.bR = i;
                    break;
                }
                i++;
            }
        }
        int i2 = this.bR + 1;
        while (i2 < com.ss.videoarch.a.f_.a.length && !this.D.d(com.ss.videoarch.a.f_.a[i2])) {
            i2++;
        }
        if (i2 >= com.ss.videoarch.a.f_.a.length) {
            return false;
        }
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "abrDegradeResolution, resolution: " + com.ss.videoarch.a.f_.a[i2] + ", auto defalut resolution: " + this.D.a());
        if (this.D.a().equals(com.ss.videoarch.a.f_.a[i2]) || (a2 = this.D.a(com.ss.videoarch.a.f_.a[i2], this.bT, this.bS)) == null) {
            return false;
        }
        String str = this.aL;
        this.aL = a2;
        this.bR = i2;
        this.D.e(com.ss.videoarch.a.f_.a[i2]);
        this.t.aA = com.ss.videoarch.a.f_.a[i2];
        bb();
        this.t.a(str, this.aL, "auto_" + this.t.aB + "_to_" + this.bQ, -100015);
        this.t.c(this.aL);
        this.bS = "main";
        this.aN = 0;
        n(a2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean aY() {
        String a2;
        if (this.bQ == "ld") {
            return false;
        }
        if (this.bR == -1) {
            int i = 0;
            while (true) {
                if (i >= com.ss.videoarch.a.f_.a.length) {
                    break;
                }
                if (com.ss.videoarch.a.f_.a[i].equals(this.bQ)) {
                    this.bR = i;
                    break;
                }
                i++;
            }
        }
        int i2 = this.bR + 1;
        while (i2 < com.ss.videoarch.a.f_.a.length && !this.D.d(com.ss.videoarch.a.f_.a[i2])) {
            i2++;
        }
        if (i2 >= com.ss.videoarch.a.f_.a.length || (a2 = this.D.a(com.ss.videoarch.a.f_.a[i2], this.bT, this.bS)) == null) {
            return false;
        }
        String str = this.aL;
        this.aL = a2;
        this.bR = i2;
        bb();
        com.ss.videoarch.a.a_.b bVar = this.t;
        String str2 = com.ss.videoarch.a.f_.a[i2];
        this.bQ = str2;
        bVar.av = str2;
        this.t.a(str, this.aL, "auto_" + this.t.aB + "_to_" + this.bQ, -100015);
        com.ss.videoarch.a.b bVar2 = this.w;
        if (bVar2 != null) {
            bVar2.onResolutionDegrade(this.bQ);
        }
        this.t.c(this.aL);
        this.aN = 0;
        n(a2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean aZ() {
        if (TextUtils.isEmpty(this.bQ)) {
            return false;
        }
        if (this.bQ.equals("auto") && this.D.k() == 2) {
            String a2 = this.D.a();
            if (TextUtils.isEmpty(a2)) {
                return false;
            }
            return a2.equals("origin");
        }
        return this.bQ.equals("origin");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i) {
        if (this.bS.equals("main")) {
            String a2 = this.D.a(this.bQ.equals("auto") ? this.D.a() : this.bQ, "flv", "backup");
            if (!TextUtils.isEmpty(a2)) {
                ba();
                this.t.k();
                T();
                this.cE = true;
                this.t.a(this.aL, a2, "main_to_backup", i);
                this.t.c(a2);
                this.aL = a2;
                this.bS = "backup";
                as();
                aw();
                this.B.d();
                aT();
                this.gn = System.currentTimeMillis();
                this.eD = true;
                n(a2);
                this.aN = 0;
                return true;
            }
        } else if (this.bS.equals("backup")) {
            String a3 = this.D.a(this.bQ.equals("auto") ? this.D.a() : this.bQ, "flv", "main");
            if (!TextUtils.isEmpty(a3)) {
                ba();
                this.t.k();
                T();
                this.cE = true;
                this.t.a(this.aL, a3, "backup_to_main", i);
                this.t.c(a3);
                this.aL = a3;
                this.bS = "main";
                as();
                aw();
                this.B.d();
                aT();
                this.gn = System.currentTimeMillis();
                this.eD = true;
                n(a3);
                this.aN = 0;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(int i) {
        String str;
        if (this.cQ != 2 || (str = this.D.g("h264").a) == null) {
            return false;
        }
        ba();
        this.t.k();
        T();
        this.cE = true;
        this.t.c(str);
        this.t.a(this.aL, str, "bytevc1_to_h264", i);
        this.aL = str;
        this.cQ = 1;
        this.t.U = "h264";
        if (this.an != 1 && this.da == 1) {
            this.an = 1;
            this.aA = 0;
            this.E.setIntOption(59, 1);
            this.t.f(this.an == 1);
        }
        aT();
        this.gn = System.currentTimeMillis();
        n(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(int i) {
        if (this.aL == null) {
            return false;
        }
        if (!TextUtils.equals(this.bX, "quic") && !TextUtils.equals(this.bX, "quicu") && !TextUtils.equals(this.bX, "h2q") && !TextUtils.equals(this.bX, "h2") && !TextUtils.equals(this.bX, "h2qu")) {
            return false;
        }
        switch (i) {
            case -499499:
            case -499495:
            case -499494:
                if (!TextUtils.isEmpty(this.ca) && !TextUtils.equals(this.ca, SchedulerSupport.NONE) && !TextUtils.isEmpty(this.bZ) && !TextUtils.equals(this.bZ, SchedulerSupport.NONE)) {
                    Log.d("VideoLiveManager", "Protocol downgrading: from " + this.aL + " to " + this.ca + ", protocol: " + this.bZ);
                    try {
                        new URI(this.ca);
                        String replaceAll = this.ca.replaceAll(":(\\d+)/", "/");
                        ba();
                        this.t.k();
                        T();
                        this.cE = true;
                        if (replaceAll != null) {
                            this.bX = this.bZ;
                            this.t.i();
                            this.t.c(replaceAll);
                            this.t.a(this.aL, replaceAll, "protocol_downgrade", i);
                            this.aL = replaceAll;
                            aQ();
                            aT();
                            this.gn = System.currentTimeMillis();
                            n(this.aL);
                        }
                        return true;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        Log.w("VideoLiveManager", "Protocol downgrading: Parse mOriginURL Error! mOriginURL: " + this.ca);
                    }
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(int i) {
        String replaceAll;
        String str = this.aL;
        if (str == null || !str.startsWith("httpk") || (replaceAll = this.aL.replaceAll("httpk", "http").replaceAll(":(\\d+)/", "/")) == null) {
            return false;
        }
        ba();
        this.t.k();
        T();
        this.cE = true;
        this.t.c(replaceAll);
        this.t.a(this.aL, replaceAll, "httpk_to_http", i);
        this.aL = replaceAll;
        this.bX = "tcp";
        aQ();
        aT();
        this.gn = System.currentTimeMillis();
        n(this.aL);
        return true;
    }

    private void o(String str) {
        com.ss.videoarch.a.a_.b bVar;
        if (this.dB != 1 || Looper.myLooper() == Looper.getMainLooper() || (bVar = this.t) == null) {
            return;
        }
        bVar.m(str);
    }

    private String b(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str4 = str2 + "=" + str3;
        int indexOf = str.indexOf("?");
        if (indexOf == -1) {
            str4 = "?" + str4;
        } else if (indexOf != str.length() - 1) {
            str4 = "&" + str4;
        }
        return str + str4;
    }

    private String a(String str, long j2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.dA)) {
            return null;
        }
        String str2 = this.dA + "." + j2;
        this.t.z = str2;
        return !str.contains("_session_id") ? b(str, "_session_id", str2) : str;
    }

    private String c(String str, String str2, String str3) {
        return str + "&" + str2 + "=" + str3;
    }

    public void R() {
        if ((this.aO || this.cE) && this.cA == 1) {
            if (this.cC != -1) {
                this.t.a((int) (System.currentTimeMillis() - this.cC), 0, false, false);
            }
            if (this.cD != -1) {
                this.t.a((int) (System.currentTimeMillis() - this.cD), 0, true, false);
            }
        }
    }

    public JSONObject S() {
        return this.D.a(this.bS);
    }

    public void T() {
        if (this.cE || this.aO) {
            return;
        }
        if (this.cB == 0 || this.M == null) {
            this.cD = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME, -1L);
            this.cC = this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_RENDER_TIME, -1L);
        }
    }

    public void U() {
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setupTextureRender");
        TextureRenderManager manager = TextureRenderManager.getManager();
        this.L = manager;
        if (manager == null) {
            this.N = 0;
            this.O = 0;
            this.n = 0;
            com.ss.videoarch.a.a_.d.d("VideoLiveManager", "couldn't get rendererManager");
            return;
        }
        V();
        final EffectConfig effectConfig = new EffectConfig();
        effectConfig.setOpenSharpen(this.n == 1);
        effectConfig.setOpenSR(this.O == 1);
        if (this.o == 1) {
            effectConfig.setEffectOpen(10, 1);
        }
        if (this.p == 1) {
            effectConfig.setEffectOpen(2, 1);
        }
        final Bundle bundle = new Bundle();
        if (!this.L.isEffectAvailable(effectConfig, 1)) {
            if (this.O == 1 && this.c == 0) {
                JSONObject jSONObject = this.gO;
                if (jSONObject != null) {
                    this.S = jSONObject.optInt("SRAlgType");
                    this.gj = this.gO.optInt("ShorterSideUpperBound");
                    this.gk = this.gO.optInt("LongerSideUpperBound");
                    if (this.gO.has("SROpenMaliSync")) {
                        this.X = this.gO.optBoolean("SROpenMaliSync");
                    }
                }
                bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 5);
                bundle.putInt(TextureRenderKeys.KEY_IS_ACTION, 21);
                bundle.putInt(TextureRenderKeys.KEY_SR_ALG_TYPE, this.S);
                bundle.putInt(TextureRenderKeys.KEY_SR_ALG_MAX_SIZE_WIDTH, this.gj);
                bundle.putInt(TextureRenderKeys.KEY_SR_ALG_MAX_SIZE_HEIGHT, this.gk);
                bundle.putString(TextureRenderKeys.KEY_KERNEL_BIN_PATH, this.T);
                bundle.putString(TextureRenderKeys.KEY_OCL_MODLE_NAME, this.U);
                bundle.putString(TextureRenderKeys.KEY_DSP_MODLE_NAME, this.V);
                bundle.putBoolean(TextureRenderKeys.KEY_SR_IS_MALI_SYNC, this.X);
            }
            if (this.n == 1) {
                JSONObject jSONObject2 = this.gN;
                if (jSONObject2 != null) {
                    if (jSONObject2.has("Amount")) {
                        this.gJ = (float) this.gN.optDouble("Amount");
                    }
                    if (this.gN.has("EdgeWeightGamma")) {
                        this.gL = (float) this.gN.optDouble("EdgeWeightGamma");
                    }
                    if (this.gN.has("OverRatio")) {
                        this.gK = (float) this.gN.optDouble("OverRatio");
                    }
                    if (this.gN.has("SceneMode")) {
                        this.gM = this.gN.optInt("SceneMode");
                    }
                    if (this.gN.has("PowerLevel")) {
                        this.gI = this.gN.optInt("PowerLevel");
                    }
                }
                bundle.putInt(TextureRenderKeys.KEY_IS_ACTION, 21);
                bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 1);
                bundle.putInt(TextureRenderKeys.KEY_IS_MAX_WIDTH, this.gG);
                bundle.putInt(TextureRenderKeys.KEY_IS_MAX_HEIGHT, this.gH);
                bundle.putInt(TextureRenderKeys.KEY_IS_POWER_LEVEL, this.gI);
            }
            if (!this.gC.isShutdown()) {
                this.gC.submit(new Runnable() { // from class: com.ss.videoarch.a.i.4
                    @Override // java.lang.Runnable
                    public void run() {
                        VideoSurface genAvaiableSurface = i.this.L.genAvaiableSurface(effectConfig, 1);
                        if (genAvaiableSurface != null) {
                            if (i.this.O == 1 && i.this.c == 0) {
                                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "init sr");
                                genAvaiableSurface.setEffect(bundle);
                            }
                            if (i.this.n == 1) {
                                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "init sharpen");
                                genAvaiableSurface.setEffect(bundle);
                                genAvaiableSurface.setFloatOption(11, i.this.gJ);
                                genAvaiableSurface.setFloatOption(12, i.this.gK);
                                genAvaiableSurface.setFloatOption(13, i.this.gL);
                                genAvaiableSurface.setIntOption(17, i.this.gM);
                                genAvaiableSurface.setIntOption(14, -1);
                            }
                            genAvaiableSurface.release();
                        }
                    }
                });
            }
            this.hd = true;
        }
        if (!this.hd) {
            this.M = this.L.genAvaiableSurface(effectConfig, 1);
        } else {
            EffectConfig effectConfig2 = new EffectConfig();
            if (this.o == 1) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setEffectOpen gaussian blur");
                effectConfig2.setEffectOpen(10, 1);
            }
            if (this.p == 1) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "setEffectOpen lut filter");
                effectConfig2.setEffectOpen(2, 1);
            }
            this.M = this.L.genAvaiableSurface(effectConfig2, 1);
        }
        if (this.M == null) {
            this.N = 0;
            this.O = 0;
            this.n = 0;
            this.W = this.L.getTextureError();
            com.ss.videoarch.a.a_.d.d("VideoLiveManager", "genOffscreenSurface failed = " + this.W);
            return;
        }
        while (!this.he.isEmpty()) {
            Bundle bundle2 = (Bundle) ZeusTransformUtils.preCheckCast(this.he.poll(), Bundle.class, "com.byted.broadcast.lite");
            if (bundle2 != null) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "init effect: " + bundle2.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE));
                this.M.setEffect(bundle2);
            }
        }
        this.M.ignoreSRResolutionCheck(true);
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "get texture surface = " + this.M);
        W();
    }

    public void V() {
        TextureRenderLog.setOnLogListener(new TextureRenderLog.OnLogListener() { // from class: com.ss.videoarch.a.i.5
            @Override // com.ss.texturerender.TextureRenderLog.OnLogListener
            public int log(String str, String str2) {
                com.ss.videoarch.a.a_.d.b(str, str2);
                i.this.w.onReportALog(4, str2);
                return 0;
            }
        });
    }

    public void W() {
        this.M.setOnDrawFrameListener(new VideoSurface.OnDrawFrameListener() { // from class: com.ss.videoarch.a.i.6
            @Override // com.ss.texturerender.VideoSurface.OnDrawFrameListener
            public void onDraw(long j2) {
                Surface renderSurface = i.this.M.getRenderSurface();
                if (i.this.w != null) {
                    i.this.w.onTextureRenderDrawFrame(renderSurface);
                }
                if (i.this.E == null) {
                    return;
                }
                if (i.this.cB == 1) {
                    if (i.this.cD != -1) {
                        long currentTimeMillis = System.currentTimeMillis() - i.this.cD;
                        if (currentTimeMillis >= i.cy) {
                            if (!i.this.gS) {
                                i.this.t.a(currentTimeMillis, i.cy, true, true);
                                i.this.w.onVideoRenderStall((int) currentTimeMillis);
                            } else {
                                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "last is backgroud, not report render stall");
                                i.this.gS = false;
                            }
                        }
                    }
                    i.this.cD = System.currentTimeMillis();
                }
                if (!i.this.gi) {
                    if (!i.this.ae && i.this.E.getLongOption(77, -1L) != -1 && i.this.E.getLongOption(77, -1L) != 0) {
                        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "ondraw first frame");
                        i.this.ae = true;
                        i.this.t.a(0L, i.this.cT);
                        i.this.t.a();
                        i.this.w.onFirstFrame(true);
                        i.this.t.bU = System.currentTimeMillis();
                        if (i.this.aW && i.this.aP && i.this.aQ.equals("abr_bb_4live") && i.this.bQ.equals("auto") && i.this.aV > 0 && !i.this.aX) {
                            i.this.bc();
                        }
                    }
                } else if (!i.this.gh && i.this.E.getLongOption(77, -1L) != -1 && i.this.E.getLongOption(77, -1L) != 0) {
                    com.ss.videoarch.a.a_.d.b("VideoLiveManager", "ondraw first frame, not report");
                    i.this.gh = true;
                    i.this.t.bU = System.currentTimeMillis();
                }
                i.this.t.m();
            }
        });
        this.M.setOnErrorListener(new VideoSurface.OnErrorListener() { // from class: com.ss.videoarch.a.i.7
            @Override // com.ss.texturerender.VideoSurface.OnErrorListener
            public void onError(int i) {
                i.this.t.af = i;
                if (i.this.f1310e == 1) {
                    i.this.a(75, 0);
                }
                i.this.a(87, 0);
            }
        });
    }

    public boolean X() {
        VideoSurface videoSurface = this.M;
        return videoSurface != null && videoSurface.getIntOption(6) == 1;
    }

    public boolean Y() {
        VideoSurface videoSurface = this.M;
        return videoSurface != null && videoSurface.getIntOption(15) == 1;
    }

    public boolean Z() {
        VideoSurface videoSurface = this.M;
        return videoSurface != null && videoSurface.getIntOption(19, 10) == 1;
    }

    public boolean aa() {
        VideoSurface videoSurface = this.M;
        return videoSurface != null && videoSurface.getIntOption(19, 2) == 1;
    }

    public VideoSurface ab() {
        return this.M;
    }

    public void ac() {
        if (this.L == null) {
            return;
        }
        if (this.M != null) {
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "release texturesurface");
            if (this.J != null) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "release extraRenderSurface");
                this.M.setExtraRenderSurface(this.J, 2);
            }
            this.M.release();
            this.M = null;
            this.J = null;
        }
        this.L = null;
    }

    public void c(Surface surface) {
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "destroy surface: " + surface + ", mSurface: " + this.I);
        this.w.onReportALog(4, "destroy surface: " + surface + ", mSurface: " + this.I);
        Surface surface2 = this.I;
        if (surface2 == surface || surface2 == null) {
            VideoSurface videoSurface = this.M;
            if (videoSurface != null && this.L != null) {
                videoSurface.updateRenderSurface(null);
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "destroySurface texturerender surface");
                this.w.onReportALog(4, "destroySurface texturerender surface");
            } else {
                MediaPlayer mediaPlayer = this.E;
                if (mediaPlayer != null) {
                    mediaPlayer.setSurface(null);
                }
            }
            this.I = null;
            return;
        }
        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "doesn't destroySurface");
        this.w.onReportALog(4, "doesn't destroySurface");
    }

    public boolean b(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        com.ss.videoarch.a.c cVar = this.y;
        if (cVar != null) {
            arrayList = (ArrayList) ZeusTransformUtils.preCheckCast(cVar.a("live_sdk_sr_resolution_block_list", new ArrayList()), ArrayList.class, "com.byted.broadcast.lite");
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String[] split = ((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")).split(TextureRenderKeys.KEY_IS_X);
                if (split.length < 2) {
                    return false;
                }
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                if (i == parseInt && i2 == parseInt2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ba() {
        long longOption = this.E.getLongOption(45, 0L);
        this.t.aW += longOption;
        long j2 = this.t.aV;
        if (!this.t.aU) {
            com.ss.videoarch.a.a_.b bVar = this.t;
            bVar.aV = longOption - bVar.c();
            this.t.aU = true;
        } else {
            this.t.aV = longOption + j2;
        }
    }

    private void bb() {
        com.ss.videoarch.a.a_.b bVar;
        if (this.ac == c.IDLE || (bVar = this.t) == null) {
            return;
        }
        bVar.aB = this.bQ.equals("auto") ? this.t.aA : this.bQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bc() {
        if (TextUtils.isEmpty(this.aU)) {
            return;
        }
        a(new Runnable() { // from class: com.ss.videoarch.a.i.8
            @Override // java.lang.Runnable
            public void run() {
                i.this.bd();
            }
        }, this.aV);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bd() {
        if (TextUtils.isEmpty(this.aU) || !this.bQ.equals("auto") || this.E == null || this.cE) {
            this.aW = false;
            return;
        }
        if (this.aY && (this.M == null || this.O == 0 || this.k == 0)) {
            this.aW = false;
            return;
        }
        long e2 = this.D.e(this.aU, this.bS);
        if (e2 > 0) {
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "_doSmoothSwitchRes to expectBitRate: " + e2);
            this.E.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_EXPECT_BITRATE, (int) e2);
            this.t.bR = 1;
            this.t.c(this.D.a(this.aU, this.bT, this.bS));
            this.aW = false;
            this.aX = true;
        }
    }

    public String ad() {
        String a2 = this.D.a();
        if (this.aW && !this.aX && !this.f1309d.equals(SchedulerSupport.NONE) && !TextUtils.equals(a2, SchedulerSupport.NONE) && !this.f1309d.equals(a2)) {
            this.bQ = this.f1309d;
        } else {
            this.bQ = a2;
        }
        return this.bQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class j implements MediaPlayer.OnPreparedListener {
        private final WeakReference<i> a;

        public j(i iVar) {
            this.a = new WeakReference<>(iVar);
        }

        @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null || iVar.ab != o.PREPARING || iVar.E == null) {
                return;
            }
            if (iVar.aj()) {
                com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", String.format("[%d] onPrepared", Integer.valueOf(iVar.hb)));
            }
            Log.d("VideoLiveManager", "preparing:" + iVar.ab);
            iVar.t.h();
            iVar.ab = o.PREPARED;
            if (iVar.dt == 0) {
                Log.d("VideoLiveManager", "prepared:");
                iVar.E.start();
            }
            iVar.w.onPrepared();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class e implements MediaPlayer.OnErrorListener {
        private final WeakReference<i> a;

        public e(i iVar) {
            this.a = new WeakReference<>(iVar);
        }

        @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            MediaPlayer mediaPlayer2 = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mediaPlayer, MediaPlayer.class, "com.byted.broadcast.lite");
            com.ss.videoarch.a.a_.d.d("VideoLiveManager", "onError " + i);
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
            if (iVar != null && iVar.E != null) {
                if (!iVar.hL || !iVar.aj()) {
                    if (i != 0) {
                        iVar.t.e(i);
                    }
                    iVar.w.onError(new com.ss.videoarch.a.a_.a(i, "player on error", null));
                    if ((i == -499978 || i == -499977 || i == -499899 || i == -499898 || i == -499897 || i == -499896 || i == -499894 || i == -499893 || i == -499892) && iVar.hk == 1 && !iVar.aZ()) {
                        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "switch to origin because of decode error");
                        iVar.t.cS = 1;
                        iVar.bQ = "origin";
                    }
                    if (iVar.bO) {
                        return true;
                    }
                    if (iVar.dg == 1 && iVar.c(i)) {
                        return true;
                    }
                    if (iVar.df == 1 && iVar.d(i)) {
                        return true;
                    }
                    if (!(iVar.fA == 1 && iVar.fC == 0) && iVar.bb && iVar.D.k() == 2 && iVar.a(i)) {
                        return true;
                    }
                    if (iVar.D.k() == 1 && iVar.b(i)) {
                        return true;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("internalCode", Integer.valueOf(i));
                    hashMap.put("internalExtra", Integer.valueOf(i2));
                    hashMap.put("playerType", Integer.valueOf(mediaPlayer2.getPlayerType()));
                    iVar.B.a(new com.ss.videoarch.a.a_.a(-100003, "player on error", hashMap), iVar.ae);
                } else {
                    com.ss.videoarch.a.a_.d.c("RTS_PLAYER_LOG", String.format("[%d]%s", Integer.valueOf(iVar.hb), "player preloading error happens ,so rts fallback to flv"));
                    iVar.hw = true;
                    iVar.c(false);
                    iVar.j();
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class g implements MediaPlayer.OnInfoListener {
        private final WeakReference<i> a;

        public g(i iVar) {
            this.a = new WeakReference<>(iVar);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x043a, code lost:
        
            if (r1.aY() != false) goto L9;
         */
        /* JADX WARN: Failed to find 'out' block for switch in B:6:0x003b. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:118:0x0505  */
        /* JADX WARN: Removed duplicated region for block: B:119:0x0508  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x0536  */
        /* JADX WARN: Removed duplicated region for block: B:132:0x05e0  */
        /* JADX WARN: Removed duplicated region for block: B:140:0x0630  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x0649  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x0660  */
        /* JADX WARN: Removed duplicated region for block: B:178:0x0773  */
        /* JADX WARN: Removed duplicated region for block: B:184:0x077b  */
        /* JADX WARN: Removed duplicated region for block: B:186:0x0710  */
        /* JADX WARN: Removed duplicated region for block: B:200:0x05ea  */
        @Override // com.ss.ttm.player.MediaPlayer.OnInfoListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onInfo(com.ss.ttm.player.MediaPlayer r22, int r23, int r24) {
            /*
                Method dump skipped, instructions count: 2514
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.i.g.onInfo(com.ss.ttm.player.MediaPlayer, int, int):boolean");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class d implements MediaPlayer.OnCompletionListener {
        private final WeakReference<i> a;

        public d(i iVar) {
            this.a = new WeakReference<>(iVar);
        }

        @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            com.ss.videoarch.a.a_.d.a("VideoLiveManager", "player complete");
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null || iVar.E == null) {
                return;
            }
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "onCompletion");
            iVar.w.onCompletion();
            iVar.t.e(-100009);
            iVar.eF = false;
            if (iVar.bO) {
                return;
            }
            if (iVar.bb && iVar.D.k() == 2 && iVar.a(-100009)) {
                return;
            }
            if (iVar.D.k() == 1 && iVar.b(-100009)) {
                return;
            }
            if (iVar.aq == 1) {
                iVar.w.onCacheFileCompletion();
                iVar.aK = true;
                if (!iVar.ah || TextUtils.isEmpty(iVar.aI)) {
                    return;
                }
                iVar.c(iVar.aI);
                iVar.a(true);
                iVar.n(iVar.aI);
                return;
            }
            iVar.B.a(new com.ss.videoarch.a.a_.a(-100009, "live stream dry up, push stream may occur error", new HashMap()), iVar.ae);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class f implements MediaPlayer.OnExternInfoListener {
        private final WeakReference<i> a;

        public f(i iVar) {
            this.a = new WeakReference<>(iVar);
        }

        @Override // com.ss.ttm.player.MediaPlayer.OnExternInfoListener
        public void onExternInfo(MediaPlayer mediaPlayer, int i, String str) {
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "onExternInfo, what:" + i + ",message:" + str);
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null || iVar.E == null) {
                return;
            }
            if (19 == i) {
                if (iVar.f1do && !iVar.dp) {
                    iVar.dp = true;
                    iVar.s.sendEmptyMessageDelayed(110, 3000L);
                }
                iVar.dq = System.currentTimeMillis();
                if (str.startsWith("JSON")) {
                    str = str.substring(4);
                    com.ss.videoarch.a.a_.d.b("VideoLiveManager", "new sei:" + str);
                }
                iVar.t.e(str);
                iVar.w.onSeiUpdate(str);
                return;
            }
            if (33 == i) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "recved spspps:" + str);
                iVar.t.g(str);
                return;
            }
            if (40 == i) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "recved rtc trace info:" + str);
                iVar.w.onReportALog(4, str);
                iVar.t.h(str);
                return;
            }
            if (43 == i) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "recved rtc event notify:" + str);
                iVar.t.i(str);
                return;
            }
            if (44 == i) {
                if (str == null || !str.startsWith("rtc_log_level")) {
                    return;
                }
                try {
                    int parseInt = Integer.parseInt(str.substring(14, 15));
                    String substring = str.substring(16);
                    com.ss.videoarch.a.a_.d.b("VideoLiveManager", "rtc log level: " + parseInt + ", rtc log: " + substring);
                    iVar.w.onReportALog(parseInt, substring);
                    return;
                } catch (NumberFormatException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (59 == i) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "quicu drop log: " + str);
                iVar.t.j(str);
                return;
            }
            if (63 == i) {
                com.ss.videoarch.a.a_.d.b("VideoLiveManager", "ALog report : " + str);
                if (str == null || iVar.w == null) {
                    return;
                }
                iVar.w.onReportALog(4, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoLiveManager.java */
    /* renamed from: com.ss.videoarch.a.i$i, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class C0059i implements MediaPlayer.OnVideoSizeChangedListener {
        private final WeakReference<i> a;

        public C0059i(i iVar) {
            this.a = new WeakReference<>(iVar);
        }

        @Override // com.ss.ttm.player.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            int i3;
            int i4;
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "onVideoSizeChanged: , width: " + i + ", height: " + i2);
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null || iVar.E == null) {
                return;
            }
            if (iVar.N != 1 || iVar.M == null || iVar.hx <= 0.0f || iVar.hx > 1.0f || iVar.hy <= 0.0f || iVar.hy > 1.0f) {
                i3 = i;
                i4 = i2;
            } else {
                i3 = (int) (i * iVar.hx);
                i4 = (int) (i2 * iVar.hy);
            }
            if (iVar.w != null) {
                iVar.w.onVideoSizeChanged(i3, i4);
                iVar.t.a(i, i2);
            }
            if (iVar.N == 1 && iVar.M != null) {
                iVar.M.updateTexDimension(i, i2);
                if (iVar.O == 1) {
                    if (iVar.b(i, i2)) {
                        iVar.R = true;
                        iVar.j = false;
                        iVar.a(75, 0);
                        iVar.l = true;
                    } else {
                        iVar.R = false;
                        float floatOption = iVar.E.getFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_CONTAINER_FPS, 0.0f);
                        iVar.t.ai = floatOption;
                        iVar.l = true;
                        if (iVar.D.a(i, i2, floatOption)) {
                            iVar.j = true;
                            if (iVar.ae && iVar.k == 1 && iVar.f1310e == 0) {
                                iVar.a(75, 1);
                            }
                        } else {
                            iVar.j = false;
                            if (iVar.f1310e == 1) {
                                iVar.a(75, 0);
                            }
                        }
                        com.ss.videoarch.a.a_.d.b("VideoLiveManager", "media support sr: " + iVar.j);
                    }
                }
            }
            if (iVar.N != 1 || iVar.M == null) {
                return;
            }
            iVar.M.updateTexDimension(i, i2);
            if (iVar.n == 1) {
                if (iVar.D.a(i, i2)) {
                    iVar.gE = true;
                    if (iVar.ae && iVar.gF != -1 && iVar.gD == 0) {
                        iVar.a(87, 1);
                        return;
                    }
                    return;
                }
                iVar.gE = false;
                if (iVar.gD == 1) {
                    iVar.a(87, 0);
                }
            }
        }
    }

    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static final class l implements a.InterfaceC0057a {
        private final WeakReference<i> a;

        public l(i iVar) {
            this.a = new WeakReference<>(iVar);
        }

        @Override // com.ss.videoarch.a.f_.a.InterfaceC0057a
        public void a(boolean z) {
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null || iVar.E == null) {
                return;
            }
            iVar.ba();
            iVar.t.k();
            iVar.t.n();
            iVar.T();
            iVar.cE = true;
            if (iVar.aN()) {
                iVar.t.aI = 2;
            }
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "onRetryResetPlayer " + z);
            if (!iVar.ag) {
                iVar.ag = true;
                iVar.t.a(iVar.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_WAIT_TIME_AFTER_FIRST_FRAME, 0L));
            }
            iVar.aQ();
            String str = null;
            if (iVar.D.k() == 1) {
                if (iVar.D.i() != null) {
                    str = iVar.D.i().a;
                }
            } else if (iVar.D.k() == 2) {
                if (iVar.fk == 1 && iVar.aO && iVar.aN() && iVar.aX()) {
                    return;
                } else {
                    str = iVar.D.a(iVar.bQ.equals("auto") ? iVar.ad() : iVar.bQ, iVar.bT, iVar.bS);
                }
            }
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "retry url: " + str);
            iVar.t.c(str);
            iVar.cU = System.currentTimeMillis();
            iVar.t.bY = System.currentTimeMillis();
            if (iVar.ab == o.PREPARED) {
                iVar.n(str);
            } else {
                iVar.aT();
                iVar.n(str);
            }
        }

        @Override // com.ss.videoarch.a.f_.a.InterfaceC0057a
        public void a() {
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null || iVar.E == null) {
                return;
            }
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "onRetryNextPlayURL");
            iVar.ba();
            iVar.t.k();
            iVar.T();
            iVar.cE = true;
            String str = null;
            if (iVar.D.k() == 1) {
                str = iVar.D.j();
            } else if (iVar.D.k() == 2) {
                str = iVar.D.a(iVar.bQ.equals("auto") ? iVar.ad() : iVar.bQ, iVar.bT, iVar.bS);
            }
            iVar.t.c(str);
            if (!iVar.ag) {
                iVar.ag = true;
                iVar.t.a(iVar.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_WAIT_TIME_AFTER_FIRST_FRAME, 0L));
            }
            iVar.aQ();
            iVar.t.bY = System.currentTimeMillis();
            if (iVar.ab == o.PREPARED) {
                iVar.n(str);
            } else {
                iVar.aT();
                iVar.n(str);
            }
        }

        @Override // com.ss.videoarch.a.f_.a.InterfaceC0057a
        public void a(com.ss.videoarch.a.a_.a aVar) {
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null || iVar.E == null) {
                return;
            }
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "onReportOutToApplication");
            iVar.w.onError(aVar);
            iVar.F.a();
            iVar.B.d();
        }

        @Override // com.ss.videoarch.a.f_.a.InterfaceC0057a
        public void b() {
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null || iVar.E == null) {
                return;
            }
            iVar.t.n();
            iVar.cE = true;
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "onRTCFallBack");
            iVar.aQ();
            iVar.fC = 1;
            iVar.t.bq = 1;
            iVar.D.b(1);
            if (!iVar.ae) {
                if (iVar.fP == 1) {
                    iVar.fP = 0;
                    iVar.t.bo = 0;
                    iVar.t.bp = 0;
                }
                iVar.t.bA = 1;
            } else {
                iVar.t.bA = 2;
            }
            String str = null;
            if (iVar.D.k() == 1) {
                str = iVar.D.j();
            } else if (iVar.D.k() == 2) {
                str = iVar.D.a(iVar.bQ.equals("auto") ? iVar.ad() : iVar.bQ, iVar.bT, iVar.bS);
            }
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "onRTCFallBack url: " + str + ",mCurrentRetryCount:" + iVar.fQ);
            iVar.t.c(str);
            if (iVar.ab == o.PREPARED) {
                iVar.n(str);
            } else {
                iVar.aT();
                iVar.n(str);
            }
        }
    }

    public void ae() {
        String str;
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer == null) {
            return;
        }
        String stringOption = mediaPlayer.getStringOption(71);
        if (be() && stringOption != null && !stringOption.startsWith("[")) {
            stringOption = String.format("[%s]", stringOption);
        }
        if (stringOption != null && (str = this.aM) != null && !stringOption.equals(str)) {
            if (this.aM.equals(SchedulerSupport.NONE)) {
                this.t.a(stringOption, true);
            } else if (this.hs) {
                this.t.cC = stringOption;
                return;
            }
        }
        this.t.cC = SchedulerSupport.NONE;
    }

    public String af() {
        if (this.E == null || !aj()) {
            return null;
        }
        return this.E.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STOP_INFO);
    }

    public int ag() {
        return this.aN;
    }

    public long ah() {
        return this.E.getLongOption(72, 0L);
    }

    public long ai() {
        return this.E.getLongOption(73, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class h implements com.ss.videoarch.a.b_.b {
        private final WeakReference<i> a;

        public h(i iVar) {
            this.a = new WeakReference<>(iVar);
        }

        @Override // com.ss.videoarch.a.b_.b
        public void a(int i, String str) {
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null || iVar.E == null) {
                return;
            }
            iVar.t.c(i, str);
        }

        @Override // com.ss.videoarch.a.b_.b
        public void b(int i, String str) {
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null || iVar.E == null) {
                return;
            }
            iVar.t.b(i, str);
        }

        @Override // com.ss.videoarch.a.b_.b
        public long a(int i, long j) {
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
            return (iVar == null || iVar.E == null || i != 0) ? j : iVar.t.a(i, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class p implements SurfaceHolder.Callback {
        private final WeakReference<i> b;

        public p(i iVar) {
            this.b = new WeakReference<>(iVar);
            com.ss.videoarch.a.a_.d.b("TTLiveSurfaceCallback", "new surface callback:" + this);
        }

        public void a() {
            this.b.clear();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
            com.ss.videoarch.a.a_.d.b("TTLiveSurfaceCallback", "surfaceCreated, " + surfaceHolder2);
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.b.get(), i.class, "com.byted.broadcast.lite");
            if (iVar != null) {
                iVar.a(surfaceHolder2.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            String str = "surfaceChanged, " + ((SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite")) + ", pixel format: " + i + ", width: " + i2 + ", height: " + i3;
            com.ss.videoarch.a.a_.d.b("TTLiveSurfaceCallback", str);
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.b.get(), i.class, "com.byted.broadcast.lite");
            if (iVar != null) {
                iVar.w.onReportALog(4, str);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
            com.ss.videoarch.a.a_.d.b("TTLiveSurfaceCallback", "surfaceDestroyed, " + surfaceHolder2);
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.b.get(), i.class, "com.byted.broadcast.lite");
            if (iVar != null) {
                iVar.w.onReportALog(4, "surfaceDestroyed, " + surfaceHolder2);
                VideoSurface ab = iVar.ab();
                if (ab != null) {
                    ab.setIntOption(9, 1);
                    iVar.c(surfaceHolder2.getSurface());
                    ab.setIntOption(9, 0);
                    return;
                }
                iVar.c(surfaceHolder2.getSurface());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class n implements Runnable {
        String a;
        boolean b;

        /* renamed from: d, reason: collision with root package name */
        private final WeakReference<i> f1320d;

        public n(i iVar, String str, boolean z) {
            this.b = false;
            this.f1320d = new WeakReference<>(iVar);
            this.a = str;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.f1320d.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null || (str = this.a) == null || str.isEmpty()) {
                return;
            }
            if (this.b || this.a.equals(iVar.bt)) {
                if (!this.b || this.a.equals(iVar.hc)) {
                    if (iVar.ac != c.PLAYED) {
                        a(500L);
                        return;
                    }
                    long a = a();
                    if (a == -1) {
                        a(500L);
                        return;
                    }
                    if (!this.b || i.this.gt != 1) {
                        com.ss.videoarch.a.b_.c.a().a(AVMDLDataLoader.KeyIsPlayInfoCurrentBuffer, iVar.bt, (int) a);
                    } else {
                        com.ss.videoarch.live.h.a().a(1002, iVar.hc, (int) a);
                    }
                    com.ss.videoarch.a.a_.d.a("VideoLiveManager", "sync play cache:" + a + "(ms) with session id:" + iVar.bt);
                    if (a > 5000) {
                        a(500L);
                    } else {
                        a(300L);
                    }
                }
            }
        }

        private long a() {
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.f1320d.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null) {
                return -1L;
            }
            long longOption = iVar.E.getLongOption(73, -1L);
            long longOption2 = iVar.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_BASEPLAYER_AUDIO_BUFLEN, -1L);
            long longOption3 = iVar.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_BUFLEN, -1L);
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "audioFormaterBuff: " + longOption + ", audioPlayerBuff: " + longOption2 + ", audioDecoderBuff: " + longOption3);
            long j = longOption >= 0 ? longOption + 0 : 0L;
            if (longOption2 >= 0) {
                j += longOption2;
            }
            if (longOption3 >= 0) {
                j += longOption3;
            }
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "audioBuff: " + j);
            if (j >= 0) {
                return j;
            }
            return -1L;
        }

        private void a(long j) {
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.f1320d.get(), i.class, "com.byted.broadcast.lite");
            if (iVar == null) {
                return;
            }
            i.a(iVar, new n(iVar, this.a, this.b), j);
        }
    }

    public static a a(Context context) {
        return new a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        final Context a;
        com.ss.videoarch.a.b b;
        com.ss.videoarch.a.a c;

        /* renamed from: d, reason: collision with root package name */
        String f1313d;

        /* renamed from: e, reason: collision with root package name */
        com.ss.videoarch.a.d f1314e;

        /* renamed from: f, reason: collision with root package name */
        com.ss.videoarch.a.c f1315f;

        /* renamed from: g, reason: collision with root package name */
        boolean f1316g;
        boolean h;
        int i;
        int j;
        String k;
        String l;
        boolean m;
        boolean n;
        public long o;
        public long p;
        public long q;
        public long r;
        public ExecutorService s;

        private a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.f1316g = false;
            this.h = false;
            this.i = 60000;
            this.j = 1;
            this.k = "origin";
            this.l = "flv";
            this.m = false;
            this.n = true;
            this.o = 10000L;
            this.p = 60000L;
            this.q = 5000L;
            this.r = 8000L;
            this.s = null;
            this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public a a(com.ss.videoarch.a.b bVar) {
            this.b = (com.ss.videoarch.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.videoarch.a.b_.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(int i) {
            this.j = i;
            return this;
        }

        public a a(com.ss.videoarch.a.d dVar) {
            this.f1314e = (com.ss.videoarch.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.videoarch.a.d_.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(boolean z) {
            this.f1316g = z;
            return this;
        }

        public a b(boolean z) {
            this.h = z;
            return this;
        }

        public a b(int i) {
            this.i = i;
            return this;
        }

        public a a(long j) {
            this.o = j;
            return this;
        }

        public a a(com.ss.videoarch.a.c cVar) {
            this.f1315f = (com.ss.videoarch.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.videoarch.a.c_.class, "com.byted.broadcast.lite");
            return this;
        }

        public i a() {
            if (this.a == null) {
                throw new IllegalArgumentException("mContext should not be null");
            }
            if (this.b == null) {
                throw new IllegalArgumentException("mListener should not be null");
            }
            if (this.f1314e == null) {
                throw new IllegalArgumentException("mNetworkClient should not be null");
            }
            return new i(this);
        }
    }

    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class k implements Runnable {
        private MediaPlayer a;

        public k(MediaPlayer mediaPlayer) {
            this.a = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mediaPlayer, MediaPlayer.class, "com.byted.broadcast.lite");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) {
                try {
                    com.ss.videoarch.a.a_.d.b("VideoLiveManager", "MyReleaseRunnable release");
                    this.a.release();
                    this.a = null;
                } catch (Exception e2) {
                    com.ss.videoarch.a.a_.d.b("VideoLiveManager", e2.toString());
                }
            }
        }
    }

    public void a(int i, long j2, long j3) {
        this.br = j2;
    }

    public void b(int i, long j2, long j3) {
        if (this.bu == 1 && i == 9 && this.bQ.equals("origin")) {
            this.t.c(j2);
        }
        if (i == 8 && this.bo == 1) {
            if (this.t.aX < 0) {
                this.t.aX = j2;
            } else {
                long j4 = this.bs;
                if (j2 < j4) {
                    this.t.b(j4, j2);
                }
            }
            this.bs = j2;
        }
    }

    public void a(ByteBuffer byteBuffer) {
        com.ss.videoarch.a.b bVar = this.w;
        if (bVar != null) {
            bVar.onBinarySeiUpdate(byteBuffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class q implements Runnable {
        private q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (i.this.fy) {
                if (i.this.fz && i.this.E != null) {
                    long uptimeMillis = SystemClock.uptimeMillis() + i.this.cN;
                    long longOption = i.this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200, 0L);
                    long longOption2 = i.this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_300, 0L);
                    long longOption3 = i.this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_400, 0L);
                    long longOption4 = i.this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500, 0L);
                    long longOption5 = i.this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DEMUXER_STALL_500, 0L);
                    long longOption6 = i.this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500, 0L);
                    long longOption7 = i.this.E.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500, 0L);
                    if ((longOption != 0 || longOption2 != 0 || longOption3 != 0 || longOption4 != 0 || longOption5 != 0 || longOption6 != 0 || longOption7 != 0) && i.this.t != null) {
                        i.this.t.a(longOption, longOption2, longOption3, longOption4, longOption5, longOption6, longOption7);
                    }
                    if (i.this.fw != null) {
                        i.this.fw.postAtTime(this, uptimeMillis);
                    }
                }
            }
        }
    }

    public boolean aj() {
        return this.fA == 1 && this.fC == 0;
    }

    private boolean be() {
        String str = this.aM;
        return str != null && str.startsWith("[");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class b {
        private long b;
        private long c;

        /* renamed from: d, reason: collision with root package name */
        private long f1317d;

        private b() {
            this.b = -1L;
            this.c = -1L;
            this.f1317d = -1L;
        }

        void a() {
            this.b = com.ss.videoarch.live.h.a().a(i.this.hc, 1101);
            this.c = com.ss.videoarch.live.h.a().a(i.this.hc, 1102);
            this.f1317d = com.ss.videoarch.live.h.a().a(i.this.hc, 1103);
            com.ss.videoarch.a.a_.d.b("VideoLiveManager", "liveio playerDNSTimestamp: " + this.b + ", tcpConnectTimestamp: " + this.c + ", tcpFirstPacketTimestamp: " + this.f1317d);
        }

        long b() {
            return this.b;
        }

        long c() {
            return this.c;
        }

        long d() {
            return this.f1317d;
        }
    }

    boolean ak() {
        if (aj()) {
            return this.hz;
        }
        return true;
    }

    public int al() {
        return this.hK;
    }
}
