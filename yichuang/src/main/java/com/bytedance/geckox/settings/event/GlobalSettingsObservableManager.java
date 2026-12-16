package com.bytedance.geckox.settings.event;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GlobalSettingsObservableManager implements Observable {
    private List<Observer> observers;

    @Override // com.bytedance.geckox.settings.event.Observable
    public void subscribe(Observer observer) {
        if (this.observers == null) {
            this.observers = new CopyOnWriteArrayList();
        }
        this.observers.add(observer);
    }

    @Override // com.bytedance.geckox.settings.event.Observable
    public void unSubscribe(Observer observer) {
        List<Observer> list = this.observers;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.observers.remove(observer);
    }

    @Override // com.bytedance.geckox.settings.event.Observable
    public void notifyUpdate(GlobalConfigSettings globalConfigSettings) {
        List<Observer> list = this.observers;
        if (list == null || list.isEmpty()) {
            return;
        }
        GeckoLogger.d(GeckoClient.TAG, "global settings notify update");
        Iterator<Observer> it = this.observers.iterator();
        while (it.hasNext()) {
            ((Observer) ZeusTransformUtils.preCheckCast(it.next(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).didUpdate(globalConfigSettings);
        }
    }

    @Override // com.bytedance.geckox.settings.event.Observable
    public void notifyFinish() {
        List<Observer> list = this.observers;
        if (list == null || list.isEmpty()) {
            return;
        }
        GeckoLogger.d(GeckoClient.TAG, "global settings notify finish");
        Iterator<Observer> it = this.observers.iterator();
        while (it.hasNext()) {
            ((Observer) ZeusTransformUtils.preCheckCast(it.next(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).didFinish();
        }
    }

    @Override // com.bytedance.geckox.settings.event.Observable
    public void onRequestError(int i, String str) {
        List<Observer> list = this.observers;
        if (list == null || list.isEmpty()) {
            return;
        }
        GeckoLogger.d(GeckoClient.TAG, "global settings notify request error");
        Iterator<Observer> it = this.observers.iterator();
        while (it.hasNext()) {
            ((Observer) ZeusTransformUtils.preCheckCast(it.next(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onRequestError(i, str);
        }
    }
}
