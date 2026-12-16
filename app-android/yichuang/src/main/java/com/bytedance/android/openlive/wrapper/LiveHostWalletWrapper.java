package com.bytedance.android.openlive.wrapper;

import com.bytedance.android.live.base.api.ILiveHostContextParamWrapper;
import com.bytedance.android.livehostapi.wrap.AbsHostWallet;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveHostWalletWrapper extends AbsHostWallet {
    private ILiveHostContextParamWrapper param;

    public LiveHostWalletWrapper(ILiveHostContextParamWrapper iLiveHostContextParamWrapper) {
        this.param = (ILiveHostContextParamWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveHostContextParamWrapper, ILiveHostContextParamWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getCJAppId() {
        return this.param.getCJAppId();
    }

    public String getCJMerchantId() {
        return this.param.getCJMerchantId();
    }
}
