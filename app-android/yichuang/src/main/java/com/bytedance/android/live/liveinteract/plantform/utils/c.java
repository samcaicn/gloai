package com.bytedance.android.live.liveinteract.plantform.utils;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.android.live.core.c.f;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: HeadPhoneUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    public static void a(Context context, int i) {
        boolean isWiredHeadsetOn = ((AudioManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("audio"), AudioManager.class, "com.byted.broadcast.lite")).isWiredHeadsetOn();
        HashMap hashMap = new HashMap();
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, currentRoom.getIdStr());
        }
        f.a("ttlive_linkmic_wireheadset_state", (i * 10) + (isWiredHeadsetOn ? 1 : 0), hashMap);
    }
}
