package com.bytedance.android.openlive.wrapper;

import com.bytedance.android.live.base.api.ILiveHostActionParamWrapper;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveDouPlusWrapper extends ILiveDouPlusService.DEFAULT {
    ILiveHostActionParamWrapper param;

    public LiveDouPlusWrapper(ILiveHostActionParamWrapper iLiveHostActionParamWrapper) {
        this.param = (ILiveHostActionParamWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveHostActionParamWrapper, ILiveHostActionParamWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService.DEFAULT, com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public void logEvent(boolean z, String str, String str2, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILiveHostActionParamWrapper iLiveHostActionParamWrapper = this.param;
        if (iLiveHostActionParamWrapper != null) {
            iLiveHostActionParamWrapper.logEvent(z, str, str2, map2);
        } else {
            super.logEvent(z, str, str2, map2);
        }
    }
}
