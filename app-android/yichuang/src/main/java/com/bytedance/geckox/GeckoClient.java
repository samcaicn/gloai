package com.bytedance.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.clean.cache.CachePolicy;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.CheckRequestParamModel;
import com.bytedance.geckox.policy.lazy.LazyUpdateManager;
import com.bytedance.geckox.policy.loop.LoopManager;
import com.bytedance.geckox.policy.sync.SyncManager;
import com.bytedance.geckox.policy.v4.V4CheckUpdateRequestManager;
import com.bytedance.geckox.utils.LibLoader;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class GeckoClient {
    public static final String GECKO_ROOT_DIR = "gecko_offline_res_x";
    public static final String TAG = "gecko-debug-tag";
    private static GeckoGlobalConfig mGlobalConfig;
    private GeckoConfig mConfig;
    private File mGeckoRootDir;
    private LazyUpdateManager mLazyUpdateManager;

    private GeckoClient(GeckoConfig geckoConfig) {
        this.mConfig = geckoConfig;
        this.mGeckoRootDir = geckoConfig.getResRootDir();
        LazyUpdateManager lazyUpdateManager = new LazyUpdateManager();
        this.mLazyUpdateManager = lazyUpdateManager;
        lazyUpdateManager.init(geckoConfig);
    }

    public static GeckoClient create(GeckoConfig geckoConfig) {
        if (geckoConfig == null) {
            throw new IllegalArgumentException("config == null");
        }
        List<String> accessKeys = geckoConfig.getAccessKeys();
        if (accessKeys == null || accessKeys.isEmpty()) {
            throw new IllegalArgumentException("access key empty");
        }
        try {
            Iterator<String> it = geckoConfig.getAccessKeys().iterator();
            while (it.hasNext()) {
                GeckoGlobalManager.inst().registerAccessKey2Dir((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), geckoConfig.getResRootDir().getAbsolutePath());
            }
        } catch (IllegalArgumentException e) {
            GeckoLogger.d(TAG, "gecko client register root dir failed", e.getMessage());
        }
        LibLoader.init((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(geckoConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        GeckoClient geckoClient = new GeckoClient(geckoConfig);
        GeckoClientManager.INSTANCE.registerGeckoClient(geckoConfig.getAccessKey(), geckoClient);
        SyncManager.inst().init(geckoConfig);
        V4CheckUpdateRequestManager.inst().init(geckoConfig);
        initGlobalConfig(geckoConfig);
        return geckoClient;
    }

    @Deprecated
    public void checkUpdateTarget(List<String> list, GeckoUpdateListener geckoUpdateListener) {
        checkUpdateTarget((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null, geckoUpdateListener);
    }

    @Deprecated
    public void checkUpdateTarget(List<String> list, Map<String, Object> map, GeckoUpdateListener geckoUpdateListener) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new CheckRequestBodyModel.TargetChannel((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        hashMap.put(this.mConfig.getAccessKey(), arrayList);
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setEnableThrottle(false);
        optionCheckUpdateParams.setListener(geckoUpdateListener);
        if (map2 != null) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put(this.mConfig.getAccessKey(), map2);
            optionCheckUpdateParams.setCustomParam(hashMap2);
        }
        checkUpdateMulti("", hashMap, optionCheckUpdateParams);
    }

    public void checkUpdateMulti() {
        checkUpdateMulti(Constants.DEFAULT_GROUP, null, null, null);
    }

    public void checkUpdateMulti(String str) {
        checkUpdateMulti(str, null, null, null);
    }

    public void checkUpdateMulti(String str, Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        checkUpdateMulti(str, null, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    public void checkUpdateMulti(Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        checkUpdateMulti(Constants.DEFAULT_GROUP, null, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    public void checkUpdateMulti(Map<String, List<CheckRequestBodyModel.TargetChannel>> map, GeckoUpdateListener geckoUpdateListener) {
        checkUpdateMulti(Constants.DEFAULT_GROUP, null, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), geckoUpdateListener);
    }

    public void checkUpdateMulti(String str, GeckoUpdateListener geckoUpdateListener) {
        checkUpdateMulti(str, null, null, geckoUpdateListener);
    }

    public void checkUpdateMulti(String str, GeckoUpdateListener geckoUpdateListener, Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        checkUpdateMulti(str, null, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), geckoUpdateListener);
    }

    public void checkUpdateMulti(String str, Map<String, Map<String, Object>> map, Map<String, List<CheckRequestBodyModel.TargetChannel>> map2, GeckoUpdateListener geckoUpdateListener) {
        Map<String, Map<String, Object>> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, List<CheckRequestBodyModel.TargetChannel>> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        OptionCheckUpdateParams listener = new OptionCheckUpdateParams().setListener(geckoUpdateListener);
        if (map3 != null) {
            listener.setCustomParam(map3);
        }
        checkUpdateMulti(str, map4, listener);
    }

    public void checkUpdateMulti(String str, Map<String, List<CheckRequestBodyModel.TargetChannel>> map, OptionCheckUpdateParams optionCheckUpdateParams) {
        Map<String, List<CheckRequestBodyModel.TargetChannel>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean isGeckoEnable = GeckoGlobalManager.inst().isGeckoEnable();
        GeckoLogger.d(TAG, "gecko update enable:", Boolean.valueOf(isGeckoEnable));
        if (!isGeckoEnable) {
            if (optionCheckUpdateParams == null || optionCheckUpdateParams.getListener() == null) {
                return;
            }
            optionCheckUpdateParams.getListener().onCheckServerVersionFail(null, new IllegalStateException("gecko is disabled"));
            return;
        }
        if (!checkTargetChannel(map2)) {
            throw new IllegalArgumentException("target keys are not in deployments keys");
        }
        if (TextUtils.isEmpty(str)) {
            str = Constants.DEFAULT_GROUP;
        }
        if (optionCheckUpdateParams == null) {
            optionCheckUpdateParams = new OptionCheckUpdateParams();
        }
        if (optionCheckUpdateParams.isLazyUpdate()) {
            this.mLazyUpdateManager.lazyUpdate(str, map2, optionCheckUpdateParams);
            return;
        }
        boolean isGeckoThrottleEnable = GeckoGlobalManager.inst().isGeckoThrottleEnable(optionCheckUpdateParams.isEnableThrottle());
        GeckoLogger.d(TAG, "gecko update throttle enable:", Boolean.valueOf(isGeckoThrottleEnable));
        optionCheckUpdateParams.setEnableThrottle(isGeckoThrottleEnable);
        if (!optionCheckUpdateParams.isLazyUpdate() && this.mConfig.isLoopCheck() && optionCheckUpdateParams != null && optionCheckUpdateParams.getLoopLevel() != null) {
            LoopManager.inst().startLoop(str, this.mConfig.getAccessKeys(), map2, optionCheckUpdateParams);
        }
        optionCheckUpdateParams.setInnerRequestByUser(true);
        this.mConfig.getCheckUpdateExecutor().execute(new Runnable(this, str, map2, optionCheckUpdateParams) { // from class: com.bytedance.geckox.GeckoClient.1
            final /* synthetic */ GeckoClient this$0;
            final /* synthetic */ OptionCheckUpdateParams val$finalOptionParams;
            final /* synthetic */ String val$gType;
            final /* synthetic */ Map val$targetChannels;

            {
                Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$targetChannels = map3;
                this.val$finalOptionParams = optionCheckUpdateParams;
            }

            @Override // java.lang.Runnable
            public void run() {
                CachePolicy cachePolicy;
                GeckoLogger.d(GeckoClient.TAG, "start check update...", this.val$gType);
                if (this.this$0.mConfig.getCacheConfig() != null) {
                    cachePolicy = this.this$0.mConfig.getCacheConfig().getCachePolicy();
                    cachePolicy.attach(this.this$0.mConfig.getCacheConfig(), this.this$0.mConfig.getResRootDir(), this.this$0.mConfig.getAccessKeys());
                } else {
                    cachePolicy = null;
                }
                try {
                    try {
                        OptionCheckUpdateParams optionCheckUpdateParams2 = this.val$finalOptionParams;
                        if (optionCheckUpdateParams2 != null && optionCheckUpdateParams2.getListener() != null) {
                            this.val$finalOptionParams.getListener().onUpdateFinish();
                        }
                        if (cachePolicy != null) {
                            cachePolicy.append();
                        }
                        GeckoLogger.d(GeckoClient.TAG, "all channel update finished");
                    } catch (Exception e) {
                        GeckoLogger.w(GeckoClient.TAG, "Gecko update failed:", e);
                        OptionCheckUpdateParams optionCheckUpdateParams3 = this.val$finalOptionParams;
                        if (optionCheckUpdateParams3 != null && optionCheckUpdateParams3.getListener() != null) {
                            this.val$finalOptionParams.getListener().onUpdateFinish();
                        }
                        if (cachePolicy != null) {
                            cachePolicy.append();
                        }
                        GeckoLogger.d(GeckoClient.TAG, "all channel update finished");
                    }
                } catch (Throwable th) {
                    OptionCheckUpdateParams optionCheckUpdateParams4 = this.val$finalOptionParams;
                    if (optionCheckUpdateParams4 != null && optionCheckUpdateParams4.getListener() != null) {
                        this.val$finalOptionParams.getListener().onUpdateFinish();
                    }
                    if (cachePolicy != null) {
                        cachePolicy.append();
                    }
                    GeckoLogger.d(GeckoClient.TAG, "all channel update finished");
                    throw th;
                }
            }
        });
    }

    public void checkUpdateMulti(Map<String, CheckRequestParamModel> map, OptionCheckUpdateParams optionCheckUpdateParams) {
        Map<String, CheckRequestParamModel> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean isGeckoEnable = GeckoGlobalManager.inst().isGeckoEnable();
        GeckoLogger.d(TAG, "gecko update enable:", Boolean.valueOf(isGeckoEnable));
        if (!isGeckoEnable) {
            if (optionCheckUpdateParams == null || optionCheckUpdateParams.getListener() == null) {
                return;
            }
            optionCheckUpdateParams.getListener().onCheckServerVersionFail(null, new IllegalStateException("gecko is disabled"));
            return;
        }
        if (!checkTargetChannelAndGroup(map2)) {
            throw new IllegalArgumentException("requestParams is null or target keys are not in deployments keys");
        }
        if (optionCheckUpdateParams == null) {
            optionCheckUpdateParams = new OptionCheckUpdateParams();
        }
        boolean isGeckoThrottleEnable = GeckoGlobalManager.inst().isGeckoThrottleEnable(optionCheckUpdateParams.isEnableThrottle());
        GeckoLogger.d(TAG, "gecko update throttle enable:", Boolean.valueOf(isGeckoThrottleEnable));
        optionCheckUpdateParams.setEnableThrottle(isGeckoThrottleEnable);
        if (this.mConfig.isLoopCheck() && optionCheckUpdateParams != null && optionCheckUpdateParams.getLoopLevel() != null) {
            LoopManager.inst().startLoop(map2, optionCheckUpdateParams);
        }
        optionCheckUpdateParams.setInnerRequestByUser(true);
        this.mConfig.getCheckUpdateExecutor().execute(new Runnable(this, map2, optionCheckUpdateParams) { // from class: com.bytedance.geckox.GeckoClient.2
            final /* synthetic */ GeckoClient this$0;
            final /* synthetic */ OptionCheckUpdateParams val$finalOptionParams;
            final /* synthetic */ Map val$requestParams;

            {
                Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$requestParams = map3;
                this.val$finalOptionParams = optionCheckUpdateParams;
            }

            @Override // java.lang.Runnable
            public void run() {
                CachePolicy cachePolicy;
                if (this.this$0.mConfig.getCacheConfig() != null) {
                    cachePolicy = this.this$0.mConfig.getCacheConfig().getCachePolicy();
                    cachePolicy.attach(this.this$0.mConfig.getCacheConfig(), this.this$0.mConfig.getResRootDir(), this.this$0.mConfig.getAccessKeys());
                } else {
                    cachePolicy = null;
                }
                try {
                    try {
                        OptionCheckUpdateParams optionCheckUpdateParams2 = this.val$finalOptionParams;
                        if (optionCheckUpdateParams2 != null && optionCheckUpdateParams2.getListener() != null) {
                            this.val$finalOptionParams.getListener().onUpdateFinish();
                        }
                        if (cachePolicy == null) {
                            return;
                        }
                    } catch (Exception e) {
                        GeckoLogger.w(GeckoClient.TAG, "Gecko update failed:", e);
                        OptionCheckUpdateParams optionCheckUpdateParams3 = this.val$finalOptionParams;
                        if (optionCheckUpdateParams3 != null && optionCheckUpdateParams3.getListener() != null) {
                            this.val$finalOptionParams.getListener().onUpdateFinish();
                        }
                        if (cachePolicy == null) {
                            return;
                        }
                    }
                    cachePolicy.append();
                } catch (Throwable th) {
                    OptionCheckUpdateParams optionCheckUpdateParams4 = this.val$finalOptionParams;
                    if (optionCheckUpdateParams4 != null && optionCheckUpdateParams4.getListener() != null) {
                        this.val$finalOptionParams.getListener().onUpdateFinish();
                    }
                    if (cachePolicy != null) {
                        cachePolicy.append();
                    }
                    throw th;
                }
            }
        });
    }

    public void registerCheckUpdate(Map<String, CheckRequestParamModel> map, OptionCheckUpdateParams optionCheckUpdateParams, Map<String, String> map2) {
        Map<String, CheckRequestParamModel> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!GeckoGlobalManager.inst().isGeckoEnable()) {
            if (optionCheckUpdateParams == null || optionCheckUpdateParams.getListener() == null) {
                return;
            }
            optionCheckUpdateParams.getListener().onCheckServerVersionFail(null, new IllegalStateException("gecko is disabled"));
            return;
        }
        if (map4 == null || map4.isEmpty()) {
            throw new IllegalArgumentException("appVersion is required param");
        }
        Iterator<String> it = map3.keySet().iterator();
        if (optionCheckUpdateParams == null) {
            optionCheckUpdateParams = new OptionCheckUpdateParams();
        }
        Map<String, Map<String, Object>> customParam = optionCheckUpdateParams.getCustomParam();
        if (customParam == null) {
            customParam = new HashMap<>();
        }
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            HashMap hashMap = new HashMap();
            if (!map4.containsKey(str)) {
                throw new IllegalArgumentException("There is an accessKey contained in requestParams but not in appVersion");
            }
            hashMap.put(Constants.CUSTOM_KEY_BUSINESS_VERSION, map4.get(str));
            Map map5 = (Map) ZeusTransformUtils.preCheckCast(customParam.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map5 != null) {
                map5.putAll(hashMap);
            } else {
                customParam.put(str, hashMap);
            }
        }
        V4CheckUpdateRequestManager.inst().enqueueRequest(this, map3, optionCheckUpdateParams);
    }

    public void addCustomParams(Map<String, Map<String, OptionCheckUpdateParams.CustomValue>> map) {
        GeckoGlobalManager.inst().addCustomValueParams((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private boolean checkTargetChannel(Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 != null && !map2.isEmpty()) {
            List<String> accessKeys = this.mConfig.getAccessKeys();
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Iterator<String> it2 = accessKeys.iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    if (TextUtils.equals((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                        z = true;
                    }
                }
                if (!z) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean checkTargetChannelAndGroup(Map<String, CheckRequestParamModel> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null) {
            return false;
        }
        Set keySet = map2.keySet();
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            CheckRequestParamModel checkRequestParamModel = (CheckRequestParamModel) ZeusTransformUtils.preCheckCast(map2.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), CheckRequestParamModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (TextUtils.isEmpty(checkRequestParamModel.getGroup())) {
                checkRequestParamModel.setGroup(Constants.DEFAULT_GROUP);
            }
        }
        return GeckoGlobalManager.inst().getAccessKeyDirs().keySet().containsAll(keySet);
    }

    public void resetDeviceId(String str) {
        if (this.mConfig == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.mConfig.setDeviceId(str);
        if (GeckoGlobalManager.inst().getCommon() != null) {
            GeckoGlobalManager.inst().getCommon().deviceId = str;
        }
    }

    public GeckoConfig getConfig() {
        return this.mConfig;
    }

    public void release() {
        LoopManager.inst().stopAllLoop();
    }

    private static void initGlobalConfig(GeckoConfig geckoConfig) {
        if (geckoConfig != null && mGlobalConfig == null) {
            mGlobalConfig = new GeckoGlobalConfig.Builder((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(geckoConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).env(GeckoGlobalConfig.ENVType.DEV).appId(geckoConfig.getAppId()).statisticMonitor(geckoConfig.getStatisticMonitor()).appVersion(geckoConfig.getAppVersion()).deviceId(geckoConfig.getDeviceId()).netStack(geckoConfig.getNetWork()).host(geckoConfig.getHost()).region(geckoConfig.getRegion()).build();
        }
    }

    public static GeckoGlobalConfig getTempGlobalConfig() {
        return mGlobalConfig;
    }

    public void resetHost(String str) {
        GeckoGlobalConfig geckoGlobalConfig;
        if (TextUtils.isEmpty(str) || (geckoGlobalConfig = mGlobalConfig) == null) {
            return;
        }
        geckoGlobalConfig.setHost(str);
    }
}
