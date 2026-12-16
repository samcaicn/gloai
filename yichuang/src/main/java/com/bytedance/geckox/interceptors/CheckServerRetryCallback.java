package com.bytedance.geckox.interceptors;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.policy.request.RetryRequestPolicy;
import com.bytedance.geckox.utils.ThreadPool;
import com.bytedance.pipeline.Chain;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CheckServerRetryCallback implements RetryRequestPolicy.OnRetryCallback {
    private Chain mChain;
    private Executor mExecutor;

    public CheckServerRetryCallback(Executor executor, Chain chain) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mExecutor = executor2;
        this.mChain = chain2;
    }

    @Override // com.bytedance.geckox.policy.request.RetryRequestPolicy.OnRetryCallback
    public void onRetry() {
        if (this.mChain == null) {
            return;
        }
        if (this.mExecutor == null) {
            this.mExecutor = ThreadPool.inst().getDefaultCheckUpdateExecutor();
        }
        this.mExecutor.execute(new Runnable() { // from class: com.bytedance.geckox.interceptors.CheckServerRetryCallback.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    GeckoLogger.d(GeckoClient.TAG, "check request retry start");
                    CheckServerRetryCallback.this.mChain.setPipelineData(Constants.PipelineBundleKey.REQ_TYPE, 2);
                    CheckServerRetryCallback.this.mChain.restart();
                } catch (Exception unused) {
                    GeckoLogger.d(GeckoClient.TAG, "check request retry failed");
                }
            }
        });
    }
}
