package com.ttnet.org.chromium.base;

import android.os.Handler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class ObservableSupplierImpl<E> implements ObservableSupplier<E> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private E mObject;
    private final Thread mThread = Thread.currentThread();
    private final Handler mHandler = new Handler();
    private final ObserverList<Callback<E>> mObservers = new ObserverList<>();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Object obj, Callback callback) {
        Callback<E> callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        if (this.mObject == obj && this.mObservers.hasObserver(callback2)) {
            callback2.onResult(this.mObject);
        }
    }

    private void checkThread() {
    }

    @Override // com.ttnet.org.chromium.base.ObservableSupplier
    public E addObserver(Callback<E> callback) {
        final Callback<E> callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        checkThread();
        this.mObservers.addObserver(callback2);
        final E e2 = this.mObject;
        if (e2 != null) {
            this.mHandler.post(new Runnable() { // from class: com.ttnet.org.chromium.base.-$$Lambda$ObservableSupplierImpl$geF-r3OPmhYFW_Q3pZfYuy0CHcs
                @Override // java.lang.Runnable
                public final void run() {
                    ObservableSupplierImpl.this.a(e2, callback2);
                }
            });
        }
        return this.mObject;
    }

    @Override // com.ttnet.org.chromium.base.Supplier
    public E get() {
        checkThread();
        return this.mObject;
    }

    @Override // com.ttnet.org.chromium.base.ObservableSupplier
    public void removeObserver(Callback<E> callback) {
        Callback<E> callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        checkThread();
        this.mObservers.removeObserver(callback2);
    }

    public void set(E e2) {
        checkThread();
        if (e2 == this.mObject) {
            return;
        }
        this.mObject = e2;
        Iterator<Callback<E>> it = this.mObservers.iterator();
        while (it.hasNext()) {
            ((Callback) ZeusTransformUtils.preCheckCast(it.next(), Callback.class, "com.byted.broadcast.lite")).onResult(this.mObject);
        }
    }
}
