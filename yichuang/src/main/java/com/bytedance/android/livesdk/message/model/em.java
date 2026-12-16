package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: ToastMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class em extends i {

    @SerializedName("content")
    String a;

    public em() {
        this.type = MessageType.TOAST_MESSAGE;
    }

    public String a() {
        return this.a;
    }
}
