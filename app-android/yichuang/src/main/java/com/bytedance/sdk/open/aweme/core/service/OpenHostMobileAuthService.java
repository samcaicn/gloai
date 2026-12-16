package com.bytedance.sdk.open.aweme.core.service;

import com.bytedance.sdk.open.aweme.authorize.model.CarrierObject;
import com.bytedance.sdk.open.aweme.c.d.a;
import com.bytedance.sdk.open.aweme.core.IOpenService;
import com.bytedance.sdk.open.aweme.core.OpenCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface OpenHostMobileAuthService extends IOpenService {
    void fetchCarrierObject(OpenCallback<CarrierObject> openCallback);

    a getHostCustomUiConfig();
}
