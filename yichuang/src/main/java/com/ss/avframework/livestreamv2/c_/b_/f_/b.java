package com.ss.avframework.livestreamv2.c_.b_.f_;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.android.ugc.bytex.pthread.base.BuildConfig;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.ss.avframework.livestreamv2.c_.b_.f_.e;
import com.ss.avframework.livestreamv2.c_.b_.f_.g;
import com.ss.avframework.livestreamv2.c_.b_.f_.h;
import com.ss.avframework.utils.AVLog;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InteractLogService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private com.ss.bytertc.engine.e_.d a;
    private com.ss.avframework.livestreamv2.c_.b_.e_.a b;
    private a c;

    /* renamed from: d, reason: collision with root package name */
    private String f627d;

    /* renamed from: e, reason: collision with root package name */
    private String f628e;

    /* renamed from: f, reason: collision with root package name */
    private long f629f;

    /* renamed from: g, reason: collision with root package name */
    private long f630g;
    private ConcurrentHashMap<String, Boolean> h;
    private ConcurrentHashMap<String, Boolean> i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private final AtomicLong n;
    private long o;
    private long p;
    private long q;
    private long r;
    private long s;
    private int t;
    private int u;
    private int v;
    private int w;

    /* compiled from: InteractLogService.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(String str, JSONObject jSONObject);
    }

    static /* synthetic */ String a(b bVar, Map map) {
        return bVar.a((Map<String, h.a>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public b(com.ss.bytertc.engine.e_.d dVar, com.ss.avframework.livestreamv2.c_.b_.e_.a aVar, a aVar2) {
        a aVar3 = (a) ZeusTransformUtils.wrapperContextForParams(aVar2, a.class, "com.byted.broadcast.lite");
        this.f627d = "";
        this.f628e = "";
        this.f630g = 0L;
        this.j = true;
        this.k = true;
        this.l = true;
        this.m = false;
        this.n = new AtomicLong(0L);
        this.o = 0L;
        this.p = 0L;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = 0;
        this.a = dVar;
        this.b = aVar;
        this.c = aVar3;
        this.h = new ConcurrentHashMap<>();
        this.i = new ConcurrentHashMap<>();
    }

    public void a(String str, String str2) {
        this.f627d = str;
        this.f628e = str2;
    }

    public void a(final int i, final String str, final String str2, final String str3) {
        this.f629f = System.currentTimeMillis();
        this.o = 0L;
        this.q = 0L;
        this.p = 0L;
        final long currentTimeMillis = System.currentTimeMillis();
        com.ss.avframework.livestreamv2.c_.b_.g.a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.f_.b.1
            @Override // java.lang.Runnable
            public void run() {
                String str4 = "";
                JSONObject b = b.this.b("rtc_join_channel", currentTimeMillis);
                if (b == null) {
                    return;
                }
                try {
                    a.l h = b.this.b.h();
                    a.f r = b.this.b.r();
                    JSONObject put = b.put(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, i).put("rtc_video_profile", b.this.a(h)).put("account", "" + b.this.a.f966e).put("business_id", "" + b.this.b.z());
                    String str5 = str;
                    if (str5 == null) {
                        str5 = "";
                    }
                    JSONObject put2 = put.put("rtc_token", str5).put("width", h.a()).put("height", h.b()).put("fps", h.e()).put("video_bitrate", h.f()).put("rtc_mix_audio_profile", b.this.b(r)).put("mix_video_profile", b.this.a(r));
                    String str6 = str2;
                    if (str6 != null) {
                        str4 = str6;
                    }
                    put2.put("rtc_app_id", str4).put("message", str3);
                    b.this.a(b);
                } catch (JSONException e2) {
                    AVLog.g("live_client_monitor_log", String.valueOf(e2));
                }
            }
        });
    }

    public void a() {
        final long currentTimeMillis = System.currentTimeMillis();
        com.ss.avframework.livestreamv2.c_.b_.g.a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.f_.b.5
            @Override // java.lang.Runnable
            public void run() {
                JSONObject b = b.this.b("call_join_channel", currentTimeMillis);
                if (b == null) {
                    return;
                }
                b.this.a(b);
            }
        });
    }

    private void a(final String str, final long j) {
        final long currentTimeMillis = System.currentTimeMillis();
        com.ss.avframework.livestreamv2.c_.b_.g.a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.f_.b.11
            @Override // java.lang.Runnable
            public void run() {
                JSONObject b = b.this.b(str, currentTimeMillis);
                if (b == null) {
                    return;
                }
                try {
                    b.put("result", j > 0 ? "success" : "failed");
                    b.put("stat_elapsed", j);
                    b.this.a(b);
                } catch (JSONException e2) {
                    AVLog.g("live_client_monitor_log", String.valueOf(e2));
                }
            }
        });
    }

    public void a(final long j, final String str, final String str2) {
        final long currentTimeMillis = this.f629f != 0 ? System.currentTimeMillis() - this.f629f : 0L;
        a("rtc_join_channel_stat", this.o);
        a("rtc_subscribe_audio_stat", this.q);
        a("rtc_subscribe_video_stat", this.p);
        a("rtc_video_first_frame_stat", this.r);
        a("rtc_audio_first_frame_stat", this.s);
        final long currentTimeMillis2 = System.currentTimeMillis();
        com.ss.avframework.livestreamv2.c_.b_.g.a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.f_.b.12
            @Override // java.lang.Runnable
            public void run() {
                JSONObject b = b.this.b("rtc_leave_channel", currentTimeMillis2);
                if (b == null) {
                    return;
                }
                try {
                    b.put("elapsed", currentTimeMillis).put("pull_streams_video_duration", j).put("remote_video_color_range", str).put("transform_color_range", str2);
                    b.this.a(b);
                } catch (JSONException e2) {
                    AVLog.h("live_client_monitor_log", String.valueOf(e2));
                }
            }
        });
    }

    public void b() {
        final long j;
        this.l = true;
        this.k = true;
        if (this.f629f != 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.f629f;
            this.f629f = 0L;
            j = currentTimeMillis;
        } else {
            j = 0;
        }
        final long currentTimeMillis2 = System.currentTimeMillis();
        com.ss.avframework.livestreamv2.c_.b_.g.a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.f_.b.2
            @Override // java.lang.Runnable
            public void run() {
                JSONObject b = b.this.b("rtc_leave_channel_callback", currentTimeMillis2);
                if (b == null) {
                    return;
                }
                try {
                    b.put("elapsed", j);
                    b.this.a(b);
                } catch (JSONException e2) {
                    AVLog.h("live_client_monitor_log", String.valueOf(e2));
                }
            }
        });
    }

    public void a(final int i, final String str) {
        final long currentTimeMillis = System.currentTimeMillis();
        com.ss.avframework.livestreamv2.c_.b_.g.a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.f_.b.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject b = b.this.b("rtc_occur_error", currentTimeMillis);
                if (b == null) {
                    return;
                }
                try {
                    b.put(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, i);
                    b.put("message", str);
                    b.put("rtc_token", b.this.a.a);
                    b.this.a(b);
                } catch (JSONException e2) {
                    AVLog.h("live_client_monitor_log", String.valueOf(e2));
                }
            }
        });
    }

    public void a(final int i) {
        if (this.m) {
            return;
        }
        this.m = true;
        final long currentTimeMillis = System.currentTimeMillis();
        com.ss.avframework.livestreamv2.c_.b_.g.a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.f_.b.4
            @Override // java.lang.Runnable
            public void run() {
                JSONObject b = b.this.b("rtc_publish_stream", currentTimeMillis);
                if (b == null) {
                    return;
                }
                try {
                    b.put(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, i);
                    if (b.this.b.r() != null) {
                        a.f r = b.this.b.r();
                        b.put("url", r.n()).put("audio_profile", b.this.a(r.m())).put("meta_video_bitrate", r.c()).put("meta_video_framerate", r.d()).put("width", r.a()).put("height", r.b()).put("video_codec", b.this.a(r.f())).put("live_stream_session_id", r.q());
                    }
                    b.this.a(b);
                } catch (JSONException e2) {
                    AVLog.h("live_client_monitor_log", String.valueOf(e2));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject c() {
        int i = this.v;
        int i2 = this.t;
        int i3 = this.w;
        int i4 = this.u;
        this.v = 0;
        this.t = 0;
        this.w = 0;
        this.u = 0;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("statics", "" + i4 + "," + i3 + "," + i2 + "," + i);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private String a(Map<String, h.a> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = map2.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                h.a aVar = (h.a) ZeusTransformUtils.preCheckCast(map2.get(str), h.a.class, "com.byted.broadcast.lite");
                if (aVar != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("user_id", str).put("recv_video_bitrate", aVar.a).put("recv_vdecode_fps", aVar.b).put("recv_vrender_fps", aVar.c).put("recv_video_loss", aVar.f663d).put("recv_audio_bitrate", aVar.f664e).put("recv_audio_delay", aVar.f665f).put("recv_audio_loss", aVar.f666g).put("recv_audio_volume", aVar.h);
                    jSONArray.put(jSONObject);
                }
            }
            return jSONArray.toString();
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public void a(e.a aVar, Map<String, h.a> map, g.a aVar2) {
        com.ss.avframework.livestreamv2.c_.b_.g.a.b(new Runnable(this, System.currentTimeMillis(), aVar, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), aVar2) { // from class: com.ss.avframework.livestreamv2.c_.b_.f_.b.6
            final /* synthetic */ long a;
            final /* synthetic */ e.a b;
            final /* synthetic */ Map c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ g.a f640d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f641e;

            {
                Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(r7, Map.class, "com.byted.broadcast.lite");
                this.f641e = this;
                this.c = map2;
                this.f640d = aVar2;
            }

            @Override // java.lang.Runnable
            public void run() {
                JSONObject b = this.f641e.b("rtc_push_stream", this.a);
                if (b == null) {
                    return;
                }
                try {
                    e.a aVar3 = this.b;
                    if (aVar3 != null) {
                        b.put("send_audio_bitrate", aVar3.a).put("receive_audio_bitrate", this.b.b).put("send_video_bitrate", this.b.c).put("receive_video_bitrate", this.b.f653d).put("user_count", this.b.f654e).put("real_video_framerate", this.b.f655f).put("send_vencode_fps", this.b.f656g).put("send_encode_fps", this.b.f656g).put("rtc_tx_quality", this.b.i).put("preview_fps", this.b.l).put("asource_fps", this.b.m).put("width", this.b.j).put("height", this.b.k).put("rms", this.b.v);
                    }
                    b.put("remote_user_info", b.a(this.f641e, this.c));
                    g.a aVar4 = this.f640d;
                    if (aVar4 != null) {
                        b.put("rtc_app_cpu", (int) aVar4.a).put("rtc_sys_cpu", (int) this.f640d.b).put("rtc_app_memory", (int) this.f640d.c).put("rtc_sys_memory", (int) this.f640d.f661d);
                    }
                    if (this.b != null) {
                        JSONObject c = this.f641e.c();
                        c.put("local_mic_db", this.b.n);
                        c.put("adm_status", this.b.q);
                        c.put("in_cap_fps", (int) this.b.s);
                        c.put("rtc_push_frame_elapse", this.b.t);
                        c.put("rtc_last_message", this.b.u);
                        if (this.b.r != null && this.b.r.length() > 0) {
                            c.put("camera", this.b.r);
                        }
                        b.put("message", c.toString());
                    }
                    com.ss.avframework.livestreamv2.c_.b_.e_.a aVar5 = this.f641e.b;
                    if (aVar5 != null) {
                        b.put("video_codec", this.f641e.a(aVar5.r().f()));
                    }
                    this.f641e.a(b);
                } catch (JSONException e2) {
                    AVLog.h("live_client_monitor_log", String.valueOf(e2));
                }
            }
        });
    }

    public void a(final long[] jArr) {
        final long currentTimeMillis = System.currentTimeMillis();
        com.ss.avframework.livestreamv2.c_.b_.g.a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.f_.b.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject b = b.this.b("interact_connection_time", currentTimeMillis);
                if (b == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("from_live_broadcast_to_interact", jArr[0]).put("from_interact_to_live_broadcast", jArr[1]);
                    b.put("message", jSONObject.toString());
                    b.this.a(b);
                } catch (JSONException e2) {
                    AVLog.h("live_client_monitor_log", String.valueOf(e2));
                }
            }
        });
    }

    public void a(final String str) {
        final long currentTimeMillis = System.currentTimeMillis();
        com.ss.avframework.livestreamv2.c_.b_.g.a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.f_.b.8
            @Override // java.lang.Runnable
            public void run() {
                JSONObject b = b.this.b("rtc_update_layout", currentTimeMillis);
                if (b == null) {
                    return;
                }
                try {
                    b.put("message", str);
                    b.this.a(b);
                } catch (JSONException e2) {
                    AVLog.h("live_client_monitor_log", String.valueOf(e2));
                }
            }
        });
    }

    public void b(final String str, final String str2) {
        final long currentTimeMillis = System.currentTimeMillis();
        com.ss.avframework.livestreamv2.c_.b_.g.a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.f_.b.9
            @Override // java.lang.Runnable
            public void run() {
                JSONObject b = b.this.b("rtc_engine_api_call", currentTimeMillis);
                if (b == null) {
                    return;
                }
                try {
                    b.put("engine_api_name", str).put("api_parameter_info", str2);
                    b.this.a(b);
                } catch (JSONException e2) {
                    AVLog.h("live_client_monitor_log", String.valueOf(e2));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject b(String str, long j) {
        try {
            return new JSONObject().put("version", BuildConfig.VERSION_NAME).put("event_key", str).put("mode", "rtc").put("timestamp", j).put("project_key", this.b.k()).put("report_version", 5).put("product_line", "live").put("sdkParams", this.b.u()).put("rtc_channel_id", this.a.f965d).put("rtc_user_id", this.a.f967f).put("rtc_type", this.b.g().toString()).put("rtc_interact_type", a(this.b.getType())).put("rtc_vendor", this.a.f968g).put("rtc_role", a(this.b.f())).put("rtc_version", this.f628e).put("rtc_sdk_version", this.f627d).put("live_sdk_version", "11.5.0.10").put("rtc_app_channel", this.b.l()).put("rtc_report_id", this.n.incrementAndGet()).put("mix_type", this.b.q().toString()).put("stream_name", this.b.r() != null ? this.b.r().o() : "");
        } catch (JSONException e2) {
            AVLog.h("live_client_monitor_log", String.valueOf(e2));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        AVLog.a(jSONObject);
        a aVar = this.c;
        if (aVar != null) {
            try {
                if (!"rtc_push_stream".equals(jSONObject.getString("event_key"))) {
                    AVLog.e("live_client_monitor_log", jSONObject.toString());
                }
            } catch (JSONException e2) {
                AVLog.h("live_client_monitor_log", String.valueOf(e2));
            }
            aVar.a("live_client_monitor_log", jSONObject);
        }
    }

    private String a(a.d dVar) {
        int i = AnonymousClass10.a[dVar.ordinal()];
        return i != 1 ? i != 2 ? "unknown" : "guest" : "host";
    }

    private String a(a.h hVar) {
        int i = AnonymousClass10.b[hVar.ordinal()];
        return i != 1 ? i != 2 ? "unknown" : MediaFormat.KEY_AUDIO : MediaFormat.KEY_VIDEO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(a.l lVar) {
        return lVar.c() + TextureRenderKeys.KEY_IS_X + lVar.d() + TextureRenderKeys.KEY_IS_X + lVar.e() + TextureRenderKeys.KEY_IS_X + lVar.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(a.EnumC0030a enumC0030a) {
        int i = AnonymousClass10.c[enumC0030a.ordinal()];
        return i != 1 ? i != 2 ? "" : "HE" : "LC";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractLogService.java */
    /* renamed from: com.ss.avframework.livestreamv2.c_.b_.f_.b$10, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        /* renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f634d;

        static {
            int[] iArr = new int[a.j.values().length];
            f634d = iArr;
            try {
                iArr[a.j.H264.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f634d[a.j.BYTEVC1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[a.EnumC0030a.values().length];
            c = iArr2;
            try {
                iArr2[a.EnumC0030a.LC.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[a.EnumC0030a.HE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr3 = new int[a.h.values().length];
            b = iArr3;
            try {
                iArr3[a.h.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[a.h.AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr4 = new int[a.d.values().length];
            a = iArr4;
            try {
                iArr4[a.d.ANCHOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[a.d.GUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(a.j jVar) {
        int i = AnonymousClass10.f634d[jVar.ordinal()];
        return i != 1 ? i != 2 ? "" : "bytevc1" : "h264";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(a.f fVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", fVar.a());
            jSONObject.put("height", fVar.b());
            jSONObject.put("fps", fVar.d());
            jSONObject.put("codec", fVar.f());
            jSONObject.put("video_profile", fVar.g().toString().toLowerCase());
            jSONObject.put("video_bitrate", fVar.c());
            jSONObject.put("gop", fVar.e());
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(a.f fVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("audio_sample_rate", fVar.j());
            jSONObject.put("audio_channel", fVar.k());
            jSONObject.put("audio_profile", fVar.m().toString());
            jSONObject.put("audio_bitrate", fVar.l());
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
