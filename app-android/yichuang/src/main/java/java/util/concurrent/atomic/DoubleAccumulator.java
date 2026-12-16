package java.util.concurrent.atomic;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.Striped64;
import java.util.function.DoubleBinaryOperator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class DoubleAccumulator extends Striped64 implements Serializable {
    private static final long serialVersionUID = 7249069246863182397L;
    private final DoubleBinaryOperator function;
    private final long identity;

    public DoubleAccumulator(DoubleBinaryOperator accumulatorFunction, double identity) {
        this.function = accumulatorFunction;
        long doubleToRawLongBits = Double.doubleToRawLongBits(identity);
        this.identity = doubleToRawLongBits;
        this.base = doubleToRawLongBits;
    }

    public void accumulate(double x) {
        boolean uncontended;
        Striped64.Cell c;
        Striped64.Cell[] cs = this.cells;
        if (cs == null) {
            DoubleBinaryOperator doubleBinaryOperator = this.function;
            long b = this.base;
            long r = Double.doubleToRawLongBits(doubleBinaryOperator.applyAsDouble(Double.longBitsToDouble(b), x));
            if (r == b || casBase(b, r)) {
                return;
            }
        }
        int index = getProbe();
        if (cs != null) {
            boolean z = true;
            int m = cs.length - 1;
            if (m >= 0 && (c = cs[index & m]) != null) {
                DoubleBinaryOperator doubleBinaryOperator2 = this.function;
                long v = c.value;
                long r2 = Double.doubleToRawLongBits(doubleBinaryOperator2.applyAsDouble(Double.longBitsToDouble(v), x));
                if (r2 != v && !c.cas(v, r2)) {
                    z = false;
                }
                boolean uncontended2 = z;
                if (!z) {
                    uncontended = uncontended2;
                    doubleAccumulate(x, this.function, uncontended, index);
                }
                return;
            }
        }
        uncontended = true;
        doubleAccumulate(x, this.function, uncontended, index);
    }

    public double get() {
        Striped64.Cell[] cs = this.cells;
        double result = Double.longBitsToDouble(this.base);
        if (cs != null) {
            for (Striped64.Cell c : cs) {
                if (c != null) {
                    result = this.function.applyAsDouble(result, Double.longBitsToDouble(c.value));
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

    public double getThenReset() {
        Striped64.Cell[] cs = this.cells;
        double result = Double.longBitsToDouble(getAndSetBase(this.identity));
        if (cs != null) {
            for (Striped64.Cell c : cs) {
                if (c != null) {
                    double v = Double.longBitsToDouble(c.getAndSet(this.identity));
                    result = this.function.applyAsDouble(result, v);
                }
            }
        }
        return result;
    }

    public String toString() {
        return Double.toString(get());
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return get();
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) get();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) get();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) get();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static class SerializationProxy implements Serializable {
        private static final long serialVersionUID = 7249069246863182397L;
        private final DoubleBinaryOperator function;
        private final long identity;
        private final double value;

        SerializationProxy(double value, DoubleBinaryOperator function, long identity) {
            this.value = value;
            this.function = function;
            this.identity = identity;
        }

        private Object readResolve() {
            double d = Double.longBitsToDouble(this.identity);
            DoubleAccumulator a = new DoubleAccumulator(this.function, d);
            a.base = Double.doubleToRawLongBits(this.value);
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
