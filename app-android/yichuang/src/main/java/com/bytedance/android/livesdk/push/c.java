package com.bytedance.android.livesdk.push;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PushProvider_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c implements dagger.b<PushProvider> {
    public static void a(PushProvider pushProvider, ILivePushWrapper iLivePushWrapper) {
        pushProvider.a((ILivePushWrapper) ZeusTransformUtils.wrapperContextForParams(iLivePushWrapper, ILivePushWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
