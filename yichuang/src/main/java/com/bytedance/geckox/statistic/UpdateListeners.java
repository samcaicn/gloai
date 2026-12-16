package com.bytedance.geckox.statistic;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.HttpStatus;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.GeckoPipeline;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.clean.ChannelCleanHelper;
import com.bytedance.geckox.exception.ActiveMD5Exception;
import com.bytedance.geckox.exception.BytePatchException;
import com.bytedance.geckox.exception.DecompressZstdException;
import com.bytedance.geckox.exception.DownloadException;
import com.bytedance.geckox.exception.DownloadMD5Exception;
import com.bytedance.geckox.interceptors.CheckUpdateInterceptor;
import com.bytedance.geckox.interceptors.DownloadInterceptor;
import com.bytedance.geckox.interceptors.FileTypeBranchInterceptor;
import com.bytedance.geckox.interceptors.FullPatchRetryInterceptor;
import com.bytedance.geckox.interceptors.MergePatchInterceptor;
import com.bytedance.geckox.interceptors.RenameChannelInterceptor;
import com.bytedance.geckox.interceptors.RetryDownloadInterceptor;
import com.bytedance.geckox.interceptors.TerminalInterceptor;
import com.bytedance.geckox.interceptors.UnZipInterceptor;
import com.bytedance.geckox.interceptors.zstd.DecompressZstdInterceptor;
import com.bytedance.geckox.interceptors.zstd.MergeDirInterceptor;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.listener.ListenerProvider;
import com.bytedance.geckox.listener.PipelineChannelUpdateListenerManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.statistic.model.UpdateStatisticModel;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.bytedance.pipeline.exception.RequestInterceptException;
import com.bytedance.pipeline.listener.EventListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UpdateListeners {
    private static boolean isRegistered;
    private static Map<GeckoUpdateListener, Map<Class<? extends Interceptor<?, ?>>, EventListener>> mRegisteredListener;

    static /* synthetic */ UpdateStatisticModel access$000(Chain chain, boolean z) {
        return getStatisticModelNoEmpty((Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z);
    }

    static /* synthetic */ UpdateStatisticModel.StageData access$100(Chain chain) {
        return getStageData((Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ void access$200(Chain chain, int i, Throwable th) {
        handleFailed((Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, th);
    }

    public static void addStatisticEventListener() {
        if (isRegistered) {
            return;
        }
        isRegistered = true;
        ListenerProvider.registerEventListener(DownloadInterceptor.class, downloadListener());
        ListenerProvider.registerEventListener(RetryDownloadInterceptor.class, retryDownloadListener());
        ListenerProvider.registerEventListener(UnZipInterceptor.class, unzipListener());
        ListenerProvider.registerEventListener(RenameChannelInterceptor.class, renameListener());
        ListenerProvider.registerEventListener(MergePatchInterceptor.class, mergeListener());
        ListenerProvider.registerEventListener(DecompressZstdInterceptor.class, decompressZstdListener());
        ListenerProvider.registerEventListener(MergeDirInterceptor.class, mergeDirListener());
    }

    private static <T> void handleFailed(Chain<T> chain, int i, Throwable th) {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(chain2.getInputForType(RetryDownloadInterceptor.class), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        UpdateStatisticModel statisticModelNoEmpty = getStatisticModelNoEmpty(chain2, false);
        statisticModelNoEmpty.resetDuration();
        UpdateStatisticModel.StageData stageDataNoEmpty = statisticModelNoEmpty.getStageDataNoEmpty(updatePackage, false);
        stageDataNoEmpty.result = false;
        stageDataNoEmpty.errCode = i;
        stageDataNoEmpty.errMsg = th.getMessage();
        if (updatePackage.isLastStep()) {
            statisticModelNoEmpty.updateResult = false;
            statisticModelNoEmpty.durationTotal = SystemClock.uptimeMillis() - statisticModelNoEmpty.startTime;
            UploadStatistic.uploadUpdateAggr(updatePackage);
        }
    }

    private static <T> UpdateStatisticModel getStatisticModelNoEmpty(Chain<T> chain, boolean z) {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(chain2.getInputForType(RetryDownloadInterceptor.class), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        UpdateStatisticModel statisticModel = updatePackage.getStatisticModel();
        if (statisticModel == null) {
            statisticModel = new UpdateStatisticModel();
            statisticModel.reqType = ((Integer) ZeusTransformUtils.preCheckCast(chain2.getPipelineData(Constants.PipelineBundleKey.REQ_TYPE), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            statisticModel.syncTaskId = ((Integer) ZeusTransformUtils.preCheckCast(chain2.getPipelineData(Constants.PipelineBundleKey.SYNC_TASK_ID), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            statisticModel.updatePriority = ((Integer) ZeusTransformUtils.preCheckCast(chain2.getPipelineData(Constants.PipelineBundleKey.UPDATE_PRIORITY), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            statisticModel.startTime = SystemClock.uptimeMillis();
            updatePackage.setStatisticModel(statisticModel);
            if (!z) {
                statisticModel.createByError = true;
                GeckoLogger.w(GeckoClient.TAG, "UpdateListeners.getStatisticModel create by error");
            }
        }
        return statisticModel;
    }

    private static <T> UpdateStatisticModel.StageData getStageData(Chain<T> chain) {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return getStatisticModelNoEmpty(chain2, false).getStageDataNoEmpty((UpdatePackage) ZeusTransformUtils.preCheckCast(chain2.getInputForType(RetryDownloadInterceptor.class), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
    }

    private static EventListener downloadListener() {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.1
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onStart(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onStart(chain2, interceptor);
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(chain2.getOutputForType(RetryDownloadInterceptor.class), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(pair.second, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                UpdateStatisticModel access$000 = UpdateListeners.access$000(chain2, true);
                access$000.startTimeDownload = SystemClock.uptimeMillis();
                access$000.getStageDataNoEmpty(updatePackage, true).url = ((Uri) ZeusTransformUtils.preCheckCast(pair.first, Uri.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toString();
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onEnd(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onEnd(chain2, interceptor);
                UpdateStatisticModel access$000 = UpdateListeners.access$000(chain2, false);
                access$000.durationDownloadLastTime = SystemClock.uptimeMillis() - access$000.startTimeDownload;
                access$000.durationDownload += access$000.durationDownloadLastTime;
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onException(chain2, interceptor, th);
                UpdateStatisticModel access$000 = UpdateListeners.access$000(chain2, false);
                access$000.durationDownload += SystemClock.uptimeMillis() - access$000.startTimeDownload;
                UpdateListeners.access$100(chain2).failedTimes++;
            }
        };
    }

    private static EventListener retryDownloadListener() {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.2
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (ZeusTransformUtils.instanceOf(th, DownloadException.class) || ZeusTransformUtils.instanceOf(th, DownloadMD5Exception.class)) {
                    UpdateListeners.access$200(chain2, ZeusTransformUtils.instanceOf(th, DownloadException.class) ? 100 : 101, th);
                }
            }
        };
    }

    private static EventListener mergeListener() {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.3
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onStart(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onStart(chain2, interceptor);
                UpdateListeners.access$000(chain2, false).startTimeZipPatch = SystemClock.uptimeMillis();
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onEnd(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onEnd(chain2, interceptor);
                UpdateStatisticModel access$000 = UpdateListeners.access$000(chain2, false);
                access$000.durationZipPatch = SystemClock.uptimeMillis() - access$000.startTimeZipPatch;
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onException(chain2, interceptor, th);
                UpdateListeners.access$200(chain2, ZeusTransformUtils.instanceOf(th, ActiveMD5Exception.class) ? HttpStatus.SC_MOVED_PERMANENTLY : 300, th);
            }
        };
    }

    private static EventListener renameListener() {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.4
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onEnd(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onEnd(chain2, interceptor);
                UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(chain2.getInputForType(RetryDownloadInterceptor.class), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                UpdateStatisticModel access$000 = UpdateListeners.access$000(chain2, false);
                access$000.updateResult = true;
                long uptimeMillis = SystemClock.uptimeMillis();
                access$000.durationTotal = uptimeMillis - access$000.startTime;
                UpdateStatisticModel.StageData stageDataNoEmpty = access$000.getStageDataNoEmpty(updatePackage, false);
                stageDataNoEmpty.result = true;
                access$000.durationLastStage = uptimeMillis - stageDataNoEmpty.startTime;
                access$000.durationActive = access$000.durationLastStage - access$000.durationDownload;
                GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
                if (globalConfig != null) {
                    access$000.durationFromAppColdStart = System.currentTimeMillis() - globalConfig.getAppColdStartTime();
                }
                UploadStatistic.uploadUpdateAggr(updatePackage);
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onException(chain2, interceptor, th);
                UpdateListeners.access$200(chain2, 500, th);
            }
        };
    }

    private static EventListener unzipListener() {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.5
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onStart(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onStart(chain2, interceptor);
                UpdateListeners.access$000(chain2, false).startTimeUnzip = SystemClock.uptimeMillis();
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onEnd(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onEnd(chain2, interceptor);
                UpdateStatisticModel access$000 = UpdateListeners.access$000(chain2, false);
                access$000.durationUnzip = SystemClock.uptimeMillis() - access$000.startTimeUnzip;
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onException(chain2, interceptor, th);
                UpdateListeners.access$200(chain2, 200, th);
            }
        };
    }

    private static EventListener decompressZstdListener() {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.6
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onStart(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onStart(chain2, interceptor);
                UpdateListeners.access$000(chain2, false).startTimeDecompressZstd = SystemClock.uptimeMillis();
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onEnd(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onEnd(chain2, interceptor);
                UpdateStatisticModel access$000 = UpdateListeners.access$000(chain2, false);
                access$000.durationDecompressZstd = SystemClock.uptimeMillis() - access$000.startTimeDecompressZstd;
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                int i;
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onException(chain2, interceptor, th);
                if (ZeusTransformUtils.instanceOf(th, DecompressZstdException.class)) {
                    i = 400;
                } else {
                    i = ZeusTransformUtils.instanceOf(th, ActiveMD5Exception.class) ? 401 : HttpStatus.SC_PAYMENT_REQUIRED;
                }
                UpdateListeners.access$200(chain2, i, th);
            }
        };
    }

    private static EventListener mergeDirListener() {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.7
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onStart(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onStart(chain2, interceptor);
                UpdateListeners.access$000(chain2, false).startTimeBytepatch = SystemClock.uptimeMillis();
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onEnd(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onEnd(chain2, interceptor);
                UpdateStatisticModel access$000 = UpdateListeners.access$000(chain2, false);
                access$000.durationBytepatch = SystemClock.uptimeMillis() - access$000.startTimeBytepatch;
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onException(chain2, interceptor, th);
                UpdateListeners.access$200(chain2, ZeusTransformUtils.instanceOf(th, BytePatchException.class) ? ((BytePatchException) ZeusTransformUtils.preCheckCast(th, BytePatchException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCode() : BytePatchException.ErrorCode.unknown, th);
            }
        };
    }

    public static synchronized void registerGeckoUpdateListener(GeckoUpdateListener geckoUpdateListener) {
        GeckoGlobalConfig globalConfig;
        synchronized (UpdateListeners.class) {
            if (mRegisteredListener == null) {
                mRegisteredListener = new ConcurrentHashMap();
            }
            if (AppSettingsManager.inst().isEnsureInit() && (globalConfig = GeckoGlobalManager.inst().getGlobalConfig()) != null && ((globalConfig.getEnv() == GeckoGlobalConfig.ENVType.DEV || globalConfig.getEnv() == GeckoGlobalConfig.ENVType.BOE) && mRegisteredListener.size() > 10)) {
                throw new IllegalStateException("gecko update listener has been registered too many times,please check unregister");
            }
            Map<Class<? extends Interceptor<?, ?>>, EventListener> map = (Map) ZeusTransformUtils.preCheckCast(mRegisteredListener.get(geckoUpdateListener), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map == null) {
                map = new ConcurrentHashMap<>();
            }
            EventListener checkServerMultiListener = getCheckServerMultiListener(geckoUpdateListener);
            map.put(CheckUpdateInterceptor.class, checkServerMultiListener);
            ListenerProvider.registerEventListener(CheckUpdateInterceptor.class, checkServerMultiListener);
            EventListener updateFailedListener = getUpdateFailedListener(geckoUpdateListener);
            map.put(FileTypeBranchInterceptor.class, updateFailedListener);
            ListenerProvider.registerEventListener(FileTypeBranchInterceptor.class, updateFailedListener);
            EventListener updateSuccessListener = getUpdateSuccessListener(geckoUpdateListener);
            map.put(TerminalInterceptor.class, updateSuccessListener);
            ListenerProvider.registerEventListener(TerminalInterceptor.class, updateSuccessListener);
            EventListener activateRenameListener = getActivateRenameListener(geckoUpdateListener);
            map.put(RenameChannelInterceptor.class, activateRenameListener);
            ListenerProvider.registerEventListener(RenameChannelInterceptor.class, activateRenameListener);
            EventListener activateFailListener = getActivateFailListener(geckoUpdateListener);
            map.put(MergePatchInterceptor.class, activateFailListener);
            ListenerProvider.registerEventListener(MergePatchInterceptor.class, activateFailListener);
            EventListener downloadFailListener = getDownloadFailListener(geckoUpdateListener);
            map.put(RetryDownloadInterceptor.class, downloadFailListener);
            ListenerProvider.registerEventListener(RetryDownloadInterceptor.class, downloadFailListener);
            EventListener downloadSuccessListener = getDownloadSuccessListener(geckoUpdateListener);
            map.put(DownloadInterceptor.class, downloadSuccessListener);
            ListenerProvider.registerEventListener(DownloadInterceptor.class, downloadSuccessListener);
            mRegisteredListener.put(geckoUpdateListener, map);
        }
    }

    public static synchronized void unregisterGeckoUpdateListener(GeckoUpdateListener geckoUpdateListener) {
        synchronized (UpdateListeners.class) {
            Map<GeckoUpdateListener, Map<Class<? extends Interceptor<?, ?>>, EventListener>> map = mRegisteredListener;
            if (map == null) {
                return;
            }
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(map.get(geckoUpdateListener), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map2 == null) {
                return;
            }
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                ListenerProvider.unregisterEventListener((Class) ZeusTransformUtils.preCheckCast(entry.getKey(), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (EventListener) ZeusTransformUtils.preCheckCast(entry.getValue(), EventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    public static EventListener getUpdateFailedListener(final GeckoUpdateListener geckoUpdateListener) {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.8
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onChainException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onChainException(chain2, interceptor, th);
                UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(chain2.getOutputForType(FileTypeBranchInterceptor.class), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                GeckoLogger.d(GeckoClient.TAG, "onUpdateFailed", updatePackage.toString(), th.getMessage());
                if (updatePackage.getIsZstd() && !updatePackage.getUpdateWithPatch() && updatePackage.hasFallback()) {
                    UpdateListeners.updateWithZipWhenFailed(GeckoUpdateListener.this, updatePackage);
                    return;
                }
                String channel = updatePackage.getChannel();
                GeckoUpdateListener geckoUpdateListener2 = GeckoUpdateListener.this;
                if (geckoUpdateListener2 != null) {
                    geckoUpdateListener2.onUpdateFailed(channel, th);
                    GeckoUpdateListener.this.onUpdateFailed(updatePackage, th);
                }
                List<GeckoUpdateListener> popGeckoUpdateListener = PipelineChannelUpdateListenerManager.inst().popGeckoUpdateListener(updatePackage.getAccessKey(), channel);
                if (popGeckoUpdateListener == null || popGeckoUpdateListener.isEmpty()) {
                    return;
                }
                Iterator<GeckoUpdateListener> it = popGeckoUpdateListener.iterator();
                while (it.hasNext()) {
                    GeckoUpdateListener geckoUpdateListener3 = (GeckoUpdateListener) ZeusTransformUtils.preCheckCast(it.next(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    geckoUpdateListener3.onUpdateFailed(channel, th);
                    geckoUpdateListener3.onUpdateFailed(updatePackage, th);
                }
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onException(chain2, interceptor, th);
                onChainException(chain2, interceptor, th);
            }
        };
    }

    public static EventListener getUpdateSuccessListener(final GeckoUpdateListener geckoUpdateListener) {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.9
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onPipelineEnd(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onPipelineEnd(chain2, interceptor);
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(chain2.getInputForType(TerminalInterceptor.class), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(pair.first, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String channel = updatePackage.getChannel();
                GeckoUpdateListener geckoUpdateListener2 = GeckoUpdateListener.this;
                if (geckoUpdateListener2 != null) {
                    geckoUpdateListener2.onUpdateSuccess(channel, ((Long) ZeusTransformUtils.preCheckCast(pair.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
                    GeckoUpdateListener.this.onUpdateSuccess(updatePackage, ((Long) ZeusTransformUtils.preCheckCast(pair.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
                }
                List<GeckoUpdateListener> popGeckoUpdateListener = PipelineChannelUpdateListenerManager.inst().popGeckoUpdateListener(updatePackage.getAccessKey(), channel);
                if (popGeckoUpdateListener == null || popGeckoUpdateListener.isEmpty()) {
                    return;
                }
                Iterator<GeckoUpdateListener> it = popGeckoUpdateListener.iterator();
                while (it.hasNext()) {
                    GeckoUpdateListener geckoUpdateListener3 = (GeckoUpdateListener) ZeusTransformUtils.preCheckCast(it.next(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    geckoUpdateListener3.onUpdateSuccess(channel, ((Long) ZeusTransformUtils.preCheckCast(pair.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
                    geckoUpdateListener3.onUpdateSuccess(updatePackage, ((Long) ZeusTransformUtils.preCheckCast(pair.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
                }
            }
        };
    }

    public static EventListener getActivateRenameListener(final GeckoUpdateListener geckoUpdateListener) {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.10
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onEnd(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onEnd(chain2, interceptor);
                UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(chain2.getOutputForType(FullPatchRetryInterceptor.class), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                GeckoUpdateListener geckoUpdateListener2 = GeckoUpdateListener.this;
                if (geckoUpdateListener2 != null) {
                    geckoUpdateListener2.onActivateSuccess(updatePackage);
                }
                List<GeckoUpdateListener> geckoUpdateListener3 = PipelineChannelUpdateListenerManager.inst().getGeckoUpdateListener(updatePackage.getAccessKey(), updatePackage.getChannel());
                if (geckoUpdateListener3 == null || geckoUpdateListener3.isEmpty()) {
                    return;
                }
                Iterator<GeckoUpdateListener> it = geckoUpdateListener3.iterator();
                while (it.hasNext()) {
                    ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(it.next(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivateSuccess(updatePackage);
                }
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onException(chain2, interceptor, th);
                UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(chain2.getOutputForType(FullPatchRetryInterceptor.class), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                GeckoUpdateListener geckoUpdateListener2 = GeckoUpdateListener.this;
                if (geckoUpdateListener2 != null) {
                    geckoUpdateListener2.onActivateFail(updatePackage, th);
                }
                List<GeckoUpdateListener> geckoUpdateListener3 = PipelineChannelUpdateListenerManager.inst().getGeckoUpdateListener(updatePackage.getAccessKey(), updatePackage.getChannel());
                if (geckoUpdateListener3 == null || geckoUpdateListener3.isEmpty()) {
                    return;
                }
                Iterator<GeckoUpdateListener> it = geckoUpdateListener3.iterator();
                while (it.hasNext()) {
                    ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(it.next(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivateFail(updatePackage, th);
                }
            }
        };
    }

    public static EventListener getActivateFailListener(final GeckoUpdateListener geckoUpdateListener) {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.11
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onException(chain2, interceptor, th);
                UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(chain2.getOutputForType(FullPatchRetryInterceptor.class), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                GeckoUpdateListener geckoUpdateListener2 = GeckoUpdateListener.this;
                if (geckoUpdateListener2 != null) {
                    geckoUpdateListener2.onActivateFail(updatePackage, th);
                }
                List<GeckoUpdateListener> geckoUpdateListener3 = PipelineChannelUpdateListenerManager.inst().getGeckoUpdateListener(updatePackage.getAccessKey(), updatePackage.getChannel());
                if (geckoUpdateListener3 == null || geckoUpdateListener3.isEmpty()) {
                    return;
                }
                Iterator<GeckoUpdateListener> it = geckoUpdateListener3.iterator();
                while (it.hasNext()) {
                    ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(it.next(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivateFail(updatePackage, th);
                }
            }
        };
    }

    public static EventListener getDownloadFailListener(final GeckoUpdateListener geckoUpdateListener) {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.12
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onStart(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onStart(chain2, interceptor);
                UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(chain2.getInputForType(FullPatchRetryInterceptor.class), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                GeckoLogger.d(GeckoClient.TAG, "getRetryDownloadListener onStart", updatePackage.toString());
                GeckoUpdateListener geckoUpdateListener2 = GeckoUpdateListener.this;
                if (geckoUpdateListener2 != null) {
                    geckoUpdateListener2.onUpdateStart(updatePackage);
                }
                List<GeckoUpdateListener> geckoUpdateListener3 = PipelineChannelUpdateListenerManager.inst().getGeckoUpdateListener(updatePackage.getAccessKey(), updatePackage.getChannel());
                if (geckoUpdateListener3 == null || geckoUpdateListener3.isEmpty()) {
                    return;
                }
                Iterator<GeckoUpdateListener> it = geckoUpdateListener3.iterator();
                while (it.hasNext()) {
                    ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(it.next(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onUpdateStart(updatePackage);
                }
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (ZeusTransformUtils.instanceOf(th, DownloadException.class) || ZeusTransformUtils.instanceOf(th, DownloadMD5Exception.class)) {
                    super.onException(chain2, interceptor, th);
                    UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(chain2.getInputForType(FullPatchRetryInterceptor.class), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    GeckoLogger.d(GeckoClient.TAG, "getRetryDownloadListener onException", updatePackage.toString(), th.getMessage());
                    GeckoUpdateListener geckoUpdateListener2 = GeckoUpdateListener.this;
                    if (geckoUpdateListener2 != null) {
                        geckoUpdateListener2.onDownloadFail(updatePackage, th);
                    }
                    if (updatePackage.getContent() != null && updatePackage.getContent().getStrategy() != null && updatePackage.getContent().getStrategy().getDeleteIfFail() == 1) {
                        GeckoLogger.d(GeckoClient.TAG, "del_if_download_failed");
                        String accessKey = updatePackage.getAccessKey();
                        String channel = updatePackage.getChannel();
                        String str = (String) ZeusTransformUtils.preCheckCast(GeckoGlobalManager.inst().getAccessKeyDirs().get(accessKey), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (str != null) {
                            ChannelCleanHelper.asyncDelete(new File(new File(str, accessKey), channel));
                        }
                    }
                    List<GeckoUpdateListener> geckoUpdateListener3 = PipelineChannelUpdateListenerManager.inst().getGeckoUpdateListener(updatePackage.getAccessKey(), updatePackage.getChannel());
                    if (geckoUpdateListener3 == null || geckoUpdateListener3.isEmpty()) {
                        return;
                    }
                    Iterator<GeckoUpdateListener> it = geckoUpdateListener3.iterator();
                    while (it.hasNext()) {
                        ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(it.next(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onDownloadFail(updatePackage, th);
                    }
                }
            }
        };
    }

    public static EventListener getDownloadSuccessListener(final GeckoUpdateListener geckoUpdateListener) {
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.13
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onEnd(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onEnd(chain2, interceptor);
                UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(chain2.getInputForType(FullPatchRetryInterceptor.class), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                GeckoLogger.d(GeckoClient.TAG, "downloadListener onEnd", updatePackage.toString());
                GeckoUpdateListener geckoUpdateListener2 = GeckoUpdateListener.this;
                if (geckoUpdateListener2 != null) {
                    geckoUpdateListener2.onDownloadSuccess(updatePackage);
                }
                List<GeckoUpdateListener> geckoUpdateListener3 = PipelineChannelUpdateListenerManager.inst().getGeckoUpdateListener(updatePackage.getAccessKey(), updatePackage.getChannel());
                if (geckoUpdateListener3 == null || geckoUpdateListener3.isEmpty()) {
                    return;
                }
                Iterator<GeckoUpdateListener> it = geckoUpdateListener3.iterator();
                while (it.hasNext()) {
                    ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(it.next(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onDownloadSuccess(updatePackage);
                }
            }
        };
    }

    public static EventListener getCheckServerMultiListener(final GeckoUpdateListener geckoUpdateListener) {
        if (geckoUpdateListener == null) {
            return null;
        }
        return new EventListener() { // from class: com.bytedance.geckox.statistic.UpdateListeners.14
            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onEnd(Chain<T> chain, Interceptor interceptor) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onEnd(chain2, interceptor);
                List list = (List) ZeusTransformUtils.preCheckCast(chain2.getOutputForType(CheckUpdateInterceptor.class), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Map<String, List<Pair<String, Long>>> map = (Map) ZeusTransformUtils.preCheckCast(chain2.getInputForType(CheckUpdateInterceptor.class), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                HashMap hashMap = new HashMap();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(it.next(), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String accessKey = updatePackage.getAccessKey();
                    List list2 = (List) ZeusTransformUtils.preCheckCast(hashMap.get(accessKey), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (list2 == null) {
                        list2 = new ArrayList();
                    }
                    list2.add(updatePackage);
                    hashMap.put(accessKey, list2);
                }
                GeckoUpdateListener.this.onCheckServerVersionSuccess(map, hashMap);
            }

            @Override // com.bytedance.pipeline.listener.EventListener
            public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
                Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onException(chain2, interceptor, th);
                Map<String, List<Pair<String, Long>>> map = (Map) ZeusTransformUtils.preCheckCast(chain2.getInputForType(CheckUpdateInterceptor.class), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (ZeusTransformUtils.instanceOf(th, RequestInterceptException.class)) {
                    GeckoUpdateListener.this.onCheckRequestIntercept(((RequestInterceptException) ZeusTransformUtils.preCheckCast(th, RequestInterceptException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCode(), map, th);
                } else {
                    GeckoUpdateListener.this.onCheckServerVersionFail(map, th);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateWithZipWhenFailed(GeckoUpdateListener geckoUpdateListener, UpdatePackage updatePackage) {
        GeckoLogger.d(GeckoClient.TAG, "update failed with zstd, now use zip!", updatePackage.toString());
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setChannelUpdatePriority(2);
        optionCheckUpdateParams.setListener(geckoUpdateListener);
        GeckoConfig defaultGeckoConfig = GeckoGlobalManager.inst().getDefaultGeckoConfig();
        if (defaultGeckoConfig == null) {
            return;
        }
        try {
            GeckoPipeline.newDownloadPipeline(defaultGeckoConfig, optionCheckUpdateParams).proceed(Arrays.asList(updatePackage.fallbackInstance()));
        } catch (Exception e) {
            GeckoLogger.d(GeckoClient.TAG, "update failed with zstd and zip!", e.getMessage());
        }
    }
}
