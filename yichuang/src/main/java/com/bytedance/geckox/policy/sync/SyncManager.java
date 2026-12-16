package com.bytedance.geckox.policy.sync;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.GeckoPipeline;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.clean.AbandonChannelClenUtils;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.CheckRequestParamModel;
import com.bytedance.geckox.model.CleanPolicyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.statistic.UploadStatistic;
import com.bytedance.geckox.statistic.model.SyncEventModel;
import com.bytedance.geckox.utils.ThreadPool;
import com.bytedance.pipeline.Chain;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SyncManager {
    private static long mInitTime;
    private GeckoConfig mConfig;
    private AtomicBoolean mIsInit;

    private SyncManager() {
        this.mIsInit = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class SingletonHolder {
        private static SyncManager instance = new SyncManager();

        private SingletonHolder() {
        }
    }

    public static SyncManager inst() {
        return SingletonHolder.instance;
    }

    public void init(GeckoConfig geckoConfig) {
        if (this.mIsInit.compareAndSet(false, true)) {
            this.mConfig = geckoConfig;
            mInitTime = System.currentTimeMillis();
        }
    }

    public void init() {
        if (this.mIsInit.compareAndSet(false, true)) {
            this.mConfig = GeckoGlobalManager.inst().getDefaultGeckoConfig();
            mInitTime = System.currentTimeMillis();
        }
    }

    public boolean isInit() {
        return this.mIsInit.get();
    }

    private boolean checkInvalid(int i, int i2, long j) {
        SyncEventModel syncEvent = getSyncEvent(i, i2);
        if (j < mInitTime) {
            syncEvent.setSyncStatsType(2);
            UploadStatistic.uploadSyncEvent(syncEvent);
            return true;
        }
        if (!GeckoGlobalManager.inst().isGeckoEnable()) {
            syncEvent.setSyncStatsType(2);
            UploadStatistic.uploadSyncEvent(syncEvent);
            return true;
        }
        if (!isInit() || this.mConfig == null || GeckoGlobalManager.inst().getAccessKeyDirs().isEmpty()) {
            syncEvent.setSyncStatsType(2);
            UploadStatistic.uploadSyncEvent(syncEvent);
            return true;
        }
        syncEvent.setSyncStatsType(1);
        UploadStatistic.uploadSyncEvent(syncEvent);
        return false;
    }

    public void errEvent(int i, int i2, String str) {
        SyncEventModel syncEvent = getSyncEvent(i, i2);
        syncEvent.setSyncStatsType(2);
        UploadStatistic.uploadSyncEvent(syncEvent);
    }

    private SyncEventModel getSyncEvent(int i, int i2) {
        SyncEventModel syncEventModel = new SyncEventModel(this.mConfig);
        syncEventModel.setSyncTaskId(i);
        syncEventModel.setSyncTaskType(i2);
        return syncEventModel;
    }

    public void checkUpdate(int i, int i2, long j, Map<String, CheckRequestParamModel> map, Map<String, Map<String, Object>> map2) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, Map<String, Object>> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (checkInvalid(i, i2, j) || map3.isEmpty()) {
            return;
        }
        OptionCheckUpdateParams enableThrottle = new OptionCheckUpdateParams().setCustomParam(map4).setEnableRetry(true).setEnableThrottle(false);
        GeckoLogger.d(GeckoClient.TAG, "sync check update start");
        ThreadPool.inst().getDefaultCheckUpdateExecutor().execute(new Runnable(this, map3, enableThrottle, i) { // from class: com.bytedance.geckox.policy.sync.SyncManager.1
            final /* synthetic */ SyncManager this$0;
            final /* synthetic */ OptionCheckUpdateParams val$optionParams;
            final /* synthetic */ Map val$requestParams;
            final /* synthetic */ int val$taskId;

            {
                Map map5 = (Map) ZeusTransformUtils.wrapperContextForParams(map3, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$requestParams = map5;
                this.val$optionParams = enableThrottle;
                this.val$taskId = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Chain<Object> newMultiPipeline = GeckoPipeline.newMultiPipeline(this.this$0.mConfig, this.val$requestParams, this.val$optionParams, null);
                    newMultiPipeline.setPipelineData(Constants.PipelineBundleKey.REQ_TYPE, 4);
                    newMultiPipeline.setPipelineData(Constants.PipelineBundleKey.SYNC_TASK_ID, Integer.valueOf(this.val$taskId));
                } catch (Exception e) {
                    GeckoLogger.d(GeckoClient.TAG, "sync gecko checkUpdate exception", e);
                }
            }
        });
    }

    public void handleCleanMsg(int i, int i2, long j, Map<String, CleanPolicyModel> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (checkInvalid(i, i2, j)) {
            return;
        }
        GeckoLogger.d(GeckoClient.TAG, "sync clean channel msg start");
        AbandonChannelClenUtils.clean(4, (Map<String, CleanPolicyModel>) map2, GeckoGlobalManager.inst().getAccessKeyDirs(), (GeckoUpdateListener) null);
    }

    public void downloadZipFullChannel(int i, int i2, long j, List<UpdatePackage> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (checkInvalid(i, i2, j)) {
            return;
        }
        GeckoLogger.d(GeckoClient.TAG, "sync download CDN channel start");
        ThreadPool.inst().getDefaultCheckUpdateExecutor().execute(new Runnable(this, i, list2) { // from class: com.bytedance.geckox.policy.sync.SyncManager.2
            final /* synthetic */ SyncManager this$0;
            final /* synthetic */ int val$taskId;
            final /* synthetic */ List val$updatePackage;

            {
                List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$updatePackage = list3;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Chain<List<UpdatePackage>> newDownloadPipeline = GeckoPipeline.newDownloadPipeline(this.this$0.mConfig, null);
                    newDownloadPipeline.setPipelineData(Constants.PipelineBundleKey.REQ_TYPE, 4);
                    newDownloadPipeline.setPipelineData(Constants.PipelineBundleKey.SYNC_TASK_ID, Integer.valueOf(this.val$taskId));
                    newDownloadPipeline.proceed(this.val$updatePackage);
                } catch (Exception e) {
                    GeckoLogger.d(GeckoClient.TAG, "sync download CDN channel err", e);
                }
            }
        });
    }
}
