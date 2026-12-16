package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: LuckyBoxEndMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cl extends i {

    @SerializedName("box_id")
    long a;

    public cl() {
        setType(MessageType.LUCKY_BOX_END);
    }
}
