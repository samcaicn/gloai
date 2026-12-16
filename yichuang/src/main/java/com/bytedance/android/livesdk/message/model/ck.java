package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: LiveStreamControlMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ck extends i {

    @SerializedName("control_params")
    String a;

    public ck() {
        this.type = MessageType.STREAM_CONTROL_MESSAGE;
    }

    public String a() {
        return this.a;
    }
}
