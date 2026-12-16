package com.bytedance.android.live.browser;

import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BrowserServiceImpl_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class d implements dagger.b<BrowserServiceImpl> {
    public static void a(BrowserServiceImpl browserServiceImpl, IPrefetchProcessor iPrefetchProcessor) {
        browserServiceImpl.setPrefetchProcessor((IPrefetchProcessor) ZeusTransformUtils.wrapperContextForParams(iPrefetchProcessor, IPrefetchProcessor.class, "com.byted.broadcast.lite"));
    }

    public static void a(BrowserServiceImpl browserServiceImpl, IJsBridgeService iJsBridgeService) {
        browserServiceImpl.setJsBridgeService((IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite"));
    }

    public static void a(BrowserServiceImpl browserServiceImpl, IH5Service iH5Service) {
        browserServiceImpl.setH5Service((IH5Service) ZeusTransformUtils.wrapperContextForParams(iH5Service, IH5Service.class, "com.byted.broadcast.lite"));
    }

    public static void a(BrowserServiceImpl browserServiceImpl, ILynxService iLynxService) {
        browserServiceImpl.setLynxService((ILynxService) ZeusTransformUtils.wrapperContextForParams(iLynxService, ILynxService.class, "com.byted.broadcast.lite"));
    }
}
