package com.bytedance.android.livesdk.jsbridge.methods;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BaseInfoMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends com.bytedance.ies.web.jsbridge2.f<Object, JSONObject> {
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JSONObject invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        User from = User.from(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a());
        JSONObject jSONObject2 = new JSONObject();
        a(from, jSONObject2);
        jSONObject.put("user_info", jSONObject2);
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(DefaultLivePlayerActivity.ROOM_ID, currentRoom.getId());
            jSONObject.put("room_info", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            a(currentRoom.getOwner(), jSONObject4);
            jSONObject.put("anchor_info", jSONObject4);
        }
        jSONObject.put("code", 1);
        return jSONObject;
    }

    private void a(User user, JSONObject jSONObject) throws JSONException {
        jSONObject.put("short_id", user.getShortId());
        jSONObject.put("display_id", user.getDisplayId());
        jSONObject.put("user_id", user.getId());
        jSONObject.put("sec_user_id", user.getId());
        jSONObject.put("open_id", user.getId());
        jSONObject.put("union_id", user.getUnionId());
        if (user.getAvatarThumb() != null) {
            jSONObject.put("avatar", user.getAvatarThumb().getUrls().get(0));
        }
        jSONObject.put("nickname", user.getNickName());
        jSONObject.put("user_level", user.getLevel());
        if (user.getAnchorInfo() != null) {
            jSONObject.put("anchor_level", user.getAnchorInfo().a());
            jSONObject.put("anchor_type", user.getAnchorInfo().getType());
        }
    }
}
