package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.shopping.LiveCouponActivityData;
import com.bytedance.android.live.base.model.shopping.LiveCouponMeta;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: LiveEcomMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ci extends i {

    @SerializedName("nick_name")
    String b;

    @SerializedName("purchase_cnt")
    long c;

    @SerializedName("text")
    String d;

    @SerializedName("icon")
    String e;

    @SerializedName("meta_id")
    long f;

    @SerializedName("server_time")
    long g;

    @SerializedName("countdown")
    long h;

    @SerializedName("activity_json_str")
    String i;

    @SerializedName("activity_info")
    LiveCouponActivityData k;

    @SerializedName("coupon_meta")
    LiveCouponMeta l;

    @SerializedName("meta_id_str")
    String m;

    @SerializedName("msg_type")
    int a = 0;

    @SerializedName("coupon_type")
    int j = 0;

    public ci() {
        this.type = MessageType.LIVE_ECOM_MESSAGE;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public long c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public String getActivity() {
        return this.i;
    }
}
