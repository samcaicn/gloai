package com.bytedance.android.livesdk.chatroom.utils;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Calendar;
import java.util.Map;

/* compiled from: DouyinShowFansclubTipsUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    public static final int a = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_FANS_ANIM_COUNT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();

    public static boolean a(Room room, User user) {
        User owner;
        if (room == null || (owner = room.getOwner()) == null || !owner.isFollowingByRoomAuth(room.mRoomAuthStatus) || user == null) {
            return false;
        }
        if (user.getFansClub() != null && user.getFansClub().getData() != null && user.getFansClub().getData().userFansClubStatus != 0) {
            return false;
        }
        Map<String, Double> map = (Map) ZeusTransformUtils.preCheckCast(b.cV.getValue(), Map.class, "com.byted.broadcast.lite");
        String valueOf = String.valueOf(Calendar.getInstance().get(6));
        if (map.containsKey(valueOf) && ((Double) ZeusTransformUtils.preCheckCast(map.get(valueOf), Double.class, "com.byted.broadcast.lite")).doubleValue() >= a) {
            return false;
        }
        Map<String, Boolean> map2 = (Map) ZeusTransformUtils.preCheckCast(b.cU.getValue(), Map.class, "com.byted.broadcast.lite");
        String str = valueOf + room.getOwnerUserId();
        if (map2.containsKey(str) && ((Boolean) ZeusTransformUtils.preCheckCast(map2.get(str), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return false;
        }
        if (map.containsKey(valueOf)) {
            map.put(valueOf, Double.valueOf(((Double) ZeusTransformUtils.preCheckCast(map.get(valueOf), Double.class, "com.byted.broadcast.lite")).doubleValue() + 1.0d));
        } else {
            map.put(valueOf, Double.valueOf(1.0d));
        }
        b.cV.setValue(map);
        map2.put(str, true);
        b.cU.setValue(map2);
        return true;
    }
}
