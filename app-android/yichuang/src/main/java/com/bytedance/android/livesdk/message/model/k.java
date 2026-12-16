package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: BeginnerGuideMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class k extends i {

    @SerializedName("message_type")
    public int a;

    public k() {
        this.type = MessageType.BEGINNER_GUIDE_MESSAGE;
    }
}
