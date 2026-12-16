package com.bytedance.android.livesdkapi.commerce.impl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ECSimplePromotion {
    private String imageUrl;
    private String price;
    private String promotionId;

    public ECSimplePromotion() {
    }

    public ECSimplePromotion(String str, String str2) {
        this.promotionId = str;
        this.imageUrl = str2;
    }

    public String getPromotionId() {
        return this.promotionId;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setPromotionId(String str) {
        this.promotionId = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public String getPrice() {
        return this.price;
    }

    public void setPrice(String str) {
        this.price = str;
    }
}
