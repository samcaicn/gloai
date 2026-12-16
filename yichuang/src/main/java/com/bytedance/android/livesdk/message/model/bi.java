package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: InRoomBannerRefreshMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bi extends i {

    @SerializedName("max_delay_seconds")
    public int a;

    @SerializedName("position")
    public int b;

    public bi() {
        this.type = MessageType.IN_ROOM_BANNER_REFRESH_MESSAGE;
    }
}
