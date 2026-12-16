package android.media.internal.guava_common.base;

import javax.annotation.CheckForNull;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
class Suppliers$NonSerializableMemoizingSupplier<T> implements Supplier<T> {
    private static final Supplier<Void> SUCCESSFULLY_COMPUTED = new Supplier() { // from class: android.media.internal.guava_common.base.Suppliers$NonSerializableMemoizingSupplier$$ExternalSyntheticLambda0
    };
    private volatile Supplier<T> delegate;

    @CheckForNull
    private T value;

    public String toString() {
        Object obj = this.delegate;
        StringBuilder sb = new StringBuilder();
        sb.append("Suppliers.memoize(");
        if (obj == SUCCESSFULLY_COMPUTED) {
            obj = "<supplier that returned " + this.value + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
