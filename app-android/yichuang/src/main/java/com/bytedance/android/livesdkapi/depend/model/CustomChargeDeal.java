package com.bytedance.android.livesdkapi.depend.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CustomChargeDeal extends ChargeDeal {

    @SerializedName("coupon_id")
    private String couponId;
    private long customPrice;

    @SerializedName("price_min")
    private int minPrice = 0;

    @SerializedName("price_max")
    private int maxPrice = 0;

    @SerializedName("diamond_count_rate")
    private float diamondCountRate = 0.0f;

    public int getMinPrice() {
        return this.minPrice;
    }

    public void setMinPrice(int i) {
        this.minPrice = i;
    }

    public int getMaxPrice() {
        return this.maxPrice;
    }

    public void setMaxPrice(int i) {
        this.maxPrice = i;
    }

    public float getDiamondCountRate() {
        return this.diamondCountRate;
    }

    public void setDiamondCountRate(float f) {
        this.diamondCountRate = f;
    }

    public String getCouponId() {
        return this.couponId;
    }

    public void setCouponId(String str) {
        this.couponId = str;
    }

    public long getCustomPrice() {
        return this.customPrice;
    }

    public void setCustomPrice(long j) {
        this.customPrice = j;
    }
}
