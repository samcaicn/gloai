package android.net.connectivity.org.chromium.base.supplier;

import android.net.connectivity.org.chromium.base.Callback;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class TransitiveObservableSupplier<P, T> implements ObservableSupplier<T> {
    private ObservableSupplier<T> mCurrentTargetSupplier;
    private final ObservableSupplierImpl<T> mDelegateSupplier = new ObservableSupplierImpl<>();
    private final Callback<P> mOnParentSupplierChangeCallback = new Callback() { // from class: android.net.connectivity.org.chromium.base.supplier.TransitiveObservableSupplier$$ExternalSyntheticLambda0
        @Override // android.net.connectivity.org.chromium.base.Callback
        /* renamed from: onResult */
        public final void lambda$bind$0(Object obj) {
            TransitiveObservableSupplier.this.onParentSupplierChange(obj);
        }
    };
    private final Callback<T> mOnTargetSupplierChangeCallback = new Callback() { // from class: android.net.connectivity.org.chromium.base.supplier.TransitiveObservableSupplier$$ExternalSyntheticLambda1
        @Override // android.net.connectivity.org.chromium.base.Callback
        /* renamed from: onResult */
        public final void lambda$bind$0(Object obj) {
            TransitiveObservableSupplier.this.onTargetSupplierChange(obj);
        }
    };
    private final ObservableSupplier<P> mParentSupplier;
    private final Function<P, ObservableSupplier<T>> mUnwrapFunction;

    public TransitiveObservableSupplier(ObservableSupplier<P> parentSupplier, Function<P, ObservableSupplier<T>> unwrapFunction) {
        this.mParentSupplier = parentSupplier;
        this.mUnwrapFunction = unwrapFunction;
    }

    @Override // android.net.connectivity.org.chromium.base.supplier.ObservableSupplier
    public T addObserver(Callback<T> obs) {
        if (!this.mDelegateSupplier.hasObservers()) {
            onParentSupplierChange(this.mParentSupplier.addObserver(this.mOnParentSupplierChangeCallback));
        }
        return this.mDelegateSupplier.addObserver(obs);
    }

    @Override // android.net.connectivity.org.chromium.base.supplier.ObservableSupplier
    public void removeObserver(Callback<T> obs) {
        this.mDelegateSupplier.removeObserver(obs);
        if (!this.mDelegateSupplier.hasObservers()) {
            this.mParentSupplier.removeObserver(this.mOnParentSupplierChangeCallback);
            if (this.mCurrentTargetSupplier != null) {
                this.mCurrentTargetSupplier.removeObserver(this.mOnTargetSupplierChangeCallback);
                this.mCurrentTargetSupplier = null;
            }
        }
    }

    @Override // android.net.connectivity.org.chromium.base.supplier.Supplier
    public T get() {
        ObservableSupplier<T> targetSupplier;
        if (this.mDelegateSupplier.hasObservers()) {
            return this.mDelegateSupplier.get();
        }
        P parentValue = this.mParentSupplier.get();
        if (parentValue != null && (targetSupplier = this.mUnwrapFunction.apply(parentValue)) != null) {
            return targetSupplier.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onParentSupplierChange(P parentValue) {
        if (this.mCurrentTargetSupplier != null) {
            this.mCurrentTargetSupplier.removeObserver(this.mOnTargetSupplierChangeCallback);
        }
        this.mCurrentTargetSupplier = parentValue == null ? null : this.mUnwrapFunction.apply(parentValue);
        if (this.mCurrentTargetSupplier == null) {
            onTargetSupplierChange(null);
        } else {
            onTargetSupplierChange(this.mCurrentTargetSupplier.addObserver(this.mOnTargetSupplierChangeCallback));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTargetSupplierChange(T targetValue) {
        this.mDelegateSupplier.set(targetValue);
    }
}
