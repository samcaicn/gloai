package com.bytedance.android.livesdk.official.feed.helper;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.u.l;
import com.bytedance.android.livesdk.utils.ar;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: RecommendEventHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static void a(com.bytedance.ies.sdk.widgets.a aVar, boolean z, String str) {
        HashMap<String, String> b = b(aVar);
        b.put("recommend_anchor_id", str);
        b.put("is_live_on", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        h.a().a("livesdk_anchor_recommend_show", b, new Object[]{new s(), Room.class});
    }

    public static void a(com.bytedance.ies.sdk.widgets.a aVar, String str) {
        HashMap<String, String> b = b(aVar);
        b.put("click_user_position", "anchor_recommend");
        b.put("to_user_id", str);
        b.put("from_room_id", l.-CC.a("from_room_id", h.a().a(s.class)));
        h.a().a("livesdk_live_click_user", b, new Object[]{Room.class});
    }

    public static void b(com.bytedance.ies.sdk.widgets.a aVar, String str) {
        HashMap<String, String> b = b(aVar);
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        b.put("click_user_position", "anchor_recommend");
        b.put("request_page", "anchor_recommend");
        b.put("to_user_id", str);
        if (room != null) {
            b.put("live_type", ar.a.a(room.getStreamType()));
            b.put("room_layout", room.isMediaRoom() ? "media" : "normal");
            b.put(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        }
        b.put("from_room_id", l.-CC.a("from_room_id", h.a().a(s.class)));
        h.a().a("livesdk_follow", b, new Object[]{Room.class});
    }

    public static void a(Room room) {
        if (room == null) {
            return;
        }
        String id = room.getOwner() == null ? IHostAction.IBeautyValueChangeService.GENDER_MALE : room.getOwner().getId();
        HashMap hashMap = new HashMap();
        hashMap.put("enter_method", "talent_recommend");
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        hashMap.put("anchor_id", id);
        hashMap.put("request_id", room.getRequestId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        hashMap.put("action_type", "click");
        hashMap.put("live_type", ar.a.a(room.getStreamType()));
        hashMap.putAll(ar.a.a(room));
    }

    public static void a(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return;
        }
        h.a().a("livesdk_anchor_recommend_panel_show", b(aVar), new Object[]{Room.class});
    }

    private static HashMap<String, String> b(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return new HashMap<>();
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        if (room == null) {
            return new HashMap<>();
        }
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("anchor_id", room.getOwner() == null ? IHostAction.IBeautyValueChangeService.GENDER_MALE : room.getOwner().getId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        hashMap.put("enter_from_merge", "live_detail");
        hashMap.put("enter_method", "anchor_recommend");
        hashMap.put("action_type", "click");
        return hashMap;
    }
}
