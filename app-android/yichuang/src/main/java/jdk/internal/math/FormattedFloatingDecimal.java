package jdk.internal.math;

import java.util.Arrays;
import jdk.internal.math.FloatingDecimal;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class FormattedFloatingDecimal {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final ThreadLocal<Object> threadLocalCharBuffer = new ThreadLocal<Object>() { // from class: jdk.internal.math.FormattedFloatingDecimal.1
        @Override // java.lang.ThreadLocal
        protected Object initialValue() {
            return new char[20];
        }
    };
    private int decExponentRounded;
    private char[] exponent;
    private char[] mantissa;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public enum Form {
        SCIENTIFIC,
        COMPATIBLE,
        DECIMAL_FLOAT,
        GENERAL
    }

    public static FormattedFloatingDecimal valueOf(double d, int precision, Form form) {
        FloatingDecimal.BinaryToASCIIConverter fdConverter = FloatingDecimal.getBinaryToASCIIConverter(d, form == Form.COMPATIBLE);
        return new FormattedFloatingDecimal(precision, form, fdConverter);
    }

    private static char[] getBuffer() {
        return (char[]) threadLocalCharBuffer.get();
    }

    private FormattedFloatingDecimal(int precision, Form form, FloatingDecimal.BinaryToASCIIConverter fdConverter) {
        if (fdConverter.isExceptional()) {
            this.mantissa = fdConverter.toJavaFormatString().toCharArray();
            this.exponent = null;
            return;
        }
        char[] digits = getBuffer();
        int nDigits = fdConverter.getDigits(digits);
        int decExp = fdConverter.getDecimalExponent();
        boolean isNegative = fdConverter.isNegative();
        switch (form) {
            case SCIENTIFIC:
                int exp = applyPrecision(decExp, digits, nDigits, precision + 1);
                fillScientific(precision, digits, nDigits, exp, isNegative);
                this.decExponentRounded = exp;
                return;
            case COMPATIBLE:
                this.decExponentRounded = decExp;
                fillCompatible(precision, digits, nDigits, decExp, isNegative);
                return;
            case DECIMAL_FLOAT:
                int exp2 = applyPrecision(decExp, digits, nDigits, decExp + precision);
                fillDecimal(precision, digits, nDigits, exp2, isNegative);
                this.decExponentRounded = exp2;
                return;
            case GENERAL:
                int exp3 = applyPrecision(decExp, digits, nDigits, precision);
                if (exp3 - 1 < -4 || exp3 - 1 >= precision) {
                    fillScientific(precision - 1, digits, nDigits, exp3, isNegative);
                } else {
                    fillDecimal(precision - exp3, digits, nDigits, exp3, isNegative);
                }
                this.decExponentRounded = exp3;
                return;
            default:
                return;
        }
    }

    public int getExponentRounded() {
        return this.decExponentRounded - 1;
    }

    public char[] getMantissa() {
        return this.mantissa;
    }

    public char[] getExponent() {
        return this.exponent;
    }

    private static int applyPrecision(int decExp, char[] digits, int nDigits, int prec) {
        if (prec >= nDigits || prec < 0) {
            return decExp;
        }
        if (prec == 0) {
            if (digits[0] >= '5') {
                digits[0] = '1';
                Arrays.fill(digits, 1, nDigits, '0');
                return decExp + 1;
            }
            Arrays.fill(digits, 0, nDigits, '0');
            return decExp;
        }
        if (digits[prec] >= '5') {
            int i = prec - 1;
            char c = digits[i];
            if (c == '9') {
                while (c == '9' && i > 0) {
                    i--;
                    c = digits[i];
                }
                if (c == '9') {
                    digits[0] = '1';
                    Arrays.fill(digits, 1, nDigits, '0');
                    return decExp + 1;
                }
            }
            digits[i] = (char) (c + 1);
            Arrays.fill(digits, i + 1, nDigits, '0');
        } else {
            Arrays.fill(digits, prec, nDigits, '0');
        }
        return decExp;
    }

    private void fillCompatible(int i, char[] cArr, int i2, int i3, boolean z) {
        int i4;
        int i5;
        if (i3 > 0 && i3 < 8) {
            if (i2 < i3) {
                int i6 = i3 - i2;
                this.mantissa = create(z, i2 + i6 + 2);
                System.arraycopy((Object) cArr, 0, (Object) this.mantissa, z ? 1 : 0, i2);
                Arrays.fill(this.mantissa, (z ? 1 : 0) + i2, (z ? 1 : 0) + i2 + i6, '0');
                this.mantissa[(z ? 1 : 0) + i2 + i6] = '.';
                this.mantissa[(z ? 1 : 0) + i2 + i6 + 1] = '0';
                return;
            }
            if (i3 < i2) {
                int min = Math.min(i2 - i3, i);
                this.mantissa = create(z, i3 + 1 + min);
                System.arraycopy((Object) cArr, 0, (Object) this.mantissa, z ? 1 : 0, i3);
                this.mantissa[(z ? 1 : 0) + i3] = '.';
                System.arraycopy((Object) cArr, i3, (Object) this.mantissa, (z ? 1 : 0) + i3 + 1, min);
                return;
            }
            this.mantissa = create(z, i2 + 2);
            System.arraycopy((Object) cArr, 0, (Object) this.mantissa, z ? 1 : 0, i2);
            this.mantissa[(z ? 1 : 0) + i2] = '.';
            this.mantissa[(z ? 1 : 0) + i2 + 1] = '0';
            return;
        }
        if (i3 <= 0 && i3 > -3) {
            int max = Math.max(0, Math.min(-i3, i));
            int max2 = Math.max(0, Math.min(i2, i + i3));
            if (max > 0) {
                this.mantissa = create(z, max + 2 + max2);
                this.mantissa[z ? 1 : 0] = '0';
                this.mantissa[(z ? 1 : 0) + 1] = '.';
                Arrays.fill(this.mantissa, (z ? 1 : 0) + 2, (z ? 1 : 0) + 2 + max, '0');
                if (max2 > 0) {
                    System.arraycopy((Object) cArr, 0, (Object) this.mantissa, (z ? 1 : 0) + 2 + max, max2);
                    return;
                }
                return;
            }
            if (max2 > 0) {
                this.mantissa = create(z, max + 2 + max2);
                this.mantissa[z ? 1 : 0] = '0';
                this.mantissa[(z ? 1 : 0) + 1] = '.';
                System.arraycopy((Object) cArr, 0, (Object) this.mantissa, (z ? 1 : 0) + 2, max2);
                return;
            }
            this.mantissa = create(z, 1);
            this.mantissa[z ? 1 : 0] = '0';
            return;
        }
        if (i2 > 1) {
            this.mantissa = create(z, i2 + 1);
            this.mantissa[z ? 1 : 0] = cArr[0];
            this.mantissa[(z ? 1 : 0) + 1] = '.';
            System.arraycopy((Object) cArr, 1, (Object) this.mantissa, (z ? 1 : 0) + 2, i2 - 1);
        } else {
            this.mantissa = create(z, 3);
            this.mantissa[z ? 1 : 0] = cArr[0];
            this.mantissa[(z ? 1 : 0) + 1] = '.';
            this.mantissa[(z ? 1 : 0) + 2] = '0';
        }
        boolean z2 = i3 <= 0;
        if (z2) {
            i4 = (-i3) + 1;
            i5 = 1;
        } else {
            i4 = i3 - 1;
            i5 = 0;
        }
        if (i4 <= 9) {
            this.exponent = create(z2, 1);
            this.exponent[i5] = (char) (i4 + 48);
        } else if (i4 <= 99) {
            this.exponent = create(z2, 2);
            this.exponent[i5] = (char) ((i4 / 10) + 48);
            this.exponent[i5 + 1] = (char) ((i4 % 10) + 48);
        } else {
            this.exponent = create(z2, 3);
            this.exponent[i5] = (char) ((i4 / 100) + 48);
            int i7 = i4 % 100;
            this.exponent[i5 + 1] = (char) ((i7 / 10) + 48);
            this.exponent[i5 + 2] = (char) ((i7 % 10) + 48);
        }
    }

    private static char[] create(boolean isNegative, int size) {
        if (isNegative) {
            char[] r = new char[size + 1];
            r[0] = '-';
            return r;
        }
        return new char[size];
    }

    private void fillDecimal(int i, char[] cArr, int i2, int i3, boolean z) {
        if (i3 > 0) {
            if (i2 < i3) {
                this.mantissa = create(z, i3);
                System.arraycopy((Object) cArr, 0, (Object) this.mantissa, z ? 1 : 0, i2);
                Arrays.fill(this.mantissa, (z ? 1 : 0) + i2, (z ? 1 : 0) + i3, '0');
                return;
            }
            int min = Math.min(i2 - i3, i);
            this.mantissa = create(z, (min > 0 ? min + 1 : 0) + i3);
            System.arraycopy((Object) cArr, 0, (Object) this.mantissa, z ? 1 : 0, i3);
            if (min > 0) {
                this.mantissa[(z ? 1 : 0) + i3] = '.';
                System.arraycopy((Object) cArr, i3, (Object) this.mantissa, (z ? 1 : 0) + i3 + 1, min);
                return;
            }
            return;
        }
        if (i3 <= 0) {
            int max = Math.max(0, Math.min(-i3, i));
            int max2 = Math.max(0, Math.min(i2, i + i3));
            if (max > 0) {
                this.mantissa = create(z, max + 2 + max2);
                this.mantissa[z ? 1 : 0] = '0';
                this.mantissa[(z ? 1 : 0) + 1] = '.';
                Arrays.fill(this.mantissa, (z ? 1 : 0) + 2, (z ? 1 : 0) + 2 + max, '0');
                if (max2 > 0) {
                    System.arraycopy((Object) cArr, 0, (Object) this.mantissa, (z ? 1 : 0) + 2 + max, max2);
                    return;
                }
                return;
            }
            if (max2 > 0) {
                this.mantissa = create(z, max + 2 + max2);
                this.mantissa[z ? 1 : 0] = '0';
                this.mantissa[(z ? 1 : 0) + 1] = '.';
                System.arraycopy((Object) cArr, 0, (Object) this.mantissa, (z ? 1 : 0) + 2, max2);
                return;
            }
            this.mantissa = create(z, 1);
            this.mantissa[z ? 1 : 0] = '0';
        }
    }

    private void fillScientific(int i, char[] cArr, int i2, int i3, boolean z) {
        char c;
        int i4;
        int max = Math.max(0, Math.min(i2 - 1, i));
        if (max > 0) {
            this.mantissa = create(z, max + 2);
            this.mantissa[z ? 1 : 0] = cArr[0];
            this.mantissa[(z ? 1 : 0) + 1] = '.';
            System.arraycopy((Object) cArr, 1, (Object) this.mantissa, (z ? 1 : 0) + 2, max);
        } else {
            this.mantissa = create(z, 1);
            this.mantissa[z ? 1 : 0] = cArr[0];
        }
        if (i3 <= 0) {
            c = '-';
            i4 = (-i3) + 1;
        } else {
            c = '+';
            i4 = i3 - 1;
        }
        if (i4 <= 9) {
            this.exponent = new char[]{c, '0', (char) (i4 + 48)};
        } else {
            if (i4 <= 99) {
                this.exponent = new char[]{c, (char) ((i4 / 10) + 48), (char) ((i4 % 10) + 48)};
                return;
            }
            char c2 = (char) ((i4 / 100) + 48);
            int i5 = i4 % 100;
            this.exponent = new char[]{c, c2, (char) ((i5 / 10) + 48), (char) ((i5 % 10) + 48)};
        }
    }
}
