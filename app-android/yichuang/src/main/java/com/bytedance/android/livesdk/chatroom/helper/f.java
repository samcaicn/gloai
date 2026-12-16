package com.bytedance.android.livesdk.chatroom.helper;

import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.b.i;
import com.bytedance.android.livesdk.u.b.y;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LiveRoomMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {
    public static void a(String str, boolean z) {
        String str2;
        String str3;
        String str4;
        i a = h.a().a(Room.class);
        str2 = "";
        if (ZeusTransformUtils.instanceOf(a, y.class)) {
            y yVar = (y) ZeusTransformUtils.preCheckCast(a, y.class, "com.byted.broadcast.lite");
            String str5 = yVar.a().containsKey(DefaultLivePlayerActivity.ROOM_ID) ? (String) ZeusTransformUtils.preCheckCast(yVar.a().get(DefaultLivePlayerActivity.ROOM_ID), String.class, "com.byted.broadcast.lite") : "";
            str2 = yVar.a().containsKey("anchor_id") ? (String) ZeusTransformUtils.preCheckCast(yVar.a().get("anchor_id"), String.class, "com.byted.broadcast.lite") : "";
            str4 = ((y) ZeusTransformUtils.preCheckCast(a, y.class, "com.byted.broadcast.lite")).b();
            str3 = str2;
            str2 = str5;
        } else {
            str3 = "";
            str4 = str3;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        hashMap.put("bg_view_status", z ? "show" : "hide");
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, str2);
        hashMap.put("anchor_id", str3);
        hashMap.put("user_id", str4);
        com.bytedance.android.live.core.c.f.a("ttlive_room_bg_view_status_check", 1, hashMap);
    }

    public static void a(long j) {
        a("send", j, 0);
    }

    public static void b(long j) {
        a("stop", j, 0);
    }

    public static void a(long j, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("extra", str);
        a("result", j, hashMap, 0);
    }

    public static void a(String str, long j, int i) {
        a(str, j, new HashMap(), 1);
    }

    public static void a(String str, long j, Map<String, Object> map, int i) {
        String str2;
        String str3;
        String str4;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        i a = h.a().a(Room.class);
        str2 = "";
        if (ZeusTransformUtils.instanceOf(a, y.class)) {
            y yVar = (y) ZeusTransformUtils.preCheckCast(a, y.class, "com.byted.broadcast.lite");
            String str5 = yVar.a().containsKey(DefaultLivePlayerActivity.ROOM_ID) ? (String) ZeusTransformUtils.preCheckCast(yVar.a().get(DefaultLivePlayerActivity.ROOM_ID), String.class, "com.byted.broadcast.lite") : "";
            str2 = yVar.a().containsKey("anchor_id") ? (String) ZeusTransformUtils.preCheckCast(yVar.a().get("anchor_id"), String.class, "com.byted.broadcast.lite") : "";
            str4 = ((y) ZeusTransformUtils.preCheckCast(a, y.class, "com.byted.broadcast.lite")).b();
            str3 = str2;
            str2 = str5;
        } else {
            str3 = "";
            str4 = str3;
        }
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put("event", str);
        map2.put("interval", Long.valueOf(j));
        map2.put(DefaultLivePlayerActivity.ROOM_ID, str2);
        map2.put("anchor_id", str3);
        map2.put("user_id", str4);
        com.bytedance.android.live.core.c.f.a("ttlive_room_ping_audience", i, map2);
    }
}
