package com.ss.avframework.livestreamv2;

import android.content.Context;
import android.content.res.AssetManager;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.Log;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.avframework.b.b;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.capture.audio.d;
import com.ss.avframework.codec.DefaultAudioEncoderFactory;
import com.ss.avframework.codec.DefaultVideoEncoderFactory;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioEncoderFactory;
import com.ss.avframework.engine.AudioProcessor;
import com.ss.avframework.engine.AudioSource;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.engine.MediaEncodeStream;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.SITICalculator;
import com.ss.avframework.engine.Transport;
import com.ss.avframework.engine.VideoEncoderFactory;
import com.ss.avframework.engine.VideoFrameStatistics;
import com.ss.avframework.engine.VideoProcessor;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.engine.VideoTrack;
import com.ss.avframework.engine.VsyncModule;
import com.ss.avframework.livestreamv2.a.e;
import com.ss.avframework.livestreamv2.e;
import com.ss.avframework.livestreamv2.f;
import com.ss.avframework.livestreamv2.g;
import com.ss.avframework.livestreamv2.g.a;
import com.ss.avframework.livestreamv2.k.a;
import com.ss.avframework.livestreamv2.k.e;
import com.ss.avframework.livestreamv2.sdkparams.NodeOptParams;
import com.ss.avframework.livestreamv2.sdkparams.QuicParams;
import com.ss.avframework.livestreamv2.sdkparams.ReconnectConfig;
import com.ss.avframework.livestreamv2.sdkparams.RtmpCacheConfig;
import com.ss.avframework.livestreamv2.sdkparams.SandboxParams;
import com.ss.avframework.livestreamv2.sdkparams.SitiConfig;
import com.ss.avframework.livestreamv2.tinyjson.NumberInitializer;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.statics.StaticsReport;
import com.ss.avframework.transport.LibRTMPTransport;
import com.ss.avframework.transport.RTMPReconnectHelper;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.ttnet.org.chromium.net.NetError;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.annotations.SchedulerSupport;
import java.io.File;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h implements b.a, AudioCapturer.a, EffectWrapper.a, AudioSource.a, MediaEncodeStream.b, Transport.a, e.InterfaceC0025e, e {
    private static volatile long bm;
    private VideoFrameStatistics A;
    private com.ss.avframework.livestreamv2.c.a.a B;
    private VideoTrack C;
    private AudioTrack D;
    private final Object E;
    private Transport F;
    private MediaEngineFactory G;
    private VideoEncoderFactory H;
    private AudioEncoderFactory I;
    private VideoSink J;
    private e.d K;
    private e.InterfaceC0033e L;
    private e.c M;
    private AudioCapturer N;
    private boolean O;
    private boolean P;
    private com.ss.avframework.livestreamv2.d.d Q;
    private com.ss.avframework.livestreamv2.g.c R;
    private com.ss.avframework.utils.f S;
    private com.ss.avframework.utils.f T;
    private com.ss.avframework.utils.f U;
    private String V;
    private List<String> W;
    private HashMap<String, String> X;
    private int Y;
    private int Z;
    protected final int a;
    private ArrayList<com.ss.avframework.livestreamv2.d> aA;
    private HashMap<String, List<String>> aB;
    private int aC;
    private long aD;
    private long aE;
    private boolean aF;
    private com.ss.avframework.livestreamv2.f.c aG;
    private com.ss.optimizer.live.sdk.dns.e aH;
    private boolean aI;
    private boolean aJ;
    private boolean aK;
    private String aL;
    private JSONObject aM;
    private String aN;
    private final String aO;
    private JSONObject aP;
    private Object aQ;
    private AudioMixer.AudioMixerDescription aR;
    private VideoMixer.VideoMixerDescription aS;
    private boolean aT;
    private boolean aU;
    private int aV;
    private int aW;
    private boolean aX;
    private com.ss.avframework.livestreamv2.b aY;
    private boolean aZ;
    private long aa;
    private String ab;
    private TEBundle ac;
    private TEBundle ad;
    private String[] ae;
    private String[] af;
    private int ag;
    private boolean ah;
    private boolean ai;
    private boolean aj;
    private int ak;
    private int al;
    private boolean am;
    private ReentrantReadWriteLock an;
    private volatile long ao;
    private Runnable ap;
    private boolean aq;
    private int ar;
    private com.ss.avframework.livestreamv2.f.b as;
    private com.ss.avframework.livestreamv2.a at;
    private b au;
    private e.a av;
    private VideoSink aw;
    private e.b ax;
    private Object ay;
    private ArrayList<com.ss.avframework.livestreamv2.c> az;
    protected final int b;
    private boolean ba;
    private int[] bb;
    private long bc;
    private final HashMap<String, d> bd;
    private int be;
    private long bf;
    private com.ss.avframework.livestreamv2.e.a bg;
    private boolean bh;
    private int bi;
    private AudioManager.AudioRecordingCallback bj;
    private volatile boolean bk;
    private volatile boolean bl;
    private com.ss.avframework.b.b bn;
    private long bo;
    private int bp;
    private String bq;
    private boolean br;
    private RTMPReconnectHelper bs;
    private boolean bt;
    private boolean bu;
    private com.ss.avframework.livestreamv2.c bv;
    private com.ss.avframework.livestreamv2.d bw;
    protected final int c;

    /* renamed from: d, reason: collision with root package name */
    protected final int f786d;

    /* renamed from: e, reason: collision with root package name */
    protected final int f787e;

    /* renamed from: f, reason: collision with root package name */
    protected final int f788f;

    /* renamed from: g, reason: collision with root package name */
    protected final Handler f789g;
    protected i h;
    protected MediaEncodeStream i;
    protected com.ss.avframework.livestreamv2.a.e j;
    protected com.ss.avframework.livestreamv2.d.e k;
    protected AtomicInteger l;
    protected m m;
    public volatile String n;
    com.ss.avframework.livestreamv2.j.a o;
    public int p;
    private final int q;
    private final int r;
    private final int s;
    private final Handler t;
    private final Handler u;
    private final Handler v;
    private final com.ss.avframework.effect.b w;
    private SITICalculator x;
    private com.ss.avframework.livestreamv2.j.b y;
    private AudioDeviceModule z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveStream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class d {
        public String a;
        public String b;
        public int c;
    }

    private void ai() {
    }

    public String L() {
        return "11.5.0.10";
    }

    public int b(int i, int i2) {
        long j = i * i2;
        if (j < 307200) {
            return 1;
        }
        if (j < 451200) {
            return 2;
        }
        return j < 720000 ? 3 : 4;
    }

    static /* synthetic */ e.b a(h hVar, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        hVar.ax = bVar2;
        return bVar2;
    }

    static /* synthetic */ com.ss.avframework.livestreamv2.e.a a(h hVar, com.ss.avframework.livestreamv2.e.a aVar) {
        com.ss.avframework.livestreamv2.e.a aVar2 = (com.ss.avframework.livestreamv2.e.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.avframework.livestreamv2.e.a.class, "com.byted.broadcast.lite");
        hVar.bg = aVar2;
        return aVar2;
    }

    public int o() {
        SITICalculator sITICalculator = this.x;
        if (sITICalculator != null) {
            return sITICalculator.d();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveStream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class c implements com.ss.avframework.livestreamv2.g.a {
        private WeakReference<h> b;
        private String c;

        /* renamed from: d, reason: collision with root package name */
        private a.b f795d;

        /* renamed from: e, reason: collision with root package name */
        private a.C0034a f796e;

        @Override // com.ss.avframework.livestreamv2.g.a
        public void a(AudioTrack audioTrack) {
        }

        @Override // com.ss.avframework.livestreamv2.g.a
        public void b(AudioTrack audioTrack) {
        }

        public c(WeakReference<h> weakReference) {
            this.b = weakReference;
        }

        @Override // com.ss.avframework.livestreamv2.g.a
        public void a(String str, a.b bVar, a.C0034a c0034a, int i) {
            a.b bVar2 = (a.b) ZeusTransformUtils.wrapperContextForParams(bVar, a.b.class, "com.byted.broadcast.lite");
            this.c = str;
            this.f795d = bVar2;
            this.f796e = c0034a;
            if (this.b.get() != null) {
                ((h) ZeusTransformUtils.preCheckCast(this.b.get(), h.class, "com.byted.broadcast.lite")).l(this.c);
            }
        }

        public void a(int i, int i2, long j, String str) {
            a.b bVar = this.f795d;
            if (bVar == null) {
                return;
            }
            switch (i) {
                case 9:
                    bVar.a();
                    return;
                case 10:
                    if (!new File(this.c).canRead()) {
                        this.f795d.a(i2, new Exception("Unknown record error event(" + i + "," + i2 + "," + j + "," + str + ")"));
                        return;
                    }
                    this.f795d.a(this.c);
                    return;
                case 11:
                    bVar.a(i2, new Exception(str));
                    return;
                default:
                    return;
            }
        }

        @Override // com.ss.avframework.livestreamv2.g.a
        public void a() {
            if (this.b.get() != null) {
                ((h) ZeusTransformUtils.preCheckCast(this.b.get(), h.class, "com.byted.broadcast.lite")).aD();
            } else {
                a(11, 0, 0L, "stream publish no start.");
            }
        }

        @Override // com.ss.avframework.livestreamv2.g.a
        public a.C0034a b() {
            return this.f796e;
        }
    }

    public h(i iVar, Handler handler, Handler handler2, AudioDeviceModule audioDeviceModule, com.ss.avframework.effect.b bVar) {
        com.ss.avframework.effect.b bVar2 = (com.ss.avframework.effect.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.effect.b.class, "com.byted.broadcast.lite");
        this.a = 1;
        this.b = 2;
        this.c = 3;
        this.f786d = 4;
        this.f787e = 7;
        this.f788f = 8;
        this.q = -1;
        this.r = 0;
        this.s = 1;
        this.E = new Object();
        this.O = true;
        this.P = false;
        this.Y = -1;
        this.Z = -1;
        this.ah = false;
        this.ai = false;
        this.aj = false;
        this.ak = 3;
        this.al = 0;
        this.am = false;
        this.an = new ReentrantReadWriteLock();
        this.aq = true;
        this.ar = 0;
        this.au = new b(this);
        this.ay = new Object();
        this.aB = null;
        this.aC = 0;
        this.aD = 0L;
        this.aE = 0L;
        this.aF = true;
        this.aI = false;
        this.aJ = false;
        this.aK = false;
        this.aL = "";
        this.aM = null;
        this.aN = SchedulerSupport.NONE;
        this.aO = "INVALID_URL";
        this.aP = null;
        this.aQ = new Object();
        this.aU = true;
        this.aV = 0;
        this.aW = 1;
        this.aX = false;
        this.aZ = false;
        this.ba = false;
        this.bb = new int[3];
        this.bc = 0L;
        this.be = 0;
        this.bf = 0L;
        this.bi = 0;
        this.bo = 0L;
        this.bp = -1;
        this.br = false;
        this.p = 1;
        this.bt = true;
        this.bu = false;
        this.bv = new com.ss.avframework.livestreamv2.c() { // from class: com.ss.avframework.livestreamv2.h.23
            @Override // com.ss.avframework.livestreamv2.c
            public int a() {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.c
            public int b() {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.c
            public void e() {
            }

            @Override // com.ss.avframework.livestreamv2.c
            public int a(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
                return h.this.a(byteBuffer, i, i2, i3, i4, j);
            }

            @Override // com.ss.avframework.livestreamv2.c
            public String c() {
                return h.this.D != null ? h.this.D.b() : "";
            }

            @Override // com.ss.avframework.livestreamv2.c
            public void a(AudioMixer.AudioMixerDescription audioMixerDescription) {
                h.this.aR = audioMixerDescription;
                if (h.this.i != null) {
                    h.this.i.a(c(), h.this.aR);
                }
            }

            @Override // com.ss.avframework.livestreamv2.c
            public AudioMixer.AudioMixerDescription d() {
                return h.this.aR;
            }

            @Override // com.ss.avframework.livestreamv2.c
            public AudioTrack f() {
                return h.this.D;
            }
        };
        this.bw = new com.ss.avframework.livestreamv2.d() { // from class: com.ss.avframework.livestreamv2.h.24
            @Override // com.ss.avframework.livestreamv2.d
            public int a() {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.d
            public int c() {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.d
            public void g() {
            }

            @Override // com.ss.avframework.livestreamv2.d
            public int a(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
                return h.this.a(byteBuffer, i, i2, i3, j);
            }

            @Override // com.ss.avframework.livestreamv2.d
            public String e() {
                return h.this.C != null ? h.this.C.b() : "";
            }

            @Override // com.ss.avframework.livestreamv2.d
            public void a(VideoMixer.VideoMixerDescription videoMixerDescription) {
                h.this.aS.a(videoMixerDescription);
                AVLog.g("LiveStream", "update origin mix description:" + videoMixerDescription.toString());
                if (h.this.i != null) {
                    h.this.i.a(e(), h.this.aS);
                }
            }

            @Override // com.ss.avframework.livestreamv2.d
            public VideoMixer.VideoMixerDescription f() {
                return h.this.aS;
            }
        };
        this.w = bVar2;
        this.h = iVar;
        this.G = MediaEngineFactory.c();
        Transport.e();
        Transport.b(iVar.bN());
        Transport.a(iVar.bx());
        com.ss.avframework.utils.f a2 = com.ss.avframework.utils.g.a("LiveDataNotify");
        this.T = a2;
        a2.start();
        com.ss.avframework.utils.f a3 = com.ss.avframework.utils.g.a("LiveMiscThread");
        this.U = a3;
        a3.setPriority(1);
        this.U.start();
        this.z = audioDeviceModule;
        this.bd = new HashMap<>();
        this.aF = iVar.by();
        this.br = iVar.A().aA;
        if (handler != null) {
            this.f789g = handler;
            AVLog.c("LiveStream", " Using extern thread as workThread");
        } else {
            com.ss.avframework.utils.f a4 = com.ss.avframework.utils.g.a("LiveStream");
            this.S = a4;
            a4.start();
            this.f789g = this.S.e();
        }
        this.u = handler2;
        if (handler2 != null) {
            try {
                if (handler2.getLooper().getThread().getName().equals("LiveCoreWorkThread")) {
                    AVLog.b(6, "LiveStream", "Why work thread be used as video capture thread? ", new Throwable());
                }
            } catch (Exception e2) {
                AVLog.b(6, "LiveStream", "exception occurs when get mVideoCaptureHandler's thread name", e2);
            }
        }
        this.t = this.T.e();
        this.v = this.U.e();
        this.l = new AtomicInteger(1);
        a(this.h);
        this.ag = 0;
        this.aD = iVar.aH();
        if (iVar.bO()) {
            this.R = new com.ss.avframework.livestreamv2.g.c(this.h, this.G, new c(new WeakReference(this)));
        } else {
            this.R = new com.ss.avframework.livestreamv2.g.c(this.h, this.G);
        }
        this.az = new ArrayList<>();
        this.aA = new ArrayList<>();
        this.aR = new AudioMixer.AudioMixerDescription();
        this.aS = new VideoMixer.VideoMixerDescription();
        if (this.h.ao() == null && this.h.ar() == null && bVar2 == null) {
            this.k = com.ss.avframework.livestreamv2.d.b.b();
        } else {
            if (this.h.aI()) {
                EffectWrapper.a((EffectWrapper.a) this);
            }
            this.k = com.ss.avframework.livestreamv2.d.b.a(l(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.h.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), handler2, bVar2, audioDeviceModule, this.h.aI());
            this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.1
                @Override // java.lang.Runnable
                public void run() {
                    if (h.this.at == null) {
                        h.this.at = new com.ss.avframework.livestreamv2.a();
                    }
                    h.this.at.a((com.ss.avframework.livestreamv2.d.b) ZeusTransformUtils.preCheckCast(h.this.k, com.ss.avframework.livestreamv2.d.b.class, "com.byted.broadcast.lite"));
                }
            });
            if (ZeusTransformUtils.instanceOf(this.k, com.ss.avframework.livestreamv2.d.b.class)) {
                com.ss.avframework.livestreamv2.d.b bVar3 = (com.ss.avframework.livestreamv2.d.b) ZeusTransformUtils.preCheckCast(this.k, com.ss.avframework.livestreamv2.d.b.class, "com.byted.broadcast.lite");
                bVar3.b(iVar.bM());
                JSONObject jSONObject = this.h.z().o.bh;
                if (jSONObject != null) {
                    bVar3.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.h.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), jSONObject);
                }
            }
        }
        AVLog.f("LiveStream", "FilterManager " + this.k + " is enable " + this.k.d() + " is valid " + this.k.e());
        com.ss.avframework.livestreamv2.d.d a5 = com.ss.avframework.livestreamv2.d.d.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.h.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.f789g, this.z, iVar, this.k.e() ? this.k : null);
        this.Q = a5;
        if (this.z != null && !a5.c()) {
            this.z.a(this.Q);
        }
        this.ap = new Runnable() { // from class: com.ss.avframework.livestreamv2.h.9
            @Override // java.lang.Runnable
            public void run() {
                h.this.aC();
                AVLog.f("LiveStream", "Rtmp reconnecting... with current status " + h.this.l);
            }
        };
        if (this.h.aN() != null) {
            ReconnectConfig aN = this.h.aN();
            int a6 = aN.getA();
            this.p = a6;
            if (a6 >= 2) {
                TEBundle tEBundle = new TEBundle();
                tEBundle.a("version", this.p);
                tEBundle.a("retryInitialTime", aN.getB());
                tEBundle.a("retryIncreaseRatio", aN.getC());
                tEBundle.a("maxDelayTime", aN.getF834d());
                tEBundle.a("onceMaxTimeout", aN.getF835e());
                tEBundle.a("allMaxTimeout", aN.getF836f());
                tEBundle.a("triggerUrlSelectRetryCount", aN.getF837g());
                tEBundle.a("disableTrace", aN.getH());
                this.bs = new RTMPReconnectHelper(tEBundle, new RTMPReconnectHelper.a() { // from class: com.ss.avframework.livestreamv2.h.15
                });
                tEBundle.a();
            }
        }
        this.as = new com.ss.avframework.livestreamv2.f.b();
        this.A = new VideoFrameStatistics();
        if (this.h.z().a) {
            SITICalculator sITICalculator = new SITICalculator(this.f789g, this.h.aY().optInt("siti_strategy_ver", 0), -1);
            this.x = sITICalculator;
            if (sITICalculator.b()) {
                af();
                this.x.a(new SITICalculator.a() { // from class: com.ss.avframework.livestreamv2.-$$Lambda$h$D0Y3zqABabceKNw0eL8mVqDRyc4
                    public final void onBitrateChanged(int i, String str) {
                        h.this.a(i, str);
                    }
                });
                AVLog.e("LiveStream", "STIICalculator Created");
                return;
            }
            AVLog.h("LiveStream", "STIICalculator is not valid");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void a(int r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.h.a(int, java.lang.String):void");
    }

    public void a(com.ss.avframework.livestreamv2.f.c cVar) {
        this.aG = cVar;
    }

    public i p() {
        return this.h;
    }

    public String q() {
        HashMap<String, String> hashMap;
        String u = u();
        if (!TextUtils.isEmpty(u) && this.aI && this.aJ && (hashMap = this.X) != null && hashMap.containsKey(u)) {
            String str = (String) ZeusTransformUtils.preCheckCast(this.X.get(u), String.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(str) && !str.equals("INVALID_URL")) {
                u = str;
            }
        }
        String j = j(u);
        if (!TextUtils.isEmpty(j)) {
            long j2 = this.aa;
            if (j2 != 0) {
                j = com.ss.avframework.livestreamv2.k.d.a(j, "pri", String.valueOf(j2));
            }
        }
        return (TextUtils.isEmpty(j) || TextUtils.isEmpty(r())) ? j : com.ss.avframework.livestreamv2.k.d.a(j, "_session_id", r());
    }

    private void ab() {
        this.aa = System.currentTimeMillis();
    }

    public void d(String str) {
        this.ab = str;
    }

    public String r() {
        if (TextUtils.isEmpty(this.ab)) {
            return "";
        }
        return this.ab + "." + this.aa;
    }

    private boolean h(String str) {
        i iVar = this.h;
        NodeOptParams aO = iVar != null ? iVar.aO() : null;
        if (iVar == null || aO == null) {
            return false;
        }
        String bc = iVar.bc();
        if (bc.length() > 0 && iVar.bb() > 0) {
            str = bc;
        }
        return (str.startsWith("rtmp://") && NumberInitializer.a(Integer.valueOf(aO.getB())) && aO.getB() == 0) || (str.startsWith("rtmps://") && NumberInitializer.a(Integer.valueOf(aO.getC())) && aO.getC() == 0) || (str.startsWith("rtmpq://") && NumberInitializer.a(Integer.valueOf(aO.getF819d())) && aO.getF819d() == 0);
    }

    public void s() {
        HashMap<String, String> hashMap;
        String u = u();
        if (TextUtils.isEmpty(u)) {
            return;
        }
        if ((this.aH == null && !this.aK) || h(u)) {
            if (this.aH != null) {
                com.ss.avframework.livestreamv2.f.c cVar = this.aG;
                if (cVar != null) {
                    cVar.a("LiveStream", "Dns optimize disabled via vpass.");
                }
                AVLog.g("LiveStream", "Dns optimize disabled via vpass.");
            }
            this.aI = false;
        }
        if (this.aI && (hashMap = this.X) != null && hashMap.containsKey(u) && ((String) ZeusTransformUtils.preCheckCast(this.X.get(u), String.class, "com.byted.broadcast.lite")).equals("INVALID_URL")) {
            this.aI = false;
        }
        this.aJ = false;
        this.aL = "";
        if (!this.aI || this.X == null) {
            return;
        }
        try {
            String[] a2 = a(this.aH, u);
            if (a2 != null && a2.length == 2 && !TextUtils.isEmpty(a2[0])) {
                this.X.put(u, a2[0]);
                this.aJ = true;
                String str = "Dns optimize hit: optimized url " + a2[0] + ", evaluate symbol " + a2[1] + "mDnsOptOpen: " + this.aI + "mDnsOptHit:" + this.aJ;
                com.ss.avframework.livestreamv2.f.c cVar2 = this.aG;
                if (cVar2 != null) {
                    cVar2.a("LiveStream", str);
                }
                AVLog.e("LiveStream", str);
                String str2 = a2[1];
                this.aL = str2;
                if (TextUtils.isEmpty(str2)) {
                    this.aL = "sdk_previous_dns";
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String t() {
        if (!ac()) {
            return null;
        }
        String u = u();
        try {
            return u.substring(0, u.lastIndexOf(47) + 1);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String u() {
        String str = this.V;
        if (str == null) {
            List<String> list = this.W;
            str = (list == null || list.isEmpty()) ? null : (String) ZeusTransformUtils.preCheckCast(this.W.get(0), String.class, "com.byted.broadcast.lite");
        }
        return str == null ? "" : str;
    }

    private boolean ac() {
        HashMap<String, String> hashMap;
        String u = u();
        com.ss.avframework.livestreamv2.f.c cVar = this.aG;
        if (cVar != null) {
            cVar.a("LiveStream", "isUsingOptimizedUrl fallback true originUrl:" + u + " mDnsOptOpen:" + this.aI + " mDnsOptHit:" + this.aJ);
        }
        if (TextUtils.isEmpty(u) || !this.aI || !this.aJ || (hashMap = this.X) == null || !hashMap.containsKey(u)) {
            return false;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(this.X.get(u), String.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str) || str.equals("INVALID_URL")) {
            return false;
        }
        com.ss.avframework.livestreamv2.f.c cVar2 = this.aG;
        if (cVar2 == null) {
            return true;
        }
        cVar2.a("LiveStream", "optUrl:" + str + " isUsingOptimizeUrl return true");
        return true;
    }

    public boolean v() {
        return this.aI;
    }

    public boolean w() {
        return this.aJ;
    }

    public String x() {
        return this.aL;
    }

    public String y() {
        return this.aN;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e A[LOOP:0: B:5:0x002a->B:18:0x004e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051 A[EDGE_INSN: B:19:0x0051->B:20:0x0051 BREAK  A[LOOP:0: B:5:0x002a->B:18:0x004e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String[] a(com.ss.optimizer.live.sdk.dns.e r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.h.a(com.ss.optimizer.live.sdk.dns.e, java.lang.String):java.lang.String[]");
    }

    private String a(String str, String str2) {
        JSONArray optJSONArray;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("host", str);
            jSONObject.put("stream_session_vv_id", q());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        String str3 = null;
        JSONObject jSONObject2 = (JSONObject) ZeusTransformUtils.preCheckCast(LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(1, 13, (Object) null, jSONObject), JSONObject.class, "com.byted.broadcast.lite");
        AVLog.e("LiveStream", "get strategy node optimizer infos: " + jSONObject2);
        if (jSONObject2 != null) {
            if (jSONObject2.has("Ip")) {
                String optString = jSONObject2.optString("Ip");
                AVLog.e("LiveStream", "get ip from strategy sdk, ip: " + optString);
                str3 = optString;
            }
            if (jSONObject2.has("RemoteResult") && this.aB != null && (optJSONArray = jSONObject2.optJSONArray("RemoteResult")) != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    arrayList.add(optJSONArray.optString(i));
                }
                this.aB.put(str2, arrayList);
            }
            if (jSONObject2.has("RequestId")) {
                this.aN = jSONObject2.optString("RequestId");
            }
            if (jSONObject2.has("EvaluatorSymbol")) {
                JSONObject optJSONObject = jSONObject2.optJSONObject("EvaluatorSymbol");
                this.aM = optJSONObject;
                if (optJSONObject != null && optJSONObject.has(str3)) {
                    this.aL = this.aM.optString(str3);
                }
            }
        }
        if (str3 == null) {
            this.aP = jSONObject2;
        }
        return str3;
    }

    private int g(int i) {
        int i2 = this.h.y() ? 16 : 2;
        return (((i + i2) - 1) / i2) * i2;
    }

    private void a(i iVar) {
        int Y = iVar.Y();
        int Z = iVar.Z();
        int X = iVar.X();
        if (Y < X) {
            Y = (X * 5) / 3;
        }
        if (Z < 1 || Z > X) {
            Z = (X * 2) / 5;
        }
        if (iVar.aa() > 0) {
            Z = Y;
            X = Z;
        }
        this.h.p(Y);
        this.h.q(Z);
        this.h.o(X);
        int[] iArr = this.bb;
        iArr[0] = X;
        iArr[1] = Z;
        iArr[2] = Y;
        z();
        int V = iVar.V();
        int W = iVar.W();
        int g2 = g(V);
        int g3 = g(W);
        this.h.m(g2);
        this.h.n(g3);
        this.ao = this.h.X();
        int w = this.h.w();
        if (this.h.x() < 300) {
            this.h.d(300);
        }
        if (w < 300) {
            this.h.c(300);
        }
        int t = this.h.t();
        if (this.h.u() < 1 || t < 1) {
            int W2 = this.h.W();
            this.h.a(this.h.V());
            this.h.b(W2);
        }
    }

    public int z() {
        i iVar = this.h;
        if (iVar == null) {
            return 0;
        }
        float ag = iVar.ag();
        int af = this.h.af();
        int ae = this.h.ae();
        if (ag > 0.0f) {
            return Math.round(ag * ae);
        }
        if (af > 0) {
            return af;
        }
        this.h.a(2.0f);
        int i = ae * 2;
        this.h.u(i);
        return i;
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.l.get() != 7) {
            this.W = list2;
            AVLog.e("LiveStream", "Try to start live stream with " + list2);
            int i = 0;
            while (i < this.W.size()) {
                if (((String) ZeusTransformUtils.preCheckCast(this.W.get(i), String.class, "com.byted.broadcast.lite")).isEmpty()) {
                    this.W.remove(i);
                } else {
                    i++;
                }
            }
            if (this.W.isEmpty()) {
                return;
            }
            this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.31
                @Override // java.lang.Runnable
                public void run() {
                    h.this.bt = true;
                    com.ss.avframework.livestreamv2.f.c cVar = h.this.aG;
                    if (cVar != null) {
                        cVar.b();
                        cVar.a(1, false);
                        cVar.a(h.this.bi);
                    }
                    h.this.C();
                }
            });
        }
    }

    public void b(final boolean z) {
        this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.32
            @Override // java.lang.Runnable
            public void run() {
                h.this.bu = z;
            }
        });
    }

    public HashMap<String, List<String>> A() {
        return this.aB;
    }

    public List<String> B() {
        ArrayList arrayList = new ArrayList();
        String str = this.V;
        if (str != null) {
            arrayList.add(str);
            return arrayList;
        }
        List<String> list = this.W;
        return (list == null || list.isEmpty()) ? arrayList : this.W;
    }

    public void C() {
        boolean z = true;
        if (this.l.get() == 8) {
            AVLog.h("LiveStream", "Try to start live stream while mStatus is STATUS_ERROR");
            a(1, NetError.ERR_CONNECTION_REFUSED, new Exception("Error status call on start"));
            return;
        }
        if (this.l.get() == 3 || this.l.get() == 2) {
            return;
        }
        this.l.set(3);
        this.ag = 0;
        this.aq = true;
        this.Y = -1;
        this.Z = -1;
        NodeOptParams aO = this.h.aO();
        if (aO != null) {
            boolean f820e = aO.getF820e();
            this.aK = f820e;
            if (f820e && this.X == null) {
                this.X = new HashMap<>();
                com.ss.avframework.livestreamv2.f.c cVar = this.aG;
                if (cVar != null) {
                    cVar.a("LiveStream", "dostart mOptUrlMap is not null");
                }
            }
        }
        if (this.aH == null && !this.aK) {
            z = false;
        }
        this.aI = z;
        this.aJ = false;
        this.aL = "";
        ab();
        s();
        F();
        D();
    }

    public void D() {
        Transport transport = this.F;
        if (transport != null) {
            transport.a(this);
            String q = q();
            AVLog.f("LiveStream", "Rtmp(" + this.F + ") setUrl " + q);
            this.F.a(q);
        }
    }

    private void ad() {
        int i;
        this.ah = false;
        if (this.ai && (i = this.al) != 0) {
            if (i == -31007 || i == -31002) {
                if (this.ag >= this.ak) {
                    this.ah = true;
                }
            } else if (i == -10007) {
                this.ah = true;
            } else if (i < -30000) {
                this.ah = true;
            }
        }
        if (this.ah) {
            this.aG.a(this.ag, this.al);
        }
    }

    private boolean i(String str) {
        if (!str.startsWith("rtmpq")) {
            return false;
        }
        try {
            boolean a2 = com.ss.avframework.utils.d.a("ttquic");
            if (a2) {
                AVLog.e("LiveStream", "ttquic lib is load success");
            } else {
                AVLog.e("LiveStream", "ttquic lib is load fail");
            }
            this.bp = a2 ? 1 : 0;
            return a2;
        } catch (Throwable unused) {
            this.bp = 0;
            AVLog.e("LiveStream", "ttquic lib is load failed，change to nomal tcp");
            return false;
        }
    }

    public int E() {
        return this.bp;
    }

    private String a(String str, int i, String str2) {
        String str3;
        int indexOf = str2.indexOf("://");
        if (indexOf > 0) {
            str2 = str2.substring(indexOf + 3);
        }
        int indexOf2 = str2.indexOf("/", 0);
        int indexOf3 = str2.indexOf(":", 0);
        if (indexOf2 > 0) {
            if (indexOf3 <= 0) {
                indexOf3 = indexOf2;
            }
            String substring = str2.substring(0, indexOf3);
            str3 = str2.substring(indexOf2);
            str2 = substring;
        } else {
            str3 = "";
        }
        return str + str2 + ":" + i + str3;
    }

    private String j(String str) {
        i p = p();
        if (p == null || k(str)) {
            return str;
        }
        String bc = p.bc();
        int bb = p.bb();
        if (bc.length() <= 0 || bb <= 0) {
            return str;
        }
        String a2 = a(bc, bb, str);
        return (this.ah || !i(a2)) ? str : a2;
    }

    public void F() {
        MediaEngineFactory mediaEngineFactory;
        if (this.H == null) {
            this.H = new DefaultVideoEncoderFactory();
        }
        if (this.I == null) {
            this.I = new DefaultAudioEncoderFactory();
        }
        if (this.F == null) {
            this.F = G();
            Iterator<Map.Entry<String, d>> it = this.bd.entrySet().iterator();
            while (it.hasNext()) {
                d dVar = (d) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), d.class, "com.byted.broadcast.lite");
                this.F.a(dVar.a, dVar.b, dVar.c);
            }
            this.ad = this.F.c();
        }
        if (this.i == null && (mediaEngineFactory = this.G) != null) {
            MediaEncodeStream a2 = mediaEngineFactory.a(this.H, this.I, this.F);
            this.i = a2;
            this.ac = a2.g();
            this.i.a(this.h.ba());
            this.i.a(this);
            this.i.a((int) this.aD);
            this.i.d();
        }
        if (this.bn == null) {
            k kVar = new k(this.ac, this.ad, this);
            kVar.a(this.h);
            this.bn = kVar;
        }
        ae();
    }

    public Transport G() {
        return new LibRTMPTransport(this.h.E() != 0, this.h.O() != 0, k(u()), this.h.bE());
    }

    private boolean k(String str) {
        String[] split = str.split("\\?");
        if (split == null || split.length < 1) {
            return false;
        }
        return split[0].contains(".sdp");
    }

    private void ae() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String am = am();
        boolean ax = this.h.ax();
        int aj = aj();
        String ak = ak();
        boolean aB = this.h.aB();
        int al = al();
        com.ss.avframework.livestreamv2.f.c cVar = this.aG;
        String str7 = "video_gop";
        String str8 = "video_fps";
        String str9 = "audio_profileLevel";
        String str10 = "LiveStream";
        if (this.F != null) {
            AVLog.b("LiveStream", "Dump default rtmp config:");
            this.ad.w();
            str4 = "audio_type";
            this.ad.a("sei_ntp_time_shift", this.bc);
            this.ad.a("rtmp_init_audio_bitrate", this.h.aD());
            this.ad.a("rtmp_init_video_bitrate", this.h.X());
            this.ad.a("rtmp_max_video_bitrate", this.h.Y());
            this.ad.a("rtmp_min_video_bitrate", this.h.Z());
            this.ad.a("rtmp_bw_est_strategy", this.h.ab());
            this.ad.a("rtmp_use_self_developed", this.h.aE());
            this.ad.a("qos_id", this.h.aQ());
            this.ad.a("transport_enable_new_update_send_cache_config", this.h.A().as);
            if (this.h.aR() != null) {
                this.ad.a("live_auth_string", this.h.aR());
            }
            if (this.h.az()) {
                List<String> aA = this.h.aA();
                str = ak;
                String str11 = "";
                int i = 0;
                while (true) {
                    if (aA == null) {
                        str5 = str8;
                        str6 = str7;
                        break;
                    }
                    str6 = str7;
                    if (i >= aA.size()) {
                        str5 = str8;
                        break;
                    }
                    String str12 = str8;
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(aA.get(i), CharSequence.class, "com.byted.broadcast.lite"))) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str11);
                        sb.append(str11.isEmpty() ? str11 : "\n");
                        sb.append((String) ZeusTransformUtils.preCheckCast(aA.get(i), String.class, "com.byted.broadcast.lite"));
                        str11 = sb.toString();
                    }
                    i++;
                    str7 = str6;
                    str8 = str12;
                }
                if (!TextUtils.isEmpty(str11)) {
                    this.ad.a("video_enable_ntp", true);
                    this.ad.a("ntp_servers", str11);
                }
            } else {
                str = ak;
                str5 = "video_fps";
                str6 = "video_gop";
                this.ad.a("video_enable_ntp", false);
            }
            this.ad.a("video_type", am);
            this.ad.a("video_enable_accelera", ax);
            this.ad.a("video_width", this.h.V());
            this.ad.a("video_height", this.h.W());
            this.ad.a("video_profileLevel", aj);
            String str13 = str5;
            this.ad.a(str13, this.h.ae());
            str3 = str6;
            this.ad.a(str3, z());
            this.ad.a(str4, str);
            this.ad.a("audio_enable_accelera", aB);
            this.ad.a("audio_channels", this.h.al());
            this.ad.a("audio_sample", this.h.ak());
            this.ad.a("audio_bit_width", this.h.am());
            this.ad.a("audio_bit_rate", this.h.aD());
            this.ad.a(str9, al);
            this.ad.a("hit_node_optimize", this.aJ);
            String t = t();
            if (!TextUtils.isEmpty(t)) {
                this.ad.a("rtmp_tc_url", t);
            }
            this.ad.a("session_id", r());
            this.ad.a("rts_support_video_rtx", this.h.bG());
            this.ad.a("rts_enable_dtls", this.h.bH());
            this.ad.a("rts_allow_ignore_br_adjust", this.h.bI());
            this.ad.a("rts_start_no_br_adjust_ms", this.h.bJ());
            this.ad.a("rts_http_port", this.h.bz());
            this.ad.a("rts_http_timeout", this.h.bA());
            this.ad.a("rts_ice_unwritable_timeout", this.h.bB());
            this.ad.a("rts_ice_unwritable_min_checks", this.h.bC());
            this.ad.a("rts_ice_inactive_timeout", this.h.bD());
            this.ad.a("rts_push_release_switch", this.h.bK());
            this.ad.a("rts_push_empty_node", this.h.bL());
            this.ad.a("rts_engine_cfg", this.h.bF());
            if (this.h.aK() != null) {
                com.ss.avframework.livestreamv2.sdkparams.d aK = this.h.aK();
                TEBundle tEBundle = new TEBundle();
                if (NumberInitializer.a(Integer.valueOf(aK.a))) {
                    str9 = str9;
                    tEBundle.a("wnd_recv", aK.a);
                } else {
                    str9 = str9;
                }
                if (NumberInitializer.a(Integer.valueOf(aK.b))) {
                    tEBundle.a("wnd_send", aK.b);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.c))) {
                    tEBundle.a("mtu_size", aK.c);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.f811d))) {
                    tEBundle.a("fast_ack", aK.f811d);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.f812e))) {
                    tEBundle.a("bwinit", aK.f812e);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.f813f))) {
                    tEBundle.a("bwmin", aK.f813f);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.f814g))) {
                    tEBundle.a("window", aK.f814g);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.h))) {
                    tEBundle.a("probebw", aK.h);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.i))) {
                    tEBundle.a("preempt", aK.i);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.j))) {
                    tEBundle.a("jitter", aK.j);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.k))) {
                    tEBundle.a("timeout", aK.k);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.l))) {
                    tEBundle.a("retrans", aK.l);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.m))) {
                    tEBundle.a("report", aK.m);
                }
                str2 = str13;
                if (NumberInitializer.a(Double.valueOf(aK.n))) {
                    tEBundle.a("lost", aK.n);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.o))) {
                    tEBundle.a("fec", aK.o);
                }
                if (NumberInitializer.a(Integer.valueOf(aK.p))) {
                    tEBundle.a("logmask", aK.p);
                }
                this.ad.a("kcp_params", tEBundle);
                tEBundle.a();
            } else {
                str9 = str9;
                str2 = str13;
            }
            if (this.h.aL() != null) {
                QuicParams aL = this.h.aL();
                if (NumberInitializer.a(Integer.valueOf(aL.getU()))) {
                    this.ai = aL.getU() == 1;
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getV()))) {
                    this.ak = aL.getV();
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getU()))) {
                    this.aj = aL.getA() == 1;
                }
                TEBundle tEBundle2 = new TEBundle();
                if (NumberInitializer.a(Integer.valueOf(aL.getA()))) {
                    tEBundle2.a("scfg_address", ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.h.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getFilesDir().getAbsolutePath() + File.separator + "pushstream.scfg");
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getB()))) {
                    tEBundle2.a("congestion_type", aL.getB());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getC()))) {
                    tEBundle2.a("loss_detection_type", aL.getC());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getF830d()))) {
                    tEBundle2.a("quic_version", aL.getF830d());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getF831e()))) {
                    tEBundle2.a("log_level", aL.getF831e());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getF832f()))) {
                    tEBundle2.a("adapt_est_bw_to_quic_bw", aL.getF832f());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getF833g()))) {
                    int f833g = aL.getF833g();
                    tEBundle2.a("enable_cert_verify", f833g);
                    if (cVar != null) {
                        cVar.c(f833g);
                    }
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getH()))) {
                    tEBundle2.a("init_mtu", aL.getH());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getI()))) {
                    tEBundle2.a("enable_mtu_discovery", aL.getI());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getJ()))) {
                    tEBundle2.a("init_cwnd", aL.getJ());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getK()))) {
                    tEBundle2.a("default_retransmit_time", aL.getK());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getL()))) {
                    tEBundle2.a("fix_stream_fin_and_rst", aL.getL());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getM()))) {
                    tEBundle2.a("send_buffer_size", aL.getM());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getN()))) {
                    tEBundle2.a("recv_buffer_size", aL.getN());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getO()))) {
                    tEBundle2.a("fix_packet_writer", aL.getO());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getP()))) {
                    tEBundle2.a("ignore_socket_write_error", aL.getP());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getQ()))) {
                    tEBundle2.a("bw_window_size", aL.getQ());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getR()))) {
                    tEBundle2.a("rtt_window_size", aL.getQ());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getS()))) {
                    tEBundle2.a("probe_bw_random_cycle_length", aL.getS());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getT()))) {
                    tEBundle2.a("probe_rtt_gain", aL.getT());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getW()))) {
                    tEBundle2.a("use_context_v3", aL.getW());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getX()))) {
                    tEBundle2.a("enable_ip_switch_opt", aL.getX());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getY()))) {
                    tEBundle2.a("disable_ipv6", aL.getY());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getZ()))) {
                    tEBundle2.a(MonitorConstants.EXTRA_DOWNLOAD_RETRY_COUNT, aL.getZ());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getB()))) {
                    tEBundle2.a("enable_bbrinfo_report", aL.getB());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getC()))) {
                    tEBundle2.a("enable_bbr_optimize", aL.getC());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getD()))) {
                    tEBundle2.a("open_timeout", aL.getD());
                }
                if (NumberInitializer.a(Integer.valueOf(aL.getE()))) {
                    tEBundle2.a("read_write_timeout", aL.getE());
                }
                this.ad.a("quic_params", tEBundle2);
                tEBundle2.a();
            }
            if (this.h.aM() != null) {
                h(this.h.ae());
            }
            this.ad.a("rtmp_tcp_cork", this.h.A().U);
            if (this.h.aP() != null) {
                SandboxParams aP = this.h.aP();
                if (NumberInitializer.a(Integer.valueOf(aP.getA()))) {
                    this.ad.a("transport_enable_sandbox_proceed", aP.getA());
                }
            }
            this.F.a(this.ad);
            str10 = "LiveStream";
            AVLog.b(str10, "Dump update rtmp config:");
            this.ad.w();
        } else {
            str = ak;
            str2 = "video_fps";
            str3 = "video_gop";
            str4 = "audio_type";
        }
        TEBundle tEBundle3 = this.ac;
        if (tEBundle3 != null) {
            tEBundle3.a("video_type", am);
            this.ac.a("oes_texture_frame", ax && this.h.bP());
            this.ac.a("video_enable_accelera", ax);
            this.ac.a("video_width", this.h.V());
            this.ac.a("video_height", this.h.W());
            this.ac.a("video_profileLevel", aj);
            this.ac.a(str2, this.h.ae());
            this.ac.a("video_bitrate", this.h.X());
            this.ac.a(str3, z());
            this.ac.a("video_enable_bframe", this.h.ah());
            this.ac.a("roi_settings", this.h.av());
            this.ac.a("video_is_cbr", this.h.ad() == 2 ? 1 : 0);
            this.ac.a("configuration_type", 1);
            this.ac.a("video_no_drop_frame", this.h.aS());
            this.ac.a("video_fix_hardware_enc_dts", this.h.ai());
            this.ac.a("check_encode_fps_interval", this.h.a());
            this.ac.a("change_encode_fps_threshold", this.h.b());
            this.ac.a("bytevc1_mosaic_issue_optimize_level", this.h.c());
            this.ac.a("frame_rate_mode", this.h.f());
            this.ac.a("software_encoder_min_max_bitrate_adjust", this.h.h());
            this.ac.a("software_encoder_bitrate_ratio_max_to_default", this.h.i());
            this.ac.a("software_encoder_bitrate_ratio_min_to_default", this.h.j());
            this.ac.a("video_min_bitrate", this.h.Z());
            this.ac.a("video_max_bitrate", this.h.Y());
            this.ac.a("bytevc1_preset", this.h.d());
            this.ac.a(str4, str);
            this.ac.a("audio_enable_accelera", aB);
            this.ac.a("audio_channels", this.h.al());
            this.ac.a("audio_sample", this.h.ak());
            this.ac.a("audio_bit_width", this.h.am());
            this.ac.a(str9, al);
            this.ac.a("audio_bit_rate", this.h.aD());
            this.ac.a("estream_psnr_enable", this.h.bt());
            this.ac.a("estream_siti_enable", this.h.z().a);
            this.ac.a("estream_transport_delay_enable", this.h.A().at);
            if (this.h.bt()) {
                b(this.ac);
            }
            if (this.h.g()) {
                this.ac.a("video_const_time_period_gop", true);
            } else if (this.h.k() > 0.0d) {
                this.ac.a("video_gop_sec_max", this.h.k());
            }
            SITICalculator sITICalculator = this.x;
            if (sITICalculator != null) {
                this.i.a(sITICalculator);
            }
            AVLog.f(str10, "Dump all encodeStream config:" + this.ac.toString());
            this.i.a(this.ac);
            ah();
            ag();
            ai();
        }
    }

    private void h(int i) {
        RtmpCacheConfig aM = this.h.aM();
        TEBundle tEBundle = new TEBundle();
        com.ss.avframework.livestreamv2.f.c cVar = this.aG;
        tEBundle.a("real_video_fps", this.h.ae());
        if (NumberInitializer.a(Integer.valueOf(aM.getB()))) {
            tEBundle.a("min_video_fps", aM.getB());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getC()))) {
            tEBundle.a("max_video_fps", aM.getC());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getB())) || NumberInitializer.a(Integer.valueOf(aM.getC()))) {
            tEBundle.a("init_video_fps", i);
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getF838d()))) {
            tEBundle.a("max_interleave_delta", aM.getF838d());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getF839e()))) {
            tEBundle.a("drop_video_frame_threshold_I", aM.getF839e());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getF840f()))) {
            tEBundle.a("drop_video_frame_threshold_P", aM.getF840f());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getF841g()))) {
            tEBundle.a("drop_video_frame_threshold_B", aM.getF841g());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getH()))) {
            tEBundle.a("audio_send_stall_threshold", aM.getH());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getI()))) {
            tEBundle.a("video_send_stall_threshold", aM.getI());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getJ()))) {
            int j = aM.getJ();
            this.bi = j;
            tEBundle.a("enable_report_stall_log", j);
            if (cVar != null) {
                cVar.a(this.bi);
            }
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getK()))) {
            tEBundle.a("use_pkt_inTime", aM.getK());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getL()))) {
            tEBundle.a("enable_report_net_info", aM.getL());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getM()))) {
            tEBundle.a("enable_refactor_report_net_info", aM.getM());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getN()))) {
            tEBundle.a("enable_fps_adjust", aM.getN());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getO()))) {
            tEBundle.a("open_timeout", aM.getO());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getP()))) {
            tEBundle.a("read_write_timeout", aM.getP());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getQ()))) {
            tEBundle.a("rtmp_time_rotation", aM.getQ());
        }
        if (NumberInitializer.a(Integer.valueOf(aM.getR()))) {
            tEBundle.a("enable_rtmp_stopPoll", aM.getR());
        }
        this.ad.a("rtmp_cache_cfg", tEBundle);
    }

    private void af() {
        int i;
        int i2;
        TEBundle tEBundle = new TEBundle();
        try {
            com.ss.avframework.livestreamv2.sdkparams.e z = this.h.z();
            if (z.a) {
                JSONObject aY = this.h.aY();
                int ae = this.h.ae();
                if (aY.isNull("rtmp_cache_cfg")) {
                    i = ae;
                    i2 = i;
                } else {
                    JSONObject jSONObject = aY.getJSONObject("rtmp_cache_cfg");
                    i2 = !jSONObject.isNull("min_video_fps") ? jSONObject.getInt("min_video_fps") : ae;
                    i = !jSONObject.isNull("max_video_fps") ? jSONObject.getInt("max_video_fps") : ae;
                }
                TEBundle tEBundle2 = new TEBundle();
                tEBundle2.a("resize_width", this.h.V());
                tEBundle2.a("resize_height", this.h.W());
                tEBundle2.a("publish_width", this.h.V());
                tEBundle2.a("publish_height", this.h.W());
                TEBundle tEBundle3 = new TEBundle();
                tEBundle3.a("cur_cplx_category", -1);
                tEBundle3.a("publish_width", this.h.V());
                tEBundle3.a("publish_height", this.h.W());
                tEBundle3.a("publish_def_bitrate", this.h.X());
                tEBundle3.a("publish_min_bitrate", this.h.Z());
                tEBundle3.a("publish_max_bitrate", this.h.Y());
                tEBundle3.a("init_video_fps", ae);
                tEBundle3.a("min_video_fps", i2);
                tEBundle3.a("max_video_fps", i);
                tEBundle3.a("qulity_mode", z.b.getA());
                tEBundle3.a("strategy_adjust_mode", z.b.getB());
                if (!z.b.getC().isEmpty()) {
                    tEBundle3.a("category_params", z.b.getC());
                }
                if (!z.b.getF809d().isEmpty()) {
                    tEBundle3.a("bitrate_ratios", z.b.getF809d());
                }
                if (!z.b.getF810e().isEmpty()) {
                    tEBundle3.a("fps_ratios", z.b.getF810e());
                }
                SitiConfig sitiConfig = z.c;
                tEBundle2.a("using_gpu", sitiConfig.getA());
                tEBundle2.a("using_arm", sitiConfig.getB());
                tEBundle2.a(DownloadSettingKeys.SegmentConfig.THREAD_COUNT, sitiConfig.getC());
                tEBundle2.a("period_ms", sitiConfig.getF842d());
                int ae2 = this.h.ae() / (sitiConfig.getF843e() / sitiConfig.getF844f());
                tEBundle2.a("extract_frame_gap", ae2);
                tEBundle2.a("frames_counts_calc_siti", sitiConfig.getF843e());
                tEBundle.a("siti_config", tEBundle2);
                tEBundle.a("enc_strategy_config", tEBundle3);
                this.x.a(tEBundle);
                AVLog.f("LiveStream", "SITIStrategy siti config extract_frame_gap:" + ae2);
            }
        } catch (Exception unused) {
        }
        tEBundle.a();
    }

    private void b(TEBundle tEBundle) {
        int bu = this.h.bu();
        tEBundle.a("psnr_statistic_frames", this.h.bv());
        tEBundle.a("psnr_statistic_period_seconds", bu);
    }

    private void ag() {
        VsyncModule h = this.i.h();
        if (h == null) {
            return;
        }
        h.a(true);
        TEBundle b2 = h.b();
        b2.a("vsync_max_intveval_than_frame_ms", this.h.x());
        b2.a("vsync_max_intveval_than_now_ms", this.h.w());
        h.a(b2);
        h.a(new VsyncModule.a() { // from class: com.ss.avframework.livestreamv2.h.33
        });
    }

    private void ah() {
        AudioMixer c2 = this.i.c();
        VideoMixer b2 = this.i.b();
        c2.a(this.aT);
        b2.a(this.aU);
        if (this.h.A().az && this.h.E() == 3) {
            b2.a(false);
        }
        TEBundle tEBundle = new TEBundle();
        b2.b(tEBundle);
        tEBundle.a("vmixer_bg_color", this.aV);
        tEBundle.a("vmixer_planar_render", this.br);
        tEBundle.a("draw_with_diff_size", true);
        b2.a(tEBundle);
        tEBundle.a();
    }

    private int aj() {
        int ac = this.h.ac();
        if (this.h.U() != 1) {
            if (this.h.U() != 2) {
                return -1;
            }
            if (ac != 4) {
                this.h.s(4);
            }
            return 4;
        }
        if (ac != 1) {
            if (ac == 2) {
                return 2;
            }
            if (ac == 3) {
                return 3;
            }
            this.h.s(1);
        }
        return 1;
    }

    private String ak() {
        boolean z;
        if (this.af == null) {
            String b2 = this.I.b();
            if (b2 == null) {
                throw new AndroidRuntimeException("Not found any valid audio encoder");
            }
            AVLog.b("LiveStream", "Supports audio encoder list: " + b2);
            this.af = b2.split(":");
        }
        String[] strArr = this.af;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (!TextUtils.isEmpty(strArr[i])) {
                z = true;
                break;
            }
            i++;
        }
        String str = null;
        if (!z) {
            return null;
        }
        while (true) {
            if (str != null) {
                break;
            }
            if (this.h.aj() == 3) {
                String[] strArr2 = this.af;
                int length2 = strArr2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        break;
                    }
                    if (strArr2[i2].contains("audio_type=audio/aac")) {
                        str = "audio/aac";
                        break;
                    }
                    i2++;
                }
                if (str == null) {
                    AVLog.g("LiveStream", "ffmpeg audio encoder not found, try fdk-aac.");
                    this.h.v(1);
                }
            } else if (this.h.aj() == 2) {
                String[] strArr3 = this.af;
                int length3 = strArr3.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length3) {
                        break;
                    }
                    if (strArr3[i3].contains("audio_type=audio/mp4a-latm")) {
                        str = "audio/mp4a-latm";
                        break;
                    }
                    i3++;
                }
                if (str == null) {
                    AVLog.g("LiveStream", "MediaCodec aac encoder not found, try fdk-aac.");
                    this.h.v(1);
                }
            } else if (this.h.aj() == 1) {
                String[] strArr4 = this.af;
                int length4 = strArr4.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length4) {
                        break;
                    }
                    if (strArr4[i4].contains("audio_type=audio/faac")) {
                        str = "audio/faac";
                        break;
                    }
                    i4++;
                }
                if (str == null) {
                    AVLog.g("LiveStream", "fdk-aac audio encoder not found, break.");
                    break;
                }
            } else {
                continue;
            }
        }
        return str;
    }

    private int al() {
        int an = this.h.an();
        if (an != 1) {
            return (an == 2 || an != 3) ? 3 : 4;
        }
        return 1;
    }

    private String am() {
        if (this.ae == null) {
            String b2 = this.H.b();
            if (b2 == null) {
                throw new AndroidRuntimeException("Not found any valid video encoder");
            }
            AVLog.b("LiveStream", "Supports video encoder list:" + b2);
            this.ae = b2.split(":");
        }
        String str = null;
        boolean ax = this.h.ax();
        boolean bP = this.h.bP();
        if (this.h.U() == 1) {
            if (ax) {
                for (String str2 : this.ae) {
                    if (str2.contains("video_enable_accelera=true") && str2.contains("video_type=video/avc") && (!bP || str2.contains("oes_texture_frame=true"))) {
                        str = "video/avc";
                        break;
                    }
                }
            }
            if (str == null && (str = an()) != null) {
                this.h.f(false);
                AVLog.g("LiveStream", String.format("Hardware video encoder not found, use %s instead.", str));
                b("h264 hardware", "h264 software");
            }
        } else if (this.h.U() == 2) {
            for (String str3 : this.ae) {
                if (str3.contains("video_type=video/bytevc1") && ax == str3.contains("video_enable_accelera=true") && (!bP || !ax || str3.contains("oes_texture_frame=true"))) {
                    str = "video/bytevc1";
                    break;
                }
            }
            if (str == null) {
                if (this.h.e()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("ByteVC1 ");
                    sb.append(ax ? "hardware" : "software");
                    sb.append(" encoder not found, use H.264 hardware encoder instead.");
                    AVLog.g("LiveStream", sb.toString());
                    b(ax ? "ByteVC1 hardware" : "ByteVC1 software", "h264 hardware");
                    this.h.l(1);
                    this.h.f(true);
                    this.h.s(3);
                    return am();
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ByteVC1 ");
                sb2.append(ax ? "hardware" : "software");
                sb2.append(" encoder not found, use H.264 software encoder instead.");
                AVLog.g("LiveStream", sb2.toString());
                b(ax ? "ByteVC1 hardware" : "ByteVC1 software", "h264 software");
                this.h.l(1);
                this.h.f(false);
                if (b(this.h.V(), this.h.W()) >= 4) {
                    this.h.s(1);
                } else {
                    this.h.s(3);
                }
                return am();
            }
        }
        AVLog.e("LiveStream", "Use video encoder: " + str);
        return str;
    }

    private void b(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "Change videoEncoder");
            jSONObject.put("lastEncoder", str);
            jSONObject.put("newEncoder", str2);
        } catch (Exception unused) {
        }
        AVLog.b(4, "Change videoEncoder", jSONObject.toString(), null);
    }

    private String an() {
        i iVar = this.h;
        String str = null;
        if (iVar == null) {
            return null;
        }
        boolean ay = iVar.ay();
        String[] strArr = this.ae;
        int length = strArr.length;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            if (i >= length) {
                break;
            }
            String str2 = strArr[i];
            if (!str2.contains("video_enable_accelera=true")) {
                if (str2.contains("video_type=video/x264")) {
                    if (!ay) {
                        str = "video/x264";
                        z = true;
                        break;
                    }
                    z = true;
                } else if (!str2.contains("video_type=video/bytevc0")) {
                    continue;
                } else {
                    if (ay) {
                        str = "video/bytevc0";
                        z2 = true;
                        break;
                    }
                    z2 = true;
                }
            }
            i++;
        }
        if (str == null) {
            if (z) {
                iVar.g(false);
                return "video/x264";
            }
            if (z2) {
                iVar.g(true);
                return "video/bytevc0";
            }
        }
        return str;
    }

    public void c(final boolean z) {
        if (this.aY == null) {
            return;
        }
        AVLog.f("LiveStream", "DualGame status changed: " + z);
        this.ba = z;
        com.ss.avframework.utils.h.a(this.f789g, new Runnable() { // from class: com.ss.avframework.livestreamv2.-$$Lambda$h$PO-zUWGD3pN7j5MwBoC2rW0JXtc
            @Override // java.lang.Runnable
            public final void run() {
                h.this.h(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(boolean z) {
        VideoSink videoSink;
        VideoTrack videoTrack = this.C;
        if (videoTrack != null && (videoSink = this.J) != null) {
            if (z) {
                videoTrack.b(videoSink);
                this.aY.a(this.C, true);
            } else {
                this.aY.a(videoTrack, false);
                this.C.a(this.J);
            }
        }
        VideoTrack b2 = z ? this.aY.b() : this.C;
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream == null || b2 == null) {
            return;
        }
        mediaEncodeStream.b(this.C);
        this.i.b(this.aY.b());
        f(true);
        this.i.a(b2);
        this.i.a(b2.b());
        e(true);
        this.i.a(b2.b(), this.aS);
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(final String str) {
        this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.2
            @Override // java.lang.Runnable
            public void run() {
                if (h.this.i != null) {
                    AVLog.g("LiveStream-StreamTrace", "setOriginVideoTrack to:" + str + ",Orig Track is:" + h.this.n().e());
                    h.this.i.a(str);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void b(final String str) {
        this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.3
            @Override // java.lang.Runnable
            public void run() {
                if (h.this.i != null) {
                    AVLog.g("LiveStream-StreamTrace", "setOriginAudioTrack to:" + str + ",Orig Track is:" + h.this.U().c());
                    h.this.i.b(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ao() {
        AudioTrack audioTrack;
        VideoTrack videoTrack;
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream != null && (videoTrack = this.C) != null) {
            mediaEncodeStream.b(videoTrack);
            f(true);
            this.i.a(this.C);
            this.i.a(this.C.b());
            AVLog.g("LiveStream-StreamTrace", "setOriginVideoTrack to:" + this.C.b() + ",Orig Track is:" + n().e());
            e(true);
            this.i.a(this.C.b(), this.aS);
        }
        MediaEncodeStream mediaEncodeStream2 = this.i;
        if (mediaEncodeStream2 != null && (audioTrack = this.D) != null) {
            mediaEncodeStream2.b(audioTrack);
            f(false);
            this.i.a(this.D);
            this.i.b(this.D.b());
            e(false);
            this.i.a(this.D.b(), this.aR);
            AudioCapturer audioCapturer = this.N;
            if (audioCapturer != null) {
                audioCapturer.f();
            }
        }
        com.ss.avframework.livestreamv2.d.d dVar = this.Q;
        if (dVar != null) {
            dVar.d();
        }
        a(this.bh, this.bg);
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a() {
        AVLog.b(4, "LiveStream", "stop,status:" + this.l.get(), null);
        if (this.l.get() != 7) {
            this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.4
                @Override // java.lang.Runnable
                public void run() {
                    h.this.bt = false;
                    com.ss.avframework.livestreamv2.f.c cVar = h.this.aG;
                    if (cVar != null) {
                        cVar.a(1, true);
                    }
                    h.this.H();
                }
            });
        }
    }

    public void H() {
        if (this.l.get() == 4) {
            return;
        }
        this.aB = null;
        this.aC = 0;
        I();
        this.f789g.removeCallbacks(this.ap);
        if (this.l.get() != 8) {
            this.l.set(4);
            b(3, 0, 0);
        } else {
            AVLog.g("LiveStream", "Try to stop live stream while mStatus is STATUS_ERROR");
        }
    }

    public void I() {
        AudioTrack audioTrack;
        VideoTrack videoTrack;
        com.ss.avframework.b.b bVar = this.bn;
        if (bVar != null) {
            bVar.a();
            this.bn = null;
        }
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream != null) {
            mediaEncodeStream.e();
        }
        MediaEncodeStream mediaEncodeStream2 = this.i;
        if (mediaEncodeStream2 != null && (videoTrack = this.C) != null) {
            mediaEncodeStream2.b(videoTrack);
            f(true);
        }
        MediaEncodeStream mediaEncodeStream3 = this.i;
        if (mediaEncodeStream3 != null && (audioTrack = this.D) != null) {
            mediaEncodeStream3.b(audioTrack);
            f(false);
        }
        this.an.writeLock().lock();
        TEBundle tEBundle = this.ac;
        if (tEBundle != null) {
            tEBundle.a();
            this.ac = null;
        }
        if (this.aw != null) {
            VideoMixer b2 = this.i.b();
            if (b2 != null) {
                b2.c(this.aw);
            }
            this.aw.a();
            this.aw = null;
        }
        e.a aVar = this.av;
        if (aVar != null) {
            aVar.a();
            this.av = null;
        }
        MediaEncodeStream mediaEncodeStream4 = this.i;
        if (mediaEncodeStream4 != null) {
            mediaEncodeStream4.a((MediaEncodeStream.b) null);
            this.i.a();
            this.i = null;
        }
        AudioEncoderFactory audioEncoderFactory = this.I;
        if (audioEncoderFactory != null) {
            audioEncoderFactory.a();
            this.I = null;
        }
        TEBundle tEBundle2 = this.ad;
        if (tEBundle2 != null) {
            tEBundle2.a();
            this.ad = null;
        }
        synchronized (this.E) {
            Transport transport = this.F;
            if (transport != null) {
                transport.a();
                this.F = null;
            }
        }
        this.an.writeLock().unlock();
        com.ss.avframework.livestreamv2.d.d dVar = this.Q;
        if (dVar != null) {
            dVar.e();
        }
        com.ss.avframework.livestreamv2.f.c cVar = this.aG;
        if (cVar != null) {
            cVar.b(this.l.get());
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void b() {
        if (this.l.get() != 7) {
            this.f789g.post(new a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.-$$Lambda$h$LlhB9xzgm-Uar3YeSy2qM1P2csE
                @Override // java.lang.Runnable
                public final void run() {
                    h.this.aL();
                }
            }, new int[]{0}));
        } else {
            AVLog.h("LiveStream", "Try to start video capture while mStatus is STATUS_END");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void aL() {
        if (this.l.get() != 7) {
            J();
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void c() {
        if (this.l.get() != 7) {
            this.f789g.post(new a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.-$$Lambda$h$X41lANsleHuY0fD4ltukGO78PYY
                @Override // java.lang.Runnable
                public final void run() {
                    h.this.aK();
                }
            }, new int[]{1}));
        } else {
            AVLog.h("LiveStream", "Try to start audio capture while mStatus is STATUS_END");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void aK() {
        if (this.l.get() == 7 || !d(true)) {
            return;
        }
        ap();
    }

    private boolean d(boolean z) {
        return a(this.h.O(), z);
    }

    private boolean a(int i, boolean z) {
        a.C0038a a2;
        if ((i != 1 && i != 2 && i != 5) || (a2 = com.ss.avframework.livestreamv2.k.a.a().a(1)) == null) {
            return true;
        }
        try {
            a2.a();
            return true;
        } catch (Exception e2) {
            AVLog.c(6, "LiveStream", "Method \"" + a2.c + "\" check audio cert failed.", e2);
            if (!z) {
                return false;
            }
            this.l.set(8);
            a(3, 1128616533, e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ap() {
        int n;
        if (this.l.get() == 8) {
            AVLog.h("LiveStream", "Try to start audio capture while mStatus is STATUS_ERROR");
            a(1, -100, new Exception("Error status call on start"));
            return;
        }
        if (this.l.get() == 7) {
            return;
        }
        AudioCapturer audioCapturer = this.N;
        if (audioCapturer != null && audioCapturer.i() == 1) {
            AVLog.g("LiveStream", "Already start audio capture");
            return;
        }
        at();
        AudioDeviceModule audioDeviceModule = this.z;
        if (audioDeviceModule != null && audioDeviceModule.t() && (n = this.z.n()) != 0) {
            this.l.set(8);
            AVLog.h("LiveStream", "AudioDeviceModule.startRecording() failed: " + n);
            a(7, n, new Exception("ADM startRecording error."));
            return;
        }
        if (this.D != null) {
            b(7, 0, 0);
            try {
                if (!aq()) {
                    this.N.c();
                }
                int h = this.N.h();
                if (h != this.h.R()) {
                    b(17, h, 0);
                }
                this.h.j(h);
                this.O = true;
            } catch (Exception e2) {
                if (this.O) {
                    this.O = false;
                    AVLog.g("LiveStream", "Open capture failed(" + e2.getCause() + "(" + Log.getStackTraceString(e2) + ")) with try open audio capture at after 400 ms later");
                    this.f789g.postDelayed(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.5
                        @Override // java.lang.Runnable
                        public void run() {
                            h.this.ay();
                            h.this.ap();
                        }
                    }, 400L);
                    return;
                }
                this.l.set(8);
                AVLog.h("LiveStream", "Start audio capture failed: " + e2.toString());
                a(3, NetError.ERR_INVALID_URL, e2);
            }
            if (this.N.i() == 1) {
                com.ss.avframework.livestreamv2.g.c cVar = this.R;
                if (cVar != null) {
                    cVar.a(this.N);
                }
                ar();
                if (this.at != null) {
                    this.N.f();
                }
                AVLog.e("LiveStream", "Start audio capture success");
                b(8, 0, 0);
            } else {
                this.l.set(8);
                AVLog.h("LiveStream", "Start audio capture failed: mAudioCapture's status is " + this.N.i());
                a(3, NetError.ERR_DISALLOWED_URL_SCHEME, new Exception("Audio capture start fail"));
            }
        }
        if (av()) {
            ao();
        }
    }

    private boolean aq() {
        if (!ZeusTransformUtils.instanceOf(this.N, com.ss.avframework.livestreamv2.a.d.class)) {
            return false;
        }
        if (!this.bk && !this.bl) {
            return false;
        }
        AVLog.b(4, "LiveStream", "startAudioSourceOnBackgroundOrMute: paused " + this.bk + ", muted " + this.bl, null);
        ((com.ss.avframework.livestreamv2.a.d) ZeusTransformUtils.preCheckCast(this.N, com.ss.avframework.livestreamv2.a.d.class, "com.byted.broadcast.lite")).a(this.bk, this.bl);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ar() {
        com.ss.avframework.livestreamv2.a aVar;
        AudioDeviceModule audioDeviceModule = this.z;
        if (audioDeviceModule != null && audioDeviceModule.x()) {
            com.ss.avframework.livestreamv2.a aVar2 = this.at;
            if (aVar2 != null) {
                this.z.a(3, aVar2);
                return;
            }
            return;
        }
        AudioTrack audioTrack = this.D;
        if (audioTrack == null || (aVar = this.at) == null) {
            return;
        }
        audioTrack.a(aVar);
    }

    private void as() {
        com.ss.avframework.livestreamv2.a aVar;
        AudioDeviceModule audioDeviceModule = this.z;
        if (audioDeviceModule != null && audioDeviceModule.x()) {
            com.ss.avframework.livestreamv2.a aVar2 = this.at;
            if (aVar2 != null) {
                this.z.b(3, aVar2);
                return;
            }
            return;
        }
        AudioTrack audioTrack = this.D;
        if (audioTrack == null || (aVar = this.at) == null) {
            return;
        }
        audioTrack.b(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveStream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a extends AudioManager.AudioRecordingCallback {
        private final WeakReference<com.ss.avframework.livestreamv2.f.c> a;

        a(com.ss.avframework.livestreamv2.f.c cVar) {
            this.a = new WeakReference<>(cVar);
        }

        @Override // android.media.AudioManager.AudioRecordingCallback
        public void onRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
            com.ss.avframework.livestreamv2.f.c cVar;
            List<AudioRecordingConfiguration> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            super.onRecordingConfigChanged(list2);
            if (list2.size() > 0) {
                AudioRecordingConfiguration audioRecordingConfiguration = (AudioRecordingConfiguration) ZeusTransformUtils.preCheckCast(list2.get(0), AudioRecordingConfiguration.class, "com.byted.broadcast.lite");
                if (Build.VERSION.SDK_INT < 29 || (cVar = (com.ss.avframework.livestreamv2.f.c) ZeusTransformUtils.preCheckCast(this.a.get(), com.ss.avframework.livestreamv2.f.c.class, "com.byted.broadcast.lite")) == null || audioRecordingConfiguration == null) {
                    return;
                }
                cVar.a(audioRecordingConfiguration.isClientSilenced());
            }
        }
    }

    private void at() {
        int O = this.h.O();
        if (O == 1) {
            this.N = new com.ss.avframework.livestreamv2.a.c(this.aW, O, this.h.Q(), this.h.P(), this.h.R(), this.h.T(), null, this, this.G, this.h.aC());
        } else if (O == 4) {
            this.N = new com.ss.avframework.livestreamv2.a.a(this.h.P(), this.h.R(), this.h.T(), null, this);
        } else {
            this.N = new com.ss.avframework.livestreamv2.a.d(this.aW, O, this.h.Q(), this.h.P(), this.h.R(), this.h.T(), null, this, this.G, this.h.aC(), this.z);
        }
        if (this.z != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                a aVar = new a(this.aG);
                this.bj = aVar;
                this.z.a(aVar, this.f789g);
            }
            this.N.a(this.z);
        }
        AudioCapturer audioCapturer = this.N;
        if (audioCapturer != null) {
            this.D = this.G.a(audioCapturer);
            if (this.z != null) {
                if (this.h.O() == 5) {
                    this.z.i(false);
                } else {
                    this.z.a(true, this.N);
                }
            }
            this.N.a(this);
            this.N.a(this.h.S());
        }
        AudioCapturer audioCapturer2 = this.N;
        if (audioCapturer2 != null) {
            audioCapturer2.a(this.h.ak(), this.h.al(), this.h.am());
            AudioDeviceModule audioDeviceModule = this.z;
            if (audioDeviceModule != null) {
                TEBundle m = audioDeviceModule.m();
                m.a("audio_sample", this.h.P());
                m.a("audio_channels", this.h.R());
                m.a("audio_bit_width", this.h.am());
                this.z.a(m);
            }
        }
    }

    public void J() {
        VideoSink videoSink;
        if (this.l.get() == 8) {
            AVLog.h("LiveStream", "Try to start video capture while mStatus is STATUS_ERROR");
            a(1, NetError.ERR_CONNECTION_RESET, new Exception("Error status call on start"));
            return;
        }
        com.ss.avframework.livestreamv2.a.e eVar = this.j;
        if (eVar != null && eVar.i() == 1) {
            AVLog.g("LiveStream", "Already start video capture");
            return;
        }
        AVLog.b(4, "LiveStream", "Call startVideoCapture. VideoCaptureDevice" + this.h.E(), null);
        aw();
        VideoTrack videoTrack = this.C;
        if (videoTrack != null && (videoSink = this.J) != null) {
            videoTrack.a(videoSink);
        }
        if (this.j != null) {
            b(4, 0, 0);
            this.j.a(this.h.aF());
            a(this.h.t(), this.h.u(), this.h.ae());
            if (au()) {
                return;
            }
            this.j.a(this.h.F(), this.h.G(), this.h.H());
        }
    }

    private boolean au() {
        if (!this.bk) {
            return false;
        }
        if (this.j.h() != this.h.aC()) {
            this.j.a(this.h.aC());
        }
        if (this.h.aC() == 1) {
            return false;
        }
        AVLog.b(4, "LiveStream", "startVideoSourceOnBackground", null);
        this.j.b(this.h.F(), this.h.G(), this.h.H());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean av() {
        boolean z = false;
        boolean z2 = this.l.get() == 2;
        if (z2 && this.h.E() != 0) {
            com.ss.avframework.livestreamv2.a.e eVar = this.j;
            z2 = eVar != null && eVar.i() == 1;
        }
        if (!z2 || this.h.O() == 0) {
            return z2;
        }
        AudioCapturer audioCapturer = this.N;
        if (audioCapturer != null && audioCapturer.i() == 1) {
            z = true;
        }
        return z;
    }

    private void aw() {
        int E = this.h.E();
        if (E != 0) {
            this.aX = E == 5;
            com.ss.avframework.livestreamv2.a.e eVar = new com.ss.avframework.livestreamv2.a.e(E, this.u, this, this.h);
            this.j = eVar;
            eVar.a(this.h.aC());
            this.j.a(this.h.aU());
        }
        com.ss.avframework.livestreamv2.a.e eVar2 = this.j;
        if (eVar2 != null) {
            this.C = this.G.a(eVar2);
            if (ZeusTransformUtils.instanceOf(this.k, com.ss.avframework.livestreamv2.d.b.class) && !this.P) {
                com.ss.avframework.livestreamv2.d.b bVar = (com.ss.avframework.livestreamv2.d.b) ZeusTransformUtils.preCheckCast(this.k, com.ss.avframework.livestreamv2.d.b.class, "com.byted.broadcast.lite");
                bVar.a(this.h.aq());
                this.au.b();
                bVar.a(this.h.V(), this.h.W(), this.h.ao(), Build.MODEL, this.h.ap(), this.h.at(), this.h.au(), ZeusTransformUtils.instanceOf(this.h.as(), AssetManager.class) ? (AssetManager) ZeusTransformUtils.preCheckCast(this.h.as(), AssetManager.class, "com.byted.broadcast.lite") : null, this.h.ar());
                this.P = true;
                bVar.a(this.h.aU());
            }
            if (ZeusTransformUtils.instanceOf(this.k, com.ss.avframework.livestreamv2.d.b.class)) {
                this.C.a((com.ss.avframework.livestreamv2.d.b) ZeusTransformUtils.preCheckCast(this.k, com.ss.avframework.livestreamv2.d.b.class, "com.byted.broadcast.lite"));
            }
            m mVar = this.m;
            if (mVar != null) {
                this.C.a(mVar);
            }
        }
        if (this.y == null) {
            this.y = new com.ss.avframework.livestreamv2.j.b(this, this.f789g);
        }
        a(this.bh, this.bg);
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void d() {
        if (this.l.get() != 7) {
            this.f789g.post(new a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.-$$Lambda$h$I9qMEgeg8FsbjHcUcYgH92FijPo
                @Override // java.lang.Runnable
                public final void run() {
                    h.this.aJ();
                }
            }, new int[]{0}));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void aJ() {
        if (this.l.get() != 7) {
            K();
        }
    }

    public void K() {
        AVLog.b(4, "LiveStream", "Call stopVideoCapture. VideoCaptureDevice: " + this.h.E(), null);
        ax();
    }

    private void ax() {
        VideoTrack videoTrack;
        a(false, this.bg);
        this.an.writeLock().lock();
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream != null && (videoTrack = this.C) != null) {
            mediaEncodeStream.b(videoTrack);
            f(true);
        }
        VideoTrack videoTrack2 = this.C;
        if (videoTrack2 != null) {
            VideoSink videoSink = this.J;
            if (videoSink != null) {
                videoTrack2.b(videoSink);
            }
            m mVar = this.m;
            if (mVar != null) {
                this.C.b(mVar);
            }
            com.ss.avframework.livestreamv2.g.c cVar = this.R;
            if (cVar != null) {
                this.C.b(cVar.e());
            }
        }
        com.ss.avframework.livestreamv2.a.e eVar = this.j;
        if (eVar != null) {
            eVar.c();
            this.j.a();
            this.j = null;
        }
        VideoTrack videoTrack3 = this.C;
        if (videoTrack3 != null) {
            videoTrack3.a((VideoProcessor) null);
            this.C.a();
            this.C = null;
        }
        com.ss.avframework.livestreamv2.j.b bVar = this.y;
        if (bVar != null) {
            bVar.a();
            this.y = null;
        }
        this.an.writeLock().unlock();
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void e() {
        if (this.l.get() != 7) {
            this.f789g.post(new a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.-$$Lambda$h$KwL2gSkSsyFronJnGvMMYmmeNDU
                @Override // java.lang.Runnable
                public final void run() {
                    h.this.aI();
                }
            }, new int[]{1}));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void aI() {
        if (this.l.get() != 7) {
            d(false);
            ay();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ay() {
        AudioManager.AudioRecordingCallback audioRecordingCallback;
        if (this.N != null) {
            AudioDeviceModule audioDeviceModule = this.z;
            if (audioDeviceModule != null && (audioRecordingCallback = this.bj) != null) {
                audioDeviceModule.a(audioRecordingCallback);
            }
            az();
            com.ss.avframework.livestreamv2.g.c cVar = this.R;
            if (cVar != null) {
                cVar.a((AudioCapturer) null);
            }
            b(9, 0, 0);
        }
    }

    private void az() {
        AudioTrack audioTrack;
        this.an.writeLock().lock();
        com.ss.avframework.livestreamv2.c.a.a aVar = this.B;
        if (aVar != null) {
            aVar.a();
            this.B = null;
        }
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream != null && (audioTrack = this.D) != null) {
            mediaEncodeStream.b(audioTrack);
            f(false);
        }
        AudioCapturer audioCapturer = this.N;
        if (audioCapturer != null) {
            audioCapturer.a((AudioSource.a) null);
            this.N.e();
            this.N.d();
            AudioDeviceModule audioDeviceModule = this.z;
            if (audioDeviceModule != null && audioDeviceModule.t()) {
                this.z.p();
            }
            this.N.a();
            this.N = null;
            AVLog.e("LiveStream", "Stop audio capture success");
        }
        if (this.D != null) {
            as();
            this.D.a((AudioProcessor) null);
            this.D.a();
            this.D = null;
        }
        this.an.writeLock().unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aA() {
        com.ss.avframework.livestreamv2.a aVar = this.at;
        if (aVar != null) {
            aVar.a();
            this.at = null;
        }
        m mVar = this.m;
        if (mVar != null) {
            mVar.a();
            this.m = null;
        }
        com.ss.avframework.livestreamv2.d.e eVar = this.k;
        if (eVar != null) {
            if (ZeusTransformUtils.instanceOf(eVar, com.ss.avframework.livestreamv2.d.b.class)) {
                com.ss.avframework.livestreamv2.a aVar2 = this.at;
                if (aVar2 != null) {
                    aVar2.b((com.ss.avframework.livestreamv2.d.b) ZeusTransformUtils.preCheckCast(this.k, com.ss.avframework.livestreamv2.d.b.class, "com.byted.broadcast.lite"));
                }
                ((com.ss.avframework.livestreamv2.d.b) ZeusTransformUtils.preCheckCast(this.k, com.ss.avframework.livestreamv2.d.b.class, "com.byted.broadcast.lite")).a();
                this.P = false;
            }
            this.k = null;
        }
        MediaEngineFactory mediaEngineFactory = this.G;
        if (mediaEngineFactory != null) {
            mediaEngineFactory.d();
            this.G = null;
        }
        com.ss.avframework.livestreamv2.d.d dVar = this.Q;
        if (dVar != null) {
            dVar.a();
            this.Q = null;
        }
        this.l.set(7);
    }

    @Override // com.ss.avframework.livestreamv2.e
    public synchronized void f() {
        Looper looper;
        Thread thread;
        Looper looper2;
        Thread thread2;
        d();
        e();
        aB();
        a();
        if (this.bj != null) {
            this.bj = null;
        }
        if (this.h.bQ()) {
            com.ss.avframework.livestreamv2.e.a aVar = this.bg;
            if (aVar != null) {
                aVar.a();
                this.bg = null;
            }
            this.bh = false;
        }
        com.ss.avframework.livestreamv2.audioeffect.a.a(this.f789g);
        SITICalculator sITICalculator = this.x;
        if (sITICalculator != null) {
            sITICalculator.a();
        }
        RTMPReconnectHelper rTMPReconnectHelper = this.bs;
        if (rTMPReconnectHelper != null) {
            rTMPReconnectHelper.a();
        }
        this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.-$$Lambda$h$gylpezEjIE3ugzyV4rQ4U9WDseA
            @Override // java.lang.Runnable
            public final void run() {
                h.this.aH();
            }
        });
        final boolean[] zArr = {true};
        if (this.l.get() != 7) {
            this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.6
                @Override // java.lang.Runnable
                public void run() {
                    h.this.aA();
                    synchronized (h.this.aQ) {
                        zArr[0] = false;
                        h.this.aQ.notifyAll();
                    }
                }
            });
            synchronized (this.aQ) {
                try {
                    this.aQ.wait(3000L);
                    if (zArr[0]) {
                        AVLog.g("LiveStream", "Waiting work thread timeout with dump thread stack:");
                        Handler handler = this.f789g;
                        if (handler != null && (looper2 = handler.getLooper()) != null && (thread2 = looper2.getThread()) != null) {
                            a(thread2, "LiveStream");
                        }
                        Handler handler2 = this.u;
                        if (handler2 != null && (looper = handler2.getLooper()) != null && (thread = looper.getThread()) != null) {
                            a(thread, "LiveStream");
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        this.l.set(7);
        if (zArr[0]) {
            AudioCapturer audioCapturer = this.N;
            if (audioCapturer != null) {
                audioCapturer.d();
            }
            com.ss.avframework.livestreamv2.a.e eVar = this.j;
            if (eVar != null) {
                eVar.c();
            }
            AVLog.g("LiveStream", "Release on work thread timeout.");
        }
        com.ss.avframework.livestreamv2.f.c cVar = this.aG;
        if (cVar != null) {
            cVar.a(1, true);
        }
        com.ss.avframework.utils.f fVar = this.S;
        if (fVar != null) {
            this.S = null;
            com.ss.avframework.utils.g.a(fVar);
        }
        com.ss.avframework.utils.g.a(this.T);
        this.T = null;
        com.ss.avframework.utils.g.a(this.U);
        this.U = null;
        this.L = null;
        this.K = null;
        this.h.aZ();
        this.bd.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void aH() {
        this.bk = false;
        this.bl = false;
        VideoEncoderFactory videoEncoderFactory = this.H;
        if (videoEncoderFactory != null) {
            videoEncoderFactory.a();
            this.H = null;
        }
        AudioDeviceModule audioDeviceModule = this.z;
        if (audioDeviceModule != null) {
            audioDeviceModule.a((AudioProcessor) null);
        }
        com.ss.avframework.livestreamv2.b bVar = this.aY;
        if (bVar != null) {
            bVar.a();
            this.aY = null;
        }
    }

    public static void a(Thread thread, String str) {
        if (thread != null) {
            String str2 = "{status:" + thread.getState() + ",id:" + thread.getId() + ",name:" + thread.getName() + "}";
            String str3 = str + ".ANR";
            AVLog.g(str3, str2);
            AVLog.c(str3, str2);
            try {
                for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                    String str4 = "    at " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + " :" + stackTraceElement.getLineNumber() + ")";
                    AVLog.g(str3, str4);
                    AVLog.c(str3, str4);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void aB() {
        if (this.l.get() != 7) {
            this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.7
                @Override // java.lang.Runnable
                public void run() {
                    if (h.this.R != null) {
                        h.this.R.a();
                        h.this.R.f();
                        h.this.R = null;
                    }
                }
            });
        }
    }

    public int a(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        com.ss.avframework.livestreamv2.a.e eVar = this.j;
        if (eVar != null) {
            return eVar.a(byteBuffer, i, i2, i3, j);
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void g() {
        com.ss.avframework.livestreamv2.a.e eVar = this.j;
        if (eVar != null) {
            eVar.a((d.a) null, 0);
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(int i) {
        if (i != 6 && this.h.E() == 3) {
            StringBuilder sb = new StringBuilder();
            sb.append("Screen mode ignore switch, current mode ");
            sb.append(this.aW);
            sb.append(", mode=");
            AudioCapturer audioCapturer = this.N;
            sb.append(audioCapturer != null ? Integer.valueOf(audioCapturer.b()) : "-1");
            AVLog.f("LiveStream", sb.toString());
            return;
        }
        f(i);
        AudioCapturer audioCapturer2 = this.N;
        if (audioCapturer2 == null || !ZeusTransformUtils.instanceOf(audioCapturer2, com.ss.avframework.livestreamv2.a.c.class)) {
            return;
        }
        ((com.ss.avframework.livestreamv2.a.c) ZeusTransformUtils.preCheckCast((com.ss.avframework.livestreamv2.a.c) ZeusTransformUtils.preCheckCast(this.N, com.ss.avframework.livestreamv2.a.c.class, "com.byted.broadcast.lite"), com.ss.avframework.livestreamv2.a.c.class, "com.byted.broadcast.lite")).b(i);
    }

    public int a(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        AudioCapturer audioCapturer = this.N;
        if (audioCapturer == null || !ZeusTransformUtils.instanceOf(audioCapturer, com.ss.avframework.livestreamv2.a.a.class)) {
            return -1;
        }
        return ((com.ss.avframework.livestreamv2.a.a) ZeusTransformUtils.preCheckCast(this.N, com.ss.avframework.livestreamv2.a.a.class, "com.byted.broadcast.lite")).a(byteBuffer, i, i2, i3, i4, j);
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(e.InterfaceC0033e interfaceC0033e) {
        this.L = (e.InterfaceC0033e) ZeusTransformUtils.wrapperContextForParams(interfaceC0033e, e.InterfaceC0033e.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(e.d dVar) {
        this.K = (e.d) ZeusTransformUtils.wrapperContextForParams(dVar, e.d.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(final boolean z) {
        AVLog.b(4, "LiveStream", "setAudioMute(" + z + ")", null);
        if (this.l.get() != 7) {
            this.f789g.post(new a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.-$$Lambda$h$apoFPAu8YuEpr-9fr6SopAdfHyI
                @Override // java.lang.Runnable
                public final void run() {
                    h.this.g(z);
                }
            }, new int[]{1}));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(boolean z) {
        if (this.N != null) {
            if (!d(!z) && !z) {
                return;
            } else {
                this.N.a(z);
            }
        }
        this.bl = z;
    }

    @Override // com.ss.avframework.livestreamv2.e
    public int a(String str, Object obj, int i) {
        return a(str, obj, i, true, true);
    }

    @Override // com.ss.avframework.livestreamv2.e
    public int a(String str, Object obj, int i, boolean z, boolean z2) {
        return a(str, obj, i, z, z2, 0);
    }

    @Override // com.ss.avframework.livestreamv2.e
    public int a(final String str, final Object obj, final int i, final boolean z, final boolean z2, final int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.bf == 0) {
            this.bf = currentTimeMillis;
        }
        if (currentTimeMillis - this.bf > 30000) {
            AVLog.e("LiveStream", "addSeiField is called " + this.be + " times in last 30s.");
            this.bf = currentTimeMillis;
            this.be = 0;
        }
        this.be++;
        if (this.F == null) {
            return -1;
        }
        final int[] iArr = {0};
        final String str2 = this.bq;
        this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.-$$Lambda$h$f940O11vGqJ9-OprGzcZ80bab7A
            @Override // java.lang.Runnable
            public final void run() {
                h.this.a(z, str2, iArr, str, obj, i, z2, i2);
            }
        });
        return iArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, String str, int[] iArr, String str2, Object obj, int i, boolean z2, int i2) {
        VsyncModule d2;
        Transport transport = this.F;
        if (transport != null) {
            long j = 0;
            VideoTrack videoTrack = this.C;
            if (!z && videoTrack != null && (d2 = transport.d()) != null && str != null) {
                j = d2.a(str);
            }
            iArr[0] = transport.a(str2, obj, i, j, z, z2, i2);
            return;
        }
        iArr[0] = -1;
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void b(int i) {
        VideoMixer b2;
        this.aV = i;
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream == null || (b2 = mediaEncodeStream.b()) == null) {
            return;
        }
        TEBundle tEBundle = new TEBundle();
        b2.b(tEBundle);
        tEBundle.a("vmixer_bg_color", i);
        b2.a(tEBundle);
        tEBundle.a();
    }

    public void a(final VideoSink videoSink) {
        if (this.l.get() != 7) {
            this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.8
                @Override // java.lang.Runnable
                public void run() {
                    VideoSink videoSink2 = videoSink;
                    if (h.this.C != null && h.this.J != null) {
                        h.this.C.b(h.this.J);
                        h.this.J.a();
                        h.this.J = null;
                    }
                    if (h.this.J != null) {
                        h.this.J.a();
                        h.this.J = null;
                    }
                    h.this.J = videoSink2;
                    if (h.this.C == null || h.this.J == null) {
                        return;
                    }
                    h.this.C.a(h.this.J);
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void h() {
        if (Thread.currentThread() != this.f789g.getLooper().getThread()) {
            this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.-$$Lambda$gABIxnTIa4tnNE0hpkwVzhqD7ek
                @Override // java.lang.Runnable
                public final void run() {
                    h.this.h();
                }
            });
            return;
        }
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream != null) {
            mediaEncodeStream.i();
        }
    }

    public double e(String str) {
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream != null) {
            return mediaEncodeStream.d(str);
        }
        return 0.0d;
    }

    @Override // com.ss.avframework.livestreamv2.e
    public boolean a(j jVar) {
        boolean z;
        try {
            z = this.an.readLock().tryLock(100L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            z = false;
        }
        if (!z) {
            AVLog.c("LiveStream", "Maybe be stream will be release.");
            return false;
        }
        jVar.x();
        jVar.b(this.ao);
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream != null) {
            mediaEncodeStream.a((StaticsReport) jVar);
            jVar.b(this.i.c().d());
            jVar.a(this.i.b().d());
        }
        VideoTrack videoTrack = this.C;
        if (videoTrack != null) {
            videoTrack.a(jVar);
        }
        AudioTrack audioTrack = this.D;
        if (audioTrack != null) {
            audioTrack.a(jVar);
        }
        com.ss.avframework.livestreamv2.a.e eVar = this.j;
        if (eVar != null) {
            eVar.a(jVar);
        }
        synchronized (this.E) {
            Transport transport = this.F;
            if (transport != null) {
                transport.a((StaticsReport) jVar);
            }
        }
        VideoFrameStatistics videoFrameStatistics = this.A;
        if (videoFrameStatistics != null) {
            videoFrameStatistics.a(jVar);
        }
        this.an.readLock().unlock();
        return true;
    }

    @Override // com.ss.avframework.livestreamv2.e
    public com.ss.avframework.livestreamv2.d.e i() {
        return this.k;
    }

    @Override // com.ss.avframework.livestreamv2.e
    public com.ss.avframework.livestreamv2.g.a j() {
        return this.R;
    }

    @Override // com.ss.avframework.livestreamv2.e
    public com.ss.avframework.livestreamv2.b.a k() {
        com.ss.avframework.livestreamv2.a.e eVar = this.j;
        if (eVar != null) {
            return eVar.g();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.a.e.InterfaceC0025e
    public void M() {
        com.ss.avframework.livestreamv2.g.c cVar = this.R;
        if (cVar != null) {
            VideoSink e2 = cVar.e();
            VideoTrack videoTrack = this.C;
            if (videoTrack != null && e2 != null) {
                videoTrack.a(e2);
            }
        }
        this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.10
            @Override // java.lang.Runnable
            public void run() {
                if (h.this.av()) {
                    h.this.ao();
                    h hVar = h.this;
                    hVar.c(hVar.ba);
                }
            }
        });
        if (this.l.get() != 7) {
            this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.11
                @Override // java.lang.Runnable
                public void run() {
                    int f2 = h.this.j != null ? h.this.j.f() : 0;
                    h hVar = h.this;
                    hVar.b(5, hVar.h.E(), f2);
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.a.e.InterfaceC0025e
    public void N() {
        if (this.l.get() != 7) {
            this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.12
                @Override // java.lang.Runnable
                public void run() {
                    h.this.b(6, 0, 0);
                }
            });
        }
        this.aZ = false;
        com.ss.avframework.livestreamv2.g.c cVar = this.R;
        if (cVar != null) {
            cVar.a((com.ss.avframework.capture.a.d) null);
        }
    }

    @Override // com.ss.avframework.livestreamv2.a.e.InterfaceC0025e
    public void b(final int i, final Exception exc) {
        if (this.l.get() != 7) {
            this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.13
                @Override // java.lang.Runnable
                public void run() {
                    AVLog.h("LiveStream", "onVideoCaptureError: code " + i + ", message " + exc.toString());
                    StringBuilder sb = new StringBuilder();
                    sb.append("onVideoCaptureError: code ");
                    sb.append(i);
                    AVLog.b(6, "LiveStream", sb.toString(), exc);
                    h.this.l.set(8);
                    h.this.a(2, i, exc);
                    com.ss.avframework.livestreamv2.f.c cVar = h.this.aG;
                    if (cVar != null) {
                        cVar.a(false, i);
                    }
                }
            });
        }
    }

    public void c(final int i) {
        Handler handler = this.t;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.14
                @Override // java.lang.Runnable
                public void run() {
                    if (h.this.M != null) {
                        h.this.M.a(1, i, 0);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aC() {
        if (this.l.get() == 8 || this.l.get() == 7) {
            AVLog.h("LiveStream", "Try to reconnect rtmp while mStatus is " + this.l.get());
            a(1, NetError.ERR_CONNECTION_ABORTED, new Exception("Error status call on rtmpReconnect"));
            return;
        }
        this.l.set(3);
        this.aG.a();
        int i = this.ag + 1;
        this.ag = i;
        if (!this.aj) {
            this.ah = false;
        }
        b(15, i, 0);
        String str = "Reconnect with " + q() + ", current reconnect count " + this.ag;
        AVLog.e("LiveStream", str);
        com.ss.avframework.livestreamv2.f.c cVar = this.aG;
        if (cVar != null) {
            cVar.a("LiveStream", str);
        }
        if (this.l.get() == 2 || this.l.get() == 3) {
            I();
            if (!this.h.B().f852g) {
                ab();
            }
            s();
            F();
            if (this.am && !this.ah) {
                ad();
            }
            D();
            return;
        }
        AVLog.h("LiveStream", "mStatus status is " + this.l.get() + " on rtmpReconnect");
        H();
    }

    public void a(int i, int i2, String str) {
        if (i2 != 0) {
            if (this.l.get() != 7) {
                this.h.t(i2);
                a(this.h.t(), this.h.u(), i2);
            }
            b(i, i2, str);
        }
    }

    public void b(int i, int i2, String str) {
        int i3;
        int i4;
        StringBuilder sb;
        String str2;
        com.ss.avframework.livestreamv2.f.c cVar = this.aG;
        if (cVar != null) {
            RtmpCacheConfig aM = this.h.aM();
            if (aM != null) {
                int b2 = aM.getB();
                i4 = aM.getC();
                i3 = b2;
            } else {
                i3 = 0;
                i4 = 0;
            }
            if (i2 > i) {
                sb = new StringBuilder();
                str2 = "up-";
            } else {
                sb = new StringBuilder();
                str2 = "down-";
            }
            sb.append(str2);
            sb.append(str);
            cVar.a(i, i2, i3, i4, sb.toString());
        }
    }

    public long O() {
        return this.ao;
    }

    public void P() {
        Transport transport = this.F;
        if (transport != null) {
            transport.b();
        }
    }

    public long d(int i) {
        if (i != 1 && i != 1001 && i != 2999) {
            switch (i) {
                case DownloadErrorCode.ERROR_CRONET_ERROR_BASE /* 2000 */:
                case 2001:
                case 2002:
                    break;
                default:
                    return 0L;
            }
        }
        synchronized (this.E) {
            Transport transport = this.F;
            if (transport == null) {
                return 0L;
            }
            return transport.a(i);
        }
    }

    public String e(int i) {
        SITICalculator sITICalculator;
        if (i == 3 && (sITICalculator = this.x) != null) {
            return sITICalculator.c();
        }
        return null;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer.a
    public void a(final int i, final Exception exc) {
        if (this.l.get() != 7) {
            this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.16
                @Override // java.lang.Runnable
                public void run() {
                    AVLog.h("LiveStream", "onAudioCaptureError: code " + i + ", message " + exc.toString());
                    h.this.l.set(8);
                    h.this.a(3, i, exc);
                    com.ss.avframework.livestreamv2.f.c cVar = h.this.aG;
                    if (cVar != null) {
                        cVar.a(true, i);
                    }
                }
            });
        }
    }

    public boolean Q() {
        com.ss.avframework.livestreamv2.a.e eVar = this.j;
        return eVar != null && eVar.i() == 1;
    }

    public boolean R() {
        AudioCapturer audioCapturer = this.N;
        return audioCapturer != null && audioCapturer.i() == 1;
    }

    public int S() {
        return this.l.get();
    }

    public void a(e.f fVar) {
        e.f fVar2 = (e.f) ZeusTransformUtils.wrapperContextForParams(fVar, e.f.class, "com.byted.broadcast.lite");
        Handler handler = this.f789g;
        if (handler != null) {
            handler.post(new Runnable(this, fVar2) { // from class: com.ss.avframework.livestreamv2.h.17
                final /* synthetic */ e.f a;
                final /* synthetic */ h b;

                {
                    e.f fVar3 = (e.f) ZeusTransformUtils.wrapperContextForParams(fVar2, e.f.class, "com.byted.broadcast.lite");
                    this.b = this;
                    this.a = fVar3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (this.b.l.get() == 7) {
                        return;
                    }
                    if (this.b.m == null) {
                        this.b.m = new m();
                    }
                    this.b.m.a(this.a);
                    if (this.b.C != null) {
                        if (!this.b.h.bQ() || !this.b.bh) {
                            this.b.C.a(this.b.m);
                        } else {
                            h hVar = this.b;
                            hVar.a(hVar.bh, this.b.bg);
                        }
                    }
                }
            });
        }
    }

    public void a(e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        Handler handler = this.f789g;
        if (handler != null) {
            handler.post(new Runnable(this, bVar2) { // from class: com.ss.avframework.livestreamv2.h.18
                final /* synthetic */ e.b a;
                final /* synthetic */ h b;

                {
                    e.b bVar3 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar2, e.b.class, "com.byted.broadcast.lite");
                    this.b = this;
                    this.a = bVar3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (this.b.l.get() == 7) {
                        return;
                    }
                    if (this.a == null) {
                        if (this.b.ax != null) {
                            if (this.b.at != null) {
                                this.b.at.b(this.b.ax);
                            }
                            h.a(this.b, (e.b) null);
                            return;
                        }
                        return;
                    }
                    if (this.b.at == null) {
                        this.b.at = new com.ss.avframework.livestreamv2.a();
                    }
                    h.a(this.b, this.a);
                    this.b.at.a(this.a);
                    this.b.ar();
                    if (this.b.N != null) {
                        this.b.N.f();
                    }
                }
            });
        }
    }

    private void e(boolean z) {
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream == null) {
            return;
        }
        if (z) {
            synchronized (this.ay) {
                Iterator<com.ss.avframework.livestreamv2.d> it = this.aA.iterator();
                while (it.hasNext()) {
                    com.ss.avframework.livestreamv2.d dVar = (com.ss.avframework.livestreamv2.d) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.d.class, "com.byted.broadcast.lite");
                    VideoTrack h = ZeusTransformUtils.instanceOf(dVar, g.class) ? ((g) ZeusTransformUtils.preCheckCast(dVar, g.class, "com.byted.broadcast.lite")).h() : null;
                    if (h != null) {
                        mediaEncodeStream.a(h);
                        mediaEncodeStream.a(dVar.e(), dVar.f());
                    }
                }
            }
            return;
        }
        synchronized (this.ay) {
            Iterator<com.ss.avframework.livestreamv2.c> it2 = this.az.iterator();
            while (it2.hasNext()) {
                com.ss.avframework.livestreamv2.c cVar = (com.ss.avframework.livestreamv2.c) ZeusTransformUtils.preCheckCast(it2.next(), com.ss.avframework.livestreamv2.c.class, "com.byted.broadcast.lite");
                AudioTrack f2 = ZeusTransformUtils.instanceOf(cVar, f.class) ? ((f) ZeusTransformUtils.preCheckCast(cVar, f.class, "com.byted.broadcast.lite")).f() : null;
                if (f2 != null) {
                    mediaEncodeStream.a(f2);
                    mediaEncodeStream.a(cVar.c(), cVar.d());
                }
            }
        }
    }

    private void f(boolean z) {
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream == null) {
            return;
        }
        b(this.bh, this.bg);
        if (z) {
            synchronized (this.ay) {
                Iterator<com.ss.avframework.livestreamv2.d> it = this.aA.iterator();
                while (it.hasNext()) {
                    com.ss.avframework.livestreamv2.d dVar = (com.ss.avframework.livestreamv2.d) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.d.class, "com.byted.broadcast.lite");
                    VideoTrack h = ZeusTransformUtils.instanceOf(dVar, g.class) ? ((g) ZeusTransformUtils.preCheckCast(dVar, g.class, "com.byted.broadcast.lite")).h() : null;
                    if (h != null) {
                        mediaEncodeStream.b(h);
                    }
                }
            }
            return;
        }
        synchronized (this.ay) {
            Iterator<com.ss.avframework.livestreamv2.c> it2 = this.az.iterator();
            while (it2.hasNext()) {
                com.ss.avframework.livestreamv2.c cVar = (com.ss.avframework.livestreamv2.c) ZeusTransformUtils.preCheckCast(it2.next(), com.ss.avframework.livestreamv2.c.class, "com.byted.broadcast.lite");
                AudioTrack f2 = ZeusTransformUtils.instanceOf(cVar, f.class) ? ((f) ZeusTransformUtils.preCheckCast(cVar, f.class, "com.byted.broadcast.lite")).f() : null;
                if (f2 != null) {
                    mediaEncodeStream.b(f2);
                }
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public com.ss.avframework.livestreamv2.c l() {
        return f((String) null);
    }

    public com.ss.avframework.livestreamv2.c f(String str) {
        final f fVar = new f(this.G, new f.a() { // from class: com.ss.avframework.livestreamv2.h.19
            @Override // com.ss.avframework.livestreamv2.f.a
            public void a(final f fVar2) {
                synchronized (h.this.ay) {
                    h.this.az.remove(fVar2);
                }
                com.ss.avframework.utils.h.a(h.this.f789g, new Runnable() { // from class: com.ss.avframework.livestreamv2.h.19.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AudioTrack f2 = fVar2.f();
                        if (f2 == null || h.this.i == null) {
                            return;
                        }
                        h.this.i.b(f2);
                    }
                });
            }

            @Override // com.ss.avframework.livestreamv2.f.a
            public void b(final f fVar2) {
                h.this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.19.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (fVar2 == null || h.this.i == null) {
                            return;
                        }
                        h.this.i.a(fVar2.c(), fVar2.d());
                    }
                });
            }
        }, this.h.ak(), this.h.al(), null, str);
        synchronized (this.ay) {
            this.az.add(fVar);
        }
        com.ss.avframework.utils.h.a(this.f789g, new Runnable() { // from class: com.ss.avframework.livestreamv2.h.20
            @Override // java.lang.Runnable
            public void run() {
                if (h.this.i != null) {
                    h.this.i.a(fVar.f());
                    h.this.i.a(fVar.c(), fVar.d());
                }
            }
        });
        return fVar;
    }

    @Override // com.ss.avframework.livestreamv2.e
    public com.ss.avframework.livestreamv2.d m() {
        return g((String) null);
    }

    public com.ss.avframework.livestreamv2.d g(String str) {
        Handler handler = this.u;
        if (handler == null) {
            AVLog.b(6, "LiveStream", "createInputVideoStream error: mVideoCaptureHandler is null", null);
            return null;
        }
        final g gVar = new g(this.G, handler, new g.a() { // from class: com.ss.avframework.livestreamv2.h.21
            @Override // com.ss.avframework.livestreamv2.g.a
            public void a(final g gVar2, final VideoMixer.VideoMixerDescription videoMixerDescription) {
                com.ss.avframework.utils.h.a(h.this.f789g, new Runnable() { // from class: com.ss.avframework.livestreamv2.h.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (gVar2.h() == null || h.this.i == null) {
                            return;
                        }
                        h.this.i.a(gVar2.e(), videoMixerDescription);
                    }
                });
            }

            @Override // com.ss.avframework.livestreamv2.g.a
            public void a(final g gVar2) {
                synchronized (h.this.ay) {
                    h.this.aA.remove(gVar2);
                }
                com.ss.avframework.utils.h.a(h.this.f789g, new Runnable() { // from class: com.ss.avframework.livestreamv2.h.21.2
                    @Override // java.lang.Runnable
                    public void run() {
                        VideoTrack h = gVar2.h();
                        if (h == null || h.this.i == null) {
                            return;
                        }
                        h.this.i.b(h);
                    }
                });
            }
        }, this.h.V(), this.h.W(), this.h.ae(), str);
        synchronized (this.ay) {
            this.aA.add(gVar);
        }
        com.ss.avframework.utils.h.a(this.f789g, new Runnable() { // from class: com.ss.avframework.livestreamv2.h.22
            @Override // java.lang.Runnable
            public void run() {
                if (h.this.i != null) {
                    h.this.i.a(gVar.h());
                    h.this.i.a(gVar.e(), gVar.f());
                }
            }
        });
        return gVar;
    }

    public void T() {
        VideoMixer b2;
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream == null || (b2 = mediaEncodeStream.b()) == null) {
            return;
        }
        b2.f();
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(boolean z, boolean z2) {
        if (z) {
            b(z, z2);
        }
    }

    private void b(boolean z, boolean z2) {
        if (!z && this.aX) {
            AVLog.g("LiveStream", "Can not set VideoMixerMode In BlackFrameMode,Set it to false.");
            z2 = false;
        }
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream != null && z) {
            mediaEncodeStream.c().a(z2);
        }
        if (z) {
            this.aT = z2;
        }
    }

    public com.ss.avframework.livestreamv2.c U() {
        return this.bv;
    }

    @Override // com.ss.avframework.livestreamv2.e
    public com.ss.avframework.livestreamv2.d n() {
        return this.bw;
    }

    /* compiled from: LiveStream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b {
        private WeakReference<h> a;

        public b(h hVar) {
            this.a = new WeakReference<>(hVar);
        }

        public boolean a() {
            h hVar = (h) ZeusTransformUtils.preCheckCast(this.a.get(), h.class, "com.byted.broadcast.lite");
            i p = hVar != null ? hVar.p() : null;
            return p != null && p.aw() == 1;
        }

        public void b() {
            h hVar = (h) ZeusTransformUtils.preCheckCast(this.a.get(), h.class, "com.byted.broadcast.lite");
            com.ss.avframework.livestreamv2.d.e i = hVar != null ? hVar.i() : null;
            if (i == null || !ZeusTransformUtils.instanceOf(i, com.ss.avframework.livestreamv2.d.b.class)) {
                return;
            }
            ((com.ss.avframework.livestreamv2.d.b) ZeusTransformUtils.preCheckCast(i, com.ss.avframework.livestreamv2.d.b.class, "com.byted.broadcast.lite")).d(a());
        }
    }

    public void a(b bVar) {
        if (bVar != null) {
            this.au = bVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(final String str) {
        boolean post = this.l.get() != 7 ? this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.25
            @Override // java.lang.Runnable
            public void run() {
                if (h.this.i == null) {
                    com.ss.avframework.livestreamv2.g.a c2 = h.this.R.c();
                    if (ZeusTransformUtils.instanceOf(c2, c.class)) {
                        ((c) ZeusTransformUtils.preCheckCast((c) ZeusTransformUtils.preCheckCast(c2, c.class, "com.byted.broadcast.lite"), c.class, "com.byted.broadcast.lite")).a(11, 0, 0L, "EncodeStream is null, maybe publish no start.");
                        return;
                    }
                    return;
                }
                h.this.i.c(str);
            }
        }) : false;
        com.ss.avframework.livestreamv2.g.c cVar = this.R;
        if (post || cVar == null) {
            return;
        }
        com.ss.avframework.livestreamv2.g.a c2 = cVar.c();
        if (ZeusTransformUtils.instanceOf(c2, c.class)) {
            ((c) ZeusTransformUtils.preCheckCast((c) ZeusTransformUtils.preCheckCast(c2, c.class, "com.byted.broadcast.lite"), c.class, "com.byted.broadcast.lite")).a(11, 0, 0L, "Publiser status exception(" + this.l + ")");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aD() {
        if (this.l.get() != 7) {
            this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.26
                @Override // java.lang.Runnable
                public void run() {
                    if (h.this.i != null) {
                        h.this.i.f();
                    }
                }
            });
        }
    }

    public void f(int i) {
        this.aW = i;
        AudioCapturer audioCapturer = this.N;
        com.ss.avframework.livestreamv2.a.c cVar = (audioCapturer == null || !ZeusTransformUtils.instanceOf(audioCapturer, com.ss.avframework.livestreamv2.a.c.class)) ? null : (com.ss.avframework.livestreamv2.a.c) ZeusTransformUtils.preCheckCast((com.ss.avframework.livestreamv2.a.c) ZeusTransformUtils.preCheckCast(this.N, com.ss.avframework.livestreamv2.a.c.class, "com.byted.broadcast.lite"), com.ss.avframework.livestreamv2.a.c.class, "com.byted.broadcast.lite");
        if (cVar != null) {
            cVar.a(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0085 A[Catch: JSONException -> 0x00e5, TryCatch #1 {JSONException -> 0x00e5, blocks: (B:3:0x0018, B:5:0x0033, B:7:0x0039, B:8:0x0048, B:10:0x004e, B:12:0x0054, B:14:0x007f, B:16:0x0085, B:17:0x008d, B:19:0x0093, B:20:0x009d, B:22:0x00a3, B:24:0x00a9, B:26:0x00af, B:27:0x00c5, B:29:0x00cb, B:44:0x0064, B:46:0x006a, B:48:0x0070), top: B:2:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0093 A[Catch: JSONException -> 0x00e5, TryCatch #1 {JSONException -> 0x00e5, blocks: (B:3:0x0018, B:5:0x0033, B:7:0x0039, B:8:0x0048, B:10:0x004e, B:12:0x0054, B:14:0x007f, B:16:0x0085, B:17:0x008d, B:19:0x0093, B:20:0x009d, B:22:0x00a3, B:24:0x00a9, B:26:0x00af, B:27:0x00c5, B:29:0x00cb, B:44:0x0064, B:46:0x006a, B:48:0x0070), top: B:2:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cb A[Catch: JSONException -> 0x00e5, TRY_LEAVE, TryCatch #1 {JSONException -> 0x00e5, blocks: (B:3:0x0018, B:5:0x0033, B:7:0x0039, B:8:0x0048, B:10:0x004e, B:12:0x0054, B:14:0x007f, B:16:0x0085, B:17:0x008d, B:19:0x0093, B:20:0x009d, B:22:0x00a3, B:24:0x00a9, B:26:0x00af, B:27:0x00c5, B:29:0x00cb, B:44:0x0064, B:46:0x006a, B:48:0x0070), top: B:2:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d3  */
    @Override // com.ss.avframework.livestreamv2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(java.lang.String r18) {
        /*
            r17 = this;
            java.lang.String r0 = "maxBitrate"
            java.lang.String r1 = "minBitrate"
            java.lang.String r2 = "useHardware"
            java.lang.String r3 = "defaultBitrate"
            java.lang.String r4 = "cap_adapted_quirks"
            java.lang.String r5 = "cap_adapted_height"
            java.lang.String r6 = "fps"
            java.lang.String r7 = "capHeightRate"
            java.lang.String r8 = "cap_adapted_width"
            java.lang.String r9 = "height"
            java.lang.String r10 = "capWidthRate"
            java.lang.String r11 = "width"
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch: org.json.JSONException -> Le5
            r13 = r18
            r12.<init>(r13)     // Catch: org.json.JSONException -> Le5
            java.lang.String r13 = "PushBase"
            org.json.JSONObject r12 = r12.getJSONObject(r13)     // Catch: org.json.JSONException -> Le5
            com.ss.avframework.utils.TEBundle r13 = new com.ss.avframework.utils.TEBundle     // Catch: org.json.JSONException -> Le5
            r13.<init>()     // Catch: org.json.JSONException -> Le5
            r14 = 0
            boolean r15 = r12.isNull(r11)     // Catch: org.json.JSONException -> Le5
            r16 = 1
            if (r15 != 0) goto L48
            boolean r15 = r12.isNull(r9)     // Catch: org.json.JSONException -> Le5
            if (r15 != 0) goto L48
            int r14 = r12.getInt(r11)     // Catch: org.json.JSONException -> Le5
            r13.a(r11, r14)     // Catch: org.json.JSONException -> Le5
            int r11 = r12.getInt(r9)     // Catch: org.json.JSONException -> Le5
            r13.a(r9, r11)     // Catch: org.json.JSONException -> Le5
            r14 = 1
        L48:
            boolean r9 = r12.isNull(r10)     // Catch: org.json.JSONException -> Le5
            if (r9 != 0) goto L64
            boolean r9 = r12.isNull(r7)     // Catch: org.json.JSONException -> Le5
            if (r9 != 0) goto L64
            double r8 = r12.getDouble(r10)     // Catch: org.json.JSONException -> Le5
            r13.a(r10, r8)     // Catch: org.json.JSONException -> Le5
            double r8 = r12.getDouble(r7)     // Catch: org.json.JSONException -> Le5
            r13.a(r7, r8)     // Catch: org.json.JSONException -> Le5
        L62:
            r14 = 1
            goto L7f
        L64:
            boolean r7 = r12.isNull(r8)     // Catch: org.json.JSONException -> Le5
            if (r7 != 0) goto L7f
            boolean r7 = r12.isNull(r5)     // Catch: org.json.JSONException -> Le5
            if (r7 != 0) goto L7f
            int r7 = r12.getInt(r8)     // Catch: org.json.JSONException -> Le5
            r13.a(r8, r7)     // Catch: org.json.JSONException -> Le5
            int r7 = r12.getInt(r5)     // Catch: org.json.JSONException -> Le5
            r13.a(r5, r7)     // Catch: org.json.JSONException -> Le5
            goto L62
        L7f:
            boolean r5 = r12.isNull(r6)     // Catch: org.json.JSONException -> Le5
            if (r5 != 0) goto L8d
            int r5 = r12.getInt(r6)     // Catch: org.json.JSONException -> Le5
            r13.a(r6, r5)     // Catch: org.json.JSONException -> Le5
            r14 = 1
        L8d:
            boolean r5 = r12.isNull(r4)     // Catch: org.json.JSONException -> Le5
            if (r5 != 0) goto L9d
            int r5 = r12.getInt(r4)     // Catch: org.json.JSONException -> Le5
            r5 = r5 & 1
            r13.a(r4, r5)     // Catch: org.json.JSONException -> Le5
            r14 = 1
        L9d:
            boolean r4 = r12.isNull(r3)     // Catch: org.json.JSONException -> Le5
            if (r4 != 0) goto Lc5
            boolean r4 = r12.isNull(r1)     // Catch: org.json.JSONException -> Le5
            if (r4 != 0) goto Lc5
            boolean r4 = r12.isNull(r0)     // Catch: org.json.JSONException -> Le5
            if (r4 != 0) goto Lc5
            int r4 = r12.getInt(r3)     // Catch: org.json.JSONException -> Le5
            r13.a(r3, r4)     // Catch: org.json.JSONException -> Le5
            int r3 = r12.getInt(r1)     // Catch: org.json.JSONException -> Le5
            r13.a(r1, r3)     // Catch: org.json.JSONException -> Le5
            int r1 = r12.getInt(r0)     // Catch: org.json.JSONException -> Le5
            r13.a(r0, r1)     // Catch: org.json.JSONException -> Le5
            r14 = 1
        Lc5:
            boolean r0 = r12.isNull(r2)     // Catch: org.json.JSONException -> Le5
            if (r0 != 0) goto Ld3
            boolean r0 = r12.getBoolean(r2)     // Catch: org.json.JSONException -> Le5
            r13.a(r2, r0)     // Catch: org.json.JSONException -> Le5
            goto Ld5
        Ld3:
            r16 = r14
        Ld5:
            if (r16 == 0) goto Ldd
            r1 = r17
            r1.a(r13)     // Catch: org.json.JSONException -> Le3
            goto Ldf
        Ldd:
            r1 = r17
        Ldf:
            r13.a()     // Catch: org.json.JSONException -> Le3
            goto Leb
        Le3:
            r0 = move-exception
            goto Le8
        Le5:
            r0 = move-exception
            r1 = r17
        Le8:
            r0.printStackTrace()
        Leb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.h.c(java.lang.String):void");
    }

    public void a(TEBundle tEBundle) {
        if (tEBundle == null) {
            AVLog.h("LiveStream", "updateSdkParams with a null TEBundle");
            return;
        }
        boolean a2 = this.h.a(tEBundle);
        AVLog.b(5, "LiveStream", "updateSdkParams-Bundle" + tEBundle.toString(), null);
        a(this.h.t(), this.h.u(), this.h.ae());
        if (!a2 || this.l.get() == 7) {
            return;
        }
        this.f789g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.-$$Lambda$h$ADTrK6IZ-0HKEUdGrvecSUuD9hg
            @Override // java.lang.Runnable
            public final void run() {
                h.this.aE();
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(final int i, final int i2, final int i3) {
        AVLog.f("LiveStream", "Encode Params changed(changeAdaptedResolution): Change to:(" + i + "," + i2 + "," + i3 + ")");
        Handler handler = this.f789g;
        Runnable runnable = new Runnable() { // from class: com.ss.avframework.livestreamv2.h.27
            @Override // java.lang.Runnable
            public void run() {
                com.ss.avframework.livestreamv2.a.e eVar = h.this.j;
                int i4 = i3;
                i iVar = h.this.h;
                if (iVar != null) {
                    int v = iVar.v();
                    if (i4 < 1) {
                        i4 = iVar.ae();
                    }
                    if (eVar != null) {
                        int[] iArr = {0, 0};
                        if ((v & 1) != 0) {
                            iArr[0] = i;
                            iArr[1] = i2;
                        }
                        if (com.ss.avframework.utils.e.a(h.this.h.F(), h.this.h.G(), i, i2, iArr) && iArr[0] > 1 && iArr[1] > 1) {
                            eVar.a(iArr[0], iArr[1], i4, iVar.aS());
                        } else {
                            eVar.a(i, i2, i4, iVar.aS());
                        }
                    }
                }
            }
        };
        if (handler != null) {
            if (handler.getLooper().getThread() == Thread.currentThread()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(int i, int i2) {
        a(i, i2, 0);
    }

    public long V() {
        return this.bo;
    }

    public int W() {
        com.ss.avframework.livestreamv2.j.a aVar = this.o;
        if (aVar != null) {
            return aVar.a();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aE() {
        aG();
        aF();
        if (this.h.A().ay) {
            a(this.bh, this.bg);
        }
    }

    private void aF() {
        TEBundle tEBundle;
        MediaEncodeStream mediaEncodeStream = this.i;
        if (mediaEncodeStream == null || (tEBundle = this.ac) == null) {
            return;
        }
        tEBundle.a("video_type", am());
        this.ac.a("video_enable_accelera", this.h.ax());
        this.ac.a("video_width", this.h.V());
        this.ac.a("video_height", this.h.W());
        this.ac.a("video_min_bitrate", this.h.Z());
        this.ac.a("video_max_bitrate", this.h.Y());
        this.ac.a("video_fps", this.h.ae());
        mediaEncodeStream.a(this.ac);
    }

    private void aG() {
        TEBundle tEBundle;
        Transport transport = this.F;
        if (transport == null || (tEBundle = this.ad) == null) {
            return;
        }
        tEBundle.a("rtmp_init_video_bitrate", this.h.X());
        this.ad.a("rtmp_max_video_bitrate", this.h.Y());
        this.ad.a("rtmp_min_video_bitrate", this.h.Z());
        this.ad.a("video_width", this.h.V());
        this.ad.a("video_height", this.h.W());
        this.ad.a("video_fps", this.h.ae());
        this.ad.a("transport_enable_new_update_send_cache_config", this.h.A().as);
        this.ad.a("video_enable_accelera", this.h.ax());
        if (this.h.aX()) {
            h(this.h.aM().getA());
        }
        transport.a(this.ad);
    }

    private void b(boolean z, com.ss.avframework.livestreamv2.e.a aVar) {
        com.ss.avframework.livestreamv2.e.a aVar2 = (com.ss.avframework.livestreamv2.e.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.avframework.livestreamv2.e.a.class, "com.byted.broadcast.lite");
        if (this.h.bQ()) {
            com.ss.avframework.utils.h.a(this.f789g, new Runnable(this, aVar2) { // from class: com.ss.avframework.livestreamv2.h.28
                final /* synthetic */ com.ss.avframework.livestreamv2.e.a a;
                final /* synthetic */ h b;

                {
                    com.ss.avframework.livestreamv2.e.a aVar3 = (com.ss.avframework.livestreamv2.e.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.ss.avframework.livestreamv2.e.a.class, "com.byted.broadcast.lite");
                    this.b = this;
                    this.a = aVar3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.ss.avframework.livestreamv2.e.a aVar3;
                    VideoTrack c2;
                    if (this.b.i == null || (aVar3 = this.a) == null || (c2 = aVar3.c()) == null) {
                        return;
                    }
                    this.b.i.b(c2);
                }
            });
        }
    }

    public void a(boolean z, com.ss.avframework.livestreamv2.e.a aVar) {
        com.ss.avframework.livestreamv2.e.a aVar2 = (com.ss.avframework.livestreamv2.e.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.avframework.livestreamv2.e.a.class, "com.byted.broadcast.lite");
        if (this.h.bQ()) {
            com.ss.avframework.utils.h.a(this.f789g, new Runnable(this, aVar2, z) { // from class: com.ss.avframework.livestreamv2.h.29
                final /* synthetic */ com.ss.avframework.livestreamv2.e.a a;
                final /* synthetic */ boolean b;
                final /* synthetic */ h c;

                {
                    com.ss.avframework.livestreamv2.e.a aVar3 = (com.ss.avframework.livestreamv2.e.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.ss.avframework.livestreamv2.e.a.class, "com.byted.broadcast.lite");
                    this.c = this;
                    this.a = aVar3;
                    this.b = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    VideoTrack c2;
                    h.a(this.c, this.a);
                    this.c.bh = this.b;
                    if (this.b) {
                        if (this.c.bg == null) {
                            return;
                        }
                        if (this.c.C != null && !this.c.C.c(this.a.b())) {
                            this.c.C.a(this.a.b());
                        }
                        if (this.c.i != null && this.c.C != null) {
                            this.c.i.b(this.c.C);
                            if (!this.c.i.c(this.a.c())) {
                                this.c.i.a(this.a.c());
                                this.c.i.a(this.a.c().b());
                            }
                        }
                        if (this.c.m == null || this.c.C == null) {
                            return;
                        }
                        this.c.C.b(this.c.m);
                        if (this.a.c().c(this.c.m)) {
                            return;
                        }
                        this.a.c().a(this.c.m);
                        return;
                    }
                    if (this.c.C != null && this.a != null) {
                        this.c.C.b(this.a.b());
                    }
                    if (this.c.i != null && this.c.C != null) {
                        if (this.a != null) {
                            this.c.i.b(this.a.c());
                        }
                        if (!this.c.i.c(this.c.C)) {
                            this.c.i.a(this.c.C);
                            this.c.i.a(this.c.C.b());
                        }
                    }
                    if (this.c.m == null || this.c.C == null) {
                        return;
                    }
                    com.ss.avframework.livestreamv2.e.a aVar3 = this.a;
                    if (aVar3 != null && (c2 = aVar3.c()) != null) {
                        c2.b(this.c.m);
                    }
                    if (this.c.C.c(this.c.m)) {
                        return;
                    }
                    this.c.C.a(this.c.m);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, int i2, int i3) {
        e.InterfaceC0033e interfaceC0033e = this.L;
        if (interfaceC0033e != null) {
            try {
                interfaceC0033e.a(i, i2, i3);
            } catch (Throwable unused) {
                AVLog.a(4, "LiveStream", "reportLiveCoreInfo:", null, "LiveStream.reportLiveCoreInfo", 10000);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, Exception exc) {
        e.d dVar = this.K;
        if (dVar != null) {
            try {
                dVar.a(i, i2, exc);
            } catch (Throwable unused) {
                AVLog.a(4, "LiveStream", "reportLiveCoreError:", null, "LiveStream.reportLiveCoreError", 10000);
            }
        }
    }

    public void X() {
        Handler handler;
        if (SystemClock.elapsedRealtime() - bm >= 300000 && (handler = this.v) != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.h.30
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        InetAddress byName = InetAddress.getByName("whoami.akamai.net");
                        if (byName != null) {
                            h.this.n = byName.getHostAddress();
                            long unused = h.bm = SystemClock.elapsedRealtime();
                            AVLog.f("LiveStream", "update dns server ip:" + h.this.n);
                        }
                    } catch (UnknownHostException unused2) {
                    }
                }
            });
        }
    }

    public JSONObject Y() {
        return this.aP;
    }

    public String Z() {
        X();
        return this.n;
    }

    public boolean b(j jVar) {
        VideoTrack videoTrack = this.C;
        if (videoTrack == null) {
            return false;
        }
        videoTrack.a(jVar);
        return true;
    }

    public com.ss.avframework.livestreamv2.j.b aa() {
        return this.y;
    }
}
