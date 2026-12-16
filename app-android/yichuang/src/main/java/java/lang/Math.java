package java.lang;

import dalvik.annotation.optimization.CriticalNative;
import java.math.BigDecimal;
import java.util.Random;
import jdk.internal.math.DoubleConsts;
import jdk.internal.math.FloatConsts;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class Math {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final double DEGREES_TO_RADIANS = 0.017453292519943295d;
    public static final double E = 2.718281828459045d;
    public static final double PI = 3.141592653589793d;
    private static final double RADIANS_TO_DEGREES = 57.29577951308232d;
    public static final double TAU = 6.283185307179586d;
    private static final long negativeZeroFloatBits = Float.floatToRawIntBits(-0.0f);
    private static final long negativeZeroDoubleBits = Double.doubleToRawLongBits(-0.0d);
    static double twoToTheDoubleScaleUp = powerOfTwoD(512);
    static double twoToTheDoubleScaleDown = powerOfTwoD(-512);

    @CriticalNative
    public static native double IEEEremainder(double d, double d2);

    @CriticalNative
    public static native double acos(double d);

    @CriticalNative
    public static native double asin(double d);

    @CriticalNative
    public static native double atan(double d);

    @CriticalNative
    public static native double atan2(double d, double d2);

    @CriticalNative
    public static native double cbrt(double d);

    @CriticalNative
    public static native double ceil(double d);

    @CriticalNative
    public static native double cos(double d);

    @CriticalNative
    public static native double cosh(double d);

    @CriticalNative
    public static native double exp(double d);

    @CriticalNative
    public static native double expm1(double d);

    @CriticalNative
    public static native double floor(double d);

    @CriticalNative
    public static native double hypot(double d, double d2);

    @CriticalNative
    public static native double log(double d);

    @CriticalNative
    public static native double log10(double d);

    @CriticalNative
    public static native double log1p(double d);

    @CriticalNative
    public static native double pow(double d, double d2);

    @CriticalNative
    public static native double rint(double d);

    @CriticalNative
    public static native double sin(double d);

    @CriticalNative
    public static native double sinh(double d);

    @CriticalNative
    public static native double sqrt(double d);

    @CriticalNative
    public static native double tan(double d);

    @CriticalNative
    public static native double tanh(double d);

    private Math() {
    }

    public static double toRadians(double angdeg) {
        return DEGREES_TO_RADIANS * angdeg;
    }

    public static double toDegrees(double angrad) {
        return RADIANS_TO_DEGREES * angrad;
    }

    public static int round(float a) {
        int intBits = Float.floatToRawIntBits(a);
        int biasedExp = (2139095040 & intBits) >> 23;
        int shift = 149 - biasedExp;
        if ((shift & (-32)) == 0) {
            int r = (8388607 & intBits) | 8388608;
            if (intBits < 0) {
                r = -r;
            }
            return ((r >> shift) + 1) >> 1;
        }
        return (int) a;
    }

    public static long round(double a) {
        long longBits = Double.doubleToRawLongBits(a);
        long biasedExp = (DoubleConsts.EXP_BIT_MASK & longBits) >> 52;
        long shift = 1074 - biasedExp;
        if (((-64) & shift) == 0) {
            long r = (DoubleConsts.SIGNIF_BIT_MASK & longBits) | 4503599627370496L;
            if (longBits < 0) {
                r = -r;
            }
            return ((r >> ((int) shift)) + 1) >> 1;
        }
        return (long) a;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static final class RandomNumberGeneratorHolder {
        static final Random randomNumberGenerator = new Random();

        private RandomNumberGeneratorHolder() {
        }
    }

    public static double random() {
        return RandomNumberGeneratorHolder.randomNumberGenerator.nextDouble();
    }

    public static void setRandomSeedInternal(long seed) {
        RandomNumberGeneratorHolder.randomNumberGenerator.setSeed(seed);
    }

    public static int randomIntInternal() {
        return RandomNumberGeneratorHolder.randomNumberGenerator.nextInt();
    }

    public static long randomLongInternal() {
        return RandomNumberGeneratorHolder.randomNumberGenerator.nextLong();
    }

    public static int addExact(int x, int y) {
        int r = x + y;
        if (((x ^ r) & (y ^ r)) < 0) {
            throw new ArithmeticException("integer overflow");
        }
        return r;
    }

    public static long addExact(long x, long y) {
        long r = x + y;
        if (((x ^ r) & (y ^ r)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return r;
    }

    public static int subtractExact(int x, int y) {
        int r = x - y;
        if (((x ^ y) & (x ^ r)) < 0) {
            throw new ArithmeticException("integer overflow");
        }
        return r;
    }

    public static long subtractExact(long x, long y) {
        long r = x - y;
        if (((x ^ y) & (x ^ r)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return r;
    }

    public static int multiplyExact(int x, int y) {
        long r = x * y;
        if (((int) r) != r) {
            throw new ArithmeticException("integer overflow");
        }
        return (int) r;
    }

    public static long multiplyExact(long x, int y) {
        return multiplyExact(x, y);
    }

    public static long multiplyExact(long x, long y) {
        long r = x * y;
        long ax = abs(x);
        long ay = abs(y);
        if (((ax | ay) >>> 31) != 0 && ((y != 0 && r / y != x) || (x == Long.MIN_VALUE && y == -1))) {
            throw new ArithmeticException("long overflow");
        }
        return r;
    }

    public static int divideExact(int x, int y) {
        int q = x / y;
        if ((x & y & q) >= 0) {
            return q;
        }
        throw new ArithmeticException("integer overflow");
    }

    public static long divideExact(long x, long y) {
        long q = x / y;
        if ((x & y & q) >= 0) {
            return q;
        }
        throw new ArithmeticException("long overflow");
    }

    public static int floorDivExact(int x, int y) {
        int q = x / y;
        if ((x & y & q) >= 0) {
            if ((x ^ y) < 0 && q * y != x) {
                return q - 1;
            }
            return q;
        }
        throw new ArithmeticException("integer overflow");
    }

    public static long floorDivExact(long x, long y) {
        long q = x / y;
        if ((x & y & q) < 0) {
            throw new ArithmeticException("long overflow");
        }
        if ((x ^ y) < 0 && q * y != x) {
            return q - 1;
        }
        return q;
    }

    public static int ceilDivExact(int x, int y) {
        int q = x / y;
        if ((x & y & q) >= 0) {
            if ((x ^ y) >= 0 && q * y != x) {
                return q + 1;
            }
            return q;
        }
        throw new ArithmeticException("integer overflow");
    }

    public static long ceilDivExact(long x, long y) {
        long q = x / y;
        if ((x & y & q) < 0) {
            throw new ArithmeticException("long overflow");
        }
        if ((x ^ y) >= 0 && q * y != x) {
            return 1 + q;
        }
        return q;
    }

    public static int incrementExact(int a) {
        if (a == Integer.MAX_VALUE) {
            throw new ArithmeticException("integer overflow");
        }
        return a + 1;
    }

    public static long incrementExact(long a) {
        if (a == Long.MAX_VALUE) {
            throw new ArithmeticException("long overflow");
        }
        return 1 + a;
    }

    public static int decrementExact(int a) {
        if (a == Integer.MIN_VALUE) {
            throw new ArithmeticException("integer overflow");
        }
        return a - 1;
    }

    public static long decrementExact(long a) {
        if (a == Long.MIN_VALUE) {
            throw new ArithmeticException("long overflow");
        }
        return a - 1;
    }

    public static int negateExact(int a) {
        if (a == Integer.MIN_VALUE) {
            throw new ArithmeticException("integer overflow");
        }
        return -a;
    }

    public static long negateExact(long a) {
        if (a == Long.MIN_VALUE) {
            throw new ArithmeticException("long overflow");
        }
        return -a;
    }

    public static int toIntExact(long value) {
        if (((int) value) != value) {
            throw new ArithmeticException("integer overflow");
        }
        return (int) value;
    }

    public static long multiplyFull(int x, int y) {
        return x * y;
    }

    public static long multiplyHigh(long x, long y) {
        long x1 = x >> 32;
        long x2 = x & 4294967295L;
        long y1 = y >> 32;
        long y2 = y & 4294967295L;
        long z2 = x2 * y2;
        long t = (x1 * y2) + (z2 >>> 32);
        long z1 = 4294967295L & t;
        long z0 = t >> 32;
        return (x1 * y1) + z0 + ((z1 + (x2 * y1)) >> 32);
    }

    public static long unsignedMultiplyHigh(long x, long y) {
        long result = multiplyHigh(x, y);
        return result + ((x >> 63) & y) + ((y >> 63) & x);
    }

    public static int floorDiv(int x, int y) {
        int q = x / y;
        if ((x ^ y) < 0 && q * y != x) {
            return q - 1;
        }
        return q;
    }

    public static long floorDiv(long x, int y) {
        return floorDiv(x, y);
    }

    public static long floorDiv(long x, long y) {
        long q = x / y;
        if ((x ^ y) < 0 && q * y != x) {
            return q - 1;
        }
        return q;
    }

    public static int floorMod(int x, int y) {
        int r = x % y;
        if ((x ^ y) < 0 && r != 0) {
            return r + y;
        }
        return r;
    }

    public static int floorMod(long x, int y) {
        return (int) floorMod(x, y);
    }

    public static long floorMod(long x, long y) {
        long r = x % y;
        if ((x ^ y) < 0 && r != 0) {
            return r + y;
        }
        return r;
    }

    public static int ceilDiv(int x, int y) {
        int q = x / y;
        if ((x ^ y) >= 0 && q * y != x) {
            return q + 1;
        }
        return q;
    }

    public static long ceilDiv(long x, int y) {
        return ceilDiv(x, y);
    }

    public static long ceilDiv(long x, long y) {
        long q = x / y;
        if ((x ^ y) >= 0 && q * y != x) {
            return 1 + q;
        }
        return q;
    }

    public static int ceilMod(int x, int y) {
        int r = x % y;
        if ((x ^ y) >= 0 && r != 0) {
            return r - y;
        }
        return r;
    }

    public static int ceilMod(long x, int y) {
        return (int) ceilMod(x, y);
    }

    public static long ceilMod(long x, long y) {
        long r = x % y;
        if ((x ^ y) >= 0 && r != 0) {
            return r - y;
        }
        return r;
    }

    public static int abs(int a) {
        return a < 0 ? -a : a;
    }

    public static int absExact(int a) {
        if (a == Integer.MIN_VALUE) {
            throw new ArithmeticException("Overflow to represent absolute value of Integer.MIN_VALUE");
        }
        return abs(a);
    }

    public static long abs(long a) {
        return a < 0 ? -a : a;
    }

    public static long absExact(long a) {
        if (a == Long.MIN_VALUE) {
            throw new ArithmeticException("Overflow to represent absolute value of Long.MIN_VALUE");
        }
        return abs(a);
    }

    public static float abs(float a) {
        return Float.intBitsToFloat(Float.floatToRawIntBits(a) & Integer.MAX_VALUE);
    }

    public static double abs(double a) {
        return Double.longBitsToDouble(Double.doubleToRawLongBits(a) & Long.MAX_VALUE);
    }

    public static int max(int a, int b) {
        return a >= b ? a : b;
    }

    public static long max(long a, long b) {
        return a >= b ? a : b;
    }

    public static float max(float a, float b) {
        if (a != a) {
            return a;
        }
        if (a == 0.0f && b == 0.0f && Float.floatToRawIntBits(a) == negativeZeroFloatBits) {
            return b;
        }
        return a >= b ? a : b;
    }

    public static double max(double a, double b) {
        if (a != a) {
            return a;
        }
        if (a == 0.0d && b == 0.0d && Double.doubleToRawLongBits(a) == negativeZeroDoubleBits) {
            return b;
        }
        return a >= b ? a : b;
    }

    public static int min(int a, int b) {
        return a <= b ? a : b;
    }

    public static long min(long a, long b) {
        return a <= b ? a : b;
    }

    public static float min(float a, float b) {
        if (a != a) {
            return a;
        }
        if (a == 0.0f && b == 0.0f && Float.floatToRawIntBits(b) == negativeZeroFloatBits) {
            return b;
        }
        return a <= b ? a : b;
    }

    public static double min(double a, double b) {
        if (a != a) {
            return a;
        }
        if (a == 0.0d && b == 0.0d && Double.doubleToRawLongBits(b) == negativeZeroDoubleBits) {
            return b;
        }
        return a <= b ? a : b;
    }

    public static int clamp(long value, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException(min + " > " + max);
        }
        return (int) min(max, max(value, min));
    }

    public static long clamp(long value, long min, long max) {
        if (min > max) {
            throw new IllegalArgumentException(min + " > " + max);
        }
        return min(max, max(value, min));
    }

    public static double clamp(double value, double min, double max) {
        if (min >= max) {
            if (Double.isNaN(min)) {
                throw new IllegalArgumentException("min is NaN");
            }
            if (Double.isNaN(max)) {
                throw new IllegalArgumentException("max is NaN");
            }
            if (Double.compare(min, max) > 0) {
                throw new IllegalArgumentException(min + " > " + max);
            }
        }
        return min(max, max(value, min));
    }

    public static float clamp(float value, float min, float max) {
        if (min >= max) {
            if (Float.isNaN(min)) {
                throw new IllegalArgumentException("min is NaN");
            }
            if (Float.isNaN(max)) {
                throw new IllegalArgumentException("max is NaN");
            }
            if (Float.compare(min, max) > 0) {
                throw new IllegalArgumentException(min + " > " + max);
            }
        }
        return min(max, max(value, min));
    }

    public static double fma(double a, double b, double c) {
        if (Double.isNaN(a) || Double.isNaN(b) || Double.isNaN(c)) {
            return Double.NaN;
        }
        boolean infiniteA = Double.isInfinite(a);
        boolean infiniteB = Double.isInfinite(b);
        boolean infiniteC = Double.isInfinite(c);
        if (infiniteA || infiniteB || infiniteC) {
            if ((infiniteA && b == 0.0d) || (infiniteB && a == 0.0d)) {
                return Double.NaN;
            }
            double product = a * b;
            if (Double.isInfinite(product) && !infiniteA && !infiniteB) {
                return c;
            }
            double result = product + c;
            return result;
        }
        BigDecimal product2 = new BigDecimal(a).multiply(new BigDecimal(b));
        if (c != 0.0d) {
            return product2.add(new BigDecimal(c)).doubleValue();
        }
        if (a == 0.0d || b == 0.0d) {
            return (a * b) + c;
        }
        return product2.doubleValue();
    }

    public static float fma(float a, float b, float c) {
        if (!Float.isFinite(a) || !Float.isFinite(b) || !Float.isFinite(c)) {
            return (float) fma(a, b, c);
        }
        if (a == 0.0d || b == 0.0d) {
            return (a * b) + c;
        }
        return new BigDecimal(a * b).add(new BigDecimal(c)).floatValue();
    }

    public static double ulp(double d) {
        int exp = getExponent(d);
        switch (exp) {
            case -1023:
                return Double.MIN_VALUE;
            case 1024:
                return abs(d);
            default:
                int exp2 = exp - 52;
                if (exp2 >= -1022) {
                    return powerOfTwoD(exp2);
                }
                return Double.longBitsToDouble(1 << (exp2 + 1074));
        }
    }

    public static float ulp(float f) {
        int exp = getExponent(f);
        switch (exp) {
            case -127:
                return Float.MIN_VALUE;
            case 128:
                return abs(f);
            default:
                int exp2 = exp - 23;
                if (exp2 >= -126) {
                    return powerOfTwoF(exp2);
                }
                return Float.intBitsToFloat(1 << (exp2 + 149));
        }
    }

    public static double signum(double d) {
        if (d == 0.0d || Double.isNaN(d)) {
            return d;
        }
        return Double.longBitsToDouble((Double.doubleToRawLongBits(d) & Long.MIN_VALUE) | 4607182418800017408L);
    }

    public static float signum(float f) {
        if (f == 0.0f || Float.isNaN(f)) {
            return f;
        }
        return Float.intBitsToFloat((Float.floatToRawIntBits(f) & Integer.MIN_VALUE) | 1065353216);
    }

    public static double copySign(double magnitude, double sign) {
        return Double.longBitsToDouble((Double.doubleToRawLongBits(sign) & Long.MIN_VALUE) | (Double.doubleToRawLongBits(magnitude) & Long.MAX_VALUE));
    }

    public static float copySign(float magnitude, float sign) {
        return Float.intBitsToFloat((Float.floatToRawIntBits(sign) & Integer.MIN_VALUE) | (Float.floatToRawIntBits(magnitude) & Integer.MAX_VALUE));
    }

    public static int getExponent(float f) {
        return ((Float.floatToRawIntBits(f) & FloatConsts.EXP_BIT_MASK) >> 23) - 127;
    }

    public static int getExponent(double d) {
        return (int) (((Double.doubleToRawLongBits(d) & DoubleConsts.EXP_BIT_MASK) >> 52) - 1023);
    }

    public static double nextAfter(double start, double direction) {
        if (start > direction) {
            if (start != 0.0d) {
                long transducer = Double.doubleToRawLongBits(start);
                return Double.longBitsToDouble((transducer > 0 ? -1L : 1L) + transducer);
            }
            return -4.9E-324d;
        }
        if (start < direction) {
            long transducer2 = Double.doubleToRawLongBits(0.0d + start);
            return Double.longBitsToDouble((transducer2 < 0 ? -1L : 1L) + transducer2);
        }
        if (start == direction) {
            return direction;
        }
        return start + direction;
    }

    public static float nextAfter(float start, double direction) {
        if (start > direction) {
            if (start != 0.0f) {
                int transducer = Float.floatToRawIntBits(start);
                return Float.intBitsToFloat((transducer > 0 ? -1 : 1) + transducer);
            }
            return -1.4E-45f;
        }
        if (start < direction) {
            int transducer2 = Float.floatToRawIntBits(0.0f + start);
            return Float.intBitsToFloat((transducer2 < 0 ? -1 : 1) + transducer2);
        }
        if (start == direction) {
            return (float) direction;
        }
        return ((float) direction) + start;
    }

    public static double nextUp(double d) {
        if (d < Double.POSITIVE_INFINITY) {
            long transducer = Double.doubleToRawLongBits(0.0d + d);
            return Double.longBitsToDouble((transducer >= 0 ? 1L : -1L) + transducer);
        }
        return d;
    }

    public static float nextUp(float f) {
        if (f < Float.POSITIVE_INFINITY) {
            int transducer = Float.floatToRawIntBits(0.0f + f);
            return Float.intBitsToFloat((transducer >= 0 ? 1 : -1) + transducer);
        }
        return f;
    }

    public static double nextDown(double d) {
        if (Double.isNaN(d) || d == Double.NEGATIVE_INFINITY) {
            return d;
        }
        if (d == 0.0d) {
            return -4.9E-324d;
        }
        return Double.longBitsToDouble(Double.doubleToRawLongBits(d) + (d > 0.0d ? -1L : 1L));
    }

    public static float nextDown(float f) {
        if (Float.isNaN(f) || f == Float.NEGATIVE_INFINITY) {
            return f;
        }
        if (f == 0.0f) {
            return -1.4E-45f;
        }
        return Float.intBitsToFloat(Float.floatToRawIntBits(f) + (f > 0.0f ? -1 : 1));
    }

    public static double scalb(double d, int scaleFactor) {
        int scaleFactor2;
        int scale_increment;
        double exp_delta;
        if (scaleFactor < 0) {
            scaleFactor2 = max(scaleFactor, -2099);
            scale_increment = -512;
            exp_delta = twoToTheDoubleScaleDown;
        } else {
            scaleFactor2 = min(scaleFactor, 2099);
            scale_increment = 512;
            exp_delta = twoToTheDoubleScaleUp;
        }
        int t = (scaleFactor2 >> 8) >>> 23;
        int exp_adjust = ((scaleFactor2 + t) & 511) - t;
        double d2 = d * powerOfTwoD(exp_adjust);
        for (int scaleFactor3 = scaleFactor2 - exp_adjust; scaleFactor3 != 0; scaleFactor3 -= scale_increment) {
            d2 *= exp_delta;
        }
        return d2;
    }

    public static float scalb(float f, int scaleFactor) {
        return (float) (f * powerOfTwoD(max(min(scaleFactor, 278), -278)));
    }

    static double powerOfTwoD(int n) {
        return Double.longBitsToDouble(((n + 1023) << 52) & DoubleConsts.EXP_BIT_MASK);
    }

    static float powerOfTwoF(int n) {
        return Float.intBitsToFloat(((n + 127) << 23) & FloatConsts.EXP_BIT_MASK);
    }
}
