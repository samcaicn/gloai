package com.bytedance.android.livesdkapi;

import android.util.Log;
import com.bytedance.android.live.base.api.ILiveHostContextParamWrapper;
import com.bytedance.android.live.base.api.ILiveInitCallbackWrapper;
import com.bytedance.android.live.base.api.JavaCallsUtils;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TTLiveService {
    private static volatile ITTLiveSDKProxy sLiveSDKProxy;

    public static void setSDKContext(ITTLiveSDKProxy iTTLiveSDKProxy) {
        sLiveSDKProxy = (ITTLiveSDKProxy) ZeusTransformUtils.wrapperContextForParams(iTTLiveSDKProxy, ITTLiveSDKProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static ILiveService getLiveService() {
        if (sLiveSDKProxy == null) {
            return null;
        }
        return sLiveSDKProxy.getLiveService();
    }

    public static void init(ILiveHostContextParamWrapper iLiveHostContextParamWrapper, ILiveInitCallbackWrapper iLiveInitCallbackWrapper) {
        ILiveHostContextParamWrapper iLiveHostContextParamWrapper2 = (ILiveHostContextParamWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveHostContextParamWrapper, ILiveHostContextParamWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILiveInitCallbackWrapper iLiveInitCallbackWrapper2 = (ILiveInitCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveInitCallbackWrapper, ILiveInitCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iLiveInitCallbackWrapper2 == null) {
            iLiveInitCallbackWrapper2 = new ILiveInitCallbackWrapper() { // from class: com.bytedance.android.livesdkapi.TTLiveService.1
                public void onLiveInitFinish() {
                    Log.d("LivePluginService", "live init finished !!!");
                }

                public void onLiveInitFailed(String str) {
                    Log.d("LivePluginService", "live init failed !!!");
                }
            };
        }
        JavaCallsUtils.callStaticMethod("com.bytedance.android.openlive.LiveInitWrapper", "init", new Object[]{iLiveHostContextParamWrapper2, iLiveInitCallbackWrapper2});
    }
}
