package android.icu.impl.number.parse;

import android.icu.impl.StandardPlural;
import android.icu.impl.StringSegment;
import android.icu.impl.number.AffixPatternProvider;
import android.icu.impl.number.AffixUtils;
import android.icu.impl.number.Padder;
import android.icu.impl.number.PatternStringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class AffixMatcher implements NumberParseMatcher {
    public static final Comparator<AffixMatcher> COMPARATOR = new Comparator<AffixMatcher>() { // from class: android.icu.impl.number.parse.AffixMatcher.1
        @Override // java.util.Comparator
        public int compare(AffixMatcher lhs, AffixMatcher rhs) {
            if (AffixMatcher.length(lhs.prefix) != AffixMatcher.length(rhs.prefix)) {
                return AffixMatcher.length(lhs.prefix) > AffixMatcher.length(rhs.prefix) ? -1 : 1;
            }
            if (AffixMatcher.length(lhs.suffix) != AffixMatcher.length(rhs.suffix)) {
                return AffixMatcher.length(lhs.suffix) > AffixMatcher.length(rhs.suffix) ? -1 : 1;
            }
            if (lhs.equals(rhs)) {
                return 0;
            }
            return lhs.hashCode() > rhs.hashCode() ? -1 : 1;
        }
    };
    private final int flags;
    private final AffixPatternMatcher prefix;
    private final AffixPatternMatcher suffix;

    private static boolean isInteresting(AffixPatternProvider patternInfo, IgnorablesMatcher ignorables, int parseFlags) {
        String posPrefixString = patternInfo.getString(256);
        String posSuffixString = patternInfo.getString(0);
        String negPrefixString = null;
        String negSuffixString = null;
        if (patternInfo.hasNegativeSubpattern()) {
            negPrefixString = patternInfo.getString(768);
            negSuffixString = patternInfo.getString(512);
        }
        if ((parseFlags & 256) == 0 && AffixUtils.containsOnlySymbolsAndIgnorables(posPrefixString, ignorables.getSet()) && AffixUtils.containsOnlySymbolsAndIgnorables(posSuffixString, ignorables.getSet()) && AffixUtils.containsOnlySymbolsAndIgnorables(negPrefixString, ignorables.getSet()) && AffixUtils.containsOnlySymbolsAndIgnorables(negSuffixString, ignorables.getSet()) && !AffixUtils.containsType(posSuffixString, -2) && !AffixUtils.containsType(posSuffixString, -1) && !AffixUtils.containsType(negSuffixString, -2) && !AffixUtils.containsType(negSuffixString, -1)) {
            return false;
        }
        return true;
    }

    public static void createMatchers(AffixPatternProvider patternInfo, NumberParserImpl output, AffixTokenMatcherFactory factory, IgnorablesMatcher ignorables, int parseFlags) {
        int i;
        AffixPatternMatcher posSuffix;
        int i2;
        PatternStringUtils.PatternSignType[] patternSignTypeArr;
        ArrayList<AffixMatcher> matchers;
        AffixPatternMatcher posPrefix;
        AffixPatternMatcher posPrefix2;
        if (!isInteresting(patternInfo, ignorables, parseFlags)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList<AffixMatcher> matchers2 = new ArrayList<>(6);
        boolean includeUnpaired = (parseFlags & 128) != 0;
        PatternStringUtils.PatternSignType[] patternSignTypeArr2 = PatternStringUtils.PatternSignType.VALUES;
        int length = patternSignTypeArr2.length;
        AffixPatternMatcher posPrefix3 = null;
        AffixPatternMatcher posSuffix2 = null;
        int i3 = 0;
        while (i3 < length) {
            PatternStringUtils.PatternSignType type = patternSignTypeArr2[i3];
            if (type == PatternStringUtils.PatternSignType.POS && (parseFlags & 1024) != 0) {
                i = i3;
                posSuffix = posSuffix2;
                posPrefix = posPrefix3;
                i2 = length;
                patternSignTypeArr = patternSignTypeArr2;
                matchers = matchers2;
            } else if (type == PatternStringUtils.PatternSignType.POS_SIGN && (parseFlags & 1024) == 0) {
                i = i3;
                posSuffix = posSuffix2;
                posPrefix = posPrefix3;
                i2 = length;
                patternSignTypeArr = patternSignTypeArr2;
                matchers = matchers2;
            } else {
                i = i3;
                PatternStringUtils.patternInfoToStringBuilder(patternInfo, true, type, false, StandardPlural.OTHER, false, sb);
                AffixPatternMatcher prefix = AffixPatternMatcher.fromAffixPattern(sb.toString(), factory, parseFlags);
                posSuffix = posSuffix2;
                AffixPatternMatcher posPrefix4 = posPrefix3;
                i2 = length;
                patternSignTypeArr = patternSignTypeArr2;
                matchers = matchers2;
                PatternStringUtils.patternInfoToStringBuilder(patternInfo, false, type, false, StandardPlural.OTHER, false, sb);
                AffixPatternMatcher suffix = AffixPatternMatcher.fromAffixPattern(sb.toString(), factory, parseFlags);
                if (type == PatternStringUtils.PatternSignType.POS) {
                    posPrefix3 = prefix;
                    posPrefix2 = suffix;
                } else {
                    posPrefix = posPrefix4;
                    if (!Objects.equals(prefix, posPrefix) || !Objects.equals(suffix, posSuffix)) {
                        posPrefix3 = posPrefix;
                        posPrefix2 = posSuffix;
                    }
                }
                int flags = type == PatternStringUtils.PatternSignType.NEG ? 1 : 0;
                matchers.add(getInstance(prefix, suffix, flags));
                if (includeUnpaired && prefix != null && suffix != null) {
                    if (type == PatternStringUtils.PatternSignType.POS || !Objects.equals(prefix, posPrefix3)) {
                        matchers.add(getInstance(prefix, null, flags));
                    }
                    if (type == PatternStringUtils.PatternSignType.POS || !Objects.equals(suffix, posPrefix2)) {
                        matchers.add(getInstance(null, suffix, flags));
                    }
                }
                posSuffix2 = posPrefix2;
                i3 = i + 1;
                length = i2;
                matchers2 = matchers;
                patternSignTypeArr2 = patternSignTypeArr;
            }
            posPrefix3 = posPrefix;
            posSuffix2 = posSuffix;
            i3 = i + 1;
            length = i2;
            matchers2 = matchers;
            patternSignTypeArr2 = patternSignTypeArr;
        }
        ArrayList<AffixMatcher> matchers3 = matchers2;
        Collections.sort(matchers3, COMPARATOR);
        output.addMatchers(matchers3);
    }

    private static final AffixMatcher getInstance(AffixPatternMatcher prefix, AffixPatternMatcher suffix, int flags) {
        return new AffixMatcher(prefix, suffix, flags);
    }

    private AffixMatcher(AffixPatternMatcher prefix, AffixPatternMatcher suffix, int flags) {
        this.prefix = prefix;
        this.suffix = suffix;
        this.flags = flags;
    }

    @Override // android.icu.impl.number.parse.NumberParseMatcher
    public boolean match(StringSegment segment, ParsedNumber result) {
        if (!result.seenNumber()) {
            if (result.prefix != null || this.prefix == null) {
                return false;
            }
            int initialOffset = segment.getOffset();
            boolean maybeMore = this.prefix.match(segment, result);
            if (initialOffset != segment.getOffset()) {
                result.prefix = this.prefix.getPattern();
            }
            return maybeMore;
        }
        if (result.suffix != null || this.suffix == null || !matched(this.prefix, result.prefix)) {
            return false;
        }
        int initialOffset2 = segment.getOffset();
        boolean maybeMore2 = this.suffix.match(segment, result);
        if (initialOffset2 != segment.getOffset()) {
            result.suffix = this.suffix.getPattern();
        }
        return maybeMore2;
    }

    @Override // android.icu.impl.number.parse.NumberParseMatcher
    public boolean smokeTest(StringSegment segment) {
        return (this.prefix != null && this.prefix.smokeTest(segment)) || (this.suffix != null && this.suffix.smokeTest(segment));
    }

    @Override // android.icu.impl.number.parse.NumberParseMatcher
    public void postProcess(ParsedNumber result) {
        if (matched(this.prefix, result.prefix) && matched(this.suffix, result.suffix)) {
            if (result.prefix == null) {
                result.prefix = "";
            }
            if (result.suffix == null) {
                result.suffix = "";
            }
            result.flags |= this.flags;
            if (this.prefix != null) {
                this.prefix.postProcess(result);
            }
            if (this.suffix != null) {
                this.suffix.postProcess(result);
            }
        }
    }

    static boolean matched(AffixPatternMatcher affix, String patternString) {
        return (affix == null && patternString == null) || (affix != null && affix.getPattern().equals(patternString));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int length(AffixPatternMatcher matcher) {
        if (matcher == null) {
            return 0;
        }
        return matcher.getPattern().length();
    }

    public boolean equals(Object _other) {
        if (!(_other instanceof AffixMatcher)) {
            return false;
        }
        AffixMatcher other = (AffixMatcher) _other;
        return Objects.equals(this.prefix, other.prefix) && Objects.equals(this.suffix, other.suffix) && this.flags == other.flags;
    }

    public int hashCode() {
        return (Objects.hashCode(this.prefix) ^ Objects.hashCode(this.suffix)) ^ this.flags;
    }

    public String toString() {
        boolean isNegative = (this.flags & 1) != 0;
        return "<AffixMatcher" + (isNegative ? ":negative " : Padder.FALLBACK_PADDING_STRING) + this.prefix + "#" + this.suffix + ">";
    }
}
