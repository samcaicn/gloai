package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: QuizResultMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dj extends i {

    @SerializedName("quiz_result")
    di a;

    public dj() {
        this.type = MessageType.QUIZ_RESULT_MESSAGE;
    }
}
