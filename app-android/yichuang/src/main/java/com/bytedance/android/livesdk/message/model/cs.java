package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: NobleEnterLeaveMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cs extends i {

    @SerializedName("noble_count")
    long a;

    public cs() {
        this.type = MessageType.NOBLE_ENTER_LEAVE_MESSAGE;
    }
}
