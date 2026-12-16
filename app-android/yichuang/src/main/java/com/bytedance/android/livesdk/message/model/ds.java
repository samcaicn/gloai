package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: RoomAuthMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ds extends i {

    @SerializedName("show_user_card")
    public boolean a;

    public ds() {
        this.type = MessageType.ROOM_AUTH_MESSAGE;
    }

    public boolean a() {
        return this.a;
    }
}
