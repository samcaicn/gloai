package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattlePrecisionMatch;
import com.google.gson.annotations.SerializedName;

/* compiled from: LinkMicBattlePrecisionMatchMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bt extends i {

    @SerializedName("precision_match")
    public BattlePrecisionMatch a;

    public bt() {
        this.type = MessageType.LINK_MIC_BATTLE_PRECISION_MATCH;
    }
}
