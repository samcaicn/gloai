package com.bytedance.ies.sdk.widgets;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: NextLiveData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e<T> extends MutableLiveData<T> {
    private int a = -1;
    private Map<Observer, a> b = new HashMap();

    public void observe(LifecycleOwner lifecycleOwner, Observer<T> observer) {
        a((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
    }

    public void a(LifecycleOwner lifecycleOwner, Observer<T> observer, boolean z) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.b.containsKey(observer2)) {
            return;
        }
        a aVar = new a(this, this.a, observer2, z);
        this.b.put(observer2, aVar);
        super.observe(lifecycleOwner2, aVar);
    }

    public void observeForever(Observer<T> observer) {
        a((Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
    }

    public void a(Observer<T> observer, boolean z) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.b.containsKey(observer2)) {
            return;
        }
        a aVar = new a(this, this.a, observer2, z);
        this.b.put(observer2, aVar);
        super.observeForever(aVar);
    }

    public void removeObserver(Observer<T> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.b.remove(observer2), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null) {
            super.removeObserver(aVar);
            return;
        }
        super.removeObserver(observer2);
        if (ZeusTransformUtils.instanceOf(observer2, a.class)) {
            Observer observer3 = null;
            Iterator<Map.Entry<Observer, a>> it = this.b.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (observer2.equals(entry.getValue())) {
                    observer3 = (Observer) ZeusTransformUtils.preCheckCast(entry.getKey(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    break;
                }
            }
            if (observer3 != null) {
                this.b.remove(observer3);
            }
        }
    }

    public void setValue(T t) {
        this.a++;
        super.setValue(t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NextLiveData.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a<T> implements Observer<T> {
        final /* synthetic */ e a;
        private int b;
        private Observer<T> c;
        private boolean d;

        a(e eVar, int i, Observer<T> observer, boolean z) {
            Observer<T> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = eVar;
            this.b = i;
            this.c = observer2;
            this.d = z;
        }

        public void onChanged(T t) {
            if (this.d || this.b < this.a.a) {
                this.c.onChanged(t);
            }
        }
    }
}
