package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: DouplusIndicatorMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class aj extends i {

    @SerializedName("number")
    int a;

    @SerializedName("status")
    int b;

    public aj() {
        this.type = MessageType.DOU_PLUS_INDICATOR_MESSAGE;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }
}
