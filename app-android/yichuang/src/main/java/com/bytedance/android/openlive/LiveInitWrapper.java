package com.bytedance.android.openlive;

import android.util.Log;
import com.bytedance.android.live.base.api.ILiveHostContextParamWrapper;
import com.bytedance.android.live.base.api.ILiveInitCallbackWrapper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveInitWrapper {
    private static volatile boolean hasInit = false;

    public static void init(ILiveHostContextParamWrapper iLiveHostContextParamWrapper, ILiveInitCallbackWrapper iLiveInitCallbackWrapper) {
        Live.INSTANCE.initLivePlugin((ILiveHostContextParamWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveHostContextParamWrapper, ILiveHostContextParamWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ILiveInitCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveInitCallbackWrapper, ILiveInitCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    public static void initWithTransform(ILiveHostContextParamWrapper iLiveHostContextParamWrapper, ILiveInitCallbackWrapper iLiveInitCallbackWrapper, IHostServiceTransformer iHostServiceTransformer) {
        ILiveHostContextParamWrapper iLiveHostContextParamWrapper2 = (ILiveHostContextParamWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveHostContextParamWrapper, ILiveHostContextParamWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILiveInitCallbackWrapper iLiveInitCallbackWrapper2 = (ILiveInitCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveInitCallbackWrapper, ILiveInitCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IHostServiceTransformer iHostServiceTransformer2 = (IHostServiceTransformer) ZeusTransformUtils.wrapperContextForParams(iHostServiceTransformer, IHostServiceTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (hasInit) {
            Log.i("live init", "initWithTransform: has init");
        } else {
            Live.INSTANCE.initLivePlugin(iLiveHostContextParamWrapper2, iLiveInitCallbackWrapper2, iHostServiceTransformer2);
            hasInit = true;
        }
    }
}
