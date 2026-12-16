package com.bytedance.android.live.browser;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: H5Service_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class j implements dagger.b<H5Service> {
    public static void a(H5Service h5Service, IJsBridgeService iJsBridgeService) {
        h5Service.f2503a = (IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
    }
}
