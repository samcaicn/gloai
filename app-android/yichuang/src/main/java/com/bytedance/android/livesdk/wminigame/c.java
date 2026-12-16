package com.bytedance.android.livesdk.wminigame;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;

/* compiled from: WMiniGameProvider_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class c implements b<WMiniGameProvider> {
    public static void a(WMiniGameProvider wMiniGameProvider, IWMiniGameService iWMiniGameService) {
        wMiniGameProvider.a((IWMiniGameService) ZeusTransformUtils.wrapperContextForParams(iWMiniGameService, IWMiniGameService.class, "com.byted.broadcast.lite"));
    }
}
