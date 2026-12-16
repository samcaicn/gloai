package android.icu.number;

import android.icu.impl.number.MacroProps;
import android.icu.impl.number.Padder;
import android.icu.number.NumberFormatter;
import android.icu.number.NumberFormatterSettings;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.DisplayOptions;
import android.icu.text.NumberingSystem;
import android.icu.util.MeasureUnit;
import android.icu.util.ULocale;
import java.math.RoundingMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class NumberFormatterSettings<T extends NumberFormatterSettings<?>> {
    static final int KEY_DECIMAL = 12;
    static final int KEY_GROUPING = 6;
    static final int KEY_INTEGER = 8;
    static final int KEY_LOCALE = 1;
    static final int KEY_MACROS = 0;
    static final int KEY_MAX = 18;
    static final int KEY_NOTATION = 2;
    static final int KEY_PADDER = 7;
    static final int KEY_PER_UNIT = 15;
    static final int KEY_PRECISION = 4;
    static final int KEY_ROUNDING_MODE = 5;
    static final int KEY_SCALE = 13;
    static final int KEY_SIGN = 11;
    static final int KEY_SYMBOLS = 9;
    static final int KEY_THRESHOLD = 14;
    static final int KEY_UNIT = 3;
    static final int KEY_UNIT_DISPLAY_CASE = 17;
    static final int KEY_UNIT_WIDTH = 10;
    static final int KEY_USAGE = 16;
    private final int key;
    private final NumberFormatterSettings<?> parent;
    private volatile MacroProps resolvedMacros;
    private final Object value;

    abstract T create(int i, Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public NumberFormatterSettings(NumberFormatterSettings<?> parent, int key, Object value) {
        this.parent = parent;
        this.key = key;
        this.value = value;
    }

    public T notation(Notation notation) {
        return create(2, notation);
    }

    public T unit(MeasureUnit unit) {
        return create(3, unit);
    }

    public T perUnit(MeasureUnit perUnit) {
        return create(15, perUnit);
    }

    public T precision(Precision precision) {
        return create(4, precision);
    }

    public T roundingMode(RoundingMode roundingMode) {
        return create(5, roundingMode);
    }

    public T grouping(NumberFormatter.GroupingStrategy strategy) {
        return create(6, strategy);
    }

    public T integerWidth(IntegerWidth style) {
        return create(8, style);
    }

    public T symbols(DecimalFormatSymbols symbols) {
        return create(9, (DecimalFormatSymbols) symbols.clone());
    }

    public T symbols(NumberingSystem ns) {
        return create(9, ns);
    }

    public T unitWidth(NumberFormatter.UnitWidth style) {
        return create(10, style);
    }

    public T sign(NumberFormatter.SignDisplay style) {
        return create(11, style);
    }

    public T decimal(NumberFormatter.DecimalSeparatorDisplay style) {
        return create(12, style);
    }

    public T scale(Scale scale) {
        return create(13, scale);
    }

    public T usage(String usage) {
        if (usage != null && usage.isEmpty()) {
            return create(16, null);
        }
        return create(16, usage);
    }

    public T displayOptions(DisplayOptions displayOptions) {
        if (displayOptions.getGrammaticalCase() == DisplayOptions.GrammaticalCase.UNDEFINED) {
            return create(17, null);
        }
        return create(17, displayOptions.getGrammaticalCase().getIdentifier());
    }

    @Deprecated
    public T unitDisplayCase(String unitDisplayCase) {
        return create(17, unitDisplayCase);
    }

    @Deprecated
    public T macros(MacroProps macros) {
        return create(0, macros);
    }

    @Deprecated
    public T padding(Padder padder) {
        return create(7, padder);
    }

    @Deprecated
    public T threshold(Long threshold) {
        return create(14, threshold);
    }

    public String toSkeleton() {
        return NumberSkeletonImpl.generate(resolve());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MacroProps resolve() {
        if (this.resolvedMacros != null) {
            return this.resolvedMacros;
        }
        MacroProps macros = new MacroProps();
        long seen = 0;
        NumberFormatterSettings numberFormatterSettings = this;
        while (numberFormatterSettings != null) {
            long keyBitmask = 1 << numberFormatterSettings.key;
            if (0 != (seen & keyBitmask)) {
                numberFormatterSettings = numberFormatterSettings.parent;
            } else {
                seen |= keyBitmask;
                switch (numberFormatterSettings.key) {
                    case 0:
                        macros.fallback((MacroProps) numberFormatterSettings.value);
                        break;
                    case 1:
                        macros.loc = (ULocale) numberFormatterSettings.value;
                        break;
                    case 2:
                        macros.notation = (Notation) numberFormatterSettings.value;
                        break;
                    case 3:
                        macros.unit = (MeasureUnit) numberFormatterSettings.value;
                        break;
                    case 4:
                        macros.precision = (Precision) numberFormatterSettings.value;
                        break;
                    case 5:
                        macros.roundingMode = (RoundingMode) numberFormatterSettings.value;
                        break;
                    case 6:
                        macros.grouping = numberFormatterSettings.value;
                        break;
                    case 7:
                        macros.padder = (Padder) numberFormatterSettings.value;
                        break;
                    case 8:
                        macros.integerWidth = (IntegerWidth) numberFormatterSettings.value;
                        break;
                    case 9:
                        macros.symbols = numberFormatterSettings.value;
                        break;
                    case 10:
                        macros.unitWidth = (NumberFormatter.UnitWidth) numberFormatterSettings.value;
                        break;
                    case 11:
                        macros.sign = (NumberFormatter.SignDisplay) numberFormatterSettings.value;
                        break;
                    case 12:
                        macros.decimal = (NumberFormatter.DecimalSeparatorDisplay) numberFormatterSettings.value;
                        break;
                    case 13:
                        macros.scale = (Scale) numberFormatterSettings.value;
                        break;
                    case 14:
                        macros.threshold = (Long) numberFormatterSettings.value;
                        break;
                    case 15:
                        macros.perUnit = (MeasureUnit) numberFormatterSettings.value;
                        break;
                    case 16:
                        macros.usage = (String) numberFormatterSettings.value;
                        break;
                    case 17:
                        macros.unitDisplayCase = (String) numberFormatterSettings.value;
                        break;
                    default:
                        throw new AssertionError("Unknown key: " + numberFormatterSettings.key);
                }
                numberFormatterSettings = numberFormatterSettings.parent;
            }
        }
        this.resolvedMacros = macros;
        return macros;
    }

    public int hashCode() {
        return resolve().hashCode();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof NumberFormatterSettings)) {
            return false;
        }
        return resolve().equals(((NumberFormatterSettings) other).resolve());
    }
}
