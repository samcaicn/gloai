package android.icu.impl.number;

import android.icu.impl.coll.Collation;
import android.icu.impl.number.Padder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class PatternStringParser {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int IGNORE_ROUNDING_ALWAYS = 2;
    public static final int IGNORE_ROUNDING_IF_CURRENCY = 1;
    public static final int IGNORE_ROUNDING_NEVER = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ParsedSubpatternInfo {
        public long groupingSizes = 281474976645120L;
        public int integerLeadingHashSigns = 0;
        public int integerTrailingHashSigns = 0;
        public int integerNumerals = 0;
        public int integerAtSigns = 0;
        public int integerTotal = 0;
        public int fractionNumerals = 0;
        public int fractionHashSigns = 0;
        public int fractionTotal = 0;
        public boolean hasDecimal = false;
        public int widthExceptAffixes = 0;
        public Padder.PadPosition paddingLocation = null;
        public DecimalQuantity_DualStorageBCD rounding = null;
        public boolean exponentHasPlusSign = false;
        public int exponentZeros = 0;
        public boolean hasPercentSign = false;
        public boolean hasPerMilleSign = false;
        public boolean hasCurrencySign = false;
        public boolean hasCurrencyDecimal = false;
        public boolean hasMinusSign = false;
        public boolean hasPlusSign = false;
        public long prefixEndpoints = 0;
        public long suffixEndpoints = 0;
        public long paddingEndpoints = 0;
    }

    public static ParsedPatternInfo parseToPatternInfo(String patternString) {
        ParserState state = new ParserState(patternString);
        ParsedPatternInfo result = new ParsedPatternInfo(patternString);
        consumePattern(state, result);
        return result;
    }

    public static DecimalFormatProperties parseToProperties(String pattern, int ignoreRounding) {
        DecimalFormatProperties properties = new DecimalFormatProperties();
        parseToExistingPropertiesImpl(pattern, properties, ignoreRounding);
        return properties;
    }

    public static DecimalFormatProperties parseToProperties(String pattern) {
        return parseToProperties(pattern, 0);
    }

    public static void parseToExistingProperties(String pattern, DecimalFormatProperties properties, int ignoreRounding) {
        parseToExistingPropertiesImpl(pattern, properties, ignoreRounding);
    }

    public static void parseToExistingProperties(String pattern, DecimalFormatProperties properties) {
        parseToExistingProperties(pattern, properties, 0);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ParsedPatternInfo implements AffixPatternProvider {
        public ParsedSubpatternInfo negative;
        public String pattern;
        public ParsedSubpatternInfo positive;

        private ParsedPatternInfo(String pattern) {
            this.pattern = pattern;
        }

        @Override // android.icu.impl.number.AffixPatternProvider
        public char charAt(int flags, int index) {
            long endpoints = getEndpoints(flags);
            int left = (int) ((-1) & endpoints);
            int right = (int) (endpoints >>> 32);
            if (index < 0 || index >= right - left) {
                throw new IndexOutOfBoundsException();
            }
            return this.pattern.charAt(left + index);
        }

        @Override // android.icu.impl.number.AffixPatternProvider
        public int length(int flags) {
            return getLengthFromEndpoints(getEndpoints(flags));
        }

        public static int getLengthFromEndpoints(long endpoints) {
            int left = (int) ((-1) & endpoints);
            int right = (int) (endpoints >>> 32);
            return right - left;
        }

        @Override // android.icu.impl.number.AffixPatternProvider
        public String getString(int flags) {
            long endpoints = getEndpoints(flags);
            int left = (int) ((-1) & endpoints);
            int right = (int) (endpoints >>> 32);
            if (left == right) {
                return "";
            }
            return this.pattern.substring(left, right);
        }

        private long getEndpoints(int flags) {
            boolean prefix = (flags & 256) != 0;
            boolean isNegative = (flags & 512) != 0;
            boolean padding = (flags & 1024) != 0;
            if (isNegative && padding) {
                return this.negative.paddingEndpoints;
            }
            if (padding) {
                return this.positive.paddingEndpoints;
            }
            if (prefix && isNegative) {
                return this.negative.prefixEndpoints;
            }
            if (prefix) {
                return this.positive.prefixEndpoints;
            }
            if (isNegative) {
                return this.negative.suffixEndpoints;
            }
            return this.positive.suffixEndpoints;
        }

        @Override // android.icu.impl.number.AffixPatternProvider
        public boolean positiveHasPlusSign() {
            return this.positive.hasPlusSign;
        }

        @Override // android.icu.impl.number.AffixPatternProvider
        public boolean hasNegativeSubpattern() {
            return this.negative != null;
        }

        @Override // android.icu.impl.number.AffixPatternProvider
        public boolean negativeHasMinusSign() {
            return this.negative.hasMinusSign;
        }

        @Override // android.icu.impl.number.AffixPatternProvider
        public boolean hasCurrencySign() {
            return this.positive.hasCurrencySign || (this.negative != null && this.negative.hasCurrencySign);
        }

        @Override // android.icu.impl.number.AffixPatternProvider
        public boolean containsSymbolType(int type) {
            return AffixUtils.containsType(this.pattern, type);
        }

        @Override // android.icu.impl.number.AffixPatternProvider
        public boolean hasBody() {
            return this.positive.integerTotal > 0;
        }

        @Override // android.icu.impl.number.AffixPatternProvider
        public boolean currencyAsDecimal() {
            return this.positive.hasCurrencyDecimal;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ParserState {
        int offset = 0;
        final String pattern;

        ParserState(String pattern) {
            this.pattern = pattern;
        }

        int peek() {
            if (this.offset == this.pattern.length()) {
                return -1;
            }
            return this.pattern.codePointAt(this.offset);
        }

        int peek2() {
            if (this.offset == this.pattern.length()) {
                return -1;
            }
            int cp1 = this.pattern.codePointAt(this.offset);
            int offset2 = this.offset + Character.charCount(cp1);
            if (offset2 == this.pattern.length()) {
                return -1;
            }
            return this.pattern.codePointAt(offset2);
        }

        int next() {
            int codePoint = peek();
            this.offset += Character.charCount(codePoint);
            return codePoint;
        }

        IllegalArgumentException toParseException(String message) {
            return new IllegalArgumentException("Malformed pattern for ICU DecimalFormat: \"" + this.pattern + "\": " + message + " at position " + this.offset);
        }
    }

    private static void consumePattern(ParserState state, ParsedPatternInfo result) {
        result.positive = new ParsedSubpatternInfo();
        consumeSubpattern(state, result.positive);
        if (state.peek() == 59) {
            state.next();
            if (state.peek() != -1) {
                result.negative = new ParsedSubpatternInfo();
                consumeSubpattern(state, result.negative);
            }
        }
        if (state.peek() != -1) {
            throw state.toParseException("Found unquoted special character");
        }
    }

    private static void consumeSubpattern(ParserState state, ParsedSubpatternInfo result) {
        consumePadding(state, result, Padder.PadPosition.BEFORE_PREFIX);
        result.prefixEndpoints = consumeAffix(state, result);
        consumePadding(state, result, Padder.PadPosition.AFTER_PREFIX);
        consumeFormat(state, result);
        consumeExponent(state, result);
        consumePadding(state, result, Padder.PadPosition.BEFORE_SUFFIX);
        result.suffixEndpoints = consumeAffix(state, result);
        consumePadding(state, result, Padder.PadPosition.AFTER_SUFFIX);
    }

    private static void consumePadding(ParserState state, ParsedSubpatternInfo result, Padder.PadPosition paddingLocation) {
        if (state.peek() != 42) {
            return;
        }
        if (result.paddingLocation != null) {
            throw state.toParseException("Cannot have multiple pad specifiers");
        }
        result.paddingLocation = paddingLocation;
        state.next();
        result.paddingEndpoints |= state.offset;
        consumeLiteral(state);
        result.paddingEndpoints |= state.offset << 32;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
    
        return r0 | (r5.offset << 32);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static long consumeAffix(android.icu.impl.number.PatternStringParser.ParserState r5, android.icu.impl.number.PatternStringParser.ParsedSubpatternInfo r6) {
        /*
            int r0 = r5.offset
            long r0 = (long) r0
        L3:
            int r2 = r5.peek()
            r3 = 1
            switch(r2) {
                case -1: goto L1b;
                case 35: goto L1b;
                case 37: goto L18;
                case 42: goto L1b;
                case 43: goto L15;
                case 44: goto L1b;
                case 45: goto L12;
                case 46: goto L1b;
                case 48: goto L1b;
                case 49: goto L1b;
                case 50: goto L1b;
                case 51: goto L1b;
                case 52: goto L1b;
                case 53: goto L1b;
                case 54: goto L1b;
                case 55: goto L1b;
                case 56: goto L1b;
                case 57: goto L1b;
                case 59: goto L1b;
                case 64: goto L1b;
                case 164: goto Lf;
                case 8240: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L24
        Lc:
            r6.hasPerMilleSign = r3
            goto L24
        Lf:
            r6.hasCurrencySign = r3
            goto L24
        L12:
            r6.hasMinusSign = r3
            goto L24
        L15:
            r6.hasPlusSign = r3
            goto L24
        L18:
            r6.hasPercentSign = r3
            goto L24
        L1b:
            int r2 = r5.offset
            long r2 = (long) r2
            r4 = 32
            long r2 = r2 << r4
            long r0 = r0 | r2
            return r0
        L24:
            consumeLiteral(r5)
            goto L3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.number.PatternStringParser.consumeAffix(android.icu.impl.number.PatternStringParser$ParserState, android.icu.impl.number.PatternStringParser$ParsedSubpatternInfo):long");
    }

    private static void consumeLiteral(ParserState state) {
        if (state.peek() == -1) {
            throw state.toParseException("Expected unquoted literal but found EOL");
        }
        if (state.peek() == 39) {
            state.next();
            while (state.peek() != 39) {
                if (state.peek() == -1) {
                    throw state.toParseException("Expected quoted literal but found EOL");
                }
                state.next();
            }
            state.next();
            return;
        }
        state.next();
    }

    private static void consumeFormat(ParserState state, ParsedSubpatternInfo result) {
        consumeIntegerFormat(state, result);
        if (state.peek() == 46) {
            state.next();
            result.hasDecimal = true;
            result.widthExceptAffixes++;
            consumeFractionFormat(state, result);
            return;
        }
        if (state.peek() == 164) {
            switch (state.peek2()) {
                case 35:
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    result.hasCurrencySign = true;
                    result.hasCurrencyDecimal = true;
                    result.hasDecimal = true;
                    result.widthExceptAffixes++;
                    state.next();
                    consumeFractionFormat(state, result);
                    return;
                default:
                    return;
            }
        }
    }

    private static void consumeIntegerFormat(ParserState state, ParsedSubpatternInfo result) {
        while (true) {
            switch (state.peek()) {
                case 35:
                    if (result.integerNumerals > 0) {
                        throw state.toParseException("# cannot follow 0 before decimal point");
                    }
                    result.widthExceptAffixes++;
                    result.groupingSizes++;
                    if (result.integerAtSigns > 0) {
                        result.integerTrailingHashSigns++;
                    } else {
                        result.integerLeadingHashSigns++;
                    }
                    result.integerTotal++;
                    break;
                case 44:
                    result.widthExceptAffixes++;
                    result.groupingSizes <<= 16;
                    break;
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    if (result.integerAtSigns > 0) {
                        throw state.toParseException("Cannot mix @ and 0");
                    }
                    result.widthExceptAffixes++;
                    result.groupingSizes++;
                    result.integerNumerals++;
                    result.integerTotal++;
                    if (state.peek() != 48 && result.rounding == null) {
                        result.rounding = new DecimalQuantity_DualStorageBCD();
                    }
                    if (result.rounding == null) {
                        break;
                    } else {
                        result.rounding.appendDigit((byte) (state.peek() - 48), 0, true);
                        break;
                    }
                case 64:
                    if (result.integerNumerals > 0) {
                        throw state.toParseException("Cannot mix 0 and @");
                    }
                    if (result.integerTrailingHashSigns > 0) {
                        throw state.toParseException("Cannot nest # inside of a run of @");
                    }
                    result.widthExceptAffixes++;
                    result.groupingSizes++;
                    result.integerAtSigns++;
                    result.integerTotal++;
                    break;
                default:
                    short grouping1 = (short) (result.groupingSizes & 65535);
                    short grouping2 = (short) ((result.groupingSizes >>> 16) & 65535);
                    short grouping3 = (short) ((result.groupingSizes >>> 32) & 65535);
                    if (grouping1 == 0 && grouping2 != -1) {
                        throw state.toParseException("Trailing grouping separator is invalid");
                    }
                    if (grouping2 == 0 && grouping3 != -1) {
                        throw state.toParseException("Grouping width of zero is invalid");
                    }
                    return;
            }
            state.next();
        }
    }

    private static void consumeFractionFormat(ParserState state, ParsedSubpatternInfo result) {
        int zeroCounter = 0;
        while (true) {
            switch (state.peek()) {
                case 35:
                    result.widthExceptAffixes++;
                    result.fractionHashSigns++;
                    result.fractionTotal++;
                    zeroCounter++;
                    break;
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    if (result.fractionHashSigns > 0) {
                        throw state.toParseException("0 cannot follow # after decimal point");
                    }
                    result.widthExceptAffixes++;
                    result.fractionNumerals++;
                    result.fractionTotal++;
                    if (state.peek() == 48) {
                        zeroCounter++;
                        break;
                    } else {
                        if (result.rounding == null) {
                            result.rounding = new DecimalQuantity_DualStorageBCD();
                        }
                        result.rounding.appendDigit((byte) (state.peek() - 48), zeroCounter, false);
                        zeroCounter = 0;
                        break;
                    }
                default:
                    return;
            }
            state.next();
        }
    }

    private static void consumeExponent(ParserState state, ParsedSubpatternInfo result) {
        if (state.peek() != 69) {
            return;
        }
        if ((result.groupingSizes & Collation.MAX_PRIMARY) != Collation.MAX_PRIMARY) {
            throw state.toParseException("Cannot have grouping separator in scientific notation");
        }
        state.next();
        result.widthExceptAffixes++;
        if (state.peek() == 43) {
            state.next();
            result.exponentHasPlusSign = true;
            result.widthExceptAffixes++;
        }
        while (state.peek() == 48) {
            state.next();
            result.exponentZeros++;
            result.widthExceptAffixes++;
        }
    }

    private static void parseToExistingPropertiesImpl(String pattern, DecimalFormatProperties properties, int ignoreRounding) {
        if (pattern == null || pattern.length() == 0) {
            properties.clear();
        } else {
            ParsedPatternInfo patternInfo = parseToPatternInfo(pattern);
            patternInfoToProperties(properties, patternInfo, ignoreRounding);
        }
    }

    private static void patternInfoToProperties(DecimalFormatProperties properties, ParsedPatternInfo patternInfo, int _ignoreRounding) {
        boolean ignoreRounding;
        int minInt;
        int minFrac;
        ParsedSubpatternInfo positive = patternInfo.positive;
        if (_ignoreRounding == 0) {
            ignoreRounding = false;
        } else if (_ignoreRounding == 1) {
            ignoreRounding = positive.hasCurrencySign;
        } else {
            ignoreRounding = true;
        }
        short grouping1 = (short) (positive.groupingSizes & 65535);
        short grouping2 = (short) ((positive.groupingSizes >>> 16) & 65535);
        short grouping3 = (short) (65535 & (positive.groupingSizes >>> 32));
        if (grouping2 != -1) {
            properties.setGroupingSize(grouping1);
            properties.setGroupingUsed(true);
        } else {
            properties.setGroupingSize(-1);
            properties.setGroupingUsed(false);
        }
        if (grouping3 != -1) {
            properties.setSecondaryGroupingSize(grouping2);
        } else {
            properties.setSecondaryGroupingSize(-1);
        }
        if (positive.integerTotal == 0 && positive.fractionTotal > 0) {
            minInt = 0;
            minFrac = Math.max(1, positive.fractionNumerals);
        } else {
            int minInt2 = positive.integerNumerals;
            if (minInt2 == 0 && positive.fractionNumerals == 0) {
                minInt = 1;
                minFrac = 0;
            } else {
                minInt = positive.integerNumerals;
                minFrac = positive.fractionNumerals;
            }
        }
        if (positive.integerAtSigns > 0) {
            properties.setMinimumFractionDigits(-1);
            properties.setMaximumFractionDigits(-1);
            properties.setRoundingIncrement(null);
            properties.setMinimumSignificantDigits(positive.integerAtSigns);
            properties.setMaximumSignificantDigits(positive.integerAtSigns + positive.integerTrailingHashSigns);
        } else if (positive.rounding != null) {
            if (!ignoreRounding) {
                properties.setMinimumFractionDigits(minFrac);
                properties.setMaximumFractionDigits(positive.fractionTotal);
                properties.setRoundingIncrement(positive.rounding.toBigDecimal().setScale(positive.fractionNumerals));
            } else {
                properties.setMinimumFractionDigits(-1);
                properties.setMaximumFractionDigits(-1);
                properties.setRoundingIncrement(null);
            }
            properties.setMinimumSignificantDigits(-1);
            properties.setMaximumSignificantDigits(-1);
        } else {
            if (!ignoreRounding) {
                properties.setMinimumFractionDigits(minFrac);
                properties.setMaximumFractionDigits(positive.fractionTotal);
                properties.setRoundingIncrement(null);
            } else {
                properties.setMinimumFractionDigits(-1);
                properties.setMaximumFractionDigits(-1);
                properties.setRoundingIncrement(null);
            }
            properties.setMinimumSignificantDigits(-1);
            properties.setMaximumSignificantDigits(-1);
        }
        if (positive.hasDecimal && positive.fractionTotal == 0) {
            properties.setDecimalSeparatorAlwaysShown(true);
        } else {
            properties.setDecimalSeparatorAlwaysShown(false);
        }
        properties.setCurrencyAsDecimal(positive.hasCurrencyDecimal);
        if (positive.exponentZeros > 0) {
            properties.setExponentSignAlwaysShown(positive.exponentHasPlusSign);
            properties.setMinimumExponentDigits(positive.exponentZeros);
            if (positive.integerAtSigns == 0) {
                properties.setMinimumIntegerDigits(positive.integerNumerals);
                properties.setMaximumIntegerDigits(positive.integerTotal);
            } else {
                properties.setMinimumIntegerDigits(1);
                properties.setMaximumIntegerDigits(-1);
            }
        } else {
            properties.setExponentSignAlwaysShown(false);
            properties.setMinimumExponentDigits(-1);
            properties.setMinimumIntegerDigits(minInt);
            properties.setMaximumIntegerDigits(-1);
        }
        String posPrefix = patternInfo.getString(256);
        String posSuffix = patternInfo.getString(0);
        if (positive.paddingLocation == null) {
            properties.setFormatWidth(-1);
            properties.setPadString(null);
            properties.setPadPosition(null);
        } else {
            int paddingWidth = positive.widthExceptAffixes + AffixUtils.estimateLength(posPrefix) + AffixUtils.estimateLength(posSuffix);
            properties.setFormatWidth(paddingWidth);
            String rawPaddingString = patternInfo.getString(1024);
            if (rawPaddingString.length() == 1) {
                properties.setPadString(rawPaddingString);
            } else if (rawPaddingString.length() != 2) {
                properties.setPadString(rawPaddingString.substring(1, rawPaddingString.length() - 1));
            } else if (rawPaddingString.charAt(0) == '\'') {
                properties.setPadString("'");
            } else {
                properties.setPadString(rawPaddingString);
            }
            properties.setPadPosition(positive.paddingLocation);
        }
        properties.setPositivePrefixPattern(posPrefix);
        properties.setPositiveSuffixPattern(posSuffix);
        if (patternInfo.negative != null) {
            properties.setNegativePrefixPattern(patternInfo.getString(768));
            properties.setNegativeSuffixPattern(patternInfo.getString(512));
        } else {
            properties.setNegativePrefixPattern(null);
            properties.setNegativeSuffixPattern(null);
        }
        if (positive.hasPercentSign) {
            properties.setMagnitudeMultiplier(2);
        } else if (positive.hasPerMilleSign) {
            properties.setMagnitudeMultiplier(3);
        } else {
            properties.setMagnitudeMultiplier(0);
        }
    }
}
