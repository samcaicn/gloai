package com.bytedance.android.livesdk.openbroadcast;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;

/* compiled from: OpenBroadcastProvider_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c implements b<OpenBroadcastProvider> {
    public static void a(OpenBroadcastProvider openBroadcastProvider, IOpenBroadcast iOpenBroadcast) {
        openBroadcastProvider.a((IOpenBroadcast) ZeusTransformUtils.wrapperContextForParams(iOpenBroadcast, IOpenBroadcast.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
