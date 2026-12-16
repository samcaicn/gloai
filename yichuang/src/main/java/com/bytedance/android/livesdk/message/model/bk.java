package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: LikeMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bk extends ae {

    @SerializedName("total")
    public int d;

    @SerializedName("count")
    public int e;

    public bk() {
        this.type = MessageType.LIKE_MESSAGE;
    }
}
