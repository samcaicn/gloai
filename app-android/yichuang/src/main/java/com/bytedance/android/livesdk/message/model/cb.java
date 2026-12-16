package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: LinkMicOfficialChannelNotifyMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cb extends i {

    @SerializedName("type")
    public int a;

    @SerializedName("toast_msg")
    public String b;

    public cb() {
        this.type = MessageType.LINKMIC_CHANNEL_NOTIFY;
    }
}
