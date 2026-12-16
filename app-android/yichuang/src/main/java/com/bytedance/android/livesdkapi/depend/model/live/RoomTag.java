package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum RoomTag {
    SCREEN_SHOT("screen_shot");


    @SerializedName("roomTag")
    public final String roomTag;

    public static RoomTag valueOf(String str) {
        return (RoomTag) ZeusTransformUtils.preCheckCast(Enum.valueOf(RoomTag.class, str), RoomTag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static RoomTag valueOf(int i) {
        if (i >= 0 && i < values().length) {
            return values()[i];
        }
        return SCREEN_SHOT;
    }

    RoomTag(String str) {
        this.roomTag = str;
    }
}
