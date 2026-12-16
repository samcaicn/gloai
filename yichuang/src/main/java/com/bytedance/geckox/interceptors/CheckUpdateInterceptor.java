package com.bytedance.geckox.interceptors;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.clean.AbandonChannelClenUtils;
import com.bytedance.geckox.clean.ChannelCleanHelper;
import com.bytedance.geckox.gson.GsonUtil;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.CombineComponentModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.RequestModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.net.Api;
import com.bytedance.geckox.net.IExtendNetWork;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import com.bytedance.geckox.policy.loop.model.LoopInterval;
import com.bytedance.geckox.policy.meta.MetaDataManager;
import com.bytedance.geckox.policy.request.ExceptionRequestPolicy;
import com.bytedance.geckox.policy.request.RequestPolicyManager;
import com.bytedance.geckox.policy.request.RetryRequestPolicy;
import com.bytedance.geckox.policy.request.ThrottleRequestPolicy;
import com.bytedance.geckox.statistic.UploadStatistic;
import com.bytedance.geckox.statistic.model.CheckUpdateData;
import com.bytedance.geckox.utils.AppUtils;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.bytedance.pipeline.InterceptorCallback;
import com.bytedance.pipeline.exception.DataException;
import com.bytedance.pipeline.exception.JsonException;
import com.bytedance.pipeline.exception.NetWorkException;
import com.bytedance.pipeline.exception.RequestInterceptException;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CheckUpdateInterceptor extends Interceptor<Map<String, List<Pair<String, Long>>>, List<UpdatePackage>> {
    private Map<String, RequestModel> deployments;
    private boolean isLoop;
    private LoopInterval.LoopLevel loopLevel;
    private InterceptorCallback mCheckServerChannelVersionCombineCallback;
    private GeckoConfig mConfig;
    private GeckoUpdateListener mListener;
    private CheckUpdateData mMonitorData = new CheckUpdateData();
    private Map<String, String> mRootDirs;
    private OptionCheckUpdateParams optionParams;
    private int reqType;
    private RequestPolicyManager requestPolicyManager;

    @Override // com.bytedance.pipeline.Interceptor
    public /* synthetic */ Object intercept(Chain<List<UpdatePackage>> chain, Map<String, List<Pair<String, Long>>> map) throws Throwable {
        return intercept2((Chain<List<UpdatePackage>>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Map<String, List<Pair<String, Long>>>) ZeusTransformUtils.preCheckCast(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private boolean getInnerRequestByUser() {
        return !this.isLoop && this.optionParams.getInnerRequestByUser();
    }

    private void onNewestVersion(Set<String> set) {
        Map<String, RequestModel> map;
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.isLoop || (map = this.deployments) == null || this.mListener == null) {
            return;
        }
        Iterator<Map.Entry<String, RequestModel>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            RequestModel requestModel = (RequestModel) ZeusTransformUtils.preCheckCast(entry.getValue(), RequestModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (requestModel.getDeployment() != null) {
                Iterator<CheckRequestBodyModel.TargetChannel> it2 = requestModel.getDeployment().getTargetChannels().iterator();
                while (it2.hasNext()) {
                    String str2 = ((CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(it2.next(), CheckRequestBodyModel.TargetChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).channelName;
                    if (set2 == null || !set2.contains(str2)) {
                        Long latestChannelVersion = ResLoadUtils.getLatestChannelVersion(this.mConfig.getResRootDir(), str, str2);
                        long longValue = latestChannelVersion == null ? 0L : latestChannelVersion.longValue();
                        String channelPath = ResLoadUtils.getChannelPath(this.mConfig.getResRootDir(), str, str2, longValue);
                        LocalPackageModel localPackageModel = new LocalPackageModel(str, str2);
                        localPackageModel.setChannelPath(channelPath);
                        localPackageModel.setLatestVersion(longValue);
                        this.mListener.onLocalNewestVersion(localPackageModel);
                    }
                }
            }
        }
    }

    private String getSortedStrByDeployments() {
        TreeMap treeMap = new TreeMap(new Comparator<String>() { // from class: com.bytedance.geckox.interceptors.CheckUpdateInterceptor.1
            @Override // java.util.Comparator
            public /* synthetic */ int compare(String str, String str2) {
                return compare2((String) ZeusTransformUtils.preCheckCast(str, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str2, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: compare, reason: avoid collision after fix types in other method */
            public int compare2(String str, String str2) {
                return str.compareTo(str2);
            }
        });
        Iterator<Map.Entry<String, RequestModel>> it = this.deployments.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            RequestModel requestModel = (RequestModel) ZeusTransformUtils.preCheckCast(entry.getValue(), RequestModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str != null && requestModel != null) {
                treeMap.put(str, requestModel.getDeployment().getSortString());
            }
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = treeMap.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str2 = (String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str3 = (String) ZeusTransformUtils.preCheckCast(entry2.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str2 != null && str3 != null) {
                sb.append(str2);
                sb.append(Constants.KEY_SEPARATOR);
                sb.append(str3);
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.pipeline.Interceptor
    public void initWithArgs(Object... objArr) {
        super.initWithArgs(objArr);
        this.isLoop = ((Boolean) ZeusTransformUtils.preCheckCast(objArr[0], Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        this.mConfig = (GeckoConfig) ZeusTransformUtils.preCheckCast(objArr[1], GeckoConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.deployments = (Map) ZeusTransformUtils.preCheckCast(objArr[2], Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mListener = (GeckoUpdateListener) ZeusTransformUtils.preCheckCast(objArr[3], GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mCheckServerChannelVersionCombineCallback = (InterceptorCallback) ZeusTransformUtils.preCheckCast(objArr[4], InterceptorCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.isLoop) {
            this.loopLevel = (LoopInterval.LoopLevel) ZeusTransformUtils.preCheckCast(objArr[5], LoopInterval.LoopLevel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.optionParams = new OptionCheckUpdateParams();
        } else {
            this.optionParams = (OptionCheckUpdateParams) ZeusTransformUtils.preCheckCast(objArr[5], OptionCheckUpdateParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        this.reqType = ((Integer) ZeusTransformUtils.preCheckCast(getChain().getPipelineData(Constants.PipelineBundleKey.REQ_TYPE), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        this.mRootDirs = GeckoGlobalManager.inst().getAccessKeyDirs();
        String sortedStrByDeployments = getSortedStrByDeployments();
        RequestPolicyManager requestPolicyManager = new RequestPolicyManager();
        this.requestPolicyManager = requestPolicyManager;
        requestPolicyManager.setExceptionRequestPolicy(new ExceptionRequestPolicy(this.reqType, this.mMonitorData));
        this.requestPolicyManager.setRetryRequestPolicy(new RetryRequestPolicy(this.reqType == 2, this.isLoop || this.optionParams.isEnableRetry(), sortedStrByDeployments, new CheckServerRetryCallback(this.mConfig.getCheckUpdateExecutor(), getChain())));
        if (getInnerRequestByUser()) {
            this.requestPolicyManager.setThrottleRequestPolicy(new ThrottleRequestPolicy(this.optionParams.isEnableThrottle(), sortedStrByDeployments, this.mMonitorData));
        }
    }

    /* renamed from: intercept, reason: avoid collision after fix types in other method */
    public Object intercept2(Chain<List<UpdatePackage>> chain, Map<String, List<Pair<String, Long>>> map) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<UpdatePackage> syncRequestServer = syncRequestServer((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (!getInnerRequestByUser()) {
            filterLazyUpdate(syncRequestServer);
        }
        filterMetaDataUpdate(syncRequestServer, getInnerRequestByUser());
        return chain2.proceed(syncRequestServer);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
    
        if (com.bytedance.geckox.policy.lazy.LazyUpdateManager.getOnDemandChannelPackages().containsKey(r4 + com.bytedance.geckox.Constants.KEY_SEPARATOR + r7) != false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void filterLazyUpdate(java.util.List<com.bytedance.geckox.model.UpdatePackage> r12) {
        /*
            r11 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r0, r1)
            java.util.List r12 = (java.util.List) r12
            int r0 = r12.size()
            if (r0 != 0) goto L11
            return
        L11:
            com.bytedance.geckox.GeckoGlobalManager r0 = com.bytedance.geckox.GeckoGlobalManager.inst()
            com.bytedance.geckox.settings.model.GlobalConfigSettings r0 = r0.getGlobalSettings()
            if (r0 == 0) goto Lfb
            com.bytedance.geckox.settings.model.GlobalConfigSettings$ReqMeta r2 = r0.getReqMeta()
            if (r2 == 0) goto Lfb
            com.bytedance.geckox.settings.model.GlobalConfigSettings$ReqMeta r2 = r0.getReqMeta()
            java.util.Map r2 = r2.getLazy()
            if (r2 == 0) goto Lfb
            com.bytedance.geckox.settings.model.GlobalConfigSettings$ReqMeta r0 = r0.getReqMeta()
            java.util.Map r0 = r0.getLazy()
            int r2 = r12.size()
            int r2 = r2 + (-1)
        L39:
            if (r2 < 0) goto Lfb
            java.lang.Object r3 = r12.get(r2)
            java.lang.Class<com.bytedance.geckox.model.UpdatePackage> r4 = com.bytedance.geckox.model.UpdatePackage.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.geckox.model.UpdatePackage r3 = (com.bytedance.geckox.model.UpdatePackage) r3
            java.lang.String r4 = r3.getAccessKey()
            boolean r5 = r0.containsKey(r4)
            if (r5 != 0) goto L53
            goto Lf7
        L53:
            java.lang.Object r5 = r0.get(r4)
            java.lang.Class<com.bytedance.geckox.settings.model.GlobalConfigSettings$LazyItem> r6 = com.bytedance.geckox.settings.model.GlobalConfigSettings.LazyItem.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            com.bytedance.geckox.settings.model.GlobalConfigSettings$LazyItem r5 = (com.bytedance.geckox.settings.model.GlobalConfigSettings.LazyItem) r5
            java.lang.String r6 = r3.getGroupName()
            java.lang.String r7 = r3.getChannel()
            boolean r8 = android.text.TextUtils.isEmpty(r6)
            java.lang.String r9 = "-"
            if (r8 != 0) goto L7f
            java.util.List r8 = r5.getGroups()
            if (r8 == 0) goto L7f
            java.util.List r8 = r5.getGroups()
            boolean r8 = r8.contains(r6)
            if (r8 != 0) goto La1
        L7f:
            java.util.Map r8 = com.bytedance.geckox.policy.lazy.LazyUpdateManager.getOnDemandChannelPackages()
            if (r8 == 0) goto Lcf
            java.util.Map r8 = com.bytedance.geckox.policy.lazy.LazyUpdateManager.getOnDemandChannelPackages()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r4)
            r10.append(r9)
            r10.append(r7)
            java.lang.String r10 = r10.toString()
            boolean r8 = r8.containsKey(r10)
            if (r8 == 0) goto Lcf
        La1:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r5.append(r9)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            com.bytedance.geckox.policy.lazy.LazyUpdateManager.addOnDemandGroupPackages(r5, r3)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r5.append(r9)
            r5.append(r7)
            java.lang.String r4 = r5.toString()
            com.bytedance.geckox.policy.lazy.LazyUpdateManager.addOnDemandChannelPackages(r4, r3)
            r12.remove(r2)
            goto Lf7
        Lcf:
            java.util.List r6 = r5.getChannels()
            if (r6 == 0) goto Lf7
            java.util.List r5 = r5.getChannels()
            boolean r5 = r5.contains(r7)
            if (r5 == 0) goto Lf7
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r5.append(r9)
            r5.append(r7)
            java.lang.String r4 = r5.toString()
            com.bytedance.geckox.policy.lazy.LazyUpdateManager.addOnDemandChannelPackages(r4, r3)
            r12.remove(r2)
        Lf7:
            int r2 = r2 + (-1)
            goto L39
        Lfb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.geckox.interceptors.CheckUpdateInterceptor.filterLazyUpdate(java.util.List):void");
    }

    private void filterMetaDataUpdate(List<UpdatePackage> list, boolean z) {
        List<UpdatePackage> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2.size() == 0) {
            return;
        }
        MetaDataManager.INSTANCE.filterMetaDataUpdate(list2, z);
    }

    private List<UpdatePackage> syncRequestServer(Map<String, List<Pair<String, Long>>> map) throws Exception {
        Response doPost;
        CombineComponentModel combineComponentModel;
        Map<String, List<Pair<String, Long>>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean useBytediff = AppSettingsManager.inst().getUseBytediff();
        String str = useBytediff ? Api.UPDATE_URL_V5 : Api.UPDATE_URL_V4;
        if (this.isLoop) {
            str = useBytediff ? Api.COMBINE_CHECK_URL_V2 : Api.COMBINE_CHECK_URL;
        }
        String str2 = Api.SCHEMA_HTTPS + this.mConfig.getHost() + str;
        try {
            this.mMonitorData.reqType = this.reqType;
            this.mMonitorData.apiVersion = useBytediff ? Constants.ApiVersion.UPDATE_V5 : Constants.ApiVersion.UPDATE_V4;
            if (this.isLoop) {
                this.mMonitorData.apiVersion = useBytediff ? Constants.ApiVersion.COMBINE_V2 : Constants.ApiVersion.COMBINE_V1;
            }
            int availableStoragePatch = AppSettingsManager.inst().getAvailableStoragePatch();
            if (availableStoragePatch > 0 && availableStoragePatch > AppUtils.getAvailableInternalStorageSize()) {
                this.mMonitorData.errCode = Constants.CheckUpdateRequestError.NO_AVAILABLE_STORAGE;
                this.mMonitorData.errorMsg = "cancel request, not available storage";
                throw new RequestInterceptException(Constants.CheckUpdateRequestError.NO_AVAILABLE_STORAGE, "cancel request, not available storage", new Throwable("cancel request, not available storage"));
            }
            String composeRequestBody = composeRequestBody(map2);
            GeckoLogger.d(GeckoClient.TAG, "start get server channel version: " + this.mMonitorData.apiVersion);
            this.requestPolicyManager.prepareRequest();
            INetWork netWork = this.mConfig.getNetWork();
            GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
            if (globalConfig != null) {
                INetWork netWork2 = globalConfig.getNetWork();
                if (ZeusTransformUtils.instanceOf(netWork2, IExtendNetWork.class)) {
                    IExtendNetWork iExtendNetWork = (IExtendNetWork) ZeusTransformUtils.preCheckCast(netWork2, IExtendNetWork.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    GeckoGlobalConfig.IRequestTagHeaderProvider requestTagHeaderProvider = globalConfig.getRequestTagHeaderProvider();
                    HashMap hashMap = new HashMap();
                    if (requestTagHeaderProvider != null) {
                        Pair<String, String> requestTagHeader = requestTagHeaderProvider.getRequestTagHeader(!getInnerRequestByUser());
                        if (requestTagHeader != null) {
                            hashMap.put(requestTagHeader.first, requestTagHeader.second);
                        }
                    }
                    doPost = iExtendNetWork.doPost(str2, composeRequestBody, hashMap);
                } else {
                    doPost = netWork2.doPost(str2, composeRequestBody);
                }
            } else {
                doPost = netWork.doPost(str2, composeRequestBody);
            }
            this.mMonitorData.httpStatus = doPost.code;
            this.mMonitorData.errorMsg = doPost.msg;
            this.mMonitorData.logId = CheckUpdateData.getLogId(doPost.headers);
            ChannelCleanHelper.deleteChannelAfterSwitchEnv((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), doPost);
            if (!TextUtils.isEmpty(this.mMonitorData.logId)) {
                UploadStatistic.latestLogId = this.mMonitorData.logId;
            }
            if (doPost.code == 200) {
                this.requestPolicyManager.requestSuccess();
                String str3 = doPost.body;
                GeckoLogger.d(GeckoClient.TAG, "response,logId:", this.mMonitorData.logId);
                try {
                    com.bytedance.geckox.model.Response response = (com.bytedance.geckox.model.Response) ZeusTransformUtils.preCheckCast(GsonUtil.inst().gson().fromJson(str3, new TypeToken<com.bytedance.geckox.model.Response<CombineComponentModel>>() { // from class: com.bytedance.geckox.interceptors.CheckUpdateInterceptor.2
                    }.getType()), com.bytedance.geckox.model.Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (this.mCheckServerChannelVersionCombineCallback != null && (combineComponentModel = (CombineComponentModel) ZeusTransformUtils.preCheckCast(response.data, CombineComponentModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                        this.mCheckServerChannelVersionCombineCallback.onInterceptorSuccess(combineComponentModel.getGlobalConfig().getCheckUpdate());
                    }
                    if (response.status == 0) {
                        if (response.data == 0) {
                            this.mMonitorData.errorMsg = "check update error：response.data==null";
                            UploadStatistic.uploadCheckUpdate(this.mMonitorData);
                            throw new DataException("check update error：response.data==null");
                        }
                        AbandonChannelClenUtils.clean(this.reqType, ((CombineComponentModel) ZeusTransformUtils.preCheckCast(response.data, CombineComponentModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getUniversalStrategies(), this.mRootDirs, this.mListener);
                        List<UpdatePackage> packages = ((CombineComponentModel) ZeusTransformUtils.preCheckCast(response.data, CombineComponentModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackages();
                        if (packages == null || packages.isEmpty()) {
                            onNewestVersion(null);
                            return new ArrayList();
                        }
                        Iterator<UpdatePackage> it = packages.iterator();
                        while (it.hasNext()) {
                            UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(it.next(), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            updatePackage.setLocalVersion(getLocalVersion((List) ZeusTransformUtils.preCheckCast(map2.get(updatePackage.getAccessKey()), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), updatePackage.getChannel()));
                            updatePackage.setLogId(this.mMonitorData.logId);
                            updatePackage.setApiVersion(this.mMonitorData.apiVersion);
                        }
                        return packages;
                    }
                    if (response.status == 2000) {
                        onNewestVersion(null);
                        return new ArrayList();
                    }
                    String str4 = "check update error，unknown status code，response.status：" + response.status;
                    this.mMonitorData.errorMsg = str4;
                    UploadStatistic.uploadCheckUpdate(this.mMonitorData);
                    throw new DataException(str4);
                } catch (Exception e) {
                    this.mMonitorData.errorMsg = "json parse failed：" + e.getMessage();
                    UploadStatistic.uploadCheckUpdate(this.mMonitorData);
                    throw new JsonException("json parse failed：" + str3 + " caused by:" + e.getMessage(), e);
                }
            }
            this.requestPolicyManager.requestFail();
            throw new NetworkErrorException("net work get failed, code: " + doPost.code + ", url:" + str2);
        } catch (RequestInterceptException e2) {
            UploadStatistic.uploadCheckUpdate(this.mMonitorData);
            throw e2;
        } catch (IOException e3) {
            this.requestPolicyManager.requestFail();
            this.mMonitorData.errorMsg = e3.getMessage();
            UploadStatistic.uploadCheckUpdate(this.mMonitorData);
            throw e3;
        } catch (Exception e4) {
            UploadStatistic.uploadCheckUpdate(this.mMonitorData);
            throw new NetWorkException("request failed：url:" + str2 + ", caused by:" + e4.getMessage(), e4);
        }
    }

    private long getLocalVersion(List<Pair<String, Long>> list, String str) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            return 0L;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equals(str)) {
                return ((Long) ZeusTransformUtils.preCheckCast(pair.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            }
        }
        return 0L;
    }

    private String composeRequestBody(Map<String, List<Pair<String, Long>>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        CheckRequestBodyModel checkRequestBodyModel = new CheckRequestBodyModel();
        checkRequestBodyModel.setCommon(GeckoGlobalManager.inst().getCommon());
        Map<String, Map<String, OptionCheckUpdateParams.CustomValue>> customValueParams = GeckoGlobalManager.inst().getCustomValueParams();
        HashMap hashMap = new HashMap();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            HashMap hashMap2 = new HashMap();
            Iterator it2 = ((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it2.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                CheckRequestBodyModel.LocalChannel localChannel = new CheckRequestBodyModel.LocalChannel();
                localChannel.localVersion = (Long) ZeusTransformUtils.preCheckCast(pair.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                hashMap2.put(pair.first, localChannel);
            }
            hashMap.put(entry.getKey(), hashMap2);
        }
        checkRequestBodyModel.setLocal(hashMap);
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        Iterator<String> it3 = this.deployments.keySet().iterator();
        while (it3.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            hashMap3.put(str, ((RequestModel) ZeusTransformUtils.preCheckCast(this.deployments.get(str), RequestModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDeployment());
            HashMap hashMap5 = new HashMap();
            if (customValueParams != null && customValueParams.get(str) != null) {
                Iterator it4 = ((Map) ZeusTransformUtils.preCheckCast(customValueParams.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it4.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    hashMap5.put(entry2.getKey(), ((OptionCheckUpdateParams.CustomValue) ZeusTransformUtils.preCheckCast(entry2.getValue(), OptionCheckUpdateParams.CustomValue.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getValue());
                }
            }
            if (hashMap5.get(Constants.CUSTOM_KEY_BUSINESS_VERSION) == null) {
                if (GeckoGlobalManager.inst().getGlobalConfig() != null) {
                    hashMap5.put(Constants.CUSTOM_KEY_BUSINESS_VERSION, GeckoGlobalManager.inst().getGlobalConfig().getAppVersion());
                } else {
                    hashMap5.put(Constants.CUSTOM_KEY_BUSINESS_VERSION, this.mConfig.getAppVersion());
                }
            }
            if (((RequestModel) ZeusTransformUtils.preCheckCast(this.deployments.get(str), RequestModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCustom() != null) {
                hashMap5.putAll(((RequestModel) ZeusTransformUtils.preCheckCast(this.deployments.get(str), RequestModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCustom());
            }
            hashMap4.put(str, hashMap5);
        }
        checkRequestBodyModel.setCustom(hashMap4);
        checkRequestBodyModel.setDeployments(hashMap3);
        CheckRequestBodyModel.RequestMeta requestMeta = new CheckRequestBodyModel.RequestMeta(this.reqType);
        LoopInterval.LoopLevel loopLevel = this.loopLevel;
        if (loopLevel != null) {
            requestMeta.setCombineLevel(loopLevel.name());
        }
        checkRequestBodyModel.setRequestMeta(requestMeta);
        return GsonUtil.inst().gson().toJson(checkRequestBodyModel);
    }
}
