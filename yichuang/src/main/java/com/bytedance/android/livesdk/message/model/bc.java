package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: GiftUpdateMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bc extends i {

    @SerializedName("update_type")
    int a;

    public bc() {
        this.type = MessageType.GIFT_UPDATE;
    }

    public int a() {
        return this.a;
    }
}
