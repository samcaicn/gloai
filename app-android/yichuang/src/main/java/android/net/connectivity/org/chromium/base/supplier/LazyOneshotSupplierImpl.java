package android.net.connectivity.org.chromium.base.supplier;

import android.net.connectivity.org.chromium.base.Callback;
import android.net.connectivity.org.chromium.base.Promise;
import android.net.connectivity.org.chromium.base.ThreadUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class LazyOneshotSupplierImpl<T> implements LazyOneshotSupplier<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private boolean mDoSetCalled;
    private final Promise<T> mPromise = new Promise<>();
    private final ThreadUtils.ThreadChecker mThreadChecker = new ThreadUtils.ThreadChecker();

    public abstract void doSet();

    @Override // android.net.connectivity.org.chromium.base.supplier.LazyOneshotSupplier
    public void onAvailable(Callback<T> callback) {
        this.mThreadChecker.assertOnValidThread();
        this.mPromise.then(callback);
    }

    @Override // android.net.connectivity.org.chromium.base.supplier.LazyOneshotSupplier
    public T get() {
        this.mThreadChecker.assertOnValidThread();
        if (!hasValue()) {
            tryDoSet();
        }
        if (hasValue()) {
            return this.mPromise.getResult();
        }
        return null;
    }

    @Override // android.net.connectivity.org.chromium.base.supplier.LazyOneshotSupplier
    public boolean hasValue() {
        return this.mPromise.isFulfilled();
    }

    public void set(T object) {
        this.mThreadChecker.assertOnValidThread();
        this.mPromise.fulfill(object);
    }

    private void tryDoSet() {
        if (this.mDoSetCalled) {
            return;
        }
        doSet();
        this.mDoSetCalled = true;
    }
}
