package com.bytedance.android.livesdk.chatroom.detail;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.i;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowLogger;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.l;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.t;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.m;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: LiveRoomLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d implements i {
    private static boolean a;
    private long A;
    private long B;
    private long C;
    private long D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private String K;
    private boolean L;
    private String M;
    private RoomLinkInfo N;
    private long O;
    private long P;
    private String Q;
    private int R;
    private String S;
    private long T;
    private com.bytedance.ies.sdk.widgets.a U;
    private Disposable V;
    private boolean W;
    private Disposable X;
    private long Y;
    private boolean Z;
    private boolean aa;
    private String ab;
    private String ac;
    private String ad;
    private long ae;
    private String af;
    private long ag;
    private Room ah;
    private boolean ai;
    private HashMap<String, String> aj;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private final Runnable f;
    private final Runnable g;
    private final Handler h;
    private final WeakReference<Context> i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final Bundle n;
    private final Bundle o;
    private final Bundle p;
    private long q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private long x;
    private long y;
    private com.bytedance.android.livesdk.live.b.a z;

    public d(Context context, String str, String str2, String str3, String str4, String str5, Bundle bundle, Bundle bundle2, Bundle bundle3, String str6, String str7) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = false;
        this.c = true;
        this.d = true;
        this.e = true;
        this.f = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.detail.d.1
            @Override // java.lang.Runnable
            public void run() {
                long j;
                if (d.this.b) {
                    j = 60000 - (((SystemClock.elapsedRealtime() - d.this.x) - d.this.C) % 60000);
                    d.this.b = false;
                } else {
                    j = 60000;
                }
                d.this.h.postDelayed(this, j);
                if (d.this.c || j != 60000) {
                    d.this.c = false;
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("streaming_type", d.this.L ? "thirdparty" : "general");
                hashMap.put("growth_deepevent", String.valueOf(1));
                hashMap.putAll(d.this.aj);
                if (d.this.n != null && d.this.n.getLong("anchor_aid") != 0) {
                    hashMap.put("anchor_aid", String.valueOf(d.this.n.getLong("anchor_aid")));
                }
                if (d.this.n != null && d.this.n.getLong("xg_uid") != 0) {
                    hashMap.put("xg_uid", String.valueOf(d.this.n.getLong("xg_uid")));
                }
                com.bytedance.android.livesdk.log.h.a().a("watch_onemin", hashMap, new Object[]{p.class, new s().b("live_view").a("live_detail"), Room.class, j.a()});
            }
        };
        this.g = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.detail.d.2
            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                hashMap.put("backstage_type", "other");
                hashMap.put("duration", String.valueOf(60000L));
                com.bytedance.android.livesdk.log.h.a().a("livesdk_backstage_watch_onemin", hashMap, new Object[]{p.class, new s().b("live_view").a("live_detail"), Room.class, j.a()});
                d.this.h.postDelayed(this, 60000L);
            }
        };
        this.q = 0L;
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.x = -1L;
        this.y = -1L;
        this.z = null;
        this.A = -1L;
        this.B = -1L;
        this.C = 0L;
        this.E = "click";
        this.F = "other";
        this.G = "";
        this.Y = -1L;
        this.Z = false;
        this.aa = false;
        this.ac = "";
        this.ai = false;
        a = k.a();
        this.h = new Handler(Looper.getMainLooper());
        this.i = new WeakReference<>(context2);
        this.j = str;
        this.k = str2;
        this.l = str3;
        this.m = str4;
        this.n = bundle;
        this.H = str5;
        this.o = bundle2;
        this.p = bundle3;
        this.I = str6;
        this.J = str7;
        this.aj = a(bundle2);
    }

    private static HashMap<String, String> a(Bundle bundle) {
        HashMap<String, String> hashMap = new HashMap<>();
        String string = bundle.getString("search_id", "");
        String string2 = bundle.getString("extra_search_result_id", "");
        JsonObject jsonObject = new JsonObject();
        if (!TextUtils.isEmpty(string)) {
            jsonObject.addProperty("search_id", string);
        }
        if (!TextUtils.isEmpty(string2)) {
            jsonObject.addProperty("search_result_id", string2);
        }
        if (jsonObject.size() > 0) {
            hashMap.put("search_params", jsonObject.toString());
        }
        String string3 = bundle.getString("list_item_id", "");
        if (!TextUtils.isEmpty(string3)) {
            hashMap.put("list_item_id", string3);
        }
        return hashMap;
    }

    public void a(long j, String str, boolean z, String str2, RoomLinkInfo roomLinkInfo) {
        this.q = j;
        this.K = str;
        this.L = z;
        this.M = str2;
        this.N = roomLinkInfo;
        if (roomLinkInfo != null) {
            this.O = roomLinkInfo.channelId;
            if (roomLinkInfo.battleSetting != null && roomLinkInfo.battleSetting.duration != 0) {
                this.P = roomLinkInfo.battleSetting.battleId;
                this.Q = roomLinkInfo.battleSetting.theme;
                this.R = roomLinkInfo.battleSetting.duration;
            }
        }
        if (TextUtils.isEmpty(this.M) || !this.d) {
            return;
        }
        x();
    }

    public boolean d() {
        return this.aa;
    }

    public void a(String str) {
        this.S = str;
    }

    @Deprecated
    public void a(String str, String str2, String str3) {
        this.E = str;
        this.F = str2;
        this.G = str3;
    }

    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.U = aVar;
    }

    public void b(String str) {
        this.af = str;
    }

    public void a(long j) {
        this.ag = j;
    }

    public void a(boolean z) {
        this.ai = z;
    }

    public String e() {
        return this.E;
    }

    public void c(String str) {
        this.ab = str;
    }

    public void d(String str) {
        this.ad = str;
    }

    public String f() {
        return this.ad;
    }

    public void a(Room room) {
        if (room == null) {
            return;
        }
        room.setUserFrom(this.l);
        room.setRequestId(this.j);
        room.setLog_pb(this.k);
        room.setSourceType(this.S);
    }

    public String g() {
        return this.m;
    }

    public String h() {
        return this.H;
    }

    public String i() {
        return this.I;
    }

    public String j() {
        return this.J;
    }

    @Override // com.bytedance.android.live.room.i
    public long b() {
        return this.x;
    }

    public void k() {
        this.r = false;
        this.s = false;
        this.t = false;
        this.v = false;
        this.w = false;
        this.x = -1L;
        this.y = -1L;
        this.w = false;
        this.z = null;
        this.A = -1L;
        this.B = -1L;
        this.C = 0L;
        this.E = null;
        this.F = null;
        this.H = null;
        this.K = null;
        this.N = null;
        this.O = 0L;
        this.P = 0L;
        this.Q = null;
        this.R = 0;
        this.aa = false;
        this.Z = false;
        this.u = false;
        this.U = null;
        this.d = true;
        this.h.removeCallbacksAndMessages(null);
    }

    public void l() {
        this.x = SystemClock.elapsedRealtime();
        this.Y = SystemClock.elapsedRealtime();
        if (this.s) {
            this.B = this.x;
        }
        this.c = true;
        this.h.post(this.f);
        A();
        F();
        b(this.U);
    }

    public void m() {
        this.y = SystemClock.elapsedRealtime();
    }

    public void b(final com.bytedance.ies.sdk.widgets.a aVar) {
        this.X = com.bytedance.android.livesdk.utils.c.b.a(300L, 300L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() { // from class: com.bytedance.android.livesdk.chatroom.detail.d.3
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public void a(Long l) throws Exception {
                com.bytedance.ies.sdk.widgets.a aVar2 = aVar;
                if (aVar2 == null || aVar2.e("data_room") == null) {
                    return;
                }
                d.this.Y = SystemClock.elapsedRealtime();
                Map e = d.this.e(aVar);
                if (e == null) {
                    return;
                }
                e.put("duration", String.valueOf(300000));
                e.put("trigger", "heartbeat");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_video_over", e, new Object[]{new s().g(d.this.E), Room.class});
            }
        });
    }

    public void n() {
        this.s = true;
        if (this.x == -1) {
            return;
        }
        this.B = SystemClock.elapsedRealtime();
        this.h.removeCallbacks(this.f);
        this.h.postDelayed(this.g, 60000L);
        this.b = true;
        c(this.U);
    }

    public void o() {
        this.s = false;
        if (this.B == -1) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.B;
        this.C += elapsedRealtime;
        this.B = -1L;
        if (this.b) {
            this.h.removeCallbacks(this.g);
        }
        this.h.post(this.f);
        A();
        b(elapsedRealtime);
    }

    private void b(long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("backstage_type", "other");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_backstage_duration", hashMap, new Object[]{new s().b("live_view").a("live_detail"), new l(j), Room.class});
    }

    public void a(boolean z, int i, String str) {
        if (this.t) {
            return;
        }
        this.t = true;
        com.bytedance.android.livesdk.live.b.a aVar = this.z;
        String str2 = aVar == null ? "other" : aVar.a;
        long j = 0;
        if (z) {
            long j2 = this.A;
            if (j2 > 0) {
                j = j2;
            }
        }
        new m().a("error_code", Integer.valueOf(i)).a("error_desc", str).a("duration", Long.valueOf(j)).a("enter_room_type", str2).a(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(this.q)).a("hotsoon_live_audience_enter_room", !z ? 1 : 0);
    }

    @Override // com.bytedance.android.live.room.i
    public long c() {
        return (SystemClock.elapsedRealtime() - this.x) - this.C;
    }

    public void p() {
        Map<String, String> e;
        if (this.x == -1 || this.w || !this.Z || !this.aa) {
            return;
        }
        long elapsedRealtime = (SystemClock.elapsedRealtime() - this.x) - this.C;
        Bundle bundle = this.o;
        if (bundle != null) {
            bundle.getString("source");
        }
        HashMap hashMap = new HashMap();
        boolean z = this.Z;
        String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        hashMap.put("first_frame_succeed", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("enter_room_succeed", this.aa ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("streaming_type", this.L ? "thirdparty" : "general");
        Bundle bundle2 = this.o;
        int i = bundle2 != null ? bundle2.getInt("live.intent.extra.ENTER_LIVE_ORDER", -1) : -1;
        if (i != -1) {
            hashMap.put("order", String.valueOf(i));
        }
        if (!TextUtils.isEmpty(this.af)) {
            hashMap.put("previous_page", this.af);
        }
        hashMap.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.putAll(this.aj);
        Bundle bundle3 = this.o;
        if (bundle3 != null && !StringUtils.equal(bundle3.getString("cover_type", ""), "")) {
            hashMap.put("cover_type", this.o.getString("cover_type", ""));
        }
        Bundle bundle4 = this.o;
        if (bundle4 != null && !TextUtils.isEmpty(bundle4.getString("is_live_record"))) {
            hashMap.put("is_live_record", this.o.getString("is_live_record"));
        }
        Bundle bundle5 = this.o;
        if (bundle5 != null && !TextUtils.isEmpty(bundle5.getString("is_watched_record"))) {
            hashMap.put("is_watched_record", this.o.getString("is_watched_record"));
        }
        Bundle bundle6 = this.n;
        if (bundle6 != null && bundle6.getLong("anchor_aid") != 0) {
            hashMap.put("anchor_aid", String.valueOf(this.n.getLong("anchor_aid")));
        }
        Bundle bundle7 = this.n;
        if (bundle7 != null && bundle7.getLong("xg_uid") != 0) {
            hashMap.put("xg_uid", String.valueOf(this.n.getLong("xg_uid")));
        }
        Bundle bundle8 = this.o;
        if (bundle8 != null) {
            if (!bundle8.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false)) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            hashMap.put("is_return", str);
            this.o.remove("live.intent.extra.IS_BACK_PRE_ROOM_NOW");
        }
        hashMap.put("is_auto", this.ai ? "10" : "-1");
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null && this.ah != null) {
            String changeTypeForLog = iMicRoomService.getChangeTypeForLog();
            if (!TextUtils.isEmpty(changeTypeForLog)) {
                hashMap.put("carousel_change_type", changeTypeForLog);
            }
            iMicRoomService.setMicRoomJumpType("");
        }
        LiveAccessibilityHelper.a(hashMap, (Context) ZeusTransformUtils.preCheckCast(this.i.get(), Context.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.log.h.a().a("live_duration", hashMap, new Object[]{p.class, new s().b("live_view").a("live_detail"), new l(elapsedRealtime), Room.class, u.class, com.bytedance.android.livesdk.u.c.m.class, j.a()});
        if (this.y > 0) {
            long elapsedRealtime2 = (SystemClock.elapsedRealtime() - this.y) - this.C;
            HashMap hashMap2 = new HashMap();
            hashMap2.put("streaming_type", this.L ? "thirdparty" : "general");
            hashMap2.put("duration", String.valueOf(elapsedRealtime2));
            com.bytedance.android.livesdk.log.h.a().a("live_duration_v2", hashMap2, new Object[]{new s().b("live_view").a("live_detail").d(""), Room.class});
        }
        this.w = true;
        if (this.Y == -1 || (e = e(this.U)) == null) {
            return;
        }
        Disposable disposable = this.X;
        if (disposable != null && !disposable.isDisposed()) {
            try {
                this.X.dispose();
            } catch (Exception e2) {
                com.bytedance.android.livesdk.log.j.b().a(6, e2.getStackTrace());
            }
        }
        e.put("duration", String.valueOf(SystemClock.elapsedRealtime() - this.Y));
        e.put("trigger", "close");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_video_over", e, new Object[]{s.class, Room.class});
        this.Y = -1L;
    }

    public void q() {
        VideoFloatWindowLogger.i().e();
    }

    public void r() {
        try {
            if (this.r) {
                return;
            }
            this.r = true;
            com.bytedance.android.livesdk.live.b.a aVar = this.z;
            if (aVar != null) {
                this.A = aVar.a();
            } else {
                this.A = SystemClock.elapsedRealtime() - this.x;
            }
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.c("ttlive_room", "LiveRoomLogger#monitorPageDelay exception, " + e.toString());
        }
    }

    public void s() {
        long elapsedRealtime;
        if (this.v) {
            return;
        }
        this.v = true;
        com.bytedance.android.livesdk.live.b.a aVar = this.z;
        String str = aVar == null ? "other" : aVar.a;
        if (this.r) {
            elapsedRealtime = this.A;
        } else {
            com.bytedance.android.livesdk.live.b.a aVar2 = this.z;
            if (aVar2 != null) {
                elapsedRealtime = aVar2.a();
            } else {
                elapsedRealtime = SystemClock.elapsedRealtime() - this.x;
            }
        }
        m mVar = new m();
        if (elapsedRealtime <= 0) {
            elapsedRealtime = 0;
        }
        mVar.a("wait_duration", Long.valueOf(elapsedRealtime)).a("enter_room_type", str).a("hotsoon_live_enter_wait_patience", 1 ^ (this.r ? 1 : 0));
    }

    public void t() {
        this.z = com.bytedance.android.livesdk.al.h.k().d().a(true);
    }

    public com.bytedance.android.livesdk.live.b.a u() {
        return this.z;
    }

    public void v() {
        c(this.U);
    }

    public void a(boolean z, boolean z2, Room room, boolean z3) {
        if (room != null) {
            this.ah = room;
        }
        if (z) {
            this.Z = z;
        }
        if (z2) {
            this.aa = z2;
        }
        if (this.aa && this.Z && !z3) {
            w();
        }
        if (this.aa && this.Z) {
            E();
        }
    }

    private void E() {
        String string = this.o.getString("mic_room_jump_type");
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(string)) {
            hashMap.put("action_type", string);
        } else {
            Room room = this.ah;
            if (room != null && room.hasMicRoomField()) {
                string = "non_carousel_to_carousel_mannual";
                hashMap.put("action_type", "non_carousel_to_carousel_mannual");
            }
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_carousel_room_change", hashMap, new Object[]{p.class, new s().b("live_view").f("core").a("live_detail").c("live"), Room.class, com.bytedance.android.live.linkpk.c.h().l(), u.class, com.bytedance.android.livesdk.u.c.m.class, j.a()});
    }

    public void w() {
        if (this.u) {
            return;
        }
        this.u = true;
        HashMap hashMap = new HashMap();
        hashMap.put("streaming_type", this.L ? "thirdparty" : "general");
        String str = null;
        Bundle bundle = this.o;
        if (bundle != null) {
            Bundle bundle2 = (Bundle) ZeusTransformUtils.preCheckCast(bundle.get("live.intent.extra.ENTER_LIVE_EXTRA_V1"), Bundle.class, "com.byted.broadcast.lite");
            if (bundle2 != null && bundle2.containsKey("subtab")) {
                hashMap.put("subtab", (String) ZeusTransformUtils.preCheckCast(bundle2.get("subtab"), String.class, "com.byted.broadcast.lite"));
            }
            if (bundle2 != null) {
                str = bundle2.getString("pull_type");
            }
        }
        if (!TextUtils.isEmpty(str) && TextUtils.equals("click", this.E)) {
            hashMap.put("pull_type", str);
        }
        if (!StringUtils.isEmpty(this.ab) && "draw".equals(this.E)) {
            hashMap.put("scene_id", this.ab);
        }
        hashMap.put("growth_deepevent", String.valueOf(1));
        hashMap.put("live_cover_mode", this.G);
        if (com.bytedance.android.livesdk.u.g.a().b(this.q, "sort_type")) {
            hashMap.put("sort_type", com.bytedance.android.livesdk.u.g.a().a(this.q, "sort_type"));
        }
        Bundle bundle3 = this.o;
        long j = bundle3 != null ? bundle3.getLong("live.intent.extra.FROM_PORTAL_ID") : 0L;
        if (j > 0) {
            hashMap.put("portal_id", String.valueOf(j));
            hashMap.put("originating_room_id", String.valueOf(this.o.getLong("live.intent.extra.ORIGINATING_ROOM_ID")));
        }
        Bundle bundle4 = this.o;
        if (bundle4 != null) {
            hashMap.put("request_page", bundle4.getString("request_page"));
        }
        Bundle bundle5 = this.o;
        if (bundle5 != null) {
            hashMap.put("anchor_type", bundle5.getString("anchor_type"));
        }
        if (!TextUtils.isEmpty(this.af)) {
            hashMap.put("previous_page", this.af);
        }
        Bundle bundle6 = this.o;
        int i = bundle6 != null ? bundle6.getInt("live.intent.extra.ENTER_LIVE_ORDER", -1) : -1;
        if (i != -1) {
            hashMap.put("order", String.valueOf(i));
        }
        Bundle bundle7 = this.o;
        String string = bundle7 != null ? bundle7.getString("room_level", "") : "";
        if (!TextUtils.isEmpty(string)) {
            hashMap.put("room_level", string);
        }
        Bundle bundle8 = this.o;
        if (bundle8 != null && !TextUtils.isEmpty(bundle8.getString("is_live_record"))) {
            hashMap.put("is_live_record", this.o.getString("is_live_record"));
        }
        Bundle bundle9 = this.o;
        if (bundle9 != null && !TextUtils.isEmpty(bundle9.getString("is_watched_record"))) {
            hashMap.put("is_watched_record", this.o.getString("is_watched_record"));
        }
        Bundle bundle10 = this.p;
        if (bundle10 != null && bundle10.getBundle("log_extra") != null) {
            String string2 = this.p.getBundle("log_extra").getString("enter_from_merge", "");
            if (!TextUtils.isEmpty(string2)) {
                hashMap.put("previous_page", string2);
            }
        }
        if (this.ah != null) {
            hashMap.putAll(ar.a.a(this.ah));
            hashMap.put("live_type", ar.a.a(this.ah.getStreamType()));
        }
        boolean isPlayingGame = ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame();
        String str2 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        hashMap.put("is_gaming", isPlayingGame ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.putAll(this.aj);
        Bundle bundle11 = this.o;
        hashMap.put("is_return", bundle11 != null && bundle11.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Bundle bundle12 = this.o;
        if (bundle12 != null && !StringUtils.equal(bundle12.getString("cover_type", ""), "")) {
            hashMap.put("cover_type", this.o.getString("cover_type", ""));
        }
        Bundle bundle13 = this.n;
        if (bundle13 != null && bundle13.getLong("xg_uid") != 0) {
            hashMap.put("xg_uid", String.valueOf(this.n.getLong("xg_uid")));
        }
        Bundle bundle14 = this.n;
        if (bundle14 != null && bundle14.getLong("anchor_aid") != 0) {
            hashMap.put("anchor_aid", String.valueOf(this.n.getLong("anchor_aid")));
        }
        Bundle bundle15 = this.n;
        if (bundle15 != null && bundle15.containsKey("is_media")) {
            if (!this.n.getBoolean("is_media", false)) {
                str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            hashMap.put("is_media", str2);
        }
        IEnterConfigManager enterConfigManager = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getEnterConfigManager();
        if (enterConfigManager != null && enterConfigManager.a() != null) {
            if (enterConfigManager.a().getF()) {
                hashMap.put("room_genre", "pangle_double_enter");
            }
            int i2 = enterConfigManager.a().getI();
            if (i2 > 0) {
                hashMap.put("live_pangle_interaction_type", String.valueOf(i2));
            }
        }
        hashMap.put("is_auto", this.ai ? "10" : "-1");
        LiveAccessibilityHelper.a(hashMap, (Context) ZeusTransformUtils.preCheckCast(this.i.get(), Context.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_play", hashMap, new Object[]{p.class, t.class, new s().b("live_view").f("core").a("live_detail").c("live"), Room.class, com.bytedance.android.live.linkpk.c.h().l(), u.class, com.bytedance.android.livesdk.u.c.m.class, j.a()});
        HashMap hashMap2 = new HashMap();
        if (this.ag > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.ag;
            if (currentTimeMillis > 0) {
                hashMap2.put("duration", String.valueOf(currentTimeMillis));
                com.bytedance.android.livesdk.log.h.a().a("livesdk_enter_room_from_window_duration", hashMap2, new Object[]{s.class, Room.class});
            }
        }
        if (TextUtils.isEmpty(this.M) || !this.d) {
            return;
        }
        x();
    }

    public void x() {
        this.d = false;
        if (com.bytedance.android.live.core.feed.a.d().a(Long.valueOf(this.q))) {
            com.bytedance.android.livesdk.log.model.a(this.n, "enter", this.M, String.valueOf(this.q));
            com.bytedance.android.livesdk.log.model.a(this.n, "draw_ad", "show", this.M, String.valueOf(this.q));
        } else if (this.e) {
            this.e = false;
            com.bytedance.android.livesdk.log.model.a(this.n, "enter", this.M, String.valueOf(this.q));
        }
    }

    public void y() {
        HashMap hashMap = new HashMap();
        hashMap.put("event_belong", "live");
        hashMap.put("event_type", "show");
        hashMap.put("event_page", "live_detail");
        hashMap.put("event_module", "popup");
        hashMap.put("live_type", this.K);
        hashMap.put("request_id", this.j);
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, this.k);
        com.bytedance.android.livesdk.log.h.a().a("crash_popup_show", hashMap, new Object[0]);
    }

    public void z() {
        HashMap hashMap = new HashMap();
        hashMap.put("event_belong", "live");
        hashMap.put("event_type", "click");
        hashMap.put("event_page", "live_detail");
        hashMap.put("event_module", "popup");
        hashMap.put("live_type", this.K);
        hashMap.put("request_id", this.j);
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, this.k);
        com.bytedance.android.livesdk.log.h.a().a("crash_popup_click_over", hashMap, new Object[0]);
    }

    public void A() {
        this.T = SystemClock.elapsedRealtime();
    }

    public void c(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null || aVar.e("data_room") == null) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.T;
        Map<String, String> e = e(aVar);
        if (e == null) {
            return;
        }
        e.put("duration", String.valueOf(elapsedRealtime));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_stay_page", e, new Object[]{new s(), Room.class, j.a()});
    }

    public void d(com.bytedance.ies.sdk.widgets.a aVar) {
        if ("click".equals(this.E) || this.x <= 0 || aVar == null || aVar.e("data_room") == null || this.W) {
            return;
        }
        this.W = true;
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.x;
        Map<String, String> e = e(aVar);
        if (e == null) {
            return;
        }
        e.put("duration", elapsedRealtime <= 30000 ? String.valueOf(elapsedRealtime) : "30000");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_video_play_auto_live", e, new Object[]{s.class, Room.class, j.a()});
        Disposable disposable = this.V;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.V.dispose();
    }

    private void F() {
        Disposable disposable = this.V;
        if (disposable != null && !disposable.isDisposed()) {
            this.V.dispose();
        }
        this.V = Observable.timer(30L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() { // from class: com.bytedance.android.livesdk.chatroom.detail.d.4
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public void a(Long l) throws Exception {
                d dVar = d.this;
                dVar.d(dVar.U);
                d.this.W = true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> e(com.bytedance.ies.sdk.widgets.a aVar) {
        HashMap hashMap = new HashMap();
        Bundle bundle = this.o;
        if (bundle != null) {
            hashMap.put("starlight_rank", bundle.getString("starlight_rank", ""));
        }
        hashMap.put("video_id", com.bytedance.android.livesdk.log.h.a().a(s.class).a().containsKey("video_id") ? (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.log.h.a().a(s.class).a().get("video_id"), String.class, "com.byted.broadcast.lite") : "");
        if (aVar != null) {
            boolean isEmpty = StringUtils.isEmpty((String) ZeusTransformUtils.preCheckCast(aVar.b("data_xt_media_replay", ""), String.class, "com.byted.broadcast.lite"));
            String str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            hashMap.put("is_live_recall", isEmpty ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
            if (room != null) {
                if (room.hasCommerceGoods) {
                    str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
                }
                hashMap.put("is_sale", str);
            }
        }
        return hashMap;
    }

    public void e(String str) {
        if (this.x == -1) {
            this.D = 0L;
            return;
        }
        if (StringUtils.isEmpty(str)) {
            str = "button";
        }
        HashMap hashMap = new HashMap();
        hashMap.put("pull_type", str);
        this.D = SystemClock.elapsedRealtime();
        com.bytedance.android.livesdk.log.h.a().a("livesdk_more_anchor_show", hashMap, new Object[]{new s(), Room.class});
    }

    public void f(String str) {
        if (this.D <= 0) {
            return;
        }
        if (StringUtils.isEmpty(str)) {
            str = "button";
        }
        HashMap hashMap = new HashMap();
        hashMap.put("duration", String.valueOf(SystemClock.elapsedRealtime() - this.D));
        hashMap.put("pull_type", str);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_more_anchor_duration", hashMap, new Object[]{new s(), Room.class});
    }

    public void B() {
        this.ae = SystemClock.elapsedRealtime();
    }

    public void C() {
        HashMap hashMap = new HashMap();
        Bundle bundle = this.o;
        if (bundle == null) {
            return;
        }
        long j = bundle.getLong("live.intent.extra.LOAD_DURATION", 0L);
        if (j <= 0) {
            return;
        }
        this.o.remove("live.intent.extra.LOAD_DURATION");
        hashMap.put("duration", String.valueOf(SystemClock.elapsedRealtime() - j));
        hashMap.put("scene", "first_live");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_stream_load_duration", hashMap, new Object[]{new s(), Room.class});
        if (this.ae > 0) {
            hashMap.put("duration", String.valueOf(SystemClock.elapsedRealtime() - this.ae));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_new_style_pull_stream_duration", hashMap, new Object[]{new s(), Room.class});
        }
    }

    @Override // com.bytedance.android.live.room.i
    public void a() {
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_toast", new HashMap(), new Object[]{new s(), Room.class});
    }

    public void D() {
        HashMap hashMap = new HashMap();
        Bundle bundle = this.o;
        if (bundle == null) {
            return;
        }
        long j = bundle.getLong("live.intent.extra.LOADING_SHOW", 0L);
        if (j <= 0) {
            return;
        }
        this.o.remove("live.intent.extra.LOADING_SHOW");
        hashMap.put("duration", String.valueOf(SystemClock.elapsedRealtime() - j));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pre_loading_duration", hashMap, new Object[]{new s(), Room.class});
    }
}
