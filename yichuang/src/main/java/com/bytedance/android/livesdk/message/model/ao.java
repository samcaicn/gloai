package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: FansclubReviewMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ao extends i {

    @SerializedName("action")
    public int a;

    @SerializedName("content")
    public String b;

    public ao() {
        setType(MessageType.FANS_CLUB_REVIEW);
    }
}
