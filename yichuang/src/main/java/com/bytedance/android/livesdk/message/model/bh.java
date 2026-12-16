package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* compiled from: InRoomBannerMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bh extends i {

    @SerializedName("extra")
    JsonObject a;

    @SerializedName("position")
    int b = 1;

    public bh() {
        this.type = MessageType.IN_ROOM_BANNER_MESSAGE;
    }

    public JsonObject a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }
}
