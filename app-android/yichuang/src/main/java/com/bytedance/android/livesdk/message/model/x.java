package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: CommonPopupMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class x extends i {

    @SerializedName("schema_url")
    public String a;

    @SerializedName("anchor_pop_up")
    public boolean b;

    public x() {
        this.type = MessageType.COMMON_POPUP_MESSAGE;
    }
}
