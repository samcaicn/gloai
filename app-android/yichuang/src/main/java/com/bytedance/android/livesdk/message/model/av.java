package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: GameInviteReplyMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class av extends i {

    @SerializedName("reply")
    public int a;

    @SerializedName("extra")
    public String b;

    public av() {
        this.type = MessageType.GAME_INVITE_REPLY_MESSAGE;
    }
}
