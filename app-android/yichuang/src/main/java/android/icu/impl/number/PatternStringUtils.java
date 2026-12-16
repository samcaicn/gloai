package android.icu.impl.number;

import android.icu.impl.PatternTokenizer;
import android.icu.impl.StandardPlural;
import android.icu.impl.locale.LanguageTag;
import android.icu.impl.number.Modifier;
import android.icu.number.NumberFormatter;
import android.icu.text.DateFormat;
import android.icu.text.DecimalFormatSymbols;
import java.lang.reflect.Array;
import java.math.BigDecimal;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class PatternStringUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum PatternSignType {
        POS,
        POS_SIGN,
        NEG;

        public static final PatternSignType[] VALUES = values();
    }

    public static boolean ignoreRoundingIncrement(BigDecimal roundIncrDec, int maxFrac) {
        double roundIncr = roundIncrDec.doubleValue();
        if (roundIncr == 0.0d) {
            return true;
        }
        if (maxFrac < 0) {
            return false;
        }
        int frac = 0;
        for (double roundIncr2 = roundIncr * 2.0d; frac <= maxFrac && roundIncr2 <= 1.0d; roundIncr2 *= 10.0d) {
            frac++;
        }
        return frac > maxFrac;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String propertiesToPatternString(android.icu.impl.number.DecimalFormatProperties r33) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.number.PatternStringUtils.propertiesToPatternString(android.icu.impl.number.DecimalFormatProperties):java.lang.String");
    }

    private static int escapePaddingString(CharSequence input, StringBuilder output, int startIndex) {
        if (input == null || input.length() == 0) {
            input = Padder.FALLBACK_PADDING_STRING;
        }
        int startLength = output.length();
        if (input.length() == 1) {
            if (input.equals("'")) {
                output.insert(startIndex, "''");
            } else {
                output.insert(startIndex, input);
            }
        } else {
            output.insert(startIndex, PatternTokenizer.SINGLE_QUOTE);
            int offset = 1;
            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);
                if (ch == '\'') {
                    output.insert(startIndex + offset, "''");
                    offset += 2;
                } else {
                    output.insert(startIndex + offset, ch);
                    offset++;
                }
            }
            output.insert(startIndex + offset, PatternTokenizer.SINGLE_QUOTE);
        }
        return output.length() - startLength;
    }

    public static String convertLocalized(String str, DecimalFormatSymbols decimalFormatSymbols, boolean z) {
        char c;
        if (str == null) {
            return null;
        }
        int i = 2;
        int i2 = 1;
        String[][] strArr = (String[][]) Array.newInstance((Class<?>) String.class, 21, 2);
        int i3 = !z ? 1 : 0;
        strArr[0][i3] = "%";
        strArr[0][z ? 1 : 0] = decimalFormatSymbols.getPercentString();
        strArr[1][i3] = "‰";
        strArr[1][z ? 1 : 0] = decimalFormatSymbols.getPerMillString();
        strArr[2][i3] = ".";
        strArr[2][z ? 1 : 0] = decimalFormatSymbols.getDecimalSeparatorString();
        strArr[3][i3] = ",";
        strArr[3][z ? 1 : 0] = decimalFormatSymbols.getGroupingSeparatorString();
        strArr[4][i3] = LanguageTag.SEP;
        strArr[4][z ? 1 : 0] = decimalFormatSymbols.getMinusSignString();
        strArr[5][i3] = "+";
        strArr[5][z ? 1 : 0] = decimalFormatSymbols.getPlusSignString();
        strArr[6][i3] = ";";
        strArr[6][z ? 1 : 0] = Character.toString(decimalFormatSymbols.getPatternSeparator());
        strArr[7][i3] = "@";
        strArr[7][z ? 1 : 0] = Character.toString(decimalFormatSymbols.getSignificantDigit());
        strArr[8][i3] = DateFormat.ABBR_WEEKDAY;
        strArr[8][z ? 1 : 0] = decimalFormatSymbols.getExponentSeparator();
        strArr[9][i3] = "*";
        strArr[9][z ? 1 : 0] = Character.toString(decimalFormatSymbols.getPadEscape());
        strArr[10][i3] = "#";
        strArr[10][z ? 1 : 0] = Character.toString(decimalFormatSymbols.getDigit());
        for (int i4 = 0; i4 < 10; i4++) {
            strArr[i4 + 11][i3] = Character.toString((char) (i4 + 48));
            strArr[i4 + 11][z ? 1 : 0] = decimalFormatSymbols.getDigitStringsLocal()[i4];
        }
        int i5 = 0;
        while (true) {
            int length = strArr.length;
            c = PatternTokenizer.SINGLE_QUOTE;
            if (i5 >= length) {
                break;
            }
            strArr[i5][z ? 1 : 0] = strArr[i5][z ? 1 : 0].replace(PatternTokenizer.SINGLE_QUOTE, (char) 8217);
            i5++;
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        int i7 = 0;
        while (i7 < str.length()) {
            char charAt = str.charAt(i7);
            if (charAt == c) {
                if (i6 == 0) {
                    sb.append(c);
                    i6 = 1;
                } else if (i6 == i2) {
                    sb.append(c);
                    i6 = 0;
                } else if (i6 == i) {
                    i6 = 3;
                } else if (i6 == 3) {
                    sb.append(c);
                    sb.append(c);
                    i6 = 1;
                } else if (i6 == 4) {
                    i6 = 5;
                } else {
                    sb.append(c);
                    sb.append(c);
                    i6 = 4;
                }
            } else if (i6 == 0 || i6 == 3 || i6 == 4) {
                int length2 = strArr.length;
                int i8 = 0;
                while (true) {
                    if (i8 < length2) {
                        String[] strArr2 = strArr[i8];
                        if (!str.regionMatches(i7, strArr2[0], 0, strArr2[0].length())) {
                            i8++;
                        } else {
                            i7 += strArr2[0].length() - i2;
                            if (i6 == 3 || i6 == 4) {
                                sb.append(PatternTokenizer.SINGLE_QUOTE);
                                i6 = 0;
                            }
                            sb.append(strArr2[i2]);
                        }
                    } else {
                        int length3 = strArr.length;
                        int i9 = 0;
                        while (true) {
                            if (i9 < length3) {
                                String[] strArr3 = strArr[i9];
                                if (!str.regionMatches(i7, strArr3[i2], 0, strArr3[i2].length())) {
                                    i9++;
                                    i2 = 1;
                                } else {
                                    if (i6 == 0) {
                                        sb.append(PatternTokenizer.SINGLE_QUOTE);
                                        i6 = 4;
                                    }
                                    sb.append(charAt);
                                }
                            } else {
                                if (i6 == 3 || i6 == 4) {
                                    sb.append(PatternTokenizer.SINGLE_QUOTE);
                                    i6 = 0;
                                }
                                sb.append(charAt);
                            }
                        }
                    }
                }
            } else {
                sb.append(charAt);
                i6 = 2;
            }
            i7++;
            i2 = 1;
            i = 2;
            c = PatternTokenizer.SINGLE_QUOTE;
        }
        if (i6 == 3 || i6 == 4) {
            sb.append(PatternTokenizer.SINGLE_QUOTE);
            i6 = 0;
        }
        if (i6 != 0) {
            throw new IllegalArgumentException("Malformed localized pattern: unterminated quote");
        }
        return sb.toString();
    }

    public static void patternInfoToStringBuilder(AffixPatternProvider patternInfo, boolean isPrefix, PatternSignType patternSignType, boolean approximately, StandardPlural plural, boolean perMilleReplacesPercent, StringBuilder output) {
        boolean prependSign;
        char candidate;
        boolean plusReplacesMinusSign = patternSignType == PatternSignType.POS_SIGN && !patternInfo.positiveHasPlusSign();
        boolean useNegativeAffixPattern = patternInfo.hasNegativeSubpattern() && (patternSignType == PatternSignType.NEG || (patternInfo.negativeHasMinusSign() && (plusReplacesMinusSign || approximately)));
        int flags = 0;
        if (useNegativeAffixPattern) {
            flags = 0 | 512;
        }
        if (isPrefix) {
            flags |= 256;
        }
        if (plural != null) {
            flags |= plural.ordinal();
        }
        if (!isPrefix || useNegativeAffixPattern) {
            prependSign = false;
        } else if (patternSignType == PatternSignType.NEG) {
            prependSign = true;
        } else {
            prependSign = plusReplacesMinusSign || approximately;
        }
        String signSymbols = LanguageTag.SEP;
        if (approximately) {
            if (plusReplacesMinusSign) {
                signSymbols = "~+";
            } else if (patternSignType == PatternSignType.NEG) {
                signSymbols = "~-";
            } else {
                signSymbols = "~";
            }
        } else if (plusReplacesMinusSign) {
            signSymbols = "+";
        }
        int length = patternInfo.length(flags) + (prependSign ? 1 : 0);
        output.setLength(0);
        for (int index = 0; index < length; index++) {
            if (prependSign && index == 0) {
                candidate = '-';
            } else if (prependSign) {
                candidate = patternInfo.charAt(flags, index - 1);
            } else {
                candidate = patternInfo.charAt(flags, index);
            }
            if (candidate == '-') {
                if (signSymbols.length() == 1) {
                    candidate = signSymbols.charAt(0);
                } else {
                    output.append(signSymbols.charAt(0));
                    candidate = signSymbols.charAt(1);
                }
            }
            if (perMilleReplacesPercent && candidate == '%') {
                candidate = 8240;
            }
            output.append(candidate);
        }
    }

    public static PatternSignType resolveSignDisplay(NumberFormatter.SignDisplay signDisplay, Modifier.Signum signum) {
        switch (signDisplay) {
            case AUTO:
            case ACCOUNTING:
                switch (signum) {
                    case NEG:
                    case NEG_ZERO:
                        return PatternSignType.NEG;
                    case POS_ZERO:
                    case POS:
                        return PatternSignType.POS;
                }
            case ALWAYS:
            case ACCOUNTING_ALWAYS:
                switch (signum) {
                    case NEG:
                    case NEG_ZERO:
                        return PatternSignType.NEG;
                    case POS_ZERO:
                    case POS:
                        return PatternSignType.POS_SIGN;
                }
            case EXCEPT_ZERO:
            case ACCOUNTING_EXCEPT_ZERO:
                switch (signum) {
                    case NEG:
                        return PatternSignType.NEG;
                    case NEG_ZERO:
                    case POS_ZERO:
                        return PatternSignType.POS;
                    case POS:
                        return PatternSignType.POS_SIGN;
                }
            case NEGATIVE:
            case ACCOUNTING_NEGATIVE:
                switch (signum) {
                    case NEG:
                        return PatternSignType.NEG;
                    case NEG_ZERO:
                    case POS_ZERO:
                    case POS:
                        return PatternSignType.POS;
                }
            case NEVER:
                return PatternSignType.POS;
        }
        throw new AssertionError("Unreachable");
    }
}
