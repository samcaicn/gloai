package android.icu.number;

import android.icu.impl.FormattedStringBuilder;
import android.icu.impl.FormattedValueStringBuilderImpl;
import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.PatternProps;
import android.icu.impl.SimpleFormatterImpl;
import android.icu.impl.StandardPlural;
import android.icu.impl.UResource;
import android.icu.impl.number.DecimalQuantity;
import android.icu.impl.number.MacroProps;
import android.icu.impl.number.MicroProps;
import android.icu.impl.number.Modifier;
import android.icu.impl.number.SimpleModifier;
import android.icu.impl.number.range.PrefixInfixSuffixLengthHelper;
import android.icu.impl.number.range.RangeMacroProps;
import android.icu.impl.number.range.StandardPluralRanges;
import android.icu.number.NumberRangeFormatter;
import android.icu.text.NumberFormat;
import android.icu.util.ULocale;
import android.icu.util.UResourceBundle;
import java.util.MissingResourceException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class NumberRangeFormatterImpl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final NumberFormatterImpl fApproximatelyFormatter;
    final NumberRangeFormatter.RangeCollapse fCollapse;
    final NumberRangeFormatter.RangeIdentityFallback fIdentityFallback;
    final StandardPluralRanges fPluralRanges;
    String fRangePattern;
    final boolean fSameFormatters;
    final NumberFormatterImpl formatterImpl1;
    final NumberFormatterImpl formatterImpl2;

    int identity2d(NumberRangeFormatter.RangeIdentityFallback a, NumberRangeFormatter.RangeIdentityResult b) {
        return a.ordinal() | (b.ordinal() << 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class NumberRangeDataSink extends UResource.Sink {
        String rangePattern;
        StringBuilder sb;

        NumberRangeDataSink(StringBuilder sb) {
            this.sb = sb;
        }

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            UResource.Table miscTable = value.getTable();
            for (int i = 0; miscTable.getKeyAndValue(i, key, value); i++) {
                if (key.contentEquals("range") && !hasRangeData()) {
                    String pattern = value.getString();
                    this.rangePattern = SimpleFormatterImpl.compileToStringMinMaxArguments(pattern, this.sb, 2, 2);
                }
            }
        }

        private boolean hasRangeData() {
            return this.rangePattern != null;
        }

        public boolean isComplete() {
            return hasRangeData();
        }

        public void fillInDefaults() {
            if (!hasRangeData()) {
                this.rangePattern = SimpleFormatterImpl.compileToStringMinMaxArguments("{0}–{1}", this.sb, 2, 2);
            }
        }
    }

    private static void getNumberRangeData(ULocale locale, String nsName, NumberRangeFormatterImpl out) {
        StringBuilder sb = new StringBuilder();
        NumberRangeDataSink sink = new NumberRangeDataSink(sb);
        ICUResourceBundle resource = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, locale);
        sb.append("NumberElements/");
        sb.append(nsName);
        sb.append("/miscPatterns");
        String key = sb.toString();
        try {
            resource.getAllItemsWithFallback(key, sink);
        } catch (MissingResourceException e) {
        }
        if (!sink.isComplete()) {
            resource.getAllItemsWithFallback("NumberElements/latn/miscPatterns", sink);
        }
        sink.fillInDefaults();
        out.fRangePattern = sink.rangePattern;
    }

    public NumberRangeFormatterImpl(RangeMacroProps macros) {
        LocalizedNumberFormatter formatter1;
        LocalizedNumberFormatter formatter2;
        if (macros.formatter1 != null) {
            formatter1 = macros.formatter1.locale(macros.loc);
        } else {
            formatter1 = NumberFormatter.withLocale(macros.loc);
        }
        if (macros.formatter2 != null) {
            formatter2 = macros.formatter2.locale(macros.loc);
        } else {
            formatter2 = NumberFormatter.withLocale(macros.loc);
        }
        this.formatterImpl1 = new NumberFormatterImpl(formatter1.resolve());
        this.formatterImpl2 = new NumberFormatterImpl(formatter2.resolve());
        this.fSameFormatters = macros.sameFormatters != 0;
        this.fCollapse = macros.collapse != null ? macros.collapse : NumberRangeFormatter.RangeCollapse.AUTO;
        this.fIdentityFallback = macros.identityFallback != null ? macros.identityFallback : NumberRangeFormatter.RangeIdentityFallback.APPROXIMATELY;
        String nsName = this.formatterImpl1.getRawMicroProps().nsName;
        if (nsName == null || (!this.fSameFormatters && !nsName.equals(this.formatterImpl2.getRawMicroProps().nsName))) {
            throw new IllegalArgumentException("Both formatters must have same numbering system");
        }
        getNumberRangeData(macros.loc, nsName, this);
        if (this.fSameFormatters && (this.fIdentityFallback == NumberRangeFormatter.RangeIdentityFallback.APPROXIMATELY || this.fIdentityFallback == NumberRangeFormatter.RangeIdentityFallback.APPROXIMATELY_OR_SINGLE_VALUE)) {
            MacroProps approximatelyMacros = new MacroProps();
            approximatelyMacros.approximately = true;
            this.fApproximatelyFormatter = new NumberFormatterImpl(formatter1.macros(approximatelyMacros).resolve());
        } else {
            this.fApproximatelyFormatter = null;
        }
        this.fPluralRanges = StandardPluralRanges.forLocale(macros.loc);
    }

    public FormattedNumberRange format(DecimalQuantity quantity1, DecimalQuantity quantity2, boolean equalBeforeRounding) {
        MicroProps micros2;
        NumberRangeFormatter.RangeIdentityResult identityResult;
        FormattedStringBuilder string = new FormattedStringBuilder();
        MicroProps micros1 = this.formatterImpl1.preProcess(quantity1);
        if (this.fSameFormatters) {
            micros2 = this.formatterImpl1.preProcess(quantity2);
        } else {
            micros2 = this.formatterImpl2.preProcess(quantity2);
        }
        if (!micros1.modInner.semanticallyEquivalent(micros2.modInner) || !micros1.modMiddle.semanticallyEquivalent(micros2.modMiddle) || !micros1.modOuter.semanticallyEquivalent(micros2.modOuter)) {
            formatRange(quantity1, quantity2, string, micros1, micros2);
            return new FormattedNumberRange(string, quantity1, quantity2, NumberRangeFormatter.RangeIdentityResult.NOT_EQUAL);
        }
        if (equalBeforeRounding) {
            identityResult = NumberRangeFormatter.RangeIdentityResult.EQUAL_BEFORE_ROUNDING;
        } else if (quantity1.equals(quantity2)) {
            identityResult = NumberRangeFormatter.RangeIdentityResult.EQUAL_AFTER_ROUNDING;
        } else {
            NumberRangeFormatter.RangeIdentityResult identityResult2 = NumberRangeFormatter.RangeIdentityResult.NOT_EQUAL;
            identityResult = identityResult2;
        }
        switch (identity2d(this.fIdentityFallback, identityResult)) {
            case 0:
            case 1:
            case 16:
                formatSingleValue(quantity1, quantity2, string, micros1, micros2);
                break;
            case 2:
            case 17:
            case 18:
                formatApproximately(quantity1, quantity2, string, micros1, micros2);
                break;
            case 3:
            case 19:
            case 32:
            case 33:
            case 34:
            case 35:
                formatRange(quantity1, quantity2, string, micros1, micros2);
                break;
        }
        return new FormattedNumberRange(string, quantity1, quantity2, identityResult);
    }

    private void formatSingleValue(DecimalQuantity quantity1, DecimalQuantity quantity2, FormattedStringBuilder string, MicroProps micros1, MicroProps micros2) {
        if (this.fSameFormatters) {
            int length = NumberFormatterImpl.writeNumber(micros1, quantity1, string, 0);
            NumberFormatterImpl.writeAffixes(micros1, string, 0, length);
        } else {
            formatRange(quantity1, quantity2, string, micros1, micros2);
        }
    }

    private void formatApproximately(DecimalQuantity quantity1, DecimalQuantity quantity2, FormattedStringBuilder string, MicroProps micros1, MicroProps micros2) {
        if (this.fSameFormatters) {
            quantity1.resetExponent();
            MicroProps microsAppx = this.fApproximatelyFormatter.preProcess(quantity1);
            int length = NumberFormatterImpl.writeNumber(microsAppx, quantity1, string, 0);
            int length2 = length + microsAppx.modInner.apply(string, 0, length);
            microsAppx.modOuter.apply(string, 0, length2 + microsAppx.modMiddle.apply(string, 0, length2));
            return;
        }
        formatRange(quantity1, quantity2, string, micros1, micros2);
    }

    private void formatRange(DecimalQuantity quantity1, DecimalQuantity quantity2, FormattedStringBuilder string, MicroProps micros1, MicroProps micros2) {
        boolean collapseOuter;
        boolean collapseMiddle;
        boolean collapseInner;
        switch (this.fCollapse) {
            case ALL:
            case AUTO:
            case UNIT:
                collapseOuter = micros1.modOuter.semanticallyEquivalent(micros2.modOuter);
                if (!collapseOuter) {
                    collapseMiddle = false;
                    collapseInner = false;
                    break;
                } else {
                    collapseMiddle = micros1.modMiddle.semanticallyEquivalent(micros2.modMiddle);
                    if (!collapseMiddle) {
                        collapseInner = false;
                        break;
                    } else {
                        Modifier mm = micros1.modMiddle;
                        if (this.fCollapse == NumberRangeFormatter.RangeCollapse.UNIT) {
                            if (!mm.containsField(NumberFormat.Field.CURRENCY) && !mm.containsField(NumberFormat.Field.PERCENT)) {
                                collapseMiddle = false;
                            }
                        } else if (this.fCollapse == NumberRangeFormatter.RangeCollapse.AUTO && mm.getCodePointCount() <= 1) {
                            collapseMiddle = false;
                        }
                        if (!collapseMiddle || this.fCollapse != NumberRangeFormatter.RangeCollapse.ALL) {
                            collapseInner = false;
                            break;
                        } else {
                            boolean collapseInner2 = micros1.modInner.semanticallyEquivalent(micros2.modInner);
                            collapseInner = collapseInner2;
                            break;
                        }
                    }
                }
                break;
            default:
                collapseOuter = false;
                collapseMiddle = false;
                collapseInner = false;
                break;
        }
        PrefixInfixSuffixLengthHelper h = new PrefixInfixSuffixLengthHelper();
        SimpleModifier.formatTwoArgPattern(this.fRangePattern, string, 0, h, null);
        boolean repeatInner = !collapseInner && micros1.modInner.getCodePointCount() > 0;
        boolean repeatMiddle = !collapseMiddle && micros1.modMiddle.getCodePointCount() > 0;
        boolean repeatOuter = !collapseOuter && micros1.modOuter.getCodePointCount() > 0;
        if (repeatInner || repeatMiddle || repeatOuter) {
            if (!PatternProps.isWhiteSpace(string.charAt(h.index1()))) {
                h.lengthInfix += string.insertCodePoint(h.index1(), 32, null);
            }
            if (!PatternProps.isWhiteSpace(string.charAt(h.index2() - 1))) {
                h.lengthInfix += string.insertCodePoint(h.index2(), 32, null);
            }
        }
        h.length1 += NumberFormatterImpl.writeNumber(micros1, quantity1, string, h.index0());
        FormattedStringBuilder tempString = new FormattedStringBuilder();
        NumberFormatterImpl.writeNumber(micros2, quantity2, tempString, 0);
        h.length2 += string.insert(h.index2(), tempString);
        if (collapseInner) {
            Modifier mod = resolveModifierPlurals(micros1.modInner, micros2.modInner);
            h.lengthSuffix += mod.apply(string, h.index0(), h.index4());
            h.lengthPrefix += mod.getPrefixLength();
            h.lengthSuffix -= mod.getPrefixLength();
        } else {
            h.length1 += micros1.modInner.apply(string, h.index0(), h.index1());
            h.length2 += micros2.modInner.apply(string, h.index2(), h.index4());
        }
        if (collapseMiddle) {
            Modifier mod2 = resolveModifierPlurals(micros1.modMiddle, micros2.modMiddle);
            h.lengthSuffix += mod2.apply(string, h.index0(), h.index4());
            h.lengthPrefix += mod2.getPrefixLength();
            h.lengthSuffix -= mod2.getPrefixLength();
        } else {
            h.length1 += micros1.modMiddle.apply(string, h.index0(), h.index1());
            h.length2 += micros2.modMiddle.apply(string, h.index2(), h.index4());
        }
        if (collapseOuter) {
            Modifier mod3 = resolveModifierPlurals(micros1.modOuter, micros2.modOuter);
            h.lengthSuffix += mod3.apply(string, h.index0(), h.index4());
            h.lengthPrefix += mod3.getPrefixLength();
            h.lengthSuffix -= mod3.getPrefixLength();
        } else {
            h.length1 += micros1.modOuter.apply(string, h.index0(), h.index1());
            h.length2 += micros2.modOuter.apply(string, h.index2(), h.index4());
        }
        FormattedValueStringBuilderImpl.applySpanRange(string, NumberRangeFormatter.SpanField.NUMBER_RANGE_SPAN, 0, h.index0(), h.index1());
        FormattedValueStringBuilderImpl.applySpanRange(string, NumberRangeFormatter.SpanField.NUMBER_RANGE_SPAN, 1, h.index2(), h.index3());
    }

    Modifier resolveModifierPlurals(Modifier first, Modifier second) {
        Modifier.Parameters firstParameters = first.getParameters();
        if (firstParameters == null) {
            return first;
        }
        Modifier.Parameters secondParameters = second.getParameters();
        if (secondParameters == null) {
            return first;
        }
        StandardPlural resultPlural = this.fPluralRanges.resolve(firstParameters.plural, secondParameters.plural);
        Modifier mod = firstParameters.obj.getModifier(firstParameters.signum, resultPlural);
        return mod;
    }
}
