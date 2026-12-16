package android.icu.impl.number;

import android.icu.impl.CurrencyData;
import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.PatternProps;
import android.icu.impl.SimpleFormatterImpl;
import android.icu.impl.StandardPlural;
import android.icu.impl.UResource;
import android.icu.impl.locale.BaseLocale;
import android.icu.impl.number.LongNameMultiplexer;
import android.icu.impl.number.Modifier;
import android.icu.impl.units.MeasureUnitImpl;
import android.icu.impl.units.SingleUnitImpl;
import android.icu.lang.UCharacter;
import android.icu.number.NumberFormatter;
import android.icu.text.NumberFormat;
import android.icu.text.PluralRules;
import android.icu.util.Currency;
import android.icu.util.ICUException;
import android.icu.util.MeasureUnit;
import android.icu.util.ULocale;
import android.icu.util.UResourceBundle;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.MissingResourceException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class LongNameHandler implements MicroPropsGenerator, ModifierStore, LongNameMultiplexer.ParentlessMicroPropsGenerator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int ARRAY_LENGTH;
    private static final int DNAM_INDEX;
    private static final int GENDER_INDEX;
    private static final int PER_INDEX;
    private static int i;
    private String gender = "";
    private final Map<StandardPlural, SimpleModifier> modifiers;
    private final MicroPropsGenerator parent;
    private final PluralRules rules;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum PlaceholderPosition {
        NONE,
        BEGINNING,
        MIDDLE,
        END
    }

    static {
        i = 0;
        int i2 = StandardPlural.COUNT;
        int i3 = i;
        i = i3 + 1;
        DNAM_INDEX = i2 + i3;
        int i4 = StandardPlural.COUNT;
        int i5 = i;
        i = i5 + 1;
        PER_INDEX = i4 + i5;
        int i6 = StandardPlural.COUNT;
        int i7 = i;
        i = i7 + 1;
        GENDER_INDEX = i6 + i7;
        int i8 = StandardPlural.COUNT;
        int i9 = i;
        i = i9 + 1;
        ARRAY_LENGTH = i8 + i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getIndex(String pluralKeyword) {
        if (pluralKeyword.equals("dnam")) {
            return DNAM_INDEX;
        }
        if (pluralKeyword.equals("per")) {
            return PER_INDEX;
        }
        if (pluralKeyword.equals("gender")) {
            return GENDER_INDEX;
        }
        return StandardPlural.fromString(pluralKeyword).ordinal();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getWithPlural(String[] strings, StandardPlural plural) {
        String result = strings[plural.ordinal()];
        if (result == null) {
            result = strings[StandardPlural.OTHER.ordinal()];
        }
        if (result == null) {
            throw new ICUException("Could not find data in 'other' plural variant");
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ExtractCorePatternResult {
        String coreUnit;
        char joinerChar;
        PlaceholderPosition placeholderPosition;

        private ExtractCorePatternResult() {
        }
    }

    private static ExtractCorePatternResult extractCorePattern(String pattern) {
        ExtractCorePatternResult result = new ExtractCorePatternResult();
        result.joinerChar = (char) 0;
        int len = pattern.length();
        if (pattern.startsWith("{0}")) {
            result.placeholderPosition = PlaceholderPosition.BEGINNING;
            if (len > 3 && Character.isSpaceChar(pattern.charAt(3))) {
                result.joinerChar = pattern.charAt(3);
                result.coreUnit = pattern.substring(4);
            } else {
                result.coreUnit = pattern.substring(3);
            }
        } else if (!pattern.endsWith("{0}")) {
            if (pattern.indexOf("{0}", 1) == -1) {
                result.placeholderPosition = PlaceholderPosition.NONE;
                result.coreUnit = pattern;
            } else {
                result.placeholderPosition = PlaceholderPosition.MIDDLE;
                result.coreUnit = pattern;
            }
        } else {
            result.placeholderPosition = PlaceholderPosition.END;
            if (Character.isSpaceChar(pattern.charAt(len - 4))) {
                result.coreUnit = pattern.substring(0, len - 4);
                result.joinerChar = pattern.charAt(len - 4);
            } else {
                result.coreUnit = pattern.substring(0, len - 3);
            }
        }
        return result;
    }

    private static String getGenderForBuiltin(ULocale locale, MeasureUnit builtinUnit) {
        ICUResourceBundle unitsBundle = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_UNIT_BASE_NAME, locale);
        StringBuilder key = new StringBuilder();
        key.append("units/");
        key.append(builtinUnit.getType());
        key.append("/");
        if (builtinUnit.getSubtype() != null && builtinUnit.getSubtype().endsWith("-person")) {
            key.append((CharSequence) builtinUnit.getSubtype(), 0, builtinUnit.getSubtype().length() - 7);
        } else {
            key.append(builtinUnit.getSubtype());
        }
        key.append("/gender");
        try {
            return unitsBundle.getWithFallback(key.toString()).getString();
        } catch (MissingResourceException e) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class InflectedPluralSink extends UResource.Sink {
        String caseVariant;
        String gender;
        String[] outArray;

        public InflectedPluralSink(String gender, String caseVariant, String[] outArray) {
            this.gender = gender;
            this.caseVariant = caseVariant;
            this.outArray = outArray;
            for (int i = 0; i < LongNameHandler.ARRAY_LENGTH; i++) {
                outArray[i] = null;
            }
        }

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            UResource.Table pluralsTable = value.getTable();
            for (int i = 0; pluralsTable.getKeyAndValue(i, key, value); i++) {
                String keyString = key.toString();
                int pluralIndex = LongNameHandler.getIndex(keyString);
                if (this.outArray[pluralIndex] == null) {
                    UResource.Table genderTable = value.getTable();
                    if (loadForPluralForm(genderTable, value)) {
                        this.outArray[pluralIndex] = value.getString();
                    }
                }
            }
        }

        private boolean loadForPluralForm(UResource.Table genderTable, UResource.Value value) {
            if (this.gender != null && !this.gender.isEmpty()) {
                if (loadForGender(genderTable, this.gender, value)) {
                    return true;
                }
                if (this.gender != "neuter" && loadForGender(genderTable, "neuter", value)) {
                    return true;
                }
            }
            return loadForGender(genderTable, BaseLocale.SEP, value);
        }

        private boolean loadForGender(UResource.Table genderTable, String genderVal, UResource.Value value) {
            if (!genderTable.findValue(genderVal, value)) {
                return false;
            }
            UResource.Table caseTable = value.getTable();
            if (this.caseVariant != null && !this.caseVariant.isEmpty()) {
                if (loadForCase(caseTable, this.caseVariant, value)) {
                    return true;
                }
                if (this.caseVariant != "nominative" && loadForCase(caseTable, "nominative", value)) {
                    return true;
                }
            }
            return loadForCase(caseTable, BaseLocale.SEP, value);
        }

        private boolean loadForCase(UResource.Table caseTable, String caseValue, UResource.Value value) {
            if (!caseTable.findValue(caseValue, value)) {
                return false;
            }
            return true;
        }
    }

    static void getInflectedMeasureData(String subKey, ULocale locale, NumberFormatter.UnitWidth width, String gender, String caseVariant, String[] outArray) {
        InflectedPluralSink sink = new InflectedPluralSink(gender, caseVariant, outArray);
        ICUResourceBundle unitsBundle = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_UNIT_BASE_NAME, locale);
        StringBuilder key = new StringBuilder();
        key.append("units");
        if (width == NumberFormatter.UnitWidth.NARROW) {
            key.append("Narrow");
        } else if (width == NumberFormatter.UnitWidth.SHORT) {
            key.append("Short");
        }
        key.append("/");
        key.append(subKey);
        try {
            unitsBundle.getAllItemsWithFallback(key.toString(), sink);
            if (width == NumberFormatter.UnitWidth.SHORT) {
                return;
            }
        } catch (MissingResourceException e) {
        }
        unitsBundle.getAllItemsWithFallback(key.toString(), sink);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class PluralTableSink extends UResource.Sink {
        String[] outArray;

        public PluralTableSink(String[] outArray) {
            this.outArray = outArray;
        }

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            UResource.Table pluralsTable = value.getTable();
            for (int i = 0; pluralsTable.getKeyAndValue(i, key, value); i++) {
                String keyString = key.toString();
                if (!keyString.equals("case")) {
                    int index = LongNameHandler.getIndex(keyString);
                    if (this.outArray[index] == null) {
                        String formatString = value.getString();
                        this.outArray[index] = formatString;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class AliasSink extends UResource.Sink {
        String replacement;

        private AliasSink() {
        }

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            UResource.Table aliasTable = value.getTable();
            for (int i = 0; aliasTable.getKeyAndValue(i, key, value); i++) {
                String keyString = key.toString();
                if (keyString.equals("replacement")) {
                    this.replacement = value.toString();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void getMeasureData(ULocale locale, MeasureUnit unit, NumberFormatter.UnitWidth width, String unitDisplayCase, String[] outArray) {
        PluralTableSink sink = new PluralTableSink(outArray);
        ICUResourceBundle resource = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_UNIT_BASE_NAME, locale);
        StringBuilder subKey = new StringBuilder();
        subKey.append("/");
        subKey.append(unit.getType());
        subKey.append("/");
        String unitSubType = unit.getSubtype();
        ICUResourceBundle metadataResource = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "metadata");
        AliasSink aliasSink = new AliasSink();
        metadataResource.getAllItemsWithFallbackNoFail("alias/unit/" + unitSubType, aliasSink);
        if (aliasSink.replacement != null) {
            unitSubType = aliasSink.replacement;
        }
        if (unitSubType != null && unitSubType.endsWith("-person")) {
            subKey.append((CharSequence) unitSubType, 0, unitSubType.length() - 7);
        } else {
            subKey.append(unitSubType);
        }
        if (width != NumberFormatter.UnitWidth.FULL_NAME) {
            try {
                outArray[GENDER_INDEX] = resource.getWithFallback("units" + ((CharSequence) subKey) + "/gender").getString();
            } catch (MissingResourceException e) {
            }
        }
        StringBuilder key = new StringBuilder();
        key.append("units");
        if (width == NumberFormatter.UnitWidth.NARROW) {
            key.append("Narrow");
        } else if (width == NumberFormatter.UnitWidth.SHORT) {
            key.append("Short");
        }
        key.append((CharSequence) subKey);
        if (width == NumberFormatter.UnitWidth.FULL_NAME && unitDisplayCase != null && !unitDisplayCase.isEmpty()) {
            try {
                resource.getAllItemsWithFallback(((CharSequence) key) + "/case/" + unitDisplayCase, sink);
            } catch (MissingResourceException e2) {
            }
        }
        try {
            resource.getAllItemsWithFallback(key.toString(), sink);
        } catch (MissingResourceException e3) {
            throw new IllegalArgumentException("No data for unit " + unit + ", width " + width, e3);
        }
    }

    private static void getCurrencyLongNameData(ULocale locale, Currency currency, String[] outArray) {
        Map<String, String> data = CurrencyData.provider.getInstance(locale, true).getUnitPatterns();
        for (Map.Entry<String, String> e : data.entrySet()) {
            String pluralKeyword = e.getKey();
            int index = getIndex(pluralKeyword);
            String longName = currency.getName(locale, 2, pluralKeyword, (boolean[]) null);
            String simpleFormat = e.getValue();
            outArray[index] = simpleFormat.replace("{1}", longName);
        }
    }

    private static String getCompoundValue(String compoundKey, ULocale locale, NumberFormatter.UnitWidth width) {
        ICUResourceBundle resource = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_UNIT_BASE_NAME, locale);
        StringBuilder key = new StringBuilder();
        key.append("units");
        if (width == NumberFormatter.UnitWidth.NARROW) {
            key.append("Narrow");
        } else if (width == NumberFormatter.UnitWidth.SHORT) {
            key.append("Short");
        }
        key.append("/compound/");
        key.append(compoundKey);
        try {
            return resource.getStringWithFallback(key.toString());
        } catch (MissingResourceException e) {
            if (width == NumberFormatter.UnitWidth.SHORT) {
                return "";
            }
            try {
                return resource.getStringWithFallback(key.toString());
            } catch (MissingResourceException e2) {
                return "";
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class DerivedComponents {
        private String value0;
        private String value1;

        DerivedComponents(ULocale locale, String feature, String structure) {
            ICUResourceBundle stackBundle;
            this.value0 = "";
            this.value1 = "";
            try {
                ICUResourceBundle derivationsBundle = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "grammaticalFeatures");
                ICUResourceBundle derivationsBundle2 = (ICUResourceBundle) ((ICUResourceBundle) derivationsBundle.get("grammaticalData")).get("derivations");
                try {
                    stackBundle = (ICUResourceBundle) derivationsBundle2.get(locale.getLanguage());
                } catch (MissingResourceException e) {
                    stackBundle = (ICUResourceBundle) derivationsBundle2.get("root");
                }
                ICUResourceBundle stackBundle2 = (ICUResourceBundle) ((ICUResourceBundle) ((ICUResourceBundle) stackBundle.get("component")).get(feature)).get(structure);
                String value = stackBundle2.getString(0);
                if (value.compareTo("compound") == 0) {
                    this.value0 = null;
                } else {
                    this.value0 = value;
                }
                String value2 = stackBundle2.getString(1);
                if (value2.compareTo("compound") == 0) {
                    this.value1 = null;
                } else {
                    this.value1 = value2;
                }
            } catch (MissingResourceException e2) {
            }
        }

        String value0(String compoundValue) {
            return this.value0 != null ? this.value0 : compoundValue;
        }

        String value1(String compoundValue) {
            return this.value1 != null ? this.value1 : compoundValue;
        }
    }

    private static String getDeriveCompoundRule(ULocale locale, String feature, String structure) {
        ICUResourceBundle stackBundle;
        ICUResourceBundle derivationsBundle = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "grammaticalFeatures");
        ICUResourceBundle derivationsBundle2 = (ICUResourceBundle) ((ICUResourceBundle) derivationsBundle.get("grammaticalData")).get("derivations");
        try {
            stackBundle = (ICUResourceBundle) derivationsBundle2.get(locale.getLanguage());
        } catch (MissingResourceException e) {
            stackBundle = (ICUResourceBundle) derivationsBundle2.get("root");
        }
        return ((ICUResourceBundle) ((ICUResourceBundle) stackBundle.get("compound")).get(feature)).getString(structure);
    }

    private static String getDerivedGender(ULocale locale, String structure, String[] data0, String[] data1) {
        String val = getDeriveCompoundRule(locale, "gender", structure);
        if (val.length() == 1) {
            switch (val.charAt(0)) {
                case '0':
                    return data0[GENDER_INDEX];
                case '1':
                    if (data1 == null) {
                        return null;
                    }
                    return data1[GENDER_INDEX];
            }
        }
        return val;
    }

    private static String calculateGenderForUnit(ULocale locale, MeasureUnit unit) {
        MeasureUnitImpl mui = unit.getCopyOfMeasureUnitImpl();
        ArrayList<SingleUnitImpl> singleUnits = mui.getSingleUnits();
        int singleUnitIndex = 0;
        if (mui.getComplexity() == MeasureUnit.Complexity.COMPOUND) {
            int startSlice = 0;
            int endSlice = singleUnits.size() - 1;
            if (singleUnits.get(endSlice).getDimensionality() < 0) {
                String perRule = getDeriveCompoundRule(locale, "gender", "per");
                if (perRule.length() != 1) {
                    return perRule;
                }
                if (perRule.charAt(0) == '1') {
                    while (singleUnits.get(startSlice).getDimensionality() >= 0) {
                        startSlice++;
                    }
                } else {
                    while (endSlice >= 0 && singleUnits.get(endSlice).getDimensionality() < 0) {
                        endSlice--;
                    }
                    if (endSlice < 0) {
                        return "";
                    }
                }
            }
            if (endSlice > startSlice) {
                String timesRule = getDeriveCompoundRule(locale, "gender", "times");
                if (timesRule.length() != 1) {
                    return timesRule;
                }
                if (timesRule.charAt(0) != '0') {
                    startSlice = endSlice;
                }
            }
            singleUnitIndex = startSlice;
        } else if (mui.getComplexity() == MeasureUnit.Complexity.MIXED) {
            throw new ICUException("calculateGenderForUnit does not support MIXED units");
        }
        SingleUnitImpl singleUnit = singleUnits.get(singleUnitIndex);
        if (Math.abs(singleUnit.getDimensionality()) != 1) {
            String powerRule = getDeriveCompoundRule(locale, "gender", "power");
            if (powerRule.length() != 1) {
                return powerRule;
            }
        }
        if (Math.abs(singleUnit.getDimensionality()) != 1) {
            String prefixRule = getDeriveCompoundRule(locale, "gender", "prefix");
            if (prefixRule.length() != 1) {
                return prefixRule;
            }
        }
        return getGenderForBuiltin(locale, MeasureUnit.forIdentifier(singleUnit.getSimpleUnitID()));
    }

    private static void maybeCalculateGender(ULocale locale, MeasureUnit unit, String[] outArray) {
        if (outArray[GENDER_INDEX] == null) {
            String meterGender = getGenderForBuiltin(locale, MeasureUnit.METER);
            if (meterGender.isEmpty()) {
                return;
            }
            outArray[GENDER_INDEX] = calculateGenderForUnit(locale, unit);
        }
    }

    private LongNameHandler(Map<StandardPlural, SimpleModifier> modifiers, PluralRules rules, MicroPropsGenerator parent) {
        this.modifiers = modifiers;
        this.rules = rules;
        this.parent = parent;
    }

    public static String getUnitDisplayName(ULocale locale, MeasureUnit unit, NumberFormatter.UnitWidth width) {
        String[] measureData = new String[ARRAY_LENGTH];
        getMeasureData(locale, unit, width, "", measureData);
        return measureData[DNAM_INDEX];
    }

    public static LongNameHandler forCurrencyLongNames(ULocale locale, Currency currency, PluralRules rules, MicroPropsGenerator parent) {
        String[] simpleFormats = new String[ARRAY_LENGTH];
        getCurrencyLongNameData(locale, currency, simpleFormats);
        Map<StandardPlural, SimpleModifier> modifiers = new EnumMap<>(StandardPlural.class);
        LongNameHandler result = new LongNameHandler(modifiers, rules, parent);
        result.simpleFormatsToModifiers(simpleFormats, NumberFormat.Field.CURRENCY);
        return result;
    }

    public static LongNameHandler forMeasureUnit(ULocale locale, MeasureUnit unit, NumberFormatter.UnitWidth width, String unitDisplayCase, PluralRules rules, MicroPropsGenerator parent) {
        if (unit.getType() != null) {
            String[] simpleFormats = new String[ARRAY_LENGTH];
            getMeasureData(locale, unit, width, unitDisplayCase, simpleFormats);
            maybeCalculateGender(locale, unit, simpleFormats);
            Map<StandardPlural, SimpleModifier> modifiers = new EnumMap<>(StandardPlural.class);
            LongNameHandler result = new LongNameHandler(modifiers, rules, parent);
            result.simpleFormatsToModifiers(simpleFormats, NumberFormat.Field.MEASURE_UNIT);
            if (simpleFormats[GENDER_INDEX] != null) {
                result.gender = simpleFormats[GENDER_INDEX];
            }
            return result;
        }
        return forArbitraryUnit(locale, unit, width, unitDisplayCase, rules, parent);
    }

    private static LongNameHandler forArbitraryUnit(ULocale loc, MeasureUnit unit, NumberFormatter.UnitWidth width, String unitDisplayCase, PluralRules rules, MicroPropsGenerator parent) {
        String perUnitPattern;
        MeasureUnitImpl fullUnit = unit.getCopyOfMeasureUnitImpl();
        MeasureUnit unit2 = null;
        MeasureUnit perUnit = null;
        Iterator<SingleUnitImpl> it = fullUnit.getSingleUnits().iterator();
        while (it.hasNext()) {
            SingleUnitImpl subUnit = it.next();
            if (subUnit.getDimensionality() > 0) {
                if (unit2 == null) {
                    unit2 = subUnit.build();
                } else {
                    unit2 = unit2.product(subUnit.build());
                }
            } else {
                subUnit.setDimensionality(subUnit.getDimensionality() * (-1));
                if (perUnit == null) {
                    perUnit = subUnit.build();
                } else {
                    perUnit = perUnit.product(subUnit.build());
                }
            }
        }
        MeasureUnitImpl unitImpl = unit2 == null ? null : unit2.getCopyOfMeasureUnitImpl();
        MeasureUnitImpl perUnitImpl = perUnit != null ? perUnit.getCopyOfMeasureUnitImpl() : null;
        DerivedComponents derivedPerCases = new DerivedComponents(loc, "case", "per");
        String[] numeratorUnitData = new String[ARRAY_LENGTH];
        processPatternTimes(unitImpl, loc, width, derivedPerCases.value0(unitDisplayCase), numeratorUnitData);
        String[] denominatorUnitData = new String[ARRAY_LENGTH];
        processPatternTimes(perUnitImpl, loc, width, derivedPerCases.value1(unitDisplayCase), denominatorUnitData);
        if (denominatorUnitData[PER_INDEX] != null) {
            perUnitPattern = denominatorUnitData[PER_INDEX];
        } else {
            StringBuilder sb = new StringBuilder();
            String rawPerUnitFormat = getCompoundValue("per", loc, width);
            String perPatternFormatter = SimpleFormatterImpl.compileToStringMinMaxArguments(rawPerUnitFormat, sb, 2, 2);
            String rawDenominatorFormat = getWithPlural(denominatorUnitData, StandardPlural.ONE);
            String denominatorFormatter = SimpleFormatterImpl.compileToStringMinMaxArguments(rawDenominatorFormat, sb, 0, 1);
            String denominatorString = PatternProps.trimSpaceChar(SimpleFormatterImpl.getTextWithNoArguments(denominatorFormatter));
            perUnitPattern = SimpleFormatterImpl.formatCompiledPattern(perPatternFormatter, "{0}", denominatorString);
        }
        Map<StandardPlural, SimpleModifier> modifiers = new EnumMap<>(StandardPlural.class);
        LongNameHandler result = new LongNameHandler(modifiers, rules, parent);
        if (perUnitPattern.length() == 0) {
            result.simpleFormatsToModifiers(numeratorUnitData, NumberFormat.Field.MEASURE_UNIT);
        } else {
            result.multiSimpleFormatsToModifiers(numeratorUnitData, perUnitPattern, NumberFormat.Field.MEASURE_UNIT);
        }
        result.gender = getDerivedGender(loc, "per", numeratorUnitData, denominatorUnitData);
        return result;
    }

    private static void processPatternTimes(MeasureUnitImpl productUnit, ULocale loc, NumberFormatter.UnitWidth width, String caseVariant, String[] outArray) {
        char globalJoinerChar;
        String singlePluralCategory;
        String caseVariant2;
        String caseVariant3;
        String singleCaseVariant;
        char globalJoinerChar2;
        MeasureUnit simpleUnit;
        String str;
        DerivedComponents derivedTimesCases;
        StringBuilder sb;
        PlaceholderPosition[] globalPlaceholder;
        int i2;
        SingleUnitImpl singleUnit;
        DerivedComponents derivedPowerCases;
        int i3;
        String[] strArr;
        String str2;
        StandardPlural plural;
        String[] singleUnitArray;
        StandardPlural[] standardPluralArr;
        int i4;
        String prefixPattern;
        StringBuilder sb2;
        MeasureUnit.MeasurePrefix prefix;
        String timesPatternFormatter;
        String[] strArr2;
        PlaceholderPosition placeholderPosition;
        String[] strArr3 = outArray;
        if (productUnit == null) {
            strArr3[StandardPlural.OTHER.ordinal()] = "";
            strArr3[PER_INDEX] = "";
            return;
        }
        if (productUnit.getComplexity() == MeasureUnit.Complexity.MIXED) {
            throw new UnsupportedOperationException("Mixed units not supported by LongNameHandler");
        }
        if (productUnit.getIdentifier() == null) {
            productUnit.serialize();
        }
        if (productUnit.getIdentifier().length() == 0) {
            return;
        }
        MeasureUnit simpleUnit2 = MeasureUnit.findBySubType(productUnit.getIdentifier());
        if (simpleUnit2 != null) {
            getMeasureData(loc, simpleUnit2, width, caseVariant, strArr3);
            maybeCalculateGender(loc, simpleUnit2, strArr3);
            return;
        }
        String caseVariant4 = caseVariant;
        String timesPattern = getCompoundValue("times", loc, width);
        StringBuilder sb3 = new StringBuilder();
        String timesPatternFormatter2 = SimpleFormatterImpl.compileToStringMinMaxArguments(timesPattern, sb3, 2, 2);
        PlaceholderPosition[] globalPlaceholder2 = new PlaceholderPosition[ARRAY_LENGTH];
        char globalJoinerChar3 = 0;
        StandardPlural[] values = StandardPlural.values();
        int length = values.length;
        int i5 = 0;
        while (i5 < length) {
            StandardPlural plural2 = values[i5];
            int pluralIndex = plural2.ordinal();
            MeasureUnit simpleUnit3 = simpleUnit2;
            if (plural2 == StandardPlural.OTHER) {
                strArr3[pluralIndex] = "";
                placeholderPosition = null;
            } else {
                placeholderPosition = null;
                strArr3[pluralIndex] = null;
            }
            globalPlaceholder2[pluralIndex] = placeholderPosition;
            i5++;
            simpleUnit2 = simpleUnit3;
        }
        String pluralCategory = null;
        DerivedComponents derivedTimesPlurals = new DerivedComponents(loc, "plural", "times");
        DerivedComponents derivedTimesCases2 = new DerivedComponents(loc, "case", "times");
        String str3 = "power";
        DerivedComponents derivedPowerCases2 = new DerivedComponents(loc, "case", "power");
        ArrayList<SingleUnitImpl> singleUnits = productUnit.getSingleUnits();
        int singleUnitIndex = 0;
        while (true) {
            char globalJoinerChar4 = globalJoinerChar3;
            if (singleUnitIndex >= singleUnits.size()) {
                char globalJoinerChar5 = globalJoinerChar4;
                String[] strArr4 = strArr3;
                PlaceholderPosition[] globalPlaceholder3 = globalPlaceholder2;
                StandardPlural[] values2 = StandardPlural.values();
                int length2 = values2.length;
                int i6 = 0;
                while (i6 < length2) {
                    StandardPlural plural3 = values2[i6];
                    int pluralIndex2 = plural3.ordinal();
                    if (globalPlaceholder3[pluralIndex2] == PlaceholderPosition.BEGINNING) {
                        StringBuilder tmp = new StringBuilder();
                        tmp.append("{0}");
                        globalJoinerChar = globalJoinerChar5;
                        if (globalJoinerChar != 0) {
                            tmp.append(globalJoinerChar);
                        }
                        tmp.append(strArr4[pluralIndex2]);
                        strArr4[pluralIndex2] = tmp.toString();
                    } else {
                        globalJoinerChar = globalJoinerChar5;
                        if (globalPlaceholder3[pluralIndex2] == PlaceholderPosition.END) {
                            if (globalJoinerChar != 0) {
                                strArr4[pluralIndex2] = strArr4[pluralIndex2] + globalJoinerChar;
                            }
                            strArr4[pluralIndex2] = strArr4[pluralIndex2] + "{0}";
                        }
                    }
                    i6++;
                    globalJoinerChar5 = globalJoinerChar;
                }
                return;
            }
            SingleUnitImpl singleUnit2 = singleUnits.get(singleUnitIndex);
            String timesPatternFormatter3 = timesPatternFormatter2;
            ArrayList<SingleUnitImpl> singleUnits2 = singleUnits;
            if (singleUnitIndex < singleUnits.size() - 1) {
                String singlePluralCategory2 = derivedTimesPlurals.value0(pluralCategory);
                String singleCaseVariant2 = derivedTimesCases2.value0(caseVariant4);
                String pluralCategory2 = derivedTimesPlurals.value1(pluralCategory);
                singlePluralCategory = singlePluralCategory2;
                caseVariant2 = derivedTimesCases2.value1(caseVariant4);
                caseVariant3 = singleCaseVariant2;
                singleCaseVariant = pluralCategory2;
            } else {
                String singlePluralCategory3 = derivedTimesPlurals.value1(pluralCategory);
                singlePluralCategory = singlePluralCategory3;
                caseVariant2 = caseVariant4;
                caseVariant3 = derivedTimesCases2.value1(caseVariant4);
                singleCaseVariant = pluralCategory;
            }
            String pluralCategory3 = singleUnit2.getSimpleUnitID();
            MeasureUnit simpleUnit4 = MeasureUnit.findBySubType(pluralCategory3);
            if (simpleUnit4 == null) {
                throw new UnsupportedOperationException("Unsupported sinlgeUnit: " + singleUnit2.getSimpleUnitID());
            }
            String gender = getGenderForBuiltin(loc, simpleUnit4);
            int dimensionality = singleUnit2.getDimensionality();
            DerivedComponents derivedTimesPlurals2 = derivedTimesPlurals;
            String[] dimensionalityPrefixPatterns = new String[ARRAY_LENGTH];
            if (dimensionality == 1) {
                globalJoinerChar2 = globalJoinerChar4;
                simpleUnit = simpleUnit4;
                str = str3;
                derivedTimesCases = derivedTimesCases2;
                sb = sb3;
                globalPlaceholder = globalPlaceholder2;
                i2 = 0;
                singleUnit = singleUnit2;
                derivedPowerCases = derivedPowerCases2;
            } else {
                simpleUnit = simpleUnit4;
                try {
                    String singleCaseVariant3 = caseVariant3;
                    globalJoinerChar2 = globalJoinerChar4;
                    sb = sb3;
                    singleUnit = singleUnit2;
                    globalPlaceholder = globalPlaceholder2;
                    derivedPowerCases = derivedPowerCases2;
                    str = str3;
                    derivedTimesCases = derivedTimesCases2;
                    i2 = 0;
                    try {
                        getInflectedMeasureData("compound/power" + dimensionality, loc, width, gender, singleCaseVariant3, dimensionalityPrefixPatterns);
                        caseVariant3 = derivedPowerCases.value0(singleCaseVariant3);
                        singleUnit.setDimensionality(1);
                    } catch (MissingResourceException e) {
                        e = e;
                        if (dimensionality > 3) {
                            throw new UnsupportedOperationException("powerN not supported for N > 3: " + productUnit.getIdentifier());
                        }
                        throw e;
                    }
                } catch (MissingResourceException e2) {
                    e = e2;
                }
            }
            MeasureUnit.MeasurePrefix prefix2 = singleUnit.getPrefix();
            String prefixPattern2 = "";
            if (prefix2 != MeasureUnit.MeasurePrefix.ONE) {
                StringBuilder prefixKey = new StringBuilder();
                prefixKey.append(prefix2.getBase());
                prefixKey.append('p');
                prefixKey.append(prefix2.getPower());
                prefixPattern2 = getCompoundValue(prefixKey.toString(), loc, width);
                singleUnit.setPrefix(MeasureUnit.MeasurePrefix.ONE);
            }
            String[] singleUnitArray2 = new String[ARRAY_LENGTH];
            getMeasureData(loc, singleUnit.build(), width, caseVariant3, singleUnitArray2);
            if (singleUnitArray2[GENDER_INDEX] != null) {
                if (prefix2 != MeasureUnit.MeasurePrefix.ONE) {
                    strArr2 = null;
                    singleUnitArray2[GENDER_INDEX] = getDerivedGender(loc, "prefix", singleUnitArray2, null);
                } else {
                    strArr2 = null;
                }
                if (dimensionality != 1) {
                    singleUnitArray2[GENDER_INDEX] = getDerivedGender(loc, str, singleUnitArray2, strArr2);
                }
                String timesGenderRule = getDeriveCompoundRule(loc, "gender", "times");
                if (timesGenderRule.length() == 1) {
                    switch (timesGenderRule.charAt(0)) {
                        case '0':
                            i3 = 0;
                            strArr = outArray;
                            if (singleUnitIndex == 0) {
                                strArr[GENDER_INDEX] = singleUnitArray2[GENDER_INDEX];
                                break;
                            }
                            break;
                        case '1':
                            if (singleUnitIndex != singleUnits2.size() - 1) {
                                i3 = 0;
                                strArr = outArray;
                                break;
                            } else {
                                i3 = 0;
                                strArr = outArray;
                                strArr[GENDER_INDEX] = singleUnitArray2[GENDER_INDEX];
                                break;
                            }
                        default:
                            i3 = 0;
                            strArr = outArray;
                            break;
                    }
                } else {
                    i3 = 0;
                    strArr = outArray;
                    if (strArr[GENDER_INDEX] == null) {
                        strArr[GENDER_INDEX] = timesGenderRule;
                    }
                }
            } else {
                i3 = i2;
                strArr = outArray;
            }
            StandardPlural[] values3 = StandardPlural.values();
            int length3 = values3.length;
            int i7 = i3;
            while (i7 < length3) {
                StandardPlural plural_ = values3[i7];
                int pluralIndex3 = plural_.ordinal();
                if (strArr[pluralIndex3] != null) {
                    str2 = str;
                    plural = plural_;
                } else if (singleUnitArray2[pluralIndex3] == null) {
                    str2 = str;
                    prefixPattern = prefixPattern2;
                    singleUnitArray = singleUnitArray2;
                    standardPluralArr = values3;
                    i4 = length3;
                    timesPatternFormatter = timesPatternFormatter3;
                    sb2 = sb;
                    prefix = prefix2;
                    i7++;
                    singleUnitArray2 = singleUnitArray;
                    timesPatternFormatter3 = timesPatternFormatter;
                    prefix2 = prefix;
                    str = str2;
                    length3 = i4;
                    prefixPattern2 = prefixPattern;
                    sb = sb2;
                    values3 = standardPluralArr;
                } else {
                    str2 = str;
                    plural = plural_;
                    strArr[pluralIndex3] = getWithPlural(strArr, plural);
                }
                if (singlePluralCategory != null) {
                    plural = StandardPlural.fromString(singlePluralCategory);
                }
                singleUnitArray = singleUnitArray2;
                ExtractCorePatternResult r = extractCorePattern(getWithPlural(singleUnitArray2, plural));
                standardPluralArr = values3;
                i4 = length3;
                if (r.placeholderPosition == PlaceholderPosition.MIDDLE) {
                    throw new UnsupportedOperationException();
                }
                if (globalPlaceholder[pluralIndex3] == null) {
                    globalPlaceholder[pluralIndex3] = r.placeholderPosition;
                    globalJoinerChar2 = r.joinerChar;
                }
                if (prefix2 == MeasureUnit.MeasurePrefix.ONE) {
                    prefixPattern = prefixPattern2;
                    sb2 = sb;
                    prefix = prefix2;
                } else {
                    sb2 = sb;
                    prefix = prefix2;
                    String prefixCompiled = SimpleFormatterImpl.compileToStringMinMaxArguments(prefixPattern2, sb2, 1, 1);
                    if (width == NumberFormatter.UnitWidth.FULL_NAME) {
                        r.coreUnit = UCharacter.toLowerCase(loc, r.coreUnit);
                    }
                    prefixPattern = prefixPattern2;
                    CharSequence[] charSequenceArr = new CharSequence[1];
                    charSequenceArr[i3] = r.coreUnit;
                    r.coreUnit = SimpleFormatterImpl.formatCompiledPattern(prefixCompiled, charSequenceArr);
                }
                if (dimensionality != 1) {
                    String dimensionalityCompiled = SimpleFormatterImpl.compileToStringMinMaxArguments(getWithPlural(dimensionalityPrefixPatterns, plural), sb2, 1, 1);
                    if (width == NumberFormatter.UnitWidth.FULL_NAME) {
                        r.coreUnit = UCharacter.toLowerCase(loc, r.coreUnit);
                    }
                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                    charSequenceArr2[i3] = r.coreUnit;
                    r.coreUnit = SimpleFormatterImpl.formatCompiledPattern(dimensionalityCompiled, charSequenceArr2);
                }
                if (strArr[pluralIndex3].length() == 0) {
                    strArr[pluralIndex3] = r.coreUnit;
                    timesPatternFormatter = timesPatternFormatter3;
                } else {
                    CharSequence[] charSequenceArr3 = new CharSequence[2];
                    charSequenceArr3[i3] = strArr[pluralIndex3];
                    charSequenceArr3[1] = r.coreUnit;
                    timesPatternFormatter = timesPatternFormatter3;
                    strArr[pluralIndex3] = SimpleFormatterImpl.formatCompiledPattern(timesPatternFormatter, charSequenceArr3);
                }
                i7++;
                singleUnitArray2 = singleUnitArray;
                timesPatternFormatter3 = timesPatternFormatter;
                prefix2 = prefix;
                str = str2;
                length3 = i4;
                prefixPattern2 = prefixPattern;
                sb = sb2;
                values3 = standardPluralArr;
            }
            String str4 = str;
            singleUnitIndex++;
            strArr3 = strArr;
            sb3 = sb;
            timesPatternFormatter2 = timesPatternFormatter3;
            derivedPowerCases2 = derivedPowerCases;
            derivedTimesCases2 = derivedTimesCases;
            pluralCategory = singleCaseVariant;
            singleUnits = singleUnits2;
            caseVariant4 = caseVariant2;
            derivedTimesPlurals = derivedTimesPlurals2;
            globalJoinerChar3 = globalJoinerChar2;
            globalPlaceholder2 = globalPlaceholder;
            str3 = str4;
        }
    }

    private void simpleFormatsToModifiers(String[] simpleFormats, NumberFormat.Field field) {
        StringBuilder sb = new StringBuilder();
        for (StandardPlural plural : StandardPlural.VALUES) {
            String simpleFormat = getWithPlural(simpleFormats, plural);
            String compiled = SimpleFormatterImpl.compileToStringMinMaxArguments(simpleFormat, sb, 0, 1);
            Modifier.Parameters parameters = new Modifier.Parameters();
            parameters.obj = this;
            parameters.signum = null;
            parameters.plural = plural;
            this.modifiers.put(plural, new SimpleModifier(compiled, field, false, parameters));
        }
    }

    private void multiSimpleFormatsToModifiers(String[] leadFormats, String trailFormat, NumberFormat.Field field) {
        String compoundFormat;
        StringBuilder sb = new StringBuilder();
        String trailCompiled = SimpleFormatterImpl.compileToStringMinMaxArguments(trailFormat, sb, 1, 1);
        for (StandardPlural plural : StandardPlural.VALUES) {
            String leadFormat = getWithPlural(leadFormats, plural);
            if (leadFormat.length() == 0) {
                compoundFormat = trailFormat;
            } else {
                compoundFormat = SimpleFormatterImpl.formatCompiledPattern(trailCompiled, leadFormat);
            }
            String compoundCompiled = SimpleFormatterImpl.compileToStringMinMaxArguments(compoundFormat, sb, 0, 1);
            Modifier.Parameters parameters = new Modifier.Parameters();
            parameters.obj = this;
            parameters.signum = null;
            parameters.plural = plural;
            this.modifiers.put(plural, new SimpleModifier(compoundCompiled, field, false, parameters));
        }
    }

    @Override // android.icu.impl.number.MicroPropsGenerator
    public MicroProps processQuantity(DecimalQuantity quantity) {
        MicroProps micros = this.parent.processQuantity(quantity);
        StandardPlural pluralForm = RoundingUtils.getPluralSafe(micros.rounder, this.rules, quantity);
        micros.modOuter = this.modifiers.get(pluralForm);
        micros.gender = this.gender;
        return micros;
    }

    @Override // android.icu.impl.number.LongNameMultiplexer.ParentlessMicroPropsGenerator
    public MicroProps processQuantityWithMicros(DecimalQuantity quantity, MicroProps micros) {
        StandardPlural pluralForm = RoundingUtils.getPluralSafe(micros.rounder, this.rules, quantity);
        micros.modOuter = this.modifiers.get(pluralForm);
        return micros;
    }

    @Override // android.icu.impl.number.ModifierStore
    public Modifier getModifier(Modifier.Signum signum, StandardPlural plural) {
        return this.modifiers.get(plural);
    }
}
