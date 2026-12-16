package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* compiled from: QuizStartMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dk extends i {

    @SerializedName("display_text")
    Text a;

    public dk() {
        this.type = MessageType.QUIZ_START_MESSAGE;
    }
}
