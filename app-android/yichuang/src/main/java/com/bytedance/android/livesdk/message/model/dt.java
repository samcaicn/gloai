package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.google.gson.annotations.SerializedName;

/* compiled from: RoomBorderMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dt extends i {

    @SerializedName("border_info")
    public RoomBorderInfo a;

    public dt() {
        this.type = MessageType.ROOM_BORDER_MESSAGE;
    }
}
