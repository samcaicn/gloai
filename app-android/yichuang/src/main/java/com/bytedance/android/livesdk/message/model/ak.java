package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: DriveGiftMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ak extends i {

    @SerializedName("new_count")
    long a;

    @SerializedName("popup_url")
    String b;

    public ak() {
        this.type = MessageType.DRIVE_GIFT_MESSAGE;
    }

    public Long a() {
        return Long.valueOf(this.a);
    }

    public String b() {
        return this.b;
    }
}
