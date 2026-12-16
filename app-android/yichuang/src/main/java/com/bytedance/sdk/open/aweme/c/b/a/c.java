package com.bytedance.sdk.open.aweme.c.b.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.c.b.a.b;
import com.bytedance.sdk.open.aweme.core.OpenNetworkService;
import com.bytedance.sdk.open.aweme.core.OpenServiceManager;
import com.bytedance.sdk.open.aweme.core.net.OpenHostRequest;
import com.bytedance.sdk.open.aweme.core.net.OpenHostResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements b {
    @Override // com.bytedance.sdk.open.aweme.c.b.a.b
    public OpenHostResponse a(b.a aVar) {
        OpenHostRequest a = ((b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        OpenNetworkService openNetworkService = (OpenNetworkService) ZeusTransformUtils.preCheckCast(OpenServiceManager.getInst().getService(OpenNetworkService.class), OpenNetworkService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (openNetworkService == null) {
            openNetworkService = new com.bytedance.sdk.open.aweme.c.b.b();
        }
        return openNetworkService.newCall(a).execute();
    }
}
