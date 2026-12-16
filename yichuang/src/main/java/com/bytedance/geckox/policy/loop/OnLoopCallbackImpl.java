package com.bytedance.geckox.policy.loop;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoPipeline;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.RequestModel;
import com.bytedance.geckox.policy.loop.LoopPolicy;
import com.bytedance.geckox.policy.loop.model.LoopInterval;
import com.bytedance.geckox.utils.ThreadPool;
import com.bytedance.pipeline.Chain;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OnLoopCallbackImpl implements LoopPolicy.OnLoopCallback {
    private GeckoConfig mConfig;
    private LoopInterval.LoopLevel mLevel;

    public OnLoopCallbackImpl(GeckoConfig geckoConfig, LoopInterval.LoopLevel loopLevel) {
        this.mConfig = geckoConfig;
        this.mLevel = loopLevel;
    }

    @Override // com.bytedance.geckox.policy.loop.LoopPolicy.OnLoopCallback
    public void onLoop(int i, Map<String, RequestModel> map) {
        ThreadPool.inst().getDefaultCheckUpdateExecutor().execute(new Runnable(this, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.geckox.policy.loop.OnLoopCallbackImpl.1
            final /* synthetic */ OnLoopCallbackImpl this$0;
            final /* synthetic */ Map val$deployments;

            {
                Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(r4, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$deployments = map2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    GeckoLogger.d(GeckoClient.TAG, "[loop]loop start checkUpdate");
                    Chain<Object> newCombinePipeline = GeckoPipeline.newCombinePipeline(this.this$0.mConfig, this.val$deployments, this.this$0.mLevel, new LoopInterceptorCallbackImpl());
                    newCombinePipeline.setPipelineData(Constants.PipelineBundleKey.REQ_TYPE, 3);
                    newCombinePipeline.proceed(null);
                } catch (Exception e) {
                    GeckoLogger.w(GeckoClient.TAG, "[loop] combine checkUpdate exception", e);
                }
            }
        });
    }
}
