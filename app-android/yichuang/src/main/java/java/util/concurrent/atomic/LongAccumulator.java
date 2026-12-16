package java.util.concurrent.atomic;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.Striped64;
import java.util.function.LongBinaryOperator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class LongAccumulator extends Striped64 implements Serializable {
    private static final long serialVersionUID = 7249069246863182397L;
    private final LongBinaryOperator function;
    private final long identity;

    public LongAccumulator(LongBinaryOperator accumulatorFunction, long identity) {
        this.function = accumulatorFunction;
        this.identity = identity;
        this.base = identity;
    }

    public void accumulate(long x) {
        boolean uncontended;
        Striped64.Cell c;
        Striped64.Cell[] cs = this.cells;
        if (cs == null) {
            LongBinaryOperator longBinaryOperator = this.function;
            long b = this.base;
            long r = longBinaryOperator.applyAsLong(b, x);
            if (r == b || casBase(b, r)) {
                return;
            }
        }
        int index = getProbe();
        if (cs != null) {
            boolean z = true;
            int m = cs.length - 1;
            if (m >= 0 && (c = cs[index & m]) != null) {
                LongBinaryOperator longBinaryOperator2 = this.function;
                long v = c.value;
                long r2 = longBinaryOperator2.applyAsLong(v, x);
                if (r2 != v && !c.cas(v, r2)) {
                    z = false;
                }
                boolean uncontended2 = z;
                if (!z) {
                    uncontended = uncontended2;
                    longAccumulate(x, this.function, uncontended, index);
                }
                return;
            }
        }
        uncontended = true;
        longAccumulate(x, this.function, uncontended, index);
    }

    public long get() {
        Striped64.Cell[] cs = this.cells;
        long result = this.base;
        if (cs != null) {
            for (Striped64.Cell c : cs) {
                if (c != null) {
                    result = this.function.applyAsLong(result, c.value);
                }
            }
        }
        return result;
    }

    public void reset() {
        Striped64.Cell[] cs = this.cells;
        this.base = this.identity;
        if (cs != null) {
            for (Striped64.Cell c : cs) {
                if (c != null) {
                    c.reset(this.identity);
                }
            }
        }
    }

    public long getThenReset() {
        Striped64.Cell[] cs = this.cells;
        long result = getAndSetBase(this.identity);
        if (cs != null) {
            for (Striped64.Cell c : cs) {
                if (c != null) {
                    long v = c.getAndSet(this.identity);
                    result = this.function.applyAsLong(result, v);
                }
            }
        }
        return result;
    }

    public String toString() {
        return Long.toString(get());
    }

    @Override // java.lang.Number
    public long longValue() {
        return get();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) get();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) get();
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return get();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static class SerializationProxy implements Serializable {
        private static final long serialVersionUID = 7249069246863182397L;
        private final LongBinaryOperator function;
        private final long identity;
        private final long value;

        SerializationProxy(long value, LongBinaryOperator function, long identity) {
            this.value = value;
            this.function = function;
            this.identity = identity;
        }

        private Object readResolve() {
            LongAccumulator a = new LongAccumulator(this.function, this.identity);
            a.base = this.value;
            return a;
        }
    }

    private Object writeReplace() {
        return new SerializationProxy(get(), this.function, this.identity);
    }

    private void readObject(ObjectInputStream s) throws InvalidObjectException {
        throw new InvalidObjectException("Proxy required");
    }
}
