package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: RoomVerifyMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ef extends i {

    @SerializedName("action")
    public int a = 0;

    @SerializedName("content")
    public String b;

    public ef() {
        setType(MessageType.ROOM_VERIFY);
    }
}
