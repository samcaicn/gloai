package com.bytedance.android.live.base.model.shopping;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class UpdatedSkuInfo {

    @SerializedName("coupon_price")
    public long couponPrice;

    @SerializedName("max_price")
    public long maxPrice;

    @SerializedName("min_price")
    public long minPrice;

    @SerializedName("skus")
    public Map<String, SkuInfo> skus;

    @SerializedName("unuse_min_price")
    public long unUseMinPrice;

    public Map<String, SkuInfo> getSkus() {
        return this.skus;
    }

    public void setSkus(Map<String, SkuInfo> map) {
        this.skus = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public long getMinPrice() {
        return this.minPrice;
    }

    public void setMinPrice(long j) {
        this.minPrice = j;
    }

    public long getMaxPrice() {
        return this.maxPrice;
    }

    public void setMaxPrice(long j) {
        this.maxPrice = j;
    }

    public long getUnUseMinPrice() {
        return this.unUseMinPrice;
    }

    public void setUnUseMinPrice(long j) {
        this.unUseMinPrice = j;
    }

    public long getCouponPrice() {
        return this.couponPrice;
    }

    public void setCouponPrice(long j) {
        this.couponPrice = j;
    }
}
