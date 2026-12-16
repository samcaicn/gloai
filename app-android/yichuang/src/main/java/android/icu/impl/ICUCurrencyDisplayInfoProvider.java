package android.icu.impl;

import android.icu.impl.CurrencyData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.UResource;
import android.icu.util.ICUException;
import android.icu.util.ULocale;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ICUCurrencyDisplayInfoProvider implements CurrencyData.CurrencyDisplayInfoProvider {
    private volatile ICUCurrencyDisplayInfo currencyDisplayInfoCache = null;

    @Override // android.icu.impl.CurrencyData.CurrencyDisplayInfoProvider
    public CurrencyData.CurrencyDisplayInfo getInstance(ULocale locale, boolean withFallback) {
        ICUResourceBundle rb;
        if (locale == null) {
            locale = ULocale.ROOT;
        }
        ICUCurrencyDisplayInfo instance = this.currencyDisplayInfoCache;
        if (instance == null || !instance.locale.equals(locale) || instance.fallback != withFallback) {
            if (withFallback) {
                rb = ICUResourceBundle.getBundleInstance(ICUData.ICU_CURR_BASE_NAME, locale, ICUResourceBundle.OpenType.LOCALE_DEFAULT_ROOT);
            } else {
                try {
                    rb = ICUResourceBundle.getBundleInstance(ICUData.ICU_CURR_BASE_NAME, locale, ICUResourceBundle.OpenType.LOCALE_ONLY);
                } catch (MissingResourceException e) {
                    return null;
                }
            }
            ICUCurrencyDisplayInfo instance2 = new ICUCurrencyDisplayInfo(locale, rb, withFallback);
            this.currencyDisplayInfoCache = instance2;
            return instance2;
        }
        return instance;
    }

    @Override // android.icu.impl.CurrencyData.CurrencyDisplayInfoProvider
    public boolean hasData() {
        return true;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    static class ICUCurrencyDisplayInfo extends CurrencyData.CurrencyDisplayInfo {
        final boolean fallback;
        final ULocale locale;
        private final ICUResourceBundle rb;
        private volatile FormattingData formattingDataCache = null;
        private volatile VariantSymbol variantSymbolCache = null;
        private volatile String[] pluralsDataCache = null;
        private volatile SoftReference<ParsingData> parsingDataCache = new SoftReference<>(null);
        private volatile Map<String, String> unitPatternsCache = null;
        private volatile CurrencyData.CurrencySpacingInfo spacingInfoCache = null;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        public static class FormattingData {
            final String isoCode;
            String displayName = null;
            String symbol = null;
            CurrencyData.CurrencyFormatInfo formatInfo = null;

            FormattingData(String isoCode) {
                this.isoCode = isoCode;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        public static class VariantSymbol {
            final String isoCode;
            String symbol = null;
            final String variant;

            VariantSymbol(String isoCode, String variant) {
                this.isoCode = isoCode;
                this.variant = variant;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        public static class ParsingData {
            Map<String, String> symbolToIsoCode = new HashMap();
            Map<String, String> nameToIsoCode = new HashMap();

            ParsingData() {
            }
        }

        public ICUCurrencyDisplayInfo(ULocale locale, ICUResourceBundle rb, boolean fallback) {
            this.locale = locale;
            this.fallback = fallback;
            this.rb = rb;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public ULocale getULocale() {
            return this.rb.getULocale();
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public String getName(String isoCode) {
            FormattingData formattingData = fetchFormattingData(isoCode);
            if (formattingData.displayName == null && this.fallback) {
                return isoCode;
            }
            return formattingData.displayName;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public String getSymbol(String isoCode) {
            FormattingData formattingData = fetchFormattingData(isoCode);
            if (formattingData.symbol == null && this.fallback) {
                return isoCode;
            }
            return formattingData.symbol;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public String getNarrowSymbol(String isoCode) {
            VariantSymbol variantSymbol = fetchVariantSymbol(isoCode, "narrow");
            if (variantSymbol.symbol == null && this.fallback) {
                return getSymbol(isoCode);
            }
            return variantSymbol.symbol;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public String getFormalSymbol(String isoCode) {
            VariantSymbol variantSymbol = fetchVariantSymbol(isoCode, "formal");
            if (variantSymbol.symbol == null && this.fallback) {
                return getSymbol(isoCode);
            }
            return variantSymbol.symbol;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public String getVariantSymbol(String isoCode) {
            VariantSymbol variantSymbol = fetchVariantSymbol(isoCode, "variant");
            if (variantSymbol.symbol == null && this.fallback) {
                return getSymbol(isoCode);
            }
            return variantSymbol.symbol;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public String getPluralName(String isoCode, String pluralKey) {
            StandardPlural plural = StandardPlural.orNullFromString(pluralKey);
            String[] pluralsData = fetchPluralsData(isoCode);
            Set<String> pluralKeys = fetchUnitPatterns().keySet();
            String result = null;
            if (plural != null) {
                result = pluralsData[plural.ordinal() + 1];
            }
            if (result == null && (this.fallback || pluralKeys.contains(pluralKey))) {
                result = pluralsData[StandardPlural.OTHER.ordinal() + 1];
            }
            if (result == null && (this.fallback || pluralKeys.contains(pluralKey))) {
                FormattingData formattingData = fetchFormattingData(isoCode);
                result = formattingData.displayName;
            }
            if (result == null && this.fallback) {
                return isoCode;
            }
            return result;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public Map<String, String> symbolMap() {
            ParsingData parsingData = fetchParsingData();
            return parsingData.symbolToIsoCode;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public Map<String, String> nameMap() {
            ParsingData parsingData = fetchParsingData();
            return parsingData.nameToIsoCode;
        }

        @Override // android.icu.impl.CurrencyData.CurrencyDisplayInfo
        public Map<String, String> getUnitPatterns() {
            Map<String, String> unitPatterns = fetchUnitPatterns();
            return unitPatterns;
        }

        @Override // android.icu.impl.CurrencyData.CurrencyDisplayInfo
        public CurrencyData.CurrencyFormatInfo getFormatInfo(String isoCode) {
            FormattingData formattingData = fetchFormattingData(isoCode);
            return formattingData.formatInfo;
        }

        @Override // android.icu.impl.CurrencyData.CurrencyDisplayInfo
        public CurrencyData.CurrencySpacingInfo getSpacingInfo() {
            CurrencyData.CurrencySpacingInfo spacingInfo = fetchSpacingInfo();
            if ((!spacingInfo.hasBeforeCurrency || !spacingInfo.hasAfterCurrency) && this.fallback) {
                return CurrencyData.CurrencySpacingInfo.DEFAULT;
            }
            return spacingInfo;
        }

        FormattingData fetchFormattingData(String isoCode) {
            FormattingData result = this.formattingDataCache;
            if (result == null || !result.isoCode.equals(isoCode)) {
                FormattingData result2 = new FormattingData(isoCode);
                CurrencySink sink = new CurrencySink(!this.fallback, CurrencySink.EntrypointTable.CURRENCIES);
                sink.formattingData = result2;
                this.rb.getAllItemsWithFallbackNoFail("Currencies/" + isoCode, sink);
                this.formattingDataCache = result2;
                return result2;
            }
            return result;
        }

        VariantSymbol fetchVariantSymbol(String isoCode, String variant) {
            VariantSymbol result = this.variantSymbolCache;
            if (result == null || !result.isoCode.equals(isoCode) || !result.variant.equals(variant)) {
                VariantSymbol result2 = new VariantSymbol(isoCode, variant);
                CurrencySink sink = new CurrencySink(!this.fallback, CurrencySink.EntrypointTable.CURRENCY_VARIANT);
                sink.variantSymbol = result2;
                this.rb.getAllItemsWithFallbackNoFail("Currencies%" + variant + "/" + isoCode, sink);
                this.variantSymbolCache = result2;
                return result2;
            }
            return result;
        }

        String[] fetchPluralsData(String isoCode) {
            String[] result = this.pluralsDataCache;
            if (result == null || !result[0].equals(isoCode)) {
                String[] result2 = new String[StandardPlural.COUNT + 1];
                result2[0] = isoCode;
                CurrencySink sink = new CurrencySink(!this.fallback, CurrencySink.EntrypointTable.CURRENCY_PLURALS);
                sink.pluralsData = result2;
                this.rb.getAllItemsWithFallbackNoFail("CurrencyPlurals/" + isoCode, sink);
                this.pluralsDataCache = result2;
                return result2;
            }
            return result;
        }

        ParsingData fetchParsingData() {
            ParsingData result = this.parsingDataCache.get();
            if (result == null) {
                ParsingData result2 = new ParsingData();
                CurrencySink sink = new CurrencySink(!this.fallback, CurrencySink.EntrypointTable.TOP);
                sink.parsingData = result2;
                this.rb.getAllItemsWithFallback("", sink);
                this.parsingDataCache = new SoftReference<>(result2);
                return result2;
            }
            return result;
        }

        Map<String, String> fetchUnitPatterns() {
            Map<String, String> result = this.unitPatternsCache;
            if (result == null) {
                Map<String, String> result2 = new HashMap<>();
                CurrencySink sink = new CurrencySink(!this.fallback, CurrencySink.EntrypointTable.CURRENCY_UNIT_PATTERNS);
                sink.unitPatterns = result2;
                this.rb.getAllItemsWithFallback("CurrencyUnitPatterns", sink);
                this.unitPatternsCache = result2;
                return result2;
            }
            return result;
        }

        CurrencyData.CurrencySpacingInfo fetchSpacingInfo() {
            CurrencyData.CurrencySpacingInfo result = this.spacingInfoCache;
            if (result == null) {
                CurrencyData.CurrencySpacingInfo result2 = new CurrencyData.CurrencySpacingInfo();
                CurrencySink sink = new CurrencySink(!this.fallback, CurrencySink.EntrypointTable.CURRENCY_SPACING);
                sink.spacingInfo = result2;
                this.rb.getAllItemsWithFallback("currencySpacing", sink);
                this.spacingInfoCache = result2;
                return result2;
            }
            return result;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        public static final class CurrencySink extends UResource.Sink {
            static final /* synthetic */ boolean $assertionsDisabled = false;
            final EntrypointTable entrypointTable;
            final boolean noRoot;
            FormattingData formattingData = null;
            String[] pluralsData = null;
            ParsingData parsingData = null;
            Map<String, String> unitPatterns = null;
            CurrencyData.CurrencySpacingInfo spacingInfo = null;
            VariantSymbol variantSymbol = null;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
            public enum EntrypointTable {
                TOP,
                CURRENCIES,
                CURRENCY_PLURALS,
                CURRENCY_VARIANT,
                CURRENCY_SPACING,
                CURRENCY_UNIT_PATTERNS
            }

            CurrencySink(boolean noRoot, EntrypointTable entrypointTable) {
                this.noRoot = noRoot;
                this.entrypointTable = entrypointTable;
            }

            @Override // android.icu.impl.UResource.Sink
            public void put(UResource.Key key, UResource.Value value, boolean isRoot) {
                if (this.noRoot && isRoot) {
                    return;
                }
                switch (this.entrypointTable) {
                    case TOP:
                        consumeTopTable(key, value);
                        return;
                    case CURRENCIES:
                        consumeCurrenciesEntry(key, value);
                        return;
                    case CURRENCY_PLURALS:
                        consumeCurrencyPluralsEntry(key, value);
                        return;
                    case CURRENCY_VARIANT:
                        consumeCurrenciesVariantEntry(key, value);
                        return;
                    case CURRENCY_SPACING:
                        consumeCurrencySpacingTable(key, value);
                        return;
                    case CURRENCY_UNIT_PATTERNS:
                        consumeCurrencyUnitPatternsTable(key, value);
                        return;
                    default:
                        return;
                }
            }

            private void consumeTopTable(UResource.Key key, UResource.Value value) {
                UResource.Table table = value.getTable();
                for (int i = 0; table.getKeyAndValue(i, key, value); i++) {
                    if (key.contentEquals("Currencies")) {
                        consumeCurrenciesTable(key, value);
                    } else if (key.contentEquals("Currencies%variant")) {
                        consumeCurrenciesVariantTable(key, value);
                    } else if (key.contentEquals("CurrencyPlurals")) {
                        consumeCurrencyPluralsTable(key, value);
                    }
                }
            }

            void consumeCurrenciesTable(UResource.Key key, UResource.Value value) {
                UResource.Table table = value.getTable();
                for (int i = 0; table.getKeyAndValue(i, key, value); i++) {
                    String isoCode = key.toString();
                    if (value.getType() != 8) {
                        throw new ICUException("Unexpected data type in Currencies table for " + isoCode);
                    }
                    UResource.Array array = value.getArray();
                    this.parsingData.symbolToIsoCode.put(isoCode, isoCode);
                    array.getValue(0, value);
                    this.parsingData.symbolToIsoCode.put(value.getString(), isoCode);
                    array.getValue(1, value);
                    this.parsingData.nameToIsoCode.put(value.getString(), isoCode);
                }
            }

            void consumeCurrenciesEntry(UResource.Key key, UResource.Value value) {
                String isoCode = key.toString();
                if (value.getType() != 8) {
                    throw new ICUException("Unexpected data type in Currencies table for " + isoCode);
                }
                UResource.Array array = value.getArray();
                if (this.formattingData.symbol == null) {
                    array.getValue(0, value);
                    this.formattingData.symbol = value.getString();
                }
                if (this.formattingData.displayName == null) {
                    array.getValue(1, value);
                    this.formattingData.displayName = value.getString();
                }
                if (array.getSize() > 2 && this.formattingData.formatInfo == null) {
                    array.getValue(2, value);
                    UResource.Array formatArray = value.getArray();
                    formatArray.getValue(0, value);
                    String formatPattern = value.getString();
                    formatArray.getValue(1, value);
                    String decimalSeparator = value.getString();
                    formatArray.getValue(2, value);
                    String groupingSeparator = value.getString();
                    this.formattingData.formatInfo = new CurrencyData.CurrencyFormatInfo(isoCode, formatPattern, decimalSeparator, groupingSeparator);
                }
            }

            void consumeCurrenciesVariantEntry(UResource.Key key, UResource.Value value) {
                if (this.variantSymbol.symbol == null) {
                    this.variantSymbol.symbol = value.getString();
                }
            }

            void consumeCurrenciesVariantTable(UResource.Key key, UResource.Value value) {
                UResource.Table table = value.getTable();
                for (int i = 0; table.getKeyAndValue(i, key, value); i++) {
                    String isoCode = key.toString();
                    this.parsingData.symbolToIsoCode.put(value.getString(), isoCode);
                }
            }

            void consumeCurrencyPluralsTable(UResource.Key key, UResource.Value value) {
                UResource.Table table = value.getTable();
                for (int i = 0; table.getKeyAndValue(i, key, value); i++) {
                    String isoCode = key.toString();
                    UResource.Table pluralsTable = value.getTable();
                    for (int j = 0; pluralsTable.getKeyAndValue(j, key, value); j++) {
                        StandardPlural plural = StandardPlural.orNullFromString(key.toString());
                        if (plural == null) {
                            throw new ICUException("Could not make StandardPlural from keyword " + ((Object) key));
                        }
                        this.parsingData.nameToIsoCode.put(value.getString(), isoCode);
                    }
                }
            }

            void consumeCurrencyPluralsEntry(UResource.Key key, UResource.Value value) {
                UResource.Table pluralsTable = value.getTable();
                for (int j = 0; pluralsTable.getKeyAndValue(j, key, value); j++) {
                    StandardPlural plural = StandardPlural.orNullFromString(key.toString());
                    if (plural == null) {
                        throw new ICUException("Could not make StandardPlural from keyword " + ((Object) key));
                    }
                    if (this.pluralsData[plural.ordinal() + 1] == null) {
                        this.pluralsData[plural.ordinal() + 1] = value.getString();
                    }
                }
            }

            void consumeCurrencySpacingTable(UResource.Key key, UResource.Value value) {
                CurrencyData.CurrencySpacingInfo.SpacingType type;
                CurrencyData.CurrencySpacingInfo.SpacingPattern pattern;
                UResource.Table spacingTypesTable = value.getTable();
                for (int i = 0; spacingTypesTable.getKeyAndValue(i, key, value); i++) {
                    if (key.contentEquals("beforeCurrency")) {
                        type = CurrencyData.CurrencySpacingInfo.SpacingType.BEFORE;
                        this.spacingInfo.hasBeforeCurrency = true;
                    } else if (key.contentEquals("afterCurrency")) {
                        type = CurrencyData.CurrencySpacingInfo.SpacingType.AFTER;
                        this.spacingInfo.hasAfterCurrency = true;
                    }
                    UResource.Table patternsTable = value.getTable();
                    for (int j = 0; patternsTable.getKeyAndValue(j, key, value); j++) {
                        if (key.contentEquals("currencyMatch")) {
                            pattern = CurrencyData.CurrencySpacingInfo.SpacingPattern.CURRENCY_MATCH;
                        } else if (key.contentEquals("surroundingMatch")) {
                            pattern = CurrencyData.CurrencySpacingInfo.SpacingPattern.SURROUNDING_MATCH;
                        } else if (key.contentEquals("insertBetween")) {
                            pattern = CurrencyData.CurrencySpacingInfo.SpacingPattern.INSERT_BETWEEN;
                        }
                        this.spacingInfo.setSymbolIfNull(type, pattern, value.getString());
                    }
                }
            }

            void consumeCurrencyUnitPatternsTable(UResource.Key key, UResource.Value value) {
                UResource.Table table = value.getTable();
                for (int i = 0; table.getKeyAndValue(i, key, value); i++) {
                    String pluralKeyword = key.toString();
                    if (this.unitPatterns.get(pluralKeyword) == null) {
                        this.unitPatterns.put(pluralKeyword, value.getString());
                    }
                }
            }
        }
    }
}
