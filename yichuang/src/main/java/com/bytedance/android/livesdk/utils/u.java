package com.bytedance.android.livesdk.utils;

import android.text.TextUtils;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ExtractCountUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class u {
    public static String a(Room room) {
        String b = b(room);
        String c = c(room);
        return room.getStreamType() == LiveMode.MEDIA ? (!TextUtils.isEmpty(b) || TextUtils.equals(Room.USER_FROM_TIMELINE, b)) ? b : c : c;
    }

    public static String b(Room room) {
        String totalUserStr = room.getStats() == null ? null : room.getStats().getTotalUserStr();
        return TextUtils.isEmpty(totalUserStr) ? Room.USER_FROM_TIMELINE : totalUserStr;
    }

    public static String c(Room room) {
        String userCountStr = room.getStats() == null ? null : room.getStats().getUserCountStr();
        return TextUtils.isEmpty(userCountStr) ? Room.USER_FROM_TIMELINE : userCountStr;
    }

    public static boolean a() {
        return b() && ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_SERVER_CONTROL_MESSAGE.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    public static boolean b() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_SERVER_CONTROL_MSEQ_USERS.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }
}
