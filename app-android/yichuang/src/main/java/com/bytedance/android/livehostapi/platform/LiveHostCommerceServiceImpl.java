package com.bytedance.android.livehostapi.platform;

import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.commerce.LiveECCommerce;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveHostCommerceServiceImpl {
    public static void registerLiveHostCommerceService() {
        IHostCommerceServiceLive commerceInstanceWithReflect = LiveECCommerce.getCommerceInstanceWithReflect();
        if (commerceInstanceWithReflect != null) {
            e.a((Class<IHostCommerceServiceLive>) IHostCommerceServiceLive.class, commerceInstanceWithReflect);
        }
    }
}
