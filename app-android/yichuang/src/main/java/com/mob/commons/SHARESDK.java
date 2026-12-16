package com.mob.commons;

import cn.sharesdk.framework.ShareSDK;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SHARESDK implements MobProduct {
    private void initBusiness() {
        try {
            cn.sharesdk.framework.d.a();
        } catch (Throwable unused) {
        }
    }

    @Override // com.mob.commons.MobProduct
    public String getProductTag() {
        initBusiness();
        return "SHARESDK";
    }

    @Override // com.mob.commons.MobProduct
    public int getSdkver() {
        initBusiness();
        return ShareSDK.SDK_VERSION_CODE;
    }
}
