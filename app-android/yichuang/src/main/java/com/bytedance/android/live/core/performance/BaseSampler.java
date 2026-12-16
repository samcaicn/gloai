package com.bytedance.android.live.core.performance;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseSampler<T> implements LifecycleObserver, Runnable {
    private static final String f = BaseSampler.class.getClass().getSimpleName();

    /* renamed from: a, reason: collision with root package name */
    protected final int f3374a;

    /* renamed from: b, reason: collision with root package name */
    protected final int f3375b;

    /* renamed from: c, reason: collision with root package name */
    protected Handler f3376c;
    protected WeakReference<Context> d;
    protected a e;
    private ArrayList<T> g = new ArrayList<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a();

        void a(ArrayList arrayList, HashMap<String, String> hashMap);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
    }

    public BaseSampler(int i, int i2) {
        this.f3374a = i;
        this.f3375b = i2;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        Log.d(f, "onDestroy");
        a();
    }

    public void a() {
        Handler handler = this.f3376c;
        if (handler != null) {
            handler.removeCallbacks(this);
            this.f3376c = null;
        }
        a aVar = this.e;
        if (aVar != null) {
            aVar.a();
            this.e = null;
        }
    }

    public void a(Handler handler, Context context, a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.f3376c = handler;
        this.d = new WeakReference<>(context2);
        this.e = aVar2;
        Handler handler2 = this.f3376c;
        if (handler2 != null) {
            handler2.post(this);
        }
    }

    public void a(HashMap<String, String> hashMap) {
        Handler handler = this.f3376c;
        if (handler != null) {
            handler.removeCallbacks(this);
            this.f3376c = null;
        }
        a aVar = this.e;
        if (aVar != null) {
            aVar.a(this.g, hashMap);
            this.e = null;
        }
    }

    public void a(T t) {
        this.g.add(t);
    }
}
