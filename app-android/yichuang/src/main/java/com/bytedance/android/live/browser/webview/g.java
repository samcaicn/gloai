package com.bytedance.android.live.browser.webview;

import com.bytedance.android.live.browser.IJsBridgeService;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SSWebView_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class g implements dagger.b<SSWebView> {
    public static void a(SSWebView sSWebView, IJsBridgeService iJsBridgeService) {
        sSWebView.jsBridgeService = (IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
    }
}
