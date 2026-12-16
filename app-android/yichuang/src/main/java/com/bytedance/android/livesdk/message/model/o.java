package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: CarBallShowMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class o extends i {

    @SerializedName("is_show")
    public boolean a;

    public o() {
        this.type = MessageType.CAR_SHOW_MESSAGE;
    }
}
