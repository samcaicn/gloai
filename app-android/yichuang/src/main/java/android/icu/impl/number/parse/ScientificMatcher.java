package android.icu.impl.number.parse;

import android.icu.impl.StaticUnicodeSets;
import android.icu.impl.StringSegment;
import android.icu.impl.number.DecimalQuantity_DualStorageBCD;
import android.icu.impl.number.Grouper;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.UnicodeSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ScientificMatcher implements NumberParseMatcher {
    private final String customMinusSign;
    private final String customPlusSign;
    private final DecimalMatcher exponentMatcher;
    private final String exponentSeparatorString;
    private final IgnorablesMatcher ignorablesMatcher = IgnorablesMatcher.getInstance(32768);

    public static ScientificMatcher getInstance(DecimalFormatSymbols symbols, Grouper grouper) {
        return new ScientificMatcher(symbols, grouper);
    }

    private ScientificMatcher(DecimalFormatSymbols symbols, Grouper grouper) {
        this.exponentSeparatorString = symbols.getExponentSeparator();
        this.exponentMatcher = DecimalMatcher.getInstance(symbols, grouper, 48);
        String minusSign = symbols.getMinusSignString();
        this.customMinusSign = minusSignSet().contains(minusSign) ? null : minusSign;
        String plusSign = symbols.getPlusSignString();
        this.customPlusSign = plusSignSet().contains(plusSign) ? null : plusSign;
    }

    private static UnicodeSet minusSignSet() {
        return StaticUnicodeSets.get(StaticUnicodeSets.Key.MINUS_SIGN);
    }

    private static UnicodeSet plusSignSet() {
        return StaticUnicodeSets.get(StaticUnicodeSets.Key.PLUS_SIGN);
    }

    @Override // android.icu.impl.number.parse.NumberParseMatcher
    public boolean match(StringSegment segment, ParsedNumber result) {
        if (!result.seenNumber() || (result.flags & 8) != 0) {
            return false;
        }
        int initialOffset = segment.getOffset();
        int overlap = segment.getCommonPrefixLength(this.exponentSeparatorString);
        if (overlap != this.exponentSeparatorString.length()) {
            return overlap == segment.length();
        }
        if (segment.length() == overlap) {
            return true;
        }
        segment.adjustOffset(overlap);
        this.ignorablesMatcher.match(segment, null);
        if (segment.length() == 0) {
            segment.setOffset(initialOffset);
            return true;
        }
        int exponentSign = 1;
        if (segment.startsWith(minusSignSet())) {
            exponentSign = -1;
            segment.adjustOffsetByCodePoint();
        } else if (segment.startsWith(plusSignSet())) {
            segment.adjustOffsetByCodePoint();
        } else if (segment.startsWith(this.customMinusSign)) {
            int overlap2 = segment.getCommonPrefixLength(this.customMinusSign);
            if (overlap2 != this.customMinusSign.length()) {
                segment.setOffset(initialOffset);
                return true;
            }
            exponentSign = -1;
            segment.adjustOffset(overlap2);
        } else if (segment.startsWith(this.customPlusSign)) {
            int overlap3 = segment.getCommonPrefixLength(this.customPlusSign);
            if (overlap3 != this.customPlusSign.length()) {
                segment.setOffset(initialOffset);
                return true;
            }
            segment.adjustOffset(overlap3);
        }
        if (segment.length() == 0) {
            segment.setOffset(initialOffset);
            return true;
        }
        this.ignorablesMatcher.match(segment, null);
        if (segment.length() == 0) {
            segment.setOffset(initialOffset);
            return true;
        }
        boolean wasNull = result.quantity == null;
        if (wasNull) {
            result.quantity = new DecimalQuantity_DualStorageBCD();
        }
        int digitsOffset = segment.getOffset();
        boolean digitsReturnValue = this.exponentMatcher.match(segment, result, exponentSign);
        if (wasNull) {
            result.quantity = null;
        }
        if (segment.getOffset() != digitsOffset) {
            result.flags |= 8;
        } else {
            segment.setOffset(initialOffset);
        }
        return digitsReturnValue;
    }

    @Override // android.icu.impl.number.parse.NumberParseMatcher
    public boolean smokeTest(StringSegment segment) {
        return segment.startsWith(this.exponentSeparatorString);
    }

    @Override // android.icu.impl.number.parse.NumberParseMatcher
    public void postProcess(ParsedNumber result) {
    }

    public String toString() {
        return "<ScientificMatcher " + this.exponentSeparatorString + ">";
    }
}
