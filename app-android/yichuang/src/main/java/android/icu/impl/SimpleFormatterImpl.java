package android.icu.impl;

import android.icu.util.ICUUncheckedIOException;
import java.io.IOException;
import java.text.Format;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class SimpleFormatterImpl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ARG_NUM_LIMIT = 256;
    private static final String[][] COMMON_PATTERNS = {new String[]{"{0} {1}", "\u0002\u0000ā \u0001"}, new String[]{"{0} ({1})", "\u0002\u0000Ă (\u0001ā)"}, new String[]{"{0}, {1}", "\u0002\u0000Ă, \u0001"}, new String[]{"{0} – {1}", "\u0002\u0000ă – \u0001"}};
    private static final char LEN1_CHAR = 257;
    private static final char LEN2_CHAR = 258;
    private static final char LEN3_CHAR = 259;
    private static final int MAX_SEGMENT_LENGTH = 65279;
    private static final char SEGMENT_LENGTH_ARGUMENT_CHAR = 65535;

    private SimpleFormatterImpl() {
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String compileToStringMinMaxArguments(java.lang.CharSequence r18, java.lang.StringBuilder r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.SimpleFormatterImpl.compileToStringMinMaxArguments(java.lang.CharSequence, java.lang.StringBuilder, int, int):java.lang.String");
    }

    public static int getArgumentLimit(String compiledPattern) {
        return compiledPattern.charAt(0);
    }

    public static String formatCompiledPattern(String compiledPattern, CharSequence... values) {
        return formatAndAppend(compiledPattern, new StringBuilder(), null, values).toString();
    }

    public static String formatRawPattern(String pattern, int min, int max, CharSequence... values) {
        StringBuilder sb = new StringBuilder();
        String compiledPattern = compileToStringMinMaxArguments(pattern, sb, min, max);
        sb.setLength(0);
        return formatAndAppend(compiledPattern, sb, null, values).toString();
    }

    public static StringBuilder formatAndAppend(String compiledPattern, StringBuilder appendTo, int[] offsets, CharSequence... values) {
        int valuesLength = values != null ? values.length : 0;
        if (valuesLength < getArgumentLimit(compiledPattern)) {
            throw new IllegalArgumentException("Too few values.");
        }
        return format(compiledPattern, values, appendTo, null, true, offsets);
    }

    public static StringBuilder formatAndReplace(String compiledPattern, StringBuilder result, int[] offsets, CharSequence... values) {
        String resultCopy;
        int valuesLength = values != null ? values.length : 0;
        if (valuesLength < getArgumentLimit(compiledPattern)) {
            throw new IllegalArgumentException("Too few values.");
        }
        int firstArg = -1;
        String resultCopy2 = null;
        if (getArgumentLimit(compiledPattern) <= 0) {
            resultCopy = null;
        } else {
            int n = 1;
            while (n < compiledPattern.length()) {
                int i = n + 1;
                int n2 = compiledPattern.charAt(n);
                if (n2 < 256) {
                    if (values[n2] == result) {
                        if (i == 2) {
                            firstArg = n2;
                            n = i;
                        } else if (resultCopy2 == null) {
                            resultCopy2 = result.toString();
                            n = i;
                        }
                    }
                    n = i;
                } else {
                    n = i + (n2 - 256);
                }
            }
            resultCopy = resultCopy2;
        }
        if (firstArg < 0) {
            result.setLength(0);
        }
        return format(compiledPattern, values, result, resultCopy, false, offsets);
    }

    public static String getTextWithNoArguments(String compiledPattern) {
        int capacity = (compiledPattern.length() - 1) - getArgumentLimit(compiledPattern);
        StringBuilder sb = new StringBuilder(capacity);
        int segmentLength = 1;
        while (segmentLength < compiledPattern.length()) {
            int i = segmentLength + 1;
            int segmentLength2 = compiledPattern.charAt(segmentLength) - 256;
            if (segmentLength2 <= 0) {
                segmentLength = i;
            } else {
                int limit = i + segmentLength2;
                sb.append((CharSequence) compiledPattern, i, limit);
                segmentLength = limit;
            }
        }
        return sb.toString();
    }

    public static int getLength(String compiledPattern, boolean codePoints) {
        int i;
        int result = 0;
        int segmentLength = 1;
        while (segmentLength < compiledPattern.length()) {
            int i2 = segmentLength + 1;
            int segmentLength2 = compiledPattern.charAt(segmentLength) - 256;
            if (segmentLength2 <= 0) {
                segmentLength = i2;
            } else {
                int limit = i2 + segmentLength2;
                if (codePoints) {
                    i = Character.codePointCount(compiledPattern, i2, limit);
                } else {
                    i = limit - i2;
                }
                result += i;
                segmentLength = limit;
            }
        }
        return result;
    }

    public static int getPrefixLength(String compiledPattern) {
        if (compiledPattern.length() == 1) {
            return 0;
        }
        if (compiledPattern.charAt(0) == 0) {
            return compiledPattern.length() - 2;
        }
        if (compiledPattern.charAt(1) <= 256) {
            return 0;
        }
        return compiledPattern.charAt(1) - 256;
    }

    public static int formatPrefixSuffix(String compiledPattern, Format.Field field, int start, int end, FormattedStringBuilder output) {
        int prefixLength;
        int argLimit = getArgumentLimit(compiledPattern);
        if (argLimit == 0) {
            return output.splice(start, end, compiledPattern, 2, compiledPattern.length(), field);
        }
        int length = 0;
        if (compiledPattern.charAt(1) != 0) {
            int prefixLength2 = compiledPattern.charAt(1) - 256;
            length = output.insert(start, compiledPattern, 2, prefixLength2 + 2, field);
            prefixLength = prefixLength2 + 3;
        } else {
            prefixLength = 2;
        }
        if (prefixLength < compiledPattern.length()) {
            int suffixLength = compiledPattern.charAt(prefixLength) - 256;
            return length + output.insert(end + length, compiledPattern, prefixLength + 1, prefixLength + 1 + suffixLength, field);
        }
        return length;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class IterInternal {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        public static final long DONE = -1;

        public static long step(long state, CharSequence compiledPattern, Appendable output) {
            int i = (int) (state >>> 32);
            int i2 = i + 1;
            while (i2 < compiledPattern.length() && compiledPattern.charAt(i2) > 256) {
                int limit = ((compiledPattern.charAt(i2) + i2) + 1) - 256;
                try {
                    output.append(compiledPattern, i2 + 1, limit);
                    i2 = limit;
                } catch (IOException e) {
                    throw new ICUUncheckedIOException(e);
                }
            }
            if (i2 != compiledPattern.length()) {
                return (i2 << 32) | compiledPattern.charAt(i2);
            }
            return -1L;
        }

        public static int getArgIndex(long state) {
            return (int) state;
        }
    }

    private static StringBuilder format(String compiledPattern, CharSequence[] values, StringBuilder result, String resultCopy, boolean forbidResultAsValue, int[] offsets) {
        int offsetsLength;
        if (offsets == null) {
            offsetsLength = 0;
        } else {
            offsetsLength = offsets.length;
            for (int i = 0; i < offsetsLength; i++) {
                offsets[i] = -1;
            }
        }
        int n = 1;
        while (n < compiledPattern.length()) {
            int i2 = n + 1;
            int n2 = compiledPattern.charAt(n);
            if (n2 < 256) {
                CharSequence value = values[n2];
                if (value == result) {
                    if (forbidResultAsValue) {
                        throw new IllegalArgumentException("Value must not be same object as result");
                    }
                    if (i2 == 2) {
                        if (n2 < offsetsLength) {
                            offsets[n2] = 0;
                        }
                    } else {
                        if (n2 < offsetsLength) {
                            offsets[n2] = result.length();
                        }
                        result.append(resultCopy);
                    }
                } else {
                    if (n2 < offsetsLength) {
                        offsets[n2] = result.length();
                    }
                    result.append(value);
                }
                n = i2;
            } else {
                int limit = (n2 - 256) + i2;
                result.append((CharSequence) compiledPattern, i2, limit);
                n = limit;
            }
        }
        return result;
    }
}
