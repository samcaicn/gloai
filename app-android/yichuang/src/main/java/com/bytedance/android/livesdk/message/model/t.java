package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: ChijiNoticeMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class t extends i {

    @SerializedName("message_type")
    public int a;

    @SerializedName("banner_url")
    public String b;

    public t() {
        this.type = MessageType.CHIJI_NOTICE_MESSAGE;
    }
}
