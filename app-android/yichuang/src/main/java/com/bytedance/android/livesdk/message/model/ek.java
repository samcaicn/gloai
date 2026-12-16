package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: TaskRewardToastMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ek extends i {

    @SerializedName("data")
    public ej a;

    public ek() {
        this.type = MessageType.REWARD_TASK_MESSAGE;
    }
}
