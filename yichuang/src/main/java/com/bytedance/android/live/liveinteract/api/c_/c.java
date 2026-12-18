package com.bytedance.android.live.liveinteract.api.c_;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.common.utility.Lists;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: LiveLinkMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends com.bytedance.android.live.core.monitor.a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4434a = com.bytedance.android.live.core.monitor.e.a("ttlive_pk_open_api");

    /* renamed from: b, reason: collision with root package name */
    private static final String f4435b = com.bytedance.android.live.core.monitor.e.b("ttlive_pk_open_api");

    /* renamed from: c, reason: collision with root package name */
    private static final String f4436c = com.bytedance.android.live.core.monitor.e.a("ttlive_pk_finish_api");
    private static final String d = com.bytedance.android.live.core.monitor.e.b("ttlive_pk_finish_api");
    private static final String e = com.bytedance.android.live.core.monitor.e.a("ttlive_pk_stats_api");
    private static final String f = com.bytedance.android.live.core.monitor.e.b("ttlive_pk_stats_api");
    private static final String g = com.bytedance.android.live.core.monitor.e.a("ttlive_pk_sei_api");
    private static final String h = com.bytedance.android.live.core.monitor.e.b("ttlive_pk_sei_api");
    private static final String i = com.bytedance.android.live.core.monitor.e.a("ttlive_pk_permission_api");
    private static final String j = com.bytedance.android.live.core.monitor.e.b("ttlive_pk_permission_api");
    private static final String k = com.bytedance.android.live.core.monitor.e.a("ttlive_interact_plugin_api");
    private static final String l = com.bytedance.android.live.core.monitor.e.b("ttlive_interact_plugin_api");

    public static void a(String str, String str2, String str3, String str4, String str5, String str6) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, str, str2, str3, str4, str5, str6);
        com.bytedance.android.live.core.monitor.f.b("ttlive_interact_connect_status_all", 0, jSONObject);
    }

    public static void a(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "error_code", i2);
        a(jSONObject, "error_msg", str);
        a(jSONObject, str2, str3, str4, str5, str6, str7);
        com.bytedance.android.live.core.monitor.f.b("ttlive_interact_connect_status_all", 1, jSONObject);
        com.bytedance.android.live.core.monitor.f.a("ttlive_interact_connect_status_error", 1, jSONObject);
    }

    public static void a(long j2) {
        a(f4434a, j2);
    }

    public static void a(Throwable th) {
        a(f4434a, f4435b, th);
    }

    public static void b(long j2) {
        a(f4436c, j2);
    }

    public static void b(Throwable th) {
        a(f4436c, d, th);
    }

    public static void c(long j2) {
        a(e, j2);
    }

    public static void c(Throwable th) {
        a(e, f, th);
    }

    public static void d(long j2) {
        a(i, j2);
    }

    public static void d(Throwable th) {
        a(i, j, th);
    }

    private static void a(String str, long j2) {
        com.bytedance.android.live.core.monitor.f.a(str, 0, j2, (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, "com.byted.broadcast.lite"));
    }

    private static void a(String str, String str2, Throwable th) {
        int i2;
        String message;
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.core.d.a_.class)) {
            com.bytedance.android.live.core.d.a aVar = (com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a_.class, "com.byted.broadcast.lite");
            i2 = aVar.b();
            message = aVar.a();
        } else {
            i2 = 0;
            message = th == null ? "Unknown" : th.getMessage();
        }
        a(str, str2, i2, message);
    }

    private static void a(String str, String str2, int i2, String str3) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "error_code", i2);
        a(jSONObject, "error_msg", str3);
        com.bytedance.android.live.core.monitor.f.b(str, 1, jSONObject);
        com.bytedance.android.live.core.monitor.f.a(str2, 1, jSONObject);
    }

    private static void a(JSONObject jSONObject, String str, String str2, String str3, String str4, String str5, String str6) {
        a(jSONObject, "role_type", str);
        a(jSONObject, "line_type", str2);
        a(jSONObject, "vendor", str3);
        a(jSONObject, "interact_id", str4);
        a(jSONObject, "channel_id", str5);
        a(jSONObject, "to_uid", str6);
    }

    public static void a(com.bytedance.android.live.linkpk.c cVar, Room room) {
        HashMap hashMap = new HashMap();
        hashMap.put("channel_id", String.valueOf(cVar.f4368c));
        hashMap.put("match_type", Integer.valueOf(cVar.N));
        hashMap.put("room_id", room.getIdStr());
        hashMap.put("anchor_id", room.getOwnerUserId());
        hashMap.put("guest_id", cVar.e);
        hashMap.put("vendor", a());
        hashMap.put("startTimeMs", Long.valueOf(cVar.m));
        com.bytedance.android.live.core.monitor.f.a(h, 1, hashMap);
        com.bytedance.android.live.core.monitor.f.a(g, 1, hashMap);
    }

    public static void a(com.bytedance.android.live.linkpk.c cVar, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("channel_id", String.valueOf(cVar.f4368c));
        hashMap.put("match_type", Integer.valueOf(cVar.N));
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hashMap.put("room_id", currentRoom.getIdStr());
            hashMap.put("anchor_id", currentRoom.getOwnerUserId());
        }
        hashMap.put("guest_id", cVar.e);
        hashMap.put("errorMsg", str);
        hashMap.put("vendor", a());
        hashMap.put("startTimeMs", Long.valueOf(cVar.m));
        com.bytedance.android.live.core.monitor.f.a(h, 1, hashMap);
        com.bytedance.android.live.core.monitor.f.a(g, 1, hashMap);
    }

    public static String a() {
        return a.i.d.name().toLowerCase(Locale.getDefault());
    }

    public static void a(com.bytedance.android.live.linkpk.c cVar, SeiAppData seiAppData, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("channel_id", String.valueOf(cVar.f4368c));
        hashMap.put("match_type", Integer.valueOf(cVar.N));
        hashMap.put("room_id", String.valueOf(str));
        hashMap.put("guest_id", cVar.e);
        hashMap.put("startTimeMs", Long.valueOf(cVar.m));
        if (seiAppData != null) {
            hashMap.put("sei", GsonHelper.get().toJson(seiAppData));
            hashMap.put("vendor", seiAppData.getVendor());
        }
        com.bytedance.android.live.core.monitor.f.a(g, 0, hashMap);
    }

    public static void b() {
        if (com.bytedance.android.live.linkpk.c.h().au == 0) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - com.bytedance.android.live.linkpk.c.h().au;
        HashMap hashMap = new HashMap();
        hashMap.put("load_duration", String.valueOf(currentTimeMillis));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_load_duration", hashMap, new Object[]{Room.class});
        com.bytedance.android.live.linkpk.c.h().au = 0L;
    }

    public static void c() {
        com.bytedance.android.live.core.monitor.f.a(k, 0, 0L);
    }

    public static void d() {
        com.bytedance.android.live.core.monitor.f.a(l, 1, 0L);
    }

    public static void a(String str, Throwable th) {
        HashMap hashMap = new HashMap();
        hashMap.put("message", th.getMessage());
        hashMap.put(NotificationCompat.CATEGORY_EVENT, str);
        StringBuilder sb = new StringBuilder();
        if (th != null && th.getStackTrace() != null) {
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                sb.append("\t\t" + stackTraceElement.toString());
            }
        }
        hashMap.put("trace", sb.toString());
        com.bytedance.android.live.core.monitor.f.a("ttlive_interact_event_api_all", 1, hashMap);
    }

    public static void a(String str, Map<String, Object> map, com.bytedance.android.live.linkpk.a aVar) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.a aVar2 = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(NotificationCompat.CATEGORY_EVENT, str);
        map2.put("channel_id", Long.valueOf(aVar2.e()));
        map2.put("interact_id", aVar2.b());
        map2.put("rtc_info", aVar2.d());
        map2.put("vendor", Integer.valueOf(aVar2.c()));
        com.bytedance.android.livesdk.user.f user = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user();
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null && user != null) {
            map2.put("room_id", currentRoom.getIdStr());
            map2.put("anchor_id", currentRoom.getOwnerUserId());
            if (TextUtils.equals(user.b(), currentRoom.getOwnerUserId())) {
                map2.put("role", "anchor");
            } else if (user.h()) {
                map2.put("role", "admin");
            } else {
                map2.put("role", "guest");
            }
        }
        com.bytedance.android.live.core.monitor.f.a("ttlive_interact_event_api_all", 0, (Map<String, Object>) map2);
        j.b().a("ttlive_link", map2);
    }

    public static void b(String str, Map<String, Object> map, com.bytedance.android.live.linkpk.a aVar) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.a aVar2 = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(NotificationCompat.CATEGORY_EVENT, str);
        map2.put("channel_id", Long.valueOf(aVar2.e()));
        map2.put("interact_id", aVar2.b());
        map2.put("rtc_info", aVar2.d());
        map2.put("vendor", Integer.valueOf(aVar2.c()));
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            map2.put("room_id", currentRoom.getIdStr());
            map2.put("anchor_id", currentRoom.getOwnerUserId());
        }
        j.b().a("ttlive_link", map2);
    }

    public static void c(String str, Map<String, Object> map, com.bytedance.android.live.linkpk.a aVar) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.a aVar2 = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(NotificationCompat.CATEGORY_EVENT, str);
        map2.put("channel_id", Long.valueOf(aVar2.e()));
        map2.put("interact_id", aVar2.b());
        map2.put("vendor", Integer.valueOf(aVar2.c()));
        com.bytedance.android.livesdk.user.f user = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user();
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null && user != null) {
            map2.put("room_id", currentRoom.getIdStr());
            map2.put("anchor_id", currentRoom.getOwnerUserId());
        }
        com.bytedance.android.live.core.monitor.f.a("ttlive_interact_other_event_api_all", 0, (Map<String, Object>) map2);
        j.b().a("ttlive_link", map2);
    }

    public static void a(String str, Map<String, Object> map, com.bytedance.android.live.linkpk.a aVar, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.a aVar2 = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
        if (a(str)) {
            return;
        }
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(NotificationCompat.CATEGORY_EVENT, str);
        map2.put("channel_id", Long.valueOf(aVar2.e()));
        map2.put("interact_id", aVar2.b());
        if (z) {
            map2.put("rtc_info", aVar2.d());
        }
        map2.put("vendor", Integer.valueOf(aVar2.c()));
        com.bytedance.android.livesdk.user.f user = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user();
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        boolean z2 = false;
        if (currentRoom != null && user != null) {
            map2.put("room_id", currentRoom.getIdStr());
            map2.put("anchor_id", currentRoom.getOwnerUserId());
            if (currentRoom.getOwnerUserId() == user.b()) {
                z2 = true;
            }
        }
        com.bytedance.android.live.core.monitor.f.a("ttlive_interact_event_api_all", a.a(str, aVar2.f(), z2), (Map<String, Object>) map2);
        j.b().a("ttlive_link", map2);
    }

    public static void a(String str, Map<String, Object> map, com.bytedance.android.live.linkpk.a aVar, long j2) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.a aVar2 = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
        if (a(str)) {
            return;
        }
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(NotificationCompat.CATEGORY_EVENT, str);
        map2.put("channel_id", Long.valueOf(aVar2.e()));
        map2.put("interact_id", aVar2.b());
        map2.put("vendor", Integer.valueOf(aVar2.c()));
        com.bytedance.android.livesdk.user.f user = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user();
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        boolean z = false;
        if (currentRoom != null && user != null) {
            map2.put("room_id", currentRoom.getIdStr());
            map2.put("anchor_id", currentRoom.getOwnerUserId());
            if (currentRoom.getOwnerUserId() == user.b()) {
                z = true;
            }
        }
        com.bytedance.android.live.core.monitor.f.a("ttlive_interact_event_api_all", a.a(str, aVar2.f(), z), j2, (Map<String, Object>) map2);
        j.b().a("ttlive_link", map2);
    }

    private static boolean a(String str) {
        List list = (List) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LINK_MONITOR_EVENT_BLACK_LIST.getValue(), List.class, "com.byted.broadcast.lite");
        return !Lists.isEmpty(list) && list.contains(str);
    }

    public static void a(String str, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (a(str)) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(NotificationCompat.CATEGORY_EVENT, str);
        if (map2 != null) {
            hashMap.putAll(map2);
        }
        com.bytedance.android.live.core.monitor.f.a("ttlive_interact_event_api_all", 1, hashMap);
    }
}
