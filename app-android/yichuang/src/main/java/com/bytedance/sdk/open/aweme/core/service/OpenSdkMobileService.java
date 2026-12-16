package com.bytedance.sdk.open.aweme.core.service;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.c.b;
import com.bytedance.sdk.open.aweme.core.IOpenService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface OpenSdkMobileService extends IOpenService {
    boolean authMobile(Activity activity, String str, Authorization.Request request, b bVar);

    void init(Context context);
}
