package com.ss.videoarch.a.a_;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.SystemHookUtils;
import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttm.player.MediaPlayer;
import com.ss.videoarch.a.i;
import com.ss.videoarch.live.LiveIOManager;
import com.ss.videoarch.live.h;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.annotations.SchedulerSupport;
import java.io.IOException;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveLoggerService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b implements Handler.Callback {
    private static final String de = "com.ss.videoarch.a.a_.b";
    public String A;
    public long B;
    public int C;
    public long D;
    public String E;
    public int F;
    public int G;
    public long H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public String N;
    public int O;
    public int P;
    public int Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public boolean V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public String a;
    public String aA;
    public String aB;
    public long aC;
    public int aD;
    public int aE;
    public String aF;
    public boolean aG;
    public int aH;
    public int aI;
    public String aJ;
    public long aK;
    public long aL;
    public long aM;
    public long aN;
    public long aO;
    public long aP;
    public long aQ;
    public long aR;
    public String aS;
    public int aT;
    public boolean aU;
    public long aV;
    public long aW;
    public long aX;
    public long aY;
    public long aZ;
    public int aa;
    public int ab;
    public long ac;
    public long ad;
    public String ae;
    public int af;
    public boolean ag;
    public boolean ah;
    public float ai;
    public long aj;
    public JSONObject ak;
    public JSONObject al;
    public JSONObject am;
    public int an;
    public JSONObject ao;
    public String ap;
    public String aq;
    public String ar;
    public boolean as;
    public String at;
    public boolean au;
    public String av;
    public String aw;
    public boolean ax;
    public boolean ay;
    public String az;
    public String b;
    public int bA;
    public String bB;
    public String bC;
    public String bD;
    public int bE;
    public int bF;
    public int bG;
    public boolean bH;
    public int bI;
    public int bJ;
    public String bK;
    public Map<String, String> bL;
    public String bM;
    public int bN;
    public int bO;
    public float bP;
    public float bQ;
    public int bR;
    public int bS;
    public int bT;
    public long bU;
    public int bV;
    public c bW;
    public boolean bX;
    public long bY;
    public long bZ;
    public long ba;
    public int bb;
    public int bc;
    public int bd;
    public int be;
    public int bf;
    public int bg;
    public int bh;
    public int bi;
    public int bj;
    public int bk;
    public List<String> bl;
    public int bm;
    public c bn;
    public int bo;
    public int bp;
    public int bq;
    public int br;
    public int bs;
    public int bt;
    public String bu;
    public int bv;
    public long bw;
    public long bx;
    public long by;
    public long bz;
    public String c;
    public long cA;
    public ArrayList<Integer> cB;
    public String cC;
    public float cD;
    public int cE;
    public int cF;
    public int cG;
    public int cH;
    public int cI;
    public int cJ;
    public int cK;
    public long cL;
    public int cM;
    public int cN;
    public String cO;
    public String cP;
    public int cQ;
    public int cR;
    public int cS;
    public int cT;
    public String cU;
    public int cV;
    public List<String> cW;
    public String cX;
    public String cY;
    public boolean cZ;
    public long ca;
    public int cb;
    public int cc;
    public int cd;
    public long ce;
    public int cf;
    public int cg;
    public String ch;
    public long ci;
    public String cj;
    public long ck;
    public long cl;
    public int cm;
    public int cn;
    public long co;
    public long cp;
    public long cq;
    public long cr;
    public int cs;
    public int ct;
    public String cu;
    public String cv;
    public int cw;
    public int cx;
    public int cy;
    public StringBuilder cz;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1271d;
    private String dA;
    private int dB;
    private int dC;
    private int dD;
    private int dE;
    private int dF;
    private String dG;
    private String dH;
    private String dI;
    private boolean dJ;
    private String dK;
    private boolean dL;
    private boolean dM;
    private boolean dN;
    private String dO;
    private boolean dP;
    private long dQ;
    private long dR;
    private int dS;
    private int dT;
    private long dU;
    private long dV;
    private long dW;
    private long dX;
    private long dY;
    private long dZ;
    public int da;
    public long db;
    public long dc;
    public int dd;
    private Context df;
    private Handler dg;
    private com.ss.videoarch.a.b dh;
    private c di;
    private i dj;
    private final long dk;
    private boolean dl;
    private String dm;
    private String dn;

    /* renamed from: do, reason: not valid java name */
    private String f0do;
    private String dp;
    private String dq;
    private boolean dr;
    private String ds;
    private boolean dt;
    private long du;
    private String dv;
    private String dw;
    private String dx;
    private String dy;
    private String dz;

    /* renamed from: e, reason: collision with root package name */
    public String f1272e;
    private long eA;
    private long eB;
    private long eC;
    private int eD;
    private int eE;
    private int eF;
    private boolean eG;
    private boolean eH;
    private boolean eI;
    private boolean eJ;
    private long eK;
    private long eL;
    private long eM;
    private org.apache.a.a.a_.a eN;
    private InetAddress eO;
    private a eP;
    private final long eQ;
    private boolean eR;
    private int eS;
    private String eT;
    private boolean eU;
    private int eV;
    private ArrayList<Long> eW;
    private ArrayList<Long> eX;
    private ArrayList<Long> eY;
    private ArrayList<Long> eZ;
    private long ea;
    private long eb;
    private long ec;
    private long ed;
    private long ee;
    private int ef;
    private int eg;
    private int eh;
    private int ei;
    private int ej;
    private int ek;
    private long el;
    private long em;
    private long en;
    private long eo;
    private boolean ep;
    private int eq;
    private int er;
    private int es;
    private int et;
    private int eu;
    private int ev;
    private long ew;
    private long ex;
    private long ey;
    private long ez;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1273f;
    private final int fA;
    private final int fB;
    private final int fC;
    private final int fD;
    private final int fE;
    private LinkedBlockingQueue<Long> fF;
    private final int fG;
    private int fH;
    private int fI;
    private long fJ;
    private int fK;
    private int fL;
    private int fM;
    private int fN;
    private int fO;
    private int fP;
    private int fQ;
    private long fR;
    private long fS;
    private long fT;
    private long fU;
    private long fV;
    private long fW;
    private long fX;
    private long fY;
    private int fZ;
    private long fa;
    private String fb;
    private String fc;
    private JSONObject fd;
    private ArrayList<Integer> fe;
    private ArrayList<Integer> ff;
    private ArrayList<Long> fg;
    private String fh;
    private String fi;
    private String fj;
    private String fk;
    private boolean fl;
    private String fm;
    private String fn;
    private String fo;
    private int fp;
    private int fq;
    private String fr;
    private String fs;
    private String ft;
    private boolean fu;
    private boolean fv;
    private String fw;
    private String fx;
    private int fy;
    private long fz;

    /* renamed from: g, reason: collision with root package name */
    public int f1274g;
    private long gA;
    private long gB;
    private long gC;
    private long gD;
    private long gE;
    private long gF;
    private long gG;
    private long gH;
    private long gI;
    private long gJ;
    private long gK;
    private long gL;
    private long gM;
    private long gN;
    private long gO;
    private long gP;
    private long gQ;
    private long gR;
    private long gS;
    private long gT;
    private long gU;
    private long gV;
    private long gW;
    private long gX;
    private long gY;
    private long gZ;
    private int ga;
    private String gb;
    private long gc;
    private long gd;
    private long ge;
    private long gf;
    private long gg;
    private long gh;
    private long gi;
    private long gj;
    private long gk;
    private long gl;
    private long gm;
    private long gn;
    private long go;
    private long gp;
    private long gq;
    private long gr;
    private long gs;
    private long gt;
    private long gu;
    private long gv;
    private long gw;
    private long gx;
    private long gy;
    private long gz;
    public float h;
    private long ha;
    private long hb;
    private long hc;
    private boolean hd;
    private long he;
    private volatile long hf;
    private volatile long hg;
    private int hh;
    private boolean hi;
    public int i;
    public float j;
    public int k;
    public String l;
    public String m;
    public long n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public float x;
    public String y;
    public String z;

    public b(i iVar, com.ss.videoarch.a.b bVar, long j, long j2, Context context, int i) {
        com.ss.videoarch.a.b bVar2 = (com.ss.videoarch.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.videoarch.a.b_.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.dl = false;
        this.a = SchedulerSupport.NONE;
        this.b = SchedulerSupport.NONE;
        this.dm = SchedulerSupport.NONE;
        this.dn = SchedulerSupport.NONE;
        this.f0do = SchedulerSupport.NONE;
        this.dp = SchedulerSupport.NONE;
        this.dq = SchedulerSupport.NONE;
        this.dr = false;
        this.ds = SchedulerSupport.NONE;
        this.dt = false;
        this.du = 0L;
        this.dv = SchedulerSupport.NONE;
        this.dw = SchedulerSupport.NONE;
        this.dx = SchedulerSupport.NONE;
        this.dy = SchedulerSupport.NONE;
        this.dz = SchedulerSupport.NONE;
        this.dA = SchedulerSupport.NONE;
        this.dB = -1;
        this.dC = -1;
        this.dD = -1;
        this.dE = -1;
        this.dF = -1;
        this.dG = SchedulerSupport.NONE;
        this.dH = SchedulerSupport.NONE;
        this.dI = "";
        this.dJ = false;
        this.dK = SchedulerSupport.NONE;
        this.dL = false;
        this.dM = false;
        this.dN = false;
        this.c = SchedulerSupport.NONE;
        this.f1271d = false;
        this.f1272e = SchedulerSupport.NONE;
        this.f1273f = false;
        this.f1274g = -1;
        this.h = -1.0f;
        this.i = -1;
        this.j = -1.0f;
        this.k = 0;
        this.l = SchedulerSupport.NONE;
        this.m = SchedulerSupport.NONE;
        this.n = 0L;
        this.o = 0;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = -1;
        this.u = 0;
        this.v = 0;
        this.w = -1;
        this.x = -1.0f;
        this.y = SchedulerSupport.NONE;
        this.z = SchedulerSupport.NONE;
        this.A = SchedulerSupport.NONE;
        this.dO = "flv";
        this.dP = false;
        this.dQ = 0L;
        this.dR = 0L;
        this.B = 0L;
        this.dS = 0;
        this.dT = 0;
        this.dU = 0L;
        this.dV = 0L;
        this.dW = -1L;
        this.dX = 0L;
        this.dY = 0L;
        this.dZ = 0L;
        this.ea = 0L;
        this.eb = 0L;
        this.ec = 0L;
        this.ed = 0L;
        this.ee = 0L;
        this.ef = 0;
        this.eg = 0;
        this.eh = 0;
        this.ei = 0;
        this.ej = 0;
        this.ek = 0;
        this.el = 0L;
        this.em = 0L;
        this.en = 0L;
        this.eo = 0L;
        this.ep = false;
        this.eq = 0;
        this.er = 0;
        this.es = 0;
        this.et = 0;
        this.eu = 0;
        this.ev = 0;
        this.ew = 0L;
        this.ex = 0L;
        this.ey = 0L;
        this.ez = 0L;
        this.eA = 0L;
        this.eB = 0L;
        this.eC = 0L;
        this.eD = 0;
        this.eE = 0;
        this.eF = 0;
        this.eG = false;
        this.C = -1;
        this.eH = false;
        this.eI = false;
        this.D = 10000L;
        this.eJ = false;
        this.eK = 0L;
        this.eL = 0L;
        this.eM = 0L;
        this.eQ = 300000L;
        this.eS = -1;
        this.eT = null;
        this.eU = false;
        this.F = 0;
        this.G = 0;
        this.H = 0L;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.M = -1;
        this.N = null;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.eV = -1;
        this.eW = null;
        this.eX = null;
        this.eY = null;
        this.eZ = null;
        this.fa = -1L;
        this.fb = SchedulerSupport.NONE;
        this.fc = SchedulerSupport.NONE;
        this.fd = null;
        this.fe = null;
        this.ff = null;
        this.fg = null;
        this.fh = SchedulerSupport.NONE;
        this.fi = SchedulerSupport.NONE;
        this.fj = SchedulerSupport.NONE;
        this.fk = SchedulerSupport.NONE;
        this.fl = false;
        this.R = false;
        this.S = 0;
        this.T = -1;
        this.U = SchedulerSupport.NONE;
        this.V = false;
        this.W = -1;
        this.X = 0;
        this.Y = -1;
        this.Z = false;
        this.aa = 0;
        this.ab = 1;
        this.ac = 0L;
        this.ad = 0L;
        this.ae = SchedulerSupport.NONE;
        this.af = 0;
        this.ag = false;
        this.ah = false;
        this.ai = -1.0f;
        this.aj = 0L;
        this.fm = SchedulerSupport.NONE;
        this.fn = "tcp";
        this.fo = SchedulerSupport.NONE;
        this.fp = -1;
        this.fq = 0;
        this.fr = SchedulerSupport.NONE;
        this.fs = SchedulerSupport.NONE;
        this.ft = SchedulerSupport.NONE;
        this.fu = false;
        this.fv = false;
        this.ak = null;
        this.al = null;
        this.am = null;
        this.an = -1;
        this.ao = null;
        this.fw = Build.BOARD;
        this.fx = Build.HARDWARE;
        this.ap = SchedulerSupport.NONE;
        this.aq = SchedulerSupport.NONE;
        this.ar = SchedulerSupport.NONE;
        this.as = false;
        this.at = "rad";
        this.au = false;
        this.av = "origin";
        this.aw = SchedulerSupport.NONE;
        this.ax = false;
        this.ay = false;
        this.az = SchedulerSupport.NONE;
        this.aA = "origin";
        this.aB = SchedulerSupport.NONE;
        this.aC = -1L;
        this.aD = -1;
        this.aE = 0;
        this.aF = SchedulerSupport.NONE;
        this.aG = false;
        this.aH = -1;
        this.aI = 0;
        this.aJ = SchedulerSupport.NONE;
        this.aK = -1L;
        this.aL = 0L;
        this.aM = 0L;
        this.aN = 0L;
        this.aO = -1L;
        this.aP = -1L;
        this.aQ = -1L;
        this.aR = -1L;
        this.aS = SchedulerSupport.NONE;
        this.aT = 4;
        this.aU = false;
        this.aV = 0L;
        this.aW = 0L;
        this.aX = -1L;
        this.aY = -1L;
        this.fy = 0;
        this.fz = 0L;
        this.aZ = 0L;
        this.ba = -1L;
        this.bb = -1;
        this.bc = -1;
        this.bd = -1;
        this.be = -1;
        this.bf = -1;
        this.bg = -1;
        this.bh = -1;
        this.bi = -1;
        this.bj = 0;
        this.bk = 0;
        this.bl = null;
        this.fA = 0;
        this.fB = 1;
        this.fC = 2;
        this.fD = 3;
        this.fE = 4;
        this.fF = null;
        this.fG = MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PREDICT_VIDEO_BITRATE;
        this.fH = -1;
        this.fI = -1;
        this.fJ = -1L;
        this.fK = -1;
        this.fL = 0;
        this.fM = 0;
        this.fN = 0;
        this.fO = 0;
        this.bm = 0;
        this.bn = null;
        this.fP = 0;
        this.bo = 0;
        this.bp = 0;
        this.bq = 0;
        this.br = 10;
        this.bs = 5000;
        this.bt = MediaPlayer.MEDIA_PLAYER_OPTION_SET_MDL_PROTOCOL_HANDLE;
        this.bu = SchedulerSupport.NONE;
        this.bv = -1;
        this.bw = 0L;
        this.bx = 0L;
        this.by = 0L;
        this.bz = 0L;
        this.bA = 0;
        this.bB = SchedulerSupport.NONE;
        this.bC = SchedulerSupport.NONE;
        this.bD = SchedulerSupport.NONE;
        this.bE = 0;
        this.bF = 0;
        this.bG = 1;
        this.bH = false;
        this.bI = -1;
        this.bJ = 0;
        this.bK = SchedulerSupport.NONE;
        this.bL = null;
        this.bM = SchedulerSupport.NONE;
        this.bN = 0;
        this.bO = -1;
        this.bP = -1.0f;
        this.bQ = -1.0f;
        this.bR = 0;
        this.bS = -1;
        this.bT = -1;
        this.bU = 0L;
        this.bV = 0;
        this.bX = false;
        this.bY = 0L;
        this.bZ = 0L;
        this.ca = 0L;
        this.fQ = 0;
        this.fR = 0L;
        this.fS = 0L;
        this.fT = 0L;
        this.fU = 0L;
        this.fV = 0L;
        this.fW = 0L;
        this.fX = 0L;
        this.fY = 0L;
        this.fZ = -1;
        this.ga = -1;
        this.gb = SchedulerSupport.NONE;
        this.gc = 0L;
        this.gd = 0L;
        this.ge = 0L;
        this.gf = 0L;
        this.gg = 0L;
        this.gh = 0L;
        this.gi = 0L;
        this.gj = 0L;
        this.gk = 0L;
        this.gl = 0L;
        this.gm = 0L;
        this.gn = 0L;
        this.go = 0L;
        this.gp = 0L;
        this.gq = 0L;
        this.gr = 0L;
        this.gs = 0L;
        this.gt = 0L;
        this.gu = 0L;
        this.gv = 0L;
        this.gw = 0L;
        this.gx = 0L;
        this.gy = 0L;
        this.gz = 0L;
        this.gA = 0L;
        this.gB = 0L;
        this.gC = 0L;
        this.gD = 0L;
        this.gE = 0L;
        this.gF = 0L;
        this.gG = 0L;
        this.gH = 0L;
        this.gI = 0L;
        this.gJ = 0L;
        this.gK = 0L;
        this.cb = -1;
        this.cc = -1;
        this.cd = -1;
        this.gL = 0L;
        this.gM = 0L;
        this.gN = 0L;
        this.gO = 0L;
        this.gP = 0L;
        this.gQ = 0L;
        this.gR = 0L;
        this.gS = 0L;
        this.gT = 0L;
        this.gU = 0L;
        this.gV = 0L;
        this.gW = 0L;
        this.gX = 0L;
        this.gY = 0L;
        this.gZ = 0L;
        this.ha = 0L;
        this.hb = 0L;
        this.hc = 0L;
        this.ce = 0L;
        this.cf = 0;
        this.cg = 0;
        this.ch = SchedulerSupport.NONE;
        this.ci = 0L;
        this.cj = SchedulerSupport.NONE;
        this.hd = false;
        this.ck = 0L;
        this.cl = 0L;
        this.cm = 0;
        this.cn = 0;
        this.co = 0L;
        this.cp = 0L;
        this.cq = 0L;
        this.cr = 0L;
        this.cs = 4096;
        this.ct = 512;
        this.cu = "";
        this.cv = "";
        this.he = 5000L;
        this.cw = 0;
        this.cx = 0;
        this.cy = -1;
        this.cz = null;
        this.cA = 0L;
        this.cB = new ArrayList<>();
        this.hf = 0L;
        this.hg = 0L;
        this.cC = SchedulerSupport.NONE;
        this.cD = -1.0f;
        this.cE = 0;
        this.cF = 0;
        this.cG = 0;
        this.cH = 0;
        this.cI = 0;
        this.cJ = 0;
        this.cK = 0;
        this.cL = 0L;
        this.cM = 0;
        this.cN = 0;
        this.cO = SchedulerSupport.NONE;
        this.cP = SchedulerSupport.NONE;
        this.cQ = 0;
        this.cR = 0;
        this.cS = 0;
        this.cT = 0;
        this.cU = SchedulerSupport.NONE;
        this.cV = -1;
        this.cW = null;
        this.cX = SchedulerSupport.NONE;
        this.cY = SchedulerSupport.NONE;
        this.hh = -1;
        this.cZ = false;
        this.da = 0;
        this.db = 0L;
        this.dc = 0L;
        this.dd = 0;
        this.hi = false;
        this.df = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.dg = new Handler(this);
        this.dk = j <= 0 ? 60000L : j;
        this.dh = bVar2;
        this.dj = iVar;
        this.di = new c();
        org.apache.a.a.a_.a aVar = new org.apache.a.a.a_.a();
        this.eN = aVar;
        aVar.a(10000);
        this.D = j2;
        d.b(de, "enable report sessionstop: " + i);
        if (i == 1) {
            this.bW = new c();
        }
        this.bn = new c();
    }

    public void a() {
        a aVar;
        if (this.dl) {
            return;
        }
        this.dg.sendEmptyMessageDelayed(101, this.dk);
        if (this.V) {
            this.dg.sendEmptyMessageDelayed(102, 5000L);
        }
        if (this.G == 1 && !this.eU && (aVar = this.eP) != null) {
            aVar.a(103, 0L);
            this.eU = true;
        }
        this.dl = true;
    }

    public void a(String str) {
        if (this.dl) {
            this.dl = false;
            this.dg.removeCallbacksAndMessages(null);
            a aVar = this.eP;
            if (aVar != null) {
                aVar.b.removeCallbacksAndMessages(null);
            }
            this.eU = false;
        }
        C();
        k(str);
        o();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (101 == i) {
            h(false);
        }
        if (102 != i) {
            return true;
        }
        L();
        return true;
    }

    public JSONObject b() {
        this.dj.C();
        this.dj.ae();
        try {
            JSONObject put = new JSONObject().put("report_version", "5").put("live_sdk_version", "1.4.46.6").put("product_line", "live").put("client_timestamp", System.currentTimeMillis());
            String str = this.ds;
            String str2 = "-1";
            if (str == null) {
                str = "-1";
            }
            JSONObject put2 = put.put("player_sdk_version", str);
            String str3 = this.dn;
            if (str3 == null) {
                str3 = "-1";
            }
            JSONObject put3 = put2.put("project_key", str3);
            String str4 = this.a;
            if (str4 == null) {
                str4 = SchedulerSupport.NONE;
            }
            JSONObject put4 = put3.put("live_stream_enter_method", str4);
            String str5 = this.b;
            if (str5 == null) {
                str5 = SchedulerSupport.NONE;
            }
            JSONObject put5 = put4.put("live_stream_enter_action", str5);
            String str6 = this.f0do;
            if (str6 != null) {
                str2 = str6;
            }
            JSONObject put6 = put5.put("cdn_play_url", str2);
            String str7 = this.dq;
            if (str7 == null) {
                str7 = SchedulerSupport.NONE;
            }
            JSONObject put7 = put6.put("cdn_ip", str7).put("request_url", this.bK).put("ip_from_player_core", this.dr ? 1 : 0).put("is_preview", this.dt ? 1 : 0).put("push_client_sdk_version", this.dw).put("push_client_platform", this.dx).put("push_client_os_version", this.dy).put("push_client_model", this.dz).put("push_client_start_time", this.dA).put("push_client_is_hardware_encode", this.dB).put("push_client_min_bitrate", this.dC).put("push_client_max_bitrate", this.dD).put("push_client_default_bitrate", this.dE).put("push_client_push_protocol", this.dG).put("push_client_qid", this.dH).put("push_client_hit_node_optimize", this.dF).put("open_dns_optimizer", this.dJ ? 1 : 0).put("hit_node_optimize", this.dL ? 1 : 0).put("evaluator_symbol", this.dK).put("remote_sorted", this.dM ? 1 : 0).put("common_tag", this.dm).put("codec_type", this.c).put("codec_name", this.f1272e).put("hardware_decode", this.f1271d ? 1 : 0).put("sharp", this.eH ? 1 : 0).put("enable_hurry", this.f1273f ? 1 : 0).put("hurry_time", this.f1274g).put("catch_speed", new DecimalFormat("0.00").format(this.h)).put("slow_play_time", this.i).put("slow_speed", new DecimalFormat("0.00").format(this.j)).put("first_screen", this.dP ? 1 : 0).put("enable_httpDns", this.R ? 1 : 0).put("enable_ntp", this.F).put("enable_media_codec_async", this.S).put("default_codec_id", this.T).put("url_ability", this.U).put("max_cache_seconds", this.W).put("enable_fast_open", this.aa).put("enable_mdl", this.I).put("enable_p2p", this.J).put("p2p_loader_type", this.M).put("used_p2p", this.K);
            String str8 = this.N;
            if (str8 == null) {
                str8 = SchedulerSupport.NONE;
            }
            JSONObject put8 = put7.put("mdl_version", str8).put("enable_mdl_proto", this.O).put("enable_low_latency_flv", this.bk).put("open_strategy_sdk", this.cE).put("enable_strategy_node_opt", this.cF).put("enable_strategy_httpDNS", this.cG).put("enable_strategy_httpDNS_by_localDNS_timeout", this.cH).put("enable_strategy_ipv6", this.cI).put("enable_strategy_flv_low_strategy", this.cJ).put("hit_strategy_opt", this.cM).put("dns_ip", this.di.aE == null ? SchedulerSupport.NONE : this.di.aE).put("in_main_looper", this.ab).put("start_play_buffer_threshold", this.n).put("enable_change_start_play_buffer_advance", this.u).put("fast_open_gop_cache", this.p).put("buffering_end_ignore_video", this.q).put("start_direct_after_prepared", this.r).put("check_buffering_end_advance", this.s).put("channel_id", this.di.au).put("sei_delay", this.di.as).put("sei_source", this.di.at).put("chip_board", this.fw).put("chip_hardware", this.fx).put("width", this.P).put("height", this.Q).put("settings_info", this.ap).put("ttnet_nqe_info", this.aq).put("play_format", this.dO).put("play_protocol", this.fn).put("protocol_downgraded", this.fq).put("protocol_degrade_reason", this.fr).put("url_set_method", this.dj.D()).put("enable_resolution_auto_degrade", this.as ? 1 : 0).put("has_abr_info", this.au).put("quic_load_succ", this.fp).put("link_info", this.dI).put("used_texturerender", this.ah ? 1 : 0).put("settings_res", this.av).put("is_too_large_av_diff", this.di.br).put("stall_retry_time_interval", this.D).put("is_too_large_av_diff", this.di.br).put("enable_rtc_play", F()).put("enable_rts_quic", this.bp).put("enable_mini_sdp", this.bo).put("rtc_play_fallback", this.bq).put("fallback_type", this.bA).put("mute_audio", this.bO).put("volume_setting", this.bP).put("player_volume_setting", this.bQ).put("enable_liveio_play", this.L).put("liveio_play", this.cf).put("liveio_p2p", this.cg).put("timer_version", this.bf).put("is_background", this.cx).put("duration_of_start_auto_speed", this.o).put("redirect_ip", this.cC).put("request_id", this.bM).put("backup_to_origin", this.cS).put("enable_strategy_performance_optimization", this.cK).put("strategy_start_up_delay", this.cL).put("request_id", this.bM).put("udp_probe_result", this.cV).put("quic_fallback_tcp", this.cT).put("enable_global_volume_balance", this.v).put("volume_balance_type", this.w).put("volume_balance_targetlufs", this.x).put("enable_strategy_trans_params", this.cN).put("enable_use_pty", this.cQ).put("enable_start_init_pty", this.cR).put("external_res", this.aw).put("enable_lower_res", this.ax).put("enable_low_res_startplay", this.ay);
            if (!this.az.equals(SchedulerSupport.NONE)) {
                put8.put("abr_default_res", this.az);
            }
            ArrayList<Integer> arrayList = this.cB;
            if (arrayList != null && !arrayList.isEmpty()) {
                put8.put("ab_group_id", new JSONArray((Collection) this.cB));
            }
            if (this.L == 1) {
                put8.put("liveio_error_msg", this.ch);
                put8.put("liveio_version", this.cj);
            }
            if (D()) {
                put8.put("rtc_get_width", this.dj.u());
                put8.put("rtc_get_height", this.dj.v());
            }
            if (!this.bB.equals(SchedulerSupport.NONE)) {
                put8.put("live_stream_session_id", this.bB);
            } else {
                put8.put("live_stream_session_id", this.z);
            }
            put8.put("live_vv_session_id", this.A);
            if (this.av.equals("auto")) {
                put8.put("auto_res", this.aA);
            }
            if (this.dj.H() == 1) {
                put8.put("texturerender_error", this.af);
            }
            if (this.dj.I() == 1 && this.dj.H() == 1) {
                if (this.dj.X()) {
                    if (this.dj.J() == 0) {
                        put8.put("sr_width", this.P * 2).put("sr_height", this.Q * 2);
                    } else if (this.dj.J() == 4) {
                        put8.put("sr_width", (this.P * 3) / 2).put("sr_height", (this.Q * 3) / 2);
                    }
                    this.ag = true;
                } else {
                    put8.put("sr_width", this.P).put("sr_height", this.Q);
                }
            }
            if (this.dj.o == 1 && this.dj.Z()) {
                put8.put("used_gaussican_blur", 1);
                put8.put("gaussican_blur_strength", this.cD);
            }
            if (this.dj.p == 1 && this.dj.aa()) {
                put8.put("used_lut_filter", 1);
            }
            if (this.dj.n == 1 && this.dj.H() == 1) {
                put8.put("used_sharpen", this.dj.Y() ? 1 : 0);
                if (!this.hd) {
                    this.hd = this.dj.Y();
                }
            }
            if ((this.as || this.au) && put8 != null) {
                put8.put("abr_strategy", this.at).put("defualt_res_bitrate", this.aD).put("stall_count_rad", this.aT);
            }
            if (TextUtils.equals(this.fn, "quic") || TextUtils.equals(this.fn, "quicu") || TextUtils.equals(this.fn, "h2q") || TextUtils.equals(this.fn, "h2qu")) {
                put8.put("quic_config_cached", this.di.aP).put("quic_CHLO_count", this.di.aQ);
            }
            if (TextUtils.equals(this.fn, "h2") || TextUtils.equals(this.fn, "h2q") || TextUtils.equals(this.fn, "h2qu")) {
                put8.put("h2_context_start_cost", this.di.aV);
                put8.put("h2_reused", this.di.aW);
                put8.put("h2_race_result", this.di.aM);
                put8.put("h2_negotiate_protocol", this.di.aL);
            }
            if (this.dj.m == 1) {
                put8.put("disable_video_render", this.bN);
            }
            int i = this.Y;
            if (i > 0) {
                put8.put("tsl_timeshift", i);
            }
            Map<String, String> map = this.bL;
            if (map != null) {
                Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    if (((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")).equals("Host")) {
                        put8.put("headers_host", ((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")).replace(" ", ""));
                        break;
                    }
                }
            }
            int i2 = this.bS;
            if (i2 != -1) {
                put8.put("fcdn_res_type", i2);
            }
            int i3 = this.bT;
            if (i3 != -1) {
                put8.put("fcdn_trans_strategy", i3);
            }
            if (!TextUtils.isEmpty(this.fn) && ((this.fn.equals("quic") || this.fn.equals("quicu")) && !TextUtils.isEmpty(this.di.aI))) {
                put8.put("ttquic_sdk_version", this.di.aI);
            }
            if (!TextUtils.isEmpty(this.fn) && (this.fn.equals("quic") || this.fn.equals("quicu") || this.fn.equals("h2q") || this.fn.equals("h2qu"))) {
                put8.put("quic_rej_count", this.di.aK);
                put8.put("quic_rej_reasons", this.di.aJ);
            }
            return put8;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public JSONObject a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("start_play_time", this.di.a).put("sdk_dns_analysis_end", this.di.b).put("first_frame_render_end", this.di.q).put(MonitorConstants.EXTRA_DOWNLOAD_RETRY_COUNT, this.eF);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return jSONObject;
    }

    private int F() {
        i iVar = this.dj;
        if (iVar != null) {
            return iVar.a();
        }
        return 0;
    }

    private int G() {
        i iVar = this.dj;
        if (iVar != null) {
            return iVar.al();
        }
        return -1;
    }

    public void a(int i) {
        this.fp = i;
    }

    public void b(String str) {
        this.fs = str;
    }

    public void a(String str, String str2) {
        if (this.bW != null) {
            this.bY = System.currentTimeMillis();
        }
        this.aN = System.currentTimeMillis();
        this.di.a = System.currentTimeMillis();
        if (s()) {
            this.hb = this.di.a;
        }
        this.di.aE = str2;
        this.f0do = str;
        this.dp = str;
        JSONObject b = b();
        this.B = 0L;
        if (b != null) {
            try {
                b.put("event_key", "start_play").put("rule_ids", this.y).put("set_surface_cost", this.ac).put("start_play_time", this.di.a).put("stream_data", this.ae).put("suggest_format", this.fm).put("play_format", this.dO).put("suggest_protocol", this.fo).put("suggest_access_code", this.ft).put("origin_url", this.fs).put("log_total_count_when_playing", this.B);
                if (TextUtils.equals(this.fn, "h2") || TextUtils.equals(this.fn, "h2q") || TextUtils.equals(this.fn, "h2qu")) {
                    b.remove("h2_context_start_cost");
                }
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                this.B++;
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void c(String str) {
        this.dp = str;
    }

    public void b(String str, String str2) {
        this.fm = str;
        this.dO = str2;
    }

    public void a(String str, String str2, String str3) {
        this.fo = str;
        this.fn = str2;
        this.ft = str3;
    }

    public void a(boolean z) {
        this.fu = z;
    }

    public void b(boolean z) {
        this.fv = z;
    }

    public long c() {
        return this.di.ad;
    }

    public long d() {
        return this.di.an;
    }

    public int e() {
        return this.eF;
    }

    public int f() {
        return (int) this.dX;
    }

    public void a(boolean z, boolean z2) {
        this.di.b = System.currentTimeMillis();
        c cVar = this.bW;
        if (cVar != null) {
            cVar.b = System.currentTimeMillis();
        }
        this.bn.b = System.currentTimeMillis();
        this.dL = z2;
        this.dN = z;
    }

    public void g() {
        if (this.dP) {
            return;
        }
        this.di.c = System.currentTimeMillis();
        c cVar = this.bW;
        if (cVar != null) {
            cVar.c = System.currentTimeMillis();
        }
    }

    public void h() {
        c cVar = this.bW;
        if (cVar != null) {
            cVar.t = System.currentTimeMillis();
        }
        if (this.dP) {
            return;
        }
        this.di.t = System.currentTimeMillis();
    }

    public void a(long j) {
        c cVar = this.di;
        if (cVar != null) {
            cVar.aq = j;
        }
        c cVar2 = this.bW;
        if (cVar2 != null) {
            cVar2.aq = j;
        }
    }

    public void a(JSONObject jSONObject, JSONArray jSONArray, String str) throws JSONException {
        JSONObject b = b();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            b.put(str2, jSONObject.getLong(str2));
        }
        if (b != null) {
            try {
                b.put("event_key", str).put("push_retry_stall", jSONArray).put("sei_source", this.di.at);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j = this.B;
                if (j > 0) {
                    this.B = j + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public long a(JSONArray jSONArray) throws JSONException {
        long j = 0;
        for (int i = 0; i < jSONArray.length(); i++) {
            j += jSONArray.getInt(i);
        }
        return j;
    }

    public void d(String str) {
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("sdk_version")) {
                this.dw = jSONObject.getString("sdk_version");
            }
            if (jSONObject.has("platform")) {
                this.dx = jSONObject.getString("platform");
            }
            if (jSONObject.has("os_version")) {
                this.dy = jSONObject.getString("os_version");
            }
            if (jSONObject.has("model")) {
                this.dz = jSONObject.getString("model");
            }
            if (jSONObject.has("start_time")) {
                this.dA = jSONObject.getString("start_time");
            }
            if (jSONObject.has("is_hardware_encode")) {
                this.dB = jSONObject.getInt("is_hardware_encode");
            }
            if (jSONObject.has("min_bitrate")) {
                this.dC = jSONObject.getInt("min_bitrate");
            }
            if (jSONObject.has("max_bitrate")) {
                this.dD = jSONObject.getInt("max_bitrate");
            }
            if (jSONObject.has("default_bitrate")) {
                this.dE = jSONObject.getInt("default_bitrate");
            }
            if (jSONObject.has("hit_node_optimize")) {
                this.dF = jSONObject.getInt("hit_node_optimize");
            }
            if (jSONObject.has("push_protocol")) {
                this.dG = jSONObject.getString("push_protocol");
            }
            if (jSONObject.has("qId")) {
                this.dH = jSONObject.getString("qId");
            }
            if (jSONObject.has("link_info")) {
                this.dI = jSONObject.getString("link_info");
            }
            if (jSONObject.has("h_id")) {
                this.bS = jSONObject.getInt("h_id");
            }
            if (jSONObject.has("s_id")) {
                this.bT = jSONObject.getInt("s_id");
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0217 A[Catch: JSONException -> 0x0424, TRY_ENTER, TryCatch #0 {JSONException -> 0x0424, blocks: (B:8:0x002a, B:10:0x003a, B:13:0x0044, B:15:0x004a, B:17:0x0050, B:19:0x0054, B:21:0x0058, B:22:0x005f, B:23:0x0089, B:25:0x008d, B:27:0x0093, B:29:0x0099, B:31:0x009d, B:32:0x00bb, B:33:0x00c1, B:34:0x0067, B:36:0x006b, B:38:0x0071, B:40:0x0075, B:41:0x007f, B:42:0x0085, B:45:0x00e7, B:48:0x00f3, B:49:0x0119, B:51:0x011f, B:53:0x0129, B:55:0x0131, B:56:0x0135, B:57:0x0139, B:59:0x013f, B:61:0x014e, B:62:0x015b, B:64:0x0161, B:65:0x016b, B:67:0x0171, B:68:0x017b, B:71:0x0183, B:73:0x01b0, B:75:0x01ba, B:80:0x0408, B:82:0x0410, B:84:0x041a, B:90:0x01c7, B:92:0x01cd, B:94:0x01d3, B:97:0x01df, B:99:0x01eb, B:100:0x01fb, B:102:0x0201, B:103:0x020d, B:106:0x0217, B:108:0x0223, B:109:0x0233, B:111:0x0239, B:112:0x0251, B:114:0x0257, B:116:0x0275, B:118:0x027d, B:119:0x029a, B:125:0x02ba, B:127:0x02c3, B:128:0x02ca, B:129:0x02dd, B:141:0x030e, B:154:0x0397, B:157:0x03a2, B:160:0x03af, B:163:0x03b9, B:165:0x03c8, B:166:0x03e3, B:170:0x0325, B:173:0x0330, B:176:0x033c, B:178:0x034d, B:179:0x0367, B:191:0x0189, B:193:0x018f, B:195:0x019a, B:196:0x0194, B:197:0x0157, B:198:0x00fc, B:200:0x0102, B:202:0x0111), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x027d A[Catch: JSONException -> 0x0424, TryCatch #0 {JSONException -> 0x0424, blocks: (B:8:0x002a, B:10:0x003a, B:13:0x0044, B:15:0x004a, B:17:0x0050, B:19:0x0054, B:21:0x0058, B:22:0x005f, B:23:0x0089, B:25:0x008d, B:27:0x0093, B:29:0x0099, B:31:0x009d, B:32:0x00bb, B:33:0x00c1, B:34:0x0067, B:36:0x006b, B:38:0x0071, B:40:0x0075, B:41:0x007f, B:42:0x0085, B:45:0x00e7, B:48:0x00f3, B:49:0x0119, B:51:0x011f, B:53:0x0129, B:55:0x0131, B:56:0x0135, B:57:0x0139, B:59:0x013f, B:61:0x014e, B:62:0x015b, B:64:0x0161, B:65:0x016b, B:67:0x0171, B:68:0x017b, B:71:0x0183, B:73:0x01b0, B:75:0x01ba, B:80:0x0408, B:82:0x0410, B:84:0x041a, B:90:0x01c7, B:92:0x01cd, B:94:0x01d3, B:97:0x01df, B:99:0x01eb, B:100:0x01fb, B:102:0x0201, B:103:0x020d, B:106:0x0217, B:108:0x0223, B:109:0x0233, B:111:0x0239, B:112:0x0251, B:114:0x0257, B:116:0x0275, B:118:0x027d, B:119:0x029a, B:125:0x02ba, B:127:0x02c3, B:128:0x02ca, B:129:0x02dd, B:141:0x030e, B:154:0x0397, B:157:0x03a2, B:160:0x03af, B:163:0x03b9, B:165:0x03c8, B:166:0x03e3, B:170:0x0325, B:173:0x0330, B:176:0x033c, B:178:0x034d, B:179:0x0367, B:191:0x0189, B:193:0x018f, B:195:0x019a, B:196:0x0194, B:197:0x0157, B:198:0x00fc, B:200:0x0102, B:202:0x0111), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03c8 A[Catch: JSONException -> 0x0424, TryCatch #0 {JSONException -> 0x0424, blocks: (B:8:0x002a, B:10:0x003a, B:13:0x0044, B:15:0x004a, B:17:0x0050, B:19:0x0054, B:21:0x0058, B:22:0x005f, B:23:0x0089, B:25:0x008d, B:27:0x0093, B:29:0x0099, B:31:0x009d, B:32:0x00bb, B:33:0x00c1, B:34:0x0067, B:36:0x006b, B:38:0x0071, B:40:0x0075, B:41:0x007f, B:42:0x0085, B:45:0x00e7, B:48:0x00f3, B:49:0x0119, B:51:0x011f, B:53:0x0129, B:55:0x0131, B:56:0x0135, B:57:0x0139, B:59:0x013f, B:61:0x014e, B:62:0x015b, B:64:0x0161, B:65:0x016b, B:67:0x0171, B:68:0x017b, B:71:0x0183, B:73:0x01b0, B:75:0x01ba, B:80:0x0408, B:82:0x0410, B:84:0x041a, B:90:0x01c7, B:92:0x01cd, B:94:0x01d3, B:97:0x01df, B:99:0x01eb, B:100:0x01fb, B:102:0x0201, B:103:0x020d, B:106:0x0217, B:108:0x0223, B:109:0x0233, B:111:0x0239, B:112:0x0251, B:114:0x0257, B:116:0x0275, B:118:0x027d, B:119:0x029a, B:125:0x02ba, B:127:0x02c3, B:128:0x02ca, B:129:0x02dd, B:141:0x030e, B:154:0x0397, B:157:0x03a2, B:160:0x03af, B:163:0x03b9, B:165:0x03c8, B:166:0x03e3, B:170:0x0325, B:173:0x0330, B:176:0x033c, B:178:0x034d, B:179:0x0367, B:191:0x0189, B:193:0x018f, B:195:0x019a, B:196:0x0194, B:197:0x0157, B:198:0x00fc, B:200:0x0102, B:202:0x0111), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03e3 A[Catch: JSONException -> 0x0424, TryCatch #0 {JSONException -> 0x0424, blocks: (B:8:0x002a, B:10:0x003a, B:13:0x0044, B:15:0x004a, B:17:0x0050, B:19:0x0054, B:21:0x0058, B:22:0x005f, B:23:0x0089, B:25:0x008d, B:27:0x0093, B:29:0x0099, B:31:0x009d, B:32:0x00bb, B:33:0x00c1, B:34:0x0067, B:36:0x006b, B:38:0x0071, B:40:0x0075, B:41:0x007f, B:42:0x0085, B:45:0x00e7, B:48:0x00f3, B:49:0x0119, B:51:0x011f, B:53:0x0129, B:55:0x0131, B:56:0x0135, B:57:0x0139, B:59:0x013f, B:61:0x014e, B:62:0x015b, B:64:0x0161, B:65:0x016b, B:67:0x0171, B:68:0x017b, B:71:0x0183, B:73:0x01b0, B:75:0x01ba, B:80:0x0408, B:82:0x0410, B:84:0x041a, B:90:0x01c7, B:92:0x01cd, B:94:0x01d3, B:97:0x01df, B:99:0x01eb, B:100:0x01fb, B:102:0x0201, B:103:0x020d, B:106:0x0217, B:108:0x0223, B:109:0x0233, B:111:0x0239, B:112:0x0251, B:114:0x0257, B:116:0x0275, B:118:0x027d, B:119:0x029a, B:125:0x02ba, B:127:0x02c3, B:128:0x02ca, B:129:0x02dd, B:141:0x030e, B:154:0x0397, B:157:0x03a2, B:160:0x03af, B:163:0x03b9, B:165:0x03c8, B:166:0x03e3, B:170:0x0325, B:173:0x0330, B:176:0x033c, B:178:0x034d, B:179:0x0367, B:191:0x0189, B:193:0x018f, B:195:0x019a, B:196:0x0194, B:197:0x0157, B:198:0x00fc, B:200:0x0102, B:202:0x0111), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x034d A[Catch: JSONException -> 0x0424, TryCatch #0 {JSONException -> 0x0424, blocks: (B:8:0x002a, B:10:0x003a, B:13:0x0044, B:15:0x004a, B:17:0x0050, B:19:0x0054, B:21:0x0058, B:22:0x005f, B:23:0x0089, B:25:0x008d, B:27:0x0093, B:29:0x0099, B:31:0x009d, B:32:0x00bb, B:33:0x00c1, B:34:0x0067, B:36:0x006b, B:38:0x0071, B:40:0x0075, B:41:0x007f, B:42:0x0085, B:45:0x00e7, B:48:0x00f3, B:49:0x0119, B:51:0x011f, B:53:0x0129, B:55:0x0131, B:56:0x0135, B:57:0x0139, B:59:0x013f, B:61:0x014e, B:62:0x015b, B:64:0x0161, B:65:0x016b, B:67:0x0171, B:68:0x017b, B:71:0x0183, B:73:0x01b0, B:75:0x01ba, B:80:0x0408, B:82:0x0410, B:84:0x041a, B:90:0x01c7, B:92:0x01cd, B:94:0x01d3, B:97:0x01df, B:99:0x01eb, B:100:0x01fb, B:102:0x0201, B:103:0x020d, B:106:0x0217, B:108:0x0223, B:109:0x0233, B:111:0x0239, B:112:0x0251, B:114:0x0257, B:116:0x0275, B:118:0x027d, B:119:0x029a, B:125:0x02ba, B:127:0x02c3, B:128:0x02ca, B:129:0x02dd, B:141:0x030e, B:154:0x0397, B:157:0x03a2, B:160:0x03af, B:163:0x03b9, B:165:0x03c8, B:166:0x03e3, B:170:0x0325, B:173:0x0330, B:176:0x033c, B:178:0x034d, B:179:0x0367, B:191:0x0189, B:193:0x018f, B:195:0x019a, B:196:0x0194, B:197:0x0157, B:198:0x00fc, B:200:0x0102, B:202:0x0111), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0367 A[Catch: JSONException -> 0x0424, TryCatch #0 {JSONException -> 0x0424, blocks: (B:8:0x002a, B:10:0x003a, B:13:0x0044, B:15:0x004a, B:17:0x0050, B:19:0x0054, B:21:0x0058, B:22:0x005f, B:23:0x0089, B:25:0x008d, B:27:0x0093, B:29:0x0099, B:31:0x009d, B:32:0x00bb, B:33:0x00c1, B:34:0x0067, B:36:0x006b, B:38:0x0071, B:40:0x0075, B:41:0x007f, B:42:0x0085, B:45:0x00e7, B:48:0x00f3, B:49:0x0119, B:51:0x011f, B:53:0x0129, B:55:0x0131, B:56:0x0135, B:57:0x0139, B:59:0x013f, B:61:0x014e, B:62:0x015b, B:64:0x0161, B:65:0x016b, B:67:0x0171, B:68:0x017b, B:71:0x0183, B:73:0x01b0, B:75:0x01ba, B:80:0x0408, B:82:0x0410, B:84:0x041a, B:90:0x01c7, B:92:0x01cd, B:94:0x01d3, B:97:0x01df, B:99:0x01eb, B:100:0x01fb, B:102:0x0201, B:103:0x020d, B:106:0x0217, B:108:0x0223, B:109:0x0233, B:111:0x0239, B:112:0x0251, B:114:0x0257, B:116:0x0275, B:118:0x027d, B:119:0x029a, B:125:0x02ba, B:127:0x02c3, B:128:0x02ca, B:129:0x02dd, B:141:0x030e, B:154:0x0397, B:157:0x03a2, B:160:0x03af, B:163:0x03b9, B:165:0x03c8, B:166:0x03e3, B:170:0x0325, B:173:0x0330, B:176:0x033c, B:178:0x034d, B:179:0x0367, B:191:0x0189, B:193:0x018f, B:195:0x019a, B:196:0x0194, B:197:0x0157, B:198:0x00fc, B:200:0x0102, B:202:0x0111), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0410 A[Catch: JSONException -> 0x0424, TryCatch #0 {JSONException -> 0x0424, blocks: (B:8:0x002a, B:10:0x003a, B:13:0x0044, B:15:0x004a, B:17:0x0050, B:19:0x0054, B:21:0x0058, B:22:0x005f, B:23:0x0089, B:25:0x008d, B:27:0x0093, B:29:0x0099, B:31:0x009d, B:32:0x00bb, B:33:0x00c1, B:34:0x0067, B:36:0x006b, B:38:0x0071, B:40:0x0075, B:41:0x007f, B:42:0x0085, B:45:0x00e7, B:48:0x00f3, B:49:0x0119, B:51:0x011f, B:53:0x0129, B:55:0x0131, B:56:0x0135, B:57:0x0139, B:59:0x013f, B:61:0x014e, B:62:0x015b, B:64:0x0161, B:65:0x016b, B:67:0x0171, B:68:0x017b, B:71:0x0183, B:73:0x01b0, B:75:0x01ba, B:80:0x0408, B:82:0x0410, B:84:0x041a, B:90:0x01c7, B:92:0x01cd, B:94:0x01d3, B:97:0x01df, B:99:0x01eb, B:100:0x01fb, B:102:0x0201, B:103:0x020d, B:106:0x0217, B:108:0x0223, B:109:0x0233, B:111:0x0239, B:112:0x0251, B:114:0x0257, B:116:0x0275, B:118:0x027d, B:119:0x029a, B:125:0x02ba, B:127:0x02c3, B:128:0x02ca, B:129:0x02dd, B:141:0x030e, B:154:0x0397, B:157:0x03a2, B:160:0x03af, B:163:0x03b9, B:165:0x03c8, B:166:0x03e3, B:170:0x0325, B:173:0x0330, B:176:0x033c, B:178:0x034d, B:179:0x0367, B:191:0x0189, B:193:0x018f, B:195:0x019a, B:196:0x0194, B:197:0x0157, B:198:0x00fc, B:200:0x0102, B:202:0x0111), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 1065
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.a_.b.e(java.lang.String):void");
    }

    public void i() {
        f("retry");
    }

    public void f(String str) {
        this.fr = str;
        this.fq = 1;
    }

    public void a(String str, String str2, String str3, int i) {
        if (this.dj == null || this.dh == null) {
            return;
        }
        this.hi = true;
        try {
            JSONObject b = b();
            JSONObject put = b.put("event_key", "switch_url");
            if (str == null) {
                str = "null";
            }
            JSONObject put2 = put.put("last_cdn_play_url", str);
            if (str2 == null) {
                str2 = "null";
            }
            put2.put("next_cdn_play_url", str2).put("res_bitrate", this.aC).put("last_res", this.aB).put("code", i).put("reason", str3);
            this.dh.onMonitorLog(b, "live_client_monitor_log");
            long j = this.B;
            if (j > 0) {
                this.B = j + 1;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void g(String str) {
        if (this.dj == null || this.dh == null) {
            return;
        }
        try {
            JSONObject b = b();
            b.put("event_key", "recved_spspps").put("spspps", str);
            this.dh.onMonitorLog(b, "live_client_monitor_log");
            long j = this.B;
            if (j > 0) {
                this.B = j + 1;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void h(String str) {
        if (this.dj == null || this.dh == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (str != null) {
                jSONObject.put("product_line", "rts");
                jSONObject.put("rtc_trace_info", str);
                if (!str.isEmpty() && str.contains("rts_play_stop")) {
                    this.bC = new JSONObject(str).optString("event_message");
                }
            }
            this.dh.onMonitorLog(jSONObject, "live_webrtc_monitor_log");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void b(JSONObject jSONObject) {
        if (jSONObject.has("event_message")) {
            String optString = jSONObject.optString("event_message");
            String str = de;
            d.b(str, "eventMessage:" + optString);
            if (TextUtils.isEmpty(optString) || !jSONObject.has("phase_timestamp")) {
                return;
            }
            if (TextUtils.equals("dns resolved", optString)) {
                if (jSONObject.has("request_ip")) {
                    String optString2 = jSONObject.optString("request_ip");
                    if (!optString2.equals(this.bu)) {
                        this.dq = optString2;
                        this.bv = 0;
                    } else {
                        this.bv = 1;
                    }
                }
                this.bw = Long.parseLong(jSONObject.optString("phase_timestamp"));
                d.b(str, "mRtcDnsTimeStamp:" + this.bw);
                return;
            }
            if (TextUtils.equals("tcp connected", optString) || TextUtils.equals("quic connected", optString) || TextUtils.equals("send request", optString)) {
                this.bx = Long.parseLong(jSONObject.optString("phase_timestamp"));
                d.b(str, "mRtcTcpConnectTimeStamp:" + this.bx);
                return;
            }
            if (TextUtils.equals("tls handshaked", optString)) {
                this.by = Long.parseLong(jSONObject.optString("phase_timestamp"));
                d.b(str, "mRtcTlsHandshakedTimeStamp:" + this.by);
                return;
            }
            if (TextUtils.equals("response received", optString) || TextUtils.equals("remote answer got", optString)) {
                this.bz = Long.parseLong(jSONObject.optString("phase_timestamp"));
                d.b(str, "mRtcTcpFirstPackageTimeStamp:" + this.bz);
            }
        }
    }

    public void i(String str) {
        if (this.dj == null || this.dh == null || str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            d.b(de, "recv event notify: " + jSONObject);
            b(jSONObject);
        } catch (Exception e2) {
            d.d(de, "recv event notify error occurs error:" + e2.toString());
        }
    }

    public void a(long j, long j2) {
        c cVar;
        this.dP = true;
        this.fy = this.eF;
        this.fz = this.aZ;
        this.dQ = System.currentTimeMillis();
        if (s()) {
            this.hc = this.dQ;
        }
        if (this.dj == null || this.dh == null || (cVar = this.di) == null) {
            return;
        }
        try {
            cVar.af = System.currentTimeMillis();
            if (s()) {
                c cVar2 = this.di;
                cVar2.ag = cVar2.af;
            }
            this.dj.a(this.di, 0);
            JSONObject a2 = a(this.di, j, this.dN, j2);
            this.ci = this.dQ - this.di.a;
            if (D()) {
                d.c("RTS_PLAYER_LOG", "mFirstFrameView:" + this.ci);
                d.c("RTS_PLAYER_LOG", "startPlayTime:" + this.di.a + ",mFirstFrameTimestamp:" + this.dQ);
                StringBuilder sb = new StringBuilder();
                sb.append("rtc_inited_end:");
                sb.append(this.di.bc);
                d.c("RTS_PLAYER_LOG", sb.toString());
                d.c("RTS_PLAYER_LOG", "rtc_offer_send_end:" + this.di.bh);
                d.c("RTS_PLAYER_LOG", "rtc_answer_recv_end:" + this.di.bi);
                d.c("RTS_PLAYER_LOG", "rtc_ice_connected_time:" + this.di.bl);
                d.c("RTS_PLAYER_LOG", "first_video_package_end:" + this.di.m);
                d.c("RTS_PLAYER_LOG", "first_video_frame_decode_end:" + this.di.o);
                d.c("RTS_PLAYER_LOG", "first_frame_render_end:" + this.di.q);
            }
            String str = this.dO;
            if (str != null && ("cmaf".equals(str) || "avph".equals(this.dO))) {
                a2.put("video_dns_analysis_end", this.di.N).put("audio_dns_analysis_end", this.di.O).put("video_tcp_connect_time", this.di.L).put("audio_tcp_connect_time", this.di.M).put("video_tcp_first_packet_time", this.di.P).put("audio_tcp_first_packet_time", this.di.Q).put("video_http_req_finish_time", this.di.R).put("audio_http_req_finish_time", this.di.S).put("video_http_res_finish_time", this.di.T).put("audio_http_res_finish_time", this.di.U);
                if ("cmaf".equals(this.dO)) {
                    a2.put("cmaf_mpd_dns_analysis_end", this.di.z).put("cmaf_sdk_version", this.di.H).put("cmaf_mpd_tcp_connect_time", this.di.A).put("cmaf_mpd_tcp_first_package_end", this.di.C).put("cmaf_mpd_http_req_finish_time", this.di.B).put("cmaf_mpd_http_res_finish_time", this.di.D).put("cmaf_audio_firstseg_connect_time", this.di.F).put("cmaf_video_firstseg_connect_time", this.di.G).put("cmaf_mpd_connect_time", this.di.E).put("enable_preload", this.da).put("audioHttpxRequestCached", this.db).put("videoHttpxRequestCached", this.dc);
                }
                c(a2);
                d(a2);
            }
            this.dh.onMonitorLog(a2, "live_client_monitor_log");
            long j3 = this.B;
            if (j3 > 0) {
                this.B = j3 + 1;
            }
            this.l = "1.0:" + this.dQ;
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void b(int i) {
        i iVar;
        if (this.dP || (iVar = this.dj) == null || this.dh == null) {
            return;
        }
        iVar.a(this.di, 2);
        JSONObject b = b();
        if (b != null) {
            try {
                b.put("event_key", "first_frame_failed").put("start_time", System.currentTimeMillis()).put("reason", i);
                c(b);
                d(b);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j = this.B;
                if (j > 0) {
                    this.B = j + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void j() {
        c cVar;
        i iVar = this.dj;
        if (iVar == null || this.dh == null || (cVar = this.di) == null) {
            return;
        }
        int i = 1;
        this.dd = 1;
        iVar.a(cVar, 10);
        JSONObject b = b();
        if (b != null) {
            try {
                JSONObject put = b.put("event_key", "first_frame_live");
                if (!this.dP) {
                    i = 0;
                }
                put.put("is_stream_received", i).put("is_stream_received_live", this.dd).put("audio_live_open", this.di.bu).put("video_live_open", this.di.bv).put("audio_live_connect_end", this.di.bw).put("video_live_connect_end", this.di.bx).put("first_live_audio_packet_end", this.di.by).put("first_live_video_packet_end", this.di.bz).put("first_live_audio_frame_render_end", this.di.bA).put("first_live_video_frame_render_end", this.di.bB).put("enable_preload", this.da).put("audioHttpxRequestCached", this.db).put("videoHttpxRequestCached", this.dc).put("start", this.di.a).put("sdk_dns_analysis_end", this.di.b).put("http_req_finish_time", this.di.ab).put("http_res_finish_time", this.di.ac).put("first_video_package_end", this.di.m).put("first_audio_package_end", this.di.n).put("first_video_frame_decode_end", this.di.o).put("first_audio_frame_decode_end", this.di.p).put("first_frame_from_player_core", this.di.s).put("first_frame_render_end", this.di.q).put("video_param_send_outlet_time", this.di.ax).put("first_video_frame_send_outlet_time", this.di.ay).put("video_first_pkt_pts", this.di.W).put("audio_first_pkt_pts", this.di.Y).put("video_buffer_time", this.di.al).put("audio_buffer_time", this.di.am).put(MonitorConstants.DOWNLOAD_SPEED, this.di.aj).put("suggest_format", this.fm).put("suggest_protocol", this.fo);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j = this.B;
                if (j > 0) {
                    this.B = j + 1;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private JSONObject a(c cVar, long j, boolean z, long j2) throws JSONException {
        JSONObject b = b();
        if (b == null) {
            return null;
        }
        b.put("event_key", "first_frame").put("total_cost", cVar.q - cVar.a).put("last_retry_end", j).put("hit_cache", z ? 1 : 0).put("start", cVar.a).put("sdk_dns_analysis_end", cVar.b).put("prepare_block_end", cVar.c).put("tfo_fall_back_time", cVar.y <= 0 ? cVar.f1275d : cVar.y).put("pre_connect", this.eV).put("http_req_finish_time", cVar.ab).put("http_res_finish_time", cVar.ac).put("first_video_package_end", cVar.m).put("first_audio_package_end", cVar.n).put("first_video_frame_decode_end", cVar.o).put("first_audio_frame_decode_end", cVar.p).put("first_frame_from_player_core", cVar.s).put("first_frame_render_end", cVar.q).put("video_param_send_outlet_time", cVar.ax).put("first_video_frame_send_outlet_time", cVar.ay).put("set_surface_time", this.ad).put("set_surface_cost", this.ac).put("video_render_type", cVar.az).put("video_device_open_start", cVar.u).put("video_device_open_end", cVar.v).put("audio_device_open_start", cVar.w).put("audio_device_open_end", cVar.x).put("video_device_wait_start", cVar.aC).put("video_device_wait_end", cVar.aD).put("find_stream_info_start", cVar.aA).put("find_stream_info_end", cVar.aB).put("video_first_pkt_pos", cVar.V).put("video_first_pkt_pts", cVar.W).put("audio_first_pkt_pos", cVar.X).put("audio_first_pkt_pts", cVar.Y).put("video_buffer_time", this.di.al).put("audio_buffer_time", this.di.am).put(MonitorConstants.DOWNLOAD_SPEED, this.di.aj).put("stall_time", j2).put("first_sei_delay", this.di.as).put("response_header_X-Server-IP", this.di.aG).put("response_header_Via", this.di.aH).put("prepare_end", cVar.t).put("drop_audio_pts_diff", cVar.Z).put("drop_audio_cost", cVar.aa).put("enable_tcp_fast_open", this.bj).put("tfo_success", cVar.bq).put("abr_check_enhance", this.bm).put("optimize_backup_ips", this.bl == null ? new JSONArray() : new JSONArray((Collection) this.bl)).put("suggest_format", this.fm).put("suggest_protocol", this.fo).put("suggest_access_code", this.ft).put("container_fps", this.ai).put("used_drm", this.cy).put("ipv6_probe_result", cVar.bt).put("http_open_start", cVar.f1278g).put("trans_open_start", cVar.h).put("socket_create_end", cVar.j).put("3xx_happen_time", cVar.k).put("trans_strategy_params", this.cO).put("trans_strategy_params_bandwidth", this.cP);
        if (this.cy == 1) {
            b.put("drm_get_secret_key_end", this.cA);
        }
        if (D()) {
            b.put("player_dns_analysis_end", this.bw);
            b.put("rtc_use_sdk_dns", this.bv);
            b.put("tcp_connect_end", this.bx);
            b.put("rtc_tls_handshake_end", this.by);
            b.put("tcp_first_package_end", this.bz);
            b.put("rtc_inited_end", cVar.bc);
            b.put("rtc_offer_send_end", cVar.bh);
            b.put("rtc_answer_recv_end", cVar.bi);
            b.put("rtc_ice_connected_time", cVar.bl);
            b.put("rtc_start_end", cVar.bm);
            b.put("rtc_preload_result", this.hh);
        } else {
            b.put("player_dns_analysis_end", cVar.f1275d);
            b.put("player_open_input_start", cVar.f1276e);
            b.put("tcp_connect_end", "kcp".equals(this.fn) ? cVar.f1275d : cVar.f1277f);
            b.put("tcp_first_package_end", cVar.l);
        }
        int i = this.t;
        if (i != -1) {
            b.put("audio_timescale_enable", i);
        }
        if (this.aG) {
            b.put("abr_startup_bitrate", cVar.ak);
        }
        if (TextUtils.equals(this.fn, "quic") || TextUtils.equals(this.fn, "quicu")) {
            a(b, this.al);
        }
        if (TextUtils.equals(this.fn, "h2") || TextUtils.equals(this.fn, "h2q") || TextUtils.equals(this.fn, "h2qu")) {
            a(b, this.ak);
        }
        if (TextUtils.equals(this.dO, "avph")) {
            a(b, this.am);
        }
        if (TextUtils.equals(this.dO, "cmaf")) {
            a(b, this.ao);
            b.put("cmaf_start_seq_no_diff", this.di.K);
        }
        return b;
    }

    public void a(int i, boolean z) {
        this.dS = -100015;
        if (z) {
            this.dj.a(this.di, 5);
            long currentTimeMillis = System.currentTimeMillis();
            this.dU = currentTimeMillis;
            if (this.ew == 0) {
                this.ew = currentTimeMillis;
            }
            if (this.bV == 1) {
                if (this.fX == 0) {
                    this.fX = currentTimeMillis;
                }
                this.ga = this.dS;
            }
            this.dV = currentTimeMillis;
            this.dW = i;
            this.ep = true;
            if (this.eZ == null) {
                this.eZ = new ArrayList<>();
            }
            this.fa = this.dU - this.di.a;
        }
    }

    public void c(int i) {
        if (this.dS == -100015) {
            this.dS = 0;
        }
        if (this.ep) {
            this.ep = false;
            this.dj.a(this.di, 6);
            JSONObject b = b();
            if (this.eZ == null) {
                this.eZ = new ArrayList<>();
            }
            this.eZ.add(Long.valueOf(this.fa));
            this.eZ.add(Long.valueOf(-(System.currentTimeMillis() - this.di.a)));
            if (this.ex == 0) {
                this.ex = System.currentTimeMillis();
            }
            if (this.bV == 1 && this.fY == 0) {
                this.fY = System.currentTimeMillis();
            }
            if (b == null || this.dU == 0) {
                return;
            }
            try {
                if (this.dV != 0) {
                    this.eq++;
                    this.er = (int) (this.er + (System.currentTimeMillis() - this.dV));
                    if (s()) {
                        this.ef++;
                        this.eg = (int) (this.eg + (System.currentTimeMillis() - this.dV));
                    }
                }
                this.dX++;
                this.dY += System.currentTimeMillis() - this.dU;
                this.hf += System.currentTimeMillis() - this.dU;
                if (s()) {
                    this.ea++;
                    this.dZ += System.currentTimeMillis() - this.dU;
                }
                if (this.bV == 1) {
                    this.fR++;
                    this.fS += System.currentTimeMillis() - this.dU;
                }
                this.aL++;
                this.aM += System.currentTimeMillis() - this.dU;
                b.put("event_key", "stall").put("stall_start", this.dU).put("stall_end", System.currentTimeMillis()).put("video_buffer_time_stall_start", this.di.aX).put("audio_buffer_time_stall_start", this.di.aY).put("video_buffer_time_stall_end", this.di.aZ).put("audio_buffer_time_stall_end", this.di.ba).put("last_res", this.aB).put("reason", this.dW).put("recover_reason", i);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j = this.B;
                if (j > 0) {
                    this.B = j + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(long j, String str, boolean z) {
        if (this.dj == null || this.dh == null) {
            return;
        }
        try {
            JSONObject b = b();
            b.put("event_key", "abr_switch").put("auto_switch", z ? 1 : 0).put("target_resoultion", str).put("predict_bitrate", j).put("abr_switch_info", this.aS).put("cur_download_speed", this.aO).put("cur_audio_buffer_time", this.aP).put("cur_video_buffer_time", this.aQ).put("stall_count", this.dX).put("switch_cost", this.aR).put("use_expect_bitrate", this.bR);
            this.bR = 0;
            this.dh.onMonitorLog(b, "live_client_monitor_log");
            long j2 = this.B;
            if (j2 > 0) {
                this.B = j2 + 1;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void a(long j, String str) {
        long currentTimeMillis;
        long j2;
        if (this.dj == null || this.dh == null) {
            return;
        }
        if (this.bZ > this.aN) {
            currentTimeMillis = System.currentTimeMillis();
            j2 = this.bY;
        } else {
            currentTimeMillis = System.currentTimeMillis();
            j2 = this.aN;
        }
        long j3 = currentTimeMillis - j2;
        try {
            JSONObject b = b();
            b.put("event_key", "abr_session").put("current_resolution", this.aA).put("current_bitrate", this.aH).put("previous_resolution", this.aJ).put("previous_bitrate", this.aK).put("stall_count", this.aL).put("stall_time", this.aM).put("startup_type", this.aI).put("play_time", j3).put("switch_cost", this.aR);
            this.dh.onMonitorLog(b, "live_client_monitor_log");
            long j4 = this.B;
            if (j4 > 0) {
                this.B = j4 + 1;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        H();
        this.aN = System.currentTimeMillis();
        this.aI = ((long) this.aH) > this.aK ? 3 : 4;
    }

    private void H() {
        this.aL = 0L;
        this.aM = 0L;
    }

    public void a(long j, int i, boolean z, boolean z2) {
        i iVar;
        this.hg = 1L;
        if (j > System.currentTimeMillis() - this.di.a || j <= i) {
            d.b(de, "abnormal render stall time" + j);
            return;
        }
        if (z) {
            d.b(de, "video render stall time " + j);
            this.es = this.es + 1;
            this.el = this.el + 1;
            this.et = (int) (((long) this.et) + j);
            this.em += j;
            if (this.bV == 1) {
                this.fT++;
                this.fU += j;
            }
            long currentTimeMillis = System.currentTimeMillis() - this.di.q;
            if (this.fc.equals(SchedulerSupport.NONE)) {
                this.fc = currentTimeMillis + ":" + j;
            } else {
                this.fc += "," + currentTimeMillis + ":" + j;
            }
            if (s()) {
                this.eb++;
                this.ec += j;
                this.eh++;
                this.ei = (int) (this.ei + j);
            }
        } else {
            d.b(de, "audio render stall time " + j);
            this.eu = this.eu + 1;
            this.en = this.en + 1;
            this.ev = (int) (((long) this.ev) + j);
            this.eo += j;
            if (this.bV == 1) {
                this.fV++;
                this.fW += j;
            }
            long currentTimeMillis2 = System.currentTimeMillis() - this.di.q;
            if (this.fb.equals(SchedulerSupport.NONE)) {
                this.fb = currentTimeMillis2 + ":" + j;
            } else {
                this.fb += "," + currentTimeMillis2 + ":" + j;
            }
            if (s()) {
                this.ed++;
                this.ee += j;
                this.ej++;
                this.ek = (int) (this.ek + j);
            }
        }
        if (z2) {
            this.dj.a(this.di, 4);
            JSONObject b = b();
            if (b != null) {
                try {
                    b.put("event_key", "render_stall").put(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, z ? MediaFormat.KEY_VIDEO : MediaFormat.KEY_AUDIO).put("stall_time", j).put("video_buffer_time", this.di.al).put("audio_buffer_time", this.di.am);
                    if (z && D() && (iVar = this.dj) != null) {
                        String M = iVar.M();
                        if (!TextUtils.isEmpty(M)) {
                            b.put("rtc_stat_info", M);
                        }
                    }
                    this.dh.onMonitorLog(b, "live_client_monitor_log");
                    long j2 = this.B;
                    if (j2 > 0) {
                        this.B = j2 + 1;
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void a(long j, int i, boolean z) {
        if (j > System.currentTimeMillis() - this.di.a || j <= i) {
            d.b(de, "abnormal demux stall time" + j);
            return;
        }
        if (z) {
            this.gg++;
            this.gh += j;
            if (s()) {
                this.gz++;
                this.gA += j;
            }
        } else {
            this.gi++;
            this.gj += j;
            if (s()) {
                this.gB++;
                this.gC += j;
            }
        }
        JSONObject b = b();
        if (b != null) {
            try {
                b.put("event_key", "demux_stall").put(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, z ? MediaFormat.KEY_VIDEO : MediaFormat.KEY_AUDIO).put("stall_time", j);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j2 = this.B;
                if (j2 > 0) {
                    this.B = j2 + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void b(long j, int i, boolean z) {
        if (j > System.currentTimeMillis() - this.di.a || j <= i) {
            d.b(de, "abnormal decode stall time" + j);
            return;
        }
        if (z) {
            this.gc++;
            this.gd += j;
            if (s()) {
                this.gv++;
                this.gw += j;
            }
        } else {
            this.ge++;
            this.gf += j;
            if (s()) {
                this.gx++;
                this.gy += j;
            }
        }
        JSONObject b = b();
        if (b != null) {
            try {
                b.put("event_key", "decode_stall").put(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, z ? MediaFormat.KEY_VIDEO : MediaFormat.KEY_AUDIO).put("stall_time", j);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j2 = this.B;
                if (j2 > 0) {
                    this.B = j2 + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(long j, boolean z) {
        if (j > System.currentTimeMillis() - this.di.a) {
            d.b(de, "abnormal rtc decode stall time" + j);
            return;
        }
        JSONObject b = b();
        if (b != null) {
            try {
                b.put("event_key", "rtc_decode_stall").put(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, z ? MediaFormat.KEY_VIDEO : MediaFormat.KEY_AUDIO).put("decode_stall_time", j);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j2 = this.B;
                if (j2 > 0) {
                    this.B = j2 + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        JSONObject b = b();
        if (b != null) {
            try {
                b.put("event_key", "stall_counter").put(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, MediaFormat.KEY_VIDEO).put("render_stall_200_duration", j / 1000).put("render_stall_200_count", j % 1000).put("render_stall_300_duration", j2 / 1000).put("render_stall_300_count", j2 % 1000).put("render_stall_400_duration", j3 / 1000).put("render_stall_400_count", j3 % 1000).put("render_stall_500_duration", j4 / 1000).put("render_stall_500_count", j4 % 1000).put("demuxer_stall_500_duration", j5 / 1000).put("demuxer_stall_500_count", j5 % 1000).put("decode_pre_stall_500_duration", j6 / 1000).put("decode_pre_stall_500_count", j6 % 1000).put("decode_post_stall_500_duration", j7 / 1000).put("decode_post_stall_500_count", j7 % 1000);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j8 = this.B;
                if (j8 > 0) {
                    this.B = j8 + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void b(long j, boolean z) {
        JSONObject b = b();
        if (b != null) {
            try {
                b.put("event_key", "pts_back").put(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, z ? MediaFormat.KEY_VIDEO : MediaFormat.KEY_AUDIO).put("pts_back_diff", j);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void b(long j) {
        this.di.r = j;
        if (this.bV == 1) {
            this.ca = j;
        }
    }

    public void j(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                i4 = jSONObject.has("streamid") ? jSONObject.optInt("streamid") : -1;
                try {
                    i3 = jSONObject.has("start") ? jSONObject.optInt("start") : -1;
                    try {
                        i2 = jSONObject.has("end") ? jSONObject.optInt("end") : -1;
                        try {
                            r8 = jSONObject.has("drop_per") ? jSONObject.optDouble("drop_per", 0.0d) : 0.0d;
                            i = jSONObject.has(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE) ? jSONObject.optInt(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, 0) : -1;
                            try {
                                if (jSONObject.has("c_drop_use_max_time")) {
                                    this.gu = jSONObject.optInt("c_drop_use_max_time", 0);
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                e.printStackTrace();
                                if (i4 != -1) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        } catch (JSONException e3) {
                            e = e3;
                            i = -1;
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        i = -1;
                        i2 = -1;
                    }
                } catch (JSONException e5) {
                    e = e5;
                    i = -1;
                    i2 = -1;
                    i3 = -1;
                }
            } catch (JSONException e6) {
                e = e6;
                i = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
            }
            if (i4 != -1 || i3 == -1 || i2 == -1 || (i5 = i2 - i3) < 0) {
                return;
            }
            long currentTimeMillis = this.dP ? System.currentTimeMillis() - this.dQ : 0L;
            if (i == 0) {
                j = currentTimeMillis;
                this.gt++;
            } else {
                j = currentTimeMillis;
                if (i == 1) {
                    this.gs++;
                }
            }
            if (i4 == 9) {
                double d2 = r8;
                this.gq++;
                this.gm++;
                long j2 = i5;
                this.gr += j2;
                this.gn += j2;
                if (s()) {
                    this.gF++;
                    this.gJ++;
                    this.gG += j2;
                    this.gK += j2;
                }
                if (!this.dP) {
                    this.gL += j2;
                    this.gM++;
                    if (this.fk.equals(SchedulerSupport.NONE)) {
                        this.fk = "-1:" + i5;
                        return;
                    }
                    this.fk += ",-1:" + i5;
                    return;
                }
                int i6 = this.cb;
                if (i6 != -1 && j < i6) {
                    this.gP += j2;
                    this.gQ++;
                }
                int i7 = this.cc;
                if (i7 != -1 && j < i7) {
                    this.gR += j2;
                    this.gS++;
                }
                int i8 = this.cd;
                if (i8 != -1 && j < i8) {
                    this.gT += j2;
                    this.gU++;
                }
                System.currentTimeMillis();
                long j3 = this.di.q;
                if (this.fk.equals(SchedulerSupport.NONE)) {
                    this.fk = i + ":" + (i3 - this.di.W) + ":" + (i2 - this.di.W) + ":" + d2;
                    return;
                }
                this.fk += "," + i + ":" + (i3 - this.di.W) + ":" + (i2 - this.di.W) + ":" + d2;
                return;
            }
            if (i4 == 8) {
                this.go++;
                this.gk++;
                int i9 = i2;
                long j4 = i5;
                this.gp += j4;
                this.gl += j4;
                if (s()) {
                    this.gD++;
                    this.gH++;
                    this.gE += j4;
                    this.gI += j4;
                }
                if (!this.dP) {
                    this.gN += j4;
                    this.gO++;
                    if (this.fj.equals(SchedulerSupport.NONE)) {
                        this.fj = "-1:" + i5;
                        return;
                    }
                    this.fj += ",-1:" + i5;
                    return;
                }
                int i10 = this.cb;
                if (i10 != -1 && j < i10) {
                    this.gV += j4;
                    this.gW++;
                }
                int i11 = this.cc;
                if (i11 != -1 && j < i11) {
                    this.gX += j4;
                    this.gY++;
                }
                int i12 = this.cd;
                if (i12 != -1 && j < i12) {
                    this.gZ += j4;
                    this.ha++;
                }
                System.currentTimeMillis();
                long j5 = this.di.q;
                if (this.fj.equals(SchedulerSupport.NONE)) {
                    this.fj = i + ":" + (i3 - this.di.Y) + ":" + (i9 - this.di.Y) + ":" + r8;
                    return;
                }
                this.fj += i + ":" + (i3 - this.di.Y) + ":" + (i9 - this.di.Y) + ":" + r8;
            }
        }
    }

    public void a(int i, String str) {
        if (this.fd == null) {
            this.fd = new JSONObject();
        }
        try {
            this.fd.put(Long.toString(System.currentTimeMillis() - this.di.a), i);
        } catch (JSONException e2) {
            this.fd = null;
            e2.printStackTrace();
        }
        this.dj.a(this.di, 2);
        JSONObject b = b();
        this.dj.k();
        if (b != null) {
            try {
                b.put("event_key", "play_error").put("code", i).put(DBDefinition.SEGMENT_INFO, str);
                c(b);
                d(b);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j = this.B;
                if (j > 0) {
                    this.B = j + 1;
                }
                this.dS = i;
                if (D()) {
                    this.fP = i;
                }
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
    }

    public void d(int i) {
        this.eE++;
        this.eF++;
        this.dj.a(this.di, 2);
        JSONObject b = b();
        x();
        if (b != null) {
            try {
                b.put("event_key", "retry").put("reason", this.dS).put("code", i).put("socket_err_code", this.di.aO).put("socket_err_type", this.di.aN).put("render_fail_type", this.dT);
                c(b);
                d(b);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j = this.B;
                if (j > 0) {
                    this.B = j + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007e A[Catch: JSONException -> 0x0084, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0084, blocks: (B:4:0x000e, B:7:0x0030, B:9:0x0060, B:13:0x006c, B:15:0x007e), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.ss.videoarch.a.a_.a r5) {
        /*
            r4 = this;
            com.ss.videoarch.a.i r0 = r4.dj
            com.ss.videoarch.a.a_.c r1 = r4.di
            r2 = 2
            r0.a(r1, r2)
            org.json.JSONObject r0 = r4.b()
            if (r0 == 0) goto L88
            java.lang.String r1 = "event_key"
            java.lang.String r2 = "prepare_result"
            org.json.JSONObject r1 = r0.put(r1, r2)     // Catch: org.json.JSONException -> L84
            java.lang.String r2 = "error_msg"
            java.lang.String r3 = r5.a()     // Catch: org.json.JSONException -> L84
            org.json.JSONObject r1 = r1.put(r2, r3)     // Catch: org.json.JSONException -> L84
            java.lang.String r2 = "result"
            int r5 = r5.a     // Catch: org.json.JSONException -> L84
            org.json.JSONObject r5 = r1.put(r2, r5)     // Catch: org.json.JSONException -> L84
            java.lang.String r1 = "sdk_params"
            java.lang.String r2 = r4.dv     // Catch: org.json.JSONException -> L84
            if (r2 != 0) goto L30
            java.lang.String r2 = "none"
        L30:
            org.json.JSONObject r5 = r5.put(r1, r2)     // Catch: org.json.JSONException -> L84
            java.lang.String r1 = "stream_type"
            com.ss.videoarch.a.a_.c r2 = r4.di     // Catch: org.json.JSONException -> L84
            int r2 = r2.bo     // Catch: org.json.JSONException -> L84
            org.json.JSONObject r5 = r5.put(r1, r2)     // Catch: org.json.JSONException -> L84
            java.lang.String r1 = "suggest_format"
            java.lang.String r2 = r4.fm     // Catch: org.json.JSONException -> L84
            org.json.JSONObject r5 = r5.put(r1, r2)     // Catch: org.json.JSONException -> L84
            java.lang.String r1 = "suggest_protocol"
            java.lang.String r2 = r4.fo     // Catch: org.json.JSONException -> L84
            org.json.JSONObject r5 = r5.put(r1, r2)     // Catch: org.json.JSONException -> L84
            java.lang.String r1 = "suggest_access_code"
            java.lang.String r2 = r4.ft     // Catch: org.json.JSONException -> L84
            org.json.JSONObject r5 = r5.put(r1, r2)     // Catch: org.json.JSONException -> L84
            java.lang.String r1 = "nnsr_enabled"
            com.ss.videoarch.a.i r2 = r4.dj     // Catch: org.json.JSONException -> L84
            boolean r2 = r2.E()     // Catch: org.json.JSONException -> L84
            if (r2 != 0) goto L6b
            com.ss.videoarch.a.i r2 = r4.dj     // Catch: org.json.JSONException -> L84
            boolean r2 = r2.F()     // Catch: org.json.JSONException -> L84
            if (r2 == 0) goto L69
            goto L6b
        L69:
            r2 = 0
            goto L6c
        L6b:
            r2 = 1
        L6c:
            r5.put(r1, r2)     // Catch: org.json.JSONException -> L84
            com.ss.videoarch.a.b r5 = r4.dh     // Catch: org.json.JSONException -> L84
            java.lang.String r1 = "live_client_monitor_log"
            r5.onMonitorLog(r0, r1)     // Catch: org.json.JSONException -> L84
            long r0 = r4.B     // Catch: org.json.JSONException -> L84
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 <= 0) goto L88
            r2 = 1
            long r0 = r0 + r2
            r4.B = r0     // Catch: org.json.JSONException -> L84
            goto L88
        L84:
            r5 = move-exception
            r5.printStackTrace()
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.a_.b.a(com.ss.videoarch.a.a_.a):void");
    }

    public void b(long j, long j2) {
        JSONObject b = b();
        if (b != null) {
            try {
                b.put("event_key", "timestamp_rollback").put("packet_type", MediaFormat.KEY_AUDIO).put("timestamp_type", "dts").put("latest_ts", j2).put("previous_ts", j);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j3 = this.B;
                if (j3 > 0) {
                    this.B = j3 + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5 A[Catch: JSONException -> 0x00db, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00db, blocks: (B:14:0x0026, B:16:0x002f, B:21:0x003c, B:24:0x0051, B:27:0x005c, B:29:0x009c, B:33:0x00a6, B:36:0x00af, B:38:0x00b7, B:39:0x00c8, B:41:0x00d5, B:46:0x00bf, B:47:0x00c5), top: B:13:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bf A[Catch: JSONException -> 0x00db, TryCatch #0 {JSONException -> 0x00db, blocks: (B:14:0x0026, B:16:0x002f, B:21:0x003c, B:24:0x0051, B:27:0x005c, B:29:0x009c, B:33:0x00a6, B:36:0x00af, B:38:0x00b7, B:39:0x00c8, B:41:0x00d5, B:46:0x00bf, B:47:0x00c5), top: B:13:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(int r12) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.a_.b.e(int):void");
    }

    public void b(int i, String str) {
        JSONObject b = b();
        if (b != null) {
            try {
                if (str.equals("cdn_to_p2p")) {
                    this.K = 1;
                }
                JSONObject put = b.put("event_key", "p2p_switch");
                if (str == null) {
                    str = SchedulerSupport.NONE;
                }
                put.put("switch_info", str).put("p2p_vendor", SchedulerSupport.NONE).put("reason", i);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j = this.B;
                if (j > 0) {
                    this.B = j + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void c(int i, String str) {
        JSONObject b = b();
        if (b != null) {
            try {
                b.put("event_key", "p2p_error").put("error_msg", str).put("code", i);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j = this.B;
                if (j > 0) {
                    this.B = j + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    private void g(boolean z) {
        if (this.I == 1) {
            com.ss.videoarch.a.b_.c.a().a(z ? AVMDLDataLoader.KeyIsLivePlayInfoAudioMixingStart : AVMDLDataLoader.KeyIsLivePlayInfoAudioMixingEnd, this.z, -1);
        }
        if (this.L == 1) {
            h.a().a(z ? 1008 : 1009, this.dj.K(), -1L);
        }
        JSONObject b = b();
        if (b != null) {
            try {
                b.put("event_key", "link").put(DBDefinition.SEGMENT_INFO, z ? "start" : "end");
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j = this.B;
                if (j > 0) {
                    this.B = j + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    private JSONObject I() {
        K();
        try {
            JSONObject put = new JSONObject().put("start_time", this.di.a).put("duration", System.currentTimeMillis() - this.di.a).put("render_fps_series", new JSONArray((Collection) this.eW)).put("download_bitrate_series", new JSONArray((Collection) this.eX)).put("play_buffer_series", new JSONArray((Collection) this.eY)).put("speed_switch_series", this.m).put("video_stall_series", this.fc).put("audio_stall_series", this.fb).put("push_bitrate_series", this.fe == null ? new JSONArray() : new JSONArray((Collection) this.fe)).put("push_fps_series", this.ff == null ? new JSONArray() : new JSONArray((Collection) this.ff)).put("stall_series", this.eZ == null ? new JSONArray() : new JSONArray((Collection) this.eZ));
            JSONObject jSONObject = this.fd;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            return put.put("error_series", jSONObject).put("push_stall_series", this.fg == null ? new JSONArray() : new JSONArray((Collection) this.fg)).put("push_video_stall_series", this.fi).put("push_audio_stall_series", this.fh).put("quicu_audio_drop_series", this.fj).put("quicu_video_drop_series", this.fk);
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void k() {
        c cVar;
        long currentTimeMillis;
        long j;
        long j2;
        long j3;
        long j4;
        if (this.bV == 0 || (cVar = this.bW) == null) {
            return;
        }
        this.dj.a(cVar);
        JSONObject b = b();
        if (this.bX) {
            j = System.currentTimeMillis() - this.bZ;
            currentTimeMillis = 0;
        } else {
            currentTimeMillis = System.currentTimeMillis() - this.bY;
            j = 0;
        }
        this.fQ++;
        long j5 = this.fX;
        if (j5 > 0) {
            j2 = j5 - this.bZ;
            j3 = this.fY - j5;
        } else {
            j2 = 0;
            j3 = 0;
        }
        if (r()) {
            this.fR++;
            if (this.dU >= this.bY) {
                j4 = j;
                this.fS += System.currentTimeMillis() - this.dU;
            } else {
                j4 = j;
                this.fS += System.currentTimeMillis() - this.bY;
            }
        } else {
            j4 = j;
        }
        y();
        long j6 = this.bW.ad;
        if (b != null) {
            try {
                JSONObject put = b.put("event_key", "session_stop").put("index", this.fQ).put("socket_err_code", this.di.aO).put("socket_err_type", this.di.aN).put("stop_time", System.currentTimeMillis()).put("play_time", j4).put("is_stream_received", this.bX ? 1 : 0).put("render_fail_type", this.fZ).put("code", this.ga).put("stall_count", this.fR).put("stall_time", this.fS).put("audio_render_stall_count", this.fV).put("audio_render_stall_time", this.fW).put("video_render_stall_count", this.fT).put("video_render_stall_time", this.fU).put("start", this.bY).put("sdk_dns_analysis_end", this.bW.b).put("player_dns_analysis_end", this.di.f1275d).put("http_req_finish_time", this.bW.ab).put("http_res_finish_time", this.bW.ac).put("tcp_first_package_end", this.di.l).put("first_video_package_end", this.bW.m).put("first_audio_package_end", this.bW.n).put("first_video_frame_decode_end", this.bW.o).put("first_audio_frame_decode_end", this.bW.p).put("video_device_open_start", this.bW.u).put("video_device_open_end", this.bW.v).put("audio_device_open_start", this.bW.w).put("audio_device_open_end", this.bW.x).put("video_device_wait_start", this.bW.aC).put("video_device_wait_end", this.bW.aD).put("find_stream_info_start", this.bW.aA).put("find_stream_info_end", this.bW.aB).put("video_param_send_outlet_time", this.bW.ax).put("first_video_frame_send_outlet_time", this.bW.ay).put("first_frame_render_end", this.bZ).put("first_audio_frame_end", this.ca).put("prepare_end", this.bW.t).put("prepare_block_end", this.bW.c).put("video_first_pkt_pos", this.bW.V).put("video_first_pkt_pts", this.bW.W).put("audio_first_pkt_pos", this.bW.X).put("audio_first_pkt_pts", this.bW.Y).put("video_render_type", this.bW.az).put(MonitorConstants.DOWNLOAD_SPEED, this.bW.an).put("video_buffer_time", this.bW.ao).put("audio_buffer_time", this.bW.ap).put("wait_time", this.bW.aq > 0 ? this.di.aq : -this.di.aq).put("is_waiting", this.bW.aq >= 0 ? 0 : 1).put("first_stall_time", j2).put("first_stall_duration", j3).put("play_time_on_no_frame", currentTimeMillis);
                String str = this.dv;
                if (str == null) {
                    str = SchedulerSupport.NONE;
                }
                put.put("sdk_params", str).put("total_download_size", j6).put("drop_audio_pts_diff", this.bW.Z).put("drop_audio_cost", this.bW.aa).put("sr_used", this.ag ? 1 : 0).put("sharpen_used", this.hd ? 1 : 0).put("network_timeout", this.bb).put("suggest_format", this.fm).put("suggest_protocol", this.fo).put("suggest_access_code", this.ft).put("error_msg", this.gb);
                if (this.f0do == null) {
                    b.put("tcp_connect_end", this.bW.f1277f);
                } else {
                    b.put("tcp_connect_end", "kcp".equals(this.fn) ? this.bW.f1275d : this.bW.f1277f);
                }
                this.B++;
                this.dh.onMonitorLog(b, "live_client_monitor_log");
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        J();
    }

    public void l() {
        if (D()) {
            this.bn.bb = System.currentTimeMillis();
        }
    }

    public void m() {
        if (D() && this.bn.q == 0) {
            this.bn.q = System.currentTimeMillis();
        }
    }

    public void n() {
        JSONObject b;
        if (D() && (b = b()) != null) {
            try {
                this.dj.b(this.bn);
                b.put("event_key", "rtm_session_stop").put("sdk_session_start", this.bn.bb).put("sdk_dns_end", this.bn.b).put("rtm_init_end", this.bn.bc).put("rtm_signal_offer_created", this.bn.bd).put("rtm_signal_dns_analysis_end", this.bn.be).put("rtm_signal_transport_connected", this.bn.bf).put("rtm_signal_offer_sent", this.bn.bh).put("rtm_signal_answer_received", this.bn.bi).put("rtm_signal_answer_updated", this.bn.bj).put("rtm_data_ice_connect_start", this.bn.bk).put("rtm_data_ice_connected", this.bn.bl).put("rtm_data_first_video_packet", this.bn.m).put("rtm_data_first_audio_packet", this.bn.n).put("rtm_data_first_video_frame_decoded", this.bn.o).put("rtm_data_first_video_frame_rendered", this.bn.q).put("sdk_session_stop", System.currentTimeMillis()).put("retry", this.eF).put(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, this.fP);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j = this.B;
                if (j > 0) {
                    this.B = j + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            this.bn.a();
            this.fP = 0;
        }
    }

    public void k(String str) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        CharSequence charSequence;
        String str2;
        long j9;
        long j10;
        JSONObject jSONObject;
        long j11;
        long j12;
        if (this.dP) {
            h(true);
        } else {
            this.dj.a(this.di, 2);
            this.fy = this.eF;
            this.fz = this.aZ;
        }
        k();
        n();
        JSONObject b = b();
        if (b != null) {
            try {
                if (this.dP) {
                    j = System.currentTimeMillis() - this.dQ;
                    if (s()) {
                        j11 = System.currentTimeMillis();
                        j12 = this.hc;
                    } else {
                        j11 = this.ce;
                        j12 = this.hc;
                    }
                    j4 = 0;
                    j3 = j11 - j12;
                    j2 = 0;
                } else if (this.dS != 0 || this.di.a == 0) {
                    j = 0;
                    j2 = 0;
                    j3 = 0;
                    j4 = 0;
                } else {
                    long currentTimeMillis = System.currentTimeMillis() - this.di.a;
                    if (s()) {
                        j5 = System.currentTimeMillis();
                        j6 = this.hb;
                    } else {
                        j5 = this.ce;
                        j6 = this.hb;
                    }
                    long j13 = j5 - j6;
                    j3 = 0;
                    j4 = j13;
                    j2 = currentTimeMillis;
                    j = 0;
                }
                long j14 = this.ew;
                if (j14 > 0) {
                    long j15 = j14 - this.di.q;
                    j8 = this.ex - this.ew;
                    j7 = j15;
                } else {
                    j7 = 0;
                    j8 = 0;
                }
                if (r()) {
                    charSequence = "quicu";
                    str2 = "RTS_PLAYER_LOG";
                    this.dX++;
                    j10 = j2;
                    this.dY += System.currentTimeMillis() - this.dU;
                    if (s()) {
                        this.ea++;
                        j9 = j8;
                        this.dZ += System.currentTimeMillis() - this.dU;
                    } else {
                        j9 = j8;
                    }
                } else {
                    charSequence = "quicu";
                    str2 = "RTS_PLAYER_LOG";
                    j9 = j8;
                    j10 = j2;
                }
                if (A() && this.eK != 0) {
                    this.eL++;
                    this.eM += System.currentTimeMillis() - this.eK;
                }
                x();
                long j16 = this.aW + this.di.ad;
                int optInt = (this.dj.h == 1 && this.dj.b == 1 && (jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(0, 19, null, null), JSONObject.class, "com.byted.broadcast.lite")) != null) ? jSONObject.optInt("enable_sr") : -1;
                this.bD = this.dj.N();
                JSONObject put = b.put("event_key", "play_stop").put("socket_err_code", this.di.aO).put("socket_err_type", this.di.aN).put("stop_time", System.currentTimeMillis()).put("play_time", j).put("is_stream_received", this.dP ? 1 : 0).put("is_stream_received_live", this.dd).put("render_fail_type", this.dT).put("code", this.dS).put("stall_count", this.dX).put("stall_time", this.dY).put("audio_render_stall_count", this.en).put("audio_render_stall_time", this.eo).put("video_render_stall_count", this.el).put("video_render_stall_time", this.em).put("video_decode_stall_count", this.gc).put("video_decode_stall_time", this.gd).put("audio_decode_stall_count", this.ge).put("audio_decode_stall_time", this.gf).put("video_demux_stall_count", this.gg).put("video_demux_stall_time", this.gh).put("audio_demux_stall_count", this.gi).put("audio_demux_stall_time", this.gj).put("stall_count_preview", this.ea).put("stall_time_preview", this.dZ).put("audio_render_stall_count_preview", this.ed).put("audio_render_stall_time_preview", this.ee).put("video_render_stall_count_preview", this.eb).put("video_render_stall_time_preview", this.ec).put("video_decode_stall_count_preview", this.gv).put("video_decode_stall_time_preview", this.gw).put("audio_decode_stall_count_preview", this.gx).put("audio_decode_stall_time_preview", this.gy).put("video_demux_stall_count_preview", this.gz).put("video_demux_stall_time_preview", this.gA).put("audio_demux_stall_count_preview", this.gB).put("audio_demux_stall_time_preview", this.gC).put("play_time_preview", j3).put("play_time_on_no_frame_preview", j4).put("error_recover_count", this.eL).put("error_recover_time", this.eM).put("start", this.di.a).put("sdk_dns_analysis_end", this.di.b).put("http_req_finish_time", this.di.ab).put("http_res_finish_time", this.di.ac).put("first_video_package_end", this.di.m).put("first_audio_package_end", this.di.n).put("first_video_frame_decode_end", this.di.o).put("first_audio_frame_decode_end", this.di.p).put("first_frame_render_end", this.di.q).put("first_audio_frame_end", this.di.r).put("video_device_open_start", this.di.u).put("video_device_open_end", this.di.v).put("audio_device_open_start", this.di.w).put("audio_device_open_end", this.di.x).put("video_device_wait_start", this.di.aC).put("video_device_wait_end", this.di.aD).put("find_stream_info_start", this.di.aA).put("find_stream_info_end", this.di.aB).put("video_param_send_outlet_time", this.di.ax).put("first_video_frame_send_outlet_time", this.di.ay).put("video_first_pkt_pos", this.di.V).put("video_first_pkt_pts", this.di.W).put("audio_first_pkt_pos", this.di.X).put("audio_first_pkt_pts", this.di.Y).put("set_surface_time", this.ad).put("set_surface_cost", this.ac).put("video_render_type", this.di.az).put("prepare_block_end", this.di.c).put("prepare_end", this.di.t).put(MonitorConstants.EXTRA_DOWNLOAD_RETRY_COUNT, this.eF).put(MonitorConstants.DOWNLOAD_SPEED, this.di.an).put("video_buffer_time", this.di.ao).put("audio_buffer_time", this.di.ap).put("socket_receive_buffer_size_on_first_frame", this.di.ar).put("socket_receive_buffer_size_on_stop", this.dj.L()).put("wait_time", this.di.aq > 0 ? this.di.aq : -this.di.aq).put("is_waiting", this.di.aq >= 0 ? 0 : 1).put("first_stall_time", j7).put("first_stall_duration", j9).put("call_api_name", str).put("play_time_on_no_frame", j10).put("abr_switch_count", this.aE).put("abr_switch_count_info", this.aF);
                String str3 = this.dv;
                if (str3 == null) {
                    str3 = SchedulerSupport.NONE;
                }
                put.put("sdk_params", str3).put("total_download_size", j16).put("drop_audio_pts_diff", this.di.Z).put("drop_audio_cost", this.di.aa).put("first_frame_retry_count", this.fy).put("first_frame_retry_duration", this.fz).put("abr_check_enhance", this.bm).put("sr_used", this.ag ? 1 : 0).put("sharpen_used", this.hd ? 1 : 0).put("network_timeout", this.bb).put("suggest_format", this.fm).put("suggest_protocol", this.fo).put("suggest_access_code", this.ft).put("is_change_network_type", this.fu).put("degrade_for_net_change", this.fv).put("session_num", this.fQ).put("use_live_threadpool", this.cw).put("used_drm", this.cy).put("push_audio_stall_time_0", this.ey).put("push_audio_stall_time_2", this.ez).put("push_video_stall_time_0", this.eA).put("push_video_stall_time_1", this.eB).put("push_video_stall_time_2", this.eC).put("push_retry_stall", this.eD).put(LiveIOManager.PRECONN_RESULT, this.cU).put("ipv6_probe_result", this.di.bt).put("http_open_start", this.di.f1278g).put("trans_open_start", this.di.h).put("socket_create_end", this.di.j).put("3xx_happen_time", this.di.k).put("sr_predict_result", optInt).put("trans_strategy_params", this.cO).put("trans_strategy_params_bandwidth", this.cP).put("node_optimize_info", this.cY).put("cache_ajframe", this.ba).put("is_crop_live", this.cZ).put("audio_live_open", this.di.bu).put("video_live_open", this.di.bv).put("audio_live_connect_end", this.di.bw).put("video_live_connect_end", this.di.bx).put("first_live_audio_packet_end", this.di.by).put("first_live_video_packet_end", this.di.bz).put("first_live_audio_frame_render_end", this.di.bA).put("first_live_video_frame_render_end", this.di.bB).put("enable_preload", this.da).put("audioHttpxRequestCached", this.db).put("videoHttpxRequestCached", this.dc).put("av_unsync_info", this.bD);
                String str4 = de;
                d.b(str4, "use sr: " + this.ag);
                List<String> list = this.cW;
                if (list != null) {
                    b.put("sdk_localdns_result", list);
                }
                if (this.di.bp != null) {
                    b.put("abr_stream_info", this.di.bp);
                }
                int i = this.t;
                if (i != -1) {
                    b.put("audio_timescale_enable", i);
                }
                if (this.di.bs != null) {
                    b.put("avph_stream_info", this.di.bs);
                }
                if (this.dj.H() == 1) {
                    b.put("render_start_timestamp", this.aj);
                    b.put("texturerender_renderstart_timestamp", this.bU);
                }
                if (D()) {
                    String str5 = str2;
                    d.c(str5, String.format("SR:%s UseTextureRender:%s", String.valueOf(this.ag), String.valueOf(this.ah)));
                    d.c(str5, "preload result:" + this.hh);
                }
                int i2 = this.cm;
                if (i2 > 0) {
                    b.put("av_out_sync_count", i2).put("av_out_sync_duration", this.co).put("av_out_sync_info", this.cu);
                }
                c(b);
                d(b);
                if (D()) {
                    b.put("player_dns_analysis_end", this.bw);
                    b.put("rtc_use_sdk_dns", this.bv);
                    b.put("tcp_connect_end", this.bx);
                    b.put("rtc_tls_handshake_end", this.by);
                    b.put("tcp_first_package_end", this.bz);
                    b.put("rtc_inited_end", this.di.bc);
                    b.put("rtc_offer_send_end", this.di.bh);
                    b.put("rtc_answer_recv_end", this.di.bi);
                    b.put("rtc_ice_connected_time", this.di.bl);
                    b.put("rtc_start_end", this.di.bm);
                    b.put("rtc_preload_result", this.hh);
                    b.put("rtc_call_preload_func_result", G());
                    if (TextUtils.equals(SchedulerSupport.NONE, this.bC) || TextUtils.isEmpty(this.bC)) {
                        String af = this.dj.af();
                        if (!TextUtils.isEmpty(af)) {
                            h(af);
                        }
                    }
                    b.put("rtc_playstop_info", this.bC);
                } else {
                    b.put("tcp_first_package_end", this.di.l);
                    b.put("player_dns_analysis_end", this.di.f1275d);
                    if (this.f0do == null) {
                        b.put("tcp_connect_end", this.di.f1277f);
                    } else {
                        b.put("tcp_connect_end", "kcp".equals(this.fn) ? this.di.f1275d : this.di.f1277f);
                    }
                }
                String str6 = this.dO;
                if (str6 != null && ("cmaf".equals(str6) || "avph".equals(this.dO))) {
                    b.put("video_dns_analysis_end", this.di.N).put("audio_dns_analysis_end", this.di.O).put("video_tcp_connect_time", this.di.L).put("audio_tcp_connect_time", this.di.M).put("video_tcp_first_packet_time", this.di.P).put("audio_tcp_first_packet_time", this.di.Q).put("video_http_req_finish_time", this.di.R).put("audio_http_req_finish_time", this.di.S).put("video_http_res_finish_time", this.di.T).put("audio_http_res_finish_time", this.di.U);
                    if ("cmaf".equals(this.dO)) {
                        b.put("cmaf_mpd_dns_analysis_end", this.di.z).put("cmaf_sdk_version", this.di.H).put("cmaf_mpd_tcp_connect_time", this.di.A).put("cmaf_mpd_tcp_first_package_end", this.di.C).put("cmaf_mpd_http_req_finish_time", this.di.B).put("cmaf_mpd_http_res_finish_time", this.di.D).put("cmaf_audio_firstseg_connect_time", this.di.F).put("cmaf_video_firstseg_connect_time", this.di.G).put("cmaf_mpd_connect_time", this.di.E);
                        int i3 = this.bJ;
                        if (i3 == 1) {
                            b.put("enable_async", i3);
                        }
                    }
                }
                if (TextUtils.equals(this.fo, charSequence)) {
                    long j17 = this.gs;
                    if (j17 == 0 && this.gt == 0) {
                        b.put("quicu_client_per", -1);
                    } else {
                        b.put("quicu_client_per", Math.round((((float) j17) / ((float) (j17 + this.gt))) * 1000.0f));
                    }
                    b.put("audio_quicu_frame_drop_time", this.gp).put("video_quicu_frame_drop_time", this.gr).put("audio_quicu_frame_drop_count", this.go).put("video_quicu_frame_drop_count", this.gq).put("audio_quicu_frame_drop_time_preview", this.gE).put("video_quicu_frame_drop_time_preview", this.gG).put("audio_quicu_frame_drop_count_preview", this.gD).put("video_quicu_frame_drop_count_preview", this.gF).put("audio_level1_frame_drop_time", this.gV).put("video_level1_frame_drop_time", this.gP).put("audio_level2_frame_drop_time", this.gX).put("video_level2_frame_drop_time", this.gR).put("audio_level3_frame_drop_time", this.gZ).put("video_level3_frame_drop_time", this.gT).put("audio_before_first_frame_drop_time", this.gN).put("video_before_first_frame_drop_time", this.gL).put("quicu_audio_timeout", this.bg).put("quicu_video_timeout", this.bh).put("quicu_timeout_from", this.bi).put("quicu_client_drop_max_cost", this.gu);
                }
                if (this.V) {
                    b.put("session_time_series", I());
                    d.b(str4, I().toString());
                }
                if (this.eI) {
                    b.put("expected_sei_count", this.fL);
                    b.put("received_sei_count", this.fM);
                    b.put("expected_unique_sei_count", this.fN);
                    b.put("received_unique_sei_count", this.fO);
                }
                int i4 = this.bE;
                if (i4 != 0) {
                    b.put("bitrate_amnormal", i4);
                }
                int i5 = this.bF;
                if (i5 != 0) {
                    b.put("abr_codec_not_same", i5);
                }
                if (this.bG == 0) {
                    b.put("abr_list_not_match", 1);
                }
                if (TextUtils.equals(this.fn, "quic") || TextUtils.equals(this.fn, charSequence)) {
                    b.put("scfg", this.bc).put("mtu", this.bd).put("pad_hello", this.be).put("real_fifo_size", this.di.aT);
                    a(b, this.al);
                    a(b, this.di.aU);
                }
                if (TextUtils.equals(this.fn, "h2") || TextUtils.equals(this.fn, "h2q") || TextUtils.equals(this.fn, "h2qu")) {
                    a(b, this.ak);
                    b.put("httpxRedirectIP", this.an);
                }
                if (TextUtils.equals(this.dO, "avph")) {
                    a(b, this.am);
                }
                if (TextUtils.equals(this.dO, "cmaf")) {
                    a(b, this.ao);
                    b.put("cmaf_start_seq_no_diff", this.di.K);
                }
                boolean z = this.bH;
                if (z) {
                    b.put("cdn_abr_switch_performed", z ? 1 : 0).put("cdn_abr_switch_code", this.bI);
                }
                long j18 = this.B + 1;
                this.B = j18;
                b.put("log_total_count_when_playing", j18);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                this.B = 0L;
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    private void a(JSONObject jSONObject, String str) {
        if (jSONObject == null || str == null) {
            return;
        }
        try {
            a(jSONObject, new JSONObject(str));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null || jSONObject == null) {
            return;
        }
        try {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                jSONObject.put(str, jSONObject2.get(str));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void J() {
        c cVar;
        if (this.bV == 0 || (cVar = this.bW) == null) {
            return;
        }
        this.bX = false;
        this.fX = 0L;
        this.fY = 0L;
        this.fR = 0L;
        this.fS = 0L;
        this.bY = 0L;
        this.bZ = 0L;
        this.ca = 0L;
        this.fT = 0L;
        this.fU = 0L;
        this.fV = 0L;
        this.fW = 0L;
        this.fZ = -1;
        this.ga = 0;
        this.gb = SchedulerSupport.NONE;
        cVar.a();
    }

    private void c(JSONObject jSONObject) throws JSONException {
        if (TextUtils.equals(this.fn, "quic") || TextUtils.equals(this.fn, "quicu")) {
            jSONObject.put("quic_open_result", this.di.aR);
            d.b(de, "quic_open_result = " + this.di.aR);
        }
    }

    private void d(JSONObject jSONObject) throws JSONException {
        if (TextUtils.equals(this.dO, "cmaf")) {
            jSONObject.put("cmaf_video_request_log", TextUtils.isEmpty(this.di.I) ? "" : this.di.I);
            jSONObject.put("cmaf_audio_request_log", TextUtils.isEmpty(this.di.J) ? "" : this.di.J);
            d.b(de, "cmaf_video_request_log = " + this.di.I + "\ncmaf_audio_request_log = " + this.di.J);
        }
    }

    public void l(String str) {
        i iVar = this.dj;
        if (iVar == null || this.dh == null) {
            return;
        }
        iVar.a(this.di, 2);
        JSONObject b = b();
        if (b != null) {
            try {
                b.put("event_key", "illegal_call").put("api_name", str);
                c(b);
                d(b);
                this.dh.onMonitorLog(b, "live_client_monitor_log");
                long j = this.B;
                if (j > 0) {
                    this.B = j + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void m(String str) {
        JSONObject b;
        if (this.dj == null || this.dh == null || (b = b()) == null) {
            return;
        }
        try {
            b.put("event_key", "call_not_in_main_thread").put("api_name", str);
            this.dh.onMonitorLog(b, "live_client_monitor_log");
            long j = this.B;
            if (j > 0) {
                this.B = j + 1;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void a(int i, int i2) {
        this.P = i;
        this.Q = i2;
    }

    public long a(int i, long j) {
        i iVar;
        if (i == 0) {
            int i2 = this.dD;
            return (i2 != -1 || (iVar = this.dj) == null) ? i2 : iVar.a(i, j);
        }
        if (i != 100) {
            return i != 101 ? j : this.di.q;
        }
        return this.di.as;
    }

    public void o() {
        this.f0do = SchedulerSupport.NONE;
        this.dp = SchedulerSupport.NONE;
        this.dq = SchedulerSupport.NONE;
        this.dr = false;
        this.du = 0L;
        this.dw = SchedulerSupport.NONE;
        this.dx = SchedulerSupport.NONE;
        this.dy = SchedulerSupport.NONE;
        this.dz = SchedulerSupport.NONE;
        this.dA = SchedulerSupport.NONE;
        this.dB = -1;
        this.dC = -1;
        this.dD = -1;
        this.dE = -1;
        this.dF = -1;
        this.dG = SchedulerSupport.NONE;
        this.dH = SchedulerSupport.NONE;
        this.dK = SchedulerSupport.NONE;
        this.dL = false;
        this.dM = false;
        this.dN = false;
        this.aU = false;
        this.eV = -1;
        this.f1273f = false;
        this.f1274g = -1;
        this.h = -1.0f;
        this.i = -1;
        this.j = -1.0f;
        this.k = 0;
        this.l = SchedulerSupport.NONE;
        this.n = 0L;
        this.o = 0;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.u = 0;
        this.T = -1;
        this.S = 0;
        this.dP = false;
        this.dQ = 0L;
        this.dS = 0;
        this.dU = 0L;
        this.dW = -1L;
        this.dX = 0L;
        this.dY = 0L;
        this.em = 0L;
        this.el = 0L;
        this.eo = 0L;
        this.en = 0L;
        this.eL = 0L;
        this.eM = 0L;
        this.eJ = false;
        this.ep = false;
        this.eq = 0;
        this.er = 0;
        this.eu = 0;
        this.ev = 0;
        this.es = 0;
        this.et = 0;
        this.dV = 0L;
        this.ew = 0L;
        this.ex = 0L;
        this.ey = 0L;
        this.ez = 0L;
        this.eA = 0L;
        this.eB = 0L;
        this.eC = 0L;
        this.eD = 0;
        this.eE = 0;
        this.eF = 0;
        this.fq = 0;
        this.fr = SchedulerSupport.NONE;
        this.C = -1;
        this.eR = false;
        this.H = 0L;
        this.F = 0;
        this.G = 0;
        this.P = 0;
        this.Q = 0;
        this.W = -1;
        this.ag = false;
        this.af = 0;
        this.ah = false;
        this.ai = -1.0f;
        this.aj = 0L;
        this.bU = 0L;
        this.eW = null;
        this.eX = null;
        this.eY = null;
        this.fe = null;
        this.ff = null;
        this.fd = null;
        this.eZ = null;
        this.fa = -1L;
        this.m = SchedulerSupport.NONE;
        this.fb = SchedulerSupport.NONE;
        this.fc = SchedulerSupport.NONE;
        this.fi = SchedulerSupport.NONE;
        this.fh = SchedulerSupport.NONE;
        this.fg = null;
        c cVar = this.di;
        if (cVar != null) {
            cVar.a();
        }
        this.f1272e = SchedulerSupport.NONE;
        this.c = SchedulerSupport.NONE;
        this.ab = 1;
        this.y = SchedulerSupport.NONE;
        this.z = SchedulerSupport.NONE;
        this.A = SchedulerSupport.NONE;
        this.ap = SchedulerSupport.NONE;
        this.aq = SchedulerSupport.NONE;
        this.ar = SchedulerSupport.NONE;
        this.cU = SchedulerSupport.NONE;
        this.J = 0;
        this.I = 0;
        this.K = 0;
        this.M = -1;
        this.aW = 0L;
        this.aV = 0L;
        this.as = false;
        this.au = false;
        this.at = "rad";
        this.av = "origin";
        this.aA = "origin";
        this.aB = SchedulerSupport.NONE;
        this.aD = -1;
        this.aC = -1L;
        this.aE = 0;
        this.aF = SchedulerSupport.NONE;
        this.aS = SchedulerSupport.NONE;
        this.aO = -1L;
        this.aP = -1L;
        this.aQ = -1L;
        this.aR = -1L;
        this.aT = 4;
        this.aG = false;
        this.aH = -1;
        this.bb = -1;
        this.bd = -1;
        this.bc = -1;
        this.be = -1;
        this.bf = -1;
        this.bg = -1;
        this.bh = -1;
        this.bi = -1;
        this.fy = 0;
        this.fz = 0L;
        this.aZ = 0L;
        this.ba = -1L;
        this.bj = 0;
        this.bk = 0;
        this.cE = 0;
        this.cF = 0;
        this.cG = 0;
        this.cI = 0;
        this.cH = 0;
        this.cJ = 0;
        this.cK = 0;
        this.cL = 0L;
        this.cN = 0;
        this.cO = SchedulerSupport.NONE;
        this.cP = SchedulerSupport.NONE;
        this.cQ = 0;
        this.cR = 0;
        this.v = 0;
        this.w = -1;
        this.x = -1.0f;
        this.cM = 0;
        this.bl = null;
        this.bm = 0;
        this.bx = 0L;
        this.bz = 0L;
        this.by = 0L;
        this.bq = 0;
        this.bA = 0;
        this.bB = SchedulerSupport.NONE;
        this.bC = SchedulerSupport.NONE;
        this.bN = 0;
        this.bK = SchedulerSupport.NONE;
        this.bL = null;
        this.bM = SchedulerSupport.NONE;
        this.bR = 0;
        this.bS = -1;
        this.bT = -1;
        this.bV = 0;
        this.fQ = 0;
        this.gc = 0L;
        this.gd = 0L;
        this.ge = 0L;
        this.gf = 0L;
        this.gg = 0L;
        this.gh = 0L;
        this.gi = 0L;
        this.gj = 0L;
        this.cm = 0;
        this.cn = 0;
        this.co = 0L;
        this.cp = 0L;
        this.cq = 0L;
        this.cr = 0L;
        this.cv = "";
        this.cu = "";
        this.L = 0;
        this.cf = 0;
        this.cg = 0;
        this.ch = SchedulerSupport.NONE;
        this.ci = 0L;
        this.cj = SchedulerSupport.NONE;
        this.cw = 0;
        this.cx = 0;
        this.cy = -1;
        this.cz = null;
        this.cA = 0L;
        this.dZ = 0L;
        this.ea = 0L;
        this.eb = 0L;
        this.ec = 0L;
        this.ed = 0L;
        this.ee = 0L;
        this.eg = 0;
        this.ef = 0;
        this.ei = 0;
        this.eh = 0;
        this.ej = 0;
        this.ek = 0;
        this.gv = 0L;
        this.gw = 0L;
        this.gx = 0L;
        this.gy = 0L;
        this.gz = 0L;
        this.gA = 0L;
        this.gB = 0L;
        this.gC = 0L;
        this.hb = 0L;
        this.hc = 0L;
        this.ce = 0L;
        this.gl = 0L;
        this.gn = 0L;
        this.gk = 0L;
        this.gm = 0L;
        this.gI = 0L;
        this.gK = 0L;
        this.gH = 0L;
        this.gJ = 0L;
        this.cb = -1;
        this.cc = -1;
        this.cd = -1;
        this.gL = 0L;
        this.gM = 0L;
        this.gN = 0L;
        this.gO = 0L;
        this.gP = 0L;
        this.gQ = 0L;
        this.gR = 0L;
        this.gS = 0L;
        this.gT = 0L;
        this.gU = 0L;
        this.gV = 0L;
        this.gW = 0L;
        this.gX = 0L;
        this.gY = 0L;
        this.gZ = 0L;
        this.ha = 0L;
        this.gD = 0L;
        this.gF = 0L;
        this.gE = 0L;
        this.gG = 0L;
        this.gs = 0L;
        this.gt = 0L;
        this.gu = 0L;
        this.cC = SchedulerSupport.NONE;
        this.cS = 0;
        this.cT = 0;
        this.cW = null;
        this.cX = SchedulerSupport.NONE;
        this.cY = SchedulerSupport.NONE;
        this.cZ = false;
        this.an = -1;
        this.da = 0;
        this.db = 0L;
        this.dc = 0L;
        this.dd = 0;
        this.hh = -1;
    }

    public void p() {
        this.G = 1;
        this.F = 1;
        if (this.eP == null) {
            a aVar = new a(this);
            this.eP = aVar;
            aVar.a(104, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject a(com.ss.videoarch.a.a_.c r18, long r19, long r21, long r23, long r25, boolean r27, long r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.a_.b.a(com.ss.videoarch.a.a_.c, long, long, long, long, boolean, long):org.json.JSONObject");
    }

    private void K() {
        c cVar;
        i iVar = this.dj;
        if (iVar == null || this.dh == null || (cVar = this.di) == null) {
            return;
        }
        iVar.a(cVar, 3);
        if (this.eW == null) {
            this.eW = new ArrayList<>();
            this.eY = new ArrayList<>();
            this.eX = new ArrayList<>();
        }
        this.eW.add(Long.valueOf(this.di.ai));
        this.eY.add(Long.valueOf(this.di.am));
        this.eX.add(Long.valueOf(this.di.aj));
        if (this.fl) {
            if (this.ff == null) {
                this.ff = new ArrayList<>();
                this.fe = new ArrayList<>();
            }
            this.ff.add(Integer.valueOf(this.di.aw));
            this.fe.add(Integer.valueOf(this.di.av));
        }
    }

    private void L() {
        K();
        d.b("zdh", "update session series");
        if (this.dl) {
            this.dg.sendEmptyMessageDelayed(102, 5000L);
        }
    }

    private void h(boolean z) {
        c cVar;
        if (this.dj == null || this.dh == null || (cVar = this.di) == null) {
            return;
        }
        try {
            long j = cVar.ad;
            long j2 = this.di.ae;
            long j3 = this.di.af;
            long j4 = this.di.ah;
            long j5 = this.di.ag;
            this.dj.a(this.di, 1);
            this.dh.onMonitorLog(a(this.di, j, j2, j3, j4, z, j5), "live_client_monitor_log");
            long j6 = this.B;
            if (j6 > 0) {
                this.B = j6 + 1;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        long j7 = this.dk;
        if (D()) {
            j7 = this.he;
        }
        if (this.dl) {
            this.dg.sendEmptyMessageDelayed(101, j7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        org.apache.a.a.a_.a aVar = this.eN;
        if (aVar == null) {
            return;
        }
        org.apache.a.a.a_.d dVar = null;
        try {
            aVar.a();
            InetAddress inetAddress = this.eO;
            if (inetAddress != null) {
                dVar = this.eN.a(inetAddress);
            }
        } catch (SocketException e2) {
            e2.printStackTrace();
            return;
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        if (dVar == null) {
            return;
        }
        long b = dVar.b().l().b();
        long b2 = dVar.b().m().b();
        long b3 = dVar.b().k().b();
        long currentTimeMillis = System.currentTimeMillis();
        this.H = ((b2 - b) + (b3 - currentTimeMillis)) / 2;
        Log.d("zdh", "ori:" + b + " rec:" + b2 + " trans:" + b3 + " destTs:" + currentTimeMillis + " diff:" + this.H);
    }

    public void n(String str) {
        this.dn = str;
    }

    public void a(String str, boolean z) {
        this.dq = str;
        this.dr = z;
    }

    public void c(boolean z) {
        this.dt = z;
    }

    public void o(String str) {
        this.ds = str;
    }

    public void d(boolean z) {
        this.dJ = z;
    }

    public void p(String str) {
        if (str != null) {
            this.dK = str;
        }
    }

    public void e(boolean z) {
        this.dM = z;
    }

    public void f(int i) {
        this.eV = i;
    }

    public void q() {
        this.eH = true;
    }

    public boolean r() {
        return this.ep;
    }

    public boolean s() {
        return this.dt;
    }

    public void f(boolean z) {
        this.f1271d = z;
    }

    public void q(String str) {
        this.c = str;
    }

    public void r(String str) {
        this.dv = str;
    }

    public void t() {
        this.eI = true;
    }

    public void u() {
        c cVar;
        i iVar = this.dj;
        if (iVar == null || (cVar = this.di) == null) {
            return;
        }
        iVar.a(cVar, 8);
    }

    public void v() {
        c cVar;
        i iVar = this.dj;
        if (iVar == null || (cVar = this.di) == null) {
            return;
        }
        iVar.a(cVar, 9);
    }

    public void g(int i) {
        this.eG = i > 0;
        this.C = i <= 0 ? -1 : 0;
    }

    public JSONObject w() {
        String str;
        String str2;
        String str3;
        c cVar = new c();
        int i = 1;
        this.dj.a(cVar, 1);
        boolean X = this.dj.X();
        String str4 = SchedulerSupport.NONE;
        if (X) {
            if (this.dj.J() == 0) {
                str = "2x";
            } else {
                str = this.dj.J() == 4 ? "1.5x" : SchedulerSupport.NONE;
            }
            this.ag = true;
        } else {
            str = "0";
        }
        JSONObject S = this.dj.S();
        if (S != null) {
            str3 = S.optString("push_client_resolution");
            str2 = S.optString("push_client_codec_type");
        } else {
            str2 = SchedulerSupport.NONE;
            str3 = str2;
        }
        try {
            JSONObject put = new JSONObject().put("playing_time:", System.currentTimeMillis() - this.dQ).put("live_sdk_version:", "1.4.46.6");
            String str5 = this.ds;
            String str6 = "-1";
            if (str5 == null) {
                str5 = "-1";
            }
            JSONObject put2 = put.put("player_sdk_version:", str5);
            String str7 = this.dq;
            if (str7 != null) {
                str6 = str7;
            }
            JSONObject put3 = put2.put("cdn_ip:", str6).put("push_client_sdk_version:", this.dw).put("push_client_platform:", this.dx).put("push_client_model:", this.dz).put("push_client_os_version:", this.dy).put("push_client_is_hardware_encode:", this.dB).put("push_client_push_protocol:", this.dG).put("push_client_qid:", this.dH).put("push_client_bitrate:", this.di.av).put("push_client_fps:", this.di.aw).put("Hit_Node_Optimizer:", this.dL ? 1 : 0).put("Evaluator_Symbol:", this.dK).put("Is_Remote_Sorted:", this.dM ? 1 : 0).put("Stall_Total_Count:", this.dX).put("Stall_Total_Time:", this.dY);
            long j = this.dW;
            JSONObject put4 = put3.put("Stall_Reason:", j == -1 ? "no stall" : j == 0 ? "network stall" : "decode stall").put("audio_Render_Stall_Total_Count：", this.en).put("audio_Render_Stall_Total_Time：", this.eo).put("video_Render_Stall_Total_Count：", this.el).put("video_Render_Stall_Total_Time：", this.em).put("first_frame_time:", this.di.q - this.di.a).put("video_Buffer_Time:", cVar.al).put("audio_Buffer_Time:", cVar.am).put("delay:", this.di.as).put("render_fps:", cVar.ai).put("sei_source:", this.di.at).put("download_Speed:", cVar.aj).put("Error_Code:", this.dS).put("HardDecode:", this.f1271d).put("domain:", this.cX).put("sr_type:", str).put("push_client_resolution:", str3).put("push_client_codec_type:", str2).put("Codec_Type:", this.c).put("Codec_Name:", this.f1272e);
            if (this.K == 1) {
                str4 = "PCDN";
            } else if (this.I == 1) {
                str4 = "Http-CDN";
            }
            JSONObject put5 = put4.put("MDL_Vendor:", str4).put("audio_Buffer_Time_On_First_Frame:", this.di.ap).put("waiting_Time_After_First_Frame:", this.di.aq).put("dns_ip:", this.di.aE).put("url:", this.f0do).put("width:", this.P).put("height:", this.Q).put("resolution:", cVar.aF).put("play_format:", this.dO).put("play_protocol:", this.fn).put("settings_res:", this.av);
            if (!this.as) {
                i = 0;
            }
            JSONObject put6 = put5.put("enable_resolution_auto_degrade:", i);
            if (TextUtils.equals(this.fo, "quicu")) {
                put6.put("audio_quicu_frame_drop_time:", this.gp).put("video_quicu_frame_drop_time:", this.gr).put("audio_quicu_frame_drop_count:", this.go).put("video_quicu_frame_drop_count:", this.gq);
            }
            return put6;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N() {
        String str;
        int i;
        NetworkInfo a2 = com.ss.videoarch.a.d_.d.a(this.df);
        if (a2 == null || !a2.isAvailable()) {
            str = null;
            i = -1;
        } else {
            i = a2.getType();
            str = SystemHookUtils.getNetExtraInfo(a2, "com.byted.broadcast.lite");
        }
        if (i != -1) {
            if (i != this.eS) {
                this.eS = i;
                this.eT = str;
                return true;
            }
            if (str == null) {
                return false;
            }
            String str2 = this.eT;
            if (str2 != null && str.equals(str2)) {
                return false;
            }
            this.eS = i;
            this.eT = str;
            return true;
        }
        this.eS = i;
        this.eT = str;
        return true;
    }

    public void x() {
        if (this.di.r > 0 && this.di.q > 0) {
            this.dT = 0;
            return;
        }
        if (this.di.r > 0 && this.di.q <= 0) {
            this.dT = 1;
        } else if (this.di.r <= 0 && this.di.q > 0) {
            this.dT = 2;
        } else {
            this.dT = 3;
        }
    }

    public void y() {
        long j = this.ca;
        if (j > 0 && this.bZ > 0) {
            this.fZ = 0;
            return;
        }
        if (j > 0 && this.bZ <= 0) {
            this.fZ = 1;
        } else if (j <= 0 && this.bZ > 0) {
            this.fZ = 2;
        } else {
            this.fZ = 3;
        }
    }

    public void z() {
        this.eJ = true;
        this.eK = System.currentTimeMillis();
    }

    public boolean A() {
        return this.eJ;
    }

    public void B() {
        this.eJ = false;
        long currentTimeMillis = System.currentTimeMillis() - this.eK;
        Log.i(de, "recover from error time " + currentTimeMillis);
        if (this.eK != 0) {
            this.eL++;
            this.eM += System.currentTimeMillis() - this.eK;
        }
    }

    public void c(long j) {
        if (this.fF == null) {
            this.fF = new LinkedBlockingQueue<>(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PREDICT_VIDEO_BITRATE);
        }
        if (this.fF.remainingCapacity() == 0 && this.fF.size() > 0) {
            this.fF.poll();
        }
        this.fF.offer(Long.valueOf(j));
    }

    public void C() {
        LinkedBlockingQueue<Long> linkedBlockingQueue = this.fF;
        if (linkedBlockingQueue != null) {
            linkedBlockingQueue.clear();
            this.fF = null;
        }
        this.fH = -1;
        this.fI = -1;
        this.fJ = -1L;
        this.fK = -1;
        this.fH = -1;
    }

    private void a(int i, int i2, long j) {
        LinkedBlockingQueue<Long> linkedBlockingQueue;
        if (i < 0 || i2 <= 0 || j < 0 || (linkedBlockingQueue = this.fF) == null) {
            return;
        }
        int i3 = this.fH;
        if (i3 == -1) {
            this.fH = i;
            this.fI = i2;
            this.fJ = j;
            return;
        }
        if (i == i3) {
            return;
        }
        long longValue = linkedBlockingQueue.size() > 0 ? ((Long) ZeusTransformUtils.preCheckCast(this.fF.peek(), Long.class, "com.byted.broadcast.lite")).longValue() : -1L;
        if (longValue > 0 && longValue <= this.fJ) {
            boolean z = false;
            int i4 = 0;
            while (this.fF.size() > 0) {
                long longValue2 = ((Long) ZeusTransformUtils.preCheckCast(this.fF.peek(), Long.class, "com.byted.broadcast.lite")).longValue();
                long j2 = this.fJ;
                if (longValue2 == j2) {
                    z = true;
                }
                if (z && longValue2 > j2 && longValue2 <= j) {
                    i4++;
                    if (longValue2 == j) {
                        break;
                    }
                }
                ((Long) ZeusTransformUtils.preCheckCast(this.fF.poll(), Long.class, "com.byted.broadcast.lite")).longValue();
            }
            if (i - this.fH == 1 && i4 > 0 && i4 != i2) {
                a(i4 < i2 ? 0 : 1, i2, i4);
            }
        }
        int i5 = this.fH;
        if (i - i5 != 1) {
            b(i <= i5 ? 1 : 0, i, i5);
        }
        this.fH = i;
        this.fI = i2;
        this.fJ = j;
    }

    private void i(int i) {
        this.fM++;
        this.fL++;
        int i2 = this.fK;
        if (i2 >= 0) {
            if (i <= i2) {
                b(4, i, i2);
                if (i == 1) {
                    this.fN++;
                    this.fO++;
                }
            } else {
                this.fN++;
                this.fO++;
                if (i - i2 > 1) {
                    b(3, i, i2);
                    int i3 = this.fL;
                    int i4 = this.fK;
                    this.fL = i3 + ((i - i4) - 1);
                    this.fN += (i - i4) - 1;
                }
            }
        }
        this.fK = i;
    }

    private void a(int i, int i2, int i3) {
        JSONObject b;
        if (this.dj == null || (b = b()) == null) {
            return;
        }
        try {
            b.put("event_key", "stream_abnormal").put("stream_type", MediaFormat.KEY_VIDEO).put(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, i).put("sent_frames", i2).put("received_frames", i3);
            this.dh.onMonitorLog(b, "live_client_monitor_log");
            long j = this.B;
            if (j > 0) {
                this.B = j + 1;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void b(int i, int i2, int i3) {
        JSONObject b;
        if (this.dj == null || (b = b()) == null) {
            return;
        }
        try {
            b.put("event_key", "stream_abnormal").put("stream_type", MediaFormat.KEY_VIDEO).put(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, i).put("cur_index", i2).put("last_index", i3);
            this.dh.onMonitorLog(b, "live_client_monitor_log");
            long j = this.B;
            if (j > 0) {
                this.B = j + 1;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void h(int i) {
        this.hh = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveLoggerService.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private HandlerThread a;
        private Handler b;

        public a(final b bVar) {
            HandlerThread handlerThread = new HandlerThread("DnsHandlerThread");
            this.a = handlerThread;
            handlerThread.start();
            this.b = new Handler(this.a.getLooper()) { // from class: com.ss.videoarch.a.a_.b.a.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message == null || bVar.E == null || bVar.E.equals("null")) {
                        return;
                    }
                    if ((message.what == 104 && bVar.eS == -1) || bVar.N() || bVar.eO == null) {
                        try {
                            b bVar2 = bVar;
                            bVar2.eO = InetAddress.getByName(bVar2.E);
                        } catch (UnknownHostException e2) {
                            bVar.eO = null;
                            e2.printStackTrace();
                        }
                    }
                    if (message.what == 103) {
                        bVar.M();
                        if (bVar.eU) {
                            a.this.b.sendEmptyMessageDelayed(103, 300000L);
                        }
                    }
                }
            };
        }

        public void a(int i, long j) {
            Handler handler;
            if (this.a == null || (handler = this.b) == null) {
                return;
            }
            if (j == 0) {
                handler.sendEmptyMessage(i);
            } else {
                handler.sendEmptyMessageDelayed(i, j);
            }
        }
    }

    public boolean D() {
        i iVar = this.dj;
        if (iVar != null) {
            return iVar.aj();
        }
        return false;
    }

    public void d(long j) {
        if (j >= 1000) {
            this.he = j;
        }
    }

    public void a(int i, String str, int i2, String str2, String str3) {
        JSONObject b;
        if (this.dj == null || (b = b()) == null) {
            return;
        }
        try {
            b.put("event_key", "live_preload").put("preload_event", i).put("preload_url", str).put("preload_code", i2).put("preload_error", str2).put("pullData", str3);
            this.dh.onMonitorLog(b, "live_client_monitor_log");
            long j = this.B;
            if (j > 0) {
                this.B = j + 1;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public String E() {
        return this.di.bo == -1 ? "no stream" : this.di.bo == 0 ? "video stream" : this.di.bo == 1 ? "audio stream" : this.di.bo == 2 ? "both stream" : SchedulerSupport.NONE;
    }
}
