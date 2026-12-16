package com.bytedance.android.livesdkapi;

import com.bytedance.android.livesdkapi.service.ISaaSInternalService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveSaaSInternalService {
    private static volatile ITTLiveSDKProxy sLiveSDKProxy;

    public static void setSDKContext(ITTLiveSDKProxy iTTLiveSDKProxy) {
        sLiveSDKProxy = (ITTLiveSDKProxy) ZeusTransformUtils.wrapperContextForParams(iTTLiveSDKProxy, ITTLiveSDKProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static ISaaSInternalService getSaaSInternalService() {
        if (sLiveSDKProxy == null) {
            return null;
        }
        return (ISaaSInternalService) ZeusTransformUtils.preCheckCast(sLiveSDKProxy.getService(ISaaSInternalService.class), ISaaSInternalService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
