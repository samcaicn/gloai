package com.bytedance.android.live.base.model.shopping;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class UpdatedCouponInfo {

    @SerializedName("coupon_applet")
    public String couponApplet;

    @SerializedName("coupon_meta_id")
    public String couponMetaId;

    @SerializedName("coupon_url")
    public String couponUrl;

    @SerializedName("is_valid")
    public boolean isValid;

    @SerializedName("tag")
    public String tag;

    public String getCouponMetaId() {
        return this.couponMetaId;
    }

    public void setCouponMetaId(String str) {
        this.couponMetaId = str;
    }

    public String getTag() {
        return this.tag;
    }

    public boolean getValid() {
        return this.isValid;
    }

    public void setValid(boolean z) {
        this.isValid = z;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public String getCouponUrl() {
        return this.couponUrl;
    }

    public void setCouponUrl(String str) {
        this.couponUrl = str;
    }

    public String getCouponApplet() {
        return this.couponApplet;
    }

    public void setCouponApplet(String str) {
        this.couponApplet = str;
    }
}
