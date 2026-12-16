package com.bytedance.geckox;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.interceptors.CheckUpdateInterceptor;
import com.bytedance.geckox.interceptors.DownloadInterceptor;
import com.bytedance.geckox.interceptors.FileTypeBranchInterceptor;
import com.bytedance.geckox.interceptors.FullPatchRetryInterceptor;
import com.bytedance.geckox.interceptors.InitInterceptor;
import com.bytedance.geckox.interceptors.LoadLocalChannelVersionInterceptor;
import com.bytedance.geckox.interceptors.MergePatchInterceptor;
import com.bytedance.geckox.interceptors.ParallelDownloadInterceptor;
import com.bytedance.geckox.interceptors.PreDownloadInterceptor;
import com.bytedance.geckox.interceptors.RenameChannelInterceptor;
import com.bytedance.geckox.interceptors.RetryDownloadInterceptor;
import com.bytedance.geckox.interceptors.TerminalInterceptor;
import com.bytedance.geckox.interceptors.UnZipInterceptor;
import com.bytedance.geckox.interceptors.zstd.DecompressZstdInterceptor;
import com.bytedance.geckox.interceptors.zstd.MergeDirInterceptor;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.listener.ListenerProvider;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.CheckRequestParamModel;
import com.bytedance.geckox.model.DeploymentModelV4;
import com.bytedance.geckox.model.RequestModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.policy.loop.model.LoopInterval;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.geckox.statistic.UpdateListeners;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Factory;
import com.bytedance.pipeline.InterceptorCallback;
import com.bytedance.pipeline.MergeInterceptor;
import com.bytedance.pipeline.Pipe;
import com.bytedance.pipeline.SubBranchInterceptor;
import com.bytedance.pipeline.listener.EventListenerWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GeckoPipeline {
    private static List<Pipe> initPipeList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pipe.Builder.obtain().interceptor(InitInterceptor.class).eventListener(ListenerProvider.getEventListenerForInterceptor(InitInterceptor.class)).build());
        return arrayList;
    }

    private static void createDeployments(Map<String, RequestModel> map, Map<String, CheckRequestParamModel> map2, OptionCheckUpdateParams optionCheckUpdateParams) throws Exception {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map4 == null || map4.isEmpty()) {
            return;
        }
        Map<String, Map<String, Object>> customParam = optionCheckUpdateParams.getCustomParam();
        if (customParam == null) {
            customParam = new HashMap<>();
        }
        Iterator it = map4.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            CheckRequestParamModel checkRequestParamModel = (CheckRequestParamModel) ZeusTransformUtils.preCheckCast(entry.getValue(), CheckRequestParamModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Map<? extends String, ? extends Object> map5 = (Map) ZeusTransformUtils.preCheckCast(customParam.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            RequestModel requestModel = new RequestModel(new HashMap(), new DeploymentModelV4());
            if (map5 != null) {
                requestModel.getCustom().putAll(map5);
            }
            map3.put(str, requestModel);
            List<CheckRequestBodyModel.TargetChannel> targetChannels = checkRequestParamModel.getTargetChannels();
            List<CheckRequestBodyModel.TargetChannel> targetChannels2 = requestModel.getDeployment().getTargetChannels();
            if (targetChannels != null && !targetChannels.isEmpty()) {
                Iterator<CheckRequestBodyModel.TargetChannel> it2 = targetChannels.iterator();
                while (it2.hasNext()) {
                    CheckRequestBodyModel.TargetChannel targetChannel = (CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(it2.next(), CheckRequestBodyModel.TargetChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Iterator<CheckRequestBodyModel.TargetChannel> it3 = targetChannels2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (((CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(it3.next(), CheckRequestBodyModel.TargetChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).channelName.equals(targetChannel.channelName)) {
                                break;
                            }
                        } else {
                            targetChannels2.add(targetChannel);
                            break;
                        }
                    }
                }
            }
            List<?> groupName = requestModel.getDeployment().getGroupName();
            if (targetChannels2.isEmpty()) {
                String group = checkRequestParamModel.getGroup();
                if (!TextUtils.isEmpty(group) && !Constants.DEFAULT_GROUP.equals(group)) {
                    boolean z = false;
                    Iterator<?> it4 = groupName.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        } else if (((DeploymentModelV4.V4Group) ZeusTransformUtils.preCheckCast(it4.next(), DeploymentModelV4.V4Group.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getName().equals(group)) {
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        requestModel.getDeployment().addToGroupName(new DeploymentModelV4.V4Group(group));
                    }
                }
                if (groupName.isEmpty()) {
                    throw new RuntimeException("group can not be default or empty!");
                }
            }
        }
    }

    public static Chain<Object> newMultiPipeline(GeckoConfig geckoConfig, Map<String, List<CheckRequestBodyModel.TargetChannel>> map, String str, OptionCheckUpdateParams optionCheckUpdateParams, InterceptorCallback interceptorCallback) throws Exception {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        InterceptorCallback interceptorCallback2 = (InterceptorCallback) ZeusTransformUtils.wrapperContextForParams(interceptorCallback, InterceptorCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        if (map2 == null || map2.isEmpty()) {
            Iterator<String> it = geckoConfig.getAccessKeys().iterator();
            while (it.hasNext()) {
                hashMap.put((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new CheckRequestParamModel(str));
            }
        } else {
            Iterator it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                hashMap.put(entry.getKey(), new CheckRequestParamModel(str, (List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            }
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        createDeployments(concurrentHashMap, hashMap, optionCheckUpdateParams);
        return newPipelineV4(geckoConfig, concurrentHashMap, optionCheckUpdateParams, interceptorCallback2);
    }

    public static Chain<Object> newMultiPipeline(GeckoConfig geckoConfig, Map<String, CheckRequestParamModel> map, OptionCheckUpdateParams optionCheckUpdateParams, InterceptorCallback interceptorCallback) throws Exception {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        InterceptorCallback interceptorCallback2 = (InterceptorCallback) ZeusTransformUtils.wrapperContextForParams(interceptorCallback, InterceptorCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        createDeployments(concurrentHashMap, map2, optionCheckUpdateParams);
        return newPipelineV4(geckoConfig, concurrentHashMap, optionCheckUpdateParams, interceptorCallback2);
    }

    public static Chain<Object> newPipelineV4(GeckoConfig geckoConfig, List<GlobalConfigSettings.SyncItem> list, OptionCheckUpdateParams optionCheckUpdateParams, InterceptorCallback interceptorCallback) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        InterceptorCallback interceptorCallback2 = (InterceptorCallback) ZeusTransformUtils.wrapperContextForParams(interceptorCallback, InterceptorCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            GlobalConfigSettings.SyncItem syncItem = (GlobalConfigSettings.SyncItem) ZeusTransformUtils.preCheckCast(it.next(), GlobalConfigSettings.SyncItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String accessKey = syncItem.getAccessKey();
            ArrayList arrayList = new ArrayList();
            if (syncItem.getGroup() != null) {
                Iterator<String> it2 = syncItem.getGroup().iterator();
                while (it2.hasNext()) {
                    arrayList.add(new DeploymentModelV4.V4Group((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            if (syncItem.getTarget() != null) {
                Iterator<String> it3 = syncItem.getTarget().iterator();
                while (it3.hasNext()) {
                    arrayList2.add(new CheckRequestBodyModel.TargetChannel((String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
            }
            concurrentHashMap.put(accessKey, new RequestModel(new HashMap(), new DeploymentModelV4(arrayList, arrayList2)));
        }
        return newPipelineV4(geckoConfig, concurrentHashMap, optionCheckUpdateParams, interceptorCallback2);
    }

    public static Chain<Object> newPipelineV4(GeckoConfig geckoConfig, Map<String, RequestModel> map, OptionCheckUpdateParams optionCheckUpdateParams, InterceptorCallback interceptorCallback) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        InterceptorCallback interceptorCallback2 = (InterceptorCallback) ZeusTransformUtils.wrapperContextForParams(interceptorCallback, InterceptorCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (optionCheckUpdateParams == null) {
            optionCheckUpdateParams = new OptionCheckUpdateParams();
        }
        GeckoUpdateListener listener = optionCheckUpdateParams.getListener();
        List<Pipe> initPipeList = initPipeList();
        initPipeList.add(Pipe.Builder.obtain().interceptor(LoadLocalChannelVersionInterceptor.class).args(Boolean.valueOf(optionCheckUpdateParams.getInnerRequestByUser())).build());
        initPipeList.add(Pipe.Builder.obtain().interceptor(CheckUpdateInterceptor.class).args(false, geckoConfig, map2, listener, interceptorCallback2, optionCheckUpdateParams).eventListener(new EventListenerWrapper(UpdateListeners.getCheckServerMultiListener(listener), ListenerProvider.getEventListenerForInterceptor(CheckUpdateInterceptor.class))).build());
        initPipeList.addAll(getDownloadPipes(geckoConfig, optionCheckUpdateParams));
        return Factory.assemble(initPipeList, null);
    }

    public static Chain<Object> newCombinePipeline(GeckoConfig geckoConfig, Map<String, RequestModel> map, LoopInterval.LoopLevel loopLevel, InterceptorCallback interceptorCallback) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        InterceptorCallback interceptorCallback2 = (InterceptorCallback) ZeusTransformUtils.wrapperContextForParams(interceptorCallback, InterceptorCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<Pipe> initPipeList = initPipeList();
        initPipeList.add(Pipe.Builder.obtain().interceptor(LoadLocalChannelVersionInterceptor.class).args(false).build());
        initPipeList.add(Pipe.Builder.obtain().interceptor(CheckUpdateInterceptor.class).args(true, geckoConfig, map2, null, interceptorCallback2, loopLevel).eventListener(new EventListenerWrapper(ListenerProvider.getEventListenerForInterceptor(CheckUpdateInterceptor.class))).build());
        initPipeList.addAll(getDownloadPipes(geckoConfig, null));
        return Factory.assemble(initPipeList, null);
    }

    public static Chain<List<UpdatePackage>> newDownloadPipeline(GeckoConfig geckoConfig, OptionCheckUpdateParams optionCheckUpdateParams) {
        List<Pipe> initPipeList = initPipeList();
        initPipeList.addAll(getDownloadPipes(geckoConfig, optionCheckUpdateParams));
        return Factory.assemble(initPipeList, null);
    }

    private static List<Pipe> getDownloadPipes(GeckoConfig geckoConfig, OptionCheckUpdateParams optionCheckUpdateParams) {
        if (optionCheckUpdateParams == null) {
            optionCheckUpdateParams = new OptionCheckUpdateParams();
        }
        GeckoUpdateListener listener = optionCheckUpdateParams.getListener();
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pipe.Builder.obtain().interceptor(ParallelDownloadInterceptor.class).args(geckoConfig.getUpdateExecutor(), optionCheckUpdateParams).build());
        arrayList.add(Pipe.Builder.obtain().interceptor(PreDownloadInterceptor.class).args(listener).build());
        SubBranchInterceptor.Builder eventListener = new SubBranchInterceptor.Builder().eventListener(new EventListenerWrapper(UpdateListeners.getUpdateFailedListener(listener), ListenerProvider.getEventListenerForInterceptor(FileTypeBranchInterceptor.class)));
        eventListener.newBranch(FileTypeBranchInterceptor.BRANCH_ZIP).pipe(getFullPatchPipes(geckoConfig, optionCheckUpdateParams, 0)).pipe(Pipe.Builder.obtain().interceptor(MergeInterceptor.class).build());
        eventListener.newBranch(FileTypeBranchInterceptor.BRANCH_SINGLE_FILE).pipe(getFullPatchPipes(geckoConfig, optionCheckUpdateParams, 1)).pipe(Pipe.Builder.obtain().interceptor(MergeInterceptor.class).build());
        eventListener.newBranch(FileTypeBranchInterceptor.BRANCH_ZSTD).pipe(getZstdFullPatchPipes(geckoConfig, optionCheckUpdateParams)).pipe(Pipe.Builder.obtain().interceptor(MergeInterceptor.class).build());
        arrayList.add(eventListener.build(FileTypeBranchInterceptor.class));
        arrayList.add(Pipe.Builder.obtain().interceptor(TerminalInterceptor.class).eventListener(new EventListenerWrapper(UpdateListeners.getUpdateSuccessListener(listener), ListenerProvider.getEventListenerForInterceptor(TerminalInterceptor.class))).build());
        return arrayList;
    }

    private static Pipe getFullPatchPipes(GeckoConfig geckoConfig, OptionCheckUpdateParams optionCheckUpdateParams, int i) {
        SubBranchInterceptor.Builder builder = new SubBranchInterceptor.Builder();
        builder.newBranch(FullPatchRetryInterceptor.BRANCH_PATCH).pipes(getUpdatePipes(geckoConfig, i, optionCheckUpdateParams, true));
        builder.newBranch(FullPatchRetryInterceptor.BRANCH_FULL).pipes(getUpdatePipes(geckoConfig, i, optionCheckUpdateParams, false));
        return builder.build(FullPatchRetryInterceptor.class);
    }

    private static List<Pipe> getUpdatePipes(GeckoConfig geckoConfig, int i, OptionCheckUpdateParams optionCheckUpdateParams, boolean z) {
        GeckoUpdateListener listener = optionCheckUpdateParams.getListener();
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pipe.Builder.obtain().interceptor(RetryDownloadInterceptor.class).args(Boolean.valueOf(optionCheckUpdateParams.isEnableDownloadAutoRetry())).eventListener(new EventListenerWrapper(UpdateListeners.getDownloadFailListener(listener), ListenerProvider.getEventListenerForInterceptor(RetryDownloadInterceptor.class))).build());
        arrayList.add(Pipe.Builder.obtain().interceptor(DownloadInterceptor.class).args(geckoConfig, listener).eventListener(new EventListenerWrapper(UpdateListeners.getDownloadSuccessListener(listener), ListenerProvider.getEventListenerForInterceptor(DownloadInterceptor.class))).build());
        if (z) {
            arrayList.add(Pipe.Builder.obtain().interceptor(MergePatchInterceptor.class).args(geckoConfig).eventListener(new EventListenerWrapper(UpdateListeners.getActivateFailListener(listener), ListenerProvider.getEventListenerForInterceptor(MergePatchInterceptor.class))).build());
        }
        if (i == 0) {
            arrayList.add(Pipe.Builder.obtain().interceptor(UnZipInterceptor.class).eventListener(new EventListenerWrapper(UpdateListeners.getActivateFailListener(listener), ListenerProvider.getEventListenerForInterceptor(UnZipInterceptor.class))).build());
        }
        arrayList.add(Pipe.Builder.obtain().interceptor(RenameChannelInterceptor.class).eventListener(new EventListenerWrapper(UpdateListeners.getActivateRenameListener(listener), ListenerProvider.getEventListenerForInterceptor(RenameChannelInterceptor.class))).build());
        return arrayList;
    }

    private static Pipe getZstdFullPatchPipes(GeckoConfig geckoConfig, OptionCheckUpdateParams optionCheckUpdateParams) {
        SubBranchInterceptor.Builder builder = new SubBranchInterceptor.Builder();
        builder.newBranch(FullPatchRetryInterceptor.BRANCH_PATCH).pipes(getZstdUpdatePipes(geckoConfig, optionCheckUpdateParams, true));
        builder.newBranch(FullPatchRetryInterceptor.BRANCH_FULL).pipes(getZstdUpdatePipes(geckoConfig, optionCheckUpdateParams, false));
        return builder.build(FullPatchRetryInterceptor.class);
    }

    private static List<Pipe> getZstdUpdatePipes(GeckoConfig geckoConfig, OptionCheckUpdateParams optionCheckUpdateParams, boolean z) {
        GeckoUpdateListener listener = optionCheckUpdateParams.getListener();
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pipe.Builder.obtain().interceptor(RetryDownloadInterceptor.class).args(Boolean.valueOf(optionCheckUpdateParams.isEnableDownloadAutoRetry())).eventListener(new EventListenerWrapper(UpdateListeners.getDownloadFailListener(listener), ListenerProvider.getEventListenerForInterceptor(RetryDownloadInterceptor.class))).build());
        arrayList.add(Pipe.Builder.obtain().interceptor(DownloadInterceptor.class).args(geckoConfig, listener).eventListener(new EventListenerWrapper(UpdateListeners.getDownloadSuccessListener(listener), ListenerProvider.getEventListenerForInterceptor(DownloadInterceptor.class))).build());
        arrayList.add(Pipe.Builder.obtain().interceptor(DecompressZstdInterceptor.class).args(geckoConfig).eventListener(new EventListenerWrapper(UpdateListeners.getActivateFailListener(listener), ListenerProvider.getEventListenerForInterceptor(DecompressZstdInterceptor.class))).build());
        if (z) {
            arrayList.add(Pipe.Builder.obtain().interceptor(MergeDirInterceptor.class).args(new Object[0]).eventListener(new EventListenerWrapper(UpdateListeners.getActivateFailListener(listener), ListenerProvider.getEventListenerForInterceptor(MergeDirInterceptor.class))).build());
        } else {
            arrayList.add(Pipe.Builder.obtain().interceptor(UnZipInterceptor.class).eventListener(new EventListenerWrapper(UpdateListeners.getActivateFailListener(listener), ListenerProvider.getEventListenerForInterceptor(UnZipInterceptor.class))).build());
        }
        arrayList.add(Pipe.Builder.obtain().interceptor(RenameChannelInterceptor.class).eventListener(new EventListenerWrapper(UpdateListeners.getActivateRenameListener(listener), ListenerProvider.getEventListenerForInterceptor(RenameChannelInterceptor.class))).build());
        return arrayList;
    }
}
