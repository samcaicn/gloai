package com.bytedance.android.live.liveinteract.api.c;

import android.content.Context;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: LiveLinkPKMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d extends com.bytedance.android.live.core.monitor.a {
    public static void a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "to_uid", str2);
        b(jSONObject, str, "invite");
        com.bytedance.android.live.core.monitor.f.a("ttlive_client_anchor_pk_monitor", 0, jSONObject);
    }

    public static void b(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "message", str2);
        b(jSONObject, str, "invite_message");
        com.bytedance.android.live.core.monitor.f.a("ttlive_client_anchor_pk_monitor", 0, jSONObject);
    }

    public static void a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "answer", str2);
        a(jSONObject, "response", str3);
        b(jSONObject, str, "reply");
        com.bytedance.android.live.core.monitor.f.a("ttlive_client_anchor_pk_monitor", 0, jSONObject);
    }

    public static void c(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "message", str2);
        b(jSONObject, str, "reply_message");
        com.bytedance.android.live.core.monitor.f.a("ttlive_client_anchor_pk_monitor", 0, jSONObject);
    }

    public static void a(String str, String str2, long j) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "response", str2);
        a(jSONObject, "timeleft", j);
        b(jSONObject, str, "join_channel");
        com.bytedance.android.live.core.monitor.f.a("ttlive_client_anchor_pk_monitor", 0, jSONObject);
    }

    public static void a(String str) {
        JSONObject jSONObject = new JSONObject();
        b(jSONObject, str, "start_connect");
        com.bytedance.android.live.core.monitor.f.a("ttlive_client_anchor_pk_monitor", 0, jSONObject);
    }

    public static void b(String str) {
        JSONObject jSONObject = new JSONObject();
        b(jSONObject, str, "end");
        com.bytedance.android.live.core.monitor.f.a("ttlive_client_anchor_pk_monitor", 0, jSONObject);
    }

    public static void c(String str) {
        JSONObject jSONObject = new JSONObject();
        b(jSONObject, str, "rtc_join_channel");
        com.bytedance.android.live.core.monitor.f.a("ttlive_client_anchor_pk_monitor", 0, jSONObject);
    }

    public static void a(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "duration", j);
        b(jSONObject, str, "rtc_first_remote_video");
        com.bytedance.android.live.core.monitor.f.a("ttlive_client_anchor_pk_monitor", 0, jSONObject);
    }

    public static void a(String str, int i) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "error_code", i);
        b(jSONObject, str, "rtc_error");
        com.bytedance.android.live.core.monitor.f.a("ttlive_client_anchor_pk_monitor", 0, jSONObject);
    }

    public static void d(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "uid", str2);
        b(jSONObject, str, "rtc_offline");
        com.bytedance.android.live.core.monitor.f.a("ttlive_client_anchor_pk_monitor", 0, jSONObject);
    }

    private static void b(JSONObject jSONObject, String str, String str2) {
        a(jSONObject, "channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().f4368c));
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        a(jSONObject, "room_id", Room.isValid(currentRoom) ? currentRoom.getIdStr() : "");
        a(jSONObject, "anchor_id", Room.isValid(currentRoom) ? currentRoom.getOwnerUserId() : "");
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_pk_invite, "string", "ttlive_live_pk_invite")).equals(str)) {
            a(jSONObject, "pk_type", 2);
        } else {
            a(jSONObject, "pk_type", 1);
        }
        a(jSONObject, "event_id", str2);
    }
}
