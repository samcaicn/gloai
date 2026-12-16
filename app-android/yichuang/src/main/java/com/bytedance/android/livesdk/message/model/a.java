package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: AnchorGameStateMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends i {

    @SerializedName("gameID")
    public long a;

    @SerializedName("status")
    public int b;

    @SerializedName("config_extra")
    public String c;

    public a() {
        this.type = MessageType.ANCHOR_GAME_STATE_MESSAGE;
    }
}
