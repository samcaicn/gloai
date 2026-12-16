package com.bytedance.android.livesdkapi.commerce.impl;

import com.bytedance.android.livesdkapi.commerce.param.IInitParams;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ECInitParams implements IInitParams {
    private String secUid;
    private String uid;

    public ECInitParams(String str, String str2) {
        this.uid = str;
        this.secUid = str2;
    }

    @Override // com.bytedance.android.livesdkapi.commerce.param.IInitParams
    public String getUid() {
        return this.uid;
    }

    @Override // com.bytedance.android.livesdkapi.commerce.param.IInitParams
    public String getSecUid() {
        return this.secUid;
    }
}
