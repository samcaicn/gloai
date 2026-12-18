package com.ss.avframework.livestreamv2.c_.b_.e_;

import android.content.Context;
import android.opengl.EGLContext;
import android.os.Handler;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.BuildConfig;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.bytertc.engine.e_;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.annotations.SchedulerSupport;

/* compiled from: Config.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private boolean E;
    private Handler a;
    private Context b;
    private EGLContext c;
    private boolean r;
    private int t;
    private f x;

    /* renamed from: d, reason: collision with root package name */
    private String f585d = "{}";

    /* renamed from: e, reason: collision with root package name */
    private String f586e = "";

    /* renamed from: f, reason: collision with root package name */
    private String f587f = "";

    /* renamed from: g, reason: collision with root package name */
    private String f588g = "";
    private String h = "";
    private String i = "";
    private String j = "";
    private h k = h.VIDEO;
    private d l = d.GUEST;
    private m m = m.SURFACE_VIEW;
    private l n = l.b;
    private e o = e.NORMAL;
    private boolean p = false;
    private boolean q = true;
    private boolean s = true;
    private int u = 1000;
    private boolean v = false;
    private int w = 5;
    private g y = g.NONE;
    private c z = c.CHANNEL_PROFILE_LIVE_BROADCASTING;
    private boolean A = true;
    private int B = 0;
    private boolean C = true;
    private e.d D = e.d.ENV_PRODUCT;
    private boolean F = true;
    private String G = "";

    @Deprecated
    private int H = 0;

    @Deprecated
    private boolean I = false;

    public a a(Handler handler) {
        this.a = handler;
        return this;
    }

    public Handler a() {
        return this.a;
    }

    public Context getContext() {
        return this.b;
    }

    public a a(Context context) {
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        return this;
    }

    public a a(EGLContext eGLContext) {
        this.c = eGLContext;
        return this;
    }

    public EGLContext b() {
        return this.c;
    }

    public a a(String str) {
        this.h = str;
        return this;
    }

    public String c() {
        return this.h;
    }

    public a b(String str) {
        this.i = str;
        return this;
    }

    public String d() {
        return this.i;
    }

    public a c(String str) {
        this.j = str;
        return this;
    }

    public String e() {
        return this.j;
    }

    public d f() {
        return this.l;
    }

    public a a(d dVar) {
        this.l = dVar;
        return this;
    }

    public h getType() {
        return this.k;
    }

    public a a(h hVar) {
        this.k = hVar;
        return this;
    }

    public e g() {
        return this.o;
    }

    public a a(e eVar) {
        this.o = eVar;
        return this;
    }

    public l h() {
        return this.n;
    }

    public a a(l lVar) {
        this.n = new l(a(lVar.a(), this.s ? 16 : 2), a(lVar.b(), this.s ? 16 : 2), lVar.j, lVar.k);
        return this;
    }

    public static int a(int i2, int i3) {
        return (((i2 + i3) - 1) / i3) * i3;
    }

    public a a(m mVar) {
        this.m = mVar;
        return this;
    }

    public m i() {
        return this.m;
    }

    public String j() {
        return this.f587f;
    }

    public a d(String str) {
        this.f587f = str;
        return this;
    }

    public String k() {
        return this.f586e;
    }

    public a e(String str) {
        this.f586e = str;
        return this;
    }

    public a f(String str) {
        this.f588g = str;
        return this;
    }

    public String l() {
        return this.f588g;
    }

    public int m() {
        return this.t;
    }

    public a a(int i2) {
        this.t = i2;
        return this;
    }

    public boolean n() {
        return this.q;
    }

    public a b(int i2) {
        this.u = i2;
        return this;
    }

    public boolean o() {
        return this.v;
    }

    public a a(boolean z) {
        this.v = z;
        return this;
    }

    public int p() {
        return this.w;
    }

    public a c(int i2) {
        this.w = i2;
        return this;
    }

    public g q() {
        return this.y;
    }

    public a a(g gVar) {
        this.y = gVar;
        return this;
    }

    public f r() {
        if (this.x == null) {
            this.x = new f();
        }
        return this.x;
    }

    public a b(boolean z) {
        this.r = z;
        return this;
    }

    public boolean s() {
        return this.E;
    }

    public a c(boolean z) {
        this.s = z;
        return this;
    }

    public boolean t() {
        return this.s;
    }

    public String u() {
        return this.f585d;
    }

    public a g(String str) {
        this.f585d = str;
        return this;
    }

    public a d(boolean z) {
        this.A = z;
        return this;
    }

    public boolean v() {
        return this.A;
    }

    public boolean w() {
        return this.C;
    }

    public e.d x() {
        return this.D;
    }

    public void a(e.d dVar) {
        this.D = dVar;
    }

    public boolean y() {
        return this.F;
    }

    public String z() {
        return this.G;
    }

    /* compiled from: Config.java */
    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum i {
        UNKNOWN(0),
        AGORA(1),
        ZEGO(2),
        BYTE(4);


        /* renamed from: e, reason: collision with root package name */
        private int f608e;

        public static i valueOf(String str) {
            return (i) ZeusTransformUtils.preCheckCast(Enum.valueOf(i.class, str), i.class, "com.byted.broadcast.lite");
        }

        i(int i) {
            this.f608e = i;
        }

        public int a() {
            return this.f608e;
        }

        public String b() {
            int i = AnonymousClass1.a[ordinal()];
            return i != 1 ? i != 2 ? i != 3 ? "unknown" : "byte" : "zego" : "agora";
        }
    }

    /* compiled from: Config.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum d {
        ANCHOR,
        GUEST;

        public static d valueOf(String str) {
            return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: Config.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum h {
        AUDIO,
        VIDEO;

        public static h valueOf(String str) {
            return (h) ZeusTransformUtils.preCheckCast(Enum.valueOf(h.class, str), h.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: Config.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum e {
        PK(0, "pk"),
        NORMAL(1, BuildConfig.FLAVOR),
        FM(2, "fm"),
        VIDEO_TALK(3, "video_talk"),
        VIDEO_TALK_CAMERA(4, "video_talk_camera"),
        MULTI_ANCHOR(5, "multi_anchor"),
        SHARE_VIDEO(6, "share_video"),
        SHARE_VIDEO_PRI(7, "share_video_pri"),
        KTV(8, "ktv"),
        KTV_CAMERA(9, "ktv_camera"),
        KTV_PRI(10, "ktv_pri"),
        EQUAL_TALK_ROOM(11, "equal_talk_room"),
        MVP(12, "mvp"),
        GAME_AUDIO(13, "game_audio"),
        PK_CROSS(14, "pk_cross");

        private int p;
        private String q;

        public static e valueOf(String str) {
            return (e) ZeusTransformUtils.preCheckCast(Enum.valueOf(e.class, str), e.class, "com.byted.broadcast.lite");
        }

        e(int i, String str) {
            this.p = i;
            this.q = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.q;
        }
    }

    /* compiled from: Config.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum j {
        H264,
        BYTEVC1;

        public static j valueOf(String str) {
            return (j) ZeusTransformUtils.preCheckCast(Enum.valueOf(j.class, str), j.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: Config.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum k {
        BASELINE,
        MAIN,
        HIGH;

        public static k valueOf(String str) {
            return (k) ZeusTransformUtils.preCheckCast(Enum.valueOf(k.class, str), k.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: Config.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum b {
        SAMPLE_RATE_16K,
        SAMPLE_RATE_32K,
        SAMPLE_RATE_44K,
        SAMPLE_RATE_48K;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: Config.java */
    /* renamed from: com.ss.avframework.livestreamv2.c_.b_.e_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum EnumC0030a {
        LC,
        HE;

        public static EnumC0030a valueOf(String str) {
            return (EnumC0030a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0030a.class, str), EnumC0030a.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: Config.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum m {
        SURFACE_VIEW,
        TEXTURE_VIEW;

        public static m valueOf(String str) {
            return (m) ZeusTransformUtils.preCheckCast(Enum.valueOf(m.class, str), m.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: Config.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum g {
        NONE(0, SchedulerSupport.NONE),
        SERVER_MIX(1, "server"),
        CLIENT_MIX(2, "client"),
        RTC_CLIENT_MIX(3, "rtc_client");


        /* renamed from: e, reason: collision with root package name */
        private int f604e;

        /* renamed from: f, reason: collision with root package name */
        private String f605f;

        public static g valueOf(String str) {
            return (g) ZeusTransformUtils.preCheckCast(Enum.valueOf(g.class, str), g.class, "com.byted.broadcast.lite");
        }

        g(int i, String str) {
            this.f604e = i;
            this.f605f = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f605f;
        }
    }

    /* compiled from: Config.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum c {
        CHANNEL_PROFILE_COMMUNICATION(0),
        CHANNEL_PROFILE_LIVE_BROADCASTING(1),
        CHANNEL_PROFILE_GAME(2),
        CHANNEL_PROFILE_CLOUD_GAME(3);


        /* renamed from: e, reason: collision with root package name */
        private int f593e;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
        }

        c(int i) {
            this.f593e = i;
        }
    }

    /* compiled from: Config.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class l {
        public static final l a = new l(16, 16, 15, 50);
        public static final l b = new l(180, MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA, 15, MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
        public static final l c = new l(MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME, 15, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUXER_STALL);

        /* renamed from: d, reason: collision with root package name */
        public static final l f610d = new l(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUXER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK, 15, 800);

        /* renamed from: e, reason: collision with root package name */
        public static final l f611e = new l(480, 864, 15, 1200);

        /* renamed from: f, reason: collision with root package name */
        private final int f612f;

        /* renamed from: g, reason: collision with root package name */
        private final int f613g;
        private final int h;
        private final int i;
        private final int j;
        private final int k;

        public l(int i, int i2, int i3, int i4) {
            this.f612f = i;
            this.f613g = i2;
            this.h = i;
            this.i = i2;
            this.j = i3;
            this.k = i4;
        }

        public int a() {
            return this.f612f;
        }

        public int b() {
            return this.f613g;
        }

        public int c() {
            return this.h;
        }

        public int d() {
            return this.i;
        }

        public int e() {
            return this.j;
        }

        public int f() {
            return this.k;
        }
    }

    /* compiled from: Config.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class f {
        private int b;
        private int c;

        /* renamed from: d, reason: collision with root package name */
        private int f598d;

        /* renamed from: e, reason: collision with root package name */
        private int f599e;

        /* renamed from: f, reason: collision with root package name */
        private float f600f;

        /* renamed from: g, reason: collision with root package name */
        private j f601g;
        private k h;
        private int i;
        private b j;
        private int k;
        private int l;
        private EnumC0030a m;
        private String n;
        private String o;
        private long p;
        private String q;

        public f() {
            a(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUXER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK);
            this.f598d = 800;
            this.f599e = 15;
            this.f600f = 2.0f;
            this.f601g = j.H264;
            this.h = k.HIGH;
            this.i = 0;
            this.j = b.SAMPLE_RATE_44K;
            this.k = 2;
            this.l = MainDexIgnore.IGNORE_METHODS_STATIC;
            this.m = EnumC0030a.LC;
            this.n = "";
            this.o = "";
        }

        public int a() {
            return this.b;
        }

        public int b() {
            return this.c;
        }

        public f a(int i, int i2) {
            this.b = a.a(i, a.this.s ? 16 : 2);
            this.c = a.a(i2, a.this.s ? 16 : 2);
            return this;
        }

        public int c() {
            return this.f598d;
        }

        public f a(int i) {
            if (i < 100) {
                i = 100;
            } else if (i > 5000) {
                i = 5000;
            }
            this.f598d = i;
            return this;
        }

        public int d() {
            return this.f599e;
        }

        public f b(int i) {
            if (i < 5) {
                i = 5;
            } else if (i > 50) {
                i = 50;
            }
            this.f599e = i;
            return this;
        }

        public float e() {
            return this.f600f;
        }

        public f a(float f2) {
            if (f2 < 1.0f) {
                f2 = 1.0f;
            } else if (f2 > 10.0f) {
                f2 = 10.0f;
            }
            this.f600f = f2;
            return this;
        }

        public j f() {
            return this.f601g;
        }

        public f a(j jVar) {
            this.f601g = jVar;
            return this;
        }

        public k g() {
            if (this.f601g == j.BYTEVC1) {
                this.h = k.MAIN;
            }
            return this.h;
        }

        public f a(k kVar) {
            this.h = kVar;
            return this;
        }

        public f c(int i) {
            this.i = i;
            return this;
        }

        public int h() {
            return this.i;
        }

        public String i() {
            return "#" + String.format("%6s", Integer.toHexString(this.i).toUpperCase()).replaceAll(" ", "0");
        }

        public int j() {
            int i = AnonymousClass1.b[this.j.ordinal()];
            if (i == 1) {
                return 16000;
            }
            if (i != 2) {
                return i != 3 ? 44100 : 48000;
            }
            return 32000;
        }

        public f d(int i) {
            int[] iArr = {16000, 32000, 44100, 48000};
            b[] bVarArr = {b.SAMPLE_RATE_16K, b.SAMPLE_RATE_32K, b.SAMPLE_RATE_44K, b.SAMPLE_RATE_48K};
            for (int i2 = 0; i2 < 4; i2++) {
                if (i <= iArr[i2]) {
                    this.j = bVarArr[i2];
                    return this;
                }
            }
            this.j = b.SAMPLE_RATE_44K;
            return this;
        }

        public int k() {
            return this.k;
        }

        public f e(int i) {
            if (i != 1 && i != 2) {
                i = 2;
            }
            this.k = i;
            return this;
        }

        public int l() {
            return this.l;
        }

        public f f(int i) {
            if (i < 32) {
                i = 32;
            } else if (i > 256) {
                i = 256;
            }
            this.l = i;
            return this;
        }

        public EnumC0030a m() {
            return this.m;
        }

        public f a(EnumC0030a enumC0030a) {
            this.m = enumC0030a;
            return this;
        }

        public String n() {
            String str = this.n;
            if (!TextUtils.isEmpty(str)) {
                long j = this.p;
                if (j != 0) {
                    str = com.ss.avframework.livestreamv2.k_.d.a(str, "pri", String.valueOf(j));
                }
            }
            return (TextUtils.isEmpty(str) || TextUtils.isEmpty(q())) ? str : com.ss.avframework.livestreamv2.k_.d.a(str, "_session_id", q());
        }

        public f a(String str) {
            this.n = str;
            this.o = c(str);
            return this;
        }

        public String o() {
            return this.o;
        }

        public void p() {
            this.p = System.currentTimeMillis();
        }

        public void b(String str) {
            this.q = str;
        }

        public String q() {
            if (TextUtils.isEmpty(this.q)) {
                return "";
            }
            return this.q + "." + this.p;
        }

        private String c(String str) {
            try {
                String a = com.ss.avframework.livestreamv2.k_.d.a(str);
                int lastIndexOf = a.lastIndexOf(47) + 1;
                int indexOf = a.indexOf(63, lastIndexOf);
                if (indexOf < 0) {
                    indexOf = a.length();
                }
                return a.substring(lastIndexOf, indexOf);
            } catch (Exception unused) {
                return "";
            }
        }
    }

    /* compiled from: Config.java */
    /* renamed from: com.ss.avframework.livestreamv2.c_.b_.e_.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[b.values().length];
            b = iArr;
            try {
                iArr[b.SAMPLE_RATE_16K.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[b.SAMPLE_RATE_32K.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[b.SAMPLE_RATE_48K.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[b.SAMPLE_RATE_44K.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[i.values().length];
            a = iArr2;
            try {
                iArr2[i.AGORA.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[i.ZEGO.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[i.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Deprecated
    public int A() {
        return this.H;
    }

    @Deprecated
    public a d(int i2) {
        this.H = i2;
        return this;
    }

    @Deprecated
    public a e(boolean z) {
        this.I = z;
        return this;
    }
}
