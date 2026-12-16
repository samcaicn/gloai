package com.bytedance.android.live.base.model.shopping;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class SkuInfo {

    @SerializedName("coupon_price")
    public long couponPrice;

    @SerializedName("price")
    public long price;

    @SerializedName("sku_id")
    public String skuId;

    @SerializedName("stock_num")
    public long stockNum;

    public String getSkuId() {
        return this.skuId;
    }

    public void setSkuId(String str) {
        this.skuId = str;
    }

    public long getStockNum() {
        return this.stockNum;
    }

    public void setStockNum(long j) {
        this.stockNum = j;
    }

    public long getPrice() {
        return this.price;
    }

    public void setPrice(long j) {
        this.price = j;
    }

    public long getCouponPrice() {
        return this.couponPrice;
    }

    public void setCouponPrice(long j) {
        this.couponPrice = j;
    }
}
