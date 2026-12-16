package android.net.connectivity.org.chromium.base.supplier;

import android.net.connectivity.org.chromium.base.Callback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface LazyOneshotSupplier<T> {
    T get();

    boolean hasValue();

    void onAvailable(Callback<T> callback);

    static <T> LazyOneshotSupplier<T> fromValue(final T value) {
        return new LazyOneshotSupplierImpl<T>() { // from class: android.net.connectivity.org.chromium.base.supplier.LazyOneshotSupplier.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.net.connectivity.org.chromium.base.supplier.LazyOneshotSupplierImpl
            public void doSet() {
                set(value);
            }
        };
    }

    static <T> LazyOneshotSupplier<T> fromSupplier(final Supplier<T> supplier) {
        return new LazyOneshotSupplierImpl<T>() { // from class: android.net.connectivity.org.chromium.base.supplier.LazyOneshotSupplier.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.net.connectivity.org.chromium.base.supplier.LazyOneshotSupplierImpl
            public void doSet() {
                set(Supplier.this.get());
            }
        };
    }
}
