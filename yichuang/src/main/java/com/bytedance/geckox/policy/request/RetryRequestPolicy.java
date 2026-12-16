package com.bytedance.geckox.policy.request;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.task.HandlerTask;
import com.bytedance.geckox.task.HandlerTimerTaskManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RetryRequestPolicy implements RequestPolicy {
    private AtomicBoolean isRetryRequest;
    private String mChannelSortedStr;
    private boolean mEnableRetry;
    private OnRetryCallback mOnRetryCallback;
    private static ConcurrentHashMap<String, Long> pendingRetryRequest = new ConcurrentHashMap<>();
    private static AtomicLong lastFailTime = new AtomicLong(System.currentTimeMillis());

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface OnRetryCallback {
        void onRetry();
    }

    @Override // com.bytedance.geckox.policy.request.RequestPolicy
    public boolean isInterceptRequest() {
        return false;
    }

    @Override // com.bytedance.geckox.policy.request.RequestPolicy
    public void requestSuccess() {
    }

    public RetryRequestPolicy(boolean z, boolean z2, String str, OnRetryCallback onRetryCallback) {
        OnRetryCallback onRetryCallback2 = (OnRetryCallback) ZeusTransformUtils.wrapperContextForParams(onRetryCallback, OnRetryCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.isRetryRequest = new AtomicBoolean(z);
        this.mEnableRetry = z2;
        this.mChannelSortedStr = str;
        this.mOnRetryCallback = onRetryCallback2;
    }

    @Override // com.bytedance.geckox.policy.request.RequestPolicy
    public void prepareRequest() throws Exception {
        if (!this.isRetryRequest.get() && pendingRetryRequest.containsKey(this.mChannelSortedStr)) {
            pendingRetryRequest.remove(this.mChannelSortedStr, Long.valueOf(((Long) ZeusTransformUtils.preCheckCast(pendingRetryRequest.get(this.mChannelSortedStr), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue()));
        } else if (this.isRetryRequest.get()) {
            pendingRetryRequest.remove(this.mChannelSortedStr);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Long] */
    @Override // com.bytedance.geckox.policy.request.RequestPolicy
    public void requestFail() {
        if (!this.isRetryRequest.get() && this.mEnableRetry && System.currentTimeMillis() - lastFailTime.get() <= 1800000) {
            RetryTimerTask retryTimerTask = new RetryTimerTask();
            long currentTimeMillis = System.currentTimeMillis();
            retryTimerTask.data = Long.valueOf(currentTimeMillis);
            HandlerTimerTaskManager.inst().schedule(retryTimerTask, 60000L);
            pendingRetryRequest.put(this.mChannelSortedStr, Long.valueOf(currentTimeMillis));
            GeckoLogger.d(GeckoClient.TAG, this.mChannelSortedStr + ">>gecko update request retry hit", null);
            return;
        }
        if (this.isRetryRequest.get()) {
            lastFailTime.set(System.currentTimeMillis());
        }
    }

    public void setRetryRequest(boolean z) {
        this.isRetryRequest.set(z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class RetryTimerTask extends HandlerTask<Long> {
        @Override // com.bytedance.geckox.task.HandlerTask
        public int taskType() {
            return 1;
        }

        private RetryTimerTask() {
        }

        @Override // com.bytedance.geckox.task.HandlerTask
        public void execute() {
            if (RetryRequestPolicy.pendingRetryRequest.contains(Long.valueOf(((Long) ZeusTransformUtils.preCheckCast(this.data, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue())) && RetryRequestPolicy.this.mOnRetryCallback != null) {
                RetryRequestPolicy.this.mOnRetryCallback.onRetry();
            }
        }
    }
}
