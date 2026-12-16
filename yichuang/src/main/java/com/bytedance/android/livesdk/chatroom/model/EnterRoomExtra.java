package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.livesdk.message.model.cp;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class EnterRoomExtra extends Extra {

    @SerializedName("digg_color")
    public int diggColor;

    @SerializedName("is_official_channel")
    public boolean isOfficialChannel;

    @SerializedName("enter_msg")
    public cp memberMessage;

    @SerializedName("pay_scores")
    public long payScores = -1;
}
