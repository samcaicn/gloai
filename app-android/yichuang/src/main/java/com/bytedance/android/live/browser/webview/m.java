package com.bytedance.android.live.browser.webview;

import com.bytedance.android.live.browser.H5Service;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: WebViewRecord_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class m implements dagger.b<WebViewRecord> {
    public static void a(WebViewRecord webViewRecord, H5Service h5Service) {
        webViewRecord.a(h5Service);
    }

    public static void a(WebViewRecord webViewRecord, IJsBridgeService iJsBridgeService) {
        webViewRecord.a((IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite"));
    }

    public static void a(WebViewRecord webViewRecord, IPrefetchProcessor iPrefetchProcessor) {
        webViewRecord.a((IPrefetchProcessor) ZeusTransformUtils.wrapperContextForParams(iPrefetchProcessor, IPrefetchProcessor.class, "com.byted.broadcast.lite"));
    }
}
