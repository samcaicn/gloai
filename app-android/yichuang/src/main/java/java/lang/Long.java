package java.lang;

import java.lang.constant.Constable;
import java.lang.constant.ConstantDesc;
import java.lang.invoke.MethodHandles;
import java.math.BigInteger;
import java.util.Objects;
import java.util.Optional;
import sun.util.locale.LanguageTag;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class Long extends Number implements Comparable<Long>, Constable, ConstantDesc {
    public static final int BYTES = 8;
    public static final long MAX_VALUE = Long.MAX_VALUE;
    public static final long MIN_VALUE = Long.MIN_VALUE;
    public static final int SIZE = 64;
    public static final Class<Long> TYPE = Class.getPrimitiveClass("long");
    private static final long serialVersionUID = 4290774380558885855L;
    private final long value;

    public static String toString(long i, int radix) {
        if (radix < 2 || radix > 36) {
            radix = 10;
        }
        if (radix == 10) {
            return toString(i);
        }
        byte[] buf = new byte[65];
        int charPos = 64;
        boolean negative = i < 0;
        if (!negative) {
            i = -i;
        }
        while (i <= (-radix)) {
            buf[charPos] = (byte) Integer.digits[(int) (-(i % radix))];
            i /= radix;
            charPos--;
        }
        buf[charPos] = (byte) Integer.digits[(int) (-i)];
        if (negative) {
            charPos--;
            buf[charPos] = 45;
        }
        return new String(buf, charPos, 65 - charPos);
    }

    public static String toUnsignedString(long i, int radix) {
        if (i >= 0) {
            return toString(i, radix);
        }
        switch (radix) {
            case 2:
                return toBinaryString(i);
            case 4:
                return toUnsignedString0(i, 2);
            case 8:
                return toOctalString(i);
            case 10:
                long quot = (i >>> 1) / 5;
                long rem = i - (10 * quot);
                return toString(quot) + rem;
            case 16:
                return toHexString(i);
            case 32:
                return toUnsignedString0(i, 5);
            default:
                return toUnsignedBigInteger(i).toString(radix);
        }
    }

    private static BigInteger toUnsignedBigInteger(long i) {
        if (i >= 0) {
            return BigInteger.valueOf(i);
        }
        int upper = (int) (i >>> 32);
        int lower = (int) i;
        return BigInteger.valueOf(Integer.toUnsignedLong(upper)).shiftLeft(32).add(BigInteger.valueOf(Integer.toUnsignedLong(lower)));
    }

    public static String toHexString(long i) {
        return toUnsignedString0(i, 4);
    }

    public static String toOctalString(long i) {
        return toUnsignedString0(i, 3);
    }

    public static String toBinaryString(long i) {
        return toUnsignedString0(i, 1);
    }

    static String toUnsignedString0(long val, int shift) {
        int mag = 64 - numberOfLeadingZeros(val);
        int chars = Math.max(((shift - 1) + mag) / shift, 1);
        byte[] buf = new byte[chars];
        formatUnsignedLong0(val, shift, buf, 0, chars);
        return new String(buf);
    }

    static void formatUnsignedLong0(long val, int shift, byte[] buf, int offset, int len) {
        int charPos = offset + len;
        int radix = 1 << shift;
        int mask = radix - 1;
        do {
            charPos--;
            buf[charPos] = (byte) Integer.digits[((int) val) & mask];
            val >>>= shift;
        } while (charPos > offset);
    }

    public static String toString(long i) {
        int size = stringSize(i);
        byte[] buf = new byte[size];
        getChars(i, size, buf);
        return new String(buf);
    }

    public static String toUnsignedString(long i) {
        return toUnsignedString(i, 10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getChars(long i, int index, byte[] buf) {
        int charPos = index;
        boolean negative = i < 0;
        if (!negative) {
            i = -i;
        }
        while (i <= -2147483648L) {
            long q = i / 100;
            int r = (int) ((100 * q) - i);
            i = q;
            int charPos2 = charPos - 1;
            buf[charPos2] = Integer.DigitOnes[r];
            charPos = charPos2 - 1;
            buf[charPos] = Integer.DigitTens[r];
        }
        int i2 = (int) i;
        while (i2 <= -100) {
            int q2 = i2 / 100;
            int r2 = (q2 * 100) - i2;
            i2 = q2;
            int charPos3 = charPos - 1;
            buf[charPos3] = Integer.DigitOnes[r2];
            charPos = charPos3 - 1;
            buf[charPos] = Integer.DigitTens[r2];
        }
        int q22 = i2 / 10;
        int charPos4 = charPos - 1;
        buf[charPos4] = (byte) (((q22 * 10) - i2) + 48);
        if (q22 < 0) {
            charPos4--;
            buf[charPos4] = (byte) (48 - q22);
        }
        if (negative) {
            int charPos5 = charPos4 - 1;
            buf[charPos5] = 45;
            return charPos5;
        }
        return charPos4;
    }

    static int getChars(long i, int index, char[] buf) {
        int charPos = index;
        boolean negative = i < 0;
        if (!negative) {
            i = -i;
        }
        while (i <= -2147483648L) {
            long q = i / 100;
            int r = (int) ((100 * q) - i);
            i = q;
            int charPos2 = charPos - 1;
            buf[charPos2] = (char) Integer.DigitOnes[r];
            charPos = charPos2 - 1;
            buf[charPos] = (char) Integer.DigitTens[r];
        }
        int i2 = (int) i;
        while (i2 <= -100) {
            int q2 = i2 / 100;
            int r2 = (q2 * 100) - i2;
            i2 = q2;
            int charPos3 = charPos - 1;
            buf[charPos3] = (char) Integer.DigitOnes[r2];
            charPos = charPos3 - 1;
            buf[charPos] = (char) Integer.DigitTens[r2];
        }
        int q22 = i2 / 10;
        int charPos4 = charPos - 1;
        buf[charPos4] = (char) (((q22 * 10) - i2) + 48);
        if (q22 < 0) {
            charPos4--;
            buf[charPos4] = (char) (48 - q22);
        }
        if (negative) {
            int charPos5 = charPos4 - 1;
            buf[charPos5] = '-';
            return charPos5;
        }
        return charPos4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int stringSize(long x) {
        int d = 1;
        if (x >= 0) {
            d = 0;
            x = -x;
        }
        long p = -10;
        for (int i = 1; i < 19; i++) {
            if (x > p) {
                return i + d;
            }
            p *= 10;
        }
        int i2 = d + 19;
        return i2;
    }

    public static long parseLong(String s, int radix) throws NumberFormatException {
        if (s == null) {
            throw new NumberFormatException("Cannot parse null string");
        }
        if (radix < 2) {
            throw new NumberFormatException("radix " + radix + " less than Character.MIN_RADIX");
        }
        if (radix > 36) {
            throw new NumberFormatException("radix " + radix + " greater than Character.MAX_RADIX");
        }
        boolean negative = false;
        int i = 0;
        int len = s.length();
        long limit = -9223372036854775807L;
        if (len > 0) {
            char firstChar = s.charAt(0);
            if (firstChar < '0') {
                if (firstChar == '-') {
                    negative = true;
                    limit = Long.MIN_VALUE;
                } else if (firstChar != '+') {
                    throw NumberFormatException.forInputString(s, radix);
                }
                if (len == 1) {
                    throw NumberFormatException.forInputString(s, radix);
                }
                i = 0 + 1;
            }
            long multmin = limit / radix;
            long result = 0;
            while (i < len) {
                int i2 = i + 1;
                int digit = Character.digit(s.charAt(i), radix);
                if (digit < 0 || result < multmin) {
                    throw NumberFormatException.forInputString(s, radix);
                }
                long result2 = result * radix;
                if (result2 < digit + limit) {
                    throw NumberFormatException.forInputString(s, radix);
                }
                result = result2 - digit;
                i = i2;
            }
            return negative ? result : -result;
        }
        throw NumberFormatException.forInputString(s, radix);
    }

    public static long parseLong(CharSequence s, int beginIndex, int endIndex, int radix) throws NumberFormatException {
        Objects.requireNonNull(s);
        if (beginIndex < 0 || beginIndex > endIndex || endIndex > s.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (radix < 2) {
            throw new NumberFormatException("radix " + radix + " less than Character.MIN_RADIX");
        }
        if (radix > 36) {
            throw new NumberFormatException("radix " + radix + " greater than Character.MAX_RADIX");
        }
        boolean negative = false;
        int i = beginIndex;
        long limit = -9223372036854775807L;
        if (i < endIndex) {
            char firstChar = s.charAt(i);
            if (firstChar < '0') {
                if (firstChar == '-') {
                    negative = true;
                    limit = Long.MIN_VALUE;
                } else if (firstChar != '+') {
                    throw NumberFormatException.forCharSequence(s, beginIndex, endIndex, i);
                }
                i++;
            }
            if (i >= endIndex) {
                throw NumberFormatException.forCharSequence(s, beginIndex, endIndex, i);
            }
            long multmin = limit / radix;
            long result = 0;
            while (i < endIndex) {
                int digit = Character.digit(s.charAt(i), radix);
                if (digit < 0 || result < multmin) {
                    throw NumberFormatException.forCharSequence(s, beginIndex, endIndex, i);
                }
                long result2 = result * radix;
                if (result2 < digit + limit) {
                    throw NumberFormatException.forCharSequence(s, beginIndex, endIndex, i);
                }
                i++;
                result = result2 - digit;
            }
            return negative ? result : -result;
        }
        throw new NumberFormatException(String.EMPTY);
    }

    public static long parseLong(String s) throws NumberFormatException {
        return parseLong(s, 10);
    }

    public static long parseUnsignedLong(String s, int radix) throws NumberFormatException {
        if (s == null) {
            throw new NumberFormatException("Cannot parse null string");
        }
        int len = s.length();
        if (len > 0) {
            char firstChar = s.charAt(0);
            if (firstChar == '-') {
                throw new NumberFormatException(String.format("Illegal leading minus sign on unsigned string %s.", s));
            }
            if (len > 12 && (radix != 10 || len > 18)) {
                long first = parseLong(s, 0, len - 1, radix);
                int second = Character.digit(s.charAt(len - 1), radix);
                if (second < 0) {
                    throw new NumberFormatException("Bad digit at end of " + s);
                }
                long result = (radix * first) + second;
                int guard = ((int) (first >>> 57)) * radix;
                if (guard >= 128 || (result >= 0 && guard >= 92)) {
                    throw new NumberFormatException(String.format("String value %s exceeds range of unsigned long.", s));
                }
                return result;
            }
            return parseLong(s, radix);
        }
        throw NumberFormatException.forInputString(s, radix);
    }

    public static long parseUnsignedLong(CharSequence s, int beginIndex, int endIndex, int radix) throws NumberFormatException {
        Objects.requireNonNull(s);
        if (beginIndex < 0 || beginIndex > endIndex || endIndex > s.length()) {
            throw new IndexOutOfBoundsException();
        }
        int len = endIndex - beginIndex;
        if (len > 0) {
            char firstChar = s.charAt(beginIndex);
            if (firstChar == '-') {
                throw new NumberFormatException(String.format("Illegal leading minus sign on unsigned string %s.", s.subSequence(beginIndex, beginIndex + len)));
            }
            if (len <= 12 || (radix == 10 && len <= 18)) {
                return parseLong(s, beginIndex, beginIndex + len, radix);
            }
            long first = parseLong(s, beginIndex, (beginIndex + len) - 1, radix);
            int second = Character.digit(s.charAt((beginIndex + len) - 1), radix);
            if (second < 0) {
                throw new NumberFormatException("Bad digit at end of " + ((Object) s.subSequence(beginIndex, beginIndex + len)));
            }
            long result = (radix * first) + second;
            int guard = ((int) (first >>> 57)) * radix;
            if (guard >= 128 || (result >= 0 && guard >= 92)) {
                throw new NumberFormatException(String.format("String value %s exceeds range of unsigned long.", s.subSequence(beginIndex, beginIndex + len)));
            }
            return result;
        }
        throw NumberFormatException.forInputString(String.EMPTY, radix);
    }

    public static long parseUnsignedLong(String s) throws NumberFormatException {
        return parseUnsignedLong(s, 10);
    }

    public static Long valueOf(String s, int radix) throws NumberFormatException {
        return valueOf(parseLong(s, radix));
    }

    public static Long valueOf(String s) throws NumberFormatException {
        return valueOf(parseLong(s, 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class LongCache {
        static Long[] archivedCache;
        static final Long[] cache;

        private LongCache() {
        }

        static {
            if (archivedCache == null || archivedCache.length != 256) {
                Long[] c = new Long[256];
                long value = -128;
                int i = 0;
                while (i < 256) {
                    c[i] = new Long(value);
                    i++;
                    value = 1 + value;
                }
                archivedCache = c;
            }
            cache = archivedCache;
        }
    }

    public static Long valueOf(long l) {
        if (l >= -128 && l <= 127) {
            return LongCache.cache[((int) l) + 128];
        }
        return new Long(l);
    }

    public static Long decode(String nm) throws NumberFormatException {
        String constant;
        int radix = 10;
        int index = 0;
        boolean negative = false;
        if (nm.isEmpty()) {
            throw new NumberFormatException("Zero length string");
        }
        char firstChar = nm.charAt(0);
        if (firstChar == '-') {
            negative = true;
            index = 0 + 1;
        } else if (firstChar == '+') {
            index = 0 + 1;
        }
        if (nm.startsWith("0x", index) || nm.startsWith("0X", index)) {
            index += 2;
            radix = 16;
        } else if (nm.startsWith("#", index)) {
            index++;
            radix = 16;
        } else if (nm.startsWith("0", index) && nm.length() > index + 1) {
            index++;
            radix = 8;
        }
        if (nm.startsWith(LanguageTag.SEP, index) || nm.startsWith("+", index)) {
            throw new NumberFormatException("Sign character in wrong position");
        }
        try {
            Long result = valueOf(nm.substring(index), radix);
            return negative ? valueOf(-result.longValue()) : result;
        } catch (NumberFormatException e) {
            if (negative) {
                constant = LanguageTag.SEP + nm.substring(index);
            } else {
                constant = nm.substring(index);
            }
            return valueOf(constant, radix);
        }
    }

    @Deprecated(since = "9")
    public Long(long value) {
        this.value = value;
    }

    @Deprecated(since = "9")
    public Long(String s) throws NumberFormatException {
        this.value = parseLong(s, 10);
    }

    @Override // java.lang.Number
    public byte byteValue() {
        return (byte) this.value;
    }

    @Override // java.lang.Number
    public short shortValue() {
        return (short) this.value;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) this.value;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public String toString() {
        return toString(this.value);
    }

    public int hashCode() {
        return hashCode(this.value);
    }

    public static int hashCode(long value) {
        return (int) ((value >>> 32) ^ value);
    }

    public boolean equals(Object obj) {
        return (obj instanceof Long) && this.value == ((Long) obj).longValue();
    }

    public static Long getLong(String nm) {
        return getLong(nm, (Long) null);
    }

    public static Long getLong(String nm, long val) {
        Long result = getLong(nm, (Long) null);
        return result == null ? valueOf(val) : result;
    }

    public static Long getLong(String nm, Long val) {
        String v = null;
        try {
            v = System.getProperty(nm);
        } catch (IllegalArgumentException | NullPointerException e) {
        }
        if (v != null) {
            try {
                return decode(v);
            } catch (NumberFormatException e2) {
            }
        }
        return val;
    }

    @Override // java.lang.Comparable
    public int compareTo(Long anotherLong) {
        return compare(this.value, anotherLong.value);
    }

    public static int compare(long x, long y) {
        if (x < y) {
            return -1;
        }
        return x == y ? 0 : 1;
    }

    public static int compareUnsigned(long x, long y) {
        return compare(x - Long.MIN_VALUE, Long.MIN_VALUE + y);
    }

    public static long divideUnsigned(long dividend, long divisor) {
        if (divisor >= 0) {
            long q = ((dividend >>> 1) / divisor) << 1;
            long r = dividend - (q * divisor);
            return (((~(r - divisor)) | r) >>> 63) + q;
        }
        return ((~(dividend - divisor)) & dividend) >>> 63;
    }

    public static long remainderUnsigned(long dividend, long divisor) {
        if (divisor >= 0) {
            long q = ((dividend >>> 1) / divisor) << 1;
            long r = dividend - (q * divisor);
            return r - (((~(r - divisor)) >> 63) & divisor);
        }
        long q2 = dividend - divisor;
        return dividend - ((((~q2) & dividend) >> 63) & divisor);
    }

    public static long highestOneBit(long i) {
        return ((-9223372036854775808) >>> numberOfLeadingZeros(i)) & i;
    }

    public static long lowestOneBit(long i) {
        return (-i) & i;
    }

    public static int numberOfLeadingZeros(long i) {
        int x = (int) (i >>> 32);
        if (x == 0) {
            return Integer.numberOfLeadingZeros((int) i) + 32;
        }
        return Integer.numberOfLeadingZeros(x);
    }

    public static int numberOfTrailingZeros(long i) {
        int x = (int) i;
        return x == 0 ? Integer.numberOfTrailingZeros((int) (i >>> 32)) + 32 : Integer.numberOfTrailingZeros(x);
    }

    public static int bitCount(long i) {
        long i2 = i - ((i >>> 1) & 6148914691236517205L);
        long i3 = (i2 & 3689348814741910323L) + (3689348814741910323L & (i2 >>> 2));
        long i4 = ((i3 >>> 4) + i3) & 1085102592571150095L;
        long i5 = i4 + (i4 >>> 8);
        long i6 = i5 + (i5 >>> 16);
        return ((int) (i6 + (i6 >>> 32))) & 127;
    }

    public static long rotateLeft(long i, int distance) {
        return (i << distance) | (i >>> (-distance));
    }

    public static long rotateRight(long i, int distance) {
        return (i >>> distance) | (i << (-distance));
    }

    public static long reverse(long i) {
        long i2 = ((i & 6148914691236517205L) << 1) | (6148914691236517205L & (i >>> 1));
        long i3 = ((i2 & 3689348814741910323L) << 2) | (3689348814741910323L & (i2 >>> 2));
        return reverseBytes(((i3 & 1085102592571150095L) << 4) | (1085102592571150095L & (i3 >>> 4)));
    }

    public static int signum(long i) {
        return (int) ((i >> 63) | ((-i) >>> 63));
    }

    public static long reverseBytes(long i) {
        long i2 = ((i & 71777214294589695L) << 8) | (71777214294589695L & (i >>> 8));
        return (i2 << 48) | ((i2 & 4294901760L) << 16) | (4294901760L & (i2 >>> 16)) | (i2 >>> 48);
    }

    public static long sum(long a, long b) {
        return a + b;
    }

    public static long max(long a, long b) {
        return Math.max(a, b);
    }

    public static long min(long a, long b) {
        return Math.min(a, b);
    }

    @Override // java.lang.constant.Constable
    public Optional<Long> describeConstable() {
        return Optional.of(this);
    }

    @Override // java.lang.constant.ConstantDesc
    public Long resolveConstantDesc(MethodHandles.Lookup lookup) {
        return this;
    }
}
