package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: OfficialChannelForUserMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cy extends i {

    @SerializedName("start_timestamp")
    public long a;

    @SerializedName("end_timestamp")
    public long b;

    @SerializedName("max_enter_time")
    public long c;

    @SerializedName(DefaultLivePlayerActivity.ROOM_ID)
    public long d;

    public cy() {
        this.type = MessageType.OFFICIAL_CHANNEL_FOR_USER_MESSAGE;
    }
}
