package android.icu.impl.number;

import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.number.PatternStringParser;
import android.icu.number.NumberFormatter;
import android.icu.util.ULocale;
import android.icu.util.UResourceBundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class Grouper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final short grouping1;
    private final short grouping2;
    private final short minGrouping;
    private static final Grouper GROUPER_NEVER = new Grouper(-1, -1, -2);
    private static final Grouper GROUPER_MIN2 = new Grouper(-2, -2, -3);
    private static final Grouper GROUPER_AUTO = new Grouper(-2, -2, -2);
    private static final Grouper GROUPER_ON_ALIGNED = new Grouper(-4, -4, 1);
    private static final Grouper GROUPER_WESTERN = new Grouper(3, 3, 1);
    private static final Grouper GROUPER_INDIC = new Grouper(3, 2, 1);
    private static final Grouper GROUPER_WESTERN_MIN2 = new Grouper(3, 3, 2);
    private static final Grouper GROUPER_INDIC_MIN2 = new Grouper(3, 2, 2);

    public static Grouper forStrategy(NumberFormatter.GroupingStrategy grouping) {
        switch (grouping) {
            case OFF:
                return GROUPER_NEVER;
            case MIN2:
                return GROUPER_MIN2;
            case AUTO:
                return GROUPER_AUTO;
            case ON_ALIGNED:
                return GROUPER_ON_ALIGNED;
            case THOUSANDS:
                return GROUPER_WESTERN;
            default:
                throw new AssertionError();
        }
    }

    public static Grouper forProperties(DecimalFormatProperties properties) {
        if (!properties.getGroupingUsed()) {
            return GROUPER_NEVER;
        }
        short grouping1 = (short) properties.getGroupingSize();
        short grouping2 = (short) properties.getSecondaryGroupingSize();
        short minGrouping = (short) properties.getMinimumGroupingDigits();
        short grouping12 = (grouping1 <= 0 && grouping2 > 0) ? grouping2 : grouping1;
        return getInstance(grouping12, grouping2 > 0 ? grouping2 : grouping12, minGrouping);
    }

    public static Grouper getInstance(short grouping1, short grouping2, short minGrouping) {
        if (grouping1 == -1) {
            return GROUPER_NEVER;
        }
        if (grouping1 == 3 && grouping2 == 3 && minGrouping == 1) {
            return GROUPER_WESTERN;
        }
        if (grouping1 == 3 && grouping2 == 2 && minGrouping == 1) {
            return GROUPER_INDIC;
        }
        if (grouping1 == 3 && grouping2 == 3 && minGrouping == 2) {
            return GROUPER_WESTERN_MIN2;
        }
        if (grouping1 == 3 && grouping2 == 2 && minGrouping == 2) {
            return GROUPER_INDIC_MIN2;
        }
        return new Grouper(grouping1, grouping2, minGrouping);
    }

    private static short getMinGroupingForLocale(ULocale locale) {
        ICUResourceBundle resource = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, locale);
        String result = resource.getStringWithFallback("NumberElements/minimumGroupingDigits");
        return Short.parseShort(result);
    }

    private Grouper(short grouping1, short grouping2, short minGrouping) {
        this.grouping1 = grouping1;
        this.grouping2 = grouping2;
        this.minGrouping = minGrouping;
    }

    public Grouper withLocaleData(ULocale locale, PatternStringParser.ParsedPatternInfo patternInfo) {
        short minGrouping;
        if (this.minGrouping == -2) {
            minGrouping = getMinGroupingForLocale(locale);
        } else {
            short minGrouping2 = this.minGrouping;
            if (minGrouping2 == -3) {
                minGrouping = (short) Math.max(2, (int) getMinGroupingForLocale(locale));
            } else {
                minGrouping = this.minGrouping;
            }
        }
        if (this.grouping1 != -2 && this.grouping2 != -4) {
            if (minGrouping == this.minGrouping) {
                return this;
            }
            return getInstance(this.grouping1, this.grouping2, minGrouping);
        }
        short grouping1 = (short) (patternInfo.positive.groupingSizes & 65535);
        short grouping2 = (short) ((patternInfo.positive.groupingSizes >>> 16) & 65535);
        short grouping3 = (short) (65535 & (patternInfo.positive.groupingSizes >>> 32));
        if (grouping2 == -1) {
            grouping1 = this.grouping1 == -4 ? (short) 3 : (short) -1;
        }
        if (grouping3 == -1) {
            grouping2 = grouping1;
        }
        return getInstance(grouping1, grouping2, minGrouping);
    }

    public boolean groupAtPosition(int position, DecimalQuantity value) {
        int position2;
        return this.grouping1 != -1 && this.grouping1 != 0 && (position2 = position - this.grouping1) >= 0 && position2 % this.grouping2 == 0 && (value.getUpperDisplayMagnitude() - this.grouping1) + 1 >= this.minGrouping;
    }

    public short getPrimary() {
        return this.grouping1;
    }

    public short getSecondary() {
        return this.grouping2;
    }
}
