package com.bytedance.android.live.browser.jsbridge.prefetch;

import com.bytedance.android.live.browser.ILynxService;
import com.bytedance.android.live.browser.jsbridge.IPrefetchConfigProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;
import java.util.Set;

/* compiled from: LivePrefetchProcessor_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class c implements b<LivePrefetchProcessor> {
    public static void a(LivePrefetchProcessor livePrefetchProcessor, Set<IPrefetchConfigProvider> set) {
        livePrefetchProcessor.f2581a = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
    }

    public static void a(LivePrefetchProcessor livePrefetchProcessor, ILynxService iLynxService) {
        livePrefetchProcessor.f2582b = (ILynxService) ZeusTransformUtils.wrapperContextForParams(iLynxService, ILynxService.class, "com.byted.broadcast.lite");
    }
}
