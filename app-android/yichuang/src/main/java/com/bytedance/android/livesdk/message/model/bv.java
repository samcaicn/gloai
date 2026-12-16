package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: LinkMicBattleRejectMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bv extends i {

    @SerializedName("channel_id")
    public long a;

    public bv() {
        this.type = MessageType.LINK_MIC_BATTLE_REJECT;
    }
}
