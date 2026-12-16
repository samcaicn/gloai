package com.bytedance.android.live.browser.webview.fragment;

import com.bytedance.android.live.browser.H5Service;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.ILynxService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;

/* compiled from: WebDialogFragment_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class s implements b<r> {
    public static void a(r rVar, H5Service h5Service) {
        rVar.d = h5Service;
    }

    public static void a(r rVar, ILynxService iLynxService) {
        rVar.e = (ILynxService) ZeusTransformUtils.wrapperContextForParams(iLynxService, ILynxService.class, "com.byted.broadcast.lite");
    }

    public static void a(r rVar, IJsBridgeService iJsBridgeService) {
        rVar.f = (IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
    }
}
