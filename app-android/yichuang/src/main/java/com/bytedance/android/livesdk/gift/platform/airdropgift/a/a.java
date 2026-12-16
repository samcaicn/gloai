package com.bytedance.android.livesdk.gift.platform.airdropgift.a;

import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AirDropGiftLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static void a(com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar) {
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", currentRoom.getOwnerUserId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom.getId()));
        hashMap.put("game_id", String.valueOf(aVar.a));
        hashMap.put("play_kind", String.valueOf(aVar.c));
        hashMap.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        hashMap.put("event_type", "g_app_game");
        h.a().a("livesdk_appgame_gift_send_click", hashMap, new Object[0]);
    }

    public static void a(com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar, int i, long j, String str, Throwable th) {
        Room currentRoom;
        if (aVar == null || (currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom()) == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", currentRoom.getOwnerUserId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom.getId()));
        hashMap.put("game_id", String.valueOf(aVar.a));
        hashMap.put("play_kind", String.valueOf(aVar.c));
        hashMap.put("gift_type", String.valueOf(i));
        hashMap.put("switch_id", String.valueOf(aVar.e));
        hashMap.put("round_id", String.valueOf(aVar.b));
        hashMap.put("gift_id", String.valueOf(j));
        if (str != null) {
            hashMap.put("chain_id", str);
        }
        if (th == null) {
            hashMap.put("status", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        } else {
            hashMap.put("status", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            JSONObject jSONObject = new JSONObject();
            try {
                if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.a.class)) {
                    jSONObject.put("error_code", ((com.bytedance.android.live.base.c.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.a.class, "com.byted.broadcast.lite")).b());
                } else if (ZeusTransformUtils.instanceOf(th, HttpResponseException.class)) {
                    jSONObject.put("http_status_code", ((HttpResponseException) ZeusTransformUtils.preCheckCast(th, HttpResponseException.class, "com.byted.broadcast.lite")).getStatusCode());
                } else {
                    jSONObject.put("error_code", 0);
                }
                hashMap.put("extra", jSONObject.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        hashMap.put("event_type", "g_app_game");
        h.a().a("livesdk_appgame_send_game_gift_client", hashMap, new Object[0]);
    }

    public static void a(int i, com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar) {
        Room currentRoom;
        if ((i != 3 && i != 2) || aVar == null || (currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom()) == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", currentRoom.getOwnerUserId());
        hashMap.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        hashMap.put("game_id", String.valueOf(aVar.a));
        hashMap.put("play_kind", String.valueOf(aVar.c));
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom.getId()));
        hashMap.put("switch_id", String.valueOf(aVar.e));
        hashMap.put("round_id", String.valueOf(aVar.b));
        hashMap.put("status", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("event_type", "g_app_game");
        if (i == 3) {
            h.a().a("livesdk_appgame_gift_tips_start_client", hashMap, new Object[0]);
        } else {
            h.a().a("livesdk_appgame_gift_tips_end_client", hashMap, new Object[0]);
        }
    }
}
