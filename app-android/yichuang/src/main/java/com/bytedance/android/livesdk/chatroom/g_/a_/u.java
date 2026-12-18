package com.bytedance.android.livesdk.chatroom.g_.a_;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RivalExtraInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class u {

    @SerializedName("text")
    public String a;

    @SerializedName("text_type")
    public int b;

    @SerializedName("label")
    public String c;

    @SerializedName("anchor_layer")
    public int d;

    @SerializedName("linker_info")
    public q e;

    @SerializedName("linkmic_user_settings")
    public f f;

    @SerializedName("battle_user_settings")
    public b g;

    @SerializedName("video_show_score")
    public int h;

    /* compiled from: RivalExtraInfo.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        TextTypeUnknown,
        CurRoomFanTicket,
        TotalDiamondCount,
        Distance,
        DistanceCity;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }
}
