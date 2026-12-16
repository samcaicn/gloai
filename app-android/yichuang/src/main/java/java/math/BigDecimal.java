package java.math;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.StreamCorruptedException;
import java.util.Arrays;
import java.util.zip.ZipUtils;
import jdk.internal.math.DoubleConsts;
import sun.misc.Unsafe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class BigDecimal extends Number implements Comparable<BigDecimal> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long DIV_NUM_BASE = 4294967296L;
    private static final long HALF_LONG_MAX_VALUE = 4611686018427387903L;
    private static final long HALF_LONG_MIN_VALUE = -4611686018427387904L;
    static final long INFLATED = Long.MIN_VALUE;
    private static final int MAX_COMPACT_DIGITS = 18;

    @Deprecated(since = "9")
    public static final int ROUND_CEILING = 2;

    @Deprecated(since = "9")
    public static final int ROUND_DOWN = 1;

    @Deprecated(since = "9")
    public static final int ROUND_FLOOR = 3;

    @Deprecated(since = "9")
    public static final int ROUND_HALF_DOWN = 5;

    @Deprecated(since = "9")
    public static final int ROUND_HALF_EVEN = 6;

    @Deprecated(since = "9")
    public static final int ROUND_HALF_UP = 4;

    @Deprecated(since = "9")
    public static final int ROUND_UNNECESSARY = 7;

    @Deprecated(since = "9")
    public static final int ROUND_UP = 0;
    private static final long serialVersionUID = 6108874887143696463L;
    private final transient long intCompact;
    private final BigInteger intVal;
    private transient int precision;
    private final int scale;
    private transient String stringCache;
    private static final BigInteger INFLATED_BIGINT = BigInteger.valueOf(Long.MIN_VALUE);
    private static final ThreadLocal<StringBuilderHelper> threadLocalStringBuilderHelper = new ThreadLocal<StringBuilderHelper>() { // from class: java.math.BigDecimal.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public StringBuilderHelper initialValue() {
            return new StringBuilderHelper();
        }
    };
    private static final BigDecimal[] ZERO_THROUGH_TEN = {new BigDecimal(BigInteger.ZERO, 0, 0, 1), new BigDecimal(BigInteger.ONE, 1, 0, 1), new BigDecimal(BigInteger.TWO, 2, 0, 1), new BigDecimal(BigInteger.valueOf(3), 3, 0, 1), new BigDecimal(BigInteger.valueOf(4), 4, 0, 1), new BigDecimal(BigInteger.valueOf(5), 5, 0, 1), new BigDecimal(BigInteger.valueOf(6), 6, 0, 1), new BigDecimal(BigInteger.valueOf(7), 7, 0, 1), new BigDecimal(BigInteger.valueOf(8), 8, 0, 1), new BigDecimal(BigInteger.valueOf(9), 9, 0, 1), new BigDecimal(BigInteger.TEN, 10, 0, 2)};
    private static final BigDecimal[] ZERO_SCALED_BY = {ZERO_THROUGH_TEN[0], new BigDecimal(BigInteger.ZERO, 0, 1, 1), new BigDecimal(BigInteger.ZERO, 0, 2, 1), new BigDecimal(BigInteger.ZERO, 0, 3, 1), new BigDecimal(BigInteger.ZERO, 0, 4, 1), new BigDecimal(BigInteger.ZERO, 0, 5, 1), new BigDecimal(BigInteger.ZERO, 0, 6, 1), new BigDecimal(BigInteger.ZERO, 0, 7, 1), new BigDecimal(BigInteger.ZERO, 0, 8, 1), new BigDecimal(BigInteger.ZERO, 0, 9, 1), new BigDecimal(BigInteger.ZERO, 0, 10, 1), new BigDecimal(BigInteger.ZERO, 0, 11, 1), new BigDecimal(BigInteger.ZERO, 0, 12, 1), new BigDecimal(BigInteger.ZERO, 0, 13, 1), new BigDecimal(BigInteger.ZERO, 0, 14, 1), new BigDecimal(BigInteger.ZERO, 0, 15, 1)};
    public static final BigDecimal ZERO = ZERO_THROUGH_TEN[0];
    public static final BigDecimal ONE = ZERO_THROUGH_TEN[1];
    public static final BigDecimal TEN = ZERO_THROUGH_TEN[10];
    private static final BigDecimal ONE_TENTH = valueOf(1, 1);
    private static final BigDecimal ONE_HALF = valueOf(5, 1);
    private static final double[] DOUBLE_10_POW = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d};
    private static final float[] FLOAT_10_POW = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};
    private static final long[] LONG_TEN_POWERS_TABLE = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L, 100000000000L, 1000000000000L, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L};
    private static volatile BigInteger[] BIG_TEN_POWERS_TABLE = {BigInteger.ONE, BigInteger.valueOf(10), BigInteger.valueOf(100), BigInteger.valueOf(1000), BigInteger.valueOf(10000), BigInteger.valueOf(100000), BigInteger.valueOf(1000000), BigInteger.valueOf(10000000), BigInteger.valueOf(100000000), BigInteger.valueOf(1000000000), BigInteger.valueOf(10000000000L), BigInteger.valueOf(100000000000L), BigInteger.valueOf(1000000000000L), BigInteger.valueOf(10000000000000L), BigInteger.valueOf(100000000000000L), BigInteger.valueOf(1000000000000000L), BigInteger.valueOf(10000000000000000L), BigInteger.valueOf(100000000000000000L), BigInteger.valueOf(1000000000000000000L)};
    private static final int BIG_TEN_POWERS_TABLE_INITLEN = BIG_TEN_POWERS_TABLE.length;
    private static final int BIG_TEN_POWERS_TABLE_MAX = BIG_TEN_POWERS_TABLE_INITLEN * 16;
    private static final long[] THRESHOLDS_TABLE = {Long.MAX_VALUE, 922337203685477580L, 92233720368547758L, 9223372036854775L, 922337203685477L, 92233720368547L, 9223372036854L, 922337203685L, 92233720368L, 9223372036L, 922337203, 92233720, 9223372, 922337, 92233, 9223, 922, 92, 9};
    private static final long[][] LONGLONG_TEN_POWERS_TABLE = {new long[]{0, -8446744073709551616L}, new long[]{5, 7766279631452241920L}, new long[]{54, 3875820019684212736L}, new long[]{542, 1864712049423024128L}, new long[]{5421, 200376420520689664L}, new long[]{54210, 2003764205206896640L}, new long[]{542101, 1590897978359414784L}, new long[]{5421010, -2537764290115403776L}, new long[]{54210108, -6930898827444486144L}, new long[]{542101086, 4477988020393345024L}, new long[]{5421010862L, 7886392056514347008L}, new long[]{54210108624L, 5076944270305263616L}, new long[]{542101086242L, -4570789518076018688L}, new long[]{5421010862427L, -8814407033341083648L}, new long[]{54210108624275L, 4089650035136921600L}, new long[]{542101086242752L, 4003012203950112768L}, new long[]{5421010862427522L, 3136633892082024448L}, new long[]{54210108624275221L, -5527149226598858752L}, new long[]{542101086242752217L, 68739955140067328L}, new long[]{5421010862427522170L, 687399551400673280L}};

    /* JADX INFO: Access modifiers changed from: package-private */
    public BigDecimal(BigInteger intVal, long val, int scale, int prec) {
        this.scale = scale;
        this.precision = prec;
        this.intCompact = val;
        this.intVal = intVal;
    }

    public BigDecimal(char[] in, int offset, int len) {
        this(in, offset, len, MathContext.UNLIMITED);
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x01e7, code lost:
    
        if (r14 <= '9') goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x026f, code lost:
    
        if (r11 == 0) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0273, code lost:
    
        if (r8 == 0) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0279, code lost:
    
        r12 = adjustScale(r12, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0283, code lost:
    
        if (r0 == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0285, code lost:
    
        r15 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0288, code lost:
    
        r2 = new java.math.BigInteger(r6, r15, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x028b, code lost:
    
        r14 = compactValFor(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x028f, code lost:
    
        r3 = r34.precision;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0291, code lost:
    
        if (r3 <= 0) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0293, code lost:
    
        if (r11 <= r3) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0299, code lost:
    
        if (r14 != Long.MIN_VALUE) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x029b, code lost:
    
        r5 = r11 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x029d, code lost:
    
        if (r5 <= 0) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x029f, code lost:
    
        r32 = r6;
        r33 = r7;
        r19 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x02a8, code lost:
    
        r12 = checkScaleNonZero(r12 - r5);
        r2 = divideAndRoundByTenPow(r2, r5, r34.roundingMode.oldMode);
        r14 = compactValFor(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x02bd, code lost:
    
        if (r14 == Long.MIN_VALUE) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x02ca, code lost:
    
        r11 = bigDigitLength(r2);
        r5 = r11 - r3;
        r6 = r32;
        r7 = r33;
        r8 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x02bf, code lost:
    
        r9 = longDigitLength(r14);
        r7 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x02f2, code lost:
    
        if (r14 == Long.MIN_VALUE) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x02f4, code lost:
    
        r5 = r9 - r3;
        r6 = r9;
        r8 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x02f8, code lost:
    
        if (r5 <= 0) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x02fd, code lost:
    
        r7 = checkScaleNonZero(r7 - r5);
        r8 = divideAndRound(r8, java.math.BigDecimal.LONG_TEN_POWERS_TABLE[r5], r34.roundingMode.oldMode);
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0313, code lost:
    
        r6 = longDigitLength(r8);
        r5 = r6 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0317, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0320, code lost:
    
        r2 = null;
        r3 = r8;
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0327, code lost:
    
        r3 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x02d4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x02df, code lost:
    
        r33 = r7;
        r9 = r11;
        r7 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x02e8, code lost:
    
        r33 = r7;
        r9 = r11;
        r7 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x032c, code lost:
    
        r9 = r11;
        r7 = r12;
        r3 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0342, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x034e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0287, code lost:
    
        r15 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0358, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x036b, code lost:
    
        throw new java.lang.NumberFormatException("No digits found.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x036c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00fe, code lost:
    
        if (r33 == 'e') goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0102, code lost:
    
        if (r33 != 'E') goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0123, code lost:
    
        throw new java.lang.NumberFormatException("Character " + r33 + " is neither a decimal digit number, decimal point, nor \"e\" notation exponential mark.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0124, code lost:
    
        r5 = parseExp(r31, r4, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0128, code lost:
    
        r33 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x012e, code lost:
    
        if (((int) r5) != r5) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0136, code lost:
    
        throw new java.lang.NumberFormatException("Exponent overflow.");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0221 A[Catch: ArrayIndexOutOfBoundsException | NegativeArraySizeException -> 0x027b, TryCatch #1 {ArrayIndexOutOfBoundsException | NegativeArraySizeException -> 0x027b, blocks: (B:162:0x01f6, B:152:0x0211, B:154:0x0221, B:156:0x0234, B:160:0x0217, B:168:0x0207, B:169:0x0205, B:172:0x01ec, B:180:0x023b, B:181:0x0240, B:188:0x024a, B:189:0x0251, B:190:0x0252, B:196:0x0275, B:259:0x025d, B:260:0x0262), top: B:161:0x01f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0226  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BigDecimal(char[] r31, int r32, int r33, java.math.MathContext r34) {
        /*
            Method dump skipped, instructions count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.math.BigDecimal.<init>(char[], int, int, java.math.MathContext):void");
    }

    private int adjustScale(int scl, long exp) {
        long adjustedScale = scl - exp;
        if (adjustedScale > ZipUtils.UPPER_UNIXTIME_BOUND || adjustedScale < -2147483648L) {
            throw new NumberFormatException("Scale out of range.");
        }
        int scl2 = (int) adjustedScale;
        return scl2;
    }

    private static long parseExp(char[] in, int offset, int len) {
        int v;
        long exp = 0;
        int offset2 = offset + 1;
        char c = in[offset2];
        int len2 = len - 1;
        boolean negexp = c == '-' ? true : $assertionsDisabled;
        if (negexp || c == '+') {
            offset2++;
            c = in[offset2];
            len2--;
        }
        if (len2 <= 0) {
            throw new NumberFormatException("No exponent digits.");
        }
        while (len2 > 10 && (c == '0' || Character.digit(c, 10) == 0)) {
            offset2++;
            c = in[offset2];
            len2--;
        }
        if (len2 > 10) {
            throw new NumberFormatException("Too many nonzero exponent digits.");
        }
        while (true) {
            if (c >= '0' && c <= '9') {
                v = c - '0';
            } else {
                v = Character.digit(c, 10);
                if (v < 0) {
                    throw new NumberFormatException("Not a digit.");
                }
            }
            exp = (10 * exp) + v;
            if (len2 != 1) {
                offset2++;
                c = in[offset2];
                len2--;
            } else {
                if (negexp) {
                    return -exp;
                }
                return exp;
            }
        }
    }

    public BigDecimal(char[] in) {
        this(in, 0, in.length);
    }

    public BigDecimal(char[] in, MathContext mc) {
        this(in, 0, in.length, mc);
    }

    public BigDecimal(String val) {
        this(val.toCharArray(), 0, val.length());
    }

    public BigDecimal(String val, MathContext mc) {
        this(val.toCharArray(), 0, val.length(), mc);
    }

    public BigDecimal(double val) {
        this(val, MathContext.UNLIMITED);
    }

    public BigDecimal(double val, MathContext mc) {
        long significand;
        BigInteger rb;
        if (Double.isInfinite(val) || Double.isNaN(val)) {
            throw new NumberFormatException("Infinite or NaN");
        }
        long valBits = Double.doubleToLongBits(val);
        int sign = (valBits >> 63) == 0 ? 1 : -1;
        int exponent = (int) ((valBits >> 52) & 2047);
        if (exponent == 0) {
            significand = (DoubleConsts.SIGNIF_BIT_MASK & valBits) << 1;
        } else {
            significand = (DoubleConsts.SIGNIF_BIT_MASK & valBits) | 4503599627370496L;
        }
        int exponent2 = exponent - 1075;
        if (significand == 0) {
            this.intVal = BigInteger.ZERO;
            this.scale = 0;
            this.intCompact = 0L;
            this.precision = 1;
            return;
        }
        while ((1 & significand) == 0) {
            significand >>= 1;
            exponent2++;
        }
        int scl = 0;
        long compactVal = sign * significand;
        if (exponent2 == 0) {
            rb = compactVal == Long.MIN_VALUE ? INFLATED_BIGINT : null;
        } else {
            if (exponent2 < 0) {
                rb = BigInteger.valueOf(5L).pow(-exponent2).multiply(compactVal);
                scl = -exponent2;
            } else {
                BigInteger rb2 = BigInteger.TWO;
                rb = rb2.pow(exponent2).multiply(compactVal);
            }
            compactVal = compactValFor(rb);
        }
        int drop = 0;
        int mcp = mc.precision;
        if (mcp > 0) {
            int mode = mc.roundingMode.oldMode;
            if (compactVal == Long.MIN_VALUE) {
                int prec = bigDigitLength(rb);
                int drop2 = prec - mcp;
                while (true) {
                    if (drop2 <= 0) {
                        drop = prec;
                        break;
                    }
                    long valBits2 = valBits;
                    int sign2 = sign;
                    scl = checkScaleNonZero(scl - drop2);
                    rb = divideAndRoundByTenPow(rb, drop2, mode);
                    compactVal = compactValFor(rb);
                    if (compactVal != Long.MIN_VALUE) {
                        drop = prec;
                        break;
                    }
                    prec = bigDigitLength(rb);
                    drop2 = prec - mcp;
                    valBits = valBits2;
                    sign = sign2;
                }
            }
            if (compactVal != Long.MIN_VALUE) {
                int prec2 = longDigitLength(compactVal);
                int drop3 = prec2 - mcp;
                drop = prec2;
                while (drop3 > 0) {
                    scl = checkScaleNonZero(scl - drop3);
                    compactVal = divideAndRound(compactVal, LONG_TEN_POWERS_TABLE[drop3], mc.roundingMode.oldMode);
                    drop = longDigitLength(compactVal);
                    drop3 = drop - mcp;
                    exponent2 = exponent2;
                    significand = significand;
                }
                rb = null;
            }
        }
        this.intVal = rb;
        this.intCompact = compactVal;
        this.scale = scl;
        this.precision = drop;
    }

    private static BigInteger toStrictBigInteger(BigInteger val) {
        if (val.getClass() == BigInteger.class) {
            return val;
        }
        return new BigInteger((byte[]) val.toByteArray().clone());
    }

    public BigDecimal(BigInteger val) {
        this.scale = 0;
        this.intVal = toStrictBigInteger(val);
        this.intCompact = compactValFor(this.intVal);
    }

    public BigDecimal(BigInteger val, MathContext mc) {
        this(toStrictBigInteger(val), 0, mc);
    }

    public BigDecimal(BigInteger unscaledVal, int scale) {
        this.intVal = toStrictBigInteger(unscaledVal);
        this.intCompact = compactValFor(this.intVal);
        this.scale = scale;
    }

    public BigDecimal(BigInteger unscaledVal, int scale, MathContext mc) {
        BigInteger unscaledVal2 = toStrictBigInteger(unscaledVal);
        long compactVal = compactValFor(unscaledVal2);
        int mcp = mc.precision;
        int prec = 0;
        if (mcp > 0) {
            int mode = mc.roundingMode.oldMode;
            if (compactVal == Long.MIN_VALUE) {
                prec = bigDigitLength(unscaledVal2);
                int drop = prec - mcp;
                while (drop > 0) {
                    scale = checkScaleNonZero(scale - drop);
                    unscaledVal2 = divideAndRoundByTenPow(unscaledVal2, drop, mode);
                    compactVal = compactValFor(unscaledVal2);
                    if (compactVal != Long.MIN_VALUE) {
                        break;
                    }
                    prec = bigDigitLength(unscaledVal2);
                    drop = prec - mcp;
                }
            }
            if (compactVal != Long.MIN_VALUE) {
                prec = longDigitLength(compactVal);
                int drop2 = prec - mcp;
                while (drop2 > 0) {
                    scale = checkScaleNonZero(scale - drop2);
                    compactVal = divideAndRound(compactVal, LONG_TEN_POWERS_TABLE[drop2], mode);
                    prec = longDigitLength(compactVal);
                    drop2 = prec - mcp;
                }
                unscaledVal2 = null;
            }
        }
        this.intVal = unscaledVal2;
        this.intCompact = compactVal;
        this.scale = scale;
        this.precision = prec;
    }

    public BigDecimal(int val) {
        this.intCompact = val;
        this.scale = 0;
        this.intVal = null;
    }

    public BigDecimal(int val, MathContext mc) {
        int mcp = mc.precision;
        long compactVal = val;
        int scl = 0;
        int prec = 0;
        if (mcp > 0) {
            prec = longDigitLength(compactVal);
            int drop = prec - mcp;
            while (drop > 0) {
                scl = checkScaleNonZero(scl - drop);
                compactVal = divideAndRound(compactVal, LONG_TEN_POWERS_TABLE[drop], mc.roundingMode.oldMode);
                prec = longDigitLength(compactVal);
                drop = prec - mcp;
            }
        }
        this.intVal = null;
        this.intCompact = compactVal;
        this.scale = scl;
        this.precision = prec;
    }

    public BigDecimal(long val) {
        this.intCompact = val;
        this.intVal = val == Long.MIN_VALUE ? INFLATED_BIGINT : null;
        this.scale = 0;
    }

    public BigDecimal(long val, MathContext mc) {
        int mcp = mc.precision;
        int mode = mc.roundingMode.oldMode;
        int prec = 0;
        int scl = 0;
        BigInteger rb = val == Long.MIN_VALUE ? INFLATED_BIGINT : null;
        if (mcp > 0) {
            if (val == Long.MIN_VALUE) {
                prec = 19;
                int drop = 19 - mcp;
                while (drop > 0) {
                    scl = checkScaleNonZero(scl - drop);
                    rb = divideAndRoundByTenPow(rb, drop, mode);
                    val = compactValFor(rb);
                    if (val != Long.MIN_VALUE) {
                        break;
                    }
                    prec = bigDigitLength(rb);
                    drop = prec - mcp;
                }
            }
            if (val != Long.MIN_VALUE) {
                prec = longDigitLength(val);
                int drop2 = prec - mcp;
                while (drop2 > 0) {
                    scl = checkScaleNonZero(scl - drop2);
                    val = divideAndRound(val, LONG_TEN_POWERS_TABLE[drop2], mc.roundingMode.oldMode);
                    prec = longDigitLength(val);
                    drop2 = prec - mcp;
                }
                rb = null;
            }
        }
        this.intVal = rb;
        this.intCompact = val;
        this.scale = scl;
        this.precision = prec;
    }

    public static BigDecimal valueOf(long unscaledVal, int scale) {
        if (scale == 0) {
            return valueOf(unscaledVal);
        }
        if (unscaledVal == 0) {
            return zeroValueOf(scale);
        }
        return new BigDecimal(unscaledVal == Long.MIN_VALUE ? INFLATED_BIGINT : null, unscaledVal, scale, 0);
    }

    public static BigDecimal valueOf(long val) {
        if (val >= 0 && val < ZERO_THROUGH_TEN.length) {
            return ZERO_THROUGH_TEN[(int) val];
        }
        if (val != Long.MIN_VALUE) {
            return new BigDecimal((BigInteger) null, val, 0, 0);
        }
        return new BigDecimal(INFLATED_BIGINT, val, 0, 0);
    }

    static BigDecimal valueOf(long unscaledVal, int scale, int prec) {
        if (scale == 0 && unscaledVal >= 0 && unscaledVal < ZERO_THROUGH_TEN.length) {
            return ZERO_THROUGH_TEN[(int) unscaledVal];
        }
        if (unscaledVal == 0) {
            return zeroValueOf(scale);
        }
        return new BigDecimal(unscaledVal == Long.MIN_VALUE ? INFLATED_BIGINT : null, unscaledVal, scale, prec);
    }

    static BigDecimal valueOf(BigInteger intVal, int scale, int prec) {
        long val = compactValFor(intVal);
        if (val == 0) {
            return zeroValueOf(scale);
        }
        if (scale == 0 && val >= 0 && val < ZERO_THROUGH_TEN.length) {
            return ZERO_THROUGH_TEN[(int) val];
        }
        return new BigDecimal(intVal, val, scale, prec);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static BigDecimal zeroValueOf(int scale) {
        if (scale >= 0 && scale < ZERO_SCALED_BY.length) {
            return ZERO_SCALED_BY[scale];
        }
        return new BigDecimal(BigInteger.ZERO, 0L, scale, 1);
    }

    public static BigDecimal valueOf(double val) {
        return new BigDecimal(Double.toString(val));
    }

    public BigDecimal add(BigDecimal augend) {
        if (this.intCompact != Long.MIN_VALUE) {
            if (augend.intCompact != Long.MIN_VALUE) {
                return add(this.intCompact, this.scale, augend.intCompact, augend.scale);
            }
            return add(this.intCompact, this.scale, augend.intVal, augend.scale);
        }
        if (augend.intCompact != Long.MIN_VALUE) {
            return add(augend.intCompact, augend.scale, this.intVal, this.scale);
        }
        return add(this.intVal, this.scale, augend.intVal, augend.scale);
    }

    public BigDecimal add(BigDecimal augend, MathContext mc) {
        if (mc.precision == 0) {
            return add(augend);
        }
        BigDecimal lhs = this;
        boolean lhsIsZero = lhs.signum() == 0;
        boolean augendIsZero = augend.signum() == 0;
        if (lhsIsZero || augendIsZero) {
            int preferredScale = Math.max(lhs.scale(), augend.scale());
            if (lhsIsZero && augendIsZero) {
                return zeroValueOf(preferredScale);
            }
            BigDecimal result = lhsIsZero ? doRound(augend, mc) : doRound(lhs, mc);
            if (result.scale() == preferredScale) {
                return result;
            }
            if (result.scale() > preferredScale) {
                return stripZerosToMatchScale(result.intVal, result.intCompact, result.scale, preferredScale);
            }
            int precisionDiff = mc.precision - result.precision();
            int scaleDiff = preferredScale - result.scale();
            if (precisionDiff >= scaleDiff) {
                return result.setScale(preferredScale);
            }
            return result.setScale(result.scale() + precisionDiff);
        }
        long padding = lhs.scale - augend.scale;
        if (padding != 0) {
            BigDecimal[] arg = preAlign(lhs, augend, padding, mc);
            matchScale(arg);
            lhs = arg[0];
            augend = arg[1];
        }
        return doRound(lhs.inflated().add(augend.inflated()), lhs.scale, mc);
    }

    private BigDecimal[] preAlign(BigDecimal lhs, BigDecimal augend, long padding, MathContext mc) {
        BigDecimal big;
        BigDecimal small;
        if (padding < 0) {
            big = lhs;
            small = augend;
        } else {
            big = augend;
            small = lhs;
        }
        long estResultUlpScale = (big.scale - big.precision()) + mc.precision;
        long smallHighDigitPos = (small.scale - small.precision()) + 1;
        if (smallHighDigitPos > big.scale + 2 && smallHighDigitPos > 2 + estResultUlpScale) {
            small = valueOf(small.signum(), checkScale(Math.max(big.scale, estResultUlpScale) + 3));
        }
        BigDecimal[] result = {big, small};
        return result;
    }

    public BigDecimal subtract(BigDecimal subtrahend) {
        if (this.intCompact != Long.MIN_VALUE) {
            if (subtrahend.intCompact != Long.MIN_VALUE) {
                return add(this.intCompact, this.scale, -subtrahend.intCompact, subtrahend.scale);
            }
            return add(this.intCompact, this.scale, subtrahend.intVal.negate(), subtrahend.scale);
        }
        if (subtrahend.intCompact != Long.MIN_VALUE) {
            return add(-subtrahend.intCompact, subtrahend.scale, this.intVal, this.scale);
        }
        return add(this.intVal, this.scale, subtrahend.intVal.negate(), subtrahend.scale);
    }

    public BigDecimal subtract(BigDecimal subtrahend, MathContext mc) {
        if (mc.precision == 0) {
            return subtract(subtrahend);
        }
        return add(subtrahend.negate(), mc);
    }

    public BigDecimal multiply(BigDecimal multiplicand) {
        int productScale = checkScale(this.scale + multiplicand.scale);
        if (this.intCompact != Long.MIN_VALUE) {
            if (multiplicand.intCompact != Long.MIN_VALUE) {
                return multiply(this.intCompact, multiplicand.intCompact, productScale);
            }
            return multiply(this.intCompact, multiplicand.intVal, productScale);
        }
        if (multiplicand.intCompact != Long.MIN_VALUE) {
            return multiply(multiplicand.intCompact, this.intVal, productScale);
        }
        return multiply(this.intVal, multiplicand.intVal, productScale);
    }

    public BigDecimal multiply(BigDecimal multiplicand, MathContext mc) {
        if (mc.precision == 0) {
            return multiply(multiplicand);
        }
        int productScale = checkScale(this.scale + multiplicand.scale);
        if (this.intCompact != Long.MIN_VALUE) {
            if (multiplicand.intCompact != Long.MIN_VALUE) {
                return multiplyAndRound(this.intCompact, multiplicand.intCompact, productScale, mc);
            }
            return multiplyAndRound(this.intCompact, multiplicand.intVal, productScale, mc);
        }
        if (multiplicand.intCompact != Long.MIN_VALUE) {
            return multiplyAndRound(multiplicand.intCompact, this.intVal, productScale, mc);
        }
        return multiplyAndRound(this.intVal, multiplicand.intVal, productScale, mc);
    }

    @Deprecated(since = "9")
    public BigDecimal divide(BigDecimal divisor, int scale, int roundingMode) {
        if (roundingMode < 0 || roundingMode > 7) {
            throw new IllegalArgumentException("Invalid rounding mode");
        }
        if (this.intCompact != Long.MIN_VALUE) {
            if (divisor.intCompact != Long.MIN_VALUE) {
                return divide(this.intCompact, this.scale, divisor.intCompact, divisor.scale, scale, roundingMode);
            }
            return divide(this.intCompact, this.scale, divisor.intVal, divisor.scale, scale, roundingMode);
        }
        if (divisor.intCompact != Long.MIN_VALUE) {
            return divide(this.intVal, this.scale, divisor.intCompact, divisor.scale, scale, roundingMode);
        }
        return divide(this.intVal, this.scale, divisor.intVal, divisor.scale, scale, roundingMode);
    }

    public BigDecimal divide(BigDecimal divisor, int scale, RoundingMode roundingMode) {
        return divide(divisor, scale, roundingMode.oldMode);
    }

    @Deprecated(since = "9")
    public BigDecimal divide(BigDecimal divisor, int roundingMode) {
        return divide(divisor, this.scale, roundingMode);
    }

    public BigDecimal divide(BigDecimal divisor, RoundingMode roundingMode) {
        return divide(divisor, this.scale, roundingMode.oldMode);
    }

    public BigDecimal divide(BigDecimal divisor) {
        if (divisor.signum() == 0) {
            if (signum() == 0) {
                throw new ArithmeticException("Division undefined");
            }
            throw new ArithmeticException("Division by zero");
        }
        int preferredScale = saturateLong(this.scale - divisor.scale);
        if (signum() == 0) {
            return zeroValueOf(preferredScale);
        }
        MathContext mc = new MathContext((int) Math.min(precision() + ((long) Math.ceil((divisor.precision() * 10.0d) / 3.0d)), ZipUtils.UPPER_UNIXTIME_BOUND), RoundingMode.UNNECESSARY);
        try {
            BigDecimal quotient = divide(divisor, mc);
            int quotientScale = quotient.scale();
            if (preferredScale > quotientScale) {
                return quotient.setScale(preferredScale, 7);
            }
            return quotient;
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Non-terminating decimal expansion; no exact representable decimal result.");
        }
    }

    public BigDecimal divide(BigDecimal divisor, MathContext mc) {
        int mcp = mc.precision;
        if (mcp != 0) {
            long preferredScale = this.scale - divisor.scale;
            if (divisor.signum() == 0) {
                if (signum() == 0) {
                    throw new ArithmeticException("Division undefined");
                }
                throw new ArithmeticException("Division by zero");
            }
            if (signum() == 0) {
                return zeroValueOf(saturateLong(preferredScale));
            }
            int xscale = precision();
            int yscale = divisor.precision();
            return this.intCompact != Long.MIN_VALUE ? divisor.intCompact != Long.MIN_VALUE ? divide(this.intCompact, xscale, divisor.intCompact, yscale, preferredScale, mc) : divide(this.intCompact, xscale, divisor.intVal, yscale, preferredScale, mc) : divisor.intCompact != Long.MIN_VALUE ? divide(this.intVal, xscale, divisor.intCompact, yscale, preferredScale, mc) : divide(this.intVal, xscale, divisor.intVal, yscale, preferredScale, mc);
        }
        return divide(divisor);
    }

    public BigDecimal divideToIntegralValue(BigDecimal divisor) {
        int preferredScale = saturateLong(this.scale - divisor.scale);
        if (compareMagnitude(divisor) < 0) {
            return zeroValueOf(preferredScale);
        }
        if (signum() == 0 && divisor.signum() != 0) {
            return setScale(preferredScale, 7);
        }
        int maxDigits = (int) Math.min(precision() + ((long) Math.ceil((divisor.precision() * 10.0d) / 3.0d)) + Math.abs(scale() - divisor.scale()) + 2, ZipUtils.UPPER_UNIXTIME_BOUND);
        BigDecimal quotient = divide(divisor, new MathContext(maxDigits, RoundingMode.DOWN));
        if (quotient.scale > 0) {
            BigDecimal quotient2 = quotient.setScale(0, RoundingMode.DOWN);
            quotient = stripZerosToMatchScale(quotient2.intVal, quotient2.intCompact, quotient2.scale, preferredScale);
        }
        if (quotient.scale < preferredScale) {
            return quotient.setScale(preferredScale, 7);
        }
        return quotient;
    }

    public BigDecimal divideToIntegralValue(BigDecimal divisor, MathContext mc) {
        int precisionDiff;
        if (mc.precision == 0 || compareMagnitude(divisor) < 0) {
            return divideToIntegralValue(divisor);
        }
        int preferredScale = saturateLong(this.scale - divisor.scale);
        BigDecimal result = divide(divisor, new MathContext(mc.precision, RoundingMode.DOWN));
        if (result.scale() < 0) {
            BigDecimal product = result.multiply(divisor);
            if (subtract(product).compareMagnitude(divisor) >= 0) {
                throw new ArithmeticException("Division impossible");
            }
        } else if (result.scale() > 0) {
            result = result.setScale(0, RoundingMode.DOWN);
        }
        if (preferredScale > result.scale() && (precisionDiff = mc.precision - result.precision()) > 0) {
            return result.setScale(result.scale() + Math.min(precisionDiff, preferredScale - result.scale));
        }
        return stripZerosToMatchScale(result.intVal, result.intCompact, result.scale, preferredScale);
    }

    public BigDecimal remainder(BigDecimal divisor) {
        BigDecimal[] divrem = divideAndRemainder(divisor);
        return divrem[1];
    }

    public BigDecimal remainder(BigDecimal divisor, MathContext mc) {
        BigDecimal[] divrem = divideAndRemainder(divisor, mc);
        return divrem[1];
    }

    public BigDecimal[] divideAndRemainder(BigDecimal divisor) {
        BigDecimal[] result = {divideToIntegralValue(divisor), subtract(result[0].multiply(divisor))};
        return result;
    }

    public BigDecimal[] divideAndRemainder(BigDecimal divisor, MathContext mc) {
        if (mc.precision == 0) {
            return divideAndRemainder(divisor);
        }
        BigDecimal[] result = {divideToIntegralValue(divisor, mc), subtract(result[0].multiply(divisor))};
        return result;
    }

    public BigDecimal sqrt(MathContext mc) {
        int scaleAdjust;
        int targetPrecision;
        BigDecimal result;
        BigDecimal bigDecimal = this;
        MathContext mathContext = mc;
        int signum = signum();
        if (signum == 1) {
            int preferredScale = scale() / 2;
            BigDecimal zeroWithFinalPreferredScale = valueOf(0L, preferredScale);
            BigDecimal stripped = stripTrailingZeros();
            int strippedScale = stripped.scale();
            if (stripped.isPowerOfTen() && strippedScale % 2 == 0) {
                BigDecimal result2 = valueOf(1L, strippedScale / 2);
                if (result2.scale() != preferredScale) {
                    return result2.add(zeroWithFinalPreferredScale, mathContext);
                }
                return result2;
            }
            int scale = (stripped.scale() - stripped.precision()) + 1;
            if (scale % 2 == 0) {
                scaleAdjust = scale;
            } else {
                int scaleAdjust2 = scale - 1;
                scaleAdjust = scaleAdjust2;
            }
            BigDecimal working = stripped.scaleByPowerOfTen(scaleAdjust);
            BigDecimal guess = new BigDecimal(Math.sqrt(working.doubleValue()));
            int guessPrecision = 15;
            int originalPrecision = mc.getPrecision();
            if (originalPrecision == 0) {
                targetPrecision = (stripped.precision() / 2) + 1;
            } else {
                switch (mc.getRoundingMode()) {
                    case HALF_UP:
                    case HALF_DOWN:
                    case HALF_EVEN:
                        int targetPrecision2 = originalPrecision * 2;
                        if (targetPrecision2 >= 0) {
                            targetPrecision = targetPrecision2;
                            break;
                        } else {
                            targetPrecision = 2147483645;
                            break;
                        }
                    default:
                        targetPrecision = originalPrecision;
                        break;
                }
            }
            BigDecimal approx = guess;
            int workingPrecision = working.precision();
            while (true) {
                BigDecimal stripped2 = stripped;
                int tmpPrecision = Math.max(Math.max(guessPrecision, targetPrecision + 2), workingPrecision);
                int strippedScale2 = strippedScale;
                int scale2 = scale;
                MathContext mcTmp = new MathContext(tmpPrecision, RoundingMode.HALF_EVEN);
                approx = ONE_HALF.multiply(approx.add(working.divide(approx, mcTmp), mcTmp));
                guessPrecision *= 2;
                if (guessPrecision < targetPrecision + 2) {
                    bigDecimal = this;
                    mathContext = mc;
                    stripped = stripped2;
                    strippedScale = strippedScale2;
                    scale = scale2;
                } else {
                    RoundingMode targetRm = mc.getRoundingMode();
                    if (targetRm == RoundingMode.UNNECESSARY || originalPrecision == 0) {
                        RoundingMode tmpRm = targetRm == RoundingMode.UNNECESSARY ? RoundingMode.DOWN : targetRm;
                        BigDecimal result3 = approx.scaleByPowerOfTen((-scaleAdjust) / 2).round(new MathContext(targetPrecision, tmpRm));
                        if (bigDecimal.subtract(result3.square()).compareTo(ZERO) != 0) {
                            throw new ArithmeticException("Computed square root not exact.");
                        }
                        result = result3;
                    } else {
                        result = approx.scaleByPowerOfTen((-scaleAdjust) / 2).round(mathContext);
                        switch (targetRm) {
                            case DOWN:
                            case FLOOR:
                                if (result.square().compareTo(bigDecimal) > 0) {
                                    BigDecimal ulp = result.ulp();
                                    if (approx.compareTo(ONE) == 0) {
                                        ulp = ulp.multiply(ONE_TENTH);
                                    }
                                    result = result.subtract(ulp);
                                    break;
                                }
                                break;
                            case UP:
                            case CEILING:
                                if (result.square().compareTo(bigDecimal) < 0) {
                                    result = result.add(result.ulp());
                                    break;
                                }
                                break;
                        }
                    }
                    if (result.scale() != preferredScale) {
                        return result.stripTrailingZeros().add(zeroWithFinalPreferredScale, new MathContext(originalPrecision, RoundingMode.UNNECESSARY));
                    }
                    return result;
                }
            }
        } else {
            switch (signum) {
                case -1:
                    throw new ArithmeticException("Attempted square root of negative BigDecimal");
                case 0:
                    return valueOf(0L, scale() / 2);
                default:
                    throw new AssertionError((Object) "Bad value from signum");
            }
        }
    }

    private BigDecimal square() {
        return multiply(this);
    }

    private boolean isPowerOfTen() {
        return BigInteger.ONE.equals(unscaledValue());
    }

    private boolean squareRootResultAssertions(BigDecimal result, MathContext mc) {
        if (result.signum() == 0) {
            return squareRootZeroResultAssertions(result, mc);
        }
        RoundingMode rm = mc.getRoundingMode();
        BigDecimal ulp = result.ulp();
        BigDecimal neighborUp = result.add(ulp);
        if (result.isPowerOfTen()) {
            ulp = ulp.divide(TEN);
        }
        BigDecimal neighborDown = result.subtract(ulp);
        switch (rm) {
            case HALF_UP:
            case HALF_DOWN:
            case HALF_EVEN:
                BigDecimal err = result.square().subtract(this).abs();
                BigDecimal errUp = neighborUp.square().subtract(this);
                BigDecimal errDown = subtract(neighborDown.square());
                err.compareTo(errUp);
                err.compareTo(errDown);
                return true;
            case DOWN:
            case FLOOR:
                return true;
            case UP:
            case CEILING:
                return true;
            default:
                return true;
        }
    }

    private boolean squareRootZeroResultAssertions(BigDecimal result, MathContext mc) {
        if (compareTo(ZERO) == 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public BigDecimal pow(int n) {
        if (n < 0 || n > 999999999) {
            throw new ArithmeticException("Invalid operation");
        }
        int newScale = checkScale(this.scale * n);
        return new BigDecimal(inflated().pow(n), newScale);
    }

    public BigDecimal pow(int n, MathContext mc) {
        if (mc.precision == 0) {
            return pow(n);
        }
        if (n < -999999999 || n > 999999999) {
            throw new ArithmeticException("Invalid operation");
        }
        if (n == 0) {
            return ONE;
        }
        MathContext workmc = mc;
        int mag = Math.abs(n);
        if (mc.precision > 0) {
            int elength = longDigitLength(mag);
            if (elength > mc.precision) {
                throw new ArithmeticException("Invalid operation");
            }
            workmc = new MathContext(mc.precision + elength + 1, mc.roundingMode);
        }
        BigDecimal acc = ONE;
        boolean seenbit = $assertionsDisabled;
        int i = 1;
        while (true) {
            mag += mag;
            if (mag < 0) {
                seenbit = true;
                acc = acc.multiply(this, workmc);
            }
            if (i == 31) {
                break;
            }
            if (seenbit) {
                acc = acc.multiply(acc, workmc);
            }
            i++;
        }
        if (n < 0) {
            acc = ONE.divide(acc, workmc);
        }
        return doRound(acc, mc);
    }

    public BigDecimal abs() {
        return signum() < 0 ? negate() : this;
    }

    public BigDecimal abs(MathContext mc) {
        return signum() < 0 ? negate(mc) : plus(mc);
    }

    public BigDecimal negate() {
        if (this.intCompact == Long.MIN_VALUE) {
            return new BigDecimal(this.intVal.negate(), Long.MIN_VALUE, this.scale, this.precision);
        }
        return valueOf(-this.intCompact, this.scale, this.precision);
    }

    public BigDecimal negate(MathContext mc) {
        return negate().plus(mc);
    }

    public BigDecimal plus() {
        return this;
    }

    public BigDecimal plus(MathContext mc) {
        if (mc.precision == 0) {
            return this;
        }
        return doRound(this, mc);
    }

    public int signum() {
        if (this.intCompact != Long.MIN_VALUE) {
            return Long.signum(this.intCompact);
        }
        return this.intVal.signum();
    }

    public int scale() {
        return this.scale;
    }

    public int precision() {
        int result = this.precision;
        if (result == 0) {
            long s = this.intCompact;
            if (s != Long.MIN_VALUE) {
                result = longDigitLength(s);
            } else {
                result = bigDigitLength(this.intVal);
            }
            this.precision = result;
        }
        return result;
    }

    public BigInteger unscaledValue() {
        return inflated();
    }

    public BigDecimal round(MathContext mc) {
        return plus(mc);
    }

    public BigDecimal setScale(int newScale, RoundingMode roundingMode) {
        return setScale(newScale, roundingMode.oldMode);
    }

    @Deprecated(since = "9")
    public BigDecimal setScale(int newScale, int roundingMode) {
        if (roundingMode < 0 || roundingMode > 7) {
            throw new IllegalArgumentException("Invalid rounding mode");
        }
        int oldScale = this.scale;
        if (newScale == oldScale) {
            return this;
        }
        if (signum() == 0) {
            return zeroValueOf(newScale);
        }
        if (this.intCompact != Long.MIN_VALUE) {
            long rs = this.intCompact;
            if (newScale > oldScale) {
                int raise = checkScale(newScale - oldScale);
                long rs2 = longMultiplyPowerTen(rs, raise);
                if (rs2 != Long.MIN_VALUE) {
                    return valueOf(rs2, newScale);
                }
                BigInteger rb = bigMultiplyPowerTen(raise);
                return new BigDecimal(rb, Long.MIN_VALUE, newScale, this.precision > 0 ? this.precision + raise : 0);
            }
            int drop = checkScale(oldScale - newScale);
            if (drop < LONG_TEN_POWERS_TABLE.length) {
                return divideAndRound(rs, LONG_TEN_POWERS_TABLE[drop], newScale, roundingMode, newScale);
            }
            return divideAndRound(inflated(), bigTenToThe(drop), newScale, roundingMode, newScale);
        }
        if (newScale > oldScale) {
            int raise2 = checkScale(newScale - oldScale);
            BigInteger rb2 = bigMultiplyPowerTen(this.intVal, raise2);
            return new BigDecimal(rb2, Long.MIN_VALUE, newScale, this.precision > 0 ? this.precision + raise2 : 0);
        }
        int drop2 = checkScale(oldScale - newScale);
        if (drop2 < LONG_TEN_POWERS_TABLE.length) {
            return divideAndRound(this.intVal, LONG_TEN_POWERS_TABLE[drop2], newScale, roundingMode, newScale);
        }
        return divideAndRound(this.intVal, bigTenToThe(drop2), newScale, roundingMode, newScale);
    }

    public BigDecimal setScale(int newScale) {
        return setScale(newScale, 7);
    }

    public BigDecimal movePointLeft(int n) {
        if (n == 0) {
            return this;
        }
        int newScale = checkScale(this.scale + n);
        BigDecimal num = new BigDecimal(this.intVal, this.intCompact, newScale, 0);
        return num.scale < 0 ? num.setScale(0, 7) : num;
    }

    public BigDecimal movePointRight(int n) {
        if (n == 0) {
            return this;
        }
        int newScale = checkScale(this.scale - n);
        BigDecimal num = new BigDecimal(this.intVal, this.intCompact, newScale, 0);
        return num.scale < 0 ? num.setScale(0, 7) : num;
    }

    public BigDecimal scaleByPowerOfTen(int n) {
        return new BigDecimal(this.intVal, this.intCompact, checkScale(this.scale - n), this.precision);
    }

    public BigDecimal stripTrailingZeros() {
        if (this.intCompact == 0 || (this.intVal != null && this.intVal.signum() == 0)) {
            return ZERO;
        }
        if (this.intCompact != Long.MIN_VALUE) {
            return createAndStripZerosToMatchScale(this.intCompact, this.scale, Long.MIN_VALUE);
        }
        return createAndStripZerosToMatchScale(this.intVal, this.scale, Long.MIN_VALUE);
    }

    @Override // java.lang.Comparable
    public int compareTo(BigDecimal val) {
        if (this.scale == val.scale) {
            long xs = this.intCompact;
            long ys = val.intCompact;
            if (xs != Long.MIN_VALUE && ys != Long.MIN_VALUE) {
                if (xs != ys) {
                    return xs > ys ? 1 : -1;
                }
                return 0;
            }
        }
        int xsign = signum();
        int ysign = val.signum();
        if (xsign != ysign) {
            return xsign > ysign ? 1 : -1;
        }
        if (xsign == 0) {
            return 0;
        }
        int cmp = compareMagnitude(val);
        return xsign > 0 ? cmp : -cmp;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (r11 == Long.MIN_VALUE) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0096, code lost:
    
        if (r15 == Long.MIN_VALUE) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int compareMagnitude(java.math.BigDecimal r21) {
        /*
            Method dump skipped, instructions count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.math.BigDecimal.compareMagnitude(java.math.BigDecimal):int");
    }

    public boolean equals(Object x) {
        if (!(x instanceof BigDecimal)) {
            return $assertionsDisabled;
        }
        BigDecimal xDec = (BigDecimal) x;
        if (x == this) {
            return true;
        }
        if (this.scale != xDec.scale) {
            return $assertionsDisabled;
        }
        long s = this.intCompact;
        long xs = xDec.intCompact;
        if (s != Long.MIN_VALUE) {
            if (xs == Long.MIN_VALUE) {
                xs = compactValFor(xDec.intVal);
            }
            if (xs == s) {
                return true;
            }
            return $assertionsDisabled;
        }
        if (xs == Long.MIN_VALUE) {
            return inflated().equals(xDec.inflated());
        }
        if (xs == compactValFor(this.intVal)) {
            return true;
        }
        return $assertionsDisabled;
    }

    public BigDecimal min(BigDecimal val) {
        return compareTo(val) <= 0 ? this : val;
    }

    public BigDecimal max(BigDecimal val) {
        return compareTo(val) >= 0 ? this : val;
    }

    public int hashCode() {
        if (this.intCompact != Long.MIN_VALUE) {
            long val2 = this.intCompact < 0 ? -this.intCompact : this.intCompact;
            int temp = (int) ((((int) (val2 >>> 32)) * 31) + (4294967295L & val2));
            return ((this.intCompact < 0 ? -temp : temp) * 31) + this.scale;
        }
        return (this.intVal.hashCode() * 31) + this.scale;
    }

    public String toString() {
        String sc = this.stringCache;
        if (sc == null) {
            String sc2 = layoutChars(true);
            this.stringCache = sc2;
            return sc2;
        }
        return sc;
    }

    public String toEngineeringString() {
        return layoutChars($assertionsDisabled);
    }

    public String toPlainString() {
        String str;
        StringBuilder buf;
        if (this.scale == 0) {
            if (this.intCompact != Long.MIN_VALUE) {
                return Long.toString(this.intCompact);
            }
            return this.intVal.toString();
        }
        if (this.scale < 0) {
            if (signum() == 0) {
                return "0";
            }
            int trailingZeros = checkScaleNonZero(-this.scale);
            if (this.intCompact != Long.MIN_VALUE) {
                buf = new StringBuilder(trailingZeros + 20);
                buf.append(this.intCompact);
            } else {
                String str2 = this.intVal.toString();
                StringBuilder buf2 = new StringBuilder(str2.length() + trailingZeros);
                buf2.append(str2);
                buf = buf2;
            }
            for (int i = 0; i < trailingZeros; i++) {
                buf.append('0');
            }
            return buf.toString();
        }
        if (this.intCompact != Long.MIN_VALUE) {
            str = Long.toString(Math.abs(this.intCompact));
        } else {
            str = this.intVal.abs().toString();
        }
        return getValueString(signum(), str, this.scale);
    }

    private String getValueString(int signum, String intString, int scale) {
        StringBuilder buf;
        int insertionPoint = intString.length() - scale;
        if (insertionPoint == 0) {
            return (signum >= 0 ? "0." : "-0.") + intString;
        }
        if (insertionPoint > 0) {
            buf = new StringBuilder(intString);
            buf.insert(insertionPoint, '.');
            if (signum < 0) {
                buf.insert(0, '-');
            }
        } else {
            StringBuilder buf2 = new StringBuilder((3 - insertionPoint) + intString.length());
            buf2.append(signum >= 0 ? "0." : "-0.");
            for (int i = 0; i < (-insertionPoint); i++) {
                buf2.append('0');
            }
            buf2.append(intString);
            buf = buf2;
        }
        return buf.toString();
    }

    public BigInteger toBigInteger() {
        return setScale(0, 1).inflated();
    }

    public BigInteger toBigIntegerExact() {
        return setScale(0, 7).inflated();
    }

    @Override // java.lang.Number
    public long longValue() {
        if (this.intCompact != Long.MIN_VALUE && this.scale == 0) {
            return this.intCompact;
        }
        if (signum() == 0 || fractionOnly() || this.scale <= -64) {
            return 0L;
        }
        return toBigInteger().longValue();
    }

    private boolean fractionOnly() {
        if (precision() - this.scale <= 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public long longValueExact() {
        if (this.intCompact != Long.MIN_VALUE && this.scale == 0) {
            return this.intCompact;
        }
        if (signum() == 0) {
            return 0L;
        }
        if (fractionOnly()) {
            throw new ArithmeticException("Rounding necessary");
        }
        if (precision() - this.scale > 19) {
            throw new ArithmeticException("Overflow");
        }
        BigDecimal num = setScale(0, 7);
        if (num.precision() >= 19) {
            LongOverflow.check(num);
        }
        return num.inflated().longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class LongOverflow {
        private static final BigInteger LONGMIN = BigInteger.valueOf(Long.MIN_VALUE);
        private static final BigInteger LONGMAX = BigInteger.valueOf(Long.MAX_VALUE);

        private LongOverflow() {
        }

        public static void check(BigDecimal num) {
            BigInteger intVal = num.inflated();
            if (intVal.compareTo(LONGMIN) < 0 || intVal.compareTo(LONGMAX) > 0) {
                throw new ArithmeticException("Overflow");
            }
        }
    }

    @Override // java.lang.Number
    public int intValue() {
        if (this.intCompact != Long.MIN_VALUE && this.scale == 0) {
            return (int) this.intCompact;
        }
        return (int) longValue();
    }

    public int intValueExact() {
        long num = longValueExact();
        if (((int) num) != num) {
            throw new ArithmeticException("Overflow");
        }
        return (int) num;
    }

    public short shortValueExact() {
        long num = longValueExact();
        if (((short) num) != num) {
            throw new ArithmeticException("Overflow");
        }
        return (short) num;
    }

    public byte byteValueExact() {
        long num = longValueExact();
        if (((byte) num) != num) {
            throw new ArithmeticException("Overflow");
        }
        return (byte) num;
    }

    @Override // java.lang.Number
    public float floatValue() {
        if (this.intCompact != Long.MIN_VALUE) {
            if (this.scale == 0) {
                return (float) this.intCompact;
            }
            if (Math.abs(this.intCompact) < 4194304) {
                if (this.scale > 0 && this.scale < FLOAT_10_POW.length) {
                    return ((float) this.intCompact) / FLOAT_10_POW[this.scale];
                }
                if (this.scale < 0 && this.scale > (-FLOAT_10_POW.length)) {
                    return ((float) this.intCompact) * FLOAT_10_POW[-this.scale];
                }
            }
        }
        return Float.parseFloat(toString());
    }

    @Override // java.lang.Number
    public double doubleValue() {
        if (this.intCompact != Long.MIN_VALUE) {
            if (this.scale == 0) {
                return this.intCompact;
            }
            if (Math.abs(this.intCompact) < 4503599627370496L) {
                if (this.scale > 0 && this.scale < DOUBLE_10_POW.length) {
                    return this.intCompact / DOUBLE_10_POW[this.scale];
                }
                if (this.scale < 0 && this.scale > (-DOUBLE_10_POW.length)) {
                    return this.intCompact * DOUBLE_10_POW[-this.scale];
                }
            }
        }
        return Double.parseDouble(toString());
    }

    public BigDecimal ulp() {
        return valueOf(1L, scale(), 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class StringBuilderHelper {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final char[] DIGIT_TENS = {'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
        static final char[] DIGIT_ONES = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
        final StringBuilder sb = new StringBuilder();
        final char[] cmpCharArray = new char[19];

        StringBuilderHelper() {
        }

        StringBuilder getStringBuilder() {
            this.sb.setLength(0);
            return this.sb;
        }

        char[] getCompactCharArray() {
            return this.cmpCharArray;
        }

        int putIntCompact(long intCompact) {
            int charPos = this.cmpCharArray.length;
            while (intCompact > ZipUtils.UPPER_UNIXTIME_BOUND) {
                long q = intCompact / 100;
                int r = (int) (intCompact - (100 * q));
                intCompact = q;
                int charPos2 = charPos - 1;
                this.cmpCharArray[charPos2] = DIGIT_ONES[r];
                charPos = charPos2 - 1;
                this.cmpCharArray[charPos] = DIGIT_TENS[r];
            }
            int i2 = (int) intCompact;
            while (i2 >= 100) {
                int q2 = i2 / 100;
                int r2 = i2 - (q2 * 100);
                i2 = q2;
                int charPos3 = charPos - 1;
                this.cmpCharArray[charPos3] = DIGIT_ONES[r2];
                charPos = charPos3 - 1;
                this.cmpCharArray[charPos] = DIGIT_TENS[r2];
            }
            int charPos4 = charPos - 1;
            this.cmpCharArray[charPos4] = DIGIT_ONES[i2];
            if (i2 >= 10) {
                int charPos5 = charPos4 - 1;
                this.cmpCharArray[charPos5] = DIGIT_TENS[i2];
                return charPos5;
            }
            return charPos4;
        }
    }

    private String layoutChars(boolean sci) {
        int offset;
        char[] coeff;
        if (this.scale == 0) {
            if (this.intCompact != Long.MIN_VALUE) {
                return Long.toString(this.intCompact);
            }
            return this.intVal.toString();
        }
        if (this.scale == 2 && this.intCompact >= 0 && this.intCompact < ZipUtils.UPPER_UNIXTIME_BOUND) {
            int lowInt = ((int) this.intCompact) % 100;
            int highInt = ((int) this.intCompact) / 100;
            return Integer.toString(highInt) + '.' + StringBuilderHelper.DIGIT_TENS[lowInt] + StringBuilderHelper.DIGIT_ONES[lowInt];
        }
        StringBuilderHelper sbHelper = threadLocalStringBuilderHelper.get();
        if (this.intCompact != Long.MIN_VALUE) {
            offset = sbHelper.putIntCompact(Math.abs(this.intCompact));
            coeff = sbHelper.getCompactCharArray();
        } else {
            offset = 0;
            coeff = this.intVal.abs().toString().toCharArray();
        }
        StringBuilder buf = sbHelper.getStringBuilder();
        if (signum() < 0) {
            buf.append('-');
        }
        int coeffLen = coeff.length - offset;
        long adjusted = (-this.scale) + (coeffLen - 1);
        if (this.scale < 0 || adjusted < -6) {
            if (sci) {
                buf.append(coeff[offset]);
                if (coeffLen > 1) {
                    buf.append('.');
                    buf.append(coeff, offset + 1, coeffLen - 1);
                }
            } else {
                int sig = (int) (adjusted % 3);
                if (sig < 0) {
                    sig += 3;
                }
                adjusted -= sig;
                int sig2 = sig + 1;
                if (signum() == 0) {
                    switch (sig2) {
                        case 1:
                            buf.append('0');
                            break;
                        case 2:
                            buf.append("0.00");
                            adjusted += 3;
                            break;
                        case 3:
                            buf.append("0.0");
                            adjusted += 3;
                            break;
                        default:
                            throw new AssertionError((Object) ("Unexpected sig value " + sig2));
                    }
                } else if (sig2 >= coeffLen) {
                    buf.append(coeff, offset, coeffLen);
                    for (int i = sig2 - coeffLen; i > 0; i--) {
                        buf.append('0');
                    }
                } else {
                    buf.append(coeff, offset, sig2);
                    buf.append('.');
                    buf.append(coeff, offset + sig2, coeffLen - sig2);
                }
            }
            if (adjusted != 0) {
                buf.append('E');
                if (adjusted > 0) {
                    buf.append('+');
                }
                buf.append(adjusted);
            }
        } else {
            int pad = this.scale - coeffLen;
            if (pad >= 0) {
                buf.append('0');
                buf.append('.');
                while (pad > 0) {
                    buf.append('0');
                    pad--;
                }
                buf.append(coeff, offset, coeffLen);
            } else {
                buf.append(coeff, offset, -pad);
                buf.append('.');
                buf.append(coeff, (-pad) + offset, this.scale);
            }
        }
        return buf.toString();
    }

    private static BigInteger bigTenToThe(int n) {
        if (n < 0) {
            return BigInteger.ZERO;
        }
        if (n < BIG_TEN_POWERS_TABLE_MAX) {
            BigInteger[] pows = BIG_TEN_POWERS_TABLE;
            if (n < pows.length) {
                return pows[n];
            }
            return expandBigIntegerTenPowers(n);
        }
        return BigInteger.TEN.pow(n);
    }

    private static BigInteger expandBigIntegerTenPowers(int n) {
        BigInteger bigInteger;
        synchronized (BigDecimal.class) {
            BigInteger[] pows = BIG_TEN_POWERS_TABLE;
            int curLen = pows.length;
            if (curLen <= n) {
                int newLen = curLen << 1;
                while (newLen <= n) {
                    newLen <<= 1;
                }
                pows = (BigInteger[]) Arrays.copyOf(pows, newLen);
                for (int i = curLen; i < newLen; i++) {
                    pows[i] = pows[i - 1].multiply(BigInteger.TEN);
                }
                BIG_TEN_POWERS_TABLE = pows;
            }
            bigInteger = pows[n];
        }
        return bigInteger;
    }

    private static long longMultiplyPowerTen(long val, int n) {
        if (val == 0 || n <= 0) {
            return val;
        }
        long[] tab = LONG_TEN_POWERS_TABLE;
        long[] bounds = THRESHOLDS_TABLE;
        if (n < tab.length && n < bounds.length) {
            long tenpower = tab[n];
            if (val == 1) {
                return tenpower;
            }
            if (Math.abs(val) <= bounds[n]) {
                return val * tenpower;
            }
            return Long.MIN_VALUE;
        }
        return Long.MIN_VALUE;
    }

    private BigInteger bigMultiplyPowerTen(int n) {
        if (n <= 0) {
            return inflated();
        }
        if (this.intCompact != Long.MIN_VALUE) {
            return bigTenToThe(n).multiply(this.intCompact);
        }
        return this.intVal.multiply(bigTenToThe(n));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BigInteger inflated() {
        if (this.intVal == null) {
            return BigInteger.valueOf(this.intCompact);
        }
        return this.intVal;
    }

    private static void matchScale(BigDecimal[] val) {
        if (val[0].scale < val[1].scale) {
            val[0] = val[0].setScale(val[1].scale, 7);
        } else if (val[1].scale < val[0].scale) {
            val[1] = val[1].setScale(val[0].scale, 7);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static class UnsafeHolder {
        private static final long intCompactOffset;
        private static final long intValOffset;
        private static final long scaleOffset;
        private static final Unsafe unsafe;

        private UnsafeHolder() {
        }

        static {
            try {
                unsafe = Unsafe.getUnsafe();
                intCompactOffset = unsafe.objectFieldOffset(BigDecimal.class.getDeclaredField("intCompact"));
                intValOffset = unsafe.objectFieldOffset(BigDecimal.class.getDeclaredField("intVal"));
                scaleOffset = unsafe.objectFieldOffset(BigDecimal.class.getDeclaredField("scale"));
            } catch (Exception ex) {
                throw new ExceptionInInitializerError(ex);
            }
        }

        static void setIntValAndScale(BigDecimal bd, BigInteger intVal, int scale) {
            unsafe.putObjectVolatile(bd, intValOffset, intVal);
            unsafe.putIntVolatile(bd, scaleOffset, scale);
            unsafe.putLongVolatile(bd, intCompactOffset, BigDecimal.compactValFor(intVal));
        }

        static void setIntValVolatile(BigDecimal bd, BigInteger val) {
            unsafe.putObjectVolatile(bd, intValOffset, val);
        }
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = s.readFields();
        BigInteger serialIntVal = (BigInteger) fields.get("intVal", (Object) null);
        if (serialIntVal == null) {
            throw new StreamCorruptedException("Null or missing intVal in BigDecimal stream");
        }
        BigInteger serialIntVal2 = toStrictBigInteger(serialIntVal);
        int serialScale = fields.get("scale", 0);
        UnsafeHolder.setIntValAndScale(this, serialIntVal2, serialScale);
    }

    private void readObjectNoData() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialized BigDecimal objects need data");
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        if (this.intVal == null) {
            UnsafeHolder.setIntValVolatile(this, BigInteger.valueOf(this.intCompact));
        }
        s.defaultWriteObject();
    }

    static int longDigitLength(long x) {
        if (x < 0) {
            x = -x;
        }
        if (x < 10) {
            return 1;
        }
        int r = (((64 - Long.numberOfLeadingZeros(x)) + 1) * 1233) >>> 12;
        long[] tab = LONG_TEN_POWERS_TABLE;
        return (r >= tab.length || x < tab[r]) ? r : r + 1;
    }

    private static int bigDigitLength(BigInteger b) {
        if (b.signum == 0) {
            return 1;
        }
        int r = (int) (((b.bitLength() + 1) * 646456993) >>> 31);
        return b.compareMagnitude(bigTenToThe(r)) < 0 ? r : r + 1;
    }

    private int checkScale(long val) {
        BigInteger b;
        int asInt = (int) val;
        if (asInt != val) {
            asInt = val > ZipUtils.UPPER_UNIXTIME_BOUND ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            if (this.intCompact != 0 && ((b = this.intVal) == null || b.signum() != 0)) {
                throw new ArithmeticException(asInt > 0 ? "Underflow" : "Overflow");
            }
        }
        return asInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long compactValFor(BigInteger b) {
        int[] m = b.mag;
        int len = m.length;
        if (len == 0) {
            return 0L;
        }
        int d = m[0];
        if (len <= 2) {
            if (len == 2 && d < 0) {
                return Long.MIN_VALUE;
            }
            long u = len == 2 ? (m[1] & 4294967295L) + (d << 32) : d & 4294967295L;
            return b.signum < 0 ? -u : u;
        }
        return Long.MIN_VALUE;
    }

    private static int longCompareMagnitude(long x, long y) {
        if (x < 0) {
            x = -x;
        }
        if (y < 0) {
            y = -y;
        }
        if (x < y) {
            return -1;
        }
        return x == y ? 0 : 1;
    }

    private static int saturateLong(long s) {
        int i = (int) s;
        return s == ((long) i) ? i : s < 0 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
    }

    private static void print(String name, BigDecimal bd) {
        System.err.format("%s:\tintCompact %d\tintVal %d\tscale %d\tprecision %d%n", name, Long.valueOf(bd.intCompact), bd.intVal, Integer.valueOf(bd.scale), Integer.valueOf(bd.precision));
    }

    private BigDecimal audit() {
        if (this.intCompact == Long.MIN_VALUE) {
            if (this.intVal == null) {
                print("audit", this);
                throw new AssertionError((Object) "null intVal");
            }
            if (this.precision > 0 && this.precision != bigDigitLength(this.intVal)) {
                print("audit", this);
                throw new AssertionError((Object) "precision mismatch");
            }
        } else {
            if (this.intVal != null) {
                long val = this.intVal.longValue();
                if (val != this.intCompact) {
                    print("audit", this);
                    throw new AssertionError((Object) ("Inconsistent state, intCompact=" + this.intCompact + "\t intVal=" + val));
                }
            }
            if (this.precision > 0 && this.precision != longDigitLength(this.intCompact)) {
                print("audit", this);
                throw new AssertionError((Object) "precision mismatch");
            }
        }
        return this;
    }

    private static int checkScaleNonZero(long val) {
        int asInt = (int) val;
        if (asInt != val) {
            throw new ArithmeticException(asInt > 0 ? "Underflow" : "Overflow");
        }
        return asInt;
    }

    private static int checkScale(long intCompact, long val) {
        int asInt = (int) val;
        if (asInt != val) {
            asInt = val > ZipUtils.UPPER_UNIXTIME_BOUND ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            if (intCompact != 0) {
                throw new ArithmeticException(asInt > 0 ? "Underflow" : "Overflow");
            }
        }
        return asInt;
    }

    private static int checkScale(BigInteger intVal, long val) {
        int asInt = (int) val;
        if (asInt != val) {
            asInt = val > ZipUtils.UPPER_UNIXTIME_BOUND ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            if (intVal.signum() != 0) {
                throw new ArithmeticException(asInt > 0 ? "Underflow" : "Overflow");
            }
        }
        return asInt;
    }

    private static BigDecimal doRound(BigDecimal val, MathContext mc) {
        int mcp = mc.precision;
        boolean wasDivided = $assertionsDisabled;
        if (mcp <= 0) {
            return val;
        }
        BigInteger intVal = val.intVal;
        long compactVal = val.intCompact;
        int scale = val.scale;
        int prec = val.precision();
        int mode = mc.roundingMode.oldMode;
        if (compactVal == Long.MIN_VALUE) {
            int drop = prec - mcp;
            while (true) {
                if (drop <= 0) {
                    break;
                }
                scale = checkScaleNonZero(scale - drop);
                intVal = divideAndRoundByTenPow(intVal, drop, mode);
                wasDivided = true;
                compactVal = compactValFor(intVal);
                if (compactVal != Long.MIN_VALUE) {
                    prec = longDigitLength(compactVal);
                    break;
                }
                prec = bigDigitLength(intVal);
                drop = prec - mcp;
            }
        }
        if (compactVal != Long.MIN_VALUE) {
            int drop2 = prec - mcp;
            while (drop2 > 0) {
                scale = checkScaleNonZero(scale - drop2);
                compactVal = divideAndRound(compactVal, LONG_TEN_POWERS_TABLE[drop2], mc.roundingMode.oldMode);
                wasDivided = true;
                prec = longDigitLength(compactVal);
                drop2 = prec - mcp;
                intVal = null;
            }
        }
        return wasDivided ? new BigDecimal(intVal, compactVal, scale, prec) : val;
    }

    private static BigDecimal doRound(long compactVal, int scale, MathContext mc) {
        int mcp = mc.precision;
        if (mcp > 0 && mcp < 19) {
            int prec = longDigitLength(compactVal);
            int drop = prec - mcp;
            while (drop > 0) {
                scale = checkScaleNonZero(scale - drop);
                compactVal = divideAndRound(compactVal, LONG_TEN_POWERS_TABLE[drop], mc.roundingMode.oldMode);
                prec = longDigitLength(compactVal);
                drop = prec - mcp;
            }
            return valueOf(compactVal, scale, prec);
        }
        return valueOf(compactVal, scale);
    }

    private static BigDecimal doRound(BigInteger intVal, int scale, MathContext mc) {
        int mcp = mc.precision;
        int prec = 0;
        if (mcp > 0) {
            long compactVal = compactValFor(intVal);
            int mode = mc.roundingMode.oldMode;
            if (compactVal == Long.MIN_VALUE) {
                prec = bigDigitLength(intVal);
                int drop = prec - mcp;
                while (drop > 0) {
                    scale = checkScaleNonZero(scale - drop);
                    intVal = divideAndRoundByTenPow(intVal, drop, mode);
                    compactVal = compactValFor(intVal);
                    if (compactVal != Long.MIN_VALUE) {
                        break;
                    }
                    prec = bigDigitLength(intVal);
                    drop = prec - mcp;
                }
            }
            if (compactVal != Long.MIN_VALUE) {
                int prec2 = longDigitLength(compactVal);
                int drop2 = prec2 - mcp;
                while (drop2 > 0) {
                    scale = checkScaleNonZero(scale - drop2);
                    compactVal = divideAndRound(compactVal, LONG_TEN_POWERS_TABLE[drop2], mc.roundingMode.oldMode);
                    prec2 = longDigitLength(compactVal);
                    drop2 = prec2 - mcp;
                }
                return valueOf(compactVal, scale, prec2);
            }
        }
        return new BigDecimal(intVal, Long.MIN_VALUE, scale, prec);
    }

    private static BigInteger divideAndRoundByTenPow(BigInteger intVal, int tenPow, int roundingMode) {
        if (tenPow < LONG_TEN_POWERS_TABLE.length) {
            return divideAndRound(intVal, LONG_TEN_POWERS_TABLE[tenPow], roundingMode);
        }
        return divideAndRound(intVal, bigTenToThe(tenPow), roundingMode);
    }

    private static BigDecimal divideAndRound(long ldividend, long ldivisor, int scale, int roundingMode, int preferredScale) {
        long q = ldividend / ldivisor;
        if (roundingMode == 1 && scale == preferredScale) {
            return valueOf(q, scale);
        }
        long r = ldividend % ldivisor;
        boolean z = $assertionsDisabled;
        boolean z2 = ldividend < 0;
        if (ldivisor < 0) {
            z = true;
        }
        int qsign = z2 != z ? -1 : 1;
        if (r != 0) {
            boolean increment = needIncrement(ldivisor, roundingMode, qsign, q, r);
            return valueOf(increment ? qsign + q : q, scale);
        }
        if (preferredScale != scale) {
            return createAndStripZerosToMatchScale(q, scale, preferredScale);
        }
        return valueOf(q, scale);
    }

    private static long divideAndRound(long ldividend, long ldivisor, int roundingMode) {
        long q = ldividend / ldivisor;
        if (roundingMode == 1) {
            return q;
        }
        long r = ldividend % ldivisor;
        boolean z = $assertionsDisabled;
        boolean z2 = ldividend < 0;
        if (ldivisor < 0) {
            z = true;
        }
        int qsign = z2 != z ? -1 : 1;
        if (r != 0) {
            boolean increment = needIncrement(ldivisor, roundingMode, qsign, q, r);
            return increment ? qsign + q : q;
        }
        return q;
    }

    private static boolean commonNeedIncrement(int roundingMode, int qsign, int cmpFracHalf, boolean oddQuot) {
        switch (roundingMode) {
            case 0:
                return true;
            case 1:
                return $assertionsDisabled;
            case 2:
                if (qsign > 0) {
                    return true;
                }
                return $assertionsDisabled;
            case 3:
                if (qsign < 0) {
                    return true;
                }
                return $assertionsDisabled;
            case 4:
            case 5:
            case 6:
            default:
                if (cmpFracHalf < 0) {
                    return $assertionsDisabled;
                }
                if (cmpFracHalf > 0) {
                    return true;
                }
                switch (roundingMode) {
                    case 4:
                        return true;
                    case 5:
                        return $assertionsDisabled;
                    case 6:
                        return oddQuot;
                    default:
                        throw new AssertionError((Object) ("Unexpected rounding mode" + roundingMode));
                }
            case 7:
                throw new ArithmeticException("Rounding necessary");
        }
    }

    private static boolean needIncrement(long ldivisor, int roundingMode, int qsign, long q, long r) {
        int cmpFracHalf;
        if (r <= HALF_LONG_MIN_VALUE || r > HALF_LONG_MAX_VALUE) {
            cmpFracHalf = 1;
        } else {
            cmpFracHalf = longCompareMagnitude(2 * r, ldivisor);
        }
        return commonNeedIncrement(roundingMode, qsign, cmpFracHalf, (1 & q) != 0 ? true : $assertionsDisabled);
    }

    private static BigInteger divideAndRound(BigInteger bdividend, long ldivisor, int roundingMode) {
        MutableBigInteger mdividend = new MutableBigInteger(bdividend.mag);
        MutableBigInteger mq = new MutableBigInteger();
        long r = mdividend.divide(ldivisor, mq);
        boolean isRemainderZero = r == 0 ? true : $assertionsDisabled;
        int qsign = ldivisor < 0 ? -bdividend.signum : bdividend.signum;
        if (!isRemainderZero && needIncrement(ldivisor, roundingMode, qsign, mq, r)) {
            mq.add(MutableBigInteger.ONE);
        }
        return mq.toBigInteger(qsign);
    }

    private static BigDecimal divideAndRound(BigInteger bdividend, long ldivisor, int scale, int roundingMode, int preferredScale) {
        MutableBigInteger mdividend = new MutableBigInteger(bdividend.mag);
        MutableBigInteger mq = new MutableBigInteger();
        long r = mdividend.divide(ldivisor, mq);
        boolean isRemainderZero = r == 0 ? true : $assertionsDisabled;
        int qsign = ldivisor < 0 ? -bdividend.signum : bdividend.signum;
        if (!isRemainderZero) {
            if (needIncrement(ldivisor, roundingMode, qsign, mq, r)) {
                mq.add(MutableBigInteger.ONE);
            }
            return mq.toBigDecimal(qsign, scale);
        }
        if (preferredScale != scale) {
            long compactVal = mq.toCompactValue(qsign);
            if (compactVal != Long.MIN_VALUE) {
                return createAndStripZerosToMatchScale(compactVal, scale, preferredScale);
            }
            BigInteger intVal = mq.toBigInteger(qsign);
            return createAndStripZerosToMatchScale(intVal, scale, preferredScale);
        }
        return mq.toBigDecimal(qsign, scale);
    }

    private static boolean needIncrement(long ldivisor, int roundingMode, int qsign, MutableBigInteger mq, long r) {
        int cmpFracHalf;
        if (r <= HALF_LONG_MIN_VALUE || r > HALF_LONG_MAX_VALUE) {
            cmpFracHalf = 1;
        } else {
            cmpFracHalf = longCompareMagnitude(2 * r, ldivisor);
        }
        return commonNeedIncrement(roundingMode, qsign, cmpFracHalf, mq.isOdd());
    }

    private static BigInteger divideAndRound(BigInteger bdividend, BigInteger bdivisor, int roundingMode) {
        MutableBigInteger mdividend = new MutableBigInteger(bdividend.mag);
        MutableBigInteger mq = new MutableBigInteger();
        MutableBigInteger mdivisor = new MutableBigInteger(bdivisor.mag);
        MutableBigInteger mr = mdividend.divide(mdivisor, mq);
        boolean isRemainderZero = mr.isZero();
        int qsign = bdividend.signum != bdivisor.signum ? -1 : 1;
        if (!isRemainderZero && needIncrement(mdivisor, roundingMode, qsign, mq, mr)) {
            mq.add(MutableBigInteger.ONE);
        }
        return mq.toBigInteger(qsign);
    }

    private static BigDecimal divideAndRound(BigInteger bdividend, BigInteger bdivisor, int scale, int roundingMode, int preferredScale) {
        MutableBigInteger mdividend = new MutableBigInteger(bdividend.mag);
        MutableBigInteger mq = new MutableBigInteger();
        MutableBigInteger mdivisor = new MutableBigInteger(bdivisor.mag);
        MutableBigInteger mr = mdividend.divide(mdivisor, mq);
        boolean isRemainderZero = mr.isZero();
        int qsign = bdividend.signum != bdivisor.signum ? -1 : 1;
        if (!isRemainderZero) {
            if (needIncrement(mdivisor, roundingMode, qsign, mq, mr)) {
                mq.add(MutableBigInteger.ONE);
            }
            return mq.toBigDecimal(qsign, scale);
        }
        if (preferredScale != scale) {
            long compactVal = mq.toCompactValue(qsign);
            if (compactVal != Long.MIN_VALUE) {
                return createAndStripZerosToMatchScale(compactVal, scale, preferredScale);
            }
            BigInteger intVal = mq.toBigInteger(qsign);
            return createAndStripZerosToMatchScale(intVal, scale, preferredScale);
        }
        return mq.toBigDecimal(qsign, scale);
    }

    private static boolean needIncrement(MutableBigInteger mdivisor, int roundingMode, int qsign, MutableBigInteger mq, MutableBigInteger mr) {
        int cmpFracHalf = mr.compareHalf(mdivisor);
        return commonNeedIncrement(roundingMode, qsign, cmpFracHalf, mq.isOdd());
    }

    private static BigDecimal createAndStripZerosToMatchScale(BigInteger intVal, int scale, long preferredScale) {
        while (intVal.compareMagnitude(BigInteger.TEN) >= 0 && scale > preferredScale && !intVal.testBit(0)) {
            BigInteger[] qr = intVal.divideAndRemainder(BigInteger.TEN);
            if (qr[1].signum() != 0) {
                break;
            }
            intVal = qr[0];
            scale = checkScale(intVal, scale - 1);
        }
        return valueOf(intVal, scale, 0);
    }

    private static BigDecimal createAndStripZerosToMatchScale(long compactVal, int scale, long preferredScale) {
        while (Math.abs(compactVal) >= 10 && scale > preferredScale && (compactVal & 1) == 0) {
            long r = compactVal % 10;
            if (r != 0) {
                break;
            }
            compactVal /= 10;
            scale = checkScale(compactVal, scale - 1);
        }
        return valueOf(compactVal, scale);
    }

    private static BigDecimal stripZerosToMatchScale(BigInteger intVal, long intCompact, int scale, int preferredScale) {
        if (intCompact != Long.MIN_VALUE) {
            return createAndStripZerosToMatchScale(intCompact, scale, preferredScale);
        }
        return createAndStripZerosToMatchScale(intVal == null ? INFLATED_BIGINT : intVal, scale, preferredScale);
    }

    private static long add(long xs, long ys) {
        long sum = xs + ys;
        if (((sum ^ xs) & (sum ^ ys)) >= 0) {
            return sum;
        }
        return Long.MIN_VALUE;
    }

    private static BigDecimal add(long xs, long ys, int scale) {
        long sum = add(xs, ys);
        if (sum != Long.MIN_VALUE) {
            return valueOf(sum, scale);
        }
        return new BigDecimal(BigInteger.valueOf(xs).add(ys), scale);
    }

    private static BigDecimal add(long xs, int scale1, long ys, int scale2) {
        long sdiff = scale1 - scale2;
        if (sdiff == 0) {
            return add(xs, ys, scale1);
        }
        if (sdiff < 0) {
            int raise = checkScale(xs, -sdiff);
            long scaledX = longMultiplyPowerTen(xs, raise);
            if (scaledX != Long.MIN_VALUE) {
                return add(scaledX, ys, scale2);
            }
            BigInteger bigsum = bigMultiplyPowerTen(xs, raise).add(ys);
            return (xs ^ ys) >= 0 ? new BigDecimal(bigsum, Long.MIN_VALUE, scale2, 0) : valueOf(bigsum, scale2, 0);
        }
        int raise2 = checkScale(ys, sdiff);
        long scaledY = longMultiplyPowerTen(ys, raise2);
        if (scaledY == Long.MIN_VALUE) {
            BigInteger bigsum2 = bigMultiplyPowerTen(ys, raise2).add(xs);
            return (xs ^ ys) >= 0 ? new BigDecimal(bigsum2, Long.MIN_VALUE, scale1, 0) : valueOf(bigsum2, scale1, 0);
        }
        return add(xs, scaledY, scale1);
    }

    private static BigDecimal add(long xs, int scale1, BigInteger snd, int scale2) {
        BigInteger sum;
        BigInteger sum2;
        int rscale = scale1;
        long sdiff = rscale - scale2;
        boolean sameSigns = Long.signum(xs) == snd.signum;
        if (sdiff < 0) {
            int raise = checkScale(xs, -sdiff);
            rscale = scale2;
            long scaledX = longMultiplyPowerTen(xs, raise);
            if (scaledX == Long.MIN_VALUE) {
                sum2 = snd.add(bigMultiplyPowerTen(xs, raise));
            } else {
                sum2 = snd.add(scaledX);
            }
            sum = sum2;
        } else {
            sum = bigMultiplyPowerTen(snd, checkScale(snd, sdiff)).add(xs);
        }
        if (sameSigns) {
            return new BigDecimal(sum, Long.MIN_VALUE, rscale, 0);
        }
        return valueOf(sum, rscale, 0);
    }

    private static BigDecimal add(BigInteger fst, int scale1, BigInteger snd, int scale2) {
        int rscale = scale1;
        long sdiff = rscale - scale2;
        if (sdiff != 0) {
            if (sdiff < 0) {
                int raise = checkScale(fst, -sdiff);
                rscale = scale2;
                fst = bigMultiplyPowerTen(fst, raise);
            } else {
                int raise2 = checkScale(snd, sdiff);
                snd = bigMultiplyPowerTen(snd, raise2);
            }
        }
        BigInteger sum = fst.add(snd);
        if (fst.signum == snd.signum) {
            return new BigDecimal(sum, Long.MIN_VALUE, rscale, 0);
        }
        return valueOf(sum, rscale, 0);
    }

    private static BigInteger bigMultiplyPowerTen(long value, int n) {
        if (n <= 0) {
            return BigInteger.valueOf(value);
        }
        return bigTenToThe(n).multiply(value);
    }

    private static BigInteger bigMultiplyPowerTen(BigInteger value, int n) {
        if (n <= 0) {
            return value;
        }
        if (n < LONG_TEN_POWERS_TABLE.length) {
            return value.multiply(LONG_TEN_POWERS_TABLE[n]);
        }
        return value.multiply(bigTenToThe(n));
    }

    private static BigDecimal divideSmallFastPath(long xs, int xscale, long ys, int yscale, long preferredScale, MathContext mc) {
        long longMultiplyPowerTen;
        MathContext mathContext;
        BigDecimal quotient;
        MathContext mathContext2;
        int mcp;
        int roundingMode;
        BigDecimal quotient2;
        int yscale2;
        int mcp2;
        int roundingMode2;
        int scl;
        long scaledX;
        BigDecimal quotient3;
        int mcp3 = mc.precision;
        int roundingMode3 = mc.roundingMode.oldMode;
        int xraise = yscale - xscale;
        if (xraise == 0) {
            longMultiplyPowerTen = xs;
        } else {
            longMultiplyPowerTen = longMultiplyPowerTen(xs, xraise);
        }
        long scaledX2 = longMultiplyPowerTen;
        int cmp = longCompareMagnitude(scaledX2, ys);
        if (cmp > 0) {
            int yscale3 = yscale - 1;
            int scl2 = checkScaleNonZero(((preferredScale + yscale3) - xscale) + mcp3);
            if (checkScaleNonZero((mcp3 + yscale3) - xscale) > 0) {
                long scaledXs = longMultiplyPowerTen(xs, checkScaleNonZero((mcp3 + yscale3) - xscale));
                if (scaledXs == Long.MIN_VALUE) {
                    if (mcp3 - 1 < 0 || mcp3 - 1 >= LONG_TEN_POWERS_TABLE.length) {
                        scl = scl2;
                        scaledX = scaledX2;
                        quotient3 = null;
                    } else {
                        scl = scl2;
                        scaledX = scaledX2;
                        BigDecimal quotient4 = multiplyDivideAndRound(LONG_TEN_POWERS_TABLE[mcp3 - 1], scaledX2, ys, scl, roundingMode3, checkScaleNonZero(preferredScale));
                        quotient3 = quotient4;
                    }
                    if (quotient3 == null) {
                        BigInteger rb = bigMultiplyPowerTen(scaledX, mcp3 - 1);
                        mcp2 = mcp3;
                        roundingMode2 = roundingMode3;
                        yscale2 = yscale3;
                        quotient = divideAndRound(rb, ys, scl, roundingMode2, checkScaleNonZero(preferredScale));
                    } else {
                        mcp2 = mcp3;
                        roundingMode2 = roundingMode3;
                        yscale2 = yscale3;
                        quotient = quotient3;
                    }
                } else {
                    yscale2 = yscale3;
                    mcp2 = mcp3;
                    roundingMode2 = roundingMode3;
                    quotient = divideAndRound(scaledXs, ys, scl2, roundingMode2, checkScaleNonZero(preferredScale));
                }
            } else {
                yscale2 = yscale3;
                mcp2 = mcp3;
                roundingMode2 = roundingMode3;
                int newScale = checkScaleNonZero(xscale - mcp2);
                if (newScale == yscale2) {
                    quotient = divideAndRound(xs, ys, scl2, roundingMode2, checkScaleNonZero(preferredScale));
                } else {
                    int raise = checkScaleNonZero(newScale - yscale2);
                    long scaledYs = longMultiplyPowerTen(ys, raise);
                    if (scaledYs == Long.MIN_VALUE) {
                        BigInteger rb2 = bigMultiplyPowerTen(ys, raise);
                        quotient = divideAndRound(BigInteger.valueOf(xs), rb2, scl2, roundingMode2, checkScaleNonZero(preferredScale));
                    } else {
                        quotient = divideAndRound(xs, scaledYs, scl2, roundingMode2, checkScaleNonZero(preferredScale));
                    }
                }
            }
            mathContext = mc;
        } else {
            int scl3 = checkScaleNonZero(((preferredScale + yscale) - xscale) + mcp3);
            if (cmp == 0) {
                boolean z = $assertionsDisabled;
                boolean z2 = scaledX2 < 0;
                if (ys < 0) {
                    z = true;
                }
                quotient = roundedTenPower(z2 != z ? -1 : 1, mcp3, scl3, checkScaleNonZero(preferredScale));
                mathContext = mc;
            } else {
                long scaledXs2 = longMultiplyPowerTen(scaledX2, mcp3);
                if (scaledXs2 == Long.MIN_VALUE) {
                    if (mcp3 >= LONG_TEN_POWERS_TABLE.length) {
                        mathContext2 = mc;
                        mcp = mcp3;
                        roundingMode = roundingMode3;
                        quotient2 = null;
                    } else {
                        mathContext2 = mc;
                        mcp = mcp3;
                        roundingMode = roundingMode3;
                        BigDecimal quotient5 = multiplyDivideAndRound(LONG_TEN_POWERS_TABLE[mcp3], scaledX2, ys, scl3, roundingMode, checkScaleNonZero(preferredScale));
                        quotient2 = quotient5;
                    }
                    if (quotient2 == null) {
                        BigInteger rb3 = bigMultiplyPowerTen(scaledX2, mcp);
                        mathContext = mathContext2;
                        quotient = divideAndRound(rb3, ys, scl3, roundingMode, checkScaleNonZero(preferredScale));
                    } else {
                        mathContext = mathContext2;
                        quotient = quotient2;
                    }
                } else {
                    mathContext = mc;
                    quotient = divideAndRound(scaledXs2, ys, scl3, roundingMode3, checkScaleNonZero(preferredScale));
                }
            }
        }
        return doRound(quotient, mathContext);
    }

    private static BigDecimal divide(long xs, int xscale, long ys, int yscale, long preferredScale, MathContext mc) {
        int yscale2;
        MathContext mathContext;
        BigDecimal quotient;
        int scl;
        int roundingMode;
        int mcp;
        int yscale3;
        long j;
        int mcp2 = mc.precision;
        if (xscale <= yscale && yscale < 18 && mcp2 < 18) {
            return divideSmallFastPath(xs, xscale, ys, yscale, preferredScale, mc);
        }
        if (compareMagnitudeNormalized(xs, xscale, ys, yscale) <= 0) {
            yscale2 = yscale;
        } else {
            yscale2 = yscale - 1;
        }
        int roundingMode2 = mc.roundingMode.oldMode;
        int scl2 = checkScaleNonZero(((preferredScale + yscale2) - xscale) + mcp2);
        if (checkScaleNonZero((mcp2 + yscale2) - xscale) > 0) {
            int raise = checkScaleNonZero((mcp2 + yscale2) - xscale);
            long scaledXs = longMultiplyPowerTen(xs, raise);
            if (scaledXs == Long.MIN_VALUE) {
                BigInteger rb = bigMultiplyPowerTen(xs, raise);
                scl = scl2;
                roundingMode = roundingMode2;
                quotient = divideAndRound(rb, ys, scl2, roundingMode2, checkScaleNonZero(preferredScale));
                mcp = mcp2;
                yscale3 = yscale2;
                j = ys;
            } else {
                scl = scl2;
                roundingMode = roundingMode2;
                mcp = mcp2;
                yscale3 = yscale2;
                j = ys;
                quotient = divideAndRound(scaledXs, ys, scl, roundingMode, checkScaleNonZero(preferredScale));
            }
            mathContext = mc;
        } else {
            int scl3 = yscale2;
            int newScale = checkScaleNonZero(xscale - mcp2);
            if (newScale == scl3) {
                mathContext = mc;
                quotient = divideAndRound(xs, ys, scl2, roundingMode2, checkScaleNonZero(preferredScale));
            } else {
                mathContext = mc;
                int raise2 = checkScaleNonZero(newScale - scl3);
                long scaledYs = longMultiplyPowerTen(ys, raise2);
                if (scaledYs == Long.MIN_VALUE) {
                    BigInteger rb2 = bigMultiplyPowerTen(ys, raise2);
                    quotient = divideAndRound(BigInteger.valueOf(xs), rb2, scl2, roundingMode2, checkScaleNonZero(preferredScale));
                } else {
                    quotient = divideAndRound(xs, scaledYs, scl2, roundingMode2, checkScaleNonZero(preferredScale));
                }
            }
        }
        return doRound(quotient, mathContext);
    }

    private static BigDecimal divide(BigInteger xs, int xscale, long ys, int yscale, long preferredScale, MathContext mc) {
        int yscale2;
        BigDecimal quotient;
        if ((-compareMagnitudeNormalized(ys, yscale, xs, xscale)) <= 0) {
            yscale2 = yscale;
        } else {
            yscale2 = yscale - 1;
        }
        int mcp = mc.precision;
        int roundingMode = mc.roundingMode.oldMode;
        int scl = checkScaleNonZero(((preferredScale + yscale2) - xscale) + mcp);
        if (checkScaleNonZero((mcp + yscale2) - xscale) > 0) {
            BigInteger rb = bigMultiplyPowerTen(xs, checkScaleNonZero((mcp + yscale2) - xscale));
            quotient = divideAndRound(rb, ys, scl, roundingMode, checkScaleNonZero(preferredScale));
        } else {
            int newScale = checkScaleNonZero(xscale - mcp);
            if (newScale == yscale2) {
                quotient = divideAndRound(xs, ys, scl, roundingMode, checkScaleNonZero(preferredScale));
            } else {
                int raise = checkScaleNonZero(newScale - yscale2);
                long scaledYs = longMultiplyPowerTen(ys, raise);
                if (scaledYs == Long.MIN_VALUE) {
                    BigInteger rb2 = bigMultiplyPowerTen(ys, raise);
                    quotient = divideAndRound(xs, rb2, scl, roundingMode, checkScaleNonZero(preferredScale));
                } else {
                    quotient = divideAndRound(xs, scaledYs, scl, roundingMode, checkScaleNonZero(preferredScale));
                }
            }
        }
        return doRound(quotient, mc);
    }

    private static BigDecimal divide(long xs, int xscale, BigInteger ys, int yscale, long preferredScale, MathContext mc) {
        BigDecimal quotient;
        if (compareMagnitudeNormalized(xs, xscale, ys, yscale) > 0) {
            yscale--;
        }
        int mcp = mc.precision;
        int roundingMode = mc.roundingMode.oldMode;
        int scl = checkScaleNonZero(((yscale + preferredScale) - xscale) + mcp);
        if (checkScaleNonZero((mcp + yscale) - xscale) > 0) {
            int raise = checkScaleNonZero((mcp + yscale) - xscale);
            BigInteger rb = bigMultiplyPowerTen(xs, raise);
            quotient = divideAndRound(rb, ys, scl, roundingMode, checkScaleNonZero(preferredScale));
        } else {
            int newScale = checkScaleNonZero(xscale - mcp);
            int raise2 = checkScaleNonZero(newScale - yscale);
            BigInteger rb2 = bigMultiplyPowerTen(ys, raise2);
            quotient = divideAndRound(BigInteger.valueOf(xs), rb2, scl, roundingMode, checkScaleNonZero(preferredScale));
        }
        return doRound(quotient, mc);
    }

    private static BigDecimal divide(BigInteger xs, int xscale, BigInteger ys, int yscale, long preferredScale, MathContext mc) {
        BigDecimal quotient;
        if (compareMagnitudeNormalized(xs, xscale, ys, yscale) > 0) {
            yscale--;
        }
        int mcp = mc.precision;
        int roundingMode = mc.roundingMode.oldMode;
        int scl = checkScaleNonZero(((yscale + preferredScale) - xscale) + mcp);
        if (checkScaleNonZero((mcp + yscale) - xscale) > 0) {
            int raise = checkScaleNonZero((mcp + yscale) - xscale);
            BigInteger rb = bigMultiplyPowerTen(xs, raise);
            quotient = divideAndRound(rb, ys, scl, roundingMode, checkScaleNonZero(preferredScale));
        } else {
            int newScale = checkScaleNonZero(xscale - mcp);
            int raise2 = checkScaleNonZero(newScale - yscale);
            BigInteger rb2 = bigMultiplyPowerTen(ys, raise2);
            quotient = divideAndRound(xs, rb2, scl, roundingMode, checkScaleNonZero(preferredScale));
        }
        return doRound(quotient, mc);
    }

    private static BigDecimal multiplyDivideAndRound(long dividend0, long dividend1, long divisor, int scale, int roundingMode, int preferredScale) {
        int qsign = Long.signum(dividend0) * Long.signum(dividend1) * Long.signum(divisor);
        long dividend02 = Math.abs(dividend0);
        long dividend12 = Math.abs(dividend1);
        long divisor2 = Math.abs(divisor);
        long d0_hi = dividend02 >>> 32;
        long d0_lo = dividend02 & 4294967295L;
        long d1_hi = dividend12 >>> 32;
        long d1_lo = dividend12 & 4294967295L;
        long product = d0_lo * d1_lo;
        long d0 = product & 4294967295L;
        long d1 = product >>> 32;
        long product2 = (d0_hi * d1_lo) + d1;
        long d12 = product2 >>> 32;
        long product3 = (d0_lo * d1_hi) + (product2 & 4294967295L);
        long product4 = product3 & 4294967295L;
        long d13 = product3 >>> 32;
        long d2 = d12 + d13;
        long d3 = d2 >>> 32;
        long product5 = (d0_hi * d1_hi) + (d2 & 4294967295L);
        long dividendHi = make64(((product5 >>> 32) + d3) & 4294967295L, product5 & 4294967295L);
        long dividendLo = make64(product4, d0);
        return divideAndRound128(dividendHi, dividendLo, divisor2, qsign, scale, roundingMode, preferredScale);
    }

    private static BigDecimal divideAndRound128(long dividendHi, long dividendLo, long divisor, int sign, int scale, int roundingMode, int preferredScale) {
        long q1;
        long r_tmp;
        long tmp;
        int shift;
        long q12;
        long r_tmp2;
        long q0;
        long tmp2;
        long r_tmp3;
        int i;
        int i2;
        MutableBigInteger mq;
        if (dividendHi >= divisor) {
            return null;
        }
        int shift2 = Long.numberOfLeadingZeros(divisor);
        long divisor2 = divisor << shift2;
        long v1 = divisor2 >>> 32;
        long v0 = divisor2 & 4294967295L;
        long tmp3 = dividendLo << shift2;
        long divisor3 = tmp3 >>> 32;
        long u0 = tmp3 & 4294967295L;
        long tmp4 = (dividendHi << shift2) | (dividendLo >>> (64 - shift2));
        long u2 = tmp4 & 4294967295L;
        if (v1 == 1) {
            q1 = tmp4;
            r_tmp = 0;
        } else if (tmp4 >= 0) {
            q1 = tmp4 / v1;
            r_tmp = tmp4 - (q1 * v1);
        } else {
            long[] rq = divRemNegativeLong(tmp4, v1);
            q1 = rq[1];
            r_tmp = rq[0];
        }
        while (true) {
            if (q1 < DIV_NUM_BASE) {
                tmp = tmp4;
                shift = shift2;
                if (!unsignedLongCompare(q1 * v0, make64(r_tmp, divisor3))) {
                    q12 = q1;
                    break;
                }
            } else {
                tmp = tmp4;
                shift = shift2;
            }
            q1--;
            r_tmp += v1;
            if (r_tmp >= DIV_NUM_BASE) {
                q12 = q1;
                break;
            }
            tmp4 = tmp;
            shift2 = shift;
            u0 = u0;
        }
        long tmp5 = mulsub(u2, divisor3, v1, v0, q12);
        long u1 = tmp5 & 4294967295L;
        if (v1 == 1) {
            q0 = tmp5;
            r_tmp2 = 0;
        } else if (tmp5 >= 0) {
            q0 = tmp5 / v1;
            r_tmp2 = tmp5 - (q0 * v1);
        } else {
            long[] rq2 = divRemNegativeLong(tmp5, v1);
            long q02 = rq2[1];
            r_tmp2 = rq2[0];
            q0 = q02;
        }
        while (true) {
            if (q0 < DIV_NUM_BASE) {
                tmp2 = tmp5;
                if (!unsignedLongCompare(q0 * v0, make64(r_tmp2, u0))) {
                    r_tmp3 = r_tmp2;
                    break;
                }
            } else {
                tmp2 = tmp5;
            }
            q0--;
            r_tmp2 += v1;
            if (r_tmp2 >= DIV_NUM_BASE) {
                r_tmp3 = r_tmp2;
                break;
            }
            u0 = u0;
            tmp5 = tmp2;
        }
        if (((int) q12) < 0) {
            MutableBigInteger mq2 = new MutableBigInteger(new int[]{(int) q12, (int) q0});
            if (roundingMode == 1) {
                i = scale;
                i2 = preferredScale;
                if (i == i2) {
                    return mq2.toBigDecimal(sign, i);
                }
            } else {
                i = scale;
                i2 = preferredScale;
            }
            long r = mulsub(u1, u0, v1, v0, q0) >>> shift;
            if (r != 0) {
                int i3 = i;
                if (!needIncrement(divisor2 >>> shift, roundingMode, sign, mq2, r)) {
                    mq = mq2;
                } else {
                    mq = mq2;
                    mq.add(MutableBigInteger.ONE);
                }
                return mq.toBigDecimal(sign, i3);
            }
            int i4 = i2;
            int i5 = i;
            if (i4 != i5) {
                BigInteger intVal = mq2.toBigInteger(sign);
                return createAndStripZerosToMatchScale(intVal, i5, i4);
            }
            return mq2.toBigDecimal(sign, i5);
        }
        long u02 = u0;
        long q = make64(q12, q0) * sign;
        if (roundingMode == 1 && scale == preferredScale) {
            return valueOf(q, scale);
        }
        long r2 = mulsub(u1, u02, v1, v0, q0) >>> shift;
        if (r2 != 0) {
            boolean increment = needIncrement(divisor2 >>> shift, roundingMode, sign, q, r2);
            return valueOf(increment ? sign + q : q, scale);
        }
        if (preferredScale != scale) {
            return createAndStripZerosToMatchScale(q, scale, preferredScale);
        }
        return valueOf(q, scale);
    }

    private static BigDecimal roundedTenPower(int qsign, int raise, int scale, int preferredScale) {
        if (scale > preferredScale) {
            int diff = scale - preferredScale;
            if (diff < raise) {
                return scaledTenPow(raise - diff, qsign, preferredScale);
            }
            return valueOf(qsign, scale - raise);
        }
        return scaledTenPow(raise, qsign, scale);
    }

    static BigDecimal scaledTenPow(int n, int sign, int scale) {
        if (n < LONG_TEN_POWERS_TABLE.length) {
            return valueOf(sign * LONG_TEN_POWERS_TABLE[n], scale);
        }
        BigInteger unscaledVal = bigTenToThe(n);
        if (sign == -1) {
            unscaledVal = unscaledVal.negate();
        }
        return new BigDecimal(unscaledVal, Long.MIN_VALUE, scale, n + 1);
    }

    private static long[] divRemNegativeLong(long n, long d) {
        long q = (n >>> 1) / (d >>> 1);
        long r = n - (q * d);
        while (r < 0) {
            r += d;
            q--;
        }
        while (r >= d) {
            r -= d;
            q++;
        }
        return new long[]{r, q};
    }

    private static long make64(long hi, long lo) {
        return (hi << 32) | lo;
    }

    private static long mulsub(long u1, long u0, long v1, long v0, long q0) {
        long tmp = u0 - (q0 * v0);
        return make64(((tmp >>> 32) + u1) - (q0 * v1), 4294967295L & tmp);
    }

    private static boolean unsignedLongCompare(long one, long two) {
        if (one - Long.MIN_VALUE > Long.MIN_VALUE + two) {
            return true;
        }
        return $assertionsDisabled;
    }

    private static boolean unsignedLongCompareEq(long one, long two) {
        if (one - Long.MIN_VALUE >= Long.MIN_VALUE + two) {
            return true;
        }
        return $assertionsDisabled;
    }

    private static int compareMagnitudeNormalized(long xs, int xscale, long ys, int yscale) {
        int sdiff = xscale - yscale;
        if (sdiff != 0) {
            if (sdiff < 0) {
                xs = longMultiplyPowerTen(xs, -sdiff);
            } else {
                ys = longMultiplyPowerTen(ys, sdiff);
            }
        }
        if (xs == Long.MIN_VALUE) {
            return 1;
        }
        if (ys != Long.MIN_VALUE) {
            return longCompareMagnitude(xs, ys);
        }
        return -1;
    }

    private static int compareMagnitudeNormalized(long xs, int xscale, BigInteger ys, int yscale) {
        int sdiff;
        if (xs != 0 && (sdiff = xscale - yscale) < 0 && longMultiplyPowerTen(xs, -sdiff) == Long.MIN_VALUE) {
            return bigMultiplyPowerTen(xs, -sdiff).compareMagnitude(ys);
        }
        return -1;
    }

    private static int compareMagnitudeNormalized(BigInteger xs, int xscale, BigInteger ys, int yscale) {
        int sdiff = xscale - yscale;
        if (sdiff < 0) {
            return bigMultiplyPowerTen(xs, -sdiff).compareMagnitude(ys);
        }
        return xs.compareMagnitude(bigMultiplyPowerTen(ys, sdiff));
    }

    private static long multiply(long x, long y) {
        long product = x * y;
        long ax = Math.abs(x);
        long ay = Math.abs(y);
        if (((ax | ay) >>> 31) == 0 || y == 0 || product / y == x) {
            return product;
        }
        return Long.MIN_VALUE;
    }

    private static BigDecimal multiply(long x, long y, int scale) {
        long product = multiply(x, y);
        if (product != Long.MIN_VALUE) {
            return valueOf(product, scale);
        }
        return new BigDecimal(BigInteger.valueOf(x).multiply(y), Long.MIN_VALUE, scale, 0);
    }

    private static BigDecimal multiply(long x, BigInteger y, int scale) {
        if (x == 0) {
            return zeroValueOf(scale);
        }
        return new BigDecimal(y.multiply(x), Long.MIN_VALUE, scale, 0);
    }

    private static BigDecimal multiply(BigInteger x, BigInteger y, int scale) {
        return new BigDecimal(x.multiply(y), Long.MIN_VALUE, scale, 0);
    }

    private static BigDecimal multiplyAndRound(long x, long y, int scale, MathContext mc) {
        long x2;
        long y2;
        int rsign;
        long product = multiply(x, y);
        if (product != Long.MIN_VALUE) {
            return doRound(product, scale, mc);
        }
        int rsign2 = 1;
        if (x >= 0) {
            x2 = x;
        } else {
            rsign2 = -1;
            x2 = -x;
        }
        if (y >= 0) {
            y2 = y;
            rsign = rsign2;
        } else {
            y2 = -y;
            rsign = rsign2 * (-1);
        }
        long m0_hi = x2 >>> 32;
        long m0_lo = x2 & 4294967295L;
        long m1_hi = y2 >>> 32;
        long m1_lo = y2 & 4294967295L;
        long product2 = m0_lo * m1_lo;
        long m0 = product2 & 4294967295L;
        long m1 = product2 >>> 32;
        long product3 = (m0_hi * m1_lo) + m1;
        long m12 = product3 >>> 32;
        long product4 = (m0_lo * m1_hi) + (product3 & 4294967295L);
        long product5 = product4 & 4294967295L;
        long m13 = product4 >>> 32;
        long m2 = m12 + m13;
        long m3 = m2 >>> 32;
        long product6 = (m0_hi * m1_hi) + (m2 & 4294967295L);
        long mHi = make64(((product6 >>> 32) + m3) & 4294967295L, product6 & 4294967295L);
        long mLo = make64(product5, m0);
        BigDecimal res = doRound128(mHi, mLo, rsign, scale, mc);
        if (res != null) {
            return res;
        }
        return doRound(new BigDecimal(BigInteger.valueOf(x2).multiply(rsign * y2), Long.MIN_VALUE, scale, 0), mc);
    }

    private static BigDecimal multiplyAndRound(long x, BigInteger y, int scale, MathContext mc) {
        if (x == 0) {
            return zeroValueOf(scale);
        }
        return doRound(y.multiply(x), scale, mc);
    }

    private static BigDecimal multiplyAndRound(BigInteger x, BigInteger y, int scale, MathContext mc) {
        return doRound(x.multiply(y), scale, mc);
    }

    private static BigDecimal doRound128(long hi, long lo, int sign, int scale, MathContext mc) {
        int mcp = mc.precision;
        BigDecimal res = null;
        int drop = precision(hi, lo) - mcp;
        if (drop > 0 && drop < LONG_TEN_POWERS_TABLE.length) {
            int scale2 = checkScaleNonZero(scale - drop);
            res = divideAndRound128(hi, lo, LONG_TEN_POWERS_TABLE[drop], sign, scale2, mc.roundingMode.oldMode, scale2);
        }
        if (res != null) {
            return doRound(res, mc);
        }
        return null;
    }

    private static int precision(long hi, long lo) {
        if (hi == 0) {
            if (lo >= 0) {
                return longDigitLength(lo);
            }
            return unsignedLongCompareEq(lo, LONGLONG_TEN_POWERS_TABLE[0][1]) ? 20 : 19;
        }
        int r = (((128 - Long.numberOfLeadingZeros(hi)) + 1) * 1233) >>> 12;
        int idx = r - 19;
        return (idx >= LONGLONG_TEN_POWERS_TABLE.length || longLongCompareMagnitude(hi, lo, LONGLONG_TEN_POWERS_TABLE[idx][0], LONGLONG_TEN_POWERS_TABLE[idx][1])) ? r : r + 1;
    }

    private static boolean longLongCompareMagnitude(long hi0, long lo0, long hi1, long lo1) {
        if (hi0 != hi1) {
            if (hi0 < hi1) {
                return true;
            }
            return $assertionsDisabled;
        }
        if (lo0 - Long.MIN_VALUE < Long.MIN_VALUE + lo1) {
            return true;
        }
        return $assertionsDisabled;
    }

    private static BigDecimal divide(long dividend, int dividendScale, long divisor, int divisorScale, int scale, int roundingMode) {
        int raise;
        int raise2;
        if (checkScale(dividend, scale + divisorScale) > dividendScale) {
            int newScale = scale + divisorScale;
            int raise3 = newScale - dividendScale;
            if (raise3 < LONG_TEN_POWERS_TABLE.length) {
                long xs = longMultiplyPowerTen(dividend, raise3);
                if (xs != Long.MIN_VALUE) {
                    return divideAndRound(xs, divisor, scale, roundingMode, scale);
                }
                raise2 = raise3;
                BigDecimal q = multiplyDivideAndRound(LONG_TEN_POWERS_TABLE[raise3], dividend, divisor, scale, roundingMode, scale);
                if (q != null) {
                    return q;
                }
            } else {
                raise2 = raise3;
            }
            BigInteger scaledDividend = bigMultiplyPowerTen(dividend, raise2);
            return divideAndRound(scaledDividend, divisor, scale, roundingMode, scale);
        }
        int newScale2 = checkScale(divisor, dividendScale - scale);
        int raise4 = newScale2 - divisorScale;
        if (raise4 >= LONG_TEN_POWERS_TABLE.length) {
            raise = raise4;
        } else {
            long ys = longMultiplyPowerTen(divisor, raise4);
            if (ys == Long.MIN_VALUE) {
                raise = raise4;
            } else {
                return divideAndRound(dividend, ys, scale, roundingMode, scale);
            }
        }
        BigInteger scaledDivisor = bigMultiplyPowerTen(divisor, raise);
        return divideAndRound(BigInteger.valueOf(dividend), scaledDivisor, scale, roundingMode, scale);
    }

    private static BigDecimal divide(BigInteger dividend, int dividendScale, long divisor, int divisorScale, int scale, int roundingMode) {
        if (checkScale(dividend, scale + divisorScale) > dividendScale) {
            int newScale = scale + divisorScale;
            BigInteger scaledDividend = bigMultiplyPowerTen(dividend, newScale - dividendScale);
            return divideAndRound(scaledDividend, divisor, scale, roundingMode, scale);
        }
        int newScale2 = checkScale(divisor, dividendScale - scale);
        int raise = newScale2 - divisorScale;
        if (raise < LONG_TEN_POWERS_TABLE.length) {
            long ys = longMultiplyPowerTen(divisor, raise);
            if (ys != Long.MIN_VALUE) {
                return divideAndRound(dividend, ys, scale, roundingMode, scale);
            }
        }
        BigInteger scaledDivisor = bigMultiplyPowerTen(divisor, raise);
        return divideAndRound(dividend, scaledDivisor, scale, roundingMode, scale);
    }

    private static BigDecimal divide(long dividend, int dividendScale, BigInteger divisor, int divisorScale, int scale, int roundingMode) {
        if (checkScale(dividend, scale + divisorScale) > dividendScale) {
            int newScale = scale + divisorScale;
            int raise = newScale - dividendScale;
            BigInteger scaledDividend = bigMultiplyPowerTen(dividend, raise);
            return divideAndRound(scaledDividend, divisor, scale, roundingMode, scale);
        }
        int newScale2 = checkScale(divisor, dividendScale - scale);
        int raise2 = newScale2 - divisorScale;
        BigInteger scaledDivisor = bigMultiplyPowerTen(divisor, raise2);
        return divideAndRound(BigInteger.valueOf(dividend), scaledDivisor, scale, roundingMode, scale);
    }

    private static BigDecimal divide(BigInteger dividend, int dividendScale, BigInteger divisor, int divisorScale, int scale, int roundingMode) {
        if (checkScale(dividend, scale + divisorScale) > dividendScale) {
            int newScale = scale + divisorScale;
            int raise = newScale - dividendScale;
            BigInteger scaledDividend = bigMultiplyPowerTen(dividend, raise);
            return divideAndRound(scaledDividend, divisor, scale, roundingMode, scale);
        }
        int newScale2 = checkScale(divisor, dividendScale - scale);
        int raise2 = newScale2 - divisorScale;
        BigInteger scaledDivisor = bigMultiplyPowerTen(divisor, raise2);
        return divideAndRound(dividend, scaledDivisor, scale, roundingMode, scale);
    }
}
