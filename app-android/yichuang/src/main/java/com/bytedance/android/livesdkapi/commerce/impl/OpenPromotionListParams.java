package com.bytedance.android.livesdkapi.commerce.impl;

import com.bytedance.android.livesdkapi.commerce.param.IOpenPromotionListParams;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OpenPromotionListParams implements IOpenPromotionListParams {
    private String couponId;
    private String entryName;

    public OpenPromotionListParams(String str, String str2) {
        this.couponId = str;
        this.entryName = str2;
    }

    @Override // com.bytedance.android.livesdkapi.commerce.param.IOpenPromotionListParams
    public String getCouponId() {
        return this.couponId;
    }

    @Override // com.bytedance.android.livesdkapi.commerce.param.IOpenPromotionListParams
    public String entryName() {
        return this.entryName;
    }
}
