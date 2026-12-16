package com.bytedance.android.live.browser.webview.fragment;

import com.bytedance.android.live.browser.H5Service;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;

/* compiled from: TTLiveBrowserFragment_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class o implements b<n> {
    public static void a(n nVar, IPrefetchProcessor iPrefetchProcessor) {
        nVar.z = (IPrefetchProcessor) ZeusTransformUtils.wrapperContextForParams(iPrefetchProcessor, IPrefetchProcessor.class, "com.byted.broadcast.lite");
    }

    public static void a(n nVar, H5Service h5Service) {
        nVar.A = h5Service;
    }

    public static void a(n nVar, IJsBridgeService iJsBridgeService) {
        nVar.B = (IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
    }
}
