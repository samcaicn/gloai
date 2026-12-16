package android.icu.number;

import android.icu.impl.number.range.RangeMacroProps;
import android.icu.number.NumberRangeFormatter;
import android.icu.number.NumberRangeFormatterSettings;
import android.icu.util.ULocale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class NumberRangeFormatterSettings<T extends NumberRangeFormatterSettings<?>> {
    static final int KEY_COLLAPSE = 5;
    static final int KEY_FORMATTER_1 = 2;
    static final int KEY_FORMATTER_2 = 3;
    static final int KEY_IDENTITY_FALLBACK = 6;
    static final int KEY_LOCALE = 1;
    static final int KEY_MACROS = 0;
    static final int KEY_MAX = 7;
    static final int KEY_SAME_FORMATTERS = 4;
    private final int key;
    private final NumberRangeFormatterSettings<?> parent;
    private volatile RangeMacroProps resolvedMacros;
    private final Object value;

    abstract T create(int i, Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public NumberRangeFormatterSettings(NumberRangeFormatterSettings<?> parent, int key, Object value) {
        this.parent = parent;
        this.key = key;
        this.value = value;
    }

    public T numberFormatterBoth(UnlocalizedNumberFormatter unlocalizedNumberFormatter) {
        return (T) create(4, true).create(2, unlocalizedNumberFormatter);
    }

    public T numberFormatterFirst(UnlocalizedNumberFormatter unlocalizedNumberFormatter) {
        return (T) create(4, false).create(2, unlocalizedNumberFormatter);
    }

    public T numberFormatterSecond(UnlocalizedNumberFormatter unlocalizedNumberFormatter) {
        return (T) create(4, false).create(3, unlocalizedNumberFormatter);
    }

    public T collapse(NumberRangeFormatter.RangeCollapse collapse) {
        return create(5, collapse);
    }

    public T identityFallback(NumberRangeFormatter.RangeIdentityFallback identityFallback) {
        return create(6, identityFallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0024. Please report as an issue. */
    public RangeMacroProps resolve() {
        if (this.resolvedMacros != null) {
            return this.resolvedMacros;
        }
        RangeMacroProps rangeMacroProps = new RangeMacroProps();
        long j = 0;
        NumberRangeFormatterSettings numberRangeFormatterSettings = this;
        while (numberRangeFormatterSettings != null) {
            long j2 = 1 << numberRangeFormatterSettings.key;
            if (0 != (j & j2)) {
                numberRangeFormatterSettings = numberRangeFormatterSettings.parent;
            } else {
                j |= j2;
                switch (numberRangeFormatterSettings.key) {
                    case 0:
                        numberRangeFormatterSettings = numberRangeFormatterSettings.parent;
                        break;
                    case 1:
                        rangeMacroProps.loc = (ULocale) numberRangeFormatterSettings.value;
                        numberRangeFormatterSettings = numberRangeFormatterSettings.parent;
                        break;
                    case 2:
                        rangeMacroProps.formatter1 = (UnlocalizedNumberFormatter) numberRangeFormatterSettings.value;
                        numberRangeFormatterSettings = numberRangeFormatterSettings.parent;
                        break;
                    case 3:
                        rangeMacroProps.formatter2 = (UnlocalizedNumberFormatter) numberRangeFormatterSettings.value;
                        numberRangeFormatterSettings = numberRangeFormatterSettings.parent;
                        break;
                    case 4:
                        rangeMacroProps.sameFormatters = ((Boolean) numberRangeFormatterSettings.value).booleanValue() ? 1 : 0;
                        numberRangeFormatterSettings = numberRangeFormatterSettings.parent;
                        break;
                    case 5:
                        rangeMacroProps.collapse = (NumberRangeFormatter.RangeCollapse) numberRangeFormatterSettings.value;
                        numberRangeFormatterSettings = numberRangeFormatterSettings.parent;
                        break;
                    case 6:
                        rangeMacroProps.identityFallback = (NumberRangeFormatter.RangeIdentityFallback) numberRangeFormatterSettings.value;
                        numberRangeFormatterSettings = numberRangeFormatterSettings.parent;
                        break;
                    default:
                        throw new AssertionError("Unknown key: " + numberRangeFormatterSettings.key);
                }
            }
        }
        if (rangeMacroProps.formatter1 != null) {
            rangeMacroProps.formatter1.resolve().loc = rangeMacroProps.loc;
        }
        if (rangeMacroProps.formatter2 != null) {
            rangeMacroProps.formatter2.resolve().loc = rangeMacroProps.loc;
        }
        this.resolvedMacros = rangeMacroProps;
        return rangeMacroProps;
    }

    public int hashCode() {
        return resolve().hashCode();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof NumberRangeFormatterSettings)) {
            return false;
        }
        return resolve().equals(((NumberRangeFormatterSettings) other).resolve());
    }
}
