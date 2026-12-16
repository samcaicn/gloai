package android.icu.message2;

import android.icu.math.BigDecimal;
import android.icu.message2.NumberFormatterFactory;
import android.icu.number.FormattedNumber;
import android.icu.number.LocalizedNumberFormatter;
import android.icu.number.Notation;
import android.icu.number.NumberFormatter;
import android.icu.number.Precision;
import android.icu.number.Scale;
import android.icu.number.UnlocalizedNumberFormatter;
import android.icu.text.FormattedValue;
import android.icu.text.NumberingSystem;
import android.icu.text.PluralRules;
import android.icu.util.CurrencyAmount;
import android.icu.util.MeasureUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class NumberFormatterFactory implements FormatterFactory, SelectorFactory {
    private final String kind;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public NumberFormatterFactory(String kind) {
        char c;
        switch (kind.hashCode()) {
            case -1034364087:
                if (kind.equals("number")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1958052158:
                if (kind.equals("integer")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 1:
                break;
            default:
                kind = "number";
                break;
        }
        this.kind = kind;
    }

    @Override // android.icu.message2.FormatterFactory
    public Formatter createFormatter(Locale locale, Map<String, Object> fixedOptions) {
        return new NumberFormatterImpl(locale, fixedOptions, this.kind);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.icu.message2.SelectorFactory
    public Selector createSelector(Locale locale, Map<String, Object> fixedOptions) {
        char c;
        PluralRules.PluralType pluralType;
        String type = OptUtils.getString(fixedOptions, "select", "");
        switch (type.hashCode()) {
            case -1206994319:
                if (type.equals("ordinal")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -7612640:
                if (type.equals("cardinal")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                pluralType = PluralRules.PluralType.ORDINAL;
                break;
            default:
                pluralType = PluralRules.PluralType.CARDINAL;
                break;
        }
        PluralRules rules = PluralRules.forLocale(locale, pluralType);
        return new PluralSelectorImpl(locale, rules, fixedOptions, this.kind);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    static class NumberFormatterImpl implements Formatter {
        final boolean advanced;
        private final Map<String, Object> fixedOptions;
        private final LocalizedNumberFormatter icuFormatter;
        private final String kind;
        private final Locale locale;

        NumberFormatterImpl(Locale locale, Map<String, Object> fixedOptions, String kind) {
            this.locale = locale;
            this.fixedOptions = new HashMap(fixedOptions);
            String skeleton = OptUtils.getString(fixedOptions, "icu:skeleton");
            boolean fancy = skeleton != null;
            this.icuFormatter = NumberFormatterFactory.formatterForOptions(locale, fixedOptions, kind);
            this.advanced = fancy;
            this.kind = kind;
        }

        LocalizedNumberFormatter getIcuFormatter() {
            return this.icuFormatter;
        }

        @Override // android.icu.message2.Formatter
        public String formatToString(Object toFormat, Map<String, Object> variableOptions) {
            return format(toFormat, variableOptions).toString();
        }

        @Override // android.icu.message2.Formatter
        public FormattedPlaceholder format(Object toFormat, Map<String, Object> variableOptions) {
            LocalizedNumberFormatter realFormatter;
            FormattedValue result;
            if (variableOptions.isEmpty()) {
                realFormatter = this.icuFormatter;
            } else {
                Map<String, Object> mergedOptions = new HashMap<>(this.fixedOptions);
                mergedOptions.putAll(variableOptions);
                realFormatter = NumberFormatterFactory.formatterForOptions(this.locale, mergedOptions, this.kind);
            }
            Integer offset = OptUtils.getInteger(variableOptions, "icu:offset");
            if (offset == null && this.fixedOptions != null) {
                offset = OptUtils.getInteger(this.fixedOptions, "icu:offset");
            }
            if (offset == null) {
                offset = 0;
            }
            if (toFormat == null) {
                throw new NullPointerException("Argument to format can't be null");
            }
            if (toFormat instanceof Double) {
                result = realFormatter.format(((Double) toFormat).doubleValue() - offset.intValue());
            } else if (toFormat instanceof Long) {
                result = realFormatter.format(((Long) toFormat).longValue() - offset.intValue());
            } else if (toFormat instanceof Integer) {
                result = realFormatter.format(((Integer) toFormat).intValue() - offset.intValue());
            } else if (toFormat instanceof BigDecimal) {
                BigDecimal bd = (BigDecimal) toFormat;
                result = realFormatter.format(bd.subtract(BigDecimal.valueOf(offset.intValue())));
            } else if (toFormat instanceof Number) {
                result = realFormatter.format(((Number) toFormat).doubleValue() - offset.intValue());
            } else if (toFormat instanceof CurrencyAmount) {
                result = realFormatter.format((CurrencyAmount) toFormat);
            } else {
                String strValue = Objects.toString(toFormat);
                Number nrValue = OptUtils.asNumber(strValue);
                if (nrValue != null) {
                    result = realFormatter.format(nrValue.doubleValue() - offset.intValue());
                } else {
                    result = new PlainStringFormattedValue("{|" + strValue + "|}");
                }
            }
            return new FormattedPlaceholder(toFormat, result);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class PluralSelectorImpl implements Selector {
        private static final String NO_MATCH = "�NO_MATCH\ufffe";
        private Map<String, Object> fixedOptions;
        private LocalizedNumberFormatter icuFormatter;
        private final PluralRules rules;

        private PluralSelectorImpl(Locale locale, PluralRules rules, Map<String, Object> fixedOptions, String kind) {
            this.rules = rules;
            this.fixedOptions = fixedOptions;
            this.icuFormatter = NumberFormatterFactory.formatterForOptions(locale, fixedOptions, kind);
        }

        @Override // android.icu.message2.Selector
        public List<String> matches(Object value, List<String> keys, Map<String, Object> variableOptions) {
            List<String> result = new ArrayList<>();
            if (value == null) {
                return result;
            }
            for (String key : keys) {
                if (matches(value, key, variableOptions)) {
                    result.add(key);
                } else {
                    result.add(NO_MATCH);
                }
            }
            result.sort(new Comparator() { // from class: android.icu.message2.NumberFormatterFactory$PluralSelectorImpl$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int pluralComparator;
                    pluralComparator = NumberFormatterFactory.PluralSelectorImpl.pluralComparator((String) obj, (String) obj2);
                    return pluralComparator;
                }
            });
            return result;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int pluralComparator(String o1, String o2) {
            if (o1.equals(o2)) {
                return 0;
            }
            if (NO_MATCH.equals(o1)) {
                return 1;
            }
            if (NO_MATCH.equals(o2)) {
                return -1;
            }
            if ("*".equals(o1)) {
                return 1;
            }
            if ("*".equals(o2) || OptUtils.asNumber(o1) != null) {
                return -1;
            }
            if (OptUtils.asNumber(o2) != null) {
                return 1;
            }
            return o1.compareTo(o2);
        }

        private boolean matches(Object value, String key, Map<String, Object> variableOptions) {
            if ("*".equals(key)) {
                return true;
            }
            Integer offset = OptUtils.getInteger(variableOptions, "icu:offset");
            if (offset == null && this.fixedOptions != null) {
                offset = OptUtils.getInteger(this.fixedOptions, "icu:offset");
            }
            if (offset == null) {
                offset = 0;
            }
            Double.valueOf(Double.MIN_VALUE);
            if (value instanceof FormattedPlaceholder) {
                FormattedPlaceholder fph = (FormattedPlaceholder) value;
                value = fph.getInput();
            }
            if (!(value instanceof Number)) {
                return false;
            }
            Number valToCheck = Double.valueOf(((Number) value).doubleValue());
            Number keyNrVal = OptUtils.asNumber(key);
            if (keyNrVal != null && valToCheck.doubleValue() == keyNrVal.doubleValue()) {
                return true;
            }
            FormattedNumber formatted = this.icuFormatter.format(valToCheck.doubleValue() - offset.intValue());
            String match = this.rules.select(formatted);
            if (match.equals(PluralRules.KEYWORD_OTHER)) {
                match = "*";
            }
            return match.equals(key);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static LocalizedNumberFormatter formatterForOptions(Locale locale, Map<String, Object> fixedOptions, String kind) {
        char c;
        NumberFormatter.SignDisplay signDisplay;
        char c2;
        NumberFormatter.GroupingStrategy grp;
        char c3;
        Notation notation;
        boolean z;
        String skeleton = OptUtils.getString(fixedOptions, "icu:skeleton");
        if (skeleton != null) {
            return NumberFormatter.forSkeleton(skeleton).locale(locale);
        }
        UnlocalizedNumberFormatter nf = NumberFormatter.with();
        if ("number".equals(kind)) {
            String string = OptUtils.getString(fixedOptions, "notation", "standard");
            switch (string.hashCode()) {
                case 950483747:
                    if (string.equals("compact")) {
                        c3 = 2;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1312628413:
                    if (string.equals("standard")) {
                        c3 = 3;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1341032489:
                    if (string.equals("scientific")) {
                        c3 = 0;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1706610451:
                    if (string.equals("engineering")) {
                        c3 = 1;
                        break;
                    }
                    c3 = 65535;
                    break;
                default:
                    c3 = 65535;
                    break;
            }
            switch (c3) {
                case 0:
                    notation = Notation.scientific();
                    break;
                case 1:
                    notation = Notation.engineering();
                    break;
                case 2:
                    String string2 = OptUtils.getString(fixedOptions, "compactDisplay", "short");
                    switch (string2.hashCode()) {
                        case 3327612:
                            if (string2.equals("long")) {
                                z = false;
                                break;
                            }
                            z = -1;
                            break;
                        case 109413500:
                            if (string2.equals("short")) {
                                z = true;
                                break;
                            }
                            z = -1;
                            break;
                        default:
                            z = -1;
                            break;
                    }
                    switch (z) {
                        case false:
                            notation = Notation.compactLong();
                            break;
                        default:
                            notation = Notation.compactShort();
                            break;
                    }
                default:
                    notation = Notation.simple();
                    break;
            }
            nf = nf.notation(notation);
            if (OptUtils.getString(fixedOptions, "style", "decimal").equals("percent")) {
                nf = nf.unit(MeasureUnit.PERCENT).scale(Scale.powerOfTen(2));
            }
            Integer option = OptUtils.getInteger(fixedOptions, "minimumFractionDigits");
            if (option != null) {
                nf = nf.precision(Precision.minFraction(option.intValue()));
            }
            Integer option2 = OptUtils.getInteger(fixedOptions, "maximumFractionDigits");
            if (option2 != null) {
                nf = nf.precision(Precision.maxFraction(option2.intValue()));
            }
            Integer option3 = OptUtils.getInteger(fixedOptions, "minimumSignificantDigits");
            if (option3 != null) {
                nf = nf.precision(Precision.minSignificantDigits(option3.intValue()));
            }
        }
        String strOption = OptUtils.getString(fixedOptions, "numberingSystem", "");
        if (!strOption.isEmpty()) {
            NumberingSystem ns = NumberingSystem.getInstanceByName(strOption.toLowerCase(Locale.US));
            nf = nf.symbols(ns);
        }
        OptUtils.getInteger(fixedOptions, "minimumIntegerDigits");
        Integer option4 = OptUtils.getInteger(fixedOptions, "maximumSignificantDigits");
        if (option4 != null) {
            nf = nf.precision(Precision.maxSignificantDigits(option4.intValue()));
        }
        String strOption2 = OptUtils.getString(fixedOptions, "signDisplay", "auto");
        switch (strOption2.hashCode()) {
            case -1414557169:
                if (strOption2.equals("always")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1314700447:
                if (strOption2.equals("exceptZero")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3005871:
                if (strOption2.equals("auto")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 104712844:
                if (strOption2.equals("never")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 921111605:
                if (strOption2.equals("negative")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                signDisplay = NumberFormatter.SignDisplay.ALWAYS;
                break;
            case 1:
                signDisplay = NumberFormatter.SignDisplay.EXCEPT_ZERO;
                break;
            case 2:
                signDisplay = NumberFormatter.SignDisplay.NEGATIVE;
                break;
            case 3:
                signDisplay = NumberFormatter.SignDisplay.NEVER;
                break;
            default:
                signDisplay = NumberFormatter.SignDisplay.AUTO;
                break;
        }
        UnlocalizedNumberFormatter nf2 = nf.sign(signDisplay);
        String strOption3 = OptUtils.getString(fixedOptions, "useGrouping", "auto");
        switch (strOption3.hashCode()) {
            case -1414557169:
                if (strOption3.equals("always")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 3005871:
                if (strOption3.equals("auto")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 3351584:
                if (strOption3.equals("min2")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 104712844:
                if (strOption3.equals("never")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                grp = NumberFormatter.GroupingStrategy.ON_ALIGNED;
                break;
            case 1:
                grp = NumberFormatter.GroupingStrategy.OFF;
                break;
            case 2:
                grp = NumberFormatter.GroupingStrategy.MIN2;
                break;
            default:
                grp = NumberFormatter.GroupingStrategy.AUTO;
                break;
        }
        UnlocalizedNumberFormatter nf3 = nf2.grouping(grp);
        if (kind.equals("integer")) {
            nf3 = nf3.precision(Precision.integer());
        }
        return nf3.locale(locale);
    }
}
