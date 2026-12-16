package com.bytedance.android.live.browser.webview.fragment;

import com.bytedance.android.live.browser.H5Service;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;

/* compiled from: SimpleBrowserFragment_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class m implements b<l> {
    public static void a(l lVar, IPrefetchProcessor iPrefetchProcessor) {
        lVar.z = (IPrefetchProcessor) ZeusTransformUtils.wrapperContextForParams(iPrefetchProcessor, IPrefetchProcessor.class, "com.byted.broadcast.lite");
    }

    public static void a(l lVar, H5Service h5Service) {
        lVar.A = h5Service;
    }

    public static void a(l lVar, IJsBridgeService iJsBridgeService) {
        lVar.B = (IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
    }
}
