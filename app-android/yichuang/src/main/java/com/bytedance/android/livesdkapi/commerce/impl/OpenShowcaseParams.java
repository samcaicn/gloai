package com.bytedance.android.livesdkapi.commerce.impl;

import com.bytedance.android.livesdkapi.commerce.param.IOpenShowcaseParams;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OpenShowcaseParams implements IOpenShowcaseParams {
    private String secUserId;
    private String userId;

    public OpenShowcaseParams(String str, String str2) {
        this.userId = str;
        this.secUserId = str2;
    }

    @Override // com.bytedance.android.livesdkapi.commerce.param.IOpenShowcaseParams
    public String userId() {
        return this.userId;
    }

    @Override // com.bytedance.android.livesdkapi.commerce.param.IOpenShowcaseParams
    public String secUserId() {
        return this.secUserId;
    }
}
