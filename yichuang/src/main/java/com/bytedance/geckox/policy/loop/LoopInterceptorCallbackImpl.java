package com.bytedance.geckox.policy.loop;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.pipeline.InterceptorCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LoopInterceptorCallbackImpl implements InterceptorCallback {
    @Override // com.bytedance.pipeline.InterceptorCallback
    public void onInterceptorFail() {
    }

    @Override // com.bytedance.pipeline.InterceptorCallback
    public void onInterceptorSuccess(Object obj) {
        if (obj == null || GeckoGlobalManager.inst().getGlobalSettings() != null) {
            return;
        }
        LoopManager.inst().setLoopInterval((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
