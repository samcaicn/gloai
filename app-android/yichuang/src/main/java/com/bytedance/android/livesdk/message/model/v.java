package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: CommerceMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class v extends i {

    @SerializedName("message_type")
    public long a;

    @SerializedName("content")
    public String b;

    public v() {
        this.type = MessageType.COMMERCE_MESSAGE;
    }
}
