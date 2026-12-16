package android.icu.util;

import android.icu.impl.CacheBase;
import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.ICUResourceTableAccess;
import android.icu.impl.LocaleIDParser;
import android.icu.impl.LocaleIDs;
import android.icu.impl.SoftCache;
import android.icu.impl.Utility;
import android.icu.impl.locale.AsciiUtil;
import android.icu.impl.locale.BaseLocale;
import android.icu.impl.locale.Extension;
import android.icu.impl.locale.InternalLocaleBuilder;
import android.icu.impl.locale.KeyTypeData;
import android.icu.impl.locale.LSR;
import android.icu.impl.locale.LanguageTag;
import android.icu.impl.locale.LikelySubtags;
import android.icu.impl.locale.LocaleExtensions;
import android.icu.impl.locale.LocaleSyntaxException;
import android.icu.impl.locale.ParseStatus;
import android.icu.impl.locale.UnicodeLocaleExtension;
import android.icu.impl.number.Padder;
import android.icu.lang.UScript;
import android.icu.text.DateFormat;
import android.icu.text.LocaleDisplayNames;
import android.icu.util.LocaleMatcher;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class ULocale implements Serializable, Comparable<ULocale> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static Type ACTUAL_LOCALE = null;
    private static final String LANG_DIR_STRING = "root-en-es-pt-zh-ja-ko-de-fr-it-ar+he+fa+ru-nl-pl-th-tr-";
    private static final String LOCALE_ATTRIBUTE_KEY = "attribute";
    public static final char PRIVATE_USE_EXTENSION = 'x';
    private static final String UNDEFINED_LANGUAGE = "und";
    private static final String UNDEFINED_REGION = "ZZ";
    private static final String UNDEFINED_SCRIPT = "Zzzz";
    private static final char UNDERSCORE = '_';
    public static final char UNICODE_LOCALE_EXTENSION = 'u';
    public static Type VALID_LOCALE = null;
    private static volatile ULocale defaultULocale = null;
    private static Set<String> gKnownCanonicalizedCases = null;
    private static final long serialVersionUID = 3715177670352309217L;
    private volatile transient BaseLocale baseLocale;
    private volatile transient LocaleExtensions extensions;
    private volatile transient Locale locale;
    private String localeID;
    private static CacheBase<String, String, Void> nameCache = new SoftCache<String, String, Void>() { // from class: android.icu.util.ULocale.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.icu.impl.CacheBase
        public String createInstance(String tmpLocaleID, Void unused) {
            return new LocaleIDParser(tmpLocaleID).getName();
        }
    };
    public static final ULocale ENGLISH = new ULocale("en", Locale.ENGLISH);
    public static final ULocale FRENCH = new ULocale("fr", Locale.FRENCH);
    public static final ULocale GERMAN = new ULocale("de", Locale.GERMAN);
    public static final ULocale ITALIAN = new ULocale("it", Locale.ITALIAN);
    public static final ULocale JAPANESE = new ULocale("ja", Locale.JAPANESE);
    public static final ULocale KOREAN = new ULocale("ko", Locale.KOREAN);
    public static final ULocale CHINESE = new ULocale("zh", Locale.CHINESE);
    public static final ULocale SIMPLIFIED_CHINESE = new ULocale("zh_Hans");
    public static final ULocale TRADITIONAL_CHINESE = new ULocale("zh_Hant");
    public static final ULocale FRANCE = new ULocale("fr_FR", Locale.FRANCE);
    public static final ULocale GERMANY = new ULocale("de_DE", Locale.GERMANY);
    public static final ULocale ITALY = new ULocale("it_IT", Locale.ITALY);
    public static final ULocale JAPAN = new ULocale("ja_JP", Locale.JAPAN);
    public static final ULocale KOREA = new ULocale("ko_KR", Locale.KOREA);
    public static final ULocale CHINA = new ULocale("zh_Hans_CN");
    public static final ULocale PRC = CHINA;
    public static final ULocale TAIWAN = new ULocale("zh_Hant_TW");
    public static final ULocale UK = new ULocale("en_GB", Locale.UK);
    public static final ULocale US = new ULocale("en_US", Locale.US);
    public static final ULocale CANADA = new ULocale("en_CA", Locale.CANADA);
    public static final ULocale CANADA_FRENCH = new ULocale("fr_CA", Locale.CANADA_FRENCH);
    private static final String EMPTY_STRING = "";
    private static final Locale EMPTY_LOCALE = new Locale(EMPTY_STRING, EMPTY_STRING);
    public static final ULocale ROOT = new ULocale(EMPTY_STRING, EMPTY_LOCALE);
    private static final SoftCache<Locale, ULocale, Void> CACHE = new SoftCache<Locale, ULocale, Void>() { // from class: android.icu.util.ULocale.2
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.icu.impl.CacheBase
        public ULocale createInstance(Locale key, Void unused) {
            return JDKLocaleHelper.toULocale(key);
        }
    };
    private static String[][] CANONICALIZE_MAP = {new String[]{"art__LOJBAN", "jbo"}, new String[]{"cel__GAULISH", "cel__GAULISH"}, new String[]{"de__1901", "de__1901"}, new String[]{"de__1906", "de__1906"}, new String[]{"en__BOONT", "en__BOONT"}, new String[]{"en__SCOUSE", "en__SCOUSE"}, new String[]{"hy__AREVELA", "hy", null, null}, new String[]{"hy__AREVMDA", "hyw", null, null}, new String[]{"sl__ROZAJ", "sl__ROZAJ"}, new String[]{"zh__GUOYU", "zh"}, new String[]{"zh__HAKKA", "hak"}, new String[]{"zh__XIANG", "hsn"}, new String[]{"zh_GAN", "gan"}, new String[]{"zh_MIN", "zh__MIN"}, new String[]{"zh_MIN_NAN", "nan"}, new String[]{"zh_WUU", "wuu"}, new String[]{"zh_YUE", "yue"}};
    private static Locale[] defaultCategoryLocales = new Locale[Category.values().length];
    private static ULocale[] defaultCategoryULocales = new ULocale[Category.values().length];

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum AvailableType {
        DEFAULT,
        ONLY_LEGACY_ALIASES,
        WITH_LEGACY_ALIASES
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum Category {
        DISPLAY,
        FORMAT
    }

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum Minimize {
        FAVOR_SCRIPT,
        FAVOR_REGION
    }

    static {
        Locale defaultLocale = Locale.getDefault();
        defaultULocale = forLocale(defaultLocale);
        int i = 0;
        if (JDKLocaleHelper.hasLocaleCategories()) {
            Category[] values = Category.values();
            int length = values.length;
            while (i < length) {
                Category cat = values[i];
                int idx = cat.ordinal();
                defaultCategoryLocales[idx] = JDKLocaleHelper.getDefault(cat);
                defaultCategoryULocales[idx] = forLocale(defaultCategoryLocales[idx]);
                i++;
            }
        } else {
            Category[] values2 = Category.values();
            int length2 = values2.length;
            while (i < length2) {
                int idx2 = values2[i].ordinal();
                defaultCategoryLocales[idx2] = defaultLocale;
                defaultCategoryULocales[idx2] = defaultULocale;
                i++;
            }
        }
        gKnownCanonicalizedCases = null;
        ACTUAL_LOCALE = new Type();
        VALID_LOCALE = new Type();
    }

    private ULocale(String localeID, Locale locale) {
        this.localeID = localeID;
        this.locale = locale;
    }

    public static ULocale forLocale(Locale loc) {
        if (loc == null) {
            return null;
        }
        return CACHE.getInstance(loc, null);
    }

    public ULocale(String localeID) {
        this.localeID = getName(localeID);
    }

    public ULocale(String a, String b) {
        this(a, b, (String) null);
    }

    public ULocale(String a, String b, String c) {
        this.localeID = getName(lscvToID(a, b, c, EMPTY_STRING));
    }

    public static ULocale createCanonical(String nonCanonicalID) {
        return new ULocale(canonicalize(nonCanonicalID), (Locale) null);
    }

    public static ULocale createCanonical(ULocale locale) {
        return createCanonical(locale.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lscvToID(String lang, String script, String country, String variant) {
        StringBuilder buf = new StringBuilder();
        if (lang != null && lang.length() > 0) {
            buf.append(lang);
        }
        if (script != null && script.length() > 0) {
            buf.append(UNDERSCORE);
            buf.append(script);
        }
        if (country != null && country.length() > 0) {
            buf.append(UNDERSCORE);
            buf.append(country);
        }
        if (variant != null && variant.length() > 0) {
            if (country == null || country.length() == 0) {
                buf.append(UNDERSCORE);
            }
            buf.append(UNDERSCORE);
            buf.append(variant);
        }
        return buf.toString();
    }

    public Locale toLocale() {
        if (this.locale == null) {
            this.locale = JDKLocaleHelper.toLocale(this);
        }
        return this.locale;
    }

    public static ULocale getDefault() {
        ULocale currentDefaultULocale = defaultULocale;
        if (currentDefaultULocale == null) {
            return ROOT;
        }
        if (currentDefaultULocale.locale.equals(Locale.getDefault())) {
            return currentDefaultULocale;
        }
        synchronized (ULocale.class) {
            Locale currentDefault = Locale.getDefault();
            ULocale currentDefaultULocale2 = defaultULocale;
            if (currentDefaultULocale2.locale.equals(currentDefault)) {
                return currentDefaultULocale2;
            }
            ULocale nextULocale = forLocale(currentDefault);
            if (!JDKLocaleHelper.hasLocaleCategories()) {
                for (Category cat : Category.values()) {
                    int idx = cat.ordinal();
                    defaultCategoryLocales[idx] = currentDefault;
                    defaultCategoryULocales[idx] = nextULocale;
                }
            }
            defaultULocale = nextULocale;
            return nextULocale;
        }
    }

    public static synchronized void setDefault(ULocale newLocale) {
        synchronized (ULocale.class) {
            Locale.setDefault(newLocale.toLocale());
            defaultULocale = newLocale;
            for (Category cat : Category.values()) {
                setDefault(cat, newLocale);
            }
        }
    }

    public static ULocale getDefault(Category category) {
        synchronized (ULocale.class) {
            int idx = category.ordinal();
            if (defaultCategoryULocales[idx] == null) {
                return ROOT;
            }
            if (JDKLocaleHelper.hasLocaleCategories()) {
                Locale currentCategoryDefault = JDKLocaleHelper.getDefault(category);
                if (!defaultCategoryLocales[idx].equals(currentCategoryDefault)) {
                    defaultCategoryLocales[idx] = currentCategoryDefault;
                    defaultCategoryULocales[idx] = forLocale(currentCategoryDefault);
                }
            } else {
                Locale currentDefault = Locale.getDefault();
                if (!defaultULocale.locale.equals(currentDefault)) {
                    defaultULocale = forLocale(currentDefault);
                    for (Category cat : Category.values()) {
                        int tmpIdx = cat.ordinal();
                        defaultCategoryLocales[tmpIdx] = currentDefault;
                        defaultCategoryULocales[tmpIdx] = forLocale(currentDefault);
                    }
                }
            }
            return defaultCategoryULocales[idx];
        }
    }

    public static synchronized void setDefault(Category category, ULocale newLocale) {
        synchronized (ULocale.class) {
            Locale newJavaDefault = newLocale.toLocale();
            int idx = category.ordinal();
            defaultCategoryULocales[idx] = newLocale;
            defaultCategoryLocales[idx] = newJavaDefault;
            JDKLocaleHelper.setDefault(category, newJavaDefault);
        }
    }

    public Object clone() {
        return this;
    }

    public int hashCode() {
        return this.localeID.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ULocale) {
            return this.localeID.equals(((ULocale) obj).localeID);
        }
        return false;
    }

    @Override // java.lang.Comparable
    public int compareTo(ULocale other) {
        int i;
        int i2;
        if (this == other) {
            return 0;
        }
        int cmp = getLanguage().compareTo(other.getLanguage());
        if (cmp == 0 && (cmp = getScript().compareTo(other.getScript())) == 0 && (cmp = getCountry().compareTo(other.getCountry())) == 0 && (cmp = getVariant().compareTo(other.getVariant())) == 0) {
            Iterator<String> thisKwdItr = getKeywords();
            Iterator<String> otherKwdItr = other.getKeywords();
            if (thisKwdItr == null) {
                if (otherKwdItr == null) {
                    i2 = 0;
                } else {
                    i2 = -1;
                }
                cmp = i2;
            } else if (otherKwdItr == null) {
                cmp = 1;
            } else {
                while (true) {
                    if (cmp != 0 || !thisKwdItr.hasNext()) {
                        break;
                    }
                    if (!otherKwdItr.hasNext()) {
                        cmp = 1;
                        break;
                    }
                    String thisKey = thisKwdItr.next();
                    String otherKey = otherKwdItr.next();
                    cmp = thisKey.compareTo(otherKey);
                    if (cmp == 0) {
                        String thisVal = getKeywordValue(thisKey);
                        String otherVal = other.getKeywordValue(otherKey);
                        if (thisVal == null) {
                            if (otherVal == null) {
                                i = 0;
                            } else {
                                i = -1;
                            }
                            cmp = i;
                        } else if (otherVal == null) {
                            cmp = 1;
                        } else {
                            cmp = thisVal.compareTo(otherVal);
                        }
                    }
                }
                if (cmp == 0 && otherKwdItr.hasNext()) {
                    cmp = -1;
                }
            }
        }
        if (cmp < 0) {
            return -1;
        }
        return cmp > 0 ? 1 : 0;
    }

    public static ULocale[] getAvailableLocales() {
        return (ULocale[]) ICUResourceBundle.getAvailableULocales().clone();
    }

    public static Collection<ULocale> getAvailableLocalesByType(AvailableType type) {
        List<ULocale> result;
        if (type == null) {
            throw new IllegalArgumentException();
        }
        if (type == AvailableType.WITH_LEGACY_ALIASES) {
            result = new ArrayList<>();
            Collections.addAll(result, ICUResourceBundle.getAvailableULocales(AvailableType.DEFAULT));
            Collections.addAll(result, ICUResourceBundle.getAvailableULocales(AvailableType.ONLY_LEGACY_ALIASES));
        } else {
            result = Arrays.asList(ICUResourceBundle.getAvailableULocales(type));
        }
        return Collections.unmodifiableList(result);
    }

    public static String[] getISOCountries() {
        return LocaleIDs.getISOCountries();
    }

    public static String[] getISOLanguages() {
        return LocaleIDs.getISOLanguages();
    }

    public String getLanguage() {
        return base().getLanguage();
    }

    public static String getLanguage(String localeID) {
        return new LocaleIDParser(localeID).getLanguage();
    }

    public String getScript() {
        return base().getScript();
    }

    public static String getScript(String localeID) {
        return new LocaleIDParser(localeID).getScript();
    }

    public String getCountry() {
        return base().getRegion();
    }

    public static String getCountry(String localeID) {
        return new LocaleIDParser(localeID).getCountry();
    }

    private static String getRegionFromKey(ULocale locale, String key) {
        String region = locale.getKeywordValue(key);
        if (region != null && region.length() >= 3 && region.length() <= 7) {
            if (Character.isLetter(region.charAt(0))) {
                return AsciiUtil.toUpperString(region.substring(0, 2));
            }
            return region.substring(0, 3);
        }
        return null;
    }

    @Deprecated
    public static String getRegionForSupplementalData(ULocale locale, boolean inferRegion) {
        String region = getRegionFromKey(locale, "rg");
        if (region != null) {
            return region;
        }
        String region2 = locale.getCountry();
        if (region2.length() == 0 && inferRegion) {
            String region3 = getRegionFromKey(locale, "sd");
            if (region3 != null) {
                return region3;
            }
            ULocale maximized = addLikelySubtags(locale);
            return maximized.getCountry();
        }
        return region2;
    }

    public String getVariant() {
        return base().getVariant();
    }

    public static String getVariant(String localeID) {
        return new LocaleIDParser(localeID).getVariant();
    }

    public static String getFallback(String localeID) {
        return getFallbackString(getName(localeID));
    }

    public ULocale getFallback() {
        if (this.localeID.length() == 0 || this.localeID.charAt(0) == '@') {
            return null;
        }
        return new ULocale(getFallbackString(this.localeID), (Locale) null);
    }

    private static String getFallbackString(String fallback) {
        int last;
        int extStart = fallback.indexOf(64);
        if (extStart == -1) {
            extStart = fallback.length();
        }
        int last2 = fallback.lastIndexOf(95, extStart);
        if (last2 == -1) {
            last = 0;
        } else {
            while (last2 > 0 && fallback.charAt(last2 - 1) == '_') {
                last2--;
            }
            last = last2;
        }
        return fallback.substring(0, last) + fallback.substring(extStart);
    }

    public String getBaseName() {
        return getBaseName(this.localeID);
    }

    public static String getBaseName(String localeID) {
        if (localeID.indexOf(64) == -1) {
            return localeID;
        }
        return new LocaleIDParser(localeID).getBaseName();
    }

    public String getName() {
        return this.localeID;
    }

    private static int getShortestSubtagLength(String localeID) {
        int localeIDLength = localeID.length();
        int length = localeIDLength;
        boolean reset = true;
        int tmpLength = 0;
        for (int i = 0; i < localeIDLength; i++) {
            if (localeID.charAt(i) != '_' && localeID.charAt(i) != '-') {
                if (reset) {
                    reset = false;
                    tmpLength = 0;
                }
                tmpLength++;
            } else {
                if (tmpLength != 0 && tmpLength < length) {
                    length = tmpLength;
                }
                reset = true;
            }
        }
        return length;
    }

    public static String getName(String localeID) {
        String tmpLocaleID;
        String tmpLocaleID2 = localeID;
        if (localeID != null && !localeID.contains("@") && getShortestSubtagLength(localeID) == 1) {
            if (localeID.indexOf(95) >= 0 && localeID.charAt(1) != '_' && localeID.charAt(1) != '-') {
                tmpLocaleID2 = localeID.replace(UNDERSCORE, '-');
            }
            tmpLocaleID = forLanguageTag(tmpLocaleID2).getName();
            if (tmpLocaleID.length() == 0) {
                tmpLocaleID = localeID;
            }
        } else if ("root".equalsIgnoreCase(localeID)) {
            tmpLocaleID = EMPTY_STRING;
        } else {
            tmpLocaleID = stripLeadingUnd(localeID);
        }
        return nameCache.getInstance(tmpLocaleID, null);
    }

    private static String stripLeadingUnd(String localeID) {
        int length = localeID.length();
        if (length < 3) {
            return localeID;
        }
        if (!localeID.regionMatches(true, 0, UNDEFINED_LANGUAGE, 0, 3)) {
            return localeID;
        }
        if (length == 3) {
            return EMPTY_STRING;
        }
        char separator = localeID.charAt(3);
        if (separator == '-' || separator == '_') {
            return localeID.substring(3);
        }
        return localeID;
    }

    public String toString() {
        return this.localeID;
    }

    public Iterator<String> getKeywords() {
        return getKeywords(this.localeID);
    }

    public static Iterator<String> getKeywords(String localeID) {
        return new LocaleIDParser(localeID).getKeywords();
    }

    public String getKeywordValue(String keywordName) {
        return getKeywordValue(this.localeID, keywordName);
    }

    public static String getKeywordValue(String localeID, String keywordName) {
        return new LocaleIDParser(localeID).getKeywordValue(keywordName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class AliasReplacer {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private String extensions;
        private String language;
        private String region;
        private String script;
        private List<String> variants;
        private static boolean aliasDataIsLoaded = false;
        private static Map<String, String> languageAliasMap = null;
        private static Map<String, String> scriptAliasMap = null;
        private static Map<String, List<String>> territoryAliasMap = null;
        private static Map<String, String> variantAliasMap = null;
        private static Map<String, String> subdivisionAliasMap = null;

        public AliasReplacer(String language, String script, String region, String variants, String extensions) {
            this.language = language;
            this.script = script;
            this.region = region;
            if (!variants.isEmpty()) {
                this.variants = new ArrayList(Arrays.asList(variants.split(BaseLocale.SEP)));
            }
            this.extensions = extensions;
        }

        public String replace() {
            String replacement;
            boolean changed = false;
            loadAliasData();
            int count = 0;
            while (true) {
                int count2 = count + 1;
                String str = ULocale.EMPTY_STRING;
                if (count > 10) {
                    StringBuilder append = new StringBuilder().append("Have problem to resolve locale alias of ");
                    String str2 = this.language;
                    String str3 = this.script;
                    String str4 = this.region;
                    if (this.variants != null) {
                        str = Utility.joinStrings(BaseLocale.SEP, this.variants);
                    }
                    throw new IllegalArgumentException(append.append(ULocale.lscvToID(str2, str3, str4, str)).append(this.extensions).toString());
                }
                if (replaceLanguage(true, true, true) || replaceLanguage(true, true, false) || replaceLanguage(true, false, true) || replaceLanguage(true, false, false) || replaceLanguage(false, false, true) || replaceRegion() || replaceScript() || replaceVariant()) {
                    changed = true;
                    count = count2;
                } else {
                    if (this.extensions == null && !changed) {
                        return null;
                    }
                    String str5 = this.language;
                    String str6 = this.script;
                    String str7 = this.region;
                    if (this.variants != null) {
                        str = Utility.joinStrings(BaseLocale.SEP, this.variants);
                    }
                    String result = ULocale.lscvToID(str5, str6, str7, str);
                    if (this.extensions != null) {
                        boolean keywordChanged = false;
                        ULocale temp = new ULocale(result + this.extensions);
                        Iterator<String> keywords = temp.getKeywords();
                        while (keywords != null && keywords.hasNext()) {
                            String key = keywords.next();
                            if (key.equals("rg") || key.equals("sd") || key.equals("t")) {
                                String value = temp.getKeywordValue(key);
                                if (key.equals("t")) {
                                    replacement = replaceTransformedExtensions(value);
                                } else {
                                    replacement = replaceSubdivision(value);
                                }
                                if (replacement != null) {
                                    temp = temp.setKeywordValue(key, replacement);
                                    keywordChanged = true;
                                }
                            }
                        }
                        if (keywordChanged) {
                            this.extensions = temp.getName().substring(temp.getBaseName().length());
                            changed = true;
                        }
                        result = result + this.extensions;
                    }
                    if (changed) {
                        return result;
                    }
                    return null;
                }
            }
        }

        private static synchronized void loadAliasData() {
            synchronized (AliasReplacer.class) {
                if (aliasDataIsLoaded) {
                    return;
                }
                languageAliasMap = new HashMap();
                scriptAliasMap = new HashMap();
                territoryAliasMap = new HashMap();
                variantAliasMap = new HashMap();
                subdivisionAliasMap = new HashMap();
                UResourceBundle metadata = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "metadata", ICUResourceBundle.ICU_DATA_CLASS_LOADER);
                UResourceBundle metadataAlias = metadata.get("alias");
                UResourceBundle languageAlias = metadataAlias.get("language");
                UResourceBundle scriptAlias = metadataAlias.get("script");
                UResourceBundle territoryAlias = metadataAlias.get("territory");
                UResourceBundle variantAlias = metadataAlias.get("variant");
                UResourceBundle subdivisionAlias = metadataAlias.get("subdivision");
                for (int i = 0; i < languageAlias.getSize(); i++) {
                    UResourceBundle res = languageAlias.get(i);
                    String aliasFrom = res.getKey();
                    String aliasTo = res.get("replacement").getString();
                    Locale testLocale = new Locale(aliasFrom);
                    if (!testLocale.getScript().isEmpty() || (aliasFrom.startsWith(ULocale.UNDEFINED_LANGUAGE) && !testLocale.getCountry().isEmpty())) {
                        throw new IllegalArgumentException("key [" + aliasFrom + "] in alias:language contains unsupported fields combination.");
                    }
                    languageAliasMap.put(aliasFrom, aliasTo);
                }
                for (int i2 = 0; i2 < scriptAlias.getSize(); i2++) {
                    UResourceBundle res2 = scriptAlias.get(i2);
                    String aliasFrom2 = res2.getKey();
                    String aliasTo2 = res2.get("replacement").getString();
                    if (aliasFrom2.length() != 4) {
                        throw new IllegalArgumentException("Incorrect key [" + aliasFrom2 + "] in alias:script.");
                    }
                    scriptAliasMap.put(aliasFrom2, aliasTo2);
                }
                for (int i3 = 0; i3 < territoryAlias.getSize(); i3++) {
                    UResourceBundle res3 = territoryAlias.get(i3);
                    String aliasFrom3 = res3.getKey();
                    String aliasTo3 = res3.get("replacement").getString();
                    if (aliasFrom3.length() < 2 || aliasFrom3.length() > 3) {
                        throw new IllegalArgumentException("Incorrect key [" + aliasFrom3 + "] in alias:territory.");
                    }
                    territoryAliasMap.put(aliasFrom3, new ArrayList(Arrays.asList(aliasTo3.split(Padder.FALLBACK_PADDING_STRING))));
                }
                for (int i4 = 0; i4 < variantAlias.getSize(); i4++) {
                    UResourceBundle res4 = variantAlias.get(i4);
                    String aliasFrom4 = res4.getKey();
                    String aliasTo4 = res4.get("replacement").getString();
                    if (aliasFrom4.length() < 4 || aliasFrom4.length() > 8 || (aliasFrom4.length() == 4 && (aliasFrom4.charAt(0) < '0' || aliasFrom4.charAt(0) > '9'))) {
                        throw new IllegalArgumentException("Incorrect key [" + aliasFrom4 + "] in alias:variant.");
                    }
                    if (aliasTo4.length() < 4 || aliasTo4.length() > 8 || (aliasTo4.length() == 4 && (aliasTo4.charAt(0) < '0' || aliasTo4.charAt(0) > '9'))) {
                        throw new IllegalArgumentException("Incorrect variant [" + aliasTo4 + "] for the key [" + aliasFrom4 + "] in alias:variant.");
                    }
                    variantAliasMap.put(aliasFrom4, aliasTo4);
                }
                for (int i5 = 0; i5 < subdivisionAlias.getSize(); i5++) {
                    UResourceBundle res5 = subdivisionAlias.get(i5);
                    String aliasFrom5 = res5.getKey();
                    String aliasTo5 = res5.get("replacement").getString().split(Padder.FALLBACK_PADDING_STRING)[0];
                    if (aliasFrom5.length() < 3 || aliasFrom5.length() > 8) {
                        throw new IllegalArgumentException("Incorrect key [" + aliasFrom5 + "] in alias:territory.");
                    }
                    if (aliasTo5.length() == 2) {
                        aliasTo5 = aliasTo5 + DateFormat.SPECIFIC_TZ;
                    } else if (aliasTo5.length() < 2 || aliasTo5.length() > 8) {
                        throw new IllegalArgumentException("Incorrect value [" + aliasTo5 + "] in alias:territory.");
                    }
                    subdivisionAliasMap.put(aliasFrom5, aliasTo5);
                }
                aliasDataIsLoaded = true;
            }
        }

        private static String generateKey(String language, String region, String variant) {
            StringBuilder buf = new StringBuilder();
            buf.append(language);
            if (region != null && !region.isEmpty()) {
                buf.append(ULocale.UNDERSCORE);
                buf.append(region);
            }
            if (variant != null && !variant.isEmpty()) {
                buf.append(ULocale.UNDERSCORE);
                buf.append(variant);
            }
            return buf.toString();
        }

        private static String deleteOrReplace(String input, String type, String replacement) {
            if (replacement != null && !replacement.isEmpty()) {
                if (input == null || input.isEmpty()) {
                    return replacement;
                }
            } else if (type != null && !type.isEmpty()) {
                return null;
            }
            return input;
        }

        private boolean replaceLanguage(boolean checkLanguage, boolean checkRegion, boolean checkVariants) {
            int variantSize;
            String searchLanguage;
            int variantSize2;
            String str;
            String searchLanguage2;
            String replacedLanguage;
            String[] replacementFields;
            char c = 0;
            if ((checkRegion && (this.region == null || this.region.isEmpty())) || (checkVariants && this.variants == null)) {
                return false;
            }
            if (checkVariants) {
                variantSize = this.variants.size();
            } else {
                variantSize = 1;
            }
            String str2 = ULocale.UNDEFINED_LANGUAGE;
            if (checkLanguage) {
                searchLanguage = this.language;
            } else {
                searchLanguage = ULocale.UNDEFINED_LANGUAGE;
            }
            String searchRegion = checkRegion ? this.region : null;
            String searchVariant = null;
            int variantIndex = 0;
            while (variantIndex < variantSize) {
                if (checkVariants) {
                    String searchVariant2 = this.variants.get(variantIndex);
                    searchVariant = searchVariant2;
                }
                if (searchVariant != null && searchVariant.length() < 4) {
                    searchVariant = null;
                }
                String typeKey = generateKey(searchLanguage, searchRegion, searchVariant);
                String replacement = languageAliasMap.get(typeKey);
                if (replacement == null) {
                    variantSize2 = variantSize;
                    str = str2;
                    searchLanguage2 = searchLanguage;
                } else {
                    String replacedScript = null;
                    String replacedRegion = null;
                    String replacedVariant = null;
                    String replacedExtensions = null;
                    if (replacement.indexOf(95) < 0) {
                        replacedLanguage = replacement.equals(str2) ? this.language : replacement;
                        variantSize2 = variantSize;
                        str = str2;
                        searchLanguage2 = searchLanguage;
                    } else {
                        String[] replacementFields2 = replacement.split(BaseLocale.SEP);
                        String replacedLanguage2 = replacementFields2[c];
                        if (replacedLanguage2.equals(str2)) {
                            replacedLanguage2 = this.language;
                        }
                        int length = replacementFields2[c].length() + 1;
                        int index = 1;
                        int consumed = length;
                        while (true) {
                            if (replacementFields2.length <= index) {
                                variantSize2 = variantSize;
                                str = str2;
                                searchLanguage2 = searchLanguage;
                                replacedLanguage = replacedLanguage2;
                                break;
                            }
                            String field = replacementFields2[index];
                            variantSize2 = variantSize;
                            int len = field.length();
                            str = str2;
                            if (1 == len) {
                                replacedExtensions = replacement.substring(consumed);
                                searchLanguage2 = searchLanguage;
                                replacedLanguage = replacedLanguage2;
                                break;
                            }
                            int consumed2 = consumed;
                            String searchLanguage3 = searchLanguage;
                            if (len >= 2 && len <= 3) {
                                replacedRegion = field;
                                replacementFields = replacementFields2;
                            } else if (len >= 5 && len <= 8) {
                                replacedVariant = field;
                                replacementFields = replacementFields2;
                            } else if (len != 4) {
                                replacementFields = replacementFields2;
                            } else {
                                replacementFields = replacementFields2;
                                if (field.charAt(0) >= '0' && field.charAt(0) <= '9') {
                                    replacedVariant = field;
                                } else {
                                    replacedScript = field;
                                }
                            }
                            index++;
                            int consumed3 = consumed2 + len + 1;
                            searchLanguage = searchLanguage3;
                            variantSize = variantSize2;
                            str2 = str;
                            replacementFields2 = replacementFields;
                            consumed = consumed3;
                        }
                    }
                    String replacedScript2 = deleteOrReplace(this.script, null, replacedScript);
                    String replacedRegion2 = deleteOrReplace(this.region, searchRegion, replacedRegion);
                    String replacedVariant2 = deleteOrReplace(searchVariant, searchVariant, replacedVariant);
                    if (!this.language.equals(replacedLanguage) || !this.script.equals(replacedScript2) || !this.region.equals(replacedRegion2) || !Objects.equals(searchVariant, replacedVariant2) || replacedExtensions != null) {
                        this.language = replacedLanguage;
                        this.script = replacedScript2;
                        this.region = replacedRegion2;
                        if (searchVariant != null && !searchVariant.isEmpty()) {
                            if (replacedVariant2 != null && !replacedVariant2.isEmpty()) {
                                this.variants.set(variantIndex, replacedVariant2);
                            } else {
                                this.variants.remove(variantIndex);
                                if (this.variants.isEmpty()) {
                                    this.variants = null;
                                }
                            }
                        }
                        if (replacedExtensions != null) {
                            replacedExtensions.isEmpty();
                            return true;
                        }
                        return true;
                    }
                }
                variantIndex++;
                searchLanguage = searchLanguage2;
                variantSize = variantSize2;
                str2 = str;
                c = 0;
            }
            return false;
        }

        private boolean replaceRegion() {
            List<String> replacement;
            String replacedRegion;
            if (this.region == null || this.region.isEmpty() || (replacement = territoryAliasMap.get(this.region)) == null) {
                return false;
            }
            if (replacement.size() > 1) {
                String regionOfLanguageAndScript = ULocale.addLikelySubtags(new ULocale(this.language, this.script, (String) null)).getCountry();
                replacedRegion = replacement.contains(regionOfLanguageAndScript) ? regionOfLanguageAndScript : replacement.get(0);
            } else {
                String replacedRegion2 = replacement.get(0);
                replacedRegion = replacedRegion2;
            }
            this.region = replacedRegion;
            return true;
        }

        private boolean replaceScript() {
            String replacement;
            if (this.script == null || this.script.isEmpty() || (replacement = scriptAliasMap.get(this.script)) == null) {
                return false;
            }
            this.script = replacement;
            return true;
        }

        private boolean replaceVariant() {
            if (this.variants == null) {
                return false;
            }
            for (int i = 0; i < this.variants.size(); i++) {
                String variant = this.variants.get(i);
                String replacement = variantAliasMap.get(variant);
                if (replacement != null && !variant.equals(replacement)) {
                    this.variants.set(i, replacement);
                    if (variant.equals("heploc")) {
                        this.variants.remove("hepburn");
                        if (this.variants.isEmpty()) {
                            this.variants = null;
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
            }
            return false;
        }

        private String replaceSubdivision(String subdivision) {
            return subdivisionAliasMap.get(subdivision);
        }

        private String replaceTransformedExtensions(String extensions) {
            String tlang;
            StringBuilder builder = new StringBuilder();
            List<String> subtags = new ArrayList<>(Arrays.asList(extensions.split(LanguageTag.SEP)));
            List<String> tfields = new ArrayList<>();
            int processedLength = 0;
            int tlangLength = 0;
            String tkey = ULocale.EMPTY_STRING;
            for (String subtag : subtags) {
                if (LanguageTag.isTKey(subtag)) {
                    if (tlangLength == 0) {
                        tlangLength = processedLength - 1;
                    }
                    if (builder.length() > 0) {
                        tfields.add(builder.toString());
                        builder.setLength(0);
                    }
                    tkey = subtag;
                    builder.append(subtag);
                } else if (tlangLength != 0) {
                    builder.append(LanguageTag.SEP).append(ULocale.toUnicodeLocaleType(tkey, subtag));
                }
                processedLength += subtag.length() + 1;
            }
            if (builder.length() > 0) {
                tfields.add(builder.toString());
                builder.setLength(0);
            }
            if (tlangLength > 0) {
                tlang = extensions.substring(0, tlangLength);
            } else {
                tlang = tfields.size() == 0 ? extensions : ULocale.EMPTY_STRING;
            }
            if (tlang.length() > 0) {
                String canonicalized = ULocale.createCanonical(ULocale.forLanguageTag(extensions)).toLanguageTag();
                builder.append(AsciiUtil.toLowerString(canonicalized));
            }
            if (tfields.size() > 0) {
                if (builder.length() > 0) {
                    builder.append(LanguageTag.SEP);
                }
                Collections.sort(tfields);
                builder.append(Utility.joinStrings(LanguageTag.SEP, tfields));
            }
            return builder.toString();
        }
    }

    public static String canonicalize(String localeID) {
        LocaleIDParser parser = new LocaleIDParser(localeID, true);
        String baseName = parser.getBaseName();
        boolean foundVariant = false;
        if (localeID.equals(EMPTY_STRING)) {
            return EMPTY_STRING;
        }
        int i = 0;
        while (true) {
            if (i >= CANONICALIZE_MAP.length) {
                break;
            }
            String[] vals = CANONICALIZE_MAP[i];
            if (!vals[0].equals(baseName)) {
                i++;
            } else {
                foundVariant = true;
                parser.setBaseName(vals[1]);
                break;
            }
        }
        if (!foundVariant && parser.getLanguage().equals("nb") && parser.getVariant().equals("NY")) {
            parser.setBaseName(lscvToID("nn", parser.getScript(), parser.getCountry(), null));
        }
        String name = parser.getName();
        if (!isKnownCanonicalizedLocale(name)) {
            AliasReplacer replacer = new AliasReplacer(parser.getLanguage(), parser.getScript(), parser.getCountry(), AsciiUtil.toLowerString(parser.getVariant()), parser.getName().substring(parser.getBaseName().length()));
            String replaced = replacer.replace();
            if (replaced != null) {
                parser = new LocaleIDParser(replaced);
            }
        }
        return parser.getName();
    }

    private static synchronized boolean isKnownCanonicalizedLocale(String name) {
        synchronized (ULocale.class) {
            if (!name.equals("c") && !name.equals("en") && !name.equals("en_US")) {
                if (gKnownCanonicalizedCases == null) {
                    List<String> items = Arrays.asList("af", "af_ZA", "am", "am_ET", "ar", "ar_001", "as", "as_IN", "az", "az_AZ", "be", "be_BY", "bg", "bg_BG", "bn", "bn_IN", "bs", "bs_BA", "ca", "ca_ES", "cs", "cs_CZ", "cy", "cy_GB", "da", "da_DK", "de", "de_DE", "el", "el_GR", "en", "en_GB", "en_US", "es", "es_419", "es_ES", "et", "et_EE", "eu", "eu_ES", "fa", "fa_IR", "fi", "fi_FI", "fil", "fil_PH", "fr", "fr_FR", "ga", "ga_IE", "gl", "gl_ES", "gu", "gu_IN", "he", "he_IL", "hi", "hi_IN", "hr", "hr_HR", "hu", "hu_HU", "hy", "hy_AM", "id", "id_ID", "is", "is_IS", "it", "it_IT", "ja", "ja_JP", DateFormat.HOUR_GENERIC_TZ, "jv_ID", "ka", "ka_GE", "kk", "kk_KZ", "km", "km_KH", "kn", "kn_IN", "ko", "ko_KR", "ky", "ky_KG", "lo", "lo_LA", "lt", "lt_LT", "lv", "lv_LV", "mk", "mk_MK", "ml", "ml_IN", "mn", "mn_MN", "mr", "mr_IN", DateFormat.MINUTE_SECOND, "ms_MY", "my", "my_MM", "nb", "nb_NO", "ne", "ne_NP", "nl", "nl_NL", "no", "or", "or_IN", "pa", "pa_IN", "pl", "pl_PL", "ps", "ps_AF", "pt", "pt_BR", "pt_PT", "ro", "ro_RO", "ru", "ru_RU", "sd", "sd_IN", "si", "si_LK", "sk", "sk_SK", "sl", "sl_SI", "so", "so_SO", "sq", "sq_AL", "sr", "sr_Cyrl_RS", "sr_Latn", "sr_RS", "sv", "sv_SE", "sw", "sw_TZ", "ta", "ta_IN", "te", "te_IN", "th", "th_TH", "tk", "tk_TM", "tr", "tr_TR", "uk", "uk_UA", "ur", "ur_PK", "uz", "uz_UZ", "vi", "vi_VN", "yue", "yue_Hant", "yue_Hant_HK", "yue_HK", "zh", "zh_CN", "zh_Hans", "zh_Hans_CN", "zh_Hant", "zh_Hant_TW", "zh_TW", "zu", "zu_ZA");
                    gKnownCanonicalizedCases = new HashSet(items);
                }
                return gKnownCanonicalizedCases.contains(name);
            }
            return true;
        }
    }

    public ULocale setKeywordValue(String keyword, String value) {
        return new ULocale(setKeywordValue(this.localeID, keyword, value), (Locale) null);
    }

    public static String setKeywordValue(String localeID, String keyword, String value) {
        LocaleIDParser parser = new LocaleIDParser(localeID);
        parser.setKeywordValue(keyword, value);
        return parser.getName();
    }

    public String getISO3Language() {
        return getISO3Language(this.localeID);
    }

    public static String getISO3Language(String localeID) {
        return LocaleIDs.getISO3Language(getLanguage(localeID));
    }

    public String getISO3Country() {
        return getISO3Country(this.localeID);
    }

    public static String getISO3Country(String localeID) {
        return LocaleIDs.getISO3Country(getCountry(localeID));
    }

    public boolean isRightToLeft() {
        int langIndex;
        String script = getScript();
        if (script.length() == 0) {
            String lang = getLanguage();
            if (!lang.isEmpty() && (langIndex = LANG_DIR_STRING.indexOf(lang)) >= 0) {
                switch (LANG_DIR_STRING.charAt(lang.length() + langIndex)) {
                    case '+':
                        return true;
                    case '-':
                        return false;
                }
            }
            ULocale likely = addLikelySubtags(this);
            script = likely.getScript();
            if (script.length() == 0) {
                return false;
            }
        }
        int scriptCode = UScript.getCodeFromName(script);
        return UScript.isRightToLeft(scriptCode);
    }

    public String getDisplayLanguage() {
        return getDisplayLanguageInternal(this, getDefault(Category.DISPLAY), false);
    }

    public String getDisplayLanguage(ULocale displayLocale) {
        return getDisplayLanguageInternal(this, displayLocale, false);
    }

    public static String getDisplayLanguage(String localeID, String displayLocaleID) {
        return getDisplayLanguageInternal(new ULocale(localeID), new ULocale(displayLocaleID), false);
    }

    public static String getDisplayLanguage(String localeID, ULocale displayLocale) {
        return getDisplayLanguageInternal(new ULocale(localeID), displayLocale, false);
    }

    public String getDisplayLanguageWithDialect() {
        return getDisplayLanguageInternal(this, getDefault(Category.DISPLAY), true);
    }

    public String getDisplayLanguageWithDialect(ULocale displayLocale) {
        return getDisplayLanguageInternal(this, displayLocale, true);
    }

    public static String getDisplayLanguageWithDialect(String localeID, String displayLocaleID) {
        return getDisplayLanguageInternal(new ULocale(localeID), new ULocale(displayLocaleID), true);
    }

    public static String getDisplayLanguageWithDialect(String localeID, ULocale displayLocale) {
        return getDisplayLanguageInternal(new ULocale(localeID), displayLocale, true);
    }

    private static String getDisplayLanguageInternal(ULocale locale, ULocale displayLocale, boolean useDialect) {
        String lang = useDialect ? locale.getBaseName() : locale.getLanguage();
        return LocaleDisplayNames.getInstance(displayLocale).languageDisplayName(lang);
    }

    public String getDisplayScript() {
        return getDisplayScriptInternal(this, getDefault(Category.DISPLAY));
    }

    @Deprecated
    public String getDisplayScriptInContext() {
        return getDisplayScriptInContextInternal(this, getDefault(Category.DISPLAY));
    }

    public String getDisplayScript(ULocale displayLocale) {
        return getDisplayScriptInternal(this, displayLocale);
    }

    @Deprecated
    public String getDisplayScriptInContext(ULocale displayLocale) {
        return getDisplayScriptInContextInternal(this, displayLocale);
    }

    public static String getDisplayScript(String localeID, String displayLocaleID) {
        return getDisplayScriptInternal(new ULocale(localeID), new ULocale(displayLocaleID));
    }

    @Deprecated
    public static String getDisplayScriptInContext(String localeID, String displayLocaleID) {
        return getDisplayScriptInContextInternal(new ULocale(localeID), new ULocale(displayLocaleID));
    }

    public static String getDisplayScript(String localeID, ULocale displayLocale) {
        return getDisplayScriptInternal(new ULocale(localeID), displayLocale);
    }

    @Deprecated
    public static String getDisplayScriptInContext(String localeID, ULocale displayLocale) {
        return getDisplayScriptInContextInternal(new ULocale(localeID), displayLocale);
    }

    private static String getDisplayScriptInternal(ULocale locale, ULocale displayLocale) {
        return LocaleDisplayNames.getInstance(displayLocale).scriptDisplayName(locale.getScript());
    }

    private static String getDisplayScriptInContextInternal(ULocale locale, ULocale displayLocale) {
        return LocaleDisplayNames.getInstance(displayLocale).scriptDisplayNameInContext(locale.getScript());
    }

    public String getDisplayCountry() {
        return getDisplayCountryInternal(this, getDefault(Category.DISPLAY));
    }

    public String getDisplayCountry(ULocale displayLocale) {
        return getDisplayCountryInternal(this, displayLocale);
    }

    public static String getDisplayCountry(String localeID, String displayLocaleID) {
        return getDisplayCountryInternal(new ULocale(localeID), new ULocale(displayLocaleID));
    }

    public static String getDisplayCountry(String localeID, ULocale displayLocale) {
        return getDisplayCountryInternal(new ULocale(localeID), displayLocale);
    }

    private static String getDisplayCountryInternal(ULocale locale, ULocale displayLocale) {
        return LocaleDisplayNames.getInstance(displayLocale).regionDisplayName(locale.getCountry());
    }

    public String getDisplayVariant() {
        return getDisplayVariantInternal(this, getDefault(Category.DISPLAY));
    }

    public String getDisplayVariant(ULocale displayLocale) {
        return getDisplayVariantInternal(this, displayLocale);
    }

    public static String getDisplayVariant(String localeID, String displayLocaleID) {
        return getDisplayVariantInternal(new ULocale(localeID), new ULocale(displayLocaleID));
    }

    public static String getDisplayVariant(String localeID, ULocale displayLocale) {
        return getDisplayVariantInternal(new ULocale(localeID), displayLocale);
    }

    private static String getDisplayVariantInternal(ULocale locale, ULocale displayLocale) {
        return LocaleDisplayNames.getInstance(displayLocale).variantDisplayName(locale.getVariant());
    }

    public static String getDisplayKeyword(String keyword) {
        return getDisplayKeywordInternal(keyword, getDefault(Category.DISPLAY));
    }

    public static String getDisplayKeyword(String keyword, String displayLocaleID) {
        return getDisplayKeywordInternal(keyword, new ULocale(displayLocaleID));
    }

    public static String getDisplayKeyword(String keyword, ULocale displayLocale) {
        return getDisplayKeywordInternal(keyword, displayLocale);
    }

    private static String getDisplayKeywordInternal(String keyword, ULocale displayLocale) {
        return LocaleDisplayNames.getInstance(displayLocale).keyDisplayName(keyword);
    }

    public String getDisplayKeywordValue(String keyword) {
        return getDisplayKeywordValueInternal(this, keyword, getDefault(Category.DISPLAY));
    }

    public String getDisplayKeywordValue(String keyword, ULocale displayLocale) {
        return getDisplayKeywordValueInternal(this, keyword, displayLocale);
    }

    public static String getDisplayKeywordValue(String localeID, String keyword, String displayLocaleID) {
        return getDisplayKeywordValueInternal(new ULocale(localeID), keyword, new ULocale(displayLocaleID));
    }

    public static String getDisplayKeywordValue(String localeID, String keyword, ULocale displayLocale) {
        return getDisplayKeywordValueInternal(new ULocale(localeID), keyword, displayLocale);
    }

    private static String getDisplayKeywordValueInternal(ULocale locale, String keyword, ULocale displayLocale) {
        String keyword2 = AsciiUtil.toLowerString(keyword.trim());
        String value = locale.getKeywordValue(keyword2);
        return LocaleDisplayNames.getInstance(displayLocale).keyValueDisplayName(keyword2, value);
    }

    public String getDisplayName() {
        return getDisplayNameInternal(this, getDefault(Category.DISPLAY));
    }

    public String getDisplayName(ULocale displayLocale) {
        return getDisplayNameInternal(this, displayLocale);
    }

    public static String getDisplayName(String localeID, String displayLocaleID) {
        return getDisplayNameInternal(new ULocale(localeID), new ULocale(displayLocaleID));
    }

    public static String getDisplayName(String localeID, ULocale displayLocale) {
        return getDisplayNameInternal(new ULocale(localeID), displayLocale);
    }

    private static String getDisplayNameInternal(ULocale locale, ULocale displayLocale) {
        return LocaleDisplayNames.getInstance(displayLocale).localeDisplayName(locale);
    }

    public String getDisplayNameWithDialect() {
        return getDisplayNameWithDialectInternal(this, getDefault(Category.DISPLAY));
    }

    public String getDisplayNameWithDialect(ULocale displayLocale) {
        return getDisplayNameWithDialectInternal(this, displayLocale);
    }

    public static String getDisplayNameWithDialect(String localeID, String displayLocaleID) {
        return getDisplayNameWithDialectInternal(new ULocale(localeID), new ULocale(displayLocaleID));
    }

    public static String getDisplayNameWithDialect(String localeID, ULocale displayLocale) {
        return getDisplayNameWithDialectInternal(new ULocale(localeID), displayLocale);
    }

    private static String getDisplayNameWithDialectInternal(ULocale locale, ULocale displayLocale) {
        return LocaleDisplayNames.getInstance(displayLocale, LocaleDisplayNames.DialectHandling.DIALECT_NAMES).localeDisplayName(locale);
    }

    public String getCharacterOrientation() {
        return ICUResourceTableAccess.getTableString(ICUData.ICU_BASE_NAME, this, "layout", "characters", "characters");
    }

    public String getLineOrientation() {
        return ICUResourceTableAccess.getTableString(ICUData.ICU_BASE_NAME, this, "layout", "lines", "lines");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Type {
        private Type() {
        }
    }

    public static ULocale acceptLanguage(String acceptLanguageList, ULocale[] availableLocales, boolean[] fallback) {
        if (fallback != null) {
            fallback[0] = true;
        }
        try {
            LocalePriorityList desired = LocalePriorityList.add(acceptLanguageList).build();
            LocaleMatcher.Builder builder = LocaleMatcher.builder();
            for (ULocale locale : availableLocales) {
                builder.addSupportedULocale(locale);
            }
            LocaleMatcher matcher = builder.build();
            LocaleMatcher.Result result = matcher.getBestMatchResult(desired);
            if (result.getDesiredIndex() < 0) {
                return null;
            }
            if (fallback != null && result.getDesiredULocale().equals(result.getSupportedULocale())) {
                fallback[0] = false;
            }
            return result.getSupportedULocale();
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public static ULocale acceptLanguage(ULocale[] acceptLanguageList, ULocale[] availableLocales, boolean[] fallback) {
        LocaleMatcher.Result result;
        if (fallback != null) {
            fallback[0] = true;
        }
        LocaleMatcher.Builder builder = LocaleMatcher.builder();
        for (ULocale locale : availableLocales) {
            builder.addSupportedULocale(locale);
        }
        LocaleMatcher matcher = builder.build();
        if (acceptLanguageList.length == 1) {
            result = matcher.getBestMatchResult(acceptLanguageList[0]);
        } else {
            result = matcher.getBestMatchResult(Arrays.asList(acceptLanguageList));
        }
        if (result.getDesiredIndex() >= 0) {
            if (fallback != null && result.getDesiredULocale().equals(result.getSupportedULocale())) {
                fallback[0] = false;
            }
            return result.getSupportedULocale();
        }
        return null;
    }

    public static ULocale acceptLanguage(String acceptLanguageList, boolean[] fallback) {
        return acceptLanguage(acceptLanguageList, getAvailableLocales(), fallback);
    }

    public static ULocale acceptLanguage(ULocale[] acceptLanguageList, boolean[] fallback) {
        return acceptLanguage(acceptLanguageList, getAvailableLocales(), fallback);
    }

    public static ULocale addLikelySubtags(ULocale loc) {
        String[] tags = new String[3];
        String trailing = null;
        int trailingIndex = parseTagString(loc.localeID, tags);
        if (trailingIndex < loc.localeID.length()) {
            trailing = loc.localeID.substring(trailingIndex);
        }
        LSR max = LikelySubtags.INSTANCE.makeMaximizedLsrFrom(new ULocale(loc.getLanguage(), loc.getScript(), loc.getCountry()), true);
        String newLocaleID = createTagString(max.language, max.script, max.region, trailing);
        return newLocaleID == null ? loc : new ULocale(newLocaleID);
    }

    public static ULocale minimizeSubtags(ULocale loc) {
        return minimizeSubtags(loc, Minimize.FAVOR_REGION);
    }

    @Deprecated
    public static ULocale minimizeSubtags(ULocale loc, Minimize fieldToFavor) {
        String[] tags = new String[3];
        String trailing = null;
        int trailingIndex = parseTagString(loc.localeID, tags);
        if (trailingIndex < loc.localeID.length()) {
            trailing = loc.localeID.substring(trailingIndex);
        }
        LSR lsr = LikelySubtags.INSTANCE.minimizeSubtags(loc.getLanguage(), loc.getScript(), loc.getCountry(), fieldToFavor);
        String newLocaleID = createTagString(lsr.language, lsr.script, lsr.region, trailing);
        return newLocaleID == null ? loc : new ULocale(newLocaleID);
    }

    private static boolean isEmptyString(String string) {
        return string == null || string.length() == 0;
    }

    private static void appendTag(String tag, StringBuilder buffer) {
        if (buffer.length() != 0) {
            buffer.append(UNDERSCORE);
        }
        buffer.append(tag);
    }

    private static String createTagString(String lang, String script, String region, String trailing) {
        StringBuilder tag = new StringBuilder();
        if (!isEmptyString(lang)) {
            appendTag(lang, tag);
        } else {
            appendTag(UNDEFINED_LANGUAGE, tag);
        }
        if (!isEmptyString(script)) {
            appendTag(script, tag);
        }
        if (!isEmptyString(region)) {
            appendTag(region, tag);
        }
        if (trailing != null && trailing.length() > 1) {
            int separators = 0;
            if (trailing.charAt(0) == '_') {
                if (trailing.charAt(1) == '_') {
                    separators = 2;
                }
            } else {
                separators = 1;
            }
            if (!isEmptyString(region)) {
                if (separators == 2) {
                    tag.append(trailing.substring(1));
                } else {
                    tag.append(trailing);
                }
            } else {
                if (separators == 1) {
                    tag.append(UNDERSCORE);
                }
                tag.append(trailing);
            }
        }
        return tag.toString();
    }

    private static int parseTagString(String localeID, String[] tags) {
        LocaleIDParser parser = new LocaleIDParser(localeID);
        String lang = parser.getLanguage();
        String script = parser.getScript();
        String region = parser.getCountry();
        if (isEmptyString(lang)) {
            tags[0] = UNDEFINED_LANGUAGE;
        } else {
            tags[0] = lang;
        }
        if (script.equals(UNDEFINED_SCRIPT)) {
            tags[1] = EMPTY_STRING;
        } else {
            tags[1] = script;
        }
        if (region.equals(UNDEFINED_REGION)) {
            tags[2] = EMPTY_STRING;
        } else {
            tags[2] = region;
        }
        String variant = parser.getVariant();
        if (!isEmptyString(variant)) {
            int index = localeID.indexOf(variant);
            return index > 0 ? index - 1 : index;
        }
        int index2 = localeID.indexOf(64);
        return index2 == -1 ? localeID.length() : index2;
    }

    public String getExtension(char key) {
        if (!LocaleExtensions.isValidKey(key)) {
            throw new IllegalArgumentException("Invalid extension key: " + key);
        }
        return extensions().getExtensionValue(Character.valueOf(key));
    }

    public Set<Character> getExtensionKeys() {
        return extensions().getKeys();
    }

    public Set<String> getUnicodeLocaleAttributes() {
        return extensions().getUnicodeLocaleAttributes();
    }

    public String getUnicodeLocaleType(String key) {
        if (!LocaleExtensions.isValidUnicodeLocaleKey(key)) {
            throw new IllegalArgumentException("Invalid Unicode locale key: " + key);
        }
        return extensions().getUnicodeLocaleType(key);
    }

    public Set<String> getUnicodeLocaleKeys() {
        return extensions().getUnicodeLocaleKeys();
    }

    public String toLanguageTag() {
        BaseLocale base = base();
        LocaleExtensions exts = extensions();
        if (base.getVariant().equalsIgnoreCase("POSIX")) {
            base = BaseLocale.getInstance(base.getLanguage(), base.getScript(), base.getRegion(), EMPTY_STRING);
            if (exts.getUnicodeLocaleType("va") == null) {
                InternalLocaleBuilder ilocbld = new InternalLocaleBuilder();
                try {
                    ilocbld.setLocale(BaseLocale.ROOT, exts);
                    ilocbld.setUnicodeLocaleKeyword("va", "posix");
                    exts = ilocbld.getLocaleExtensions();
                } catch (LocaleSyntaxException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        LanguageTag tag = LanguageTag.parseLocale(base, exts);
        StringBuilder buf = new StringBuilder();
        String subtag = tag.getLanguage();
        if (subtag.length() > 0) {
            buf.append(LanguageTag.canonicalizeLanguage(subtag));
        }
        String subtag2 = tag.getScript();
        if (subtag2.length() > 0) {
            buf.append(LanguageTag.SEP);
            buf.append(LanguageTag.canonicalizeScript(subtag2));
        }
        String subtag3 = tag.getRegion();
        if (subtag3.length() > 0) {
            buf.append(LanguageTag.SEP);
            buf.append(LanguageTag.canonicalizeRegion(subtag3));
        }
        List<String> subtags = tag.getVariants();
        ArrayList<String> variants = new ArrayList<>(subtags);
        Collections.sort(variants);
        Iterator<String> it = variants.iterator();
        while (it.hasNext()) {
            String s = it.next();
            buf.append(LanguageTag.SEP);
            buf.append(LanguageTag.canonicalizeVariant(s));
        }
        List<String> subtags2 = tag.getExtensions();
        for (String s2 : subtags2) {
            buf.append(LanguageTag.SEP);
            buf.append(LanguageTag.canonicalizeExtension(s2));
        }
        String subtag4 = tag.getPrivateuse();
        if (subtag4.length() > 0) {
            if (buf.length() == 0) {
                buf.append(UNDEFINED_LANGUAGE);
            }
            buf.append(LanguageTag.SEP);
            buf.append(LanguageTag.PRIVATEUSE).append(LanguageTag.SEP);
            buf.append(LanguageTag.canonicalizePrivateuse(subtag4));
        }
        return buf.toString();
    }

    public static ULocale forLanguageTag(String languageTag) {
        LanguageTag tag = LanguageTag.parse(languageTag, null);
        InternalLocaleBuilder bldr = new InternalLocaleBuilder();
        bldr.setLanguageTag(tag);
        return getInstance(bldr.getBaseLocale(), bldr.getLocaleExtensions());
    }

    public static String toUnicodeLocaleKey(String keyword) {
        String bcpKey = KeyTypeData.toBcpKey(keyword);
        if (bcpKey == null && UnicodeLocaleExtension.isKey(keyword)) {
            return AsciiUtil.toLowerString(keyword);
        }
        return bcpKey;
    }

    public static String toUnicodeLocaleType(String keyword, String value) {
        String bcpType = KeyTypeData.toBcpType(keyword, value, null, null);
        if (bcpType == null && UnicodeLocaleExtension.isType(value)) {
            return AsciiUtil.toLowerString(value);
        }
        return bcpType;
    }

    public static String toLegacyKey(String keyword) {
        String legacyKey = KeyTypeData.toLegacyKey(keyword);
        if (legacyKey == null && keyword.matches("[0-9a-zA-Z]+")) {
            return AsciiUtil.toLowerString(keyword);
        }
        return legacyKey;
    }

    public static String toLegacyType(String keyword, String value) {
        String legacyType = KeyTypeData.toLegacyType(keyword, value, null, null);
        if (legacyType == null && value.matches("[0-9a-zA-Z]+([_/\\-][0-9a-zA-Z]+)*")) {
            return AsciiUtil.toLowerString(value);
        }
        return legacyType;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Builder {
        private final InternalLocaleBuilder _locbld = new InternalLocaleBuilder();

        public Builder setLocale(ULocale locale) {
            try {
                this._locbld.setLocale(locale.base(), locale.extensions());
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder setLanguageTag(String languageTag) {
            ParseStatus sts = new ParseStatus();
            LanguageTag tag = LanguageTag.parse(languageTag, sts);
            if (sts.isError()) {
                throw new IllformedLocaleException(sts.getErrorMessage(), sts.getErrorIndex());
            }
            this._locbld.setLanguageTag(tag);
            return this;
        }

        public Builder setLanguage(String language) {
            try {
                this._locbld.setLanguage(language);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder setScript(String script) {
            try {
                this._locbld.setScript(script);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder setRegion(String region) {
            try {
                this._locbld.setRegion(region);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder setVariant(String variant) {
            try {
                this._locbld.setVariant(variant);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder setExtension(char key, String value) {
            try {
                this._locbld.setExtension(key, value);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder setUnicodeLocaleKeyword(String key, String type) {
            try {
                this._locbld.setUnicodeLocaleKeyword(key, type);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder addUnicodeLocaleAttribute(String attribute) {
            try {
                this._locbld.addUnicodeLocaleAttribute(attribute);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder removeUnicodeLocaleAttribute(String attribute) {
            try {
                this._locbld.removeUnicodeLocaleAttribute(attribute);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder clear() {
            this._locbld.clear();
            return this;
        }

        public Builder clearExtensions() {
            this._locbld.clearExtensions();
            return this;
        }

        public ULocale build() {
            return ULocale.getInstance(this._locbld.getBaseLocale(), this._locbld.getLocaleExtensions());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ULocale getInstance(BaseLocale base, LocaleExtensions exts) {
        String id = lscvToID(base.getLanguage(), base.getScript(), base.getRegion(), base.getVariant());
        Set<Character> extKeys = exts.getKeys();
        if (!extKeys.isEmpty()) {
            TreeMap<String, String> kwds = new TreeMap<>();
            for (Character key : extKeys) {
                Extension ext = exts.getExtension(key);
                if (ext instanceof UnicodeLocaleExtension) {
                    UnicodeLocaleExtension uext = (UnicodeLocaleExtension) ext;
                    Set<String> ukeys = uext.getUnicodeLocaleKeys();
                    for (String bcpKey : ukeys) {
                        String bcpType = uext.getUnicodeLocaleType(bcpKey);
                        String lkey = toLegacyKey(bcpKey);
                        String ltype = toLegacyType(bcpKey, bcpType.length() == 0 ? "yes" : bcpType);
                        if (lkey.equals("va") && ltype.equals("posix") && base.getVariant().length() == 0) {
                            id = id + "_POSIX";
                        } else {
                            kwds.put(lkey, ltype);
                        }
                    }
                    Set<String> uattributes = uext.getUnicodeLocaleAttributes();
                    if (uattributes.size() > 0) {
                        StringBuilder attrbuf = new StringBuilder();
                        for (String attr : uattributes) {
                            if (attrbuf.length() > 0) {
                                attrbuf.append('-');
                            }
                            attrbuf.append(attr);
                        }
                        kwds.put(LOCALE_ATTRIBUTE_KEY, attrbuf.toString());
                    }
                } else {
                    kwds.put(String.valueOf(key), ext.getValue());
                }
            }
            if (!kwds.isEmpty()) {
                StringBuilder buf = new StringBuilder(id);
                buf.append("@");
                Set<Map.Entry<String, String>> kset = kwds.entrySet();
                boolean insertSep = false;
                for (Map.Entry<String, String> kwd : kset) {
                    if (insertSep) {
                        buf.append(";");
                    } else {
                        insertSep = true;
                    }
                    buf.append(kwd.getKey());
                    buf.append("=");
                    buf.append(kwd.getValue());
                }
                id = buf.toString();
            }
        }
        return new ULocale(id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseLocale base() {
        if (this.baseLocale == null) {
            String language = EMPTY_STRING;
            String variant = EMPTY_STRING;
            String region = EMPTY_STRING;
            String script = EMPTY_STRING;
            if (!equals(ROOT)) {
                LocaleIDParser lp = new LocaleIDParser(this.localeID);
                language = lp.getLanguage();
                script = lp.getScript();
                region = lp.getCountry();
                variant = lp.getVariant();
            }
            this.baseLocale = BaseLocale.getInstance(language, script, region, variant);
        }
        return this.baseLocale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LocaleExtensions extensions() {
        if (this.extensions == null) {
            Iterator<String> kwitr = getKeywords();
            if (kwitr == null) {
                this.extensions = LocaleExtensions.EMPTY_EXTENSIONS;
            } else {
                InternalLocaleBuilder intbld = new InternalLocaleBuilder();
                while (kwitr.hasNext()) {
                    String key = kwitr.next();
                    if (key.equals(LOCALE_ATTRIBUTE_KEY)) {
                        String[] uattributes = getKeywordValue(key).split("[-_]");
                        for (String uattr : uattributes) {
                            try {
                                intbld.addUnicodeLocaleAttribute(uattr);
                            } catch (LocaleSyntaxException e) {
                            }
                        }
                    } else if (key.length() >= 2) {
                        String bcpKey = toUnicodeLocaleKey(key);
                        String bcpType = toUnicodeLocaleType(key, getKeywordValue(key));
                        if (bcpKey != null && bcpType != null) {
                            try {
                                intbld.setUnicodeLocaleKeyword(bcpKey, bcpType);
                            } catch (LocaleSyntaxException e2) {
                            }
                        }
                    } else if (key.length() == 1 && key.charAt(0) != 'u') {
                        try {
                            intbld.setExtension(key.charAt(0), getKeywordValue(key).replace(BaseLocale.SEP, LanguageTag.SEP));
                        } catch (LocaleSyntaxException e3) {
                        }
                    }
                }
                this.extensions = intbld.getLocaleExtensions();
            }
        }
        return this.extensions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class JDKLocaleHelper {
        private static Object eDISPLAY;
        private static Object eFORMAT;
        private static boolean hasLocaleCategories;
        private static Method mGetDefault;
        private static Method mSetDefault;

        static {
            hasLocaleCategories = false;
            Class<?> cCategory = null;
            try {
                Class<?>[] classes = Locale.class.getDeclaredClasses();
                int length = classes.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Class<?> c = classes[i];
                    if (!c.getName().equals("java.util.Locale$Category")) {
                        i++;
                    } else {
                        cCategory = c;
                        break;
                    }
                }
                if (cCategory != null) {
                    mGetDefault = Locale.class.getDeclaredMethod("getDefault", cCategory);
                    mSetDefault = Locale.class.getDeclaredMethod("setDefault", cCategory, Locale.class);
                    Method mName = cCategory.getMethod("name", null);
                    Object[] enumConstants = cCategory.getEnumConstants();
                    for (Object e : enumConstants) {
                        String catVal = (String) mName.invoke(e, null);
                        if (catVal.equals("DISPLAY")) {
                            eDISPLAY = e;
                        } else if (catVal.equals("FORMAT")) {
                            eFORMAT = e;
                        }
                    }
                    if (eDISPLAY != null && eFORMAT != null) {
                        hasLocaleCategories = true;
                    }
                }
            } catch (IllegalAccessException e2) {
            } catch (IllegalArgumentException e3) {
            } catch (NoSuchMethodException e4) {
            } catch (SecurityException e5) {
            } catch (InvocationTargetException e6) {
            }
        }

        private JDKLocaleHelper() {
        }

        public static boolean hasLocaleCategories() {
            return hasLocaleCategories;
        }

        public static ULocale toULocale(Locale loc) {
            Set<String> attributes;
            String str;
            String language = loc.getLanguage();
            String country = loc.getCountry();
            String variant = loc.getVariant();
            Set<String> attributes2 = null;
            Map<String, String> keywords = null;
            String script = loc.getScript();
            Set<Character> extKeys = loc.getExtensionKeys();
            if (!extKeys.isEmpty()) {
                for (Character extKey : extKeys) {
                    if (extKey.charValue() != 'u') {
                        String extVal = loc.getExtension(extKey.charValue());
                        if (extVal != null) {
                            if (keywords == null) {
                                keywords = new TreeMap<>();
                            }
                            keywords.put(String.valueOf(extKey), extVal);
                        }
                    } else {
                        Set<String> uAttributes = loc.getUnicodeLocaleAttributes();
                        if (!uAttributes.isEmpty()) {
                            attributes2 = new TreeSet<>();
                            for (String attr : uAttributes) {
                                attributes2.add(attr);
                            }
                        }
                        Set<String> uKeys = loc.getUnicodeLocaleKeys();
                        for (String kwKey : uKeys) {
                            String kwVal = loc.getUnicodeLocaleType(kwKey);
                            if (kwVal == null) {
                                attributes = attributes2;
                            } else if (kwKey.equals("va")) {
                                if (variant.length() == 0) {
                                    attributes = attributes2;
                                    str = kwVal;
                                } else {
                                    attributes = attributes2;
                                    str = kwVal + BaseLocale.SEP + variant;
                                }
                                variant = str;
                            } else {
                                attributes = attributes2;
                                if (keywords == null) {
                                    keywords = new TreeMap<>();
                                }
                                keywords.put(kwKey, kwVal);
                            }
                            attributes2 = attributes;
                        }
                    }
                }
            }
            if (language.equals("no") && country.equals("NO") && variant.equals("NY")) {
                language = "nn";
                variant = ULocale.EMPTY_STRING;
            }
            StringBuilder buf = new StringBuilder(language);
            if (script.length() > 0) {
                buf.append(ULocale.UNDERSCORE);
                buf.append(script);
            }
            if (country.length() > 0) {
                buf.append(ULocale.UNDERSCORE);
                buf.append(country);
            }
            if (variant.length() > 0) {
                if (country.length() == 0) {
                    buf.append(ULocale.UNDERSCORE);
                }
                buf.append(ULocale.UNDERSCORE);
                buf.append(variant);
            }
            if (attributes2 != null) {
                StringBuilder attrBuf = new StringBuilder();
                for (String attr2 : attributes2) {
                    if (attrBuf.length() != 0) {
                        attrBuf.append('-');
                    }
                    attrBuf.append(attr2);
                }
                if (keywords == null) {
                    keywords = new TreeMap<>();
                }
                keywords.put(ULocale.LOCALE_ATTRIBUTE_KEY, attrBuf.toString());
            }
            if (keywords != null) {
                buf.append('@');
                boolean addSep = false;
                for (Map.Entry<String, String> kwEntry : keywords.entrySet()) {
                    String kwKey2 = kwEntry.getKey();
                    String kwVal2 = kwEntry.getValue();
                    if (kwKey2.length() != 1) {
                        kwKey2 = ULocale.toLegacyKey(kwKey2);
                        kwVal2 = ULocale.toLegacyType(kwKey2, kwVal2.length() == 0 ? "yes" : kwVal2);
                    }
                    if (addSep) {
                        buf.append(';');
                    } else {
                        addSep = true;
                    }
                    buf.append(kwKey2);
                    buf.append('=');
                    buf.append(kwVal2);
                }
            }
            return new ULocale(ULocale.getName(buf.toString()), loc);
        }

        public static Locale toLocale(ULocale uloc) {
            Locale loc = null;
            String ulocStr = uloc.getName();
            if (uloc.getScript().length() > 0 || ulocStr.contains("@")) {
                String tag = uloc.toLanguageTag();
                loc = Locale.forLanguageTag(AsciiUtil.toUpperString(tag));
            }
            if (loc == null) {
                Locale loc2 = new Locale(uloc.getLanguage(), uloc.getCountry(), uloc.getVariant());
                return loc2;
            }
            return loc;
        }

        public static Locale getDefault(Category category) {
            if (hasLocaleCategories) {
                Object cat = null;
                switch (category) {
                    case DISPLAY:
                        cat = eDISPLAY;
                        break;
                    case FORMAT:
                        cat = eFORMAT;
                        break;
                }
                if (cat != null) {
                    try {
                        return (Locale) mGetDefault.invoke(null, cat);
                    } catch (IllegalAccessException e) {
                    } catch (IllegalArgumentException e2) {
                    } catch (InvocationTargetException e3) {
                    }
                }
            }
            return Locale.getDefault();
        }

        public static void setDefault(Category category, Locale newLocale) {
            if (hasLocaleCategories) {
                Object cat = null;
                switch (category) {
                    case DISPLAY:
                        cat = eDISPLAY;
                        break;
                    case FORMAT:
                        cat = eFORMAT;
                        break;
                }
                if (cat != null) {
                    try {
                        mSetDefault.invoke(null, cat, newLocale);
                    } catch (IllegalAccessException e) {
                    } catch (IllegalArgumentException e2) {
                    } catch (InvocationTargetException e3) {
                    }
                }
            }
        }
    }
}
