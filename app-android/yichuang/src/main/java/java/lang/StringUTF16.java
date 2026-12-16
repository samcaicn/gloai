package java.lang;

import java.util.Arrays;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class StringUTF16 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int HI_BYTE_SHIFT = 0;
    static final int LO_BYTE_SHIFT = 8;
    static final int MAX_LENGTH = 1073741823;

    public static byte[] newBytesFor(int len) {
        if (len < 0) {
            throw new NegativeArraySizeException();
        }
        if (len > MAX_LENGTH) {
            throw new OutOfMemoryError("UTF16 String size is " + len + ", should be less than " + MAX_LENGTH);
        }
        return new byte[len << 1];
    }

    static void putChar(byte[] val, int index, int c) {
        int index2 = index << 1;
        val[index2] = (byte) (c >> 0);
        val[index2 + 1] = (byte) (c >> 8);
    }

    public static char getChar(byte[] val, int index) {
        int index2 = index << 1;
        return (char) (((val[index2] & 255) << 0) | ((val[index2 + 1] & Character.DIRECTIONALITY_UNDEFINED) << 8));
    }

    static char getChar(String val, int index) {
        return val.charAt(index);
    }

    public static int length(byte[] value) {
        return value.length >> 1;
    }

    public static int length(String value) {
        return value.length();
    }

    private static int codePointAt(byte[] value, int index, int end, boolean checked) {
        int index2;
        if (checked) {
            checkIndex(index, value);
        }
        char c1 = getChar(value, index);
        if (Character.isHighSurrogate(c1) && (index2 = index + 1) < end) {
            if (checked) {
                checkIndex(index2, value);
            }
            char c2 = getChar(value, index2);
            if (Character.isLowSurrogate(c2)) {
                return Character.toCodePoint(c1, c2);
            }
        }
        return c1;
    }

    public static int codePointAt(byte[] value, int index, int end) {
        return codePointAt(value, index, end, $assertionsDisabled);
    }

    private static int codePointBefore(byte[] value, int index, boolean checked) {
        int index2 = index - 1;
        if (checked) {
            checkIndex(index2, value);
        }
        char c2 = getChar(value, index2);
        if (Character.isLowSurrogate(c2) && index2 > 0) {
            int index3 = index2 - 1;
            if (checked) {
                checkIndex(index3, value);
            }
            char c1 = getChar(value, index3);
            if (Character.isHighSurrogate(c1)) {
                return Character.toCodePoint(c1, c2);
            }
        }
        return c2;
    }

    public static int codePointBefore(byte[] value, int index) {
        return codePointBefore(value, index, $assertionsDisabled);
    }

    private static int codePointCount(byte[] value, int beginIndex, int endIndex, boolean checked) {
        int count = endIndex - beginIndex;
        int i = beginIndex;
        if (checked && i < endIndex) {
            checkBoundsBeginEnd(i, endIndex, value);
        }
        while (i < endIndex - 1) {
            int i2 = i + 1;
            if (!Character.isHighSurrogate(getChar(value, i)) || !Character.isLowSurrogate(getChar(value, i2))) {
                i = i2;
            } else {
                count--;
                i = i2 + 1;
            }
        }
        return count;
    }

    public static int codePointCount(byte[] value, int beginIndex, int endIndex) {
        return codePointCount(value, beginIndex, endIndex, $assertionsDisabled);
    }

    public static char[] toChars(byte[] value) {
        char[] dst = new char[value.length >> 1];
        getChars(value, 0, dst.length, dst, 0);
        return dst;
    }

    public static byte[] toBytes(char[] value, int off, int len) {
        byte[] val = newBytesFor(len);
        for (int i = 0; i < len; i++) {
            putChar(val, i, value[off]);
            off++;
        }
        return val;
    }

    public static byte[] compress(char[] val, int off, int len) {
        byte[] ret = new byte[len];
        if (compress(val, off, ret, 0, len) == len) {
            return ret;
        }
        return null;
    }

    public static byte[] compress(byte[] val, int off, int len) {
        byte[] ret = new byte[len];
        if (compress(val, off, ret, 0, len) == len) {
            return ret;
        }
        return null;
    }

    public static int compress(char[] src, int srcOff, byte[] dst, int dstOff, int len) {
        for (int i = 0; i < len; i++) {
            char c = src[srcOff];
            if (c > 255) {
                return 0;
            }
            dst[dstOff] = (byte) c;
            srcOff++;
            dstOff++;
        }
        return len;
    }

    public static int compress(byte[] src, int srcOff, byte[] dst, int dstOff, int len) {
        checkBoundsOffCount(srcOff, len, src);
        for (int i = 0; i < len; i++) {
            char c = getChar(src, srcOff);
            if (c > 255) {
                return 0;
            }
            dst[dstOff] = (byte) c;
            srcOff++;
            dstOff++;
        }
        return len;
    }

    public static byte[] toBytes(int[] val, int index, int len) {
        int end = index + len;
        int n = len;
        for (int i = index; i < end; i++) {
            int cp = val[i];
            if (!Character.isBmpCodePoint(cp)) {
                if (Character.isValidCodePoint(cp)) {
                    n++;
                } else {
                    throw new IllegalArgumentException(Integer.toString(cp));
                }
            }
        }
        byte[] buf = newBytesFor(n);
        int i2 = index;
        int j = 0;
        while (i2 < end) {
            int cp2 = val[i2];
            if (Character.isBmpCodePoint(cp2)) {
                putChar(buf, j, cp2);
            } else {
                int j2 = j + 1;
                putChar(buf, j, Character.highSurrogate(cp2));
                putChar(buf, j2, Character.lowSurrogate(cp2));
                j = j2;
            }
            i2++;
            j++;
        }
        return buf;
    }

    public static byte[] toBytes(char c) {
        byte[] result = new byte[2];
        putChar(result, 0, c);
        return result;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] toBytesSupplementary(int cp) {
        byte[] result = new byte[4];
        putChar(result, 0, Character.highSurrogate(cp));
        putChar(result, 1, Character.lowSurrogate(cp));
        return result;
    }

    public static void getChars(byte[] value, int srcBegin, int srcEnd, char[] dst, int dstBegin) {
        if (srcBegin < srcEnd) {
            checkBoundsOffCount(srcBegin, srcEnd - srcBegin, value);
        }
        int i = srcBegin;
        while (i < srcEnd) {
            dst[dstBegin] = getChar(value, i);
            i++;
            dstBegin++;
        }
    }

    public static void getBytes(byte[] value, int srcBegin, int srcEnd, byte[] dst, int dstBegin) {
        int srcEnd2 = srcEnd << 1;
        int i = (srcBegin << 1) + 0;
        while (i < srcEnd2) {
            dst[dstBegin] = value[i];
            i += 2;
            dstBegin++;
        }
    }

    public static boolean equals(byte[] value, byte[] other) {
        if (value.length != other.length) {
            return $assertionsDisabled;
        }
        int len = value.length >> 1;
        for (int i = 0; i < len; i++) {
            if (getChar(value, i) != getChar(other, i)) {
                return $assertionsDisabled;
            }
        }
        return true;
    }

    public static int compareTo(byte[] value, byte[] other) {
        int len1 = length(value);
        int len2 = length(other);
        return compareValues(value, other, len1, len2);
    }

    public static int compareTo(byte[] value, byte[] other, int len1, int len2) {
        checkOffset(len1, value);
        checkOffset(len2, other);
        return compareValues(value, other, len1, len2);
    }

    private static int compareValues(byte[] value, byte[] other, int len1, int len2) {
        int lim = Math.min(len1, len2);
        for (int k = 0; k < lim; k++) {
            char c1 = getChar(value, k);
            char c2 = getChar(other, k);
            if (c1 != c2) {
                return c1 - c2;
            }
        }
        int k2 = len1 - len2;
        return k2;
    }

    public static int compareToLatin1(byte[] value, byte[] other) {
        return -StringLatin1.compareToUTF16(other, value);
    }

    public static int compareToLatin1(byte[] value, byte[] other, int len1, int len2) {
        return -StringLatin1.compareToUTF16(other, value, len2, len1);
    }

    public static int compareToCI(byte[] value, byte[] other) {
        char c1;
        char c2;
        char c12;
        char c22;
        int len1 = length(value);
        int len2 = length(other);
        int lim = Math.min(len1, len2);
        for (int k = 0; k < lim; k++) {
            char c13 = getChar(value, k);
            char c23 = getChar(other, k);
            if (c13 != c23 && (c1 = Character.toUpperCase(c13)) != (c2 = Character.toUpperCase(c23)) && (c12 = Character.toLowerCase(c1)) != (c22 = Character.toLowerCase(c2))) {
                return c12 - c22;
            }
        }
        int k2 = len1 - len2;
        return k2;
    }

    public static int compareToCI_Latin1(byte[] value, byte[] other) {
        return -StringLatin1.compareToCI_UTF16(other, value);
    }

    public static int hashCode(byte[] value) {
        int h = 0;
        int length = value.length >> 1;
        for (int i = 0; i < length; i++) {
            h = (h * 31) + getChar(value, i);
        }
        return h;
    }

    public static int indexOf(byte[] value, int ch, int fromIndex) {
        int max = value.length >> 1;
        if (fromIndex < 0) {
            fromIndex = 0;
        } else if (fromIndex >= max) {
            return -1;
        }
        if (ch < 65536) {
            return indexOfChar(value, ch, fromIndex, max);
        }
        return indexOfSupplementary(value, ch, fromIndex, max);
    }

    public static int indexOf(byte[] value, int valueCount, String str, int strCount, int fromIndex) {
        checkBoundsBeginEnd(fromIndex, valueCount, value);
        String.checkBoundsBeginEnd(0, strCount, str.length());
        return indexOfUnsafe(value, valueCount, str, strCount, fromIndex);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        if (r2 > r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0021, code lost:
    
        r3 = r2 + 1;
        r4 = (r3 + r11) - 1;
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r3 >= r4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (getChar(r8, r3) != r10.charAt(r5)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r3 = r3 + 1;
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if (r3 != r4) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003c, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (getChar(r8, r2) != r0) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r2 > r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (getChar(r8, r2) == r0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int indexOfUnsafe(byte[] r8, int r9, java.lang.String r10, int r11, int r12) {
        /*
            r0 = 0
            char r0 = r10.charAt(r0)
            int r1 = r9 - r11
            r2 = r12
        Lc:
            if (r2 > r1) goto L3f
            char r3 = getChar(r8, r2)
            if (r3 == r0) goto L1f
        L14:
            int r2 = r2 + 1
            if (r2 > r1) goto L1f
            char r3 = getChar(r8, r2)
            if (r3 == r0) goto L1f
            goto L14
        L1f:
            if (r2 > r1) goto L3c
            int r3 = r2 + 1
            int r4 = r3 + r11
            int r4 = r4 + (-1)
            r5 = 1
        L28:
            if (r3 >= r4) goto L39
            char r6 = getChar(r8, r3)
            char r7 = r10.charAt(r5)
            if (r6 != r7) goto L39
            int r3 = r3 + 1
            int r5 = r5 + 1
            goto L28
        L39:
            if (r3 != r4) goto L3c
            return r2
        L3c:
            int r2 = r2 + 1
            goto Lc
        L3f:
            r2 = -1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: java.lang.StringUTF16.indexOfUnsafe(byte[], int, java.lang.String, int, int):int");
    }

    public static int indexOfLatin1(byte[] src, int srcCount, String tgt, int tgtCount, int fromIndex) {
        checkBoundsBeginEnd(fromIndex, srcCount, src);
        String.checkBoundsBeginEnd(0, tgtCount, tgt.length());
        return indexOfLatin1Unsafe(src, srcCount, tgt, tgtCount, fromIndex);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        if (r2 > r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0021, code lost:
    
        r3 = r2 + 1;
        r4 = (r3 + r11) - 1;
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r3 >= r4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (getChar(r8, r3) != r10.charAt(r5)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r3 = r3 + 1;
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if (r3 != r4) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003c, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (getChar(r8, r2) != r0) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r2 > r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (getChar(r8, r2) == r0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int indexOfLatin1Unsafe(byte[] r8, int r9, java.lang.String r10, int r11, int r12) {
        /*
            r0 = 0
            char r0 = r10.charAt(r0)
            int r1 = r9 - r11
            r2 = r12
        Lc:
            if (r2 > r1) goto L3f
            char r3 = getChar(r8, r2)
            if (r3 == r0) goto L1f
        L14:
            int r2 = r2 + 1
            if (r2 > r1) goto L1f
            char r3 = getChar(r8, r2)
            if (r3 == r0) goto L1f
            goto L14
        L1f:
            if (r2 > r1) goto L3c
            int r3 = r2 + 1
            int r4 = r3 + r11
            int r4 = r4 + (-1)
            r5 = 1
        L28:
            if (r3 >= r4) goto L39
            char r6 = getChar(r8, r3)
            char r7 = r10.charAt(r5)
            if (r6 != r7) goto L39
            int r3 = r3 + 1
            int r5 = r5 + 1
            goto L28
        L39:
            if (r3 != r4) goto L3c
            return r2
        L3c:
            int r2 = r2 + 1
            goto Lc
        L3f:
            r2 = -1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: java.lang.StringUTF16.indexOfLatin1Unsafe(byte[], int, java.lang.String, int, int):int");
    }

    private static int indexOfChar(byte[] value, int ch, int fromIndex, int max) {
        checkBoundsBeginEnd(fromIndex, max, value);
        return indexOfCharUnsafe(value, ch, fromIndex, max);
    }

    private static int indexOfCharUnsafe(byte[] value, int ch, int fromIndex, int max) {
        for (int i = fromIndex; i < max; i++) {
            if (getChar(value, i) == ch) {
                return i;
            }
        }
        return -1;
    }

    private static int indexOfSupplementary(byte[] value, int ch, int fromIndex, int max) {
        if (Character.isValidCodePoint(ch)) {
            char hi = Character.highSurrogate(ch);
            char lo = Character.lowSurrogate(ch);
            checkBoundsBeginEnd(fromIndex, max, value);
            for (int i = fromIndex; i < max - 1; i++) {
                if (getChar(value, i) == hi && getChar(value, i + 1) == lo) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    public static int lastIndexOf(byte[] src, int srcCount, String tgt, int tgtCount, int fromIndex) {
        int min = tgtCount - 1;
        int i = min + fromIndex;
        int strLastIndex = tgtCount - 1;
        String.checkIndex(strLastIndex, tgt.length());
        char strLastChar = tgt.charAt(strLastIndex);
        checkIndex(i, src);
        while (true) {
            if (i >= min && getChar(src, i) != strLastChar) {
                i--;
            } else {
                if (i < min) {
                    return -1;
                }
                int j = i - 1;
                int start = j - strLastIndex;
                int k = strLastIndex - 1;
                while (j > start) {
                    int j2 = j - 1;
                    int k2 = k - 1;
                    if (getChar(src, j) == tgt.charAt(k)) {
                        j = j2;
                        k = k2;
                    } else {
                        i--;
                    }
                }
                return start + 1;
            }
        }
    }

    public static int lastIndexOf(byte[] value, int ch, int fromIndex) {
        if (ch < 65536) {
            for (int i = Math.min(fromIndex, (value.length >> 1) - 1); i >= 0; i--) {
                if (getChar(value, i) == ch) {
                    return i;
                }
            }
            return -1;
        }
        int i2 = lastIndexOfSupplementary(value, ch, fromIndex);
        return i2;
    }

    private static int lastIndexOfSupplementary(byte[] value, int ch, int fromIndex) {
        if (Character.isValidCodePoint(ch)) {
            char hi = Character.highSurrogate(ch);
            char lo = Character.lowSurrogate(ch);
            for (int i = Math.min(fromIndex, (value.length >> 1) - 2); i >= 0; i--) {
                if (getChar(value, i) == hi && getChar(value, i + 1) == lo) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    public static String replace(byte[] value, char oldChar, char newChar) {
        byte[] val;
        int len = value.length >> 1;
        int i = -1;
        do {
            i++;
            if (i >= len) {
                break;
            }
        } while (getChar(value, i) != oldChar);
        if (i < len) {
            byte[] buf = new byte[value.length];
            for (int j = 0; j < i; j++) {
                putChar(buf, j, getChar(value, j));
            }
            while (i < len) {
                char c = getChar(value, i);
                putChar(buf, i, c == oldChar ? newChar : c);
                i++;
            }
            if (!StringLatin1.canEncode(oldChar) && StringLatin1.canEncode(newChar) && (val = compress(buf, 0, len)) != null) {
                return new String(val, (byte) 0);
            }
            return new String(buf, (byte) 1);
        }
        return null;
    }

    public static String trim(byte[] value) {
        int length = value.length >> 1;
        int len = length;
        int st = 0;
        while (st < len && getChar(value, st) <= ' ') {
            st++;
        }
        while (st < len && getChar(value, len - 1) <= ' ') {
            len--;
        }
        if (st > 0 || len < length) {
            return StringFactory.newStringFromUtf16Bytes(value, st << 1, len - st);
        }
        return null;
    }

    public static int indexOfNonWhitespace(String value) {
        int length = value.length();
        int left = 0;
        while (left < length) {
            int codepoint = value.codePointAt(left);
            if (codepoint != 32 && codepoint != 9 && !Character.isWhitespace(codepoint)) {
                break;
            }
            left += Character.charCount(codepoint);
        }
        return left;
    }

    public static int lastIndexOfNonWhitespace(String value) {
        int right = value.length();
        while (right > 0) {
            int codepoint = value.codePointBefore(right);
            if (codepoint != 32 && codepoint != 9 && !Character.isWhitespace(codepoint)) {
                break;
            }
            right -= Character.charCount(codepoint);
        }
        return right;
    }

    public static String strip(String value) {
        int length = value.length();
        int left = indexOfNonWhitespace(value);
        if (left == length) {
            return String.EMPTY;
        }
        int right = lastIndexOfNonWhitespace(value);
        if (left > 0 || right < length) {
            return newString(value, left, right - left);
        }
        return null;
    }

    public static String stripLeading(String value) {
        int length = value.length();
        int left = indexOfNonWhitespace(value);
        if (left == length) {
            return String.EMPTY;
        }
        if (left != 0) {
            return newString(value, left, length - left);
        }
        return null;
    }

    public static String stripTrailing(String value) {
        int length = value.length();
        int right = lastIndexOfNonWhitespace(value);
        if (right == 0) {
            return String.EMPTY;
        }
        if (right != length) {
            return newString(value, 0, right);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class LinesSpliterator implements Spliterator<String> {
        private final int fence;
        private int index;
        private String value;

        LinesSpliterator(String value) {
            this(value, 0, value.length());
        }

        LinesSpliterator(String value, int start, int length) {
            this.value = value;
            this.index = start;
            this.fence = start + length;
        }

        private int indexOfLineSeparator(int start) {
            for (int current = start; current < this.fence; current++) {
                char ch = StringUTF16.getChar(this.value, current);
                if (ch == '\n' || ch == '\r') {
                    return current;
                }
            }
            int current2 = this.fence;
            return current2;
        }

        private int skipLineSeparator(int start) {
            int next;
            if (start < this.fence) {
                if (StringUTF16.getChar(this.value, start) == '\r' && (next = start + 1) < this.fence && StringUTF16.getChar(this.value, next) == '\n') {
                    return next + 1;
                }
                return start + 1;
            }
            return this.fence;
        }

        private String next() {
            int start = this.index;
            int end = indexOfLineSeparator(start);
            this.index = skipLineSeparator(end);
            return StringUTF16.newString(this.value, start, end - start);
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super String> action) {
            if (action == null) {
                throw new NullPointerException("tryAdvance action missing");
            }
            if (this.index != this.fence) {
                action.accept(next());
                return true;
            }
            return StringUTF16.$assertionsDisabled;
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super String> action) {
            if (action == null) {
                throw new NullPointerException("forEachRemaining action missing");
            }
            while (this.index != this.fence) {
                action.accept(next());
            }
        }

        @Override // java.util.Spliterator
        public Spliterator<String> trySplit() {
            int half = (this.fence + this.index) >>> 1;
            int mid = skipLineSeparator(indexOfLineSeparator(half));
            if (mid < this.fence) {
                int start = this.index;
                this.index = mid;
                return new LinesSpliterator(this.value, start, mid - start);
            }
            return null;
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return (this.fence - this.index) + 1;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 1296;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Stream<String> lines(String value) {
        return StreamSupport.stream(new LinesSpliterator(value), $assertionsDisabled);
    }

    private static void putChars(byte[] val, int index, char[] str, int off, int end) {
        while (off < end) {
            putChar(val, index, str[off]);
            index++;
            off++;
        }
    }

    public static String newString(byte[] val, int index, int len) {
        return StringFactory.newStringFromUtf16Bytes(val, index << 1, len);
    }

    public static String newString(String val, int index, int len) {
        return val.substring(index, index + len);
    }

    public static void fillNull(byte[] val, int index, int end) {
        Arrays.fill(val, index << 1, end << 1, (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class CharsSpliterator implements Spliterator.OfInt {
        private final byte[] array;
        private final int cs;
        private final int fence;
        private int index;

        CharsSpliterator(byte[] array, int acs) {
            this(array, 0, array.length >> 1, acs);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public CharsSpliterator(byte[] array, int origin, int fence, int acs) {
            this.array = array;
            this.index = origin;
            this.fence = fence;
            this.cs = acs | 16 | 64 | 16384;
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
        public Spliterator.OfInt trySplit() {
            int lo = this.index;
            int mid = (this.fence + lo) >>> 1;
            if (lo >= mid) {
                return null;
            }
            byte[] bArr = this.array;
            this.index = mid;
            return new CharsSpliterator(bArr, lo, mid, this.cs);
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive
        public void forEachRemaining(IntConsumer action) {
            if (action == null) {
                throw new NullPointerException();
            }
            byte[] a = this.array;
            int length = a.length >> 1;
            int hi = this.fence;
            if (length >= hi) {
                int i = this.index;
                int i2 = i;
                if (i >= 0) {
                    this.index = hi;
                    if (i2 >= hi) {
                        return;
                    }
                    do {
                        action.accept(StringUTF16.charAt(a, i2));
                        i2++;
                    } while (i2 < hi);
                }
            }
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive
        public boolean tryAdvance(IntConsumer action) {
            if (action == null) {
                throw new NullPointerException();
            }
            int i = this.index;
            if (i >= 0 && i < this.fence) {
                action.accept(StringUTF16.charAt(this.array, i));
                this.index++;
                return true;
            }
            return StringUTF16.$assertionsDisabled;
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return this.fence - this.index;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return this.cs;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class CodePointsSpliterator implements Spliterator.OfInt {
        private final byte[] array;
        private final int cs;
        private final int fence;
        private int index;

        CodePointsSpliterator(byte[] array, int acs) {
            this(array, 0, array.length >> 1, acs);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public CodePointsSpliterator(byte[] array, int origin, int fence, int acs) {
            this.array = array;
            this.index = origin;
            this.fence = fence;
            this.cs = acs | 16;
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
        public Spliterator.OfInt trySplit() {
            int lo = this.index;
            int mid = (this.fence + lo) >>> 1;
            if (lo >= mid) {
                return null;
            }
            if (Character.isLowSurrogate(StringUTF16.charAt(this.array, mid))) {
                int midOneLess = mid - 1;
                if (Character.isHighSurrogate(StringUTF16.charAt(this.array, midOneLess))) {
                    if (lo >= midOneLess) {
                        return null;
                    }
                    byte[] bArr = this.array;
                    this.index = midOneLess;
                    return new CodePointsSpliterator(bArr, lo, midOneLess, this.cs);
                }
            }
            byte[] bArr2 = this.array;
            this.index = mid;
            return new CodePointsSpliterator(bArr2, lo, mid, this.cs);
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive
        public void forEachRemaining(IntConsumer action) {
            if (action == null) {
                throw new NullPointerException();
            }
            byte[] a = this.array;
            int length = a.length >> 1;
            int hi = this.fence;
            if (length >= hi) {
                int i = this.index;
                int i2 = i;
                if (i >= 0) {
                    this.index = hi;
                    if (i2 >= hi) {
                        return;
                    }
                    do {
                        i2 = advance(a, i2, hi, action);
                    } while (i2 < hi);
                }
            }
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive
        public boolean tryAdvance(IntConsumer action) {
            if (action == null) {
                throw new NullPointerException();
            }
            if (this.index >= 0 && this.index < this.fence) {
                this.index = advance(this.array, this.index, this.fence, action);
                return true;
            }
            return StringUTF16.$assertionsDisabled;
        }

        private static int advance(byte[] a, int i, int hi, IntConsumer action) {
            int i2 = i + 1;
            char c1 = StringUTF16.charAt(a, i);
            int cp = c1;
            if (Character.isHighSurrogate(c1) && i2 < hi) {
                char c2 = StringUTF16.charAt(a, i2);
                if (Character.isLowSurrogate(c2)) {
                    i2++;
                    cp = Character.toCodePoint(c1, c2);
                }
            }
            action.accept(cp);
            return i2;
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return this.fence - this.index;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return this.cs;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static class CharsSpliteratorForString implements Spliterator.OfInt {
        private final String array;
        private final int cs;
        private final int fence;
        private int index;

        /* JADX INFO: Access modifiers changed from: package-private */
        public CharsSpliteratorForString(String array, int acs) {
            this(array, 0, array.length(), acs);
        }

        CharsSpliteratorForString(String array, int origin, int fence, int acs) {
            this.array = array;
            this.index = origin;
            this.fence = fence;
            this.cs = acs | 16 | 64 | 16384;
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
        public Spliterator.OfInt trySplit() {
            int lo = this.index;
            int mid = (this.fence + lo) >>> 1;
            if (lo >= mid) {
                return null;
            }
            String str = this.array;
            this.index = mid;
            return new CharsSpliteratorForString(str, lo, mid, this.cs);
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive
        public void forEachRemaining(IntConsumer action) {
            if (action == null) {
                throw new NullPointerException();
            }
            String a = this.array;
            int length = a.length();
            int hi = this.fence;
            if (length >= hi) {
                int i = this.index;
                int i2 = i;
                if (i >= 0) {
                    this.index = hi;
                    if (i2 >= hi) {
                        return;
                    }
                    do {
                        action.accept(StringUTF16.charAt(a, i2));
                        i2++;
                    } while (i2 < hi);
                }
            }
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive
        public boolean tryAdvance(IntConsumer action) {
            if (action == null) {
                throw new NullPointerException();
            }
            int i = this.index;
            if (i >= 0 && i < this.fence) {
                action.accept(StringUTF16.charAt(this.array, i));
                this.index++;
                return true;
            }
            return StringUTF16.$assertionsDisabled;
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return this.fence - this.index;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return this.cs;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static class CodePointsSpliteratorForString implements Spliterator.OfInt {
        private final String array;
        private final int cs;
        private final int fence;
        private int index;

        /* JADX INFO: Access modifiers changed from: package-private */
        public CodePointsSpliteratorForString(String array, int acs) {
            this(array, 0, array.length(), acs);
        }

        CodePointsSpliteratorForString(String array, int origin, int fence, int acs) {
            this.array = array;
            this.index = origin;
            this.fence = fence;
            this.cs = acs | 16;
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
        public Spliterator.OfInt trySplit() {
            int lo = this.index;
            int mid = (this.fence + lo) >>> 1;
            if (lo >= mid) {
                return null;
            }
            if (Character.isLowSurrogate(StringUTF16.charAt(this.array, mid))) {
                int midOneLess = mid - 1;
                if (Character.isHighSurrogate(StringUTF16.charAt(this.array, midOneLess))) {
                    if (lo >= midOneLess) {
                        return null;
                    }
                    String str = this.array;
                    this.index = midOneLess;
                    return new CodePointsSpliteratorForString(str, lo, midOneLess, this.cs);
                }
            }
            String str2 = this.array;
            this.index = mid;
            return new CodePointsSpliteratorForString(str2, lo, mid, this.cs);
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive
        public void forEachRemaining(IntConsumer action) {
            if (action == null) {
                throw new NullPointerException();
            }
            String a = this.array;
            int length = a.length();
            int hi = this.fence;
            if (length >= hi) {
                int i = this.index;
                int i2 = i;
                if (i >= 0) {
                    this.index = hi;
                    if (i2 >= hi) {
                        return;
                    }
                    do {
                        i2 = advance(a, i2, hi, action);
                    } while (i2 < hi);
                }
            }
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive
        public boolean tryAdvance(IntConsumer action) {
            if (action == null) {
                throw new NullPointerException();
            }
            if (this.index >= 0 && this.index < this.fence) {
                this.index = advance(this.array, this.index, this.fence, action);
                return true;
            }
            return StringUTF16.$assertionsDisabled;
        }

        private static int advance(String a, int i, int hi, IntConsumer action) {
            int i2 = i + 1;
            char c1 = StringUTF16.charAt(a, i);
            int cp = c1;
            if (Character.isHighSurrogate(c1) && i2 < hi) {
                char c2 = StringUTF16.charAt(a, i2);
                if (Character.isLowSurrogate(c2)) {
                    i2++;
                    cp = Character.toCodePoint(c1, c2);
                }
            }
            action.accept(cp);
            return i2;
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return this.fence - this.index;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return this.cs;
        }
    }

    public static void putCharSB(byte[] val, int index, int c) {
        checkIndex(index, val);
        putChar(val, index, c);
    }

    public static void putCharsSB(byte[] val, int index, char[] ca, int off, int end) {
        checkBoundsBeginEnd(index, (index + end) - off, val);
        putChars(val, index, ca, off, end);
    }

    public static void putCharsSB(byte[] val, int index, CharSequence s, int off, int end) {
        checkBoundsBeginEnd(index, (index + end) - off, val);
        int i = off;
        while (i < end) {
            putChar(val, index, s.charAt(i));
            i++;
            index++;
        }
    }

    public static int codePointAtSB(byte[] val, int index, int end) {
        return codePointAt(val, index, end, true);
    }

    public static int codePointBeforeSB(byte[] val, int index) {
        return codePointBefore(val, index, true);
    }

    public static int codePointCountSB(byte[] val, int beginIndex, int endIndex) {
        return codePointCount(val, beginIndex, endIndex, true);
    }

    public static int getChars(int i, int begin, int end, byte[] value) {
        checkBoundsBeginEnd(begin, end, value);
        int pos = getChars(i, end, value);
        return pos;
    }

    public static int getChars(long l, int begin, int end, byte[] value) {
        checkBoundsBeginEnd(begin, end, value);
        int pos = getChars(l, end, value);
        return pos;
    }

    public static boolean contentEquals(byte[] v1, byte[] v2, int len) {
        checkBoundsOffCount(0, len, v2);
        for (int i = 0; i < len; i++) {
            if (((char) (v1[i] & Character.DIRECTIONALITY_UNDEFINED)) != getChar(v2, i)) {
                return $assertionsDisabled;
            }
        }
        return true;
    }

    public static boolean contentEquals(byte[] value, CharSequence cs, int len) {
        checkOffset(len, value);
        for (int i = 0; i < len; i++) {
            if (getChar(value, i) != cs.charAt(i)) {
                return $assertionsDisabled;
            }
        }
        return true;
    }

    public static int putCharsAt(byte[] value, int i, char c1, char c2, char c3, char c4) {
        int end = i + 4;
        checkBoundsBeginEnd(i, end, value);
        int i2 = i + 1;
        putChar(value, i, c1);
        int i3 = i2 + 1;
        putChar(value, i2, c2);
        int i4 = i3 + 1;
        putChar(value, i3, c3);
        int i5 = i4 + 1;
        putChar(value, i4, c4);
        return end;
    }

    public static int putCharsAt(byte[] value, int i, char c1, char c2, char c3, char c4, char c5) {
        int end = i + 5;
        checkBoundsBeginEnd(i, end, value);
        int i2 = i + 1;
        putChar(value, i, c1);
        int i3 = i2 + 1;
        putChar(value, i2, c2);
        int i4 = i3 + 1;
        putChar(value, i3, c3);
        int i5 = i4 + 1;
        putChar(value, i4, c4);
        int i6 = i5 + 1;
        putChar(value, i5, c5);
        return end;
    }

    public static char charAt(byte[] value, int index) {
        checkIndex(index, value);
        return getChar(value, index);
    }

    public static char charAt(String value, int index) {
        checkIndex(index, value);
        return getChar(value, index);
    }

    public static void reverse(byte[] val, int count) {
        checkOffset(count, val);
        int n = count - 1;
        boolean hasSurrogates = $assertionsDisabled;
        for (int j = (n - 1) >> 1; j >= 0; j--) {
            int k = n - j;
            char cj = getChar(val, j);
            char ck = getChar(val, k);
            putChar(val, j, ck);
            putChar(val, k, cj);
            if (Character.isSurrogate(cj) || Character.isSurrogate(ck)) {
                hasSurrogates = true;
            }
        }
        if (hasSurrogates) {
            reverseAllValidSurrogatePairs(val, count);
        }
    }

    private static void reverseAllValidSurrogatePairs(byte[] val, int count) {
        int i = 0;
        while (i < count - 1) {
            char c2 = getChar(val, i);
            if (Character.isLowSurrogate(c2)) {
                char c1 = getChar(val, i + 1);
                if (Character.isHighSurrogate(c1)) {
                    int i2 = i + 1;
                    putChar(val, i, c1);
                    putChar(val, i2, c2);
                    i = i2;
                }
            }
            i++;
        }
    }

    public static void inflate(byte[] src, int srcOff, byte[] dst, int dstOff, int len) {
        checkBoundsOffCount(dstOff, len, dst);
        int i = 0;
        while (i < len) {
            putChar(dst, dstOff, src[srcOff] & 255);
            i++;
            dstOff++;
            srcOff++;
        }
    }

    public static int lastIndexOfLatin1(byte[] src, int srcCount, String tgt, int tgtCount, int fromIndex) {
        int min = tgtCount - 1;
        int i = min + fromIndex;
        int strLastIndex = tgtCount - 1;
        char strLastChar = tgt.charAt(strLastIndex);
        checkIndex(i, src);
        while (true) {
            if (i >= min && getChar(src, i) != strLastChar) {
                i--;
            } else {
                if (i < min) {
                    return -1;
                }
                int j = i - 1;
                int start = j - strLastIndex;
                int k = strLastIndex - 1;
                while (j > start) {
                    int j2 = j - 1;
                    int k2 = k - 1;
                    if (getChar(src, j) == tgt.charAt(k)) {
                        j = j2;
                        k = k2;
                    } else {
                        i--;
                    }
                }
                return start + 1;
            }
        }
    }

    static int getChars(int i, int index, byte[] buf) {
        int charPos = index;
        boolean negative = i < 0 ? true : $assertionsDisabled;
        if (!negative) {
            i = -i;
        }
        while (i <= -100) {
            int q = i / 100;
            int r = (q * 100) - i;
            i = q;
            int charPos2 = charPos - 1;
            putChar(buf, charPos2, Integer.DigitOnes[r]);
            charPos = charPos2 - 1;
            putChar(buf, charPos, Integer.DigitTens[r]);
        }
        int q2 = i / 10;
        int charPos3 = charPos - 1;
        putChar(buf, charPos3, ((q2 * 10) - i) + 48);
        if (q2 < 0) {
            charPos3--;
            putChar(buf, charPos3, 48 - q2);
        }
        if (negative) {
            int charPos4 = charPos3 - 1;
            putChar(buf, charPos4, 45);
            return charPos4;
        }
        return charPos3;
    }

    static int getChars(long i, int index, byte[] buf) {
        int charPos = index;
        boolean negative = i < 0 ? true : $assertionsDisabled;
        if (!negative) {
            i = -i;
        }
        while (i <= -2147483648L) {
            long q = i / 100;
            int r = (int) ((100 * q) - i);
            i = q;
            int charPos2 = charPos - 1;
            putChar(buf, charPos2, Integer.DigitOnes[r]);
            charPos = charPos2 - 1;
            putChar(buf, charPos, Integer.DigitTens[r]);
        }
        int i2 = (int) i;
        while (i2 <= -100) {
            int q2 = i2 / 100;
            int r2 = (q2 * 100) - i2;
            i2 = q2;
            int charPos3 = charPos - 1;
            putChar(buf, charPos3, Integer.DigitOnes[r2]);
            charPos = charPos3 - 1;
            putChar(buf, charPos, Integer.DigitTens[r2]);
        }
        int q22 = i2 / 10;
        int charPos4 = charPos - 1;
        putChar(buf, charPos4, ((q22 * 10) - i2) + 48);
        if (q22 < 0) {
            charPos4--;
            putChar(buf, charPos4, 48 - q22);
        }
        if (negative) {
            int charPos5 = charPos4 - 1;
            putChar(buf, charPos5, 45);
            return charPos5;
        }
        return charPos4;
    }

    public static void checkIndex(int off, byte[] val) {
        String.checkIndex(off, length(val));
    }

    public static void checkIndex(int off, String val) {
        String.checkIndex(off, length(val));
    }

    public static void checkOffset(int off, byte[] val) {
        String.checkOffset(off, length(val));
    }

    public static void checkBoundsBeginEnd(int begin, int end, byte[] val) {
        String.checkBoundsBeginEnd(begin, end, length(val));
    }

    public static void checkBoundsOffCount(int offset, int count, byte[] val) {
        String.checkBoundsOffCount(offset, count, length(val));
    }
}
