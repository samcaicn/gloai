package java.util.concurrent.atomic;

import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.function.LongBinaryOperator;
import java.util.function.LongUnaryOperator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class AtomicLongArray implements Serializable {
    private static final VarHandle AA = MethodHandles.arrayElementVarHandle(long[].class);
    private static final long serialVersionUID = -2308431214976778248L;
    private final long[] array;

    public AtomicLongArray(int length) {
        this.array = new long[length];
    }

    public AtomicLongArray(long[] array) {
        this.array = (long[]) array.clone();
    }

    public final int length() {
        return this.array.length;
    }

    public final long get(int i) {
        return (long) AA.getVolatile(this.array, i);
    }

    public final void set(int i, long newValue) {
        (void) AA.setVolatile(this.array, i, newValue);
    }

    public final void lazySet(int i, long newValue) {
        (void) AA.setRelease(this.array, i, newValue);
    }

    public final long getAndSet(int i, long newValue) {
        return (long) AA.getAndSet(this.array, i, newValue);
    }

    public final boolean compareAndSet(int i, long expectedValue, long newValue) {
        return (boolean) AA.compareAndSet(this.array, i, expectedValue, newValue);
    }

    @Deprecated(since = "9")
    public final boolean weakCompareAndSet(int i, long expectedValue, long newValue) {
        return (boolean) AA.weakCompareAndSetPlain(this.array, i, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetPlain(int i, long expectedValue, long newValue) {
        return (boolean) AA.weakCompareAndSetPlain(this.array, i, expectedValue, newValue);
    }

    public final long getAndIncrement(int i) {
        return (long) AA.getAndAdd(this.array, i, 1L);
    }

    public final long getAndDecrement(int i) {
        return (long) AA.getAndAdd(this.array, i, -1L);
    }

    public final long getAndAdd(int i, long delta) {
        return (long) AA.getAndAdd(this.array, i, delta);
    }

    public final long incrementAndGet(int i) {
        return (long) AA.getAndAdd(this.array, i, 1L) + 1;
    }

    public final long decrementAndGet(int i) {
        return (long) AA.getAndAdd(this.array, i, -1L) - 1;
    }

    public long addAndGet(int i, long delta) {
        return (long) AA.getAndAdd(this.array, i, delta) + delta;
    }

    public final long getAndUpdate(int i, LongUnaryOperator updateFunction) {
        long prev = get(i);
        long next = 0;
        boolean haveNext = false;
        while (true) {
            if (!haveNext) {
                next = updateFunction.applyAsLong(prev);
            }
            if (weakCompareAndSetVolatile(i, prev, next)) {
                return prev;
            }
            long prev2 = get(i);
            haveNext = prev == prev2;
            prev = prev2;
        }
    }

    public final long updateAndGet(int i, LongUnaryOperator updateFunction) {
        long prev = get(i);
        long next = 0;
        boolean haveNext = false;
        while (true) {
            if (!haveNext) {
                next = updateFunction.applyAsLong(prev);
            }
            if (weakCompareAndSetVolatile(i, prev, next)) {
                return next;
            }
            long prev2 = get(i);
            haveNext = prev == prev2;
            prev = prev2;
        }
    }

    public final long getAndAccumulate(int i, long x, LongBinaryOperator accumulatorFunction) {
        long prev = get(i);
        long next = 0;
        boolean haveNext = false;
        while (true) {
            if (!haveNext) {
                next = accumulatorFunction.applyAsLong(prev, x);
            }
            if (weakCompareAndSetVolatile(i, prev, next)) {
                return prev;
            }
            long prev2 = get(i);
            haveNext = prev == prev2;
            prev = prev2;
        }
    }

    public final long accumulateAndGet(int i, long x, LongBinaryOperator accumulatorFunction) {
        long prev = get(i);
        long next = 0;
        boolean haveNext = false;
        while (true) {
            if (!haveNext) {
                next = accumulatorFunction.applyAsLong(prev, x);
            }
            if (weakCompareAndSetVolatile(i, prev, next)) {
                return next;
            }
            long prev2 = get(i);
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

    public final long getPlain(int i) {
        return (long) AA.get(this.array, i);
    }

    public final void setPlain(int i, long newValue) {
        (void) AA.set(this.array, i, newValue);
    }

    public final long getOpaque(int i) {
        return (long) AA.getOpaque(this.array, i);
    }

    public final void setOpaque(int i, long newValue) {
        (void) AA.setOpaque(this.array, i, newValue);
    }

    public final long getAcquire(int i) {
        return (long) AA.getAcquire(this.array, i);
    }

    public final void setRelease(int i, long newValue) {
        (void) AA.setRelease(this.array, i, newValue);
    }

    public final long compareAndExchange(int i, long expectedValue, long newValue) {
        return (long) AA.compareAndExchange(this.array, i, expectedValue, newValue);
    }

    public final long compareAndExchangeAcquire(int i, long expectedValue, long newValue) {
        return (long) AA.compareAndExchangeAcquire(this.array, i, expectedValue, newValue);
    }

    public final long compareAndExchangeRelease(int i, long expectedValue, long newValue) {
        return (long) AA.compareAndExchangeRelease(this.array, i, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetVolatile(int i, long expectedValue, long newValue) {
        return (boolean) AA.weakCompareAndSet(this.array, i, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetAcquire(int i, long expectedValue, long newValue) {
        return (boolean) AA.weakCompareAndSetAcquire(this.array, i, expectedValue, newValue);
    }

    public final boolean weakCompareAndSetRelease(int i, long expectedValue, long newValue) {
        return (boolean) AA.weakCompareAndSetRelease(this.array, i, expectedValue, newValue);
    }
}
