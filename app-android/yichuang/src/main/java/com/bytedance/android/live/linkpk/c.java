package com.bytedance.android.live.linkpk;

import android.text.TextUtils;
import androidx.collection.LongSparseArray;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.g_.a_.u;
import com.bytedance.android.livesdk.chatroom.model.interact.PkCancelDialogInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.RefreshConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.BattleOperationalPlay;
import com.bytedance.android.livesdkapi.depend.model.live.BattlePrecisionMatcher;
import com.bytedance.android.livesdkapi.depend.model.live.BattleScorePair;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.BattleStarActivityGradeChange;
import com.bytedance.android.livesdkapi.depend.model.live.BattleTitleConfig;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.android.livesdkapi.depend.model.live.TeamTask;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: LinkCrossRoomDataHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends com.bytedance.ies.sdk.widgets.a implements com.bytedance.android.live.linkpk.a {

    /* renamed from: a, reason: collision with root package name */
    public static final c f4366a = new c();
    private static LongSparseArray<c> bs = new LongSparseArray<>(2);
    private static long bt;
    public int K;
    public String L;
    public long M;
    public long P;
    public long Q;
    public boolean R;
    public boolean S;
    public long T;
    public long U;
    public boolean V;
    public long W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean aA;
    public BattlePrecisionMatcher aQ;
    public String aR;
    public Map<String, BattleStarActivityGradeChange> aa;
    public String ab;
    public u ae;
    public int af;
    public Room am;
    public Room an;
    public Room aq;
    public long au;
    public User av;
    public String aw;
    public SeiAppData ax;
    public boolean ay;
    public List<String> ba;
    public String bb;
    private String bv;
    private Map<Integer, String> bw;

    /* renamed from: c, reason: collision with root package name */
    public long f4368c;
    public long d;
    public String e;
    public long f;
    public long g;
    public String h;
    public int j;
    public int k;
    public long m;
    public int n;
    public String o;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4367b = false;
    public boolean i = false;
    public String l = "";
    public long p = 0;
    public int q = 0;
    public Map<String, BattleUserInfo> r = new HashMap();
    public BattleOperationalPlay s = new BattleOperationalPlay();
    public BattleTitleConfig t = new BattleTitleConfig();
    public BattleTitleConfig u = new BattleTitleConfig();
    public long v = 180;
    public long w = 0;
    public boolean x = false;
    public boolean y = false;
    public boolean z = false;
    public TeamTask A = null;
    public String B = "";
    public long C = 0;
    public long D = 0;
    public long E = 120;
    public long F = 90;
    public float G = 0.0f;
    public boolean H = false;
    public boolean I = false;
    public boolean J = false;
    public int N = 0;
    public int O = 0;
    public Map<String, Long> ac = new HashMap();
    public List<String> ad = new ArrayList();
    public boolean ag = false;
    public boolean ah = false;
    public boolean ai = false;
    public boolean aj = false;
    public List<String> ak = new ArrayList();
    public boolean al = false;
    public k ao = new k();
    public boolean ap = false;
    public m ar = new m();
    public m as = new m();
    public boolean at = false;
    public String az = "normal";
    public boolean aB = false;
    public int aC = 1;
    public String aD = "";
    public String aE = "";
    private int bu = 0;
    public boolean aF = false;
    public boolean aG = false;
    public int aH = 1;
    public int aI = 0;
    public boolean aJ = false;
    public boolean aK = false;
    public boolean aL = false;
    public boolean aM = false;
    public boolean aN = false;
    public String aO = "";
    public List<BattlePrecisionMatcher> aP = new ArrayList();
    public long aS = 0;
    public long aT = 0;
    public long aU = 0;
    public long aV = 0;
    public long aW = 0;
    public boolean aX = false;
    public long aY = 0;
    public String aZ = "";
    public long bc = 0;
    public boolean bd = false;
    public boolean be = false;
    public boolean bf = false;
    public boolean bg = false;
    public boolean bh = false;
    public boolean bi = false;
    public boolean bj = false;
    public boolean bk = false;
    public int bl = b.NORMAL_PK.ordinal();
    public boolean bm = false;
    public BattleSetting bn = new BattleSetting();
    public boolean bo = false;
    public d bp = d.HIDE;
    public i bq = new i();

    /* compiled from: LinkCrossRoomDataHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i {

        /* renamed from: a, reason: collision with root package name */
        public long f4393a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f4394b;

        /* renamed from: c, reason: collision with root package name */
        public int f4395c;
        public int d;
        public int e;
        public boolean f;
        public int g;
        public boolean h;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void a(com.bytedance.android.livesdk.message.linker.a aVar) {
    }

    public static c a(long j, ViewModelProvider viewModelProvider, LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        b(j);
        bt = j;
        c cVar = (c) ZeusTransformUtils.preCheckCast(viewModelProvider.get(c.class), c.class, "com.byted.broadcast.lite");
        cVar.br = lifecycleOwner2;
        bs.put(j, cVar);
        return cVar;
    }

    public static c h() {
        c cVar = (c) ZeusTransformUtils.preCheckCast(bs.get(bt), c.class, "com.byted.broadcast.lite");
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = f4366a;
        cVar2.g();
        return cVar2;
    }

    public static void b(long j) {
        if (((c) ZeusTransformUtils.preCheckCast(bs.get(j), c.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        bs.remove(j);
    }

    public void d(String str) {
        this.bv = str;
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (a2 != null) {
            a2.a("request_id", str);
        }
    }

    public void a(Map<Integer, String> map) {
        this.bw = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public String i() {
        return this.bv;
    }

    public Map<Integer, String> j() {
        return this.bw;
    }

    public com.bytedance.android.livesdk.u.c.b k() {
        int i2 = this.O;
        return new com.bytedance.android.livesdk.u.c.b().a(i2 == 0 ? "anchor" : i2 == 1 ? "random_connection" : "").a(this.f4368c).b(this.aD).c(this.aE).d(this.bv).e(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b()).a(this.aC).b(this.ai ? 1 : 0).b((this.aW - this.aV) / 1000);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        r1 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x003a, code lost:
    
        if (r6.N == 1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002f, code lost:
    
        if (r0 == com.bytedance.android.live.linkpk.c.f.f) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.android.livesdk.log.model.h l() {
        /*
            r6 = this;
            int r0 = r6.j
            java.lang.String r1 = "random_pk"
            r2 = 1
            java.lang.String r3 = "anchor"
            if (r0 <= 0) goto L32
            com.bytedance.android.live.linkpk.c$f r0 = com.bytedance.android.live.linkpk.c.f.PK
            java.lang.String r4 = "data_pk_state"
            java.lang.Object r0 = r6.b(r4, r0)
            java.lang.Class<com.bytedance.android.live.linkpk.c$f> r4 = com.bytedance.android.live.linkpk.c.f.class
            java.lang.String r5 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r5)
            com.bytedance.android.live.linkpk.c$f r0 = (com.bytedance.android.live.linkpk.c.f) r0
            int r4 = r6.N
            if (r4 != 0) goto L22
            java.lang.String r1 = "manual_pk"
            goto L2d
        L22:
            if (r4 != r2) goto L25
            goto L2d
        L25:
            r1 = 3
            if (r4 != r1) goto L2b
            java.lang.String r1 = "match_bell"
            goto L2d
        L2b:
            java.lang.String r1 = ""
        L2d:
            com.bytedance.android.live.linkpk.c$f r2 = com.bytedance.android.live.linkpk.c.f.FINISHED
            if (r0 != r2) goto L3e
            goto L3d
        L32:
            boolean r0 = r6.R
            if (r0 == 0) goto L38
            java.lang.String r3 = "audience"
        L38:
            int r0 = r6.N
            if (r0 != r2) goto L3d
            goto L3e
        L3d:
            r1 = r3
        L3e:
            int r0 = r6.N
            r2 = 2
            if (r0 != r2) goto L50
            long r0 = r6.Q
            r2 = 1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L4e
            java.lang.String r1 = "non_connection_screen_match"
            goto L50
        L4e:
            java.lang.String r1 = "non_connection_screen"
        L50:
            com.bytedance.android.livesdk.log.model.h r0 = new com.bytedance.android.livesdk.log.model.h
            r0.<init>()
            long r2 = r6.f4368c
            com.bytedance.android.livesdk.log.model.h r0 = r0.a(r2)
            java.lang.String r2 = r6.e
            com.bytedance.android.livesdk.log.model.h r0 = r0.a(r2)
            int r2 = r6.j
            com.bytedance.android.livesdk.log.model.h r0 = r0.a(r2)
            com.bytedance.android.livesdk.log.model.h r0 = r0.b(r1)
            long r1 = r6.d
            com.bytedance.android.livesdk.log.model.h r0 = r0.b(r1)
            boolean r1 = r6.ah
            com.bytedance.android.livesdk.log.model.h r0 = r0.c(r1)
            java.lang.String r1 = r6.l
            com.bytedance.android.livesdk.log.model.h r0 = r0.c(r1)
            java.lang.String r1 = r6.az
            com.bytedance.android.livesdk.log.model.h r0 = r0.d(r1)
            java.lang.String r1 = r6.bv
            com.bytedance.android.livesdk.log.model.h r0 = r0.e(r1)
            com.bytedance.android.live.linkpk.c$i r1 = r6.bq
            if (r1 == 0) goto L90
            int r1 = r1.f4395c
            goto L91
        L90:
            r1 = 0
        L91:
            com.bytedance.android.livesdk.log.model.h r0 = r0.b(r1)
            boolean r1 = r6.S
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.bytedance.android.livesdk.log.model.h r0 = r0.a(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.linkpk.c.l():com.bytedance.android.livesdk.log.model.h");
    }

    @Override // com.bytedance.android.live.linkpk.a
    public String a() {
        return this.o;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void a(String str) {
        this.o = str;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public String b() {
        return this.o;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void b(String str) {
        this.o = str;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public int c() {
        return this.n;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void a(int i2) {
        this.n = i2;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void b(int i2) {
        this.K = i2;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public String d() {
        return this.L;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void c(String str) {
        this.L = str;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public long e() {
        return this.f4368c;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void a(long j) {
        this.f4368c = j;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public int f() {
        return this.bu;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void c(int i2) {
        this.bu = i2;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void g() {
        this.bo = false;
        this.bl = b.NORMAL_PK.ordinal();
        this.aa = null;
        this.ab = "";
        this.be = false;
        this.bf = false;
        this.bh = false;
        this.bi = false;
        this.bk = false;
        this.bj = false;
        this.ae = null;
        this.af = 0;
        this.aq = null;
        this.Y = false;
        this.X = false;
        this.V = false;
        this.R = false;
        this.S = false;
        this.f4368c = 0L;
        this.d = 0L;
        this.ag = false;
        this.h = null;
        this.e = "";
        this.i = false;
        this.f4367b = false;
        this.j = 0;
        this.k = 0;
        this.l = "";
        this.ak.clear();
        this.m = 0L;
        this.o = null;
        this.K = 0;
        this.L = "";
        this.M = 0L;
        this.bq = new i();
        this.ax = null;
        this.am = null;
        this.an = null;
        this.av = null;
        this.at = false;
        this.au = 0L;
        this.al = false;
        this.bv = "";
        this.az = "normal";
        this.aA = false;
        this.aC = 1;
        this.aD = "";
        this.aE = "";
        this.p = 0L;
        this.aF = false;
        this.aG = false;
        this.aH = 1;
        this.aI = 0;
        this.q = 0;
        Map<String, BattleUserInfo> map = this.r;
        if (map != null) {
            map.clear();
        }
        this.s = null;
        this.t = null;
        this.u = null;
        this.x = false;
        this.y = false;
        this.z = false;
        Map<String, Long> map2 = this.ac;
        if (map2 != null) {
            map2.clear();
        }
        this.ad.clear();
        this.A = null;
        this.B = "";
        this.C = 0L;
        this.D = 0L;
        this.E = 120L;
        this.F = 90L;
        this.G = 0.0f;
        this.H = false;
        this.I = false;
        this.J = false;
        this.bc = 0L;
        this.bb = "";
        this.ap = false;
        Map<String, Long> map3 = this.ac;
        if (map3 != null) {
            map3.clear();
        }
        this.bu = 0;
        this.bd = false;
        this.aJ = false;
        this.aK = false;
        this.aL = false;
        this.aM = false;
        this.aN = false;
        this.aO = "";
        this.aR = null;
        this.aS = 0L;
        this.aT = 0L;
        this.aP.clear();
        this.aQ = null;
        this.aV = 0L;
        this.aW = 0L;
        this.bn = new BattleSetting();
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SHOW_LINK_CROSS_ROOM_RESET_STACKTRACE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.live.core.b_.a.a("ttlive_pk", "LinkCrossRoomDataHolder.reset", new IllegalStateException());
        }
    }

    public void m() {
        this.aM = false;
        this.aO = "";
        this.aR = null;
        this.aS = 0L;
        this.aT = 0L;
        this.aP.clear();
        this.aQ = null;
    }

    /* compiled from: LinkCrossRoomDataHolder.java */
    /* renamed from: com.bytedance.android.live.linkpk.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum EnumC0109c {
        DISABLED,
        SELF_JOIN,
        SELF_JOIN_SUCCEED,
        TURN_ON_ENGINE,
        TURN_ON_ENGINE_SUCCEED,
        CONNECTION_SUCCEED,
        FINISH,
        FINISH_SUCCEED,
        TURN_OFF_ENGINE,
        TURN_OFF_ENGINE_SUCCEED,
        UNLOADED;

        public static EnumC0109c valueOf(String str) {
            return (EnumC0109c) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0109c.class, str), EnumC0109c.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LinkCrossRoomDataHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum f {
        DISABLED,
        PK,
        OPERATIONAL_PLAY,
        OPERATIONAL_PLAY_OVER,
        PENAL,
        FINISHED;

        public static f valueOf(String str) {
            return (f) ZeusTransformUtils.preCheckCast(Enum.valueOf(glide.class, str), glide.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LinkCrossRoomDataHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum e {
        UNFINISHED,
        LEFT_WON,
        RIGHT_WON,
        EVEN;

        public static e valueOf(String str) {
            return (e) ZeusTransformUtils.preCheckCast(Enum.valueOf(e.class, str), e.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LinkCrossRoomDataHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum g {
        DISABLED,
        READY,
        IN_PROCESS,
        ENDED;

        public static g valueOf(String str) {
            return (g) ZeusTransformUtils.preCheckCast(Enum.valueOf(g.class, str), g.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LinkCrossRoomDataHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum h {
        DISABLED,
        EGG_TIP,
        NOTICE,
        START,
        SUCCEED,
        FAILURE,
        WAITING,
        IN_ADDITION,
        FINISHED;

        public static h valueOf(String str) {
            return (h) ZeusTransformUtils.preCheckCast(Enum.valueOf(h.class, str), h.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LinkCrossRoomDataHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum b {
        NORMAL_PK,
        AGAIN_PK,
        PLAYBOE3ROUND_PK;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LinkCrossRoomDataHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        END_REASON_TIME_UP,
        END_REASON_CUT_SHORT,
        END_REASON_MODE_WIN,
        END_REASON_START_PK_GAME,
        END_REASON_IN_BATTLE_RESTART,
        END_REASON_MULTIPLE_MATCH3,
        END_REASON_TEAM_TASK_INSTANT_KILL;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LinkCrossRoomDataHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum d {
        SHOW,
        HIDE;

        public static d valueOf(String str) {
            return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, "com.byted.broadcast.lite");
        }
    }

    public c a(RoomLinkInfo roomLinkInfo, Room room) {
        if (roomLinkInfo == null) {
            return this;
        }
        if (roomLinkInfo.channelId > 0) {
            this.f4368c = roomLinkInfo.channelId;
            this.f4367b = true;
        }
        if (roomLinkInfo.battleScorePairList != null) {
            Iterator it = roomLinkInfo.battleScorePairList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BattleScorePair battleScorePair = (BattleScorePair) ZeusTransformUtils.preCheckCast(it.next(), BattleScorePair.class, "com.byted.broadcast.lite");
                if (!TextUtils.equals(room.getOwner().getId(), battleScorePair.userId)) {
                    this.e = battleScorePair.userId;
                    break;
                }
            }
        }
        a((BattleSetting) roomLinkInfo.battleSetting);
        if (roomLinkInfo.battleMode != null && roomLinkInfo.battleMode.stealTowerData != null) {
            this.bq.g = roomLinkInfo.battleMode.stealTowerData.mCount;
            this.bq.f4395c = roomLinkInfo.battleMode.stealTowerData.mDuration;
            this.bq.d = roomLinkInfo.battleMode.stealTowerData.mOpenScore;
            this.bq.e = roomLinkInfo.battleMode.stealTowerData.mTargetScore;
            this.bq.f4393a = roomLinkInfo.battleMode.stealTowerData.mStartTime;
            this.bq.h = roomLinkInfo.battleMode.stealTowerData.mIsFinished;
            this.bq.f = roomLinkInfo.battleMode.stealTowerData.mIsAttackerWon != 0;
            this.bq.f4394b = room.getOwner().getId() == roomLinkInfo.battleMode.stealTowerData.mAttackerId;
        }
        return this;
    }

    public c a(BattleSetting battleSetting) {
        if (battleSetting != null) {
            if (battleSetting.channelId > 0) {
                this.f4368c = battleSetting.channelId;
            }
            if (battleSetting.battleId > 0) {
                this.d = battleSetting.battleId;
            }
            if (battleSetting.duration > 0) {
                this.j = battleSetting.duration;
            }
            if (battleSetting.startTimeMs > 0) {
                this.m = battleSetting.startTimeMs;
            }
            if (!StringUtils.isEmpty(battleSetting.theme)) {
                this.l = battleSetting.theme;
            }
            this.N = (int) battleSetting.matchType;
            this.Q = (int) battleSetting.subType;
        }
        return this;
    }

    public void onCleared() {
        super.onCleared();
        com.bytedance.android.live.core.b_.a.c("DATA_CENTER", "DataCenter onCleared();");
    }
}
