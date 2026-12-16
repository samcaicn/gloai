package com.bytedance.android.livesdk.jsbridge.methods.profile;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GotoLiveUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    public static void a(Activity activity, a aVar, String str, long j, long j2) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        Bundle bundle = new Bundle();
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        bundle.putString("enter_from_merge", "live_detail");
        bundle.putString("enter_method", "right_anchor");
        bundle.putString("enter_from", "live_detail");
        bundle.putString("source", "right_anchor");
        bundle.putString("enter_method", "right_anchor");
        bundle.putLong("from_room_id", currentRoom.getId());
        bundle.putString("superior_page_from", str);
        bundle.putString("anchor_id", String.valueOf(j));
        bundle.putInt("back_source", 2);
        com.bytedance.android.livesdk.chatroom.helper.a.a(activity2, aVar, bundle);
        com.bytedance.android.livesdk.ak.a.a().a(new JumpToOtherRoomEvent(j2, "live_detail", bundle));
    }
}
