package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: XGRecommendCouponMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ez extends i {

    @SerializedName("rcmd_coupon_id")
    long a;

    public ez() {
        this.type = MessageType.RECOMMEND_COUPON;
    }

    public boolean equals(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, ez.class) && getBaseMessage().messageId == ((ez) ZeusTransformUtils.preCheckCast(obj, ez.class, "com.byted.broadcast.lite")).getBaseMessage().messageId;
    }

    public int hashCode() {
        return com.ss.android.a.a.e.c.a(17, Long.valueOf(getBaseMessage().messageId));
    }
}
