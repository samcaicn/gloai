package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.message.model.dr;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ChatGuidanceResult {

    @SerializedName("message")
    private dr message;

    public dr getMessage() {
        return this.message;
    }

    @SerializedName("message")
    public void setMessage(dr drVar) {
        this.message = drVar;
    }
}
