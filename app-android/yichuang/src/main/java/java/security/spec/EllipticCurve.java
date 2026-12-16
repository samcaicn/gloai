package java.security.spec;

import java.math.BigInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class EllipticCurve {
    private final BigInteger a;
    private final BigInteger b;
    private final ECField field;
    private final byte[] seed;

    private static void checkValidity(ECField field, BigInteger c, String cName) {
        if (field instanceof ECFieldFp) {
            BigInteger p = ((ECFieldFp) field).getP();
            if (p.compareTo(c) != 1) {
                throw new IllegalArgumentException(cName + " is too large");
            }
            if (c.signum() < 0) {
                throw new IllegalArgumentException(cName + " is negative");
            }
            return;
        }
        if (field instanceof ECFieldF2m) {
            int m = ((ECFieldF2m) field).getM();
            if (c.bitLength() > m) {
                throw new IllegalArgumentException(cName + " is too large");
            }
        }
    }

    public EllipticCurve(ECField field, BigInteger a, BigInteger b) {
        this(field, a, b, null);
    }

    public EllipticCurve(ECField field, BigInteger a, BigInteger b, byte[] seed) {
        if (field == null) {
            throw new NullPointerException("field is null");
        }
        if (a == null) {
            throw new NullPointerException("first coefficient is null");
        }
        if (b == null) {
            throw new NullPointerException("second coefficient is null");
        }
        checkValidity(field, a, "first coefficient");
        checkValidity(field, b, "second coefficient");
        this.field = field;
        this.a = a;
        this.b = b;
        if (seed != null) {
            this.seed = (byte[]) seed.clone();
        } else {
            this.seed = null;
        }
    }

    public ECField getField() {
        return this.field;
    }

    public BigInteger getA() {
        return this.a;
    }

    public BigInteger getB() {
        return this.b;
    }

    public byte[] getSeed() {
        if (this.seed == null) {
            return null;
        }
        return (byte[]) this.seed.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EllipticCurve) {
            EllipticCurve other = (EllipticCurve) obj;
            if (this.field.equals(other.field) && this.a.equals(other.a) && this.b.equals(other.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.field.hashCode() << (((this.a.hashCode() << 4) + 6) + (this.b.hashCode() << 2));
    }
}
