package android.icu.impl;

import android.icu.text.CurrencyDisplayNames;
import android.icu.util.ULocale;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class CurrencyData {
    public static final CurrencyDisplayInfoProvider provider;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static abstract class CurrencyDisplayInfo extends CurrencyDisplayNames {
        public abstract CurrencyFormatInfo getFormatInfo(String str);

        public abstract CurrencySpacingInfo getSpacingInfo();

        public abstract Map<String, String> getUnitPatterns();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public interface CurrencyDisplayInfoProvider {
        CurrencyDisplayInfo getInstance(ULocale uLocale, boolean z);

        boolean hasData();
    }

    private CurrencyData() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class CurrencyFormatInfo {
        public final String currencyPattern;
        public final String isoCode;
        public final String monetaryDecimalSeparator;
        public final String monetaryGroupingSeparator;

        public CurrencyFormatInfo(String isoCode, String currencyPattern, String monetarySeparator, String monetaryGroupingSeparator) {
            this.isoCode = isoCode;
            this.currencyPattern = currencyPattern;
            this.monetaryDecimalSeparator = monetarySeparator;
            this.monetaryGroupingSeparator = monetaryGroupingSeparator;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class CurrencySpacingInfo {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final String DEFAULT_INSERT = " ";
        private static final String DEFAULT_CUR_MATCH = "[:letter:]";
        private static final String DEFAULT_CTX_MATCH = "[:digit:]";
        public static final CurrencySpacingInfo DEFAULT = new CurrencySpacingInfo(DEFAULT_CUR_MATCH, DEFAULT_CTX_MATCH, " ", DEFAULT_CUR_MATCH, DEFAULT_CTX_MATCH, " ");
        private final String[][] symbols = (String[][]) Array.newInstance((Class<?>) String.class, SpacingType.COUNT.ordinal(), SpacingPattern.COUNT.ordinal());
        public boolean hasBeforeCurrency = false;
        public boolean hasAfterCurrency = false;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        public enum SpacingType {
            BEFORE,
            AFTER,
            COUNT
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        public enum SpacingPattern {
            CURRENCY_MATCH(0),
            SURROUNDING_MATCH(1),
            INSERT_BETWEEN(2),
            COUNT;

            static final /* synthetic */ boolean $assertionsDisabled = false;

            SpacingPattern(int value) {
            }
        }

        public CurrencySpacingInfo() {
        }

        public CurrencySpacingInfo(String... strings) {
            int k = 0;
            for (int i = 0; i < SpacingType.COUNT.ordinal(); i++) {
                for (int j = 0; j < SpacingPattern.COUNT.ordinal(); j++) {
                    this.symbols[i][j] = strings[k];
                    k++;
                }
            }
        }

        public void setSymbolIfNull(SpacingType type, SpacingPattern pattern, String value) {
            int i = type.ordinal();
            int j = pattern.ordinal();
            if (this.symbols[i][j] == null) {
                this.symbols[i][j] = value;
            }
        }

        public String[] getBeforeSymbols() {
            return this.symbols[SpacingType.BEFORE.ordinal()];
        }

        public String[] getAfterSymbols() {
            return this.symbols[SpacingType.AFTER.ordinal()];
        }
    }

    static {
        CurrencyDisplayInfoProvider temp;
        try {
            Class<?> clzz = Class.forName("android.icu.impl.ICUCurrencyDisplayInfoProvider");
            temp = (CurrencyDisplayInfoProvider) clzz.newInstance();
        } catch (Throwable th) {
            temp = new CurrencyDisplayInfoProvider() { // from class: android.icu.impl.CurrencyData.1
                @Override // android.icu.impl.CurrencyData.CurrencyDisplayInfoProvider
                public CurrencyDisplayInfo getInstance(ULocale locale, boolean withFallback) {
                    return DefaultInfo.getWithFallback(withFallback);
                }

                @Override // android.icu.impl.CurrencyData.CurrencyDisplayInfoProvider
                public boolean hasData() {
                    return false;
                }
            };
        }
        provider = temp;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class DefaultInfo extends CurrencyDisplayInfo {
        private static final CurrencyDisplayInfo FALLBACK_INSTANCE = new DefaultInfo(true);
        private static final CurrencyDisplayInfo NO_FALLBACK_INSTANCE = new DefaultInfo(false);
        private final boolean fallback;

        private DefaultInfo(boolean fallback) {
            this.fallback = fallback;
        }

        public static final CurrencyDisplayInfo getWithFallback(boolean fallback) {
            return fallback ? FALLBACK_INSTANCE : NO_FALLBACK_INSTANCE;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public String getName(String isoCode) {
            if (this.fallback) {
                return isoCode;
            }
            return null;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public String getPluralName(String isoCode, String pluralType) {
            if (this.fallback) {
                return isoCode;
            }
            return null;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public String getSymbol(String isoCode) {
            if (this.fallback) {
                return isoCode;
            }
            return null;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public String getNarrowSymbol(String isoCode) {
            if (this.fallback) {
                return isoCode;
            }
            return null;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public String getFormalSymbol(String isoCode) {
            if (this.fallback) {
                return isoCode;
            }
            return null;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public String getVariantSymbol(String isoCode) {
            if (this.fallback) {
                return isoCode;
            }
            return null;
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public Map<String, String> symbolMap() {
            return Collections.emptyMap();
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public Map<String, String> nameMap() {
            return Collections.emptyMap();
        }

        @Override // android.icu.text.CurrencyDisplayNames
        public ULocale getULocale() {
            return ULocale.ROOT;
        }

        @Override // android.icu.impl.CurrencyData.CurrencyDisplayInfo
        public Map<String, String> getUnitPatterns() {
            if (this.fallback) {
                return Collections.emptyMap();
            }
            return null;
        }

        @Override // android.icu.impl.CurrencyData.CurrencyDisplayInfo
        public CurrencyFormatInfo getFormatInfo(String isoCode) {
            return null;
        }

        @Override // android.icu.impl.CurrencyData.CurrencyDisplayInfo
        public CurrencySpacingInfo getSpacingInfo() {
            if (this.fallback) {
                return CurrencySpacingInfo.DEFAULT;
            }
            return null;
        }
    }
}
