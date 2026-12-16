package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: XGRecommendGoodsMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class fa extends i {

    @SerializedName("rcmd_goods_id")
    long a;

    public fa() {
        this.type = MessageType.RECOMMEND_GOODS;
    }

    public boolean equals(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, fa.class) && getBaseMessage().messageId == ((fa) ZeusTransformUtils.preCheckCast(obj, fa.class, "com.byted.broadcast.lite")).getBaseMessage().messageId;
    }

    public int hashCode() {
        return com.ss.android.a.a.e.c.a(17, Long.valueOf(getBaseMessage().messageId));
    }
}
