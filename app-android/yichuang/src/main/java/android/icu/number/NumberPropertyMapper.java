package android.icu.number;

import android.icu.impl.number.AffixPatternProvider;
import android.icu.impl.number.CustomSymbolCurrency;
import android.icu.impl.number.DecimalFormatProperties;
import android.icu.impl.number.Grouper;
import android.icu.impl.number.MacroProps;
import android.icu.impl.number.Padder;
import android.icu.impl.number.PatternStringParser;
import android.icu.impl.number.PatternStringUtils;
import android.icu.impl.number.PropertiesAffixPatternProvider;
import android.icu.impl.number.RoundingUtils;
import android.icu.number.NumberFormatter;
import android.icu.number.Precision;
import android.icu.text.CompactDecimalFormat;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.PluralRules;
import android.icu.util.Currency;
import android.icu.util.ULocale;
import java.math.BigDecimal;
import java.math.MathContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class NumberPropertyMapper {
    NumberPropertyMapper() {
    }

    public static UnlocalizedNumberFormatter create(DecimalFormatProperties properties, DecimalFormatSymbols symbols) {
        MacroProps macros = oldToNew(properties, symbols, null);
        return NumberFormatter.with().macros(macros);
    }

    public static UnlocalizedNumberFormatter create(DecimalFormatProperties properties, DecimalFormatSymbols symbols, DecimalFormatProperties exportedProperties) {
        MacroProps macros = oldToNew(properties, symbols, exportedProperties);
        return NumberFormatter.with().macros(macros);
    }

    public static UnlocalizedNumberFormatter create(String pattern, DecimalFormatSymbols symbols) {
        DecimalFormatProperties properties = PatternStringParser.parseToProperties(pattern);
        return create(properties, symbols);
    }

    public static MacroProps oldToNew(DecimalFormatProperties properties, DecimalFormatSymbols symbols, DecimalFormatProperties exportedProperties) {
        int minFrac;
        int maxFrac;
        int minInt;
        int i;
        int maxInt;
        Precision rounding;
        int i2;
        int i3;
        Precision rounding_;
        BigDecimal increment_;
        int maxInt2;
        MacroProps macros = new MacroProps();
        ULocale locale = symbols.getULocale();
        macros.symbols = symbols;
        PluralRules rules = properties.getPluralRules();
        if (rules == null && properties.getCurrencyPluralInfo() != null) {
            rules = properties.getCurrencyPluralInfo().getPluralRules();
        }
        macros.rules = rules;
        AffixPatternProvider affixProvider = PropertiesAffixPatternProvider.forProperties(properties);
        macros.affixProvider = affixProvider;
        boolean useCurrency = (properties.getCurrency() == null && properties.getCurrencyPluralInfo() == null && properties.getCurrencyUsage() == null && !affixProvider.hasCurrencySign()) ? false : true;
        Currency currency = CustomSymbolCurrency.resolve(properties.getCurrency(), locale, symbols);
        Currency.CurrencyUsage currencyUsage = properties.getCurrencyUsage();
        boolean explicitCurrencyUsage = currencyUsage != null;
        if (!explicitCurrencyUsage) {
            currencyUsage = Currency.CurrencyUsage.STANDARD;
        }
        if (useCurrency) {
            macros.unit = currency;
        }
        int maxInt3 = properties.getMaximumIntegerDigits();
        int minInt2 = properties.getMinimumIntegerDigits();
        int maxFrac2 = properties.getMaximumFractionDigits();
        int minFrac2 = properties.getMinimumFractionDigits();
        int minSig = properties.getMinimumSignificantDigits();
        int maxSig = properties.getMaximumSignificantDigits();
        BigDecimal roundingIncrement = properties.getRoundingIncrement();
        MathContext mathContext = RoundingUtils.getMathContextOrUnlimited(properties);
        boolean explicitMinMaxFrac = (minFrac2 == -1 && maxFrac2 == -1) ? false : true;
        boolean explicitMinMaxSig = (minSig == -1 && maxSig == -1) ? false : true;
        if (useCurrency) {
            if (minFrac2 == -1 && maxFrac2 == -1) {
                minFrac2 = currency.getDefaultFractionDigits(currencyUsage);
                maxFrac2 = currency.getDefaultFractionDigits(currencyUsage);
            } else if (minFrac2 == -1) {
                minFrac2 = Math.min(maxFrac2, currency.getDefaultFractionDigits(currencyUsage));
            } else if (maxFrac2 == -1) {
                maxFrac2 = Math.max(minFrac2, currency.getDefaultFractionDigits(currencyUsage));
            }
        }
        if (minInt2 == 0 && maxFrac2 != 0) {
            minFrac = (minFrac2 < 0 || (minFrac2 == 0 && maxInt3 == 0)) ? 1 : minFrac2;
            maxFrac = maxFrac2 < 0 ? -1 : maxFrac2 < minFrac ? minFrac : maxFrac2;
            minInt = 0;
            maxInt = (maxInt3 >= 0 && maxInt3 <= 999) ? maxInt3 : -1;
        } else {
            minFrac = minFrac2 < 0 ? 0 : minFrac2;
            maxFrac = maxFrac2 < 0 ? -1 : maxFrac2 < minFrac ? minFrac : maxFrac2;
            minInt = (minInt2 > 0 && minInt2 <= 999) ? minInt2 : 1;
            if (maxInt3 < 0) {
                i = -1;
            } else if (maxInt3 < minInt) {
                i = minInt;
            } else {
                i = maxInt3 > 999 ? -1 : maxInt3;
            }
            maxInt = i;
        }
        if (explicitCurrencyUsage) {
            Precision rounding2 = Precision.constructCurrency(currencyUsage).withCurrency(currency);
            rounding = rounding2;
        } else if (roundingIncrement != null) {
            if (PatternStringUtils.ignoreRoundingIncrement(roundingIncrement, maxFrac)) {
                Precision rounding3 = Precision.constructFraction(minFrac, maxFrac);
                rounding = rounding3;
            } else {
                if (minFrac > roundingIncrement.scale()) {
                    roundingIncrement = roundingIncrement.setScale(minFrac);
                }
                Precision rounding4 = Precision.constructIncrement(roundingIncrement);
                rounding = rounding4;
            }
        } else if (explicitMinMaxSig) {
            if (minSig < 1) {
                i2 = 1;
            } else {
                i2 = minSig > 999 ? RoundingUtils.MAX_INT_FRAC_SIG : minSig;
            }
            minSig = i2;
            if (maxSig < 0) {
                i3 = RoundingUtils.MAX_INT_FRAC_SIG;
            } else if (maxSig < minSig) {
                i3 = minSig;
            } else {
                i3 = RoundingUtils.MAX_INT_FRAC_SIG;
                if (maxSig <= 999) {
                    i3 = maxSig;
                }
            }
            maxSig = i3;
            Precision rounding5 = Precision.constructSignificant(minSig, maxSig);
            rounding = rounding5;
        } else if (explicitMinMaxFrac) {
            Precision rounding6 = Precision.constructFraction(minFrac, maxFrac);
            rounding = rounding6;
        } else if (!useCurrency) {
            rounding = null;
        } else {
            Precision rounding7 = Precision.constructCurrency(currencyUsage);
            rounding = rounding7;
        }
        if (rounding != null) {
            rounding = rounding.withMode(mathContext);
            macros.precision = rounding;
        }
        macros.integerWidth = IntegerWidth.zeroFillTo(minInt).truncateAt(maxInt);
        macros.grouping = Grouper.forProperties(properties);
        if (properties.getFormatWidth() > 0) {
            macros.padder = Padder.forProperties(properties);
        }
        macros.decimal = properties.getDecimalSeparatorAlwaysShown() ? NumberFormatter.DecimalSeparatorDisplay.ALWAYS : NumberFormatter.DecimalSeparatorDisplay.AUTO;
        macros.sign = properties.getSignAlwaysShown() ? NumberFormatter.SignDisplay.ALWAYS : NumberFormatter.SignDisplay.AUTO;
        if (properties.getMinimumExponentDigits() != -1) {
            if (maxInt > 8) {
                int maxInt4 = minInt;
                macros.integerWidth = IntegerWidth.zeroFillTo(minInt).truncateAt(maxInt4);
                maxInt = maxInt4;
            } else if (maxInt > minInt && minInt > 1) {
                minInt = 1;
                macros.integerWidth = IntegerWidth.zeroFillTo(1).truncateAt(maxInt);
            }
            int engineering = maxInt < 0 ? -1 : maxInt;
            macros.notation = new ScientificNotation(engineering, engineering == minInt, properties.getMinimumExponentDigits(), properties.getExponentSignAlwaysShown() ? NumberFormatter.SignDisplay.ALWAYS : NumberFormatter.SignDisplay.AUTO);
            if (macros.precision instanceof FractionPrecision) {
                int maxInt_ = properties.getMaximumIntegerDigits();
                int minInt_ = properties.getMinimumIntegerDigits();
                int minFrac_ = properties.getMinimumFractionDigits();
                int maxFrac_ = properties.getMaximumFractionDigits();
                if (minInt_ == 0 && maxFrac_ == 0) {
                    macros.precision = Precision.constructInfinite().withMode(mathContext);
                    maxInt2 = maxInt;
                } else if (minInt_ != 0 || minFrac_ != 0) {
                    maxInt2 = maxInt;
                    int maxSig_ = minInt_ + maxFrac_;
                    if (maxInt_ > minInt_ && minInt_ > 1) {
                        minInt_ = 1;
                    }
                    macros.precision = Precision.constructSignificant(minInt_ + minFrac_, maxSig_).withMode(mathContext);
                } else {
                    maxInt2 = maxInt;
                    macros.precision = Precision.constructSignificant(1, maxFrac_ + 1).withMode(mathContext);
                }
            } else {
                maxInt2 = maxInt;
            }
            maxInt = maxInt2;
        }
        if (properties.getCompactStyle() != null) {
            if (properties.getCompactCustomData() != null) {
                macros.notation = new CompactNotation(properties.getCompactCustomData());
            } else if (properties.getCompactStyle() == CompactDecimalFormat.CompactStyle.LONG) {
                macros.notation = Notation.compactLong();
            } else {
                macros.notation = Notation.compactShort();
            }
        }
        macros.scale = RoundingUtils.scaleFromProperties(properties);
        if (exportedProperties != null) {
            exportedProperties.setCurrency(currency);
            exportedProperties.setMathContext(mathContext);
            exportedProperties.setRoundingMode(mathContext.getRoundingMode());
            exportedProperties.setMinimumIntegerDigits(minInt);
            exportedProperties.setMaximumIntegerDigits(maxInt == -1 ? Integer.MAX_VALUE : maxInt);
            if (rounding instanceof CurrencyPrecision) {
                rounding_ = ((CurrencyPrecision) rounding).withCurrency(currency);
            } else {
                rounding_ = rounding;
            }
            int minFrac_2 = minFrac;
            int maxFrac_2 = maxFrac;
            int minSig_ = minSig;
            int maxSig_2 = maxSig;
            if (rounding_ instanceof Precision.FractionRounderImpl) {
                minFrac_2 = ((Precision.FractionRounderImpl) rounding_).minFrac;
                maxFrac_2 = ((Precision.FractionRounderImpl) rounding_).maxFrac;
                increment_ = null;
            } else if (rounding_ instanceof Precision.IncrementRounderImpl) {
                increment_ = ((Precision.IncrementRounderImpl) rounding_).increment;
                minFrac_2 = increment_.scale();
                maxFrac_2 = increment_.scale();
            } else if (!(rounding_ instanceof Precision.SignificantRounderImpl)) {
                increment_ = null;
            } else {
                minSig_ = ((Precision.SignificantRounderImpl) rounding_).minSig;
                maxSig_2 = ((Precision.SignificantRounderImpl) rounding_).maxSig;
                increment_ = null;
            }
            exportedProperties.setMinimumFractionDigits(minFrac_2);
            exportedProperties.setMaximumFractionDigits(maxFrac_2);
            exportedProperties.setMinimumSignificantDigits(minSig_);
            exportedProperties.setMaximumSignificantDigits(maxSig_2);
            exportedProperties.setRoundingIncrement(increment_);
        }
        return macros;
    }
}
