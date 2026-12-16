package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* compiled from: FontModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class p {

    @SerializedName("name")
    public String a;

    @SerializedName("font")
    public ImageModel b;

    public static p a() {
        p pVar = new p();
        pVar.a = "";
        pVar.b = null;
        return pVar;
    }
}
