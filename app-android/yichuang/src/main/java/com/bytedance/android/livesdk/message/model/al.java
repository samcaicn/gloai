package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: DutyGiftMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class al extends i {

    @SerializedName("speedy_gift_id")
    public int a;

    @SerializedName("target_score")
    public int b;

    @SerializedName("stage_count")
    public int c;

    @SerializedName("status")
    public int d;

    @SerializedName("score")
    public int e;

    @SerializedName("contribute_most")
    public User f;

    @SerializedName("duty_id")
    public long g;

    public al() {
        this.type = MessageType.DUTY_GIFT_MESSAGE;
    }
}
