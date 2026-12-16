package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: RoomHotSpotMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dv extends i {

    @SerializedName("hot_sentence_info")
    public String a;

    public dv() {
        this.type = MessageType.ROOM_HOTSPOT_MESSAGE;
    }
}
