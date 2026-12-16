package com.bytedance.android.livesdk.performance;

import com.bytedance.android.livehostapi.platform.depend.BlockMonitorCallback;
import com.bytedance.android.livehostapi.platform.depend.FpsMonitorCallback;
import com.bytedance.android.livesdkapi.performance.IStallCallback;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: StallCallbackWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class n implements BlockMonitorCallback, FpsMonitorCallback {
    private IStallCallback a;

    public n(IStallCallback iStallCallback) {
        this.a = (IStallCallback) ZeusTransformUtils.wrapperContextForParams(iStallCallback, IStallCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void onDataReady(long j, int i, long j2) {
        IStallCallback iStallCallback = this.a;
        if (iStallCallback != null) {
            iStallCallback.onBlockReady(j, i, j2);
        }
    }

    public void onDataReady(double d, JSONObject jSONObject) {
        IStallCallback iStallCallback = this.a;
        if (iStallCallback != null) {
            iStallCallback.onFpsReady(d, jSONObject);
        }
    }
}
