package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: LiveToolbarMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class y {
    private static String a(String str) {
        return com.bytedance.android.live.core.c.e.a(str);
    }

    public static void a() {
        HashMap hashMap = new HashMap();
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(currentRoom.getId()));
            hashMap.put("anchor_id", currentRoom.getOwnerUserId());
        }
        com.bytedance.android.live.core.monitor.f.a(a("ttlive_entertainment_center"), 1, hashMap);
    }
}
