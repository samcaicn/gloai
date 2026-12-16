package com.bytedance.geckox;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.Common;
import com.bytedance.geckox.policy.loop.LoopManager;
import com.bytedance.geckox.policy.meta.MetaDataManager;
import com.bytedance.geckox.policy.queue.UpdateTaskManager;
import com.bytedance.geckox.policy.sync.SyncManager;
import com.bytedance.geckox.policy.v4.SyncQueueRequestManager;
import com.bytedance.geckox.policy.v4.UpdateModel;
import com.bytedance.geckox.settings.GeckoRegisterManager;
import com.bytedance.geckox.settings.GlobalSettingsManager;
import com.bytedance.geckox.settings.IGeckoRegister;
import com.bytedance.geckox.settings.event.Observer;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.geckox.spi.GeckoServiceManager;
import com.bytedance.geckox.statistic.UpdateListeners;
import com.bytedance.geckox.statistic.UploadStatistic;
import com.bytedance.geckox.statistic.monitor.MonitorManager;
import com.bytedance.geckox.task.HandlerTask;
import com.bytedance.geckox.task.HandlerTimerTaskManager;
import com.bytedance.geckox.utils.AppUtils;
import com.bytedance.geckox.utils.LibLoader;
import com.ss.android.ugc.aweme.framework.services.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GeckoGlobalManager {
    private static boolean mEnable = true;
    private volatile GeckoConfig defaultGeckoConfig;
    private Map<String, String> mAccessKeyDirs;
    private Common mCommon;
    private Context mContext;
    private Map<String, Map<String, OptionCheckUpdateParams.CustomValue>> mCustomValueParams;
    private GeckoGlobalConfig mGlobalConfig;
    private AtomicBoolean mHasInit;
    private long mInitTime;
    private boolean mIsCombineStart;
    private GlobalSettingsManager mSettingManager;
    private SyncQueueRequestManager mSyncQueueRequestManager;
    private UpdateTaskManager mUpdateTaskManager;

    private GeckoGlobalManager() {
        this.mHasInit = new AtomicBoolean(false);
        this.mIsCombineStart = false;
        this.mAccessKeyDirs = new ConcurrentHashMap();
        this.mCustomValueParams = new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class SingletonHolder {
        private static GeckoGlobalManager instance = new GeckoGlobalManager();

        private SingletonHolder() {
        }
    }

    public static GeckoGlobalManager inst() {
        return SingletonHolder.instance;
    }

    public void registerGeckoForPlugin(String str, String str2, Map<String, OptionCheckUpdateParams.CustomValue> map) {
        registerGecko(str, str2, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1);
    }

    public void registerGecko(String str, String str2, Map<String, OptionCheckUpdateParams.CustomValue> map, int i) {
        Map<String, OptionCheckUpdateParams.CustomValue> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str)) {
            GeckoLogger.d(GeckoClient.TAG, "gecko register failed:accessKey is invalid");
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            registerAccessKey2Dir(str, str2);
        }
        if (map2 != null) {
            registerCustomParams(str, map2);
        }
        triggerUpdateByOccasion("occasion_gecko_register-" + str, i, true);
    }

    public void registerGecko(IGeckoRegister iGeckoRegister) {
        registerGecko((IGeckoRegister) ZeusTransformUtils.wrapperContextForParams(iGeckoRegister, IGeckoRegister.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1);
    }

    public void registerGecko(IGeckoRegister iGeckoRegister, final int i) {
        IGeckoRegister iGeckoRegister2 = (IGeckoRegister) ZeusTransformUtils.wrapperContextForParams(iGeckoRegister, IGeckoRegister.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoLogger.d(GeckoClient.TAG, "register gecko,update priority:" + i);
        if (iGeckoRegister2 == null) {
            return;
        }
        if (!hasInit()) {
            GeckoLogger.d(GeckoClient.TAG, "register gecko,global gecko has not been initialized");
            GeckoServiceManager.inst().bindService(IGeckoRegister.class, iGeckoRegister2);
            return;
        }
        Pair<String, Boolean> register = GeckoRegisterManager.register((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), getGlobalConfig().getEnv(), iGeckoRegister2);
        if (register == null) {
            return;
        }
        final String str = (String) ZeusTransformUtils.preCheckCast(register.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(register.second, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        GlobalSettingsManager globalSettingsManager = this.mSettingManager;
        if (globalSettingsManager == null || !globalSettingsManager.isFetch()) {
            GeckoLogger.d(GeckoClient.TAG, "register gecko,gecko has not been fetched");
            return;
        }
        if (booleanValue) {
            this.mSettingManager.syncGlobalSettings(0, true);
            HandlerTimerTaskManager.inst().schedule(new HandlerTask() { // from class: com.bytedance.geckox.GeckoGlobalManager.1
                @Override // com.bytedance.geckox.task.HandlerTask
                public int taskType() {
                    return 6;
                }

                @Override // com.bytedance.geckox.task.HandlerTask
                public void execute() {
                    GeckoLogger.d(GeckoClient.TAG, "register gecko try to trigger update");
                    GeckoGlobalManager.this.triggerUpdateByOccasion("occasion_gecko_register-" + str, i, true);
                }
            }, 1300L);
            return;
        }
        GeckoLogger.d(GeckoClient.TAG, "register gecko try to trigger update");
        triggerUpdateByOccasion("occasion_gecko_register-" + str, i, true);
    }

    public void registerAccessKey2Dir(String str, String str2) {
        String str3 = (String) ZeusTransformUtils.preCheckCast(this.mAccessKeyDirs.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str3)) {
            this.mAccessKeyDirs.put(str, str2);
            GeckoLogger.d(GeckoClient.TAG, "gecko register root dir,accessKey:" + str + ",root dir:" + str2);
            return;
        }
        if (str3.endsWith("/")) {
            str3 = str3.substring(0, str3.length() - 1);
        }
        if (str2.endsWith("/")) {
            str2 = str2.substring(0, str2.length() - 1);
        }
        if (str3.equals(str2)) {
            return;
        }
        String format = String.format("oldPath: %s, newPath: %s, stackTrace: %s", str3, str2, Log.getStackTraceString(new Throwable()));
        GeckoLogger.d(GeckoClient.TAG, String.format("registerAccessKey2Dir error for ak: %s, %s", str, format), true);
        UploadStatistic.uploadEvent(1, 11, format, str, 0L);
    }

    public void registerAccessKey2DirOverride(String str, String str2) {
        String str3 = (String) ZeusTransformUtils.preCheckCast(this.mAccessKeyDirs.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mAccessKeyDirs.put(str, str2);
        if (TextUtils.isEmpty(str3)) {
            GeckoLogger.d(GeckoClient.TAG, "registerAccessKey2DirOverride, accessKey:" + str + ",root dir:" + str2);
            return;
        }
        if (str3.equals(str2)) {
            return;
        }
        GeckoLogger.d(GeckoClient.TAG, String.format("registerAccessKey2DirOverride error for ak[%s]: %s, %s", str, str3, str2), true);
        UploadStatistic.uploadEvent(1, 10, "oldPath: " + str3 + ", newPath: " + str2, str, 0L);
    }

    public Map<String, String> getAccessKeyDirs() {
        return this.mAccessKeyDirs;
    }

    public long getInitTime() {
        return this.mInitTime;
    }

    public void init(GeckoGlobalConfig geckoGlobalConfig) {
        this.mHasInit.set(true);
        this.mGlobalConfig = geckoGlobalConfig;
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(geckoGlobalConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mContext = wrapperContext;
        LibLoader.init(wrapperContext);
        LoopManager.inst().init();
        SyncManager.inst().init();
        this.mInitTime = System.currentTimeMillis();
        UpdateListeners.addStatisticEventListener();
        HandlerTimerTaskManager.inst();
        MonitorManager.inst().init((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(geckoGlobalConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), geckoGlobalConfig);
        this.mUpdateTaskManager = new UpdateTaskManager();
    }

    public GeckoConfig getDefaultGeckoConfig() {
        if (this.defaultGeckoConfig == null) {
            GeckoGlobalConfig globalConfig = getGlobalConfig();
            if (globalConfig == null) {
                return null;
            }
            this.defaultGeckoConfig = new GeckoConfig.Builder((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(globalConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).appId(globalConfig.getAppId()).appVersion(globalConfig.getAppVersion()).deviceId(globalConfig.getDeviceId()).netStack(globalConfig.getNetWork()).statisticMonitor(globalConfig.getStatisticMonitor()).host(globalConfig.getHost()).accessKey("gecko").allLocalAccessKeys("gecko").build();
        }
        return this.defaultGeckoConfig;
    }

    public Common getCommon() {
        GeckoGlobalConfig geckoGlobalConfig = this.mGlobalConfig;
        if (geckoGlobalConfig == null) {
            GeckoGlobalConfig tempGlobalConfig = GeckoClient.getTempGlobalConfig();
            Common common = new Common(tempGlobalConfig.getAppId(), tempGlobalConfig.getAppVersion(), tempGlobalConfig.getDeviceId(), tempGlobalConfig.getRegion());
            common.appName = AppUtils.getApplicationName((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return common;
        }
        if (this.mCommon == null) {
            Common common2 = new Common(geckoGlobalConfig.getAppId(), this.mGlobalConfig.getAppVersion(), this.mGlobalConfig.getDeviceId(), this.mGlobalConfig.getRegion());
            this.mCommon = common2;
            common2.appName = AppUtils.getApplicationName(this.mContext);
        }
        return this.mCommon;
    }

    public Context getContext() {
        GeckoGlobalConfig tempGlobalConfig;
        if (this.mGlobalConfig == null && (tempGlobalConfig = GeckoClient.getTempGlobalConfig()) != null) {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(tempGlobalConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return this.mContext;
    }

    public void addCustomValueParams(Map<String, Map<String, OptionCheckUpdateParams.CustomValue>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Map<String, OptionCheckUpdateParams.CustomValue> map3 = (Map) ZeusTransformUtils.preCheckCast(map2.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map3 != null) {
                setCustomParams(str, map3, this.mCustomValueParams);
            }
        }
    }

    public void registerCustomParams(String str, Map<String, OptionCheckUpdateParams.CustomValue> map) {
        Map<String, OptionCheckUpdateParams.CustomValue> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoLogger.d(GeckoClient.TAG, "gecko register custom params,accessKey:" + str + ",custom params:" + map2.keySet());
        setCustomParams(str, map2, this.mCustomValueParams);
    }

    private void setCustomParams(String str, Map<String, OptionCheckUpdateParams.CustomValue> map, Map<String, Map<String, OptionCheckUpdateParams.CustomValue>> map2) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str) || map3 == null || map3.isEmpty()) {
            return;
        }
        Map map5 = (Map) ZeusTransformUtils.preCheckCast(map4.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map5 != null) {
            map5.putAll(map3);
        } else {
            map4.put(str, map3);
        }
    }

    public Map<String, Map<String, OptionCheckUpdateParams.CustomValue>> getCustomValueParams() {
        return this.mCustomValueParams;
    }

    public boolean hasInit() {
        return this.mHasInit.get();
    }

    public GeckoGlobalConfig getGlobalConfig() {
        ensureInit();
        return this.mGlobalConfig;
    }

    public GlobalConfigSettings getGlobalSettings() {
        ensureInit();
        if (this.mGlobalConfig == null) {
            return null;
        }
        ensureSettingsManagerInit();
        GlobalSettingsManager globalSettingsManager = this.mSettingManager;
        if (globalSettingsManager == null) {
            return null;
        }
        return globalSettingsManager.getGlobalSettings();
    }

    public void syncGlobalSettings() {
        ensureInit();
        if (this.mGlobalConfig == null) {
            throw new IllegalArgumentException("Please init GeckoGlobalConfig first");
        }
        ensureSettingsManagerInit();
        this.mSettingManager.syncGlobalSettings(1, false);
        MetaDataManager.INSTANCE.initMetaData();
    }

    public boolean isGeckoEnable() {
        GlobalConfigSettings globalSettings = getGlobalSettings();
        if (globalSettings != null && globalSettings.getReqMeta() != null) {
            mEnable = mEnable && globalSettings.getReqMeta().getEnable() == 1;
        }
        GeckoLogger.d(GeckoClient.TAG, "gecko update enable:", Boolean.valueOf(mEnable));
        return mEnable;
    }

    public boolean isGeckoThrottleEnable(boolean z) {
        GlobalConfigSettings globalSettings = getGlobalSettings();
        if (globalSettings == null || globalSettings.getReqMeta() == null) {
            return z;
        }
        return (globalSettings.getReqMeta().getFreControlEnable() == 1) && z;
    }

    public boolean isGeckoCombineEnable() {
        boolean isGeckoEnable = isGeckoEnable();
        GlobalConfigSettings globalSettings = getGlobalSettings();
        if (globalSettings != null && globalSettings.getReqMeta() != null) {
            isGeckoEnable = isGeckoEnable && globalSettings.getReqMeta().getPollEnable() == 1;
        }
        GeckoLogger.d(GeckoClient.TAG, "gecko update combine enable:", Boolean.valueOf(isGeckoEnable));
        return isGeckoEnable;
    }

    private synchronized void ensureInit() {
        IGeckoGlobalInit iGeckoGlobalInit;
        if (!hasInit() && (iGeckoGlobalInit = (IGeckoGlobalInit) ZeusTransformUtils.preCheckCast(e.a().b(IGeckoGlobalInit.class), IGeckoGlobalInit.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && iGeckoGlobalInit.getGeckoGlobalConfig() != null) {
            init(iGeckoGlobalInit.getGeckoGlobalConfig());
        }
    }

    private synchronized void ensureSettingsManagerInit() {
        if (this.mSettingManager == null) {
            this.mSettingManager = new GlobalSettingsManager(this.mGlobalConfig);
            subscribeGlobalSettingsEvent(new GlobalObserver());
        }
    }

    public void resetDeviceId(String str) {
        GeckoGlobalConfig geckoGlobalConfig;
        ensureInit();
        if (TextUtils.isEmpty(str) || (geckoGlobalConfig = this.mGlobalConfig) == null) {
            return;
        }
        geckoGlobalConfig.setDeviceId(str);
        Common common = this.mCommon;
        if (common != null) {
            common.deviceId = str;
        }
    }

    public void subscribeGlobalSettingsEvent(Observer observer) {
        GlobalSettingsManager globalSettingsManager = this.mSettingManager;
        if (globalSettingsManager == null) {
            return;
        }
        globalSettingsManager.subscribeGlobalSettingsEvent(observer);
    }

    public void unSubscribeGlobalSettingsEvent(Observer observer) {
        GlobalSettingsManager globalSettingsManager = this.mSettingManager;
        if (globalSettingsManager == null) {
            return;
        }
        globalSettingsManager.unSubscribeGlobalSettingsEvent(observer);
    }

    public void registerAccessKeyUpdateOccasion(String str, String str2) {
        SyncQueueRequestManager.registerAccessKeyUpdateOccasion(str, str2);
    }

    public void registerGroupUpdateOccasion(String str, String str2, List<String> list) {
        SyncQueueRequestManager.registerGroupUpdateOccasion(str, str2, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void registerChannelUpdateOccasion(String str, String str2, List<String> list) {
        SyncQueueRequestManager.registerChannelUpdateOccasion(str, str2, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public boolean triggerUpdateByOccasion(String str) {
        SyncQueueRequestManager syncQueueRequestManager = this.mSyncQueueRequestManager;
        if (syncQueueRequestManager == null) {
            return false;
        }
        return syncQueueRequestManager.triggerUpdateOccasion(str, 0, false);
    }

    public boolean triggerUpdateByOccasion(String str, int i, boolean z) {
        SyncQueueRequestManager syncQueueRequestManager = this.mSyncQueueRequestManager;
        if (syncQueueRequestManager == null) {
            return false;
        }
        return syncQueueRequestManager.triggerUpdateOccasion(str, i, z);
    }

    public boolean triggerUpdateByOccasionLately(String str) {
        SyncQueueRequestManager syncQueueRequestManager = this.mSyncQueueRequestManager;
        if (syncQueueRequestManager == null) {
            return false;
        }
        return syncQueueRequestManager.triggerUpdateOccasionLately(str, 0, false);
    }

    public void cancelTriggerUpdate(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SyncQueueRequestManager syncQueueRequestManager = this.mSyncQueueRequestManager;
        if (syncQueueRequestManager != null) {
            syncQueueRequestManager.cancelTriggerUpdate(str);
        }
        Map<String, List<GlobalConfigSettings.SyncItem>> occasion4UpdateMap = getOccasion4UpdateMap();
        UpdateTaskManager updateTaskManager = this.mUpdateTaskManager;
        if (updateTaskManager != null) {
            updateTaskManager.cancelUpdateTask(str, occasion4UpdateMap);
        }
    }

    public static Map<String, Map<String, UpdateModel>> getOccasion4RequestMap() {
        return SyncQueueRequestManager.getOccasion4RequestMap();
    }

    public Map<String, List<GlobalConfigSettings.SyncItem>> getOccasion4UpdateMap() {
        SyncQueueRequestManager syncQueueRequestManager = this.mSyncQueueRequestManager;
        if (syncQueueRequestManager == null) {
            return null;
        }
        return syncQueueRequestManager.getOccasion4UpdateMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class GlobalObserver extends Observer {
        @Override // com.bytedance.geckox.settings.event.Observer
        public void didFinish() {
        }

        private GlobalObserver() {
        }

        @Override // com.bytedance.geckox.settings.event.Observer
        public void didUpdate(GlobalConfigSettings globalConfigSettings) {
            initSyncAndCombine(globalConfigSettings);
        }

        @Override // com.bytedance.geckox.settings.event.Observer
        public void onRequestError(int i, String str) {
            super.onRequestError(i, str);
            if (i != 2103) {
                if (GeckoGlobalManager.this.mIsCombineStart) {
                    return;
                }
                GeckoGlobalManager.this.mIsCombineStart = true;
                initSyncAndCombine(GeckoGlobalManager.this.getGlobalSettings());
                return;
            }
            LoopManager.inst().stopAllLoop();
        }

        private void initSyncAndCombine(GlobalConfigSettings globalConfigSettings) {
            if (GeckoGlobalManager.this.mGlobalConfig == null || globalConfigSettings == null || globalConfigSettings.getReqMeta() == null) {
                return;
            }
            if (GeckoGlobalManager.this.mSyncQueueRequestManager == null) {
                GeckoGlobalManager.this.mSyncQueueRequestManager = new SyncQueueRequestManager();
            }
            GeckoGlobalManager.this.mSyncQueueRequestManager.startUp(GeckoGlobalManager.this.mInitTime, globalConfigSettings.getReqMeta());
            LoopManager.inst().setEnable(GeckoGlobalManager.this.isGeckoCombineEnable());
            LoopManager.inst().setLoopQueue(globalConfigSettings.getReqMeta().getCheckUpdate());
        }
    }

    public static void registerGeckoUpdateListener(GeckoUpdateListener geckoUpdateListener) {
        UpdateListeners.registerGeckoUpdateListener(geckoUpdateListener);
    }

    public static void unregisterGeckoUpdateListener(GeckoUpdateListener geckoUpdateListener) {
        UpdateListeners.unregisterGeckoUpdateListener(geckoUpdateListener);
    }

    public UpdateTaskManager getUpdateTaskManager() {
        return this.mUpdateTaskManager;
    }

    public void pauseAllUpdate(long... jArr) {
        UpdateTaskManager updateTaskManager = this.mUpdateTaskManager;
        if (updateTaskManager == null) {
            return;
        }
        updateTaskManager.pauseUpdate();
        if (jArr.length > 0) {
            HandlerTimerTaskManager.inst().cancel(8);
            HandlerTimerTaskManager.inst().schedule(new HandlerTask() { // from class: com.bytedance.geckox.GeckoGlobalManager.2
                @Override // com.bytedance.geckox.task.HandlerTask
                public int taskType() {
                    return 8;
                }

                @Override // com.bytedance.geckox.task.HandlerTask
                public void execute() {
                    GeckoGlobalManager.this.resumeAllUpdate();
                }
            }, jArr[0] * 1000);
        }
    }

    public void resumeAllUpdate() {
        UpdateTaskManager updateTaskManager = this.mUpdateTaskManager;
        if (updateTaskManager == null) {
            return;
        }
        updateTaskManager.resumeUpdate();
    }
}
