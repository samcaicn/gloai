package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: GameGiftStatusMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class at extends i {

    @SerializedName("game_id")
    long a;

    @SerializedName("status")
    int b;

    @SerializedName("extra")
    String c;

    public at() {
        this.type = MessageType.ANCHOR_GAME_GIFT_STATUS_MESSAGE;
    }
}
