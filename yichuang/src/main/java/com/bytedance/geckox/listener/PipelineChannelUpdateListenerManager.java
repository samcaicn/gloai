package com.bytedance.geckox.listener;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PipelineChannelUpdateListenerManager {
    private static Map<String, Map<String, List<GeckoUpdateListener>>> updateChannelListeners;

    private PipelineChannelUpdateListenerManager() {
        updateChannelListeners = new ConcurrentHashMap();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class SingletonHolder {
        private static PipelineChannelUpdateListenerManager instance = new PipelineChannelUpdateListenerManager();

        private SingletonHolder() {
        }
    }

    public static PipelineChannelUpdateListenerManager inst() {
        return SingletonHolder.instance;
    }

    public synchronized void addChannelListener(String str, String str2, GeckoUpdateListener geckoUpdateListener) {
        List<GeckoUpdateListener> synchronizedList;
        Map<String, List<GeckoUpdateListener>> map = (Map) ZeusTransformUtils.preCheckCast(updateChannelListeners.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map != null) {
            synchronizedList = (List) ZeusTransformUtils.preCheckCast(map.get(str2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (synchronizedList == null) {
                synchronizedList = Collections.synchronizedList(new ArrayList());
            }
        } else {
            map = new ConcurrentHashMap<>();
            synchronizedList = Collections.synchronizedList(new ArrayList());
        }
        synchronizedList.add(geckoUpdateListener);
        map.put(str2, synchronizedList);
        updateChannelListeners.put(str, map);
    }

    public List<GeckoUpdateListener> getGeckoUpdateListener(String str, String str2) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(updateChannelListeners.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map != null) {
            return (List) ZeusTransformUtils.preCheckCast(map.get(str2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public synchronized List<GeckoUpdateListener> popGeckoUpdateListener(String str, String str2) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(updateChannelListeners.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map == null) {
            return null;
        }
        return (List) ZeusTransformUtils.preCheckCast(map.remove(str2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
