package java.util.concurrent.atomic;

import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class AtomicIntegerArray implements Serializable {
    private static final VarHandle AA = MethodHandles.arrayElementVarHandle(int[].class);
    private static final long serialVersionUID = 2862133569453604235L;
    private final int[] array;

    public AtomicIntegerArray(int length) {
        this.array = new int[length];
    }

    public AtomicIntegerArray(int[] array) {
        this.array = (int[]) array.clone();
    }

    public final int length() {
        return this.array.length;
    }

    public final int get(int i) {
        return (int) AA.getVolatile(this.array, i);
    }

    public final void set(int i, int newValue) {
        (void) AA.setVolatile(this.array, i, newValue);
    }

    public final void lazySet(int i, int newValue) {
        (void) AA.setRelease(this.array, i, newValue);
    }

    public final int getAndSet(int i, int newValue) {
        return (int) AA.getAndSet(this.array, i, newValue);
    }

    public final boolean compareAndSet(int i, int expectedValue, int newValue) {
        return (boolean) AA.compareAndSet(this.array, i, expectedValue, newValue);
    }

    @Deprecated(since = "9")
    public final boolean weakCompareAndSet(int i, int expectedValue, int newValue) {
        return (boolean) AA.weakCompareAndSetPlain(this.array, i, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetPlain(int i, int expectedValue, int newValue) {
        return (boolean) AA.weakCompareAndSetPlain(this.array, i, expectedValue, newValue);
    }

    public final int getAndIncrement(int i) {
        return (int) AA.getAndAdd(this.array, i, 1);
    }

    public final int getAndDecrement(int i) {
        return (int) AA.getAndAdd(this.array, i, -1);
    }

    public final int getAndAdd(int i, int delta) {
        return (int) AA.getAndAdd(this.array, i, delta);
    }

    public final int incrementAndGet(int i) {
        return (int) AA.getAndAdd(this.array, i, 1) + 1;
    }

    public final int decrementAndGet(int i) {
        return (int) AA.getAndAdd(this.array, i, -1) - 1;
    }

    public final int addAndGet(int i, int delta) {
        return (int) AA.getAndAdd(this.array, i, delta) + delta;
    }

    public final int getAndUpdate(int i, IntUnaryOperator updateFunction) {
        int prev = get(i);
        int next = 0;
        boolean haveNext = false;
        while (true) {
            if (!haveNext) {
                next = updateFunction.applyAsInt(prev);
            }
            if (weakCompareAndSetVolatile(i, prev, next)) {
                return prev;
            }
            int prev2 = get(i);
            haveNext = prev == prev2;
            prev = prev2;
        }
    }

    public final int updateAndGet(int i, IntUnaryOperator updateFunction) {
        int prev = get(i);
        int next = 0;
        boolean haveNext = false;
        while (true) {
            if (!haveNext) {
                next = updateFunction.applyAsInt(prev);
            }
            if (weakCompareAndSetVolatile(i, prev, next)) {
                return next;
            }
            int prev2 = get(i);
            haveNext = prev == prev2;
            prev = prev2;
        }
    }

    public final int getAndAccumulate(int i, int x, IntBinaryOperator accumulatorFunction) {
        int prev = get(i);
        int next = 0;
        boolean haveNext = false;
        while (true) {
            if (!haveNext) {
                next = accumulatorFunction.applyAsInt(prev, x);
            }
            if (weakCompareAndSetVolatile(i, prev, next)) {
                return prev;
            }
            int prev2 = get(i);
            haveNext = prev == prev2;
            prev = prev2;
        }
    }

    public final int accumulateAndGet(int i, int x, IntBinaryOperator accumulatorFunction) {
        int prev = get(i);
        int next = 0;
        boolean haveNext = false;
        while (true) {
            if (!haveNext) {
                next = accumulatorFunction.applyAsInt(prev, x);
            }
            if (weakCompareAndSetVolatile(i, prev, next)) {
                return next;
            }
            int prev2 = get(i);
            haveNext = prev == prev2;
            prev = prev2;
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
            b.append(get(i));
            if (i == iMax) {
                return b.append(']').toString();
            }
            b.append(',').append(' ');
            i++;
        }
    }

    public final int getPlain(int i) {
        return (int) AA.get(this.array, i);
    }

    public final void setPlain(int i, int newValue) {
        (void) AA.set(this.array, i, newValue);
    }

    public final int getOpaque(int i) {
        return (int) AA.getOpaque(this.array, i);
    }

    public final void setOpaque(int i, int newValue) {
        (void) AA.setOpaque(this.array, i, newValue);
    }

    public final int getAcquire(int i) {
        return (int) AA.getAcquire(this.array, i);
    }

    public final void setRelease(int i, int newValue) {
        (void) AA.setRelease(this.array, i, newValue);
    }

    public final int compareAndExchange(int i, int expectedValue, int newValue) {
        return (int) AA.compareAndExchange(this.array, i, expectedValue, newValue);
    }

    public final int compareAndExchangeAcquire(int i, int expectedValue, int newValue) {
        return (int) AA.compareAndExchangeAcquire(this.array, i, expectedValue, newValue);
    }

    public final int compareAndExchangeRelease(int i, int expectedValue, int newValue) {
        return (int) AA.compareAndExchangeRelease(this.array, i, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetVolatile(int i, int expectedValue, int newValue) {
        return (boolean) AA.weakCompareAndSet(this.array, i, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetAcquire(int i, int expectedValue, int newValue) {
        return (boolean) AA.weakCompareAndSetAcquire(this.array, i, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetRelease(int i, int expectedValue, int newValue) {
        return (boolean) AA.weakCompareAndSetRelease(this.array, i, expectedValue, newValue);
    }
}
