package android.net.connectivity.org.chromium.base.supplier;

import android.net.connectivity.org.chromium.base.Callback;
import android.net.connectivity.org.chromium.base.ObserverList;
import android.net.connectivity.org.chromium.base.ResettersForTesting;
import android.os.Handler;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ObservableSupplierImpl<E> implements ObservableSupplier<E> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static boolean sIgnoreThreadChecksForTesting;
    private E mObject;
    private final Thread mThread = Thread.currentThread();
    private final Handler mHandler = new Handler();
    private final ObserverList<Callback<E>> mObservers = new ObserverList<>();

    public ObservableSupplierImpl() {
    }

    public ObservableSupplierImpl(E initialValue) {
        this.mObject = initialValue;
    }

    @Override // android.net.connectivity.org.chromium.base.supplier.ObservableSupplier
    public E addObserver(final Callback<E> obs) {
        checkThread();
        this.mObservers.addObserver(obs);
        if (this.mObject != null) {
            final E currentObject = this.mObject;
            this.mHandler.post(new Runnable() { // from class: android.net.connectivity.org.chromium.base.supplier.ObservableSupplierImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ObservableSupplierImpl.this.lambda$addObserver$0(currentObject, obs);
                }
            });
        }
        E currentObject2 = this.mObject;
        return currentObject2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addObserver$0(Object currentObject, Callback obs) {
        if (this.mObject != currentObject || !this.mObservers.hasObserver(obs)) {
            return;
        }
        obs.lambda$bind$0(this.mObject);
    }

    @Override // android.net.connectivity.org.chromium.base.supplier.ObservableSupplier
    public void removeObserver(Callback<E> obs) {
        checkThread();
        this.mObservers.removeObserver(obs);
    }

    public void set(E object) {
        checkThread();
        if (Objects.equals(object, this.mObject)) {
            return;
        }
        this.mObject = object;
        Iterator<Callback<E>> it = this.mObservers.iterator();
        while (it.hasNext()) {
            Callback<E> observer = it.next();
            observer.lambda$bind$0(this.mObject);
        }
    }

    @Override // android.net.connectivity.org.chromium.base.supplier.Supplier
    public E get() {
        checkThread();
        return this.mObject;
    }

    public boolean hasObservers() {
        return !this.mObservers.isEmpty();
    }

    private void checkThread() {
    }

    public static void setIgnoreThreadChecksForTesting(boolean ignoreThreadChecks) {
        sIgnoreThreadChecksForTesting = ignoreThreadChecks;
        ResettersForTesting.register(new Runnable() { // from class: android.net.connectivity.org.chromium.base.supplier.ObservableSupplierImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ObservableSupplierImpl.sIgnoreThreadChecksForTesting = false;
            }
        });
    }
}
