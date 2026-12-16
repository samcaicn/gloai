package android.net.connectivity.org.chromium.base.supplier;

import android.net.connectivity.org.chromium.base.Callback;
import android.net.connectivity.org.chromium.base.ThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class SyncOneshotSupplierImpl<T> implements SyncOneshotSupplier<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private T mObject;
    private ArrayList<Callback<T>> mPendingCallbacks;
    private final ThreadUtils.ThreadChecker mThreadChecker = new ThreadUtils.ThreadChecker();

    @Override // android.net.connectivity.org.chromium.base.supplier.SyncOneshotSupplier
    public T onAvailable(Callback<T> callback) {
        this.mThreadChecker.assertOnValidThread();
        T object = get();
        if (object != null) {
            callback.lambda$bind$0(object);
        } else {
            if (this.mPendingCallbacks == null) {
                this.mPendingCallbacks = new ArrayList<>();
            }
            this.mPendingCallbacks.add(callback);
        }
        return object;
    }

    @Override // android.net.connectivity.org.chromium.base.supplier.Supplier
    public T get() {
        this.mThreadChecker.assertOnValidThread();
        return this.mObject;
    }

    public void set(T object) {
        this.mThreadChecker.assertOnValidThread();
        this.mObject = object;
        if (this.mPendingCallbacks == null) {
            return;
        }
        Iterator<Callback<T>> it = this.mPendingCallbacks.iterator();
        while (it.hasNext()) {
            Callback<T> callback = it.next();
            callback.lambda$bind$0(object);
        }
        this.mPendingCallbacks = null;
    }
}
