package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: BindingGiftMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class l extends i implements com.bytedance.android.livesdk.message.d {

    @SerializedName("msg")
    public bb a;

    @Override // com.bytedance.android.livesdk.message.d
    public boolean b() {
        return false;
    }

    public l() {
        this.type = MessageType.BINDING_GIFT_MESSAGE;
    }

    @Override // com.bytedance.android.livesdk.message.d
    public ba a() {
        bb bbVar = this.a;
        if (bbVar != null) {
            return bbVar.a();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.message.d
    public String c() {
        bb bbVar = this.a;
        return bbVar != null ? bbVar.c() : "";
    }
}
