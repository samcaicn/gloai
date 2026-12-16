package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: QuizChangeMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dh extends i {

    @SerializedName("quiz_change_data")
    List<Object> a;

    public dh() {
        this.type = MessageType.QUIZ_CHANGE_MESSAGE;
    }
}
