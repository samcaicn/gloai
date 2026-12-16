package java.util.concurrent.atomic;

import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class AtomicReference<V> implements Serializable {
    private static final VarHandle VALUE;
    private static final long serialVersionUID = -1848883965231344442L;
    private volatile V value;

    static {
        try {
            MethodHandles.Lookup l = MethodHandles.lookup();
            VALUE = l.findVarHandle(AtomicReference.class, "value", Object.class);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public AtomicReference(V initialValue) {
        this.value = initialValue;
    }

    public AtomicReference() {
    }

    public final V get() {
        return this.value;
    }

    public final void set(V newValue) {
        this.value = newValue;
    }

    public final void lazySet(V newValue) {
        (void) VALUE.setRelease(this, newValue);
    }

    public final boolean compareAndSet(V expectedValue, V newValue) {
        return (boolean) VALUE.compareAndSet(this, expectedValue, newValue);
    }

    @Deprecated(since = "9")
    public final boolean weakCompareAndSet(V expectedValue, V newValue) {
        return (boolean) VALUE.weakCompareAndSetPlain(this, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetPlain(V expectedValue, V newValue) {
        return (boolean) VALUE.weakCompareAndSetPlain(this, expectedValue, newValue);
    }

    public final V getAndSet(V v) {
        return (V) (Object) VALUE.getAndSet(this, v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V getAndUpdate(UnaryOperator<V> unaryOperator) {
        V v = (V) get();
        Object obj = null;
        boolean z = false;
        while (true) {
            if (!z) {
                obj = unaryOperator.apply(v);
            }
            if (weakCompareAndSetVolatile(v, obj)) {
                return v;
            }
            Object obj2 = get();
            z = v == obj2;
            v = obj2;
        }
    }

    public final V updateAndGet(UnaryOperator<V> unaryOperator) {
        V v = get();
        V v2 = null;
        boolean z = false;
        while (true) {
            if (!z) {
                v2 = (V) unaryOperator.apply(v);
            }
            if (weakCompareAndSetVolatile(v, v2)) {
                return v2;
            }
            V v3 = get();
            z = v == v3;
            v = v3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V getAndAccumulate(V v, BinaryOperator<V> binaryOperator) {
        V v2 = (V) get();
        Object obj = null;
        boolean z = false;
        while (true) {
            if (!z) {
                obj = binaryOperator.apply(v2, v);
            }
            if (weakCompareAndSetVolatile(v2, obj)) {
                return v2;
            }
            Object obj2 = get();
            z = v2 == obj2;
            v2 = obj2;
        }
    }

    public final V accumulateAndGet(V v, BinaryOperator<V> binaryOperator) {
        V v2 = get();
        V v3 = null;
        boolean z = false;
        while (true) {
            if (!z) {
                v3 = (V) binaryOperator.apply(v2, v);
            }
            if (weakCompareAndSetVolatile(v2, v3)) {
                return v3;
            }
            V v4 = get();
            z = v2 == v4;
            v2 = v4;
        }
    }

    public String toString() {
        return String.valueOf(get());
    }

    public final V getPlain() {
        return (V) (Object) VALUE.get(this);
    }

    public final void setPlain(V newValue) {
        (void) VALUE.set(this, newValue);
    }

    public final V getOpaque() {
        return (V) (Object) VALUE.getOpaque(this);
    }

    public final void setOpaque(V newValue) {
        (void) VALUE.setOpaque(this, newValue);
    }

    public final V getAcquire() {
        return (V) (Object) VALUE.getAcquire(this);
    }

    public final void setRelease(V newValue) {
        (void) VALUE.setRelease(this, newValue);
    }

    public final V compareAndExchange(V v, V v2) {
        return (V) (Object) VALUE.compareAndExchange(this, v, v2);
    }

    public final V compareAndExchangeAcquire(V v, V v2) {
        return (V) (Object) VALUE.compareAndExchangeAcquire(this, v, v2);
    }

    public final V compareAndExchangeRelease(V v, V v2) {
        return (V) (Object) VALUE.compareAndExchangeRelease(this, v, v2);
    }

    public final boolean weakCompareAndSetVolatile(V expectedValue, V newValue) {
        return (boolean) VALUE.weakCompareAndSet(this, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetAcquire(V expectedValue, V newValue) {
        return (boolean) VALUE.weakCompareAndSetAcquire(this, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetRelease(V expectedValue, V newValue) {
        return (boolean) VALUE.weakCompareAndSetRelease(this, expectedValue, newValue);
    }
}
