package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: BannerUpdateMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h extends i {

    @SerializedName("data")
    public com.bytedance.android.livesdk.chatroom.model.i a;

    public h() {
        this.type = MessageType.BANNER_UPDATE;
    }
}
