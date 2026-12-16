package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: GuideMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bf extends i {

    @SerializedName("guide_type")
    long a;

    @SerializedName("gift_id")
    long b;

    @SerializedName("description")
    String c;

    public bf() {
        this.type = MessageType.GUIDE_MESSAGE;
    }

    public long a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }
}
