package com.bytedance.android.livesdk.c_.a;

import android.os.Looper;
import com.bytedance.android.livesdkapi.base.Observer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: AbsDataHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a<T> {
    protected T v;
    protected List<WeakReference<Observer<T>>> u = new ArrayList();
    private boolean a = true;

    public void a(T t) {
        if (t == this.v) {
            return;
        }
        this.v = t;
        a();
    }

    public T q() {
        return this.v;
    }

    public void b(Observer<T> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (observer2 == null) {
            return;
        }
        Iterator<WeakReference<Observer<T>>> it = this.u.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(it.next(), WeakReference.class, "com.byted.broadcast.lite");
            if (weakReference.get() == null) {
                it.remove();
            } else if (weakReference.get() == observer2) {
                return;
            }
        }
        this.u.add(new WeakReference<>(observer2));
        if (this.a) {
            observer2.onChanged(this.v);
        }
    }

    public void a(Observer<T> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        b();
        Iterator<WeakReference<Observer<T>>> it = this.u.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(it.next(), WeakReference.class, "com.byted.broadcast.lite");
            if (weakReference.get() == null) {
                it.remove();
            } else if (weakReference.get() == observer2) {
                it.remove();
                return;
            }
        }
    }

    private void a() {
        b();
        Iterator<WeakReference<Observer<T>>> it = this.u.iterator();
        while (it.hasNext()) {
            if (((WeakReference) ZeusTransformUtils.preCheckCast(it.next(), WeakReference.class, "com.byted.broadcast.lite")).get() == null) {
                it.remove();
            }
        }
        Iterator it2 = new ArrayList(this.u).iterator();
        while (it2.hasNext()) {
            WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(it2.next(), WeakReference.class, "com.byted.broadcast.lite");
            if (weakReference.get() != null) {
                ((Observer) ZeusTransformUtils.preCheckCast(weakReference.get(), Observer.class, "com.byted.broadcast.lite")).onChanged(this.v);
            }
        }
    }

    private void b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            com.bytedance.android.live.core.b_.a.a(6, "ttlive_talk_room", Thread.currentThread().getStackTrace());
        }
    }
}
