package java.util.concurrent.atomic;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class AtomicReferenceArray<E> implements Serializable {
    private static final VarHandle AA = MethodHandles.arrayElementVarHandle(Object[].class);
    private static final long serialVersionUID = -6209656149925076980L;
    private final Object[] array;

    public AtomicReferenceArray(int length) {
        this.array = new Object[length];
    }

    public AtomicReferenceArray(E[] array) {
        this.array = Arrays.copyOf(array, array.length, Object[].class);
    }

    public final int length() {
        return this.array.length;
    }

    public final E get(int i) {
        return (E) (Object) AA.getVolatile(this.array, i);
    }

    public final void set(int i, E newValue) {
        (void) AA.setVolatile(this.array, i, newValue);
    }

    public final void lazySet(int i, E newValue) {
        (void) AA.setRelease(this.array, i, newValue);
    }

    public final E getAndSet(int i, E e) {
        return (E) (Object) AA.getAndSet(this.array, i, e);
    }

    public final boolean compareAndSet(int i, E expectedValue, E newValue) {
        return (boolean) AA.compareAndSet(this.array, i, expectedValue, newValue);
    }

    @Deprecated(since = "9")
    public final boolean weakCompareAndSet(int i, E expectedValue, E newValue) {
        return (boolean) AA.weakCompareAndSetPlain(this.array, i, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetPlain(int i, E expectedValue, E newValue) {
        return (boolean) AA.weakCompareAndSetPlain(this.array, i, expectedValue, newValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final E getAndUpdate(int i, UnaryOperator<E> unaryOperator) {
        E e = (E) get(i);
        Object obj = null;
        boolean z = false;
        while (true) {
            if (!z) {
                obj = unaryOperator.apply(e);
            }
            if (weakCompareAndSetVolatile(i, e, obj)) {
                return e;
            }
            Object obj2 = get(i);
            z = e == obj2;
            e = obj2;
        }
    }

    public final E updateAndGet(int i, UnaryOperator<E> unaryOperator) {
        E e = get(i);
        E e2 = null;
        boolean z = false;
        while (true) {
            if (!z) {
                e2 = (E) unaryOperator.apply(e);
            }
            if (weakCompareAndSetVolatile(i, e, e2)) {
                return e2;
            }
            E e3 = get(i);
            z = e == e3;
            e = e3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final E getAndAccumulate(int i, E e, BinaryOperator<E> binaryOperator) {
        E e2 = (E) get(i);
        Object obj = null;
        boolean z = false;
        while (true) {
            if (!z) {
                obj = binaryOperator.apply(e2, e);
            }
            if (weakCompareAndSetVolatile(i, e2, obj)) {
                return e2;
            }
            Object obj2 = get(i);
            z = e2 == obj2;
            e2 = obj2;
        }
    }

    public final E accumulateAndGet(int i, E e, BinaryOperator<E> binaryOperator) {
        E e2 = get(i);
        E e3 = null;
        boolean z = false;
        while (true) {
            if (!z) {
                e3 = (E) binaryOperator.apply(e2, e);
            }
            if (weakCompareAndSetVolatile(i, e2, e3)) {
                return e3;
            }
            E e4 = get(i);
            z = e2 == e4;
            e2 = e4;
        }
    }

    public String toString() {
        int iMax = this.array.length - 1;
        if (iMax == -1) {
            return "[]";
        }
        StringBuilder b = new StringBuilder();
        b.append('[');
        int i = 0;
        while (true) {
            b.append((Object) get(i));
            if (i == iMax) {
                return b.append(']').toString();
            }
            b.append(',').append(' ');
            i++;
        }
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        Object a = s.readFields().get("array", (Object) null);
        if (a == null || !a.getClass().isArray()) {
            throw new InvalidObjectException("Not array type");
        }
        if (a.getClass() != Object[].class) {
            a = Arrays.copyOf((Object[]) a, Array.getLength(a), Object[].class);
        }
        Field arrayField = (Field) AccessController.doPrivileged(new PrivilegedAction() { // from class: java.util.concurrent.atomic.AtomicReferenceArray$$ExternalSyntheticLambda0
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return AtomicReferenceArray.lambda$readObject$0();
            }
        });
        try {
            arrayField.set(this, a);
        } catch (IllegalAccessException e) {
            throw new Error(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Field lambda$readObject$0() {
        try {
            Field f = AtomicReferenceArray.class.getDeclaredField("array");
            f.setAccessible(true);
            return f;
        } catch (ReflectiveOperationException e) {
            throw new Error(e);
        }
    }

    public final E getPlain(int i) {
        return (E) (Object) AA.get(this.array, i);
    }

    public final void setPlain(int i, E newValue) {
        (void) AA.set(this.array, i, newValue);
    }

    public final E getOpaque(int i) {
        return (E) (Object) AA.getOpaque(this.array, i);
    }

    public final void setOpaque(int i, E newValue) {
        (void) AA.setOpaque(this.array, i, newValue);
    }

    public final E getAcquire(int i) {
        return (E) (Object) AA.getAcquire(this.array, i);
    }

    public final void setRelease(int i, E newValue) {
        (void) AA.setRelease(this.array, i, newValue);
    }

    public final E compareAndExchange(int i, E e, E e2) {
        return (E) (Object) AA.compareAndExchange(this.array, i, e, e2);
    }

    public final E compareAndExchangeAcquire(int i, E e, E e2) {
        return (E) (Object) AA.compareAndExchangeAcquire(this.array, i, e, e2);
    }

    public final E compareAndExchangeRelease(int i, E e, E e2) {
        return (E) (Object) AA.compareAndExchangeRelease(this.array, i, e, e2);
    }

    public final boolean weakCompareAndSetVolatile(int i, E expectedValue, E newValue) {
        return (boolean) AA.weakCompareAndSet(this.array, i, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetAcquire(int i, E expectedValue, E newValue) {
        return (boolean) AA.weakCompareAndSetAcquire(this.array, i, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetRelease(int i, E expectedValue, E newValue) {
        return (boolean) AA.weakCompareAndSetRelease(this.array, i, expectedValue, newValue);
    }
}
