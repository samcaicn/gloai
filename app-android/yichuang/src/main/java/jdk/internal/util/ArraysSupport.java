package jdk.internal.util;

import java.util.Arrays;
import java.util.Collection;
import jdk.internal.misc.Unsafe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ArraysSupport {
    private static final boolean BIG_ENDIAN = false;
    public static final int SOFT_MAX_ARRAY_LENGTH = 2147483639;
    public static final int T_BOOLEAN = 4;
    public static final int T_BYTE = 8;
    public static final int T_CHAR = 5;
    public static final int T_DOUBLE = 7;
    public static final int T_FLOAT = 6;
    public static final int T_INT = 10;
    public static final int T_LONG = 11;
    public static final int T_SHORT = 9;
    static final Unsafe U = Unsafe.getUnsafe();
    public static final int LOG2_ARRAY_BOOLEAN_INDEX_SCALE = exactLog2(Unsafe.ARRAY_BOOLEAN_INDEX_SCALE);
    public static final int LOG2_ARRAY_BYTE_INDEX_SCALE = exactLog2(Unsafe.ARRAY_BYTE_INDEX_SCALE);
    public static final int LOG2_ARRAY_CHAR_INDEX_SCALE = exactLog2(Unsafe.ARRAY_CHAR_INDEX_SCALE);
    public static final int LOG2_ARRAY_SHORT_INDEX_SCALE = exactLog2(Unsafe.ARRAY_SHORT_INDEX_SCALE);
    public static final int LOG2_ARRAY_INT_INDEX_SCALE = exactLog2(Unsafe.ARRAY_INT_INDEX_SCALE);
    public static final int LOG2_ARRAY_LONG_INDEX_SCALE = exactLog2(Unsafe.ARRAY_LONG_INDEX_SCALE);
    public static final int LOG2_ARRAY_FLOAT_INDEX_SCALE = exactLog2(Unsafe.ARRAY_FLOAT_INDEX_SCALE);
    public static final int LOG2_ARRAY_DOUBLE_INDEX_SCALE = exactLog2(Unsafe.ARRAY_DOUBLE_INDEX_SCALE);
    private static final int LOG2_BYTE_BIT_SIZE = exactLog2(8);

    private static int exactLog2(int scale) {
        if (((scale - 1) & scale) != 0) {
            throw new Error("data type scale not a power of two");
        }
        return Integer.numberOfTrailingZeros(scale);
    }

    private ArraysSupport() {
    }

    public static int vectorizedMismatch(Object a, long aOffset, Object b, long bOffset, int length, int log2ArrayIndexScale) {
        int log2ValuesPerWidth = LOG2_ARRAY_LONG_INDEX_SCALE - log2ArrayIndexScale;
        int wi = 0;
        while (wi < (length >> log2ValuesPerWidth)) {
            long bi = wi << LOG2_ARRAY_LONG_INDEX_SCALE;
            long av = U.getLongUnaligned(a, aOffset + bi);
            long bv = U.getLongUnaligned(b, bOffset + bi);
            if (av == bv) {
                wi++;
            } else {
                long x = av ^ bv;
                int o = Long.numberOfTrailingZeros(x) >> (LOG2_BYTE_BIT_SIZE + log2ArrayIndexScale);
                return (wi << log2ValuesPerWidth) + o;
            }
        }
        int tail = length - (wi << log2ValuesPerWidth);
        if (log2ArrayIndexScale < LOG2_ARRAY_INT_INDEX_SCALE) {
            int wordTail = 1 << (LOG2_ARRAY_INT_INDEX_SCALE - log2ArrayIndexScale);
            if (tail >= wordTail) {
                long bi2 = wi << LOG2_ARRAY_LONG_INDEX_SCALE;
                int av2 = U.getIntUnaligned(a, aOffset + bi2);
                int bv2 = U.getIntUnaligned(b, bOffset + bi2);
                if (av2 != bv2) {
                    int x2 = av2 ^ bv2;
                    int o2 = Integer.numberOfTrailingZeros(x2) >> (LOG2_BYTE_BIT_SIZE + log2ArrayIndexScale);
                    return (wi << log2ValuesPerWidth) + o2;
                }
                tail -= wordTail;
            }
            return ~tail;
        }
        return ~tail;
    }

    public static int vectorizedHashCode(Object array, int fromIndex, int length, int initialValue, int basicType) {
        switch (basicType) {
            case 4:
                return signedHashCode(initialValue, (byte[]) array, fromIndex, length);
            case 5:
                if (array instanceof byte[]) {
                    return utf16hashCode(initialValue, (byte[]) array, fromIndex, length);
                }
                return hashCode(initialValue, (char[]) array, fromIndex, length);
            case 6:
            case 7:
            default:
                throw new IllegalArgumentException("unrecognized basic type: " + basicType);
            case 8:
                return hashCode(initialValue, (byte[]) array, fromIndex, length);
            case 9:
                return hashCode(initialValue, (short[]) array, fromIndex, length);
            case 10:
                return hashCode(initialValue, (int[]) array, fromIndex, length);
        }
    }

    private static int signedHashCode(int result, byte[] a, int fromIndex, int length) {
        int end = fromIndex + length;
        for (int i = fromIndex; i < end; i++) {
            result = (result * 31) + (a[i] & Character.DIRECTIONALITY_UNDEFINED);
        }
        return result;
    }

    private static int hashCode(int result, byte[] a, int fromIndex, int length) {
        int end = fromIndex + length;
        for (int i = fromIndex; i < end; i++) {
            result = (result * 31) + a[i];
        }
        return result;
    }

    private static int hashCode(int result, char[] a, int fromIndex, int length) {
        int end = fromIndex + length;
        for (int i = fromIndex; i < end; i++) {
            result = (result * 31) + a[i];
        }
        return result;
    }

    private static int hashCode(int result, short[] a, int fromIndex, int length) {
        int end = fromIndex + length;
        for (int i = fromIndex; i < end; i++) {
            result = (result * 31) + a[i];
        }
        return result;
    }

    private static int hashCode(int result, int[] a, int fromIndex, int length) {
        int end = fromIndex + length;
        for (int i = fromIndex; i < end; i++) {
            result = (result * 31) + a[i];
        }
        return result;
    }

    public static int utf16hashCode(int result, byte[] value, int fromIndex, int length) {
        int end = fromIndex + length;
        for (int i = fromIndex; i < end; i++) {
            result = (result * 31) + StringUTF16.getChar(value, i);
        }
        return result;
    }

    public static int mismatch(boolean[] a, boolean[] b, int length) {
        int i = 0;
        if (length > 7) {
            if (a[0] != b[0]) {
                return 0;
            }
            int i2 = vectorizedMismatch(a, Unsafe.ARRAY_BOOLEAN_BASE_OFFSET, b, Unsafe.ARRAY_BOOLEAN_BASE_OFFSET, length, LOG2_ARRAY_BOOLEAN_INDEX_SCALE);
            if (i2 >= 0) {
                return i2;
            }
            i = length - (~i2);
        }
        while (i < length) {
            if (a[i] == b[i]) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static int mismatch(boolean[] a, int aFromIndex, boolean[] b, int bFromIndex, int length) {
        int i = 0;
        if (length > 7) {
            if (a[aFromIndex] != b[bFromIndex]) {
                return 0;
            }
            int aOffset = Unsafe.ARRAY_BOOLEAN_BASE_OFFSET + aFromIndex;
            int bOffset = Unsafe.ARRAY_BOOLEAN_BASE_OFFSET + bFromIndex;
            int i2 = vectorizedMismatch(a, aOffset, b, bOffset, length, LOG2_ARRAY_BOOLEAN_INDEX_SCALE);
            if (i2 >= 0) {
                return i2;
            }
            i = length - (~i2);
        }
        while (i < length) {
            if (a[aFromIndex + i] == b[bFromIndex + i]) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static int mismatch(byte[] a, byte[] b, int length) {
        int i = 0;
        if (length > 7) {
            if (a[0] != b[0]) {
                return 0;
            }
            int i2 = vectorizedMismatch(a, Unsafe.ARRAY_BYTE_BASE_OFFSET, b, Unsafe.ARRAY_BYTE_BASE_OFFSET, length, LOG2_ARRAY_BYTE_INDEX_SCALE);
            if (i2 >= 0) {
                return i2;
            }
            i = length - (~i2);
        }
        while (i < length) {
            if (a[i] == b[i]) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static int mismatch(byte[] a, int aFromIndex, byte[] b, int bFromIndex, int length) {
        int i = 0;
        if (length > 7) {
            if (a[aFromIndex] != b[bFromIndex]) {
                return 0;
            }
            int aOffset = Unsafe.ARRAY_BYTE_BASE_OFFSET + aFromIndex;
            int bOffset = Unsafe.ARRAY_BYTE_BASE_OFFSET + bFromIndex;
            int i2 = vectorizedMismatch(a, aOffset, b, bOffset, length, LOG2_ARRAY_BYTE_INDEX_SCALE);
            if (i2 >= 0) {
                return i2;
            }
            i = length - (~i2);
        }
        while (i < length) {
            if (a[aFromIndex + i] == b[bFromIndex + i]) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static int mismatch(char[] a, char[] b, int length) {
        int i = 0;
        if (length > 3) {
            if (a[0] != b[0]) {
                return 0;
            }
            int i2 = vectorizedMismatch(a, Unsafe.ARRAY_CHAR_BASE_OFFSET, b, Unsafe.ARRAY_CHAR_BASE_OFFSET, length, LOG2_ARRAY_CHAR_INDEX_SCALE);
            if (i2 >= 0) {
                return i2;
            }
            i = length - (~i2);
        }
        while (i < length) {
            if (a[i] == b[i]) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static int mismatch(char[] a, int aFromIndex, char[] b, int bFromIndex, int length) {
        int i = 0;
        if (length > 3) {
            if (a[aFromIndex] != b[bFromIndex]) {
                return 0;
            }
            int aOffset = Unsafe.ARRAY_CHAR_BASE_OFFSET + (aFromIndex << LOG2_ARRAY_CHAR_INDEX_SCALE);
            int bOffset = Unsafe.ARRAY_CHAR_BASE_OFFSET + (bFromIndex << LOG2_ARRAY_CHAR_INDEX_SCALE);
            int i2 = vectorizedMismatch(a, aOffset, b, bOffset, length, LOG2_ARRAY_CHAR_INDEX_SCALE);
            if (i2 >= 0) {
                return i2;
            }
            i = length - (~i2);
        }
        while (i < length) {
            if (a[aFromIndex + i] == b[bFromIndex + i]) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static int mismatch(short[] a, short[] b, int length) {
        int i = 0;
        if (length > 3) {
            if (a[0] != b[0]) {
                return 0;
            }
            int i2 = vectorizedMismatch(a, Unsafe.ARRAY_SHORT_BASE_OFFSET, b, Unsafe.ARRAY_SHORT_BASE_OFFSET, length, LOG2_ARRAY_SHORT_INDEX_SCALE);
            if (i2 >= 0) {
                return i2;
            }
            i = length - (~i2);
        }
        while (i < length) {
            if (a[i] == b[i]) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static int mismatch(short[] a, int aFromIndex, short[] b, int bFromIndex, int length) {
        int i = 0;
        if (length > 3) {
            if (a[aFromIndex] != b[bFromIndex]) {
                return 0;
            }
            int aOffset = Unsafe.ARRAY_SHORT_BASE_OFFSET + (aFromIndex << LOG2_ARRAY_SHORT_INDEX_SCALE);
            int bOffset = Unsafe.ARRAY_SHORT_BASE_OFFSET + (bFromIndex << LOG2_ARRAY_SHORT_INDEX_SCALE);
            int i2 = vectorizedMismatch(a, aOffset, b, bOffset, length, LOG2_ARRAY_SHORT_INDEX_SCALE);
            if (i2 >= 0) {
                return i2;
            }
            i = length - (~i2);
        }
        while (i < length) {
            if (a[aFromIndex + i] == b[bFromIndex + i]) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static int mismatch(int[] a, int[] b, int length) {
        int i = 0;
        if (length > 1) {
            if (a[0] != b[0]) {
                return 0;
            }
            int i2 = vectorizedMismatch(a, Unsafe.ARRAY_INT_BASE_OFFSET, b, Unsafe.ARRAY_INT_BASE_OFFSET, length, LOG2_ARRAY_INT_INDEX_SCALE);
            if (i2 >= 0) {
                return i2;
            }
            i = length - (~i2);
        }
        while (i < length) {
            if (a[i] == b[i]) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static int mismatch(int[] a, int aFromIndex, int[] b, int bFromIndex, int length) {
        int i = 0;
        if (length > 1) {
            if (a[aFromIndex] != b[bFromIndex]) {
                return 0;
            }
            int aOffset = Unsafe.ARRAY_INT_BASE_OFFSET + (aFromIndex << LOG2_ARRAY_INT_INDEX_SCALE);
            int bOffset = Unsafe.ARRAY_INT_BASE_OFFSET + (bFromIndex << LOG2_ARRAY_INT_INDEX_SCALE);
            int i2 = vectorizedMismatch(a, aOffset, b, bOffset, length, LOG2_ARRAY_INT_INDEX_SCALE);
            if (i2 >= 0) {
                return i2;
            }
            i = length - (~i2);
        }
        while (i < length) {
            if (a[aFromIndex + i] == b[bFromIndex + i]) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static int mismatch(float[] a, float[] b, int length) {
        return mismatch(a, 0, b, 0, length);
    }

    public static int mismatch(float[] a, int aFromIndex, float[] b, int bFromIndex, int length) {
        int i = 0;
        if (length > 1) {
            if (Float.floatToRawIntBits(a[aFromIndex]) == Float.floatToRawIntBits(b[bFromIndex])) {
                int aOffset = Unsafe.ARRAY_FLOAT_BASE_OFFSET + (aFromIndex << LOG2_ARRAY_FLOAT_INDEX_SCALE);
                int bOffset = Unsafe.ARRAY_FLOAT_BASE_OFFSET + (bFromIndex << LOG2_ARRAY_FLOAT_INDEX_SCALE);
                i = vectorizedMismatch(a, aOffset, b, bOffset, length, LOG2_ARRAY_FLOAT_INDEX_SCALE);
            }
            if (i < 0) {
                i = length - (~i);
            } else {
                if (!Float.isNaN(a[aFromIndex + i]) || !Float.isNaN(b[bFromIndex + i])) {
                    return i;
                }
                i++;
            }
        }
        while (i < length) {
            if (Float.floatToIntBits(a[aFromIndex + i]) == Float.floatToIntBits(b[bFromIndex + i])) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static int mismatch(long[] a, long[] b, int length) {
        if (length == 0) {
            return -1;
        }
        if (a[0] != b[0]) {
            return 0;
        }
        int i = vectorizedMismatch(a, Unsafe.ARRAY_LONG_BASE_OFFSET, b, Unsafe.ARRAY_LONG_BASE_OFFSET, length, LOG2_ARRAY_LONG_INDEX_SCALE);
        if (i >= 0) {
            return i;
        }
        return -1;
    }

    public static int mismatch(long[] a, int aFromIndex, long[] b, int bFromIndex, int length) {
        if (length == 0) {
            return -1;
        }
        if (a[aFromIndex] != b[bFromIndex]) {
            return 0;
        }
        int aOffset = Unsafe.ARRAY_LONG_BASE_OFFSET + (aFromIndex << LOG2_ARRAY_LONG_INDEX_SCALE);
        int bOffset = Unsafe.ARRAY_LONG_BASE_OFFSET + (bFromIndex << LOG2_ARRAY_LONG_INDEX_SCALE);
        int i = vectorizedMismatch(a, aOffset, b, bOffset, length, LOG2_ARRAY_LONG_INDEX_SCALE);
        if (i >= 0) {
            return i;
        }
        return -1;
    }

    public static int mismatch(double[] a, double[] b, int length) {
        return mismatch(a, 0, b, 0, length);
    }

    public static int mismatch(double[] a, int aFromIndex, double[] b, int bFromIndex, int length) {
        if (length == 0) {
            return -1;
        }
        int i = 0;
        if (Double.doubleToRawLongBits(a[aFromIndex]) == Double.doubleToRawLongBits(b[bFromIndex])) {
            int aOffset = Unsafe.ARRAY_DOUBLE_BASE_OFFSET + (aFromIndex << LOG2_ARRAY_DOUBLE_INDEX_SCALE);
            int bOffset = Unsafe.ARRAY_DOUBLE_BASE_OFFSET + (bFromIndex << LOG2_ARRAY_DOUBLE_INDEX_SCALE);
            i = vectorizedMismatch(a, aOffset, b, bOffset, length, LOG2_ARRAY_DOUBLE_INDEX_SCALE);
        }
        if (i >= 0) {
            if (!Double.isNaN(a[aFromIndex + i]) || !Double.isNaN(b[bFromIndex + i])) {
                return i;
            }
            for (int i2 = i + 1; i2 < length; i2++) {
                if (Double.doubleToLongBits(a[aFromIndex + i2]) != Double.doubleToLongBits(b[bFromIndex + i2])) {
                    return i2;
                }
            }
        }
        return -1;
    }

    public static int newLength(int oldLength, int minGrowth, int prefGrowth) {
        int prefLength = Math.max(minGrowth, prefGrowth) + oldLength;
        if (prefLength > 0 && prefLength <= 2147483639) {
            return prefLength;
        }
        return hugeLength(oldLength, minGrowth);
    }

    private static int hugeLength(int oldLength, int minGrowth) {
        int minLength = oldLength + minGrowth;
        if (minLength < 0) {
            throw new OutOfMemoryError("Required array length " + oldLength + " + " + minGrowth + " is too large");
        }
        if (minLength <= 2147483639) {
            return SOFT_MAX_ARRAY_LENGTH;
        }
        return minLength;
    }

    public static <T> T[] reverse(T[] a) {
        int limit = a.length / 2;
        int i = 0;
        int j = a.length - 1;
        while (i < limit) {
            T t = a[i];
            a[i] = a[j];
            a[j] = t;
            i++;
            j--;
        }
        return a;
    }

    public static <T> T[] toArrayReversed(Collection<?> collection, T[] tArr) {
        T[] tArr2 = (T[]) reverse(collection.toArray(Arrays.copyOfRange(tArr, 0, 0)));
        if (tArr2.length <= tArr.length) {
            System.arraycopy(tArr2, 0, tArr, 0, tArr2.length);
            if (tArr.length > tArr2.length) {
                tArr[tArr2.length] = null;
            }
            return tArr;
        }
        return tArr2;
    }
}
