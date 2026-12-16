package java.util.concurrent.atomic;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.Striped64;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class DoubleAdder extends Striped64 implements Serializable {
    private static final long serialVersionUID = 7249069246863182397L;

    public void add(double x) {
        int m;
        Striped64.Cell c;
        Striped64.Cell[] cs = this.cells;
        if (cs == null) {
            long b = this.base;
            if (casBase(b, Double.doubleToRawLongBits(Double.longBitsToDouble(b) + x))) {
                return;
            }
        }
        int index = getProbe();
        boolean uncontended = true;
        if (cs != null && cs.length - 1 >= 0 && (c = cs[index & m]) != null) {
            long v = c.value;
            boolean cas = c.cas(v, Double.doubleToRawLongBits(Double.longBitsToDouble(v) + x));
            uncontended = cas;
            if (cas) {
                return;
            }
        }
        doubleAccumulate(x, null, uncontended, index);
    }

    public double sum() {
        Striped64.Cell[] cs = this.cells;
        double sum = Double.longBitsToDouble(this.base);
        if (cs != null) {
            for (Striped64.Cell c : cs) {
                if (c != null) {
                    sum += Double.longBitsToDouble(c.value);
                }
            }
        }
        return sum;
    }

    public void reset() {
        Striped64.Cell[] cs = this.cells;
        this.base = 0L;
        if (cs != null) {
            for (Striped64.Cell c : cs) {
                if (c != null) {
                    c.reset();
                }
            }
        }
    }

    public double sumThenReset() {
        Striped64.Cell[] cs = this.cells;
        double sum = Double.longBitsToDouble(getAndSetBase(0L));
        if (cs != null) {
            for (Striped64.Cell c : cs) {
                if (c != null) {
                    sum += Double.longBitsToDouble(c.getAndSet(0L));
                }
            }
        }
        return sum;
    }

    public String toString() {
        return Double.toString(sum());
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return sum();
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) sum();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) sum();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) sum();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static class SerializationProxy implements Serializable {
        private static final long serialVersionUID = 7249069246863182397L;
        private final double value;

        SerializationProxy(DoubleAdder a) {
            this.value = a.sum();
        }

        private Object readResolve() {
            DoubleAdder a = new DoubleAdder();
            a.base = Double.doubleToRawLongBits(this.value);
            return a;
        }
    }

    private Object writeReplace() {
        return new SerializationProxy(this);
    }

    private void readObject(ObjectInputStream s) throws InvalidObjectException {
        throw new InvalidObjectException("Proxy required");
    }
}
