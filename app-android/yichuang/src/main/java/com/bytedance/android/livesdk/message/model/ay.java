package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: GameQuizMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ay extends i {

    @SerializedName("prev_status")
    int a;

    @SerializedName("game_quiz_info")
    com.bytedance.android.livesdk.chatroom.model.q b;

    public ay() {
        this.type = MessageType.GAME_QUIZ;
    }

    public com.bytedance.android.livesdk.chatroom.model.q a() {
        return this.b;
    }
}
