package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: FollowGuideMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ap extends i {

    @SerializedName("duration")
    public long a = 4000;

    @SerializedName("content")
    String b;

    @SerializedName("avatarUrl")
    ImageModel c;

    @SerializedName("giftId")
    public long d;

    @SerializedName("hourRankInfo")
    public String e;

    @SerializedName("popupReason")
    public String f;

    public ap() {
        this.type = MessageType.FOLLOW_GUIDE;
    }

    public String a() {
        return this.b;
    }

    public void a(String str) {
        this.b = str;
    }

    public ImageModel b() {
        return this.c;
    }

    public String c() {
        String str = this.f;
        return str == null ? "no_reason_from_server" : str;
    }

    public boolean canText() {
        return !StringUtils.isEmpty(this.b);
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }
}
