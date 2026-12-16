package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialRoomInfo;
import com.google.gson.annotations.SerializedName;

/* compiled from: OfficialRoomMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cz extends i {

    @SerializedName("official_room_info")
    OfficialRoomInfo a;

    public cz() {
        this.type = MessageType.OFFICIAL_ROOM_MESSAGE;
    }

    public OfficialRoomInfo a() {
        return this.a;
    }
}
