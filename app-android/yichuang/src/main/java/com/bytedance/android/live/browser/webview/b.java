package com.bytedance.android.live.browser.webview;

import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FullScreenWebPageBuilder_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b implements dagger.b<FullScreenWebPageBuilder> {
    public static void a(FullScreenWebPageBuilder fullScreenWebPageBuilder, IPrefetchProcessor iPrefetchProcessor) {
        fullScreenWebPageBuilder.a((IPrefetchProcessor) ZeusTransformUtils.wrapperContextForParams(iPrefetchProcessor, IPrefetchProcessor.class, "com.byted.broadcast.lite"));
    }
}
