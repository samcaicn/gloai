package com.bytedance.geckox.settings;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.clean.ChannelCleanHelper;
import com.bytedance.geckox.gson.GsonUtil;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.Common;
import com.bytedance.geckox.net.Api;
import com.bytedance.geckox.net.IExtendNetWork;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import com.bytedance.geckox.policy.ebretry.ExponentialBackoffRetry;
import com.bytedance.geckox.policy.ebretry.IEBRetryTask;
import com.bytedance.geckox.settings.event.GlobalSettingsObservableManager;
import com.bytedance.geckox.settings.event.Observer;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.geckox.settings.model.SettingsLocal;
import com.bytedance.geckox.settings.model.SettingsRequestBody;
import com.bytedance.geckox.statistic.UploadStatistic;
import com.bytedance.geckox.statistic.model.CheckUpdateData;
import com.bytedance.geckox.statistic.model.SettingsUpdateData;
import com.bytedance.geckox.task.DailyTask;
import com.bytedance.geckox.task.HandlerTask;
import com.bytedance.geckox.task.HandlerTimerTaskManager;
import com.bytedance.geckox.utils.AppUtils;
import com.bytedance.geckox.utils.MD5Utils;
import com.bytedance.geckox.utils.ThreadPool;
import com.bytedance.pipeline.exception.DataException;
import com.bytedance.pipeline.exception.JsonException;
import com.bytedance.pipeline.exception.NetWorkException;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GlobalSettingsManager {
    private GlobalConfigSettings mConfigSettings;
    private Context mContext;
    private ExponentialBackoffRetry mExponentialBackoffRetry;
    private GeckoGlobalConfig mGlobalConfig;
    private int mSettingsVersion;
    private boolean mIsFirstSettingsResponse = true;
    private AtomicBoolean mIsInit = new AtomicBoolean(false);
    private AtomicBoolean mIsFetch = new AtomicBoolean(false);
    private GlobalSettingsObservableManager mGlobalSettingsObservableManager = new GlobalSettingsObservableManager();
    private GlobalSettingsStoreManager mSettingsStoreManager = new GlobalSettingsStoreManager();

    public GlobalSettingsManager(GeckoGlobalConfig geckoGlobalConfig) {
        String str;
        String str2;
        this.mGlobalConfig = geckoGlobalConfig;
        this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(geckoGlobalConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SettingsLocal settingsLocal = GlobalSettingsStoreManager.getSettingsLocal(this.mContext);
        String name = this.mGlobalConfig.getEnv().name();
        String appVersion = this.mGlobalConfig.getAppVersion();
        String str3 = null;
        if (settingsLocal != null) {
            String env = settingsLocal.getEnv();
            str2 = settingsLocal.getAppVersion();
            str3 = settingsLocal.getAccessKeysMd5();
            str = env;
        } else {
            str = null;
            str2 = null;
        }
        GlobalSettingsStoreManager.putSettingsLocal(this.mContext, new SettingsLocal(name, appVersion, str3));
        if (name.equals(str) && appVersion.equals(str2)) {
            GlobalConfigSettings settings = this.mSettingsStoreManager.getSettings(this.mContext);
            this.mConfigSettings = settings;
            if (settings != null) {
                this.mSettingsVersion = settings.getVersion();
            }
        } else {
            this.mSettingsStoreManager.deleteSettings(this.mContext);
        }
        this.mExponentialBackoffRetry = new ExponentialBackoffRetry(new IEBRetryTask() { // from class: com.bytedance.geckox.settings.GlobalSettingsManager.1
            @Override // com.bytedance.geckox.policy.ebretry.IEBRetryTask
            public void execute() {
                GeckoLogger.d(GeckoClient.TAG, "sync global settings retry");
                GlobalSettingsManager.this.syncGlobalSettings(2, false);
            }
        });
    }

    public GlobalConfigSettings getGlobalSettings() {
        return this.mConfigSettings;
    }

    public boolean isFetch() {
        return this.mIsFetch.get();
    }

    public void syncGlobalSettings(final int i, final boolean z) {
        GeckoLogger.d(GeckoClient.TAG, "sync global settings start,req type:" + i + ",is reset:" + z);
        ThreadPool.inst().getDefaultCheckUpdateExecutor().execute(new Runnable() { // from class: com.bytedance.geckox.settings.GlobalSettingsManager.2
            @Override // java.lang.Runnable
            public void run() {
                if (i == 1) {
                    GlobalSettingsManager.this.mIsFetch.set(true);
                }
                if (GlobalSettingsManager.this.mIsInit.compareAndSet(false, true)) {
                    GeckoRegisterManager.registerDirAndCustomParams((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(GlobalSettingsManager.this.mContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                if (z) {
                    GlobalSettingsManager.this.mSettingsVersion = 0;
                }
                try {
                    GlobalSettingsManager globalSettingsManager = GlobalSettingsManager.this;
                    globalSettingsManager.syncRequestServer(i, globalSettingsManager.mGlobalConfig, GlobalSettingsManager.this.mSettingsVersion);
                } catch (Throwable th) {
                    try {
                        GeckoLogger.d(GeckoClient.TAG, "sync global settings exception", th);
                        if (ZeusTransformUtils.instanceOf(th.getCause(), NetWorkException.class)) {
                            GlobalSettingsManager.this.mExponentialBackoffRetry.retry();
                        }
                        GlobalSettingsManager.this.mIsFirstSettingsResponse = true;
                        HandlerTimerTaskManager.inst().cancel(0);
                        GlobalSettingsManager.this.mGlobalSettingsObservableManager.notifyFinish();
                        if (i != 1) {
                        }
                    } finally {
                        GlobalSettingsManager.this.mGlobalSettingsObservableManager.notifyFinish();
                        if (i == 1) {
                            DailyTask.doTask();
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncRequestServer(int i, GeckoGlobalConfig geckoGlobalConfig, int i2) throws Exception {
        Response doPost;
        Pair<String, String> requestTagHeader;
        SettingsUpdateData settingsUpdateData = new SettingsUpdateData();
        settingsUpdateData.apiVersion = Constants.ApiVersion.SETTINGS_V1;
        settingsUpdateData.reqType = i;
        String str = Api.SCHEMA_HTTPS + geckoGlobalConfig.getHost() + Api.SETTINGS_URL;
        ArrayList arrayList = new ArrayList();
        try {
            String composeRequestBody = composeRequestBody(i, geckoGlobalConfig, i2, arrayList);
            GeckoLogger.d(GeckoClient.TAG, "settings request:", composeRequestBody);
            INetWork netWork = geckoGlobalConfig.getNetWork();
            GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
            if (globalConfig != null && ZeusTransformUtils.instanceOf(netWork, IExtendNetWork.class)) {
                IExtendNetWork iExtendNetWork = (IExtendNetWork) ZeusTransformUtils.preCheckCast(netWork, IExtendNetWork.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                GeckoGlobalConfig.IRequestTagHeaderProvider requestTagHeaderProvider = globalConfig.getRequestTagHeaderProvider();
                HashMap hashMap = new HashMap();
                if (requestTagHeaderProvider != null && (requestTagHeader = requestTagHeaderProvider.getRequestTagHeader(true)) != null) {
                    hashMap.put(requestTagHeader.first, requestTagHeader.second);
                }
                doPost = iExtendNetWork.doPost(str, composeRequestBody, hashMap);
            } else {
                doPost = netWork.doPost(str, composeRequestBody);
            }
            settingsUpdateData.httpStatus = doPost.code;
            settingsUpdateData.logId = CheckUpdateData.getLogId(doPost.headers);
            GeckoLogger.d(GeckoClient.TAG, "settings response log id", settingsUpdateData.logId);
            ChannelCleanHelper.deleteChannelAfterSwitchEnv((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(geckoGlobalConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), doPost);
            if (doPost.code == 200) {
                String str2 = doPost.body;
                try {
                    com.bytedance.geckox.model.Response<GlobalConfigSettings> response = (com.bytedance.geckox.model.Response) ZeusTransformUtils.preCheckCast(GsonUtil.inst().gson().fromJson(str2, new TypeToken<com.bytedance.geckox.model.Response<GlobalConfigSettings>>() { // from class: com.bytedance.geckox.settings.GlobalSettingsManager.3
                    }.getType()), com.bytedance.geckox.model.Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (response.status != 2100) {
                        settingsUpdateData.errCode = response.status;
                        settingsUpdateData.errorMsg = response.msg;
                        UploadStatistic.uploadSettingsUpdate(settingsUpdateData);
                    }
                    handleResponse(response, geckoGlobalConfig, arrayList);
                    return;
                } catch (Exception e) {
                    String str3 = "json parse failed：" + str2 + " caused by:" + e.getMessage();
                    settingsUpdateData.errorMsg = str3;
                    UploadStatistic.uploadSettingsUpdate(settingsUpdateData);
                    throw new JsonException(str3, e);
                }
            }
            settingsUpdateData.errCode = doPost.code;
            settingsUpdateData.errorMsg = doPost.msg;
            throw new NetworkErrorException("net work get failed, code: " + doPost.code + ", url:" + str);
        } catch (IOException e2) {
            settingsUpdateData.errorMsg = e2.getMessage();
            UploadStatistic.uploadSettingsUpdate(settingsUpdateData);
            throw new NetWorkException("request failed：url:" + str, e2);
        } catch (IllegalStateException e3) {
            settingsUpdateData.errorMsg = e3.getMessage();
            UploadStatistic.uploadSettingsUpdate(settingsUpdateData);
            throw e3;
        } catch (Exception e4) {
            settingsUpdateData.errorMsg = e4.getMessage();
            UploadStatistic.uploadSettingsUpdate(settingsUpdateData);
            throw new NetWorkException("request failed：url:" + str, e4);
        }
    }

    private void handleResponse(com.bytedance.geckox.model.Response<GlobalConfigSettings> response, GeckoGlobalConfig geckoGlobalConfig, List<String> list) throws Exception {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (response.status == 0 || response.status == 1103) {
            if (response.data == null) {
                throw new DataException("get settings error,response data is null");
            }
            String stringListToMd5 = MD5Utils.stringListToMd5(list2);
            SettingsLocal settingsLocal = GlobalSettingsStoreManager.getSettingsLocal((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(geckoGlobalConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (settingsLocal == null) {
                settingsLocal = new SettingsLocal(geckoGlobalConfig.getEnv().name(), geckoGlobalConfig.getAppVersion());
            }
            settingsLocal.setAccessKeysMd5(stringListToMd5);
            GlobalSettingsStoreManager.putSettingsLocal((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(geckoGlobalConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), settingsLocal);
            this.mExponentialBackoffRetry.stopRetry();
            this.mIsFirstSettingsResponse = false;
            GlobalConfigSettings globalConfigSettings = (GlobalConfigSettings) ZeusTransformUtils.preCheckCast(response.data, GlobalConfigSettings.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.mConfigSettings = globalConfigSettings;
            this.mSettingsVersion = globalConfigSettings.getVersion();
            this.mSettingsStoreManager.putSettings(this.mContext, this.mConfigSettings);
            HandlerTimerTaskManager.inst().cancel(0);
            this.mGlobalSettingsObservableManager.notifyUpdate((GlobalConfigSettings) ZeusTransformUtils.preCheckCast(response.data, GlobalConfigSettings.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            scheduleSettings();
            return;
        }
        this.mExponentialBackoffRetry.stopRetry();
        this.mGlobalSettingsObservableManager.onRequestError(response.status, "request failed, , code=" + response.status + ", " + response.msg);
        GeckoLogger.d(GeckoClient.TAG, "settings loop stop");
        if (response.status == 2103) {
            this.mSettingsStoreManager.deleteSettings(this.mContext);
            this.mConfigSettings = null;
            this.mSettingsVersion = 0;
            this.mIsFirstSettingsResponse = false;
            HandlerTimerTaskManager.inst().cancel(0);
            this.mGlobalSettingsObservableManager.notifyUpdate(null);
            return;
        }
        if (this.mIsFirstSettingsResponse) {
            this.mIsFirstSettingsResponse = false;
            scheduleSettings();
        }
    }

    private String composeRequestBody(int i, GeckoGlobalConfig geckoGlobalConfig, int i2, List<String> list) throws NoSuchAlgorithmException {
        OptionCheckUpdateParams.CustomValue customValue;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SettingsRequestBody settingsRequestBody = new SettingsRequestBody();
        Common common = new Common(geckoGlobalConfig.getAppId(), geckoGlobalConfig.getAppVersion(), geckoGlobalConfig.getDeviceId(), geckoGlobalConfig.getRegion());
        common.appName = AppUtils.getApplicationName((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(geckoGlobalConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        settingsRequestBody.setCommon(common);
        settingsRequestBody.setSettings(new SettingsRequestBody.Settings(i2, geckoGlobalConfig.getEnv().getVal()));
        Map<String, Map<String, OptionCheckUpdateParams.CustomValue>> customValueParams = GeckoGlobalManager.inst().getCustomValueParams();
        if (customValueParams != null && !customValueParams.isEmpty()) {
            HashMap hashMap = new HashMap();
            Iterator<Map.Entry<String, Map<String, OptionCheckUpdateParams.CustomValue>>> it = customValueParams.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (entry.getValue() != null && (customValue = (OptionCheckUpdateParams.CustomValue) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(Constants.CUSTOM_KEY_BUSINESS_VERSION), OptionCheckUpdateParams.CustomValue.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                    String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put(Constants.CUSTOM_KEY_BUSINESS_VERSION, customValue.getValue());
                    hashMap.put(str, hashMap2);
                    list2.add(str);
                }
            }
            Collections.sort(list2);
            if (i == 0) {
                String stringListToMd5 = MD5Utils.stringListToMd5(list2);
                SettingsLocal settingsLocal = GlobalSettingsStoreManager.getSettingsLocal((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(geckoGlobalConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                if (settingsLocal != null && stringListToMd5.equals(settingsLocal.getAccessKeysMd5())) {
                    throw new IllegalStateException("business version has not been updated");
                }
            }
            settingsRequestBody.setCustom(hashMap);
        }
        return GsonUtil.inst().gson().toJson(settingsRequestBody);
    }

    private void scheduleSettings() {
        GlobalConfigSettings.GlobalConfig globalConfig;
        GlobalConfigSettings.SettingsPollingConfig checkUpdate;
        GlobalConfigSettings globalConfigSettings = this.mConfigSettings;
        if (globalConfigSettings == null || (globalConfig = globalConfigSettings.getGlobalConfig()) == null || globalConfig.getPollEnable() != 1 || (checkUpdate = globalConfig.getCheckUpdate()) == null) {
            return;
        }
        long interval = checkUpdate.getInterval() * 1000;
        HandlerTimerTaskManager.inst().schedule(new SettingsTimerTask(), interval, interval);
    }

    public void subscribeGlobalSettingsEvent(Observer observer) {
        this.mGlobalSettingsObservableManager.subscribe(observer);
    }

    public void unSubscribeGlobalSettingsEvent(Observer observer) {
        this.mGlobalSettingsObservableManager.unSubscribe(observer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class SettingsTimerTask extends HandlerTask {
        @Override // com.bytedance.geckox.task.HandlerTask
        public int taskType() {
            return 0;
        }

        private SettingsTimerTask() {
        }

        @Override // com.bytedance.geckox.task.HandlerTask
        public void execute() {
            GlobalSettingsManager.this.syncGlobalSettings(3, false);
        }
    }
}
