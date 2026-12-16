package com.bytedance.android.livesdk.chatroom.bl;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RoomApi.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {
    public static Room a(long j, String str) throws Exception {
        com.bytedance.android.live.network.response.d dVar = (com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).getRoomStats(j, str).execute().body(), com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite");
        if (dVar.extra != 0) {
            ((Room) ZeusTransformUtils.preCheckCast(dVar.data, Room.class, "com.byted.broadcast.lite")).nowTime = ((Extra) dVar.extra).now / 1000;
        }
        return (Room) ZeusTransformUtils.preCheckCast(dVar.data, Room.class, "com.byted.broadcast.lite");
    }
}
