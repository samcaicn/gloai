package com.ss.bytertc.engine.e_;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.util.Base64;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.e_;
import com.ss.bytertc.engine.e_.e;
import com.ss.bytertc.engine.h;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveRTCEngine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c extends com.ss.bytertc.engine.d_.a implements com.ss.bytertc.engine.e_.a {
    private Context A;
    private String B;
    private int b;
    private boolean c;

    /* renamed from: d, reason: collision with root package name */
    private int f960d;

    /* renamed from: e, reason: collision with root package name */
    private int f961e;

    /* renamed from: f, reason: collision with root package name */
    private int f962f;

    /* renamed from: g, reason: collision with root package name */
    private int f963g;
    private h h;
    private h i;
    private h j;
    private h k;
    private h l;
    private h m;
    private h n;
    private Set<String> o;
    private d p;
    private int q;
    private Map<String, Object> r;
    private boolean s;
    private ScheduledExecutorService t;
    private Thread u;
    private e v;
    private com.ss.bytertc.engine.c_.f w;
    private com.ss.bytertc.engine.c_.f x;
    private g y;
    private f z;

    /* compiled from: LiveRTCEngine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        public static final h a = new h(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PTS_SYNCED_SEI_NOTIFICATION, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK, 15, 800, h.b.MaintainQuality.a());
        public static final h b = new h(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PTS_SYNCED_SEI_NOTIFICATION, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK, 15, 800, h.b.MaintainQuality.a());
        public static final h c = new h(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME, 480, 15, MediaPlayer.MEDIA_PLAYER_OPTION_SET_MDL_PROTOCOL_HANDLE, h.b.MaintainQuality.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(android.content.Context r8, java.lang.String r9, com.ss.bytertc.engine.handler.a r10, java.lang.Object r11, org.json.JSONObject r12) {
        /*
            r7 = this;
            java.lang.Class<android.content.Context> r12 = android.content.Context.class
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r12, r0)
            android.content.Context r8 = (android.content.Context) r8
            java.lang.String r3 = g(r9)
            org.json.JSONObject r6 = i(r9)
            r1 = r7
            r2 = r8
            r4 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r11 = 0
            r7.b = r11
            r7.c = r11
            r7.f960d = r11
            r7.f961e = r11
            r12 = 2
            r7.f962f = r12
            r7.f963g = r11
            com.ss.bytertc.engine.h r12 = com.ss.bytertc.engine.e_.c.a.a
            r7.h = r12
            r12 = 0
            r7.i = r12
            com.ss.bytertc.engine.h r1 = com.ss.bytertc.engine.e_.c.a.b
            r7.j = r1
            com.ss.bytertc.engine.h r1 = com.ss.bytertc.engine.e_.c.a.c
            r7.k = r1
            com.ss.bytertc.engine.h r1 = com.ss.bytertc.engine.e_.c.a.a
            r7.l = r1
            com.ss.bytertc.engine.h r1 = com.ss.bytertc.engine.e_.c.a.a
            r7.m = r1
            r7.n = r12
            java.util.concurrent.ConcurrentSkipListSet r1 = new java.util.concurrent.ConcurrentSkipListSet
            r1.<init>()
            r7.o = r1
            com.ss.bytertc.engine.e_.d r1 = new com.ss.bytertc.engine.e_.d
            r1.<init>()
            r7.p = r1
            r1 = 5
            r7.q = r1
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r1.<init>()
            r7.r = r1
            r7.s = r11
            com.ss.bytertc.engine.e_.e r11 = new com.ss.bytertc.engine.e_.e
            r11.<init>()
            r7.v = r11
            com.ss.bytertc.engine.c_.f r11 = com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF
            r7.w = r11
            com.ss.bytertc.engine.c_.f r11 = com.ss.bytertc.engine.c_.f.MUTE_STATE_OFF
            r7.x = r11
            r7.z = r12
            r7.a(r10)
            r7.d(r9)
            android.content.Context r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r8, r0)
            r7.A = r9
            com.ss.bytertc.engine.e_.g r9 = new com.ss.bytertc.engine.e_.g
            r9.<init>(r8, r7)
            r7.y = r9
            com.ss.bytertc.engine.e_.-$$Lambda$c$fZoSW5elXZk_i4PIrhCW9tsF3kU r8 = new com.ss.bytertc.engine.e_.-$$Lambda$c$fZoSW5elXZk_i4PIrhCW9tsF3kU
            r8.<init>()
            java.util.concurrent.ScheduledExecutorService r8 = com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils.newSingleThreadScheduledExecutor(r8)
            r7.t = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.engine.e_.c.<init>(android.content.Context, java.lang.String, com.ss.bytertc.engine.handler.a, java.lang.Object, org.json.JSONObject):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Thread a(Runnable runnable) {
        Thread thread = new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
        this.u = thread;
        thread.setName("live-rtc-worker-thread");
        this.u.setDaemon(Thread.currentThread().isDaemon());
        return this.u;
    }

    public int d(String str) {
        return j(str);
    }

    public int e(String str) {
        if (str == null) {
            return -1;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("rtc_business_id");
            if (optString != null && !optString.isEmpty()) {
                this.p.j = optString;
                c(this.p.j);
            }
            g(jSONObject.optJSONObject("live_rtc_video_param"));
            return 0;
        } catch (JSONException e2) {
            com.ss.bytertc.engine.utils.c.b("LiveRtcEngine", "update rtc info happen exception rtcExtInfo:" + str, e2);
            return -1;
        }
    }

    public d k() {
        return this.p;
    }

    public int a(b bVar, com.ss.bytertc.engine.handler.a aVar) {
        int i = bVar.a;
        this.f963g = i;
        if (3 == this.b) {
            if (1 == i) {
                this.h = this.l;
            } else {
                this.h = this.m;
            }
        }
        if (this.p.j != null && this.p.j != "") {
            c(this.p.j);
        }
        r();
        return 0;
    }

    @Override // com.ss.bytertc.engine.d_.a
    public void a(com.ss.bytertc.engine.c_.f fVar) {
        this.w = fVar;
        super.a(fVar);
    }

    @Override // com.ss.bytertc.engine.d_.a
    public void b(com.ss.bytertc.engine.c_.f fVar) {
        this.x = fVar;
        super.b(fVar);
    }

    @Override // com.ss.bytertc.engine.d_.a
    public void a(com.ss.bytertc.engine.handler.a aVar) {
        f fVar = new f(aVar, this);
        this.z = fVar;
        super.a((com.ss.bytertc.engine.handler.a) fVar);
    }

    public com.ss.bytertc.engine.c_.f l() {
        return this.w;
    }

    public com.ss.bytertc.engine.c_.f m() {
        return this.x;
    }

    public void n() {
        ScheduledExecutorService scheduledExecutorService = this.t;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            return;
        }
        this.t.execute(new Runnable() { // from class: com.ss.bytertc.engine.e_.-$$Lambda$c$pqbOeScGsvg5J1IYA5FJ0NBgtzQ
            @Override // java.lang.Runnable
            public final void run() {
                c.this.v();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        TelephonyManager telephonyManager;
        Context context = this.A;
        if (context == null || this.y == null || (telephonyManager = (TelephonyManager) ZeusTransformUtils.preCheckCast(context.getSystemService("phone"), TelephonyManager.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        telephonyManager.listen(this.y, 32);
    }

    public void o() {
        ScheduledExecutorService scheduledExecutorService = this.t;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            return;
        }
        this.t.execute(new Runnable() { // from class: com.ss.bytertc.engine.e_.-$$Lambda$c$aQgZQqDA-K_6tduHxqsDShyKaiE
            @Override // java.lang.Runnable
            public final void run() {
                c.this.u();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        TelephonyManager telephonyManager;
        Context context = this.A;
        if (context == null || this.y == null || (telephonyManager = (TelephonyManager) ZeusTransformUtils.preCheckCast(context.getSystemService("phone"), TelephonyManager.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        telephonyManager.listen(this.y, 0);
    }

    @Override // com.ss.bytertc.engine.d_.a
    public void d() {
        this.i = null;
        this.p.a();
        s();
        o();
        this.t.shutdown();
        this.B = null;
        super.d();
    }

    public static int f(String str) {
        try {
            int i = new JSONObject(str).getJSONObject("live_rtc_video_param").getInt("rtc_mix_type");
            if (i < 0 || i > 3) {
                return 2;
            }
            return i;
        } catch (JSONException e2) {
            com.ss.bytertc.engine.utils.c.c("LiveRtcEngine", "parseRTCExtInfo happen exception" + e2.getStackTrace().toString());
            return 2;
        }
    }

    public static String g(String str) {
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("live_rtc_engine_config");
            if (optJSONObject != null) {
                return optJSONObject.optString("rtc_app_id");
            }
            return null;
        } catch (JSONException e2) {
            com.ss.bytertc.engine.utils.c.b("LiveRtcEngine", "get app id exception", e2);
            return null;
        }
    }

    private static JSONObject i(String str) {
        JSONObject jSONObject = new JSONObject();
        com.ss.bytertc.engine.utils.c.b("LiveRtcEngine", "rtcExtInfo:" + str);
        if (str != null && !str.equals("")) {
            try {
                String optString = new JSONObject(str).optString("rtc.ab_label");
                if (!optString.isEmpty()) {
                    jSONObject.put("rtc.ab_label", optString);
                }
            } catch (JSONException e2) {
                com.ss.bytertc.engine.utils.c.c("LiveRtcEngine", "parseRTCExtInfo happen exception" + e2.getStackTrace().toString());
            }
        }
        return jSONObject;
    }

    public String p() {
        String str = this.B;
        if (str != null) {
            return str;
        }
        return null;
    }

    public h q() {
        int i = this.b;
        if (i == 0) {
            h hVar = this.i;
            return hVar != null ? hVar : this.h;
        }
        if (i == 2) {
            return this.j;
        }
        return this.h;
    }

    public int h(String str) {
        this.v.a();
        return a(this.p.a, this.p.f965d, new UserInfo(this.p.f967f, ""), e.b.CHANNEL_PROFILE_LIVE_BROADCASTING);
    }

    @Override // com.ss.bytertc.engine.d_.a, com.ss.bytertc.engine.e
    public void a(com.ss.bytertc.engine.live.b bVar, com.ss.bytertc.engine.live.a aVar) {
        com.ss.bytertc.engine.live.a aVar2 = (com.ss.bytertc.engine.live.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.bytertc.engine.live.a.class, "com.byted.broadcast.lite");
        if (this.p.h > 0 && bVar != null && bVar.a() != null) {
            bVar.a().c(this.p.h);
        }
        super.a(bVar, aVar2);
    }

    @Override // com.ss.bytertc.engine.d_.a, com.ss.bytertc.engine.e
    public void a(com.ss.bytertc.engine.live.b bVar) {
        if (this.p.h > 0 && bVar != null && bVar.a() != null) {
            bVar.a().c(this.p.h);
        }
        super.a(bVar);
    }

    @Override // com.ss.bytertc.engine.d_.a
    public int a(List<h> list) {
        List<h> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.b == 0) {
            return super.a(list2);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.d_.a
    public int g() {
        if (this.v.c() == e.a.CHANNEL_STATE_LEAVE_CHANNEL) {
            return -1;
        }
        int g2 = super.g();
        c("");
        this.v.b();
        s();
        return g2;
    }

    private void r() {
        ArrayList arrayList = new ArrayList();
        int i = this.b;
        if (i != 0 && i != 1) {
            if (i == 2) {
                h hVar = this.j;
                if (hVar == null || this.k == null) {
                    return;
                }
                arrayList.add(hVar);
                arrayList.add(this.k);
                super.a((List<h>) arrayList);
                this.s = true;
                a(e.g.MANUAL_SUBSCRIBE_MODE, e.g.MANUAL_SUBSCRIBE_MODE);
                return;
            }
            if (i != 3) {
                com.ss.bytertc.engine.utils.c.d("LiveRtcEngine", "live vieo mode is error, live mode: " + this.b);
                f fVar = this.z;
                com.ss.bytertc.engine.handler.a a2 = fVar != null ? fVar.a() : null;
                if (a2 != null) {
                    a2.a(8304);
                }
                arrayList.add(this.h);
                super.a((List<h>) arrayList);
                return;
            }
        }
        h hVar2 = this.h;
        if (hVar2 != null) {
            arrayList.add(hVar2);
            super.a((List<h>) arrayList);
        }
    }

    private int j(String str) {
        com.ss.bytertc.engine.utils.c.b("LiveRtcEngine", "rtcExtInfo:" + str);
        if (str == null || str.equals("")) {
            f fVar = this.z;
            final com.ss.bytertc.engine.handler.a a2 = fVar != null ? fVar.a() : null;
            if (a2 != null) {
                this.t.execute(new Runnable() { // from class: com.ss.bytertc.engine.e_.-$$Lambda$c$X56ibj-FcfMR6ep5RsFAvYXRW4k
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.ss.bytertc.engine.handler.a.this.a(8303);
                    }
                });
            }
            return -1;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject optJSONObject = jSONObject.optJSONObject("live_rtc_engine_config");
            if (optJSONObject != null) {
                String str2 = this.B;
                if (str2 == null) {
                    this.B = optJSONObject.optString("rtc_app_id");
                } else if (!str2.equals(optJSONObject.optString("rtc_app_id"))) {
                    this.t.execute(new Runnable() { // from class: com.ss.bytertc.engine.e_.-$$Lambda$c$rvsXVcmavgrsnWeKgeMZzzUsZUE
                        @Override // java.lang.Runnable
                        public final void run() {
                            c.this.t();
                        }
                    });
                }
                this.p.a = optJSONObject.optString("rtc_token");
                this.p.b = optJSONObject.optInt("rtc_vendor");
                this.p.c = Base64.decode(optJSONObject.optString("rtc_app_sign"), 0);
                this.p.f965d = optJSONObject.optString("rtc_channel_id");
                this.p.f967f = optJSONObject.optString("rtc_user_id");
                this.p.i = optJSONObject.optInt("rtc_user_id_mode");
                this.p.f968g = "byte";
                this.p.f966e = optJSONObject.optString("user_id");
            }
            a(jSONObject.optJSONObject("live_rtc_video_param"));
            c(jSONObject.optJSONObject("rtc_other"));
            this.p.j = jSONObject.optString("rtc_business_id");
            com.ss.bytertc.engine.utils.c.b("LiveRtcEngine", "rtcExtInfo:" + str + " sAppID:" + this.B + " sToken:" + this.p.a + " rtc_vendor" + this.p.b + " rtc_app_sign:" + this.p.c + " mChannelId:" + this.p.f965d + " mUserId" + this.p.f967f + " mEnableInteractIdIntMode" + this.p.i + " mTraceId" + this.p.f966e);
            return 0;
        } catch (JSONException e2) {
            com.ss.bytertc.engine.utils.c.c("LiveRtcEngine", "parseRTCExtInfo happen exception" + e2.getStackTrace().toString());
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        f fVar = this.z;
        com.ss.bytertc.engine.handler.a a2 = fVar != null ? fVar.a() : null;
        if (a2 != null) {
            a2.a(1217);
        }
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt("rtc_video_param_mode");
            this.b = optInt;
            if (optInt == 0) {
                this.h = a.a;
            } else if (optInt == 1) {
                JSONObject optJSONObject = jSONObject.optJSONObject("rtc_video_param_server_define");
                if (optJSONObject != null) {
                    this.h = f(optJSONObject);
                }
            } else if (optInt == 2) {
                JSONObject optJSONObject2 = jSONObject.optJSONObject("rtc_dual_stream_param");
                if (optJSONObject2 != null) {
                    d(optJSONObject2);
                }
            } else if (optInt == 3) {
                JSONObject optJSONObject3 = jSONObject.optJSONObject("rtc_video_param_1v1_client");
                if (optJSONObject3 != null) {
                    this.l = f(optJSONObject3);
                }
                JSONObject optJSONObject4 = jSONObject.optJSONObject("rtc_video_param_1v1_server");
                if (optJSONObject4 != null) {
                    this.m = f(optJSONObject4);
                }
                if (this.f963g == 1) {
                    this.h = this.l;
                } else {
                    this.h = this.m;
                }
            } else {
                com.ss.bytertc.engine.utils.c.d("LiveRtcEngine", "sLiveVideoMode type error, sLiveVideoMode:" + this.b);
                f fVar = this.z;
                if (fVar != null) {
                    fVar.a();
                }
                this.h = a.a;
            }
            e(jSONObject.optJSONObject("rtc_mix_param"));
            b(jSONObject.optJSONObject("rtc_performance_profiles"));
        }
    }

    private void b(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("rtc_performance_low")) == null) {
            return;
        }
        this.n = f(optJSONObject);
    }

    private void c(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("max_transcoding_cb_interval_second")) {
            this.q = jSONObject.optInt("max_transcoding_cb_interval_second");
        }
    }

    private void d(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f960d = jSONObject.optInt("remote_default_stream_type");
            this.f961e = jSONObject.optInt("is_auto_switch");
            this.f962f = jSONObject.optInt("auto_switch_user_num");
            this.j = f(jSONObject.optJSONObject("hd_video_param")) != null ? f(jSONObject.optJSONObject("hd_video_param")) : a.b;
            this.k = f(jSONObject.optJSONObject("sd_video_param")) != null ? f(jSONObject.optJSONObject("sd_video_param")) : a.c;
        }
    }

    private void e(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.p.h = jSONObject.optInt("video_bitrate_kbps");
        }
    }

    private h f(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new h(jSONObject.optInt("width"), jSONObject.optInt("height"), jSONObject.optInt("fps"), jSONObject.optInt("bitrate_kbps"), h.b.MaintainQuality.a());
        }
        return null;
    }

    private void s() {
        this.o.clear();
        this.b = 0;
        this.c = false;
        this.f960d = 0;
        this.f961e = 0;
        this.f962f = 2;
        this.f963g = 0;
        this.l = a.a;
        this.n = null;
        this.m = a.a;
        this.h = a.a;
        this.j = a.b;
        this.k = a.c;
        this.p.a();
        this.r.clear();
        this.i = null;
    }

    private void g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        a(jSONObject);
        r();
    }
}
