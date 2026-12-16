package android.net.connectivity.org.chromium.base.supplier;

import android.net.connectivity.org.chromium.base.Callback;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class OneShotCallback<E> {
    private final Callback<E> mCallback;
    private final Callback<E> mCallbackWrapper = new CallbackWrapper();
    private final WeakReference<ObservableSupplier<E>> mWeakSupplier;

    public OneShotCallback(ObservableSupplier<E> supplier, Callback<E> callback) {
        this.mWeakSupplier = new WeakReference<>(supplier);
        this.mCallback = callback;
        supplier.addObserver(this.mCallbackWrapper);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private class CallbackWrapper implements Callback<E> {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private CallbackWrapper() {
        }

        @Override // android.net.connectivity.org.chromium.base.Callback
        /* renamed from: onResult */
        public void lambda$bind$0(E result) {
            OneShotCallback.this.mCallback.lambda$bind$0(result);
            ObservableSupplier<E> supplier = (ObservableSupplier) OneShotCallback.this.mWeakSupplier.get();
            supplier.removeObserver(OneShotCallback.this.mCallbackWrapper);
        }
    }
}
