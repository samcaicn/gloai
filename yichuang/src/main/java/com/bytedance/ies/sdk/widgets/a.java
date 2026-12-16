package com.bytedance.ies.sdk.widgets;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: DataCenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends ViewModel {
    public LifecycleOwner br;
    private Thread c;
    private Map<String, Object> a = new HashMap();
    private Map<String, e<d>> b = new HashMap();
    private Handler d = new Handler(Looper.getMainLooper());

    public static a a(ViewModelProvider viewModelProvider, LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar = (a) ZeusTransformUtils.preCheckCast(viewModelProvider.get(a.class), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aVar.br = lifecycleOwner2;
        return aVar;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a c(final String str, final Object obj) {
        if (a()) {
            this.d.post(new Runnable() { // from class: com.bytedance.ies.sdk.widgets.-$$Lambda$a$90VQuABhDuQopsaJBwL70Qeu9C8
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.c(str, obj);
                }
            });
            return this;
        }
        this.a.put(str, obj);
        MutableLiveData mutableLiveData = (MutableLiveData) ZeusTransformUtils.preCheckCast(this.b.get(str), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (mutableLiveData != null) {
            mutableLiveData.setValue(new d(str, obj));
        }
        return this;
    }

    @Deprecated
    public <T> T e(String str) {
        T t = (T) this.a.get(str);
        if (t != null) {
            return t;
        }
        return null;
    }

    public <T> T b(String str, T t) {
        return !this.a.containsKey(str) ? t : (T) a(this.a.get(str), t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T a(Object obj, T t) {
        if (obj == 0) {
            return null;
        }
        return (t == null || (ZeusTransformUtils.instanceOf(obj, Number.class) && ZeusTransformUtils.instanceOf(t, Number.class)) || t.getClass().isAssignableFrom(obj.getClass())) ? obj : t;
    }

    public boolean f(String str) {
        return this.a.containsKey(str);
    }

    public a a(String str, Observer<d> observer) {
        return a(str, (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
    }

    public a a(String str, Observer<d> observer, boolean z) {
        Observer<d> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!TextUtils.isEmpty(str) && observer2 != null) {
            e<d> a = a(str);
            LifecycleOwner lifecycleOwner = this.br;
            if (lifecycleOwner != null) {
                a.a(lifecycleOwner, observer2, z);
            }
        }
        return this;
    }

    public a b(String str, Observer<d> observer) {
        return b(str, (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
    }

    public a b(String str, Observer<d> observer, boolean z) {
        Observer<d> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!TextUtils.isEmpty(str) && observer2 != null) {
            a(str).a(observer2, z);
        }
        return this;
    }

    private e<d> a(String str) {
        e<d> eVar = (e) ZeusTransformUtils.preCheckCast(this.b.get(str), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (eVar == null) {
            eVar = new e<>();
            if (this.a.containsKey(str)) {
                eVar.setValue(new d(str, this.a.get(str)));
            }
            this.b.put(str, eVar);
        }
        return eVar;
    }

    public a c(String str, Observer<d> observer) {
        e eVar;
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!TextUtils.isEmpty(str) && observer2 != null && (eVar = (e) ZeusTransformUtils.preCheckCast(this.b.get(str), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            eVar.removeObserver(observer2);
        }
        return this;
    }

    public a a(Observer<d> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (observer2 == null) {
            return this;
        }
        Iterator<e<d>> it = this.b.values().iterator();
        while (it.hasNext()) {
            ((e) ZeusTransformUtils.preCheckCast(it.next(), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeObserver(observer2);
        }
        return this;
    }

    public void onCleared() {
        this.a.clear();
        this.b.clear();
        this.br = null;
        this.d.removeCallbacksAndMessages(null);
    }

    private boolean a() {
        if (this.c == null) {
            this.c = Looper.getMainLooper().getThread();
        }
        return Thread.currentThread() != this.c;
    }
}
