package android.icu.impl.number.parse;

import android.icu.impl.StringSegment;
import android.icu.impl.number.DecimalQuantity_DualStorageBCD;
import java.util.Comparator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ParsedNumber {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final Comparator<ParsedNumber> COMPARATOR = new Comparator<ParsedNumber>() { // from class: android.icu.impl.number.parse.ParsedNumber.1
        @Override // java.util.Comparator
        public int compare(ParsedNumber o1, ParsedNumber o2) {
            return o1.charEnd - o2.charEnd;
        }
    };
    public static final int FLAG_FAIL = 256;
    public static final int FLAG_HAS_DECIMAL_SEPARATOR = 32;
    public static final int FLAG_HAS_EXPONENT = 8;
    public static final int FLAG_INFINITY = 128;
    public static final int FLAG_NAN = 64;
    public static final int FLAG_NEGATIVE = 1;
    public static final int FLAG_PERCENT = 2;
    public static final int FLAG_PERMILLE = 4;
    public int charEnd;
    public String currencyCode;
    public int flags;
    public String prefix;
    public DecimalQuantity_DualStorageBCD quantity;
    public String suffix;

    public ParsedNumber() {
        clear();
    }

    public void clear() {
        this.quantity = null;
        this.charEnd = 0;
        this.flags = 0;
        this.prefix = null;
        this.suffix = null;
        this.currencyCode = null;
    }

    public void copyFrom(ParsedNumber other) {
        this.quantity = other.quantity == null ? null : (DecimalQuantity_DualStorageBCD) other.quantity.createCopy();
        this.charEnd = other.charEnd;
        this.flags = other.flags;
        this.prefix = other.prefix;
        this.suffix = other.suffix;
        this.currencyCode = other.currencyCode;
    }

    public void setCharsConsumed(StringSegment segment) {
        this.charEnd = segment.getOffset();
    }

    public void postProcess() {
        if (this.quantity != null && (this.flags & 1) != 0) {
            this.quantity.negate();
        }
    }

    public boolean success() {
        return this.charEnd > 0 && (this.flags & 256) == 0;
    }

    public boolean seenNumber() {
        return (this.quantity == null && (this.flags & 64) == 0 && (this.flags & 128) == 0) ? false : true;
    }

    public Number getNumber() {
        return getNumber(0);
    }

    public Number getNumber(int parseFlags) {
        boolean sawNaN = (this.flags & 64) != 0;
        boolean sawInfinity = (this.flags & 128) != 0;
        boolean forceBigDecimal = (parseFlags & 4096) != 0;
        boolean integerOnly = (parseFlags & 16) != 0;
        if (sawNaN) {
            return Double.valueOf(Double.NaN);
        }
        if (sawInfinity) {
            if ((1 & this.flags) != 0) {
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            }
            return Double.valueOf(Double.POSITIVE_INFINITY);
        }
        if (this.quantity.isZeroish() && this.quantity.isNegative() && !integerOnly) {
            return Double.valueOf(-0.0d);
        }
        if (this.quantity.fitsInLong() && !forceBigDecimal) {
            return Long.valueOf(this.quantity.toLong(false));
        }
        return this.quantity.toBigDecimal();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isBetterThan(ParsedNumber other) {
        return COMPARATOR.compare(this, other) > 0;
    }
}
