package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: UserStatsMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class eu extends i {

    @SerializedName("content")
    String a;

    @SerializedName("user_id")
    String b;

    @SerializedName("action_type")
    long c;

    public eu() {
        this.type = MessageType.USER_STATS;
    }

    public String a() {
        return this.b;
    }

    public long b() {
        return this.c;
    }
}
