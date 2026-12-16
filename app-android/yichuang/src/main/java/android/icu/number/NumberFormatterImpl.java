package android.icu.number;

import android.icu.impl.FormattedStringBuilder;
import android.icu.impl.IllegalIcuArgumentException;
import android.icu.impl.StandardPlural;
import android.icu.impl.number.AffixPatternProvider;
import android.icu.impl.number.CompactData;
import android.icu.impl.number.ConstantAffixModifier;
import android.icu.impl.number.DecimalQuantity;
import android.icu.impl.number.DecimalQuantity_DualStorageBCD;
import android.icu.impl.number.Grouper;
import android.icu.impl.number.LongNameHandler;
import android.icu.impl.number.LongNameMultiplexer;
import android.icu.impl.number.MacroProps;
import android.icu.impl.number.MicroProps;
import android.icu.impl.number.MicroPropsGenerator;
import android.icu.impl.number.MixedUnitLongNameHandler;
import android.icu.impl.number.MultiplierFormatHandler;
import android.icu.impl.number.MutablePatternModifier;
import android.icu.impl.number.Padder;
import android.icu.impl.number.PatternStringParser;
import android.icu.impl.number.RoundingUtils;
import android.icu.impl.number.UnitConversionHandler;
import android.icu.impl.number.UsagePrefsHandler;
import android.icu.number.NumberFormatter;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.NumberFormat;
import android.icu.text.NumberingSystem;
import android.icu.text.PluralRules;
import android.icu.util.Currency;
import android.icu.util.MeasureUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class NumberFormatterImpl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Currency DEFAULT_CURRENCY = Currency.getInstance("XXX");
    final MicroPropsGenerator microPropsGenerator;
    final MicroProps micros = new MicroProps(true);

    public NumberFormatterImpl(MacroProps macros) {
        this.microPropsGenerator = macrosToMicroGenerator(macros, this.micros, true);
    }

    public static MicroProps formatStatic(MacroProps macros, DecimalQuantity inValue, FormattedStringBuilder outString) {
        MicroProps result = preProcessUnsafe(macros, inValue);
        int length = writeNumber(result, inValue, outString, 0);
        writeAffixes(result, outString, 0, length);
        return result;
    }

    public static int getPrefixSuffixStatic(MacroProps macros, byte signum, StandardPlural plural, FormattedStringBuilder output) {
        MicroProps micros = new MicroProps(false);
        MicroPropsGenerator microPropsGenerator = macrosToMicroGenerator(macros, micros, false);
        return getPrefixSuffixImpl(microPropsGenerator, signum, output);
    }

    public MicroProps format(DecimalQuantity inValue, FormattedStringBuilder outString) {
        MicroProps result = preProcess(inValue);
        int length = writeNumber(result, inValue, outString, 0);
        writeAffixes(result, outString, 0, length);
        return result;
    }

    public MicroProps preProcess(DecimalQuantity inValue) {
        MicroProps micros = this.microPropsGenerator.processQuantity(inValue);
        if (micros.integerWidth.maxInt == -1) {
            inValue.setMinInteger(micros.integerWidth.minInt);
        } else {
            inValue.setMinInteger(micros.integerWidth.minInt);
            inValue.applyMaxInteger(micros.integerWidth.maxInt);
        }
        return micros;
    }

    private static MicroProps preProcessUnsafe(MacroProps macros, DecimalQuantity inValue) {
        MicroPropsGenerator microPropsGenerator = macrosToMicroGenerator(macros, new MicroProps(false), false);
        MicroProps micros = microPropsGenerator.processQuantity(inValue);
        if (micros.integerWidth.maxInt == -1) {
            inValue.setMinInteger(micros.integerWidth.minInt);
        } else {
            inValue.setMinInteger(micros.integerWidth.minInt);
            inValue.applyMaxInteger(micros.integerWidth.maxInt);
        }
        return micros;
    }

    public int getPrefixSuffix(byte signum, StandardPlural plural, FormattedStringBuilder output) {
        return getPrefixSuffixImpl(this.microPropsGenerator, signum, output);
    }

    private static int getPrefixSuffixImpl(MicroPropsGenerator generator, byte signum, FormattedStringBuilder output) {
        DecimalQuantity_DualStorageBCD quantity = new DecimalQuantity_DualStorageBCD(0);
        if (signum < 0) {
            quantity.negate();
        }
        MicroProps micros = generator.processQuantity(quantity);
        micros.modMiddle.apply(output, 0, 0);
        return micros.modMiddle.getPrefixLength();
    }

    public MicroProps getRawMicroProps() {
        return this.micros;
    }

    private static boolean unitIsCurrency(MeasureUnit unit) {
        return unit != null && "currency".equals(unit.getType());
    }

    private static boolean unitIsBaseUnit(MeasureUnit unit) {
        return unit == null;
    }

    private static boolean unitIsPercent(MeasureUnit unit) {
        return unit != null && "percent".equals(unit.getSubtype());
    }

    private static boolean unitIsPermille(MeasureUnit unit) {
        return unit != null && "permille".equals(unit.getSubtype());
    }

    private static MicroPropsGenerator macrosToMicroGenerator(MacroProps macros, MicroProps micros, boolean safe) {
        NumberFormatter.UnitWidth unitWidth;
        NumberingSystem ns;
        String pattern;
        NumberingSystem ns2;
        UsagePrefsHandler usagePrefsHandler;
        AffixPatternProvider affixProvider;
        AffixPatternProvider affixProvider2;
        boolean approximately;
        MicroPropsGenerator chain;
        MutablePatternModifier.ImmutablePatternModifier immPatternMod;
        MutablePatternModifier patternMod;
        MicroPropsGenerator chain2;
        PluralRules rules;
        CompactData.CompactType compactType;
        String unitDisplayCase;
        PluralRules pluralRules;
        PluralRules rules2;
        MicroPropsGenerator chain3;
        MeasureUnit unit;
        int patternStyle;
        MicroPropsGenerator chain4 = micros;
        boolean isCurrency = unitIsCurrency(macros.unit);
        boolean isBaseUnit = unitIsBaseUnit(macros.unit);
        boolean isPercent = unitIsPercent(macros.unit);
        boolean isPermille = unitIsPermille(macros.unit);
        boolean isCompactNotation = macros.notation instanceof CompactNotation;
        boolean isAccounting = macros.sign == NumberFormatter.SignDisplay.ACCOUNTING || macros.sign == NumberFormatter.SignDisplay.ACCOUNTING_ALWAYS || macros.sign == NumberFormatter.SignDisplay.ACCOUNTING_EXCEPT_ZERO || macros.sign == NumberFormatter.SignDisplay.ACCOUNTING_NEGATIVE;
        Currency currency = isCurrency ? (Currency) macros.unit : DEFAULT_CURRENCY;
        NumberFormatter.UnitWidth unitWidth2 = NumberFormatter.UnitWidth.SHORT;
        if (macros.unitWidth == null) {
            unitWidth = unitWidth2;
        } else {
            NumberFormatter.UnitWidth unitWidth3 = macros.unitWidth;
            unitWidth = unitWidth3;
        }
        boolean isCldrUnit = (isCurrency || isBaseUnit || (unitWidth != NumberFormatter.UnitWidth.FULL_NAME && ((isPercent || isPermille) && !isCompactNotation))) ? false : true;
        boolean isMixedUnit = isCldrUnit && macros.unit.getType() == null && macros.unit.getComplexity() == MeasureUnit.Complexity.MIXED;
        PluralRules rules3 = macros.rules;
        if (macros.symbols instanceof NumberingSystem) {
            ns = (NumberingSystem) macros.symbols;
        } else {
            ns = NumberingSystem.getInstance(macros.loc);
        }
        micros.nsName = ns.getName();
        micros.gender = "";
        if (macros.symbols instanceof DecimalFormatSymbols) {
            micros.symbols = (DecimalFormatSymbols) macros.symbols;
        } else {
            micros.symbols = DecimalFormatSymbols.forNumberingSystem(macros.loc, ns);
            if (isCurrency) {
                micros.symbols.setCurrency(currency);
            }
        }
        String pattern2 = null;
        if (isCurrency && micros.symbols.getCurrencyPattern() != null) {
            pattern2 = micros.symbols.getCurrencyPattern();
        }
        if (pattern2 != null) {
            pattern = pattern2;
        } else {
            if (isCldrUnit) {
                patternStyle = 0;
            } else if (isPercent || isPermille) {
                patternStyle = 2;
            } else if (!isCurrency || unitWidth == NumberFormatter.UnitWidth.FULL_NAME) {
                patternStyle = 0;
            } else if (isAccounting) {
                patternStyle = 7;
            } else {
                patternStyle = 1;
            }
            pattern = NumberFormat.getPatternForStyleAndNumberingSystem(macros.loc, micros.nsName, patternStyle);
        }
        PatternStringParser.ParsedPatternInfo patternInfo = PatternStringParser.parseToPatternInfo(pattern);
        if (macros.usage == null) {
            ns2 = ns;
            if (!isMixedUnit) {
                usagePrefsHandler = null;
            } else {
                chain4 = new UnitConversionHandler(macros.unit, chain4);
                usagePrefsHandler = null;
            }
        } else {
            if (!isCldrUnit) {
                throw new IllegalIcuArgumentException("We only support \"usage\" when the input unit is specified, and is a CLDR Unit.");
            }
            ns2 = ns;
            UsagePrefsHandler usagePrefsHandler2 = new UsagePrefsHandler(macros.loc, macros.unit, macros.usage, chain4);
            chain4 = usagePrefsHandler2;
            usagePrefsHandler = usagePrefsHandler2;
        }
        if (macros.scale != null) {
            chain4 = new MultiplierFormatHandler(macros.scale, chain4);
        }
        if (macros.precision != null) {
            micros.rounder = macros.precision;
        } else if (isCompactNotation) {
            micros.rounder = Precision.COMPACT_STRATEGY;
        } else if (isCurrency) {
            micros.rounder = Precision.MONETARY_STANDARD;
        } else if (macros.usage != null) {
            micros.rounder = Precision.BOGUS_PRECISION;
        } else {
            micros.rounder = Precision.DEFAULT_MAX_FRAC_6;
        }
        if (macros.roundingMode != null) {
            micros.rounder = micros.rounder.withMode(RoundingUtils.mathContextUnlimited(macros.roundingMode));
        }
        micros.rounder = micros.rounder.withLocaleData(currency);
        if (macros.grouping instanceof Grouper) {
            micros.grouping = (Grouper) macros.grouping;
        } else if (macros.grouping instanceof NumberFormatter.GroupingStrategy) {
            micros.grouping = Grouper.forStrategy((NumberFormatter.GroupingStrategy) macros.grouping);
        } else if (isCompactNotation) {
            micros.grouping = Grouper.forStrategy(NumberFormatter.GroupingStrategy.MIN2);
        } else {
            micros.grouping = Grouper.forStrategy(NumberFormatter.GroupingStrategy.AUTO);
        }
        micros.grouping = micros.grouping.withLocaleData(macros.loc, patternInfo);
        if (macros.padder != null) {
            micros.padding = macros.padder;
        } else {
            micros.padding = Padder.NONE;
        }
        if (macros.integerWidth != null) {
            micros.integerWidth = macros.integerWidth;
        } else {
            micros.integerWidth = IntegerWidth.DEFAULT;
        }
        if (macros.sign != null) {
            micros.sign = macros.sign;
        } else {
            micros.sign = NumberFormatter.SignDisplay.AUTO;
        }
        if (macros.decimal != null) {
            micros.decimal = macros.decimal;
        } else {
            micros.decimal = NumberFormatter.DecimalSeparatorDisplay.AUTO;
        }
        micros.useCurrency = isCurrency;
        if (macros.notation instanceof ScientificNotation) {
            chain4 = ((ScientificNotation) macros.notation).withLocaleData(micros.symbols, safe, chain4);
        } else {
            micros.modInner = ConstantAffixModifier.EMPTY;
        }
        MutablePatternModifier patternMod2 = new MutablePatternModifier(false);
        if (macros.affixProvider != null && (!isCompactNotation || isCurrency == macros.affixProvider.hasCurrencySign())) {
            affixProvider = macros.affixProvider;
        } else {
            affixProvider = patternInfo;
        }
        patternMod2.setPatternInfo(affixProvider, null);
        boolean approximately2 = macros.approximately != null ? macros.approximately.booleanValue() : false;
        patternMod2.setPatternAttributes(micros.sign, isPermille, approximately2);
        if (patternMod2.needsPlurals()) {
            if (rules3 == null) {
                rules3 = PluralRules.forLocale(macros.loc);
            }
            patternMod2.setSymbols(micros.symbols, currency, unitWidth, rules3);
        } else {
            patternMod2.setSymbols(micros.symbols, currency, unitWidth, null);
            rules3 = rules3;
        }
        MutablePatternModifier.ImmutablePatternModifier immPatternMod2 = null;
        if (safe) {
            immPatternMod2 = patternMod2.createImmutable();
        }
        if (!affixProvider.currencyAsDecimal()) {
            affixProvider2 = affixProvider;
        } else {
            affixProvider2 = affixProvider;
            micros.currencyAsDecimal = patternMod2.getCurrencySymbolForUnitWidth();
        }
        if (isCldrUnit) {
            String unitDisplayCase2 = macros.unitDisplayCase;
            if (unitDisplayCase2 == null) {
                unitDisplayCase = null;
            } else {
                unitDisplayCase = macros.unitDisplayCase;
            }
            if (rules3 != null) {
                approximately = approximately2;
            } else {
                approximately = approximately2;
                rules3 = PluralRules.forLocale(macros.loc);
            }
            if (macros.rules != null) {
                pluralRules = macros.rules;
            } else {
                pluralRules = PluralRules.forLocale(macros.loc);
            }
            if (macros.usage != null) {
                chain3 = LongNameMultiplexer.forMeasureUnits(macros.loc, usagePrefsHandler.getOutputUnits(), unitWidth, unitDisplayCase, pluralRules, chain4);
                rules2 = rules3;
            } else if (isMixedUnit) {
                rules2 = rules3;
                chain3 = MixedUnitLongNameHandler.forMeasureUnit(macros.loc, macros.unit, unitWidth, unitDisplayCase, pluralRules, chain4);
            } else {
                rules2 = rules3;
                MeasureUnit unit2 = macros.unit;
                if (macros.perUnit != null) {
                    MeasureUnit unit3 = unit2.product(macros.perUnit.reciprocal());
                    if (unit3.getType() == null) {
                        if (macros.unit.getType() == null || macros.perUnit.getType() == null) {
                            throw new UnsupportedOperationException("perUnit() can only be used if unit and perUnit are both built-ins, or the combination is a built-in");
                        }
                        unit = unit3;
                    } else {
                        unit = unit3;
                    }
                    unit2 = unit;
                }
                chain3 = LongNameHandler.forMeasureUnit(macros.loc, unit2, unitWidth, unitDisplayCase, pluralRules, chain4);
            }
            rules3 = rules2;
            chain = chain3;
        } else {
            approximately = approximately2;
            if (isCurrency && unitWidth == NumberFormatter.UnitWidth.FULL_NAME) {
                if (rules3 == null) {
                    rules3 = PluralRules.forLocale(macros.loc);
                }
                chain = LongNameHandler.forCurrencyLongNames(macros.loc, currency, rules3, chain4);
            } else {
                micros.modOuter = ConstantAffixModifier.EMPTY;
                chain = chain4;
            }
        }
        if (!isCompactNotation) {
            immPatternMod = immPatternMod2;
            patternMod = patternMod2;
            chain2 = chain;
        } else {
            if (rules3 != null) {
                rules = rules3;
            } else {
                rules = PluralRules.forLocale(macros.loc);
            }
            if ((macros.unit instanceof Currency) && macros.unitWidth != NumberFormatter.UnitWidth.FULL_NAME) {
                compactType = CompactData.CompactType.CURRENCY;
            } else {
                compactType = CompactData.CompactType.DECIMAL;
            }
            immPatternMod = immPatternMod2;
            patternMod = patternMod2;
            chain2 = ((CompactNotation) macros.notation).withLocaleData(macros.loc, micros.nsName, compactType, rules, patternMod2, safe, chain);
        }
        if (safe) {
            return immPatternMod.addToChain(chain2);
        }
        return patternMod.addToChain(chain2);
    }

    public static int writeAffixes(MicroProps micros, FormattedStringBuilder string, int start, int end) {
        int length = micros.modInner.apply(string, start, end);
        if (micros.padding.isValid()) {
            micros.padding.padAndApply(micros.modMiddle, micros.modOuter, string, start, end + length);
            return length;
        }
        int length2 = length + micros.modMiddle.apply(string, start, end + length);
        return length2 + micros.modOuter.apply(string, start, end + length2);
    }

    public static int writeNumber(MicroProps micros, DecimalQuantity quantity, FormattedStringBuilder string, int index) {
        if (quantity.isInfinite()) {
            return 0 + string.insert(0 + index, micros.symbols.getInfinity(), NumberFormat.Field.INTEGER);
        }
        if (quantity.isNaN()) {
            return 0 + string.insert(0 + index, micros.symbols.getNaN(), NumberFormat.Field.INTEGER);
        }
        int length = 0 + writeIntegerDigits(micros, quantity, string, 0 + index);
        if (quantity.getLowerDisplayMagnitude() < 0 || micros.decimal == NumberFormatter.DecimalSeparatorDisplay.ALWAYS) {
            if (micros.currencyAsDecimal != null) {
                length += string.insert(length + index, micros.currencyAsDecimal, NumberFormat.Field.CURRENCY);
            } else if (micros.useCurrency) {
                length += string.insert(length + index, micros.symbols.getMonetaryDecimalSeparatorString(), NumberFormat.Field.DECIMAL_SEPARATOR);
            } else {
                length += string.insert(length + index, micros.symbols.getDecimalSeparatorString(), NumberFormat.Field.DECIMAL_SEPARATOR);
            }
        }
        int length2 = length + writeFractionDigits(micros, quantity, string, length + index);
        if (length2 == 0) {
            if (micros.symbols.getCodePointZero() != -1) {
                return length2 + string.insertCodePoint(index, micros.symbols.getCodePointZero(), NumberFormat.Field.INTEGER);
            }
            return length2 + string.insert(index, micros.symbols.getDigitStringsLocal()[0], NumberFormat.Field.INTEGER);
        }
        return length2;
    }

    private static int writeIntegerDigits(MicroProps micros, DecimalQuantity quantity, FormattedStringBuilder string, int index) {
        int insert;
        int length = 0;
        int integerCount = quantity.getUpperDisplayMagnitude() + 1;
        for (int i = 0; i < integerCount; i++) {
            if (micros.grouping.groupAtPosition(i, quantity)) {
                length += string.insert(index, micros.useCurrency ? micros.symbols.getMonetaryGroupingSeparatorString() : micros.symbols.getGroupingSeparatorString(), NumberFormat.Field.GROUPING_SEPARATOR);
            }
            byte nextDigit = quantity.getDigit(i);
            if (micros.symbols.getCodePointZero() != -1) {
                insert = string.insertCodePoint(index, micros.symbols.getCodePointZero() + nextDigit, NumberFormat.Field.INTEGER);
            } else {
                insert = string.insert(index, micros.symbols.getDigitStringsLocal()[nextDigit], NumberFormat.Field.INTEGER);
            }
            length += insert;
        }
        return length;
    }

    private static int writeFractionDigits(MicroProps micros, DecimalQuantity quantity, FormattedStringBuilder string, int index) {
        int insert;
        int length = 0;
        int fractionCount = -quantity.getLowerDisplayMagnitude();
        for (int i = 0; i < fractionCount; i++) {
            byte nextDigit = quantity.getDigit((-i) - 1);
            if (micros.symbols.getCodePointZero() != -1) {
                insert = string.insertCodePoint(length + index, micros.symbols.getCodePointZero() + nextDigit, NumberFormat.Field.FRACTION);
            } else {
                insert = string.insert(length + index, micros.symbols.getDigitStringsLocal()[nextDigit], NumberFormat.Field.FRACTION);
            }
            length += insert;
        }
        return length;
    }
}
