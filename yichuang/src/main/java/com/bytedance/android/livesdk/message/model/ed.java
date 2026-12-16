package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* compiled from: RoomUploadCoverMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ed extends i {

    @SerializedName("msg_type")
    long a;

    @SerializedName(IHostAction.BUNDLE_TITLE)
    Text b;

    @SerializedName("content")
    Text c;

    @SerializedName("tips_title")
    Text d;

    @SerializedName("tips_url")
    String e;

    public ed() {
        this.type = MessageType.COVER_MESSAGE;
    }
}
