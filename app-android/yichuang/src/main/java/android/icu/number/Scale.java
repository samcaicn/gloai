package android.icu.number;

import android.icu.impl.number.DecimalQuantity;
import android.icu.impl.number.RoundingUtils;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class Scale {
    final BigDecimal arbitrary;
    final int magnitude;
    final MathContext mc;
    final BigDecimal reciprocal;
    private static final Scale DEFAULT = new Scale(0, null);
    private static final Scale HUNDRED = new Scale(2, null);
    private static final Scale THOUSAND = new Scale(3, null);
    private static final BigDecimal BIG_DECIMAL_100 = BigDecimal.valueOf(100L);
    private static final BigDecimal BIG_DECIMAL_1000 = BigDecimal.valueOf(1000L);

    private Scale(int magnitude, BigDecimal arbitrary) {
        this(magnitude, arbitrary, RoundingUtils.DEFAULT_MATH_CONTEXT_34_DIGITS);
    }

    private Scale(int magnitude, BigDecimal arbitrary, MathContext mc) {
        BigDecimal stripTrailingZeros;
        if (arbitrary != null) {
            if (arbitrary.compareTo(BigDecimal.ZERO) == 0) {
                stripTrailingZeros = BigDecimal.ZERO;
            } else {
                stripTrailingZeros = arbitrary.stripTrailingZeros();
            }
            arbitrary = stripTrailingZeros;
            if (arbitrary.precision() == 1 && arbitrary.unscaledValue().equals(BigInteger.ONE)) {
                magnitude -= arbitrary.scale();
                arbitrary = null;
            }
        }
        this.magnitude = magnitude;
        this.arbitrary = arbitrary;
        this.mc = mc;
        if (arbitrary != null && BigDecimal.ZERO.compareTo(arbitrary) != 0) {
            this.reciprocal = BigDecimal.ONE.divide(arbitrary, mc);
        } else {
            this.reciprocal = null;
        }
    }

    public static Scale none() {
        return DEFAULT;
    }

    public static Scale powerOfTen(int power) {
        if (power == 0) {
            return DEFAULT;
        }
        if (power == 2) {
            return HUNDRED;
        }
        if (power == 3) {
            return THOUSAND;
        }
        return new Scale(power, null);
    }

    public static Scale byBigDecimal(BigDecimal multiplicand) {
        if (multiplicand.compareTo(BigDecimal.ONE) == 0) {
            return DEFAULT;
        }
        if (multiplicand.compareTo(BIG_DECIMAL_100) == 0) {
            return HUNDRED;
        }
        if (multiplicand.compareTo(BIG_DECIMAL_1000) == 0) {
            return THOUSAND;
        }
        return new Scale(0, multiplicand);
    }

    public static Scale byDouble(double multiplicand) {
        if (multiplicand == 1.0d) {
            return DEFAULT;
        }
        if (multiplicand == 100.0d) {
            return HUNDRED;
        }
        if (multiplicand == 1000.0d) {
            return THOUSAND;
        }
        return new Scale(0, BigDecimal.valueOf(multiplicand));
    }

    public static Scale byDoubleAndPowerOfTen(double multiplicand, int power) {
        return new Scale(power, BigDecimal.valueOf(multiplicand));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isValid() {
        return (this.magnitude == 0 && this.arbitrary == null) ? false : true;
    }

    @Deprecated
    public Scale withMathContext(MathContext mc) {
        if (this.mc.equals(mc)) {
            return this;
        }
        return new Scale(this.magnitude, this.arbitrary, mc);
    }

    @Deprecated
    public void applyTo(DecimalQuantity quantity) {
        quantity.adjustMagnitude(this.magnitude);
        if (this.arbitrary != null) {
            quantity.multiplyBy(this.arbitrary);
        }
    }

    @Deprecated
    public void applyReciprocalTo(DecimalQuantity quantity) {
        quantity.adjustMagnitude(-this.magnitude);
        if (this.reciprocal != null) {
            quantity.multiplyBy(this.reciprocal);
            quantity.roundToMagnitude(quantity.getMagnitude() - this.mc.getPrecision(), this.mc);
        }
    }
}
