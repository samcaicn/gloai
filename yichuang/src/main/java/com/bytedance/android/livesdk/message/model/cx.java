package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: OfficialChannelForAnchorMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cx extends i {

    @SerializedName("start_timestamp")
    public long a;

    @SerializedName("end_timestamp")
    public long b;

    @SerializedName("content")
    public String c;

    @SerializedName(DefaultLivePlayerActivity.ROOM_ID)
    public long d;

    @SerializedName("channel_user")
    public User e;

    public cx() {
        this.type = MessageType.OFFICIAL_CHANNEL_FOR_ANCHOR_MESSAGE;
    }
}
