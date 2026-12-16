package com.bytedance.geckox.policy.loop;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.CheckRequestParamModel;
import com.bytedance.geckox.policy.loop.model.LoopInterval;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LoopManager {
    private GeckoConfig mConfig;
    private AtomicBoolean mEnable;
    private Map<String, Integer> mLoopInterval;
    private Map<String, LoopPolicy> mLoopQueue;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class SingletonHolder {
        private static LoopManager instance = new LoopManager();

        private SingletonHolder() {
        }
    }

    public static LoopManager inst() {
        return SingletonHolder.instance;
    }

    private LoopManager() {
        this.mLoopQueue = new ConcurrentHashMap();
        this.mLoopInterval = new ConcurrentHashMap();
        this.mEnable = new AtomicBoolean(true);
        this.mLoopInterval.put(LoopInterval.LoopLevel.lv_1.name(), 600);
        this.mLoopInterval.put(LoopInterval.LoopLevel.lv_2.name(), Integer.valueOf(Constants.CombineRequestInterval.LV2));
        this.mLoopInterval.put(LoopInterval.LoopLevel.lv_3.name(), Integer.valueOf(Constants.CombineRequestInterval.LV3));
    }

    public void init() {
        GeckoLogger.d(GeckoClient.TAG, "loop manager init");
        this.mConfig = GeckoGlobalManager.inst().getDefaultGeckoConfig();
    }

    public void setLoopQueue(Map<String, GlobalConfigSettings.GeckoPollingConfig> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int interval = ((GlobalConfigSettings.GeckoPollingConfig) ZeusTransformUtils.preCheckCast(entry.getValue(), GlobalConfigSettings.GeckoPollingConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getInterval();
            LoopPolicy loopPolicy = (LoopPolicy) ZeusTransformUtils.preCheckCast(this.mLoopQueue.get(str), LoopPolicy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (loopPolicy == null) {
                loopPolicy = new LoopPolicy(str, ((Integer) ZeusTransformUtils.preCheckCast(this.mLoopInterval.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                loopPolicy.setOnLoopCallback(new OnLoopCallbackImpl(this.mConfig, LoopInterval.LoopLevel.valueOf(str)));
                this.mLoopQueue.put(str, loopPolicy);
            }
            this.mLoopInterval.put(str, Integer.valueOf(interval));
            loopPolicy.addLoopDeployments(((GlobalConfigSettings.GeckoPollingConfig) ZeusTransformUtils.preCheckCast(entry.getValue(), GlobalConfigSettings.GeckoPollingConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCombine());
            if (this.mEnable.get()) {
                loopPolicy.setInterval(interval);
                loopPolicy.startLoop();
            }
        }
    }

    public void setEnable(boolean z) {
        GeckoLogger.d(GeckoClient.TAG, "loop enable update", Boolean.valueOf(z));
        this.mEnable.set(z);
        if (z) {
            return;
        }
        stopAllLoop();
    }

    public void startLoop(String str, List<String> list, Map<String, List<CheckRequestBodyModel.TargetChannel>> map, OptionCheckUpdateParams optionCheckUpdateParams) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, List<CheckRequestBodyModel.TargetChannel>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LoopPolicy initLoop = initLoop(optionCheckUpdateParams);
        if (initLoop != null) {
            initLoop.addLoopDeployments(str, list2, map2, optionCheckUpdateParams.getCustomParam());
            if (this.mEnable.get()) {
                initLoop.startLoop();
            }
        }
    }

    public void startLoop(Map<String, CheckRequestParamModel> map, OptionCheckUpdateParams optionCheckUpdateParams) {
        Map<String, CheckRequestParamModel> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LoopPolicy initLoop = initLoop(optionCheckUpdateParams);
        if (initLoop != null) {
            initLoop.addLoopDeployments(map2, optionCheckUpdateParams.getCustomParam());
            if (this.mEnable.get()) {
                initLoop.startLoop();
            }
        }
    }

    private LoopPolicy initLoop(OptionCheckUpdateParams optionCheckUpdateParams) {
        LoopInterval.LoopLevel loopLevel = optionCheckUpdateParams.getLoopLevel();
        if (loopLevel == null) {
            return null;
        }
        String name = loopLevel.name();
        if (this.mLoopQueue.get(name) != null) {
            return (LoopPolicy) ZeusTransformUtils.preCheckCast(this.mLoopQueue.get(name), LoopPolicy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        LoopPolicy loopPolicy = new LoopPolicy(name, ((Integer) ZeusTransformUtils.preCheckCast(this.mLoopInterval.get(name), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
        loopPolicy.setOnLoopCallback(new OnLoopCallbackImpl(this.mConfig, loopLevel));
        this.mLoopQueue.put(loopLevel.name(), loopPolicy);
        return loopPolicy;
    }

    public synchronized void setLoopInterval(Map<String, LoopInterval> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null) {
            return;
        }
        GeckoLogger.d(GeckoClient.TAG, "loop interval update", map2);
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LoopPolicy loopPolicy = (LoopPolicy) ZeusTransformUtils.preCheckCast(this.mLoopQueue.get(str), LoopPolicy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LoopInterval loopInterval = (LoopInterval) ZeusTransformUtils.preCheckCast(map2.get(str), LoopInterval.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (loopPolicy != null && loopInterval != null) {
                loopPolicy.setInterval(loopInterval.getInterval());
                this.mLoopInterval.put(str, Integer.valueOf(loopInterval.getInterval()));
            }
        }
    }

    public void stopLoop(LoopInterval.LoopLevel loopLevel) {
        GeckoLogger.d(GeckoClient.TAG, "loop stop", loopLevel);
        LoopPolicy loopPolicy = (LoopPolicy) ZeusTransformUtils.preCheckCast(this.mLoopQueue.get(loopLevel.name()), LoopPolicy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (loopPolicy != null) {
            loopPolicy.stopLoop();
        }
    }

    public void stopAllLoop() {
        GeckoLogger.d(GeckoClient.TAG, "loop stop");
        Iterator<String> it = this.mLoopQueue.keySet().iterator();
        while (it.hasNext()) {
            LoopPolicy loopPolicy = (LoopPolicy) ZeusTransformUtils.preCheckCast(this.mLoopQueue.get(it.next()), LoopPolicy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (loopPolicy != null) {
                loopPolicy.stopLoop();
            }
        }
    }
}
