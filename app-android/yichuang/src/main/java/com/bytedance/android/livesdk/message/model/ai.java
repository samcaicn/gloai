package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: DouPlusMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ai extends i {

    @SerializedName("promotion")
    public long a;

    public ai() {
        this.type = MessageType.DOU_PLUS_MESSAGE;
    }
}
