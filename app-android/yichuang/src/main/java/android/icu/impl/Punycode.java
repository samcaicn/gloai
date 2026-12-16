package android.icu.impl;

import android.icu.lang.UCharacter;
import android.icu.text.StringPrepParseException;
import android.icu.text.UTF16;
import android.icu.util.ICUInputTooLongException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class Punycode {
    private static final int BASE = 36;
    private static final int CAPITAL_A = 65;
    private static final int CAPITAL_Z = 90;
    private static final int DAMP = 700;
    private static final int DECODE_MAX_CHARS = 2000;
    private static final char DELIMITER = '-';
    private static final int ENCODE_MAX_CODE_UNITS = 1000;
    private static final char HYPHEN = '-';
    private static final int INITIAL_BIAS = 72;
    private static final int INITIAL_N = 128;
    private static final int SKEW = 38;
    private static final int SMALL_A = 97;
    private static final int SMALL_Z = 122;
    private static final int TMAX = 26;
    private static final int TMIN = 1;
    private static final int ZERO = 48;

    private static int adaptBias(int delta, int length, boolean firstTime) {
        int delta2;
        if (firstTime) {
            delta2 = delta / DAMP;
        } else {
            delta2 = delta / 2;
        }
        int delta3 = delta2 + (delta2 / length);
        int count = 0;
        while (delta3 > 455) {
            delta3 /= 35;
            count += 36;
        }
        return ((delta3 * 36) / (delta3 + 38)) + count;
    }

    private static final int decodeDigit(int cp) {
        if (cp <= 90) {
            if (cp <= 57) {
                if (cp < 48) {
                    return -1;
                }
                return (cp - 48) + 26;
            }
            return cp - 65;
        }
        if (cp <= 122) {
            return cp - 97;
        }
        return -1;
    }

    private static char asciiCaseMap(char b, boolean uppercase) {
        if (uppercase) {
            if ('a' <= b && b <= 'z') {
                return (char) (b - ' ');
            }
            return b;
        }
        if ('A' <= b && b <= 'Z') {
            return (char) (b + ' ');
        }
        return b;
    }

    private static char digitToBasic(int digit, boolean uppercase) {
        if (digit < 26) {
            if (uppercase) {
                return (char) (digit + 65);
            }
            return (char) (digit + 97);
        }
        return (char) (digit + 22);
    }

    public static StringBuilder encode(CharSequence src, boolean[] caseFlags) throws StringPrepParseException {
        int i;
        int n;
        int srcCPCount;
        int srcLength = src.length();
        if (srcLength > 1000) {
            throw new ICUInputTooLongException("input too long: " + srcLength + " UTF-16 code units");
        }
        int[] cpBuffer = new int[srcLength];
        StringBuilder dest = new StringBuilder(srcLength);
        int srcCPCount2 = 0;
        int j = 0;
        while (true) {
            int i2 = 0;
            int i3 = 1;
            if (j < srcLength) {
                char c = src.charAt(j);
                if (isBasic(c)) {
                    srcCPCount = srcCPCount2 + 1;
                    cpBuffer[srcCPCount2] = 0;
                    dest.append(caseFlags != null ? asciiCaseMap(c, caseFlags[j]) : c);
                } else {
                    if (caseFlags != null && caseFlags[j]) {
                        i2 = 1;
                    }
                    int n2 = i2 << 31;
                    if (!UTF16.isSurrogate(c)) {
                        n = n2 | c;
                    } else {
                        if (!UTF16.isLeadSurrogate(c) || j + 1 >= srcLength) {
                            break;
                        }
                        char c2 = src.charAt(j + 1);
                        if (!UTF16.isTrailSurrogate(c2)) {
                            break;
                        }
                        j++;
                        n = n2 | UCharacter.getCodePoint(c, c2);
                    }
                    srcCPCount = srcCPCount2 + 1;
                    cpBuffer[srcCPCount2] = n;
                }
                srcCPCount2 = srcCPCount;
                j++;
            } else {
                int basicLength = dest.length();
                if (basicLength > 0) {
                    dest.append('-');
                }
                int n3 = 128;
                int delta = 0;
                int bias = 72;
                int handledCPCount = basicLength;
                while (handledCPCount < srcCPCount2) {
                    int m = Integer.MAX_VALUE;
                    int j2 = 0;
                    while (true) {
                        i = Integer.MAX_VALUE;
                        if (j2 >= srcCPCount2) {
                            break;
                        }
                        int q = Integer.MAX_VALUE & cpBuffer[j2];
                        if (n3 <= q && q < m) {
                            m = q;
                        }
                        j2++;
                    }
                    if (m - n3 > ((Integer.MAX_VALUE - handledCPCount) - delta) / (handledCPCount + 1)) {
                        throw new IllegalStateException("Internal program error");
                    }
                    int delta2 = delta + ((m - n3) * (handledCPCount + 1));
                    int n4 = m;
                    int j3 = 0;
                    while (j3 < srcCPCount2) {
                        int q2 = cpBuffer[j3] & i;
                        if (q2 < n4) {
                            delta2++;
                        } else if (q2 == n4) {
                            int q3 = delta2;
                            int k = 36;
                            while (true) {
                                int t = k - bias;
                                if (t < i3) {
                                    t = 1;
                                } else if (k >= bias + 26) {
                                    t = 26;
                                }
                                if (q3 < t) {
                                    break;
                                }
                                int delta3 = q3 - t;
                                dest.append(digitToBasic((delta3 % (36 - t)) + t, false));
                                q3 = (q3 - t) / (36 - t);
                                k += 36;
                                i3 = 1;
                            }
                            dest.append(digitToBasic(q3, cpBuffer[j3] < 0));
                            bias = adaptBias(delta2, handledCPCount + 1, handledCPCount == basicLength);
                            handledCPCount++;
                            delta2 = 0;
                        }
                        j3++;
                        i3 = 1;
                        i = Integer.MAX_VALUE;
                    }
                    delta = delta2 + 1;
                    n3 = n4 + 1;
                    i3 = 1;
                }
                return dest;
            }
        }
        throw new StringPrepParseException("Illegal char found", 1);
    }

    private static boolean isBasic(int ch) {
        return ch < 128;
    }

    private static boolean isBasicUpperCase(int ch) {
        return 65 <= ch && ch >= 90;
    }

    private static boolean isSurrogate(int ch) {
        return (ch & (-2048)) == 55296;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0090, code lost:
    
        r5 = r5 + 1;
        r6 = r10 - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0096, code lost:
    
        if (r14 != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0098, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009b, code lost:
    
        r11 = adaptBias(r6, r5, r11);
        r11 = Integer.MAX_VALUE - r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a5, code lost:
    
        if ((r10 / r5) > r11) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a7, code lost:
    
        r9 = r9 + (r10 / r5);
        r10 = r10 % r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ae, code lost:
    
        if (r9 > 1114111) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b4, code lost:
    
        if (isSurrogate(r9) != false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b6, code lost:
    
        r6 = java.lang.Character.charCount(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ba, code lost:
    
        if (r10 > r12) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00bc, code lost:
    
        r11 = r10;
        r22 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c0, code lost:
    
        if (r6 <= 1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c2, code lost:
    
        r12 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d0, code lost:
    
        if (r24 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d2, code lost:
    
        r5 = r3.length() + r6;
        r19 = r12;
        r12 = r24.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00da, code lost:
    
        if (r5 > r12) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e0, code lost:
    
        if (r11 >= r3.length()) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e2, code lost:
    
        java.lang.System.arraycopy(r24, r11, r24, r11 + r6, r3.length() - r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00ec, code lost:
    
        r24[r11] = isBasicUpperCase(r23.charAt(r18 - 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f9, code lost:
    
        if (r6 != 2) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00fb, code lost:
    
        r24[r11 + 1] = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0104, code lost:
    
        if (r6 != 1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0106, code lost:
    
        r3.insert(r11, (char) r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x011b, code lost:
    
        r10 = r10 + 1;
        r4 = r17;
        r13 = r18;
        r12 = r19;
        r6 = r20;
        r11 = r11;
        r5 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x010b, code lost:
    
        r3.insert(r11, android.icu.text.UTF16.getLeadSurrogate(r9));
        r3.insert(r11 + 1, android.icu.text.UTF16.getTrailSurrogate(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0101, code lost:
    
        r19 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00c5, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00c8, code lost:
    
        r22 = r5;
        r5 = r10 - r12;
        r11 = r3.offsetByCodePoints(r12, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0135, code lost:
    
        throw new android.icu.text.StringPrepParseException("Illegal char found", 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x013e, code lost:
    
        throw new android.icu.text.StringPrepParseException("Illegal char found", 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x009a, code lost:
    
        r11 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.StringBuilder decode(java.lang.CharSequence r23, boolean[] r24) throws android.icu.text.StringPrepParseException {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.Punycode.decode(java.lang.CharSequence, boolean[]):java.lang.StringBuilder");
    }
}
