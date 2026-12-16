package com.bytedance.android.livesdkapi.base;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BaseNextLiveData<T> extends MutableLiveData<T> {
    private int mLatestVersion = -1;
    private Map<androidx.lifecycle.Observer, NextObserver> nextObserverMap = new HashMap();

    public void observe(LifecycleOwner lifecycleOwner, androidx.lifecycle.Observer<T> observer) {
        observe((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (androidx.lifecycle.Observer) ZeusTransformUtils.wrapperContextForParams(observer, androidx.lifecycle.Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
    }

    public void observe(LifecycleOwner lifecycleOwner, androidx.lifecycle.Observer<T> observer, boolean z) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        androidx.lifecycle.Observer observer2 = (androidx.lifecycle.Observer) ZeusTransformUtils.wrapperContextForParams(observer, androidx.lifecycle.Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.nextObserverMap.containsKey(observer2)) {
            return;
        }
        NextObserver nextObserver = new NextObserver(this, this.mLatestVersion, observer2, z);
        this.nextObserverMap.put(observer2, nextObserver);
        super.observe(lifecycleOwner2, nextObserver);
    }

    public void observeForever(androidx.lifecycle.Observer<T> observer) {
        observeForever((androidx.lifecycle.Observer) ZeusTransformUtils.wrapperContextForParams(observer, androidx.lifecycle.Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
    }

    public void observeForever(androidx.lifecycle.Observer<T> observer, boolean z) {
        androidx.lifecycle.Observer observer2 = (androidx.lifecycle.Observer) ZeusTransformUtils.wrapperContextForParams(observer, androidx.lifecycle.Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.nextObserverMap.containsKey(observer2)) {
            return;
        }
        NextObserver nextObserver = new NextObserver(this, this.mLatestVersion, observer2, z);
        this.nextObserverMap.put(observer2, nextObserver);
        super.observeForever(nextObserver);
    }

    public void removeObserver(androidx.lifecycle.Observer<T> observer) {
        androidx.lifecycle.Observer observer2 = (androidx.lifecycle.Observer) ZeusTransformUtils.wrapperContextForParams(observer, androidx.lifecycle.Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        NextObserver nextObserver = (NextObserver) ZeusTransformUtils.preCheckCast(this.nextObserverMap.remove(observer2), NextObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (nextObserver != null) {
            super.removeObserver(nextObserver);
            return;
        }
        super.removeObserver(observer2);
        if (ZeusTransformUtils.instanceOf(observer2, NextObserver.class)) {
            androidx.lifecycle.Observer observer3 = null;
            Iterator<Map.Entry<androidx.lifecycle.Observer, NextObserver>> it = this.nextObserverMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (observer2.equals(entry.getValue())) {
                    observer3 = (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(entry.getKey(), androidx.lifecycle.Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    break;
                }
            }
            if (observer3 != null) {
                this.nextObserverMap.remove(observer3);
            }
        }
    }

    public void setValue(T t) {
        this.mLatestVersion++;
        super.setValue(t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class NextObserver<T> implements androidx.lifecycle.Observer<T> {
        private int initVersion;
        private boolean notifyWhenObserve;
        private androidx.lifecycle.Observer<T> observer;
        final /* synthetic */ BaseNextLiveData this$0;

        NextObserver(BaseNextLiveData baseNextLiveData, int i, androidx.lifecycle.Observer<T> observer, boolean z) {
            androidx.lifecycle.Observer<T> observer2 = (androidx.lifecycle.Observer) ZeusTransformUtils.wrapperContextForParams(observer, androidx.lifecycle.Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.this$0 = baseNextLiveData;
            this.initVersion = i;
            this.observer = observer2;
            this.notifyWhenObserve = z;
        }

        public void onChanged(T t) {
            if (this.notifyWhenObserve || this.initVersion < this.this$0.mLatestVersion) {
                this.observer.onChanged(t);
            }
        }
    }
}
