package com.bytedance.geckox.policy.request;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.statistic.model.CheckUpdateData;
import com.bytedance.pipeline.exception.RequestInterceptException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ThrottleRequestPolicy implements RequestPolicy {
    private static ConcurrentHashMap<String, Long> updateIntervalMap = new ConcurrentHashMap<>();
    private String mChannelSortedStr;
    private boolean mEnableThrottle;
    private CheckUpdateData mMonitorData;

    @Override // com.bytedance.geckox.policy.request.RequestPolicy
    public boolean isInterceptRequest() {
        return false;
    }

    @Override // com.bytedance.geckox.policy.request.RequestPolicy
    public void requestSuccess() {
    }

    public ThrottleRequestPolicy(boolean z, String str, CheckUpdateData checkUpdateData) {
        this.mEnableThrottle = z;
        this.mChannelSortedStr = str;
        this.mMonitorData = checkUpdateData;
    }

    @Override // com.bytedance.geckox.policy.request.RequestPolicy
    public void prepareRequest() throws Exception {
        if (this.mEnableThrottle) {
            if (!updateIntervalMap.containsKey(this.mChannelSortedStr)) {
                updateIntervalMap.put(this.mChannelSortedStr, Long.valueOf(System.currentTimeMillis()));
                return;
            }
            if (System.currentTimeMillis() - ((Long) ZeusTransformUtils.preCheckCast(updateIntervalMap.get(this.mChannelSortedStr), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() <= Constants.CHECK_UPDATE_CHANNEL_INTERVAL) {
                GeckoLogger.d(GeckoClient.TAG, this.mChannelSortedStr + ":gecko update request control-throttle hit", null);
                this.mMonitorData.isIntercept = 1;
                this.mMonitorData.errCode = 600;
                throw new RequestInterceptException(600, "repeat gecko update request", new Throwable("Only one request with the same parameters is allowed in 600s"));
            }
            updateIntervalMap.put(this.mChannelSortedStr, Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.bytedance.geckox.policy.request.RequestPolicy
    public void requestFail() {
        updateIntervalMap.remove(this.mChannelSortedStr);
    }
}
