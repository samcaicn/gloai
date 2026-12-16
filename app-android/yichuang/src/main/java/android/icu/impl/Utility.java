package android.icu.impl;

import android.icu.impl.locale.LanguageTag;
import android.icu.lang.UCharacter;
import android.icu.lang.UCharacterEnums;
import android.icu.text.Replaceable;
import android.icu.text.UTF16;
import android.icu.text.UnicodeMatcher;
import android.icu.util.ICUUncheckedIOException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class Utility {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final char APOSTROPHE = '\'';
    private static final char BACKSLASH = '\\';
    private static final char ESCAPE = 42405;
    static final byte ESCAPE_BYTE = -91;
    private static final int MAGIC_UNSIGNED = Integer.MIN_VALUE;
    public static String LINE_SEPARATOR = System.getProperty("line.separator");
    static final char[] HEX_DIGIT = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final char[] UNESCAPE_MAP = {'a', 7, 'b', '\b', 'e', 27, 'f', '\f', 'n', '\n', 'r', '\r', 't', '\t', 'v', 11};
    static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    public static final boolean arrayEquals(Object[] source, Object target) {
        if (source == null) {
            return target == null;
        }
        if (!(target instanceof Object[])) {
            return false;
        }
        Object[] targ = (Object[]) target;
        return source.length == targ.length && arrayRegionMatches(source, 0, targ, 0, source.length);
    }

    public static final boolean arrayEquals(int[] source, Object target) {
        if (source == null) {
            return target == null;
        }
        if (!(target instanceof int[])) {
            return false;
        }
        int[] targ = (int[]) target;
        return source.length == targ.length && arrayRegionMatches(source, 0, targ, 0, source.length);
    }

    public static final boolean arrayEquals(double[] source, Object target) {
        if (source == null) {
            return target == null;
        }
        if (!(target instanceof double[])) {
            return false;
        }
        double[] targ = (double[]) target;
        return source.length == targ.length && arrayRegionMatches(source, 0, targ, 0, source.length);
    }

    public static final boolean arrayEquals(byte[] source, Object target) {
        if (source == null) {
            return target == null;
        }
        if (!(target instanceof byte[])) {
            return false;
        }
        byte[] targ = (byte[]) target;
        return source.length == targ.length && arrayRegionMatches(source, 0, targ, 0, source.length);
    }

    public static final boolean arrayEquals(Object source, Object target) {
        if (source == null) {
            return target == null;
        }
        if (source instanceof Object[]) {
            return arrayEquals((Object[]) source, target);
        }
        if (source instanceof int[]) {
            return arrayEquals((int[]) source, target);
        }
        if (source instanceof double[]) {
            return arrayEquals((double[]) source, target);
        }
        if (source instanceof byte[]) {
            return arrayEquals((byte[]) source, target);
        }
        return source.equals(target);
    }

    public static final boolean arrayRegionMatches(Object[] source, int sourceStart, Object[] target, int targetStart, int len) {
        int sourceEnd = sourceStart + len;
        int delta = targetStart - sourceStart;
        for (int i = sourceStart; i < sourceEnd; i++) {
            if (!arrayEquals(source[i], target[i + delta])) {
                return false;
            }
        }
        return true;
    }

    public static final boolean arrayRegionMatches(char[] source, int sourceStart, char[] target, int targetStart, int len) {
        int sourceEnd = sourceStart + len;
        int delta = targetStart - sourceStart;
        for (int i = sourceStart; i < sourceEnd; i++) {
            if (source[i] != target[i + delta]) {
                return false;
            }
        }
        return true;
    }

    public static final boolean arrayRegionMatches(int[] source, int sourceStart, int[] target, int targetStart, int len) {
        int sourceEnd = sourceStart + len;
        int delta = targetStart - sourceStart;
        for (int i = sourceStart; i < sourceEnd; i++) {
            if (source[i] != target[i + delta]) {
                return false;
            }
        }
        return true;
    }

    public static final boolean arrayRegionMatches(double[] source, int sourceStart, double[] target, int targetStart, int len) {
        int sourceEnd = sourceStart + len;
        int delta = targetStart - sourceStart;
        for (int i = sourceStart; i < sourceEnd; i++) {
            if (source[i] != target[i + delta]) {
                return false;
            }
        }
        return true;
    }

    public static final boolean arrayRegionMatches(byte[] source, int sourceStart, byte[] target, int targetStart, int len) {
        int sourceEnd = sourceStart + len;
        int delta = targetStart - sourceStart;
        for (int i = sourceStart; i < sourceEnd; i++) {
            if (source[i] != target[i + delta]) {
                return false;
            }
        }
        return true;
    }

    public static final boolean sameObjects(Object a, Object b) {
        return a == b;
    }

    public static <T extends Comparable<T>> int checkCompare(T a, T b) {
        if (a == null) {
            return b == null ? 0 : -1;
        }
        if (b == null) {
            return 1;
        }
        return a.compareTo(b);
    }

    public static int checkHash(Object a) {
        if (a == null) {
            return 0;
        }
        return a.hashCode();
    }

    public static final String arrayToRLEString(int[] a) {
        StringBuilder buffer = new StringBuilder();
        appendInt(buffer, a.length);
        int runValue = a[0];
        int runLength = 1;
        for (int i = 1; i < a.length; i++) {
            int s = a[i];
            if (s == runValue && runLength < 65535) {
                runLength++;
            } else {
                encodeRun(buffer, runValue, runLength);
                runValue = s;
                runLength = 1;
            }
        }
        encodeRun(buffer, runValue, runLength);
        return buffer.toString();
    }

    public static final String arrayToRLEString(short[] a) {
        StringBuilder buffer = new StringBuilder();
        buffer.append((char) (a.length >> 16));
        buffer.append((char) a.length);
        short runValue = a[0];
        int runLength = 1;
        for (int i = 1; i < a.length; i++) {
            short s = a[i];
            if (s != runValue || runLength >= 65535) {
                encodeRun(buffer, runValue, runLength);
                runValue = s;
                runLength = 1;
            } else {
                runLength++;
            }
        }
        encodeRun(buffer, runValue, runLength);
        return buffer.toString();
    }

    public static final String arrayToRLEString(char[] a) {
        StringBuilder buffer = new StringBuilder();
        buffer.append((char) (a.length >> 16));
        buffer.append((char) a.length);
        char runValue = a[0];
        int runLength = 1;
        for (int i = 1; i < a.length; i++) {
            char s = a[i];
            if (s != runValue || runLength >= 65535) {
                encodeRun(buffer, (short) runValue, runLength);
                runValue = s;
                runLength = 1;
            } else {
                runLength++;
            }
        }
        encodeRun(buffer, (short) runValue, runLength);
        return buffer.toString();
    }

    public static final String arrayToRLEString(byte[] a) {
        StringBuilder buffer = new StringBuilder();
        buffer.append((char) (a.length >> 16));
        buffer.append((char) a.length);
        byte runValue = a[0];
        int runLength = 1;
        byte[] state = new byte[2];
        for (int i = 1; i < a.length; i++) {
            byte b = a[i];
            if (b != runValue || runLength >= 255) {
                encodeRun(buffer, runValue, runLength, state);
                runValue = b;
                runLength = 1;
            } else {
                runLength++;
            }
        }
        encodeRun(buffer, runValue, runLength, state);
        if (state[0] != 0) {
            appendEncodedByte(buffer, (byte) 0, state);
        }
        return buffer.toString();
    }

    private static final <T extends Appendable> void encodeRun(T buffer, int value, int length) {
        if (length < 4) {
            for (int j = 0; j < length; j++) {
                if (value == 42405) {
                    appendInt(buffer, value);
                }
                appendInt(buffer, value);
            }
            return;
        }
        if (length == 42405) {
            if (value == 42405) {
                appendInt(buffer, 42405);
            }
            appendInt(buffer, value);
            length--;
        }
        appendInt(buffer, 42405);
        appendInt(buffer, length);
        appendInt(buffer, value);
    }

    private static final <T extends Appendable> void appendInt(T buffer, int value) {
        try {
            buffer.append((char) (value >>> 16));
            buffer.append((char) (65535 & value));
        } catch (IOException e) {
            throw new IllegalIcuArgumentException(e);
        }
    }

    private static final <T extends Appendable> void encodeRun(T buffer, short value, int length) {
        char valueChar = (char) value;
        try {
            if (length < 4) {
                for (int j = 0; j < length; j++) {
                    if (valueChar == 42405) {
                        buffer.append(ESCAPE);
                    }
                    buffer.append(valueChar);
                }
                return;
            }
            if (length == 42405) {
                if (valueChar == 42405) {
                    buffer.append(ESCAPE);
                }
                buffer.append(valueChar);
                length--;
            }
            buffer.append(ESCAPE);
            buffer.append((char) length);
            buffer.append(valueChar);
        } catch (IOException e) {
            throw new IllegalIcuArgumentException(e);
        }
    }

    private static final <T extends Appendable> void encodeRun(T buffer, byte value, int length, byte[] state) {
        if (length < 4) {
            for (int j = 0; j < length; j++) {
                if (value == -91) {
                    appendEncodedByte(buffer, ESCAPE_BYTE, state);
                }
                appendEncodedByte(buffer, value, state);
            }
            return;
        }
        if (((byte) length) == -91) {
            if (value == -91) {
                appendEncodedByte(buffer, ESCAPE_BYTE, state);
            }
            appendEncodedByte(buffer, value, state);
            length--;
        }
        appendEncodedByte(buffer, ESCAPE_BYTE, state);
        appendEncodedByte(buffer, (byte) length, state);
        appendEncodedByte(buffer, value, state);
    }

    private static final <T extends Appendable> void appendEncodedByte(T buffer, byte value, byte[] state) {
        try {
            if (state[0] != 0) {
                char c = (char) ((state[1] << 8) | (value & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED));
                buffer.append(c);
                state[0] = 0;
            } else {
                state[0] = 1;
                state[1] = value;
            }
        } catch (IOException e) {
            throw new IllegalIcuArgumentException(e);
        }
    }

    public static final int[] RLEStringToIntArray(String s) {
        int length = getInt(s, 0);
        int[] array = new int[length];
        int ai = 0;
        int c = 1;
        int maxI = s.length() / 2;
        while (ai < length && c < maxI) {
            int i = c + 1;
            int c2 = getInt(s, c);
            if (c2 == 42405) {
                int i2 = i + 1;
                int c3 = getInt(s, i);
                if (c3 == 42405) {
                    array[ai] = c3;
                    ai++;
                    c = i2;
                } else {
                    int i3 = i2 + 1;
                    int runValue = getInt(s, i2);
                    int j = 0;
                    while (j < c3) {
                        array[ai] = runValue;
                        j++;
                        ai++;
                    }
                    c = i3;
                }
            } else {
                array[ai] = c2;
                c = i;
                ai++;
            }
        }
        if (ai != length || c != maxI) {
            throw new IllegalStateException("Bad run-length encoded int array");
        }
        return array;
    }

    static final int getInt(String s, int i) {
        return (s.charAt(i * 2) << 16) | s.charAt((i * 2) + 1);
    }

    public static final short[] RLEStringToShortArray(String s) {
        int length = (s.charAt(0) << 16) | s.charAt(1);
        short[] array = new short[length];
        int ai = 0;
        int i = 2;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (c == 42405) {
                i++;
                char c2 = s.charAt(i);
                if (c2 == 42405) {
                    array[ai] = (short) c2;
                    ai++;
                } else {
                    i++;
                    short runValue = (short) s.charAt(i);
                    int j = 0;
                    while (j < c2) {
                        array[ai] = runValue;
                        j++;
                        ai++;
                    }
                }
            } else {
                array[ai] = (short) c;
                ai++;
            }
            i++;
        }
        if (ai != length) {
            throw new IllegalStateException("Bad run-length encoded short array");
        }
        return array;
    }

    public static final char[] RLEStringToCharArray(String s) {
        int length = (s.charAt(0) << 16) | s.charAt(1);
        char[] array = new char[length];
        int ai = 0;
        int i = 2;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (c == 42405) {
                i++;
                char c2 = s.charAt(i);
                if (c2 == 42405) {
                    array[ai] = c2;
                    ai++;
                } else {
                    i++;
                    char runValue = s.charAt(i);
                    int j = 0;
                    while (j < c2) {
                        array[ai] = runValue;
                        j++;
                        ai++;
                    }
                }
            } else {
                array[ai] = c;
                ai++;
            }
            i++;
        }
        if (ai != length) {
            throw new IllegalStateException("Bad run-length encoded short array");
        }
        return array;
    }

    public static final byte[] RLEStringToByteArray(String s) {
        int i;
        byte b;
        int length = (s.charAt(0) << 16) | s.charAt(1);
        byte[] array = new byte[length];
        boolean nextChar = true;
        char c = 0;
        int node = 0;
        int runLength = 0;
        int i2 = 2;
        int ai = 0;
        while (ai < length) {
            if (nextChar) {
                i = i2 + 1;
                c = s.charAt(i2);
                b = (byte) (c >> '\b');
                nextChar = false;
            } else {
                int i3 = c & 255;
                byte b2 = (byte) i3;
                nextChar = true;
                i = i2;
                b = b2;
            }
            switch (node) {
                case 0:
                    if (b == -91) {
                        node = 1;
                        break;
                    } else {
                        array[ai] = b;
                        ai++;
                        break;
                    }
                case 1:
                    if (b == -91) {
                        array[ai] = ESCAPE_BYTE;
                        node = 0;
                        ai++;
                        break;
                    } else {
                        runLength = b;
                        if (runLength < 0) {
                            runLength += 256;
                        }
                        node = 2;
                        break;
                    }
                case 2:
                    int j = 0;
                    while (j < runLength) {
                        array[ai] = b;
                        j++;
                        ai++;
                    }
                    node = 0;
                    break;
            }
            i2 = i;
        }
        if (node != 0) {
            throw new IllegalStateException("Bad run-length encoded byte array");
        }
        if (i2 != s.length()) {
            throw new IllegalStateException("Excess data in RLE byte array string");
        }
        return array;
    }

    public static final String formatForSource(String s) {
        StringBuilder buffer = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            if (i > 0) {
                buffer.append('+').append(LINE_SEPARATOR);
            }
            buffer.append("        \"");
            int count = 11;
            while (i < s.length() && count < 80) {
                int i2 = i + 1;
                char c = s.charAt(i);
                if (c < ' ' || c == '\"' || c == '\\') {
                    if (c == '\n') {
                        buffer.append("\\n");
                        count += 2;
                    } else if (c == '\t') {
                        buffer.append("\\t");
                        count += 2;
                    } else if (c == '\r') {
                        buffer.append("\\r");
                        count += 2;
                    } else {
                        buffer.append('\\');
                        buffer.append(HEX_DIGIT[(c & 448) >> 6]);
                        buffer.append(HEX_DIGIT[(c & '8') >> 3]);
                        buffer.append(HEX_DIGIT[c & 7]);
                        count += 4;
                    }
                } else if (c <= '~') {
                    buffer.append(c);
                    count++;
                } else {
                    buffer.append("\\u");
                    buffer.append(HEX_DIGIT[(61440 & c) >> 12]);
                    buffer.append(HEX_DIGIT[(c & 3840) >> 8]);
                    buffer.append(HEX_DIGIT[(c & 240) >> 4]);
                    buffer.append(HEX_DIGIT[c & 15]);
                    count += 6;
                }
                i = i2;
            }
            buffer.append('\"');
        }
        return buffer.toString();
    }

    public static final String format1ForSource(String s) {
        StringBuilder buffer = new StringBuilder();
        buffer.append("\"");
        int i = 0;
        while (i < s.length()) {
            int i2 = i + 1;
            char c = s.charAt(i);
            if (c < ' ' || c == '\"' || c == '\\') {
                if (c == '\n') {
                    buffer.append("\\n");
                } else if (c == '\t') {
                    buffer.append("\\t");
                } else if (c == '\r') {
                    buffer.append("\\r");
                } else {
                    buffer.append('\\');
                    buffer.append(HEX_DIGIT[(c & 448) >> 6]);
                    buffer.append(HEX_DIGIT[(c & '8') >> 3]);
                    buffer.append(HEX_DIGIT[c & 7]);
                }
            } else if (c <= '~') {
                buffer.append(c);
            } else {
                buffer.append("\\u");
                buffer.append(HEX_DIGIT[(61440 & c) >> 12]);
                buffer.append(HEX_DIGIT[(c & 3840) >> 8]);
                buffer.append(HEX_DIGIT[(c & 240) >> 4]);
                buffer.append(HEX_DIGIT[c & 15]);
            }
            i = i2;
        }
        buffer.append('\"');
        return buffer.toString();
    }

    public static final String escape(String s) {
        StringBuilder buf = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            int c = Character.codePointAt(s, i);
            i += UTF16.getCharCount(c);
            if (c >= 32 && c <= 127) {
                if (c == 92) {
                    buf.append("\\\\");
                } else {
                    buf.append((char) c);
                }
            } else {
                boolean four = c <= 65535;
                buf.append(four ? "\\u" : "\\U");
                buf.append(hex(c, four ? 4 : 8));
            }
        }
        return buf.toString();
    }

    private static final int _digit8(int c) {
        if (c >= 48 && c <= 55) {
            return c - 48;
        }
        return -1;
    }

    private static final int _digit16(int c) {
        if (c >= 48 && c <= 57) {
            return c - 48;
        }
        if (c >= 65 && c <= 70) {
            return c - 55;
        }
        if (c >= 97 && c <= 102) {
            return c - 87;
        }
        return -1;
    }

    public static int unescapeAndLengthAt(CharSequence s, int offset) {
        return unescapeAndLengthAt(s, offset, s.length());
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int unescapeAndLengthAt(java.lang.CharSequence r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.Utility.unescapeAndLengthAt(java.lang.CharSequence, int, int):int");
    }

    private static int codePointAndLength(int c, int length) {
        return (c << 8) | length;
    }

    private static int codePointAndLength(int c, int start, int limit) {
        return codePointAndLength(c, limit - start);
    }

    public static int cpFromCodePointAndLength(int cpAndLength) {
        return cpAndLength >> 8;
    }

    public static int lengthFromCodePointAndLength(int cpAndLength) {
        return cpAndLength & 255;
    }

    public static String unescape(CharSequence s) {
        StringBuilder buf = null;
        int i = 0;
        while (i < s.length()) {
            int i2 = i + 1;
            char c = s.charAt(i);
            if (c == '\\') {
                if (buf == null) {
                    buf = new StringBuilder(s.length()).append(s, 0, i2 - 1);
                }
                int cpAndLength = unescapeAndLengthAt(s, i2);
                if (cpAndLength < 0) {
                    throw new IllegalArgumentException("Invalid escape sequence " + ((Object) s.subSequence(i2 - 1, Math.min(i2 + 9, s.length()))));
                }
                buf.appendCodePoint(cpAndLength >> 8);
                i = i2 + (cpAndLength & 255);
            } else {
                if (buf != null) {
                    buf.append(c);
                }
                i = i2;
            }
        }
        if (buf == null) {
            return s.toString();
        }
        return buf.toString();
    }

    public static String unescapeLeniently(CharSequence s) {
        StringBuilder buf = null;
        int i = 0;
        while (i < s.length()) {
            int i2 = i + 1;
            char c = s.charAt(i);
            if (c == '\\') {
                if (buf == null) {
                    buf = new StringBuilder(s.length()).append(s, 0, i2 - 1);
                }
                int cpAndLength = unescapeAndLengthAt(s, i2);
                if (cpAndLength < 0) {
                    buf.append(c);
                } else {
                    buf.appendCodePoint(cpAndLength >> 8);
                    i2 += cpAndLength & 255;
                }
                i = i2;
            } else {
                if (buf != null) {
                    buf.append(c);
                }
                i = i2;
            }
        }
        if (buf == null) {
            return s.toString();
        }
        return buf.toString();
    }

    public static String hex(long ch) {
        return hex(ch, 4);
    }

    public static String hex(long i, int places) {
        if (i == Long.MIN_VALUE) {
            return "-8000000000000000";
        }
        boolean negative = i < 0;
        if (negative) {
            i = -i;
        }
        String result = Long.toString(i, 16).toUpperCase(Locale.ENGLISH);
        if (result.length() < places) {
            result = "0000000000000000".substring(result.length(), places) + result;
        }
        if (negative) {
            return '-' + result;
        }
        return result;
    }

    public static String hex(CharSequence s) {
        return ((StringBuilder) hex(s, 4, ",", true, new StringBuilder())).toString();
    }

    public static <S extends CharSequence, U extends CharSequence, T extends Appendable> T hex(S s, int width, U separator, boolean useCodePoints, T result) {
        try {
            if (useCodePoints) {
                int i = 0;
                while (i < s.length()) {
                    int cp = Character.codePointAt(s, i);
                    if (i != 0) {
                        result.append(separator);
                    }
                    result.append(hex(cp, width));
                    i += UTF16.getCharCount(cp);
                }
            } else {
                for (int i2 = 0; i2 < s.length(); i2++) {
                    if (i2 != 0) {
                        result.append(separator);
                    }
                    result.append(hex(s.charAt(i2), width));
                }
            }
            return result;
        } catch (IOException e) {
            throw new IllegalIcuArgumentException(e);
        }
    }

    public static String hex(byte[] o, int start, int end, String separator) {
        StringBuilder result = new StringBuilder();
        for (int i = start; i < end; i++) {
            if (i != 0) {
                result.append(separator);
            }
            result.append(hex(o[i]));
        }
        return result.toString();
    }

    public static <S extends CharSequence> String hex(S s, int width, S separator) {
        return ((StringBuilder) hex(s, width, separator, true, new StringBuilder())).toString();
    }

    public static void split(String s, char divider, String[] output) {
        int last = 0;
        int current = 0;
        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == divider) {
                output[current] = s.substring(last, i);
                last = i + 1;
                current++;
            }
            i++;
        }
        output[current] = s.substring(last, i);
        for (int current2 = current + 1; current2 < output.length; current2++) {
            output[current2] = "";
        }
    }

    public static String[] split(String s, char divider) {
        int last = 0;
        ArrayList<String> output = new ArrayList<>();
        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == divider) {
                output.add(s.substring(last, i));
                last = i + 1;
            }
            i++;
        }
        output.add(s.substring(last, i));
        return (String[]) output.toArray(new String[output.size()]);
    }

    public static int lookup(String source, String[] target) {
        for (int i = 0; i < target.length; i++) {
            if (source.equals(target[i])) {
                return i;
            }
        }
        return -1;
    }

    public static boolean parseChar(String id, int[] pos, char ch) {
        int start = pos[0];
        pos[0] = PatternProps.skipWhiteSpace(id, pos[0]);
        if (pos[0] != id.length() && id.charAt(pos[0]) == ch) {
            pos[0] = pos[0] + 1;
            return true;
        }
        pos[0] = start;
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0010. Please report as an issue. */
    public static int parsePattern(String rule, int pos, int limit, String pattern, int[] parsedInts) {
        int[] p = new int[1];
        int intCount = 0;
        for (int i = 0; i < pattern.length(); i++) {
            char cpat = pattern.charAt(i);
            switch (cpat) {
                case ' ':
                    if (pos >= limit) {
                        return -1;
                    }
                    int pos2 = pos + 1;
                    char c = rule.charAt(pos);
                    if (!PatternProps.isWhiteSpace(c)) {
                        return -1;
                    }
                    pos = pos2;
                    pos = PatternProps.skipWhiteSpace(rule, pos);
                case '#':
                    p[0] = pos;
                    int intCount2 = intCount + 1;
                    parsedInts[intCount] = parseInteger(rule, p, limit);
                    if (p[0] == pos) {
                        return -1;
                    }
                    pos = p[0];
                    intCount = intCount2;
                case '~':
                    pos = PatternProps.skipWhiteSpace(rule, pos);
                default:
                    if (pos >= limit) {
                        return -1;
                    }
                    int pos3 = pos + 1;
                    char c2 = (char) UCharacter.toLowerCase(rule.charAt(pos));
                    if (c2 != cpat) {
                        return -1;
                    }
                    pos = pos3;
            }
        }
        return pos;
    }

    public static int parsePattern(String pat, Replaceable text, int index, int limit) {
        int ipat = 0;
        if (0 == pat.length()) {
            return index;
        }
        int cpat = Character.codePointAt(pat, 0);
        while (index < limit) {
            int c = text.char32At(index);
            if (cpat == 126) {
                if (PatternProps.isWhiteSpace(c)) {
                    index += UTF16.getCharCount(c);
                } else {
                    ipat++;
                    if (ipat == pat.length()) {
                        return index;
                    }
                }
            } else {
                if (c != cpat) {
                    return -1;
                }
                int n = UTF16.getCharCount(c);
                index += n;
                ipat += n;
                if (ipat == pat.length()) {
                    return index;
                }
            }
            cpat = UTF16.charAt(pat, ipat);
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r0 <= 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        r12[0] = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int parseInteger(java.lang.String r11, int[] r12, int r13) {
        /*
            r0 = 0
            r1 = 0
            r2 = 0
            r9 = r12[r2]
            r10 = 10
            r7 = 0
            r8 = 2
            r4 = 1
            java.lang.String r6 = "0x"
            r3 = r11
            r5 = r9
            boolean r3 = r3.regionMatches(r4, r5, r6, r7, r8)
            if (r3 == 0) goto L19
            int r9 = r9 + 2
            r10 = 16
            goto L28
        L19:
            if (r9 >= r13) goto L28
            char r3 = r11.charAt(r9)
            r4 = 48
            if (r3 != r4) goto L28
            int r9 = r9 + 1
            r0 = 1
            r10 = 8
        L28:
            if (r9 >= r13) goto L44
            int r3 = r9 + 1
            char r4 = r11.charAt(r9)
            int r4 = android.icu.lang.UCharacter.digit(r4, r10)
            if (r4 >= 0) goto L39
            int r9 = r3 + (-1)
            goto L44
        L39:
            int r0 = r0 + 1
            int r5 = r1 * r10
            int r5 = r5 + r4
            if (r5 > r1) goto L41
            return r2
        L41:
            r1 = r5
            r9 = r3
            goto L28
        L44:
            if (r0 <= 0) goto L48
            r12[r2] = r9
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.Utility.parseInteger(java.lang.String, int[], int):int");
    }

    public static String parseUnicodeIdentifier(String str, int[] pos) {
        StringBuilder buf = new StringBuilder();
        int p = pos[0];
        while (p < str.length()) {
            int ch = Character.codePointAt(str, p);
            if (buf.length() == 0) {
                if (UCharacter.isUnicodeIdentifierStart(ch)) {
                    buf.appendCodePoint(ch);
                } else {
                    return null;
                }
            } else {
                if (!UCharacter.isUnicodeIdentifierPart(ch)) {
                    break;
                }
                buf.appendCodePoint(ch);
            }
            p += UTF16.getCharCount(ch);
        }
        pos[0] = p;
        return buf.toString();
    }

    private static <T extends Appendable> void recursiveAppendNumber(T result, int n, int radix, int minDigits) {
        try {
            int digit = n % radix;
            if (n >= radix || minDigits > 1) {
                recursiveAppendNumber(result, n / radix, radix, minDigits - 1);
            }
            result.append(DIGITS[digit]);
        } catch (IOException e) {
            throw new IllegalIcuArgumentException(e);
        }
    }

    public static <T extends Appendable> T appendNumber(T result, int n, int radix, int minDigits) {
        try {
            if (radix < 2 || radix > 36) {
                throw new IllegalArgumentException("Illegal radix " + radix);
            }
            int abs = n;
            if (n < 0) {
                abs = -n;
                result.append(LanguageTag.SEP);
            }
            recursiveAppendNumber(result, abs, radix, minDigits);
            return result;
        } catch (IOException e) {
            throw new IllegalIcuArgumentException(e);
        }
    }

    public static int parseNumber(String text, int[] pos, int radix) {
        int n = 0;
        int p = pos[0];
        while (p < text.length()) {
            int ch = Character.codePointAt(text, p);
            int d = UCharacter.digit(ch, radix);
            if (d < 0) {
                break;
            }
            n = (radix * n) + d;
            if (n < 0) {
                return -1;
            }
            p++;
        }
        if (p == pos[0]) {
            return -1;
        }
        pos[0] = p;
        return n;
    }

    public static boolean isUnprintable(int c) {
        return c < 32 || c > 126;
    }

    public static boolean shouldAlwaysBeEscaped(int c) {
        if (c < 32) {
            return true;
        }
        if (c <= 126) {
            return false;
        }
        if (c <= 159) {
            return true;
        }
        if (c < 55296) {
            return false;
        }
        return c <= 57343 || (64976 <= c && c <= 65007) || (c & 65534) == 65534 || c > 1114111;
    }

    public static <T extends Appendable> boolean escapeUnprintable(T result, int c) {
        if (isUnprintable(c)) {
            escape(result, c);
            return true;
        }
        return false;
    }

    public static <T extends Appendable> T escape(T result, int c) {
        try {
            result.append('\\');
            if (((-65536) & c) != 0) {
                result.append('U');
                result.append(DIGITS[(c >> 28) & 15]);
                result.append(DIGITS[(c >> 24) & 15]);
                result.append(DIGITS[(c >> 20) & 15]);
                result.append(DIGITS[(c >> 16) & 15]);
            } else {
                result.append('u');
            }
            result.append(DIGITS[(c >> 12) & 15]);
            result.append(DIGITS[(c >> 8) & 15]);
            result.append(DIGITS[(c >> 4) & 15]);
            result.append(DIGITS[c & 15]);
            return result;
        } catch (IOException e) {
            throw new ICUUncheckedIOException(e);
        }
    }

    public static int quotedIndexOf(String text, int start, int limit, String setOfChars) {
        int i = start;
        while (i < limit) {
            char c = text.charAt(i);
            if (c == '\\') {
                i++;
            } else {
                if (c != '\'') {
                    if (setOfChars.indexOf(c) >= 0) {
                        return i;
                    }
                }
                do {
                    i++;
                    if (i < limit) {
                    }
                } while (text.charAt(i) != '\'');
            }
            i++;
        }
        return -1;
    }

    public static void appendToRule(StringBuffer rule, int c, boolean isLiteral, boolean escapeUnprintable, StringBuffer quoteBuf) {
        if (isLiteral || (escapeUnprintable && isUnprintable(c))) {
            if (quoteBuf.length() > 0) {
                while (quoteBuf.length() >= 2 && quoteBuf.charAt(0) == '\'' && quoteBuf.charAt(1) == '\'') {
                    rule.append('\\').append('\'');
                    quoteBuf.delete(0, 2);
                }
                int trailingCount = 0;
                while (quoteBuf.length() >= 2 && quoteBuf.charAt(quoteBuf.length() - 2) == '\'' && quoteBuf.charAt(quoteBuf.length() - 1) == '\'') {
                    quoteBuf.setLength(quoteBuf.length() - 2);
                    trailingCount++;
                }
                if (quoteBuf.length() > 0) {
                    rule.append('\'');
                    rule.append(quoteBuf);
                    rule.append('\'');
                    quoteBuf.setLength(0);
                }
                while (true) {
                    int trailingCount2 = trailingCount - 1;
                    if (trailingCount <= 0) {
                        break;
                    }
                    rule.append('\\').append('\'');
                    trailingCount = trailingCount2;
                }
            }
            if (c != -1) {
                if (c == 32) {
                    int len = rule.length();
                    if (len > 0 && rule.charAt(len - 1) != ' ') {
                        rule.append(' ');
                        return;
                    }
                    return;
                }
                if (!escapeUnprintable || !escapeUnprintable(rule, c)) {
                    rule.appendCodePoint(c);
                    return;
                }
                return;
            }
            return;
        }
        if (quoteBuf.length() == 0 && (c == 39 || c == 92)) {
            rule.append('\\').append((char) c);
            return;
        }
        if (quoteBuf.length() > 0 || ((c >= 33 && c <= 126 && ((c < 48 || c > 57) && ((c < 65 || c > 90) && (c < 97 || c > 122)))) || PatternProps.isWhiteSpace(c))) {
            quoteBuf.appendCodePoint(c);
            if (c == 39) {
                quoteBuf.append((char) c);
                return;
            }
            return;
        }
        rule.appendCodePoint(c);
    }

    public static void appendToRule(StringBuffer rule, String text, boolean isLiteral, boolean escapeUnprintable, StringBuffer quoteBuf) {
        for (int i = 0; i < text.length(); i++) {
            appendToRule(rule, text.charAt(i), isLiteral, escapeUnprintable, quoteBuf);
        }
    }

    public static void appendToRule(StringBuffer rule, UnicodeMatcher matcher, boolean escapeUnprintable, StringBuffer quoteBuf) {
        if (matcher != null) {
            appendToRule(rule, matcher.toPattern(escapeUnprintable), true, escapeUnprintable, quoteBuf);
        }
    }

    public static final int compareUnsigned(int source, int target) {
        int source2 = source - MAGIC_UNSIGNED;
        int target2 = target - MAGIC_UNSIGNED;
        if (source2 < target2) {
            return -1;
        }
        if (source2 > target2) {
            return 1;
        }
        return 0;
    }

    public static final byte highBit(int n) {
        if (n <= 0) {
            return (byte) -1;
        }
        byte bit = 0;
        if (n >= 65536) {
            n >>= 16;
            bit = (byte) (0 + 16);
        }
        if (n >= 256) {
            n >>= 8;
            bit = (byte) (bit + 8);
        }
        if (n >= 16) {
            n >>= 4;
            bit = (byte) (bit + 4);
        }
        if (n >= 4) {
            n >>= 2;
            bit = (byte) (bit + 2);
        }
        if (n >= 2) {
            int i = n >> 1;
            return (byte) (bit + 1);
        }
        return bit;
    }

    public static String valueOf(int[] source) {
        StringBuilder result = new StringBuilder(source.length);
        for (int i : source) {
            result.appendCodePoint(i);
        }
        return result.toString();
    }

    public static String repeat(String s, int count) {
        if (count <= 0) {
            return "";
        }
        if (count == 1) {
            return s;
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < count; i++) {
            result.append(s);
        }
        return result.toString();
    }

    public static String[] splitString(String src, String target) {
        return src.split("\\Q" + target + "\\E");
    }

    public static String[] splitWhitespace(String src) {
        return src.split("\\s+");
    }

    public static String fromHex(String string, int minLength, String separator) {
        return fromHex(string, minLength, Pattern.compile(separator != null ? separator : "\\s+"));
    }

    public static String fromHex(String string, int minLength, Pattern separator) {
        StringBuilder buffer = new StringBuilder();
        String[] parts = separator.split(string);
        for (String part : parts) {
            if (part.length() < minLength) {
                throw new IllegalArgumentException("code point too short: " + part);
            }
            int cp = Integer.parseInt(part, 16);
            buffer.appendCodePoint(cp);
        }
        return buffer.toString();
    }

    public static int addExact(int x, int y) {
        int r = x + y;
        if (((x ^ r) & (y ^ r)) < 0) {
            throw new ArithmeticException("integer overflow");
        }
        return r;
    }

    public static boolean charSequenceEquals(CharSequence a, CharSequence b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null || a.length() != b.length()) {
            return false;
        }
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static int charSequenceHashCode(CharSequence value) {
        int hash = 0;
        for (int i = 0; i < value.length(); i++) {
            hash = (hash * 31) + value.charAt(i);
        }
        return hash;
    }

    public static <A extends Appendable> A appendTo(CharSequence string, A appendable) {
        try {
            appendable.append(string);
            return appendable;
        } catch (IOException e) {
            throw new ICUUncheckedIOException(e);
        }
    }

    public static String joinStrings(CharSequence delimiter, Iterable<? extends CharSequence> elements) {
        if (delimiter == null || elements == null) {
            throw new NullPointerException("Delimiter or elements is null");
        }
        StringBuilder buf = new StringBuilder();
        boolean isFirstElem = true;
        for (CharSequence element : elements) {
            if (element != null) {
                if (!isFirstElem) {
                    buf.append(delimiter);
                } else {
                    isFirstElem = false;
                }
                buf.append(element);
            }
        }
        return buf.toString();
    }
}
