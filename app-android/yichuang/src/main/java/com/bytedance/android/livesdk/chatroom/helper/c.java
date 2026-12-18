package com.bytedance.android.livesdk.chatroom.helper;

import android.text.TextUtils;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: EnterRoomMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    public static boolean a = true;
    public static String b = "";
    private static Map<String, Long> l = new HashMap();
    private static Map<String, Long> r = new HashMap();
    private static Map<String, String> s = new HashMap();
    private int d;
    private String e;
    private String f;
    private String g;
    private String h;
    private int i;
    private long j;
    private String t;
    private long u;
    private long v;
    private long w;
    private boolean x;
    private boolean y;
    private Map<String, Long> c = new HashMap(6);
    private boolean k = false;
    private long m = 0;
    private long n = 0;
    private long o = 0;
    private long p = 0;
    private final String q = "2.0";

    public void a(String str, String str2, String str3, String str4, String str5, long j, long j2, long j3, String str6, String str7, long j4, int i) {
        this.j = j3;
        this.d = (TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7)) ? 3 : 1;
        this.i = i;
        String str8 = !TextUtils.isEmpty(str2) ? str2 : "other";
        this.e = str8;
        b = str8;
        this.f = !TextUtils.isEmpty(str3) ? str3 : "other";
        this.g = !TextUtils.isEmpty(str4) ? str4 : "other";
        this.h = TextUtils.isEmpty(str5) ? "other" : str5;
        this.m = g(str);
        this.n = j <= 0 ? System.currentTimeMillis() : j;
        this.o = j2 <= 0 ? System.currentTimeMillis() : j2;
        this.p = j4;
        this.k = false;
        this.x = true;
        this.c.clear();
        this.c.put(e("duration"), Long.valueOf(this.n));
        this.c.put(e("innerDuration"), Long.valueOf(this.o));
    }

    public void a() {
        this.u = System.currentTimeMillis();
        this.v = System.currentTimeMillis();
    }

    public void b() {
        this.y = true;
        this.w = System.currentTimeMillis();
    }

    public void c() {
        if (this.y && this.x) {
            long currentTimeMillis = this.u == 0 ? 0L : System.currentTimeMillis() - this.u;
            this.u = 0L;
            JSONObject jSONObject = new JSONObject();
            a(jSONObject, "user_feed_duration", Long.valueOf(currentTimeMillis));
            a(jSONObject, DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(this.j));
            a(jSONObject, "enter_room_type", this.e);
            a(jSONObject, "slide_opt_enable", Integer.valueOf(((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_SLIDE_OPTIMIZE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 1 : 0));
            a(jSONObject, "multi_player_enable", Integer.valueOf(((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.ENABLE_MULTI_PLAYER.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 1 : 0));
            glide.a("ttlive_audience_enter_room_feel_time_all", 0, currentTimeMillis, jSONObject);
        }
    }

    public void a(RoomError roomError, String str, String str2, boolean z) {
        long j;
        if (roomError != null) {
            EndReason reason = roomError.getReason();
            if (z && ZeusTransformUtils.instanceOf(reason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.class)) {
                return;
            }
            if (!ZeusTransformUtils.instanceOf(reason, EndReason.FINAL_CLEANUP.class) || (str2 != null && str2.contains("LiveDetailActivity"))) {
                String a2 = RoomNotFirstFrameHelper.a(roomError);
                HashMap hashMap = new HashMap();
                hashMap.put("is_first_frame_play", this.y ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
                hashMap.put("scene_error_code", a2);
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.j));
                hashMap.put("log_id", str);
                if (this.y) {
                    long j2 = this.v;
                    if (j2 > 0) {
                        long j3 = this.w;
                        if (j3 > 0 && j3 > j2) {
                            j = j3 - j2;
                            hashMap.put("duration", String.valueOf(j));
                        }
                    }
                    j = 0;
                    hashMap.put("duration", String.valueOf(j));
                } else {
                    hashMap.put("exit_duration", String.valueOf(this.v == 0 ? 0L : System.currentTimeMillis() - this.v));
                }
                this.w = 0L;
                this.v = 0L;
                h.a().a("livesdk_first_frame_duration", hashMap, new Object[]{new s(), Room.class});
            }
        }
    }

    public void a(String str) {
        this.t = str;
    }

    public void b(String str) {
        a(str, true);
    }

    public void c(String str) {
        a(str, false);
    }

    private void a(String str, boolean z) {
        if (this.d == 1 && TextUtils.equals(str, "apiDuration")) {
            return;
        }
        this.c.put(z ? e(str) : f(str), Long.valueOf(System.currentTimeMillis()));
    }

    public void d() {
        if (this.k) {
            return;
        }
        long f = f();
        g();
        JSONObject h = h();
        if (h == null) {
            this.c.clear();
            return;
        }
        a(h, DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(this.j));
        a(h, "enter_room_type", this.e);
        a(h, "enter_room_merge_type", this.f);
        a(h, "enter_room_method_type", this.g);
        a(h, "enterRoomStage", Integer.valueOf(this.d));
        a(h, "playerStatus", Integer.valueOf(this.i));
        a(h, "is_first", Integer.valueOf(a ? 1 : 2));
        a(h, "monitor_version", "2.0");
        a(h, "stopDuration", Long.valueOf(this.m));
        a(h, "monitor_version", "2.0");
        a(h, "enter_room_sub_type", this.h);
        a(h, "callback_duration", Long.valueOf(f));
        long a2 = a(h, "duration");
        if (StringUtils.equal(this.e, "slide")) {
            HashMap hashMap = new HashMap();
            hashMap.put("enter_method", "slide");
            hashMap.put("enter_from_merge", this.f);
            hashMap.put("duration", String.valueOf(this.p + a2));
            ((IHostLog) ZeusTransformUtils.preCheckCast(e.a(IHostLog.class), IHostLog.class, "com.byted.broadcast.lite")).logV3("livesdk_slide_loading_time", hashMap);
        }
        glide.a("ttlive_audience_enter_room_full_new_all", 0, a2, h);
        this.c.clear();
        this.k = true;
        a = false;
    }

    private long f() {
        Long l2;
        if (TextUtils.isEmpty(this.t)) {
            return 0L;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(s.get(this.t), String.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(this.t) || (l2 = (Long) ZeusTransformUtils.preCheckCast(r.get(str), Long.class, "com.byted.broadcast.lite")) == null || l2.longValue() < 0) {
            return 0L;
        }
        return System.currentTimeMillis() - l2.longValue();
    }

    private void g() {
        if (TextUtils.isEmpty(this.t)) {
            return;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(s.get(this.t), String.class, "com.byted.broadcast.lite");
        s.remove(this.t);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Long l2 = (Long) ZeusTransformUtils.preCheckCast(r.get(str), Long.class, "com.byted.broadcast.lite");
        r.remove(str);
        if (l2 == null || l2.longValue() < 0) {
            return;
        }
        this.c.put(f("duration"), l2);
        this.c.put(f("innerDuration"), l2);
    }

    private JSONObject h() {
        JSONObject jSONObject = new JSONObject();
        if (this.c.isEmpty()) {
            return null;
        }
        long d = d("duration");
        long d2 = d("innerDuration");
        long d3 = d("apiDuration");
        long a2 = a("duration", "apiDuration");
        if (d < 0 + d3) {
            return null;
        }
        a(jSONObject, "duration", Long.valueOf(d));
        a(jSONObject, "innerDuration", Long.valueOf(d2));
        a(jSONObject, "apiDuration", Long.valueOf(d3));
        a(jSONObject, "beginToApiReDuration", Long.valueOf(a2));
        return jSONObject;
    }

    private long d(String str) {
        long a2 = a(this.c, f(str)) - a(this.c, e(str));
        if (a2 <= 0) {
            return 0L;
        }
        return a2;
    }

    private long a(String str, String str2) {
        long a2 = a(this.c, e(str2)) - a(this.c, e(str));
        if (a2 <= 0) {
            return 0L;
        }
        return a2;
    }

    private String e(String str) {
        return str + "_start";
    }

    private String f(String str) {
        return str + "_end";
    }

    private void a(JSONObject jSONObject, String str, Long l2) {
        try {
            jSONObject.put(str, l2);
        } catch (Exception unused) {
        }
    }

    private void a(JSONObject jSONObject, String str, Integer num) {
        try {
            jSONObject.put(str, num);
        } catch (Exception unused) {
        }
    }

    private void a(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (Exception unused) {
        }
    }

    private long a(Map<String, Long> map, String str) {
        Long l2 = (Long) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite")).get(str), Long.class, "com.byted.broadcast.lite");
        if (l2 != null) {
            return l2.longValue();
        }
        return 0L;
    }

    private long a(JSONObject jSONObject, String str) {
        return Long.valueOf(jSONObject.optLong(str, 0L)).longValue();
    }

    private long g(String str) {
        Long l2 = (Long) ZeusTransformUtils.preCheckCast(l.get(str), Long.class, "com.byted.broadcast.lite");
        l.remove(str);
        if (l2 == null || l2.longValue() < 0) {
            return 0L;
        }
        return l2.longValue();
    }

    public void e() {
        this.x = false;
        this.y = false;
    }

    public static String a(Object obj) {
        return obj == null ? "" : obj.toString();
    }
}
