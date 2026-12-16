package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PKIconBubble;
import com.google.gson.annotations.SerializedName;

/* compiled from: LinkMicPKIconBubbleMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cc extends i {

    @SerializedName("bubble_info")
    public PKIconBubble a;

    public cc() {
        this.type = MessageType.LINK_MIC_PK_ICON_BUBBLE;
    }
}
