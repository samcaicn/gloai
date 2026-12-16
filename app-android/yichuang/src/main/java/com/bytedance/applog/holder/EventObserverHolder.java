package com.bytedance.applog.holder;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.IEventObserver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class EventObserverHolder {
    private final Map<Integer, CopyOnWriteArraySet<IEventObserver>> mEventObserverMap = new ConcurrentHashMap();

    public void onEvent(int i, String str, String str2, String str3, long j, long j2, String str4) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        if (noStage(i) || (copyOnWriteArraySet = (CopyOnWriteArraySet) ZeusTransformUtils.preCheckCast(this.mEventObserverMap.get(Integer.valueOf(i)), CopyOnWriteArraySet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((IEventObserver) ZeusTransformUtils.preCheckCast(it.next(), IEventObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onEvent(str, str2, str3, j, j2, str4);
        }
    }

    public void onEventV3(int i, String str, JSONObject jSONObject) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        if (noStage(i) || (copyOnWriteArraySet = (CopyOnWriteArraySet) ZeusTransformUtils.preCheckCast(this.mEventObserverMap.get(Integer.valueOf(i)), CopyOnWriteArraySet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((IEventObserver) ZeusTransformUtils.preCheckCast(it.next(), IEventObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onEventV3(str, jSONObject);
        }
    }

    public void onMiscEvent(int i, String str, JSONObject jSONObject) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        if (noStage(i) || (copyOnWriteArraySet = (CopyOnWriteArraySet) ZeusTransformUtils.preCheckCast(this.mEventObserverMap.get(Integer.valueOf(i)), CopyOnWriteArraySet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((IEventObserver) ZeusTransformUtils.preCheckCast(it.next(), IEventObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onMiscEvent(str, jSONObject);
        }
    }

    public void addEventObserver(int i, IEventObserver iEventObserver) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        IEventObserver iEventObserver2 = (IEventObserver) ZeusTransformUtils.wrapperContextForParams(iEventObserver, IEventObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (noStage(i)) {
            this.mEventObserverMap.put(Integer.valueOf(i), new CopyOnWriteArraySet<>());
        }
        if (iEventObserver2 == null || (copyOnWriteArraySet = (CopyOnWriteArraySet) ZeusTransformUtils.preCheckCast(this.mEventObserverMap.get(Integer.valueOf(i)), CopyOnWriteArraySet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        copyOnWriteArraySet.add(iEventObserver2);
    }

    public void removeEventObserver(IEventObserver iEventObserver) {
        IEventObserver iEventObserver2 = (IEventObserver) ZeusTransformUtils.wrapperContextForParams(iEventObserver, IEventObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iEventObserver2 != null) {
            Iterator<Map.Entry<Integer, CopyOnWriteArraySet<IEventObserver>>> it = this.mEventObserverMap.entrySet().iterator();
            while (it.hasNext()) {
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getValue(), CopyOnWriteArraySet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (copyOnWriteArraySet != null && copyOnWriteArraySet.contains(iEventObserver2)) {
                    copyOnWriteArraySet.remove(iEventObserver2);
                }
            }
        }
    }

    public int getObserverSize() {
        return this.mEventObserverMap.values().size();
    }

    public boolean noStage(int i) {
        return !this.mEventObserverMap.containsKey(Integer.valueOf(i));
    }
}
