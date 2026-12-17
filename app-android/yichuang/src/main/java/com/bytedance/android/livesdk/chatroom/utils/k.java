package com.bytedance.android.livesdk.chatroom.utils;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.core.feed.LiveFeedDrawerHelper;
import com.bytedance.android.livesdk.chatroom.e;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveDrawerFeedUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class k {
    public static boolean a() {
        String enterFromMerge = e.a().getEnterFromMerge();
        return ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_FEED_DRAWER_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && b.a(enterFromMerge, e.a().getEnterMethod()) && !TextUtils.isEmpty(b.a(enterFromMerge));
    }

    public static boolean a(Bundle bundle, Room room) {
        if (room == null || room.mRoomAuthStatus == null) {
            return a();
        }
        return a() && room.mRoomAuthStatus.moreAnchor != 2;
    }
}
