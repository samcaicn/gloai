package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: TurntableBurstMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class eq extends i {

    @SerializedName("burst_time_remain_seconds")
    long a;

    @SerializedName("multiple")
    long b;

    @SerializedName("property_icon")
    ImageModel c;

    @SerializedName("property_definition_id")
    long d;

    public eq() {
        this.type = MessageType.TURN_TABLE_BURST_V2;
    }

    public long a() {
        return this.a;
    }

    @SerializedName("burst_time_remain_seconds")
    public void a(long j) {
        this.a = j;
    }

    public long b() {
        return this.b;
    }

    public ImageModel c() {
        return this.c;
    }

    public long d() {
        return this.d;
    }
}
