package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: FraternityMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class aq extends i {

    @SerializedName("content")
    String a;

    public aq() {
        this.type = MessageType.FRATERNITY_MESSAGE;
    }

    public String a() {
        return this.a;
    }
}
