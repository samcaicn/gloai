package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: VerificationCodeMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ev extends i {

    @SerializedName("id")
    public long a;

    @SerializedName("duration")
    public long b;

    public ev() {
        this.type = MessageType.VERIFY_CODE_MESSAGE;
    }
}
