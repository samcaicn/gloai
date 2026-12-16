package com.bytedance.geckox.policy.v4;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.GeckoPipeline;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.CheckRequestParamModel;
import com.bytedance.geckox.model.DeploymentModelV4;
import com.bytedance.geckox.model.RequestModel;
import com.bytedance.geckox.policy.loop.LoopInterceptorCallbackImpl;
import com.bytedance.geckox.policy.loop.LoopManager;
import com.bytedance.geckox.task.HandlerTask;
import com.bytedance.geckox.task.HandlerTimerTaskManager;
import com.bytedance.geckox.utils.ThreadPool;
import com.bytedance.pipeline.Chain;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class V4CheckUpdateRequestManager {
    protected static final String ACCESS_KEY_SEPARATOR = "-";
    private static final int DEFAULT_COMBINE_DELAY = 2;
    private static final int DELAY_UNIT = 1000;
    protected static final String FROM_PREFIX = "sync";
    private Map<String, RequestModel> deployments;
    private GeckoConfig mConfig;
    private Map<GeckoUpdateListener, Set<String>> mGeckoUpdateListeners;
    private AtomicBoolean mIsQueueFinish;
    private AtomicBoolean mIsStarted;
    private AtomicInteger mRequestFrom;

    static /* synthetic */ Map access$302(V4CheckUpdateRequestManager v4CheckUpdateRequestManager, Map map) {
        Map<String, RequestModel> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        v4CheckUpdateRequestManager.deployments = map2;
        return map2;
    }

    static /* synthetic */ Map access$402(V4CheckUpdateRequestManager v4CheckUpdateRequestManager, Map map) {
        Map<GeckoUpdateListener, Set<String>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        v4CheckUpdateRequestManager.mGeckoUpdateListeners = map2;
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class SingletonHolder {
        private static V4CheckUpdateRequestManager instance = new V4CheckUpdateRequestManager();

        private SingletonHolder() {
        }
    }

    public static V4CheckUpdateRequestManager inst() {
        return SingletonHolder.instance;
    }

    private V4CheckUpdateRequestManager() {
        this.mRequestFrom = new AtomicInteger(0);
        this.mIsStarted = new AtomicBoolean(false);
        this.mIsQueueFinish = new AtomicBoolean(false);
        this.deployments = new ConcurrentHashMap();
        this.mGeckoUpdateListeners = new ConcurrentHashMap();
    }

    private void sendCombineCheckMessage() {
        HandlerTimerTaskManager.inst().schedule(new V4TimerTask(), 2000L);
        GeckoLogger.d(GeckoClient.TAG, "v4 check update delay default");
    }

    public void init(GeckoConfig geckoConfig) {
        if (this.mConfig == null) {
            this.mConfig = geckoConfig;
        }
        GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
        if (globalConfig != null) {
            this.mConfig.setAppId(globalConfig.getAppId());
            this.mConfig.setNetWork(globalConfig.getNetWork());
        }
    }

    public void enqueueRequest(GeckoClient geckoClient, Map<String, CheckRequestParamModel> map, OptionCheckUpdateParams optionCheckUpdateParams) {
        String str;
        String str2;
        boolean z;
        String str3 = BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME;
        Map<String, CheckRequestParamModel> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.mIsQueueFinish.get()) {
            geckoClient.checkUpdateMulti(map2, optionCheckUpdateParams);
            return;
        }
        if (this.mIsStarted.compareAndSet(false, true)) {
            sendCombineCheckMessage();
        }
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        Map<String, Map<String, Object>> customParam = optionCheckUpdateParams.getCustomParam();
        Set<String> keySet = map2.keySet();
        HashSet hashSet = new HashSet();
        Iterator<String> it = keySet.iterator();
        String str4 = FROM_PREFIX + this.mRequestFrom.incrementAndGet();
        while (it.hasNext()) {
            String str5 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, str3);
            hashSet.add(str5 + "-" + str4);
            CheckRequestParamModel checkRequestParamModel = (CheckRequestParamModel) ZeusTransformUtils.preCheckCast(map2.get(str5), CheckRequestParamModel.class, str3);
            RequestModel deployment = getDeployment(str5);
            String group = checkRequestParamModel.getGroup();
            if (!TextUtils.isEmpty(group) && !Constants.DEFAULT_GROUP.equals(group)) {
                Iterator<?> it2 = deployment.getDeployment().getGroupName().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    } else if (((DeploymentModelV4.V4Group) ZeusTransformUtils.preCheckCast(it2.next(), DeploymentModelV4.V4Group.class, str3)).getName().equals(group)) {
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    deployment.getDeployment().addToGroupName(new DeploymentModelV4.V4Group(group, str4));
                }
            }
            if (customParam != null) {
                deployment.getCustom().putAll((Map) ZeusTransformUtils.preCheckCast(customParam.get(str5), Map.class, str3));
            }
            List<CheckRequestBodyModel.TargetChannel> targetChannels = checkRequestParamModel.getTargetChannels();
            if (targetChannels == null || targetChannels.isEmpty()) {
                str = str3;
                this.deployments.put(str5, deployment);
            } else {
                Iterator<CheckRequestBodyModel.TargetChannel> it3 = targetChannels.iterator();
                while (it3.hasNext()) {
                    CheckRequestBodyModel.TargetChannel targetChannel = (CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(it3.next(), CheckRequestBodyModel.TargetChannel.class, str3);
                    Iterator<CheckRequestBodyModel.TargetChannel> it4 = deployment.getDeployment().getTargetChannels().iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            CheckRequestBodyModel.TargetChannel targetChannel2 = (CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(it4.next(), CheckRequestBodyModel.TargetChannel.class, str3);
                            str2 = str3;
                            if (targetChannel2.channelName.equals(targetChannel.channelName)) {
                                targetChannel2.from.add(str4);
                                break;
                            }
                            str3 = str2;
                        } else {
                            str2 = str3;
                            if (targetChannel.from == null) {
                                targetChannel.from = new ArrayList();
                            }
                            targetChannel.from.add(str4);
                            deployment.getDeployment().getTargetChannels().add(targetChannel);
                        }
                    }
                    str3 = str2;
                }
                str = str3;
                this.deployments.put(str5, deployment);
            }
            str3 = str;
        }
        if (geckoClient.getConfig().isLoopCheck() && optionCheckUpdateParams != null && optionCheckUpdateParams.getLoopLevel() != null) {
            LoopManager.inst().startLoop(map2, optionCheckUpdateParams);
        }
        GeckoUpdateListener listener = optionCheckUpdateParams.getListener();
        if (listener == null) {
            return;
        }
        this.mGeckoUpdateListeners.put(listener, hashSet);
    }

    private RequestModel getDeployment(String str) {
        RequestModel requestModel = (RequestModel) ZeusTransformUtils.preCheckCast(this.deployments.get(str), RequestModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return requestModel == null ? new RequestModel(new HashMap(), new DeploymentModelV4()) : requestModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class V4TimerTask extends HandlerTask {
        @Override // com.bytedance.geckox.task.HandlerTask
        public int taskType() {
            return 3;
        }

        private V4TimerTask() {
        }

        @Override // com.bytedance.geckox.task.HandlerTask
        public void execute() {
            Map<String, String> accessKeyDirs = GeckoGlobalManager.inst().getAccessKeyDirs();
            if (accessKeyDirs == null || accessKeyDirs.isEmpty() || V4CheckUpdateRequestManager.this.deployments.isEmpty()) {
                return;
            }
            Map map = V4CheckUpdateRequestManager.this.deployments;
            Map map2 = V4CheckUpdateRequestManager.this.mGeckoUpdateListeners;
            V4CheckUpdateRequestManager.access$302(V4CheckUpdateRequestManager.this, new ConcurrentHashMap());
            V4CheckUpdateRequestManager.access$402(V4CheckUpdateRequestManager.this, new ConcurrentHashMap());
            V4CheckUpdateRequestManager.this.mIsStarted.set(false);
            ThreadPool.inst().getDefaultCheckUpdateExecutor().execute(new Runnable(this, map2, map) { // from class: com.bytedance.geckox.policy.v4.V4CheckUpdateRequestManager.V4TimerTask.1
                final /* synthetic */ V4TimerTask this$1;
                final /* synthetic */ Map val$tmpDeployments;
                final /* synthetic */ Map val$tmpListeners;

                {
                    Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.this$1 = this;
                    this.val$tmpListeners = map3;
                    this.val$tmpDeployments = map4;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                        optionCheckUpdateParams.setListener(new V4GeckoUpdateListener(this.val$tmpListeners));
                        Chain<Object> newPipelineV4 = GeckoPipeline.newPipelineV4(V4CheckUpdateRequestManager.this.mConfig, (Map<String, RequestModel>) this.val$tmpDeployments, optionCheckUpdateParams, new LoopInterceptorCallbackImpl());
                        newPipelineV4.setPipelineData(Constants.PipelineBundleKey.REQ_TYPE, 1);
                    } catch (Exception e) {
                        GeckoLogger.d(GeckoClient.TAG, "v4 check update failed", e);
                    }
                }
            });
        }
    }
}
