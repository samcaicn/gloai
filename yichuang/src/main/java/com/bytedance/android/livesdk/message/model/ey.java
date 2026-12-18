package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: XGGoodsOrderMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ey extends i {

    @SerializedName("user")
    User a;

    @SerializedName("goods_order")
    a b;

    /* compiled from: XGGoodsOrderMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("goods_room_order")
        public long a;

        @SerializedName("order_num")
        public long b;

        @SerializedName("order_money")
        public long c;

        @SerializedName("order_id")
        public String d;
    }

    public boolean canText() {
        return true;
    }

    public ey() {
        this.type = MessageType.GOODS_ORDER;
    }

    public User a() {
        return this.a;
    }

    public a b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, ey.class) && getBaseMessage().messageId == ((ey) ZeusTransformUtils.preCheckCast(obj, ey.class, "com.byted.broadcast.lite")).getBaseMessage().messageId;
    }

    public int hashCode() {
        return com.ss.android.a.a.e_.c.a(17, Long.valueOf(getBaseMessage().messageId));
    }
}
