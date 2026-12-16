package java.util;

import com.android.icu.util.LocaleNative;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;
import libcore.icu.ICU;
import sun.util.locale.BaseLocale;
import sun.util.locale.InternalLocaleBuilder;
import sun.util.locale.LanguageTag;
import sun.util.locale.LocaleExtensions;
import sun.util.locale.LocaleMatcher;
import sun.util.locale.LocaleObjectCache;
import sun.util.locale.LocaleSyntaxException;
import sun.util.locale.LocaleUtils;
import sun.util.locale.ParseStatus;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class Locale implements Cloneable, Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int DISPLAY_COUNTRY = 1;
    private static final int DISPLAY_LANGUAGE = 0;
    private static final int DISPLAY_SCRIPT = 3;
    private static final int DISPLAY_UEXT_KEY = 4;
    private static final int DISPLAY_UEXT_TYPE = 5;
    private static final int DISPLAY_VARIANT = 2;
    public static final char PRIVATE_USE_EXTENSION = 'x';
    private static final String UNDETERMINED_LANGUAGE = "und";
    public static final char UNICODE_LOCALE_EXTENSION = 'u';
    private static volatile Locale defaultDisplayLocale = null;
    private static volatile Locale defaultFormatLocale = null;
    private static volatile String[] isoCountries = null;
    private static volatile String[] isoLanguages = null;
    static final long serialVersionUID = 9149081749638150636L;
    private transient BaseLocale baseLocale;
    private volatile transient int hashCodeValue;
    private volatile transient String languageTag;
    private transient LocaleExtensions localeExtensions;
    private static final Map<BaseLocale, Locale> CONSTANT_LOCALES = new HashMap();
    public static final Locale ENGLISH = createConstant((byte) 0);
    public static final Locale FRENCH = createConstant((byte) 1);
    public static final Locale GERMAN = createConstant((byte) 2);
    public static final Locale ITALIAN = createConstant((byte) 3);
    public static final Locale JAPANESE = createConstant((byte) 4);
    public static final Locale KOREAN = createConstant((byte) 5);
    public static final Locale CHINESE = createConstant((byte) 6);
    public static final Locale SIMPLIFIED_CHINESE = createConstant((byte) 7);
    public static final Locale TRADITIONAL_CHINESE = createConstant((byte) 8);
    public static final Locale FRANCE = createConstant((byte) 9);
    public static final Locale GERMANY = createConstant((byte) 10);
    public static final Locale ITALY = createConstant((byte) 11);
    public static final Locale JAPAN = createConstant((byte) 12);
    public static final Locale KOREA = createConstant((byte) 13);
    public static final Locale UK = createConstant((byte) 14);
    public static final Locale US = createConstant((byte) 15);
    public static final Locale CANADA = createConstant((byte) 16);
    public static final Locale CANADA_FRENCH = createConstant((byte) 17);
    public static final Locale ROOT = createConstant((byte) 18);
    public static final Locale CHINA = SIMPLIFIED_CHINESE;
    public static final Locale PRC = SIMPLIFIED_CHINESE;
    public static final Locale TAIWAN = TRADITIONAL_CHINESE;
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("language", String.class), new ObjectStreamField("country", String.class), new ObjectStreamField("variant", String.class), new ObjectStreamField("hashcode", Integer.TYPE), new ObjectStreamField("script", String.class), new ObjectStreamField("extensions", String.class)};

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public enum FilteringMode {
        AUTOSELECT_FILTERING,
        EXTENDED_FILTERING,
        IGNORE_EXTENDED_RANGES,
        MAP_EXTENDED_RANGES,
        REJECT_EXTENDED_RANGES
    }

    private static Locale createConstant(byte baseType) {
        BaseLocale base = BaseLocale.constantBaseLocales[baseType];
        Locale locale = new Locale(base, (LocaleExtensions) null);
        CONSTANT_LOCALES.put(base, locale);
        return locale;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class IsoCountryCode {
        public static final IsoCountryCode PART1_ALPHA2 = new AnonymousClass1("PART1_ALPHA2", 0);
        public static final IsoCountryCode PART1_ALPHA3 = new AnonymousClass2("PART1_ALPHA3", 1);
        public static final IsoCountryCode PART3 = new AnonymousClass3("PART3", 2);
        private static final /* synthetic */ IsoCountryCode[] $VALUES = $values();
        private static Map<IsoCountryCode, Set<String>> iso3166CodesMap = new ConcurrentHashMap();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Set<String> createCountryCodeSet();

        private static /* synthetic */ IsoCountryCode[] $values() {
            return new IsoCountryCode[]{PART1_ALPHA2, PART1_ALPHA3, PART3};
        }

        private IsoCountryCode(String str, int i) {
        }

        public static IsoCountryCode valueOf(String name) {
            return (IsoCountryCode) Enum.valueOf(IsoCountryCode.class, name);
        }

        public static IsoCountryCode[] values() {
            return (IsoCountryCode[]) $VALUES.clone();
        }

        /* renamed from: java.util.Locale$IsoCountryCode$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        enum AnonymousClass1 extends IsoCountryCode {
            private AnonymousClass1(String str, int i) {
                super(str, i);
            }

            @Override // java.util.Locale.IsoCountryCode
            Set<String> createCountryCodeSet() {
                return Set.of((Object[]) Locale.getISOCountries());
            }
        }

        /* renamed from: java.util.Locale$IsoCountryCode$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        enum AnonymousClass2 extends IsoCountryCode {
            private AnonymousClass2(String str, int i) {
                super(str, i);
            }

            @Override // java.util.Locale.IsoCountryCode
            Set<String> createCountryCodeSet() {
                return LocaleISOData.computeISO3166_1Alpha3Countries();
            }
        }

        /* renamed from: java.util.Locale$IsoCountryCode$3, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        enum AnonymousClass3 extends IsoCountryCode {
            private AnonymousClass3(String str, int i) {
                super(str, i);
            }

            @Override // java.util.Locale.IsoCountryCode
            Set<String> createCountryCodeSet() {
                return Set.of((Object[]) LocaleISOData.ISO3166_3);
            }
        }

        static Set<String> retrieveISOCountryCodes(IsoCountryCode type) {
            return iso3166CodesMap.computeIfAbsent(type, new Function() { // from class: java.util.Locale$IsoCountryCode$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((Locale.IsoCountryCode) obj).createCountryCodeSet();
                }
            });
        }
    }

    private Locale(BaseLocale baseLocale, LocaleExtensions extensions) {
        this.baseLocale = baseLocale;
        this.localeExtensions = extensions;
    }

    public Locale(String language, String country, String variant) {
        if (language == null || country == null || variant == null) {
            throw new NullPointerException();
        }
        this.baseLocale = BaseLocale.getInstance(convertOldISOCodes(language), String.EMPTY, country, variant);
        this.localeExtensions = getCompatibilityExtensions(language, String.EMPTY, country, variant);
    }

    public Locale(String language, String country) {
        this(language, country, String.EMPTY);
    }

    public Locale(String language) {
        this(language, String.EMPTY, String.EMPTY);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Locale getInstance(String language, String country, String variant) {
        return getInstance(language, String.EMPTY, country, variant, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Locale getInstance(String language, String script, String country, String variant, LocaleExtensions extensions) {
        if (language == null || script == null || country == null || variant == null) {
            throw new NullPointerException();
        }
        if (extensions == null) {
            extensions = getCompatibilityExtensions(language, script, country, variant);
        }
        BaseLocale baseloc = BaseLocale.getInstance(convertOldISOCodes(language), script, country, variant);
        return getInstance(baseloc, extensions);
    }

    static Locale getInstance(BaseLocale baseloc, LocaleExtensions extensions) {
        if (extensions == null) {
            Locale locale = CONSTANT_LOCALES.get(baseloc);
            if (locale != null) {
                return locale;
            }
            return Cache.LOCALECACHE.get(baseloc);
        }
        LocaleKey key = new LocaleKey(baseloc, extensions);
        return Cache.LOCALECACHE.get(key);
    }

    public static void cleanCache() {
        Cache.LOCALECACHE.cleanStaleEntries();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Cache extends LocaleObjectCache<Object, Locale> {
        private static final Cache LOCALECACHE = new Cache();

        private Cache() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // sun.util.locale.LocaleObjectCache
        public Locale createObject(Object obj) {
            LocaleExtensions localeExtensions = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (obj instanceof BaseLocale) {
                return new Locale((BaseLocale) obj, localeExtensions);
            }
            LocaleKey localeKey = (LocaleKey) obj;
            return new Locale(localeKey.base, localeKey.exts);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class LocaleKey {
        private final BaseLocale base;
        private final LocaleExtensions exts;
        private final int hash;

        private LocaleKey(BaseLocale baseLocale, LocaleExtensions extensions) {
            this.base = baseLocale;
            this.exts = extensions;
            int h = this.base.hashCode();
            this.hash = this.exts != null ? h ^ this.exts.hashCode() : h;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LocaleKey)) {
                return Locale.$assertionsDisabled;
            }
            LocaleKey other = (LocaleKey) obj;
            if (this.hash != other.hash || !this.base.equals(other.base)) {
                return Locale.$assertionsDisabled;
            }
            if (this.exts == null) {
                if (other.exts == null) {
                    return true;
                }
                return Locale.$assertionsDisabled;
            }
            return this.exts.equals(other.exts);
        }

        public int hashCode() {
            return this.hash;
        }
    }

    public static Locale getDefault() {
        return NoImagePreloadHolder.defaultLocale;
    }

    public static Locale getDefault(Category category) {
        Objects.requireNonNull(category);
        if (category == Category.DISPLAY) {
            Locale loc = defaultDisplayLocale;
            if (loc == null) {
                return getDisplayLocale();
            }
            return loc;
        }
        Locale loc2 = defaultFormatLocale;
        if (loc2 == null) {
            return getFormatLocale();
        }
        return loc2;
    }

    private static synchronized Locale getDisplayLocale() {
        Locale loc;
        synchronized (Locale.class) {
            loc = defaultDisplayLocale;
            if (loc == null) {
                Locale initDefault = initDefault(Category.DISPLAY);
                defaultDisplayLocale = initDefault;
                loc = initDefault;
            }
        }
        return loc;
    }

    private static synchronized Locale getFormatLocale() {
        Locale loc;
        synchronized (Locale.class) {
            loc = defaultFormatLocale;
            if (loc == null) {
                Locale initDefault = initDefault(Category.FORMAT);
                defaultFormatLocale = initDefault;
                loc = initDefault;
            }
        }
        return loc;
    }

    public static Locale initDefault() {
        String script;
        String country;
        String variant;
        String languageTag = System.getProperty("user.locale", String.EMPTY);
        if (!languageTag.isEmpty()) {
            return forLanguageTag(languageTag);
        }
        String language = System.getProperty("user.language", "en");
        String region = System.getProperty("user.region");
        if (region != null) {
            int i = region.indexOf(95);
            if (i >= 0) {
                country = region.substring(0, i);
                variant = region.substring(i + 1);
            } else {
                country = region;
                variant = String.EMPTY;
            }
            script = String.EMPTY;
        } else {
            script = System.getProperty("user.script", String.EMPTY);
            country = System.getProperty("user.country", String.EMPTY);
            variant = System.getProperty("user.variant", String.EMPTY);
        }
        LocaleExtensions extension = getDefaultExtensions(System.getProperty("user.extensions", String.EMPTY)).orElse(null);
        return getInstance(language, script, country, variant, extension);
    }

    private static Locale initDefault(Category category) {
        Locale defaultLocale = NoImagePreloadHolder.defaultLocale;
        return getInstance(System.getProperty(category.languageKey, defaultLocale.getLanguage()), System.getProperty(category.scriptKey, defaultLocale.getScript()), System.getProperty(category.countryKey, defaultLocale.getCountry()), System.getProperty(category.variantKey, defaultLocale.getVariant()), null);
    }

    private static Optional<LocaleExtensions> getDefaultExtensions(String extensionsProp) {
        if (LocaleUtils.isEmpty(extensionsProp)) {
            return Optional.empty();
        }
        LocaleExtensions exts = null;
        try {
            exts = new InternalLocaleBuilder().setExtensions(extensionsProp).getLocaleExtensions();
        } catch (LocaleSyntaxException e) {
        }
        return Optional.ofNullable(exts);
    }

    public static synchronized void setDefault(Locale newLocale) {
        synchronized (Locale.class) {
            setDefault(Category.DISPLAY, newLocale);
            setDefault(Category.FORMAT, newLocale);
            NoImagePreloadHolder.defaultLocale = newLocale;
            ICU.setDefaultLocale(newLocale.toLanguageTag());
        }
    }

    public static synchronized void setDefault(Category category, Locale newLocale) {
        synchronized (Locale.class) {
            if (category == null) {
                throw new NullPointerException("Category cannot be NULL");
            }
            if (newLocale == null) {
                throw new NullPointerException("Can't set default locale to NULL");
            }
            SecurityManager sm = System.getSecurityManager();
            if (sm != null) {
                sm.checkPermission(new PropertyPermission("user.language", "write"));
            }
            switch (category) {
                case DISPLAY:
                    defaultDisplayLocale = newLocale;
                    break;
                case FORMAT:
                    defaultFormatLocale = newLocale;
                    break;
            }
        }
    }

    public static Locale[] getAvailableLocales() {
        return ICU.getAvailableLocales();
    }

    public static String[] getISOCountries() {
        return ICU.getISOCountries();
    }

    public static Set<String> getISOCountries(IsoCountryCode type) {
        Objects.requireNonNull(type);
        return IsoCountryCode.retrieveISOCountryCodes(type);
    }

    public static String[] getISOLanguages() {
        return ICU.getISOLanguages();
    }

    public String getLanguage() {
        return this.baseLocale.getLanguage();
    }

    public String getScript() {
        return this.baseLocale.getScript();
    }

    public String getCountry() {
        return this.baseLocale.getRegion();
    }

    public String getVariant() {
        return this.baseLocale.getVariant();
    }

    public boolean hasExtensions() {
        if (this.localeExtensions != null) {
            return true;
        }
        return $assertionsDisabled;
    }

    public Locale stripExtensions() {
        return hasExtensions() ? getInstance(this.baseLocale, null) : this;
    }

    public String getExtension(char key) {
        if (!LocaleExtensions.isValidKey(key)) {
            throw new IllegalArgumentException("Ill-formed extension key: " + key);
        }
        if (hasExtensions()) {
            return this.localeExtensions.getExtensionValue(Character.valueOf(key));
        }
        return null;
    }

    public Set<Character> getExtensionKeys() {
        if (!hasExtensions()) {
            return Collections.emptySet();
        }
        return this.localeExtensions.getKeys();
    }

    public Set<String> getUnicodeLocaleAttributes() {
        if (!hasExtensions()) {
            return Collections.emptySet();
        }
        return this.localeExtensions.getUnicodeLocaleAttributes();
    }

    public String getUnicodeLocaleType(String key) {
        if (!isUnicodeExtensionKey(key)) {
            throw new IllegalArgumentException("Ill-formed Unicode locale key: " + key);
        }
        if (hasExtensions()) {
            return this.localeExtensions.getUnicodeLocaleType(key);
        }
        return null;
    }

    public Set<String> getUnicodeLocaleKeys() {
        if (this.localeExtensions == null) {
            return Collections.emptySet();
        }
        return this.localeExtensions.getUnicodeLocaleKeys();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseLocale getBaseLocale() {
        return this.baseLocale;
    }

    LocaleExtensions getLocaleExtensions() {
        return this.localeExtensions;
    }

    public final String toString() {
        boolean l = !this.baseLocale.getLanguage().isEmpty();
        boolean s = !this.baseLocale.getScript().isEmpty();
        boolean r = !this.baseLocale.getRegion().isEmpty();
        boolean v = !this.baseLocale.getVariant().isEmpty();
        boolean e = (this.localeExtensions == null || this.localeExtensions.getID().isEmpty()) ? $assertionsDisabled : true;
        StringBuilder result = new StringBuilder(this.baseLocale.getLanguage());
        if (r || (l && (v || s || e))) {
            result.append('_').append(this.baseLocale.getRegion());
        }
        if (v && (l || r)) {
            result.append('_').append(this.baseLocale.getVariant());
        }
        if (s && (l || r)) {
            result.append("_#").append(this.baseLocale.getScript());
        }
        if (e && (l || r)) {
            result.append('_');
            if (!s) {
                result.append('#');
            }
            result.append(this.localeExtensions.getID());
        }
        return result.toString();
    }

    public String toLanguageTag() {
        if (this.languageTag != null) {
            return this.languageTag;
        }
        LanguageTag tag = LanguageTag.parseLocale(this.baseLocale, this.localeExtensions);
        StringBuilder buf = new StringBuilder();
        String subtag = tag.getLanguage();
        if (!subtag.isEmpty()) {
            buf.append(LanguageTag.canonicalizeLanguage(subtag));
        }
        String subtag2 = tag.getScript();
        if (!subtag2.isEmpty()) {
            buf.append(LanguageTag.SEP);
            buf.append(LanguageTag.canonicalizeScript(subtag2));
        }
        String subtag3 = tag.getRegion();
        if (!subtag3.isEmpty()) {
            buf.append(LanguageTag.SEP);
            buf.append(LanguageTag.canonicalizeRegion(subtag3));
        }
        List<String> subtags = tag.getVariants();
        for (String s : subtags) {
            buf.append(LanguageTag.SEP);
            buf.append(s);
        }
        List<String> subtags2 = tag.getExtensions();
        for (String s2 : subtags2) {
            buf.append(LanguageTag.SEP);
            buf.append(LanguageTag.canonicalizeExtension(s2));
        }
        String subtag4 = tag.getPrivateuse();
        if (!subtag4.isEmpty()) {
            if (buf.length() > 0) {
                buf.append(LanguageTag.SEP);
            }
            buf.append(LanguageTag.PRIVATEUSE).append(LanguageTag.SEP);
            buf.append(subtag4);
        }
        String langTag = buf.toString();
        synchronized (this) {
            if (this.languageTag == null) {
                this.languageTag = langTag;
            }
        }
        return this.languageTag;
    }

    public static Locale forLanguageTag(String languageTag) {
        LanguageTag tag = LanguageTag.parse(languageTag, null);
        InternalLocaleBuilder bldr = new InternalLocaleBuilder();
        bldr.setLanguageTag(tag);
        BaseLocale base = bldr.getBaseLocale();
        LocaleExtensions exts = bldr.getLocaleExtensions();
        if (exts == null && !base.getVariant().isEmpty()) {
            exts = getCompatibilityExtensions(base.getLanguage(), base.getScript(), base.getRegion(), base.getVariant());
        }
        return getInstance(base, exts);
    }

    public String getISO3Language() throws MissingResourceException {
        String lang = this.baseLocale.getLanguage();
        if (lang.length() == 3) {
            return lang;
        }
        if (lang.isEmpty()) {
            return String.EMPTY;
        }
        String language3 = ICU.getISO3Language(lang);
        if (!lang.isEmpty() && language3.isEmpty()) {
            throw new MissingResourceException("Couldn't find 3-letter language code for " + lang, "FormatData_" + toString(), "ShortLanguage");
        }
        return language3;
    }

    public String getISO3Country() throws MissingResourceException {
        String region = this.baseLocale.getRegion();
        if (region.length() == 3) {
            return this.baseLocale.getRegion();
        }
        if (region.isEmpty()) {
            return String.EMPTY;
        }
        String country3 = ICU.getISO3Country("en-" + region);
        if (!region.isEmpty() && country3.isEmpty()) {
            throw new MissingResourceException("Couldn't find 3-letter country code for " + this.baseLocale.getRegion(), "FormatData_" + toString(), "ShortCountry");
        }
        return country3;
    }

    public final String getDisplayLanguage() {
        return getDisplayLanguage(getDefault(Category.DISPLAY));
    }

    public String getDisplayLanguage(Locale locale) {
        String languageCode = this.baseLocale.getLanguage();
        if (languageCode.isEmpty()) {
            return String.EMPTY;
        }
        String normalizedLanguage = normalizeAndValidateLanguage(languageCode, $assertionsDisabled);
        if ("und".equals(normalizedLanguage)) {
            return languageCode;
        }
        String result = LocaleNative.getDisplayLanguage(this, locale);
        if (result == null) {
            return LocaleNative.getDisplayLanguage(this, getDefault());
        }
        return result;
    }

    private static String normalizeAndValidateLanguage(String language, boolean strict) {
        if (language == null || language.isEmpty()) {
            return String.EMPTY;
        }
        String lowercaseLanguage = language.toLowerCase(ROOT);
        if (!isValidBcp47Alpha(lowercaseLanguage, 2, 3)) {
            if (strict) {
                throw new IllformedLocaleException("Invalid language: " + language);
            }
            return "und";
        }
        return lowercaseLanguage;
    }

    private static boolean isAsciiAlphaNum(String string) {
        for (int i = 0; i < string.length(); i++) {
            char character = string.charAt(i);
            if ((character < 'a' || character > 'z') && ((character < 'A' || character > 'Z') && (character < '0' || character > '9'))) {
                return $assertionsDisabled;
            }
        }
        return true;
    }

    public String getDisplayScript() {
        return getDisplayScript(getDefault(Category.DISPLAY));
    }

    public String getDisplayScript(Locale inLocale) {
        String scriptCode = this.baseLocale.getScript();
        if (scriptCode.isEmpty()) {
            return String.EMPTY;
        }
        String result = LocaleNative.getDisplayScript(this, inLocale);
        if (result == null) {
            return LocaleNative.getDisplayScript(this, getDefault(Category.DISPLAY));
        }
        return result;
    }

    public final String getDisplayCountry() {
        return getDisplayCountry(getDefault(Category.DISPLAY));
    }

    public String getDisplayCountry(Locale locale) {
        String countryCode = this.baseLocale.getRegion();
        if (countryCode.isEmpty()) {
            return String.EMPTY;
        }
        String normalizedRegion = normalizeAndValidateRegion(countryCode, $assertionsDisabled);
        if (normalizedRegion.isEmpty()) {
            return countryCode;
        }
        String result = LocaleNative.getDisplayCountry(this, locale);
        if (result == null) {
            return LocaleNative.getDisplayCountry(this, getDefault());
        }
        return result;
    }

    private static String normalizeAndValidateRegion(String region, boolean strict) {
        if (region == null || region.isEmpty()) {
            return String.EMPTY;
        }
        String uppercaseRegion = region.toUpperCase(ROOT);
        if (!isValidBcp47Alpha(uppercaseRegion, 2, 2) && !isUnM49AreaCode(uppercaseRegion)) {
            if (!strict) {
                return String.EMPTY;
            }
            throw new IllformedLocaleException("Invalid region: " + region);
        }
        return uppercaseRegion;
    }

    private static boolean isValidBcp47Alpha(String string, int lowerBound, int upperBound) {
        int length = string.length();
        if (length < lowerBound || length > upperBound) {
            return $assertionsDisabled;
        }
        for (int i = 0; i < length; i++) {
            char character = string.charAt(i);
            if ((character < 'a' || character > 'z') && (character < 'A' || character > 'Z')) {
                return $assertionsDisabled;
            }
        }
        return true;
    }

    private static boolean isUnM49AreaCode(String code) {
        if (code.length() != 3) {
            return $assertionsDisabled;
        }
        for (int i = 0; i < 3; i++) {
            char character = code.charAt(i);
            if (character < '0' || character > '9') {
                return $assertionsDisabled;
            }
        }
        return true;
    }

    public final String getDisplayVariant() {
        return getDisplayVariant(getDefault(Category.DISPLAY));
    }

    public String getDisplayVariant(Locale inLocale) {
        String variantCode = this.baseLocale.getVariant();
        if (variantCode.isEmpty()) {
            return String.EMPTY;
        }
        try {
            normalizeAndValidateVariant(variantCode);
            String result = LocaleNative.getDisplayVariant(this, inLocale);
            if (result == null) {
                result = LocaleNative.getDisplayVariant(this, getDefault());
            }
            if (result.isEmpty()) {
                return variantCode;
            }
            return result;
        } catch (IllformedLocaleException e) {
            return variantCode;
        }
    }

    private static String normalizeAndValidateVariant(String variant) {
        if (variant == null || variant.isEmpty()) {
            return String.EMPTY;
        }
        String normalizedVariant = variant.replace('-', '_');
        String[] subTags = normalizedVariant.split("_");
        for (String subTag : subTags) {
            if (!isValidVariantSubtag(subTag)) {
                throw new IllformedLocaleException("Invalid variant: " + variant);
            }
        }
        return normalizedVariant;
    }

    private static boolean isValidVariantSubtag(String subTag) {
        char firstChar;
        if (subTag.length() >= 5 && subTag.length() <= 8) {
            if (isAsciiAlphaNum(subTag)) {
                return true;
            }
        } else if (subTag.length() == 4 && (firstChar = subTag.charAt(0)) >= '0' && firstChar <= '9' && isAsciiAlphaNum(subTag)) {
            return true;
        }
        return $assertionsDisabled;
    }

    public final String getDisplayName() {
        return getDisplayName(getDefault(Category.DISPLAY));
    }

    public String getDisplayName(Locale locale) {
        int count = 0;
        StringBuilder buffer = new StringBuilder();
        String languageCode = this.baseLocale.getLanguage();
        if (!languageCode.isEmpty()) {
            String displayLanguage = getDisplayLanguage(locale);
            buffer.append(displayLanguage.isEmpty() ? languageCode : displayLanguage);
            count = 0 + 1;
        }
        String scriptCode = this.baseLocale.getScript();
        if (!scriptCode.isEmpty()) {
            if (count == 1) {
                buffer.append(" (");
            }
            String displayScript = getDisplayScript(locale);
            buffer.append(displayScript.isEmpty() ? scriptCode : displayScript);
            count++;
        }
        String countryCode = this.baseLocale.getRegion();
        if (!countryCode.isEmpty()) {
            if (count == 1) {
                buffer.append(" (");
            } else if (count == 2) {
                buffer.append(",");
            }
            String displayCountry = getDisplayCountry(locale);
            buffer.append(displayCountry.isEmpty() ? countryCode : displayCountry);
            count++;
        }
        String variantCode = this.baseLocale.getVariant();
        if (!variantCode.isEmpty()) {
            if (count == 1) {
                buffer.append(" (");
            } else if (count == 2 || count == 3) {
                buffer.append(",");
            }
            String displayVariant = getDisplayVariant(locale);
            buffer.append(displayVariant.isEmpty() ? variantCode : displayVariant);
            count++;
        }
        if (count > 1) {
            buffer.append(")");
        }
        return buffer.toString();
    }

    public Object clone() {
        try {
            Locale that = (Locale) super.clone();
            return that;
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    public int hashCode() {
        int hc = this.hashCodeValue;
        if (hc == 0) {
            hc = this.baseLocale.hashCode();
            if (this.localeExtensions != null) {
                hc ^= this.localeExtensions.hashCode();
            }
            this.hashCodeValue = hc;
        }
        return hc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Locale)) {
            return $assertionsDisabled;
        }
        BaseLocale otherBase = ((Locale) obj).baseLocale;
        if (!this.baseLocale.equals(otherBase)) {
            return $assertionsDisabled;
        }
        if (this.localeExtensions == null) {
            if (((Locale) obj).localeExtensions == null) {
                return true;
            }
            return $assertionsDisabled;
        }
        return this.localeExtensions.equals(((Locale) obj).localeExtensions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class NoImagePreloadHolder {
        public static volatile Locale defaultLocale = Locale.initDefault();

        private NoImagePreloadHolder() {
        }
    }

    private static String formatList(String[] stringList, final String pattern) {
        if (pattern == null) {
            return (String) Arrays.stream(stringList).collect(Collectors.joining(","));
        }
        switch (stringList.length) {
            case 0:
                return String.EMPTY;
            case 1:
                return stringList[0];
            default:
                return (String) Arrays.stream(stringList).reduce(String.EMPTY, new BinaryOperator() { // from class: java.util.Locale$$ExternalSyntheticLambda0
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        return Locale.lambda$formatList$0(String.this, (String) obj, (String) obj2);
                    }
                });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ String lambda$formatList$0(String pattern, String s1, String s2) {
        if (s1.isEmpty()) {
            return s2;
        }
        if (s2.isEmpty()) {
            return s1;
        }
        return MessageFormat.format(pattern, s1, s2);
    }

    private static boolean isUnicodeExtensionKey(String s) {
        if (s.length() == 2 && LocaleUtils.isAlphaNumericString(s)) {
            return true;
        }
        return $assertionsDisabled;
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        ObjectOutputStream.PutField fields = out.putFields();
        fields.put("language", this.baseLocale.getLanguage());
        fields.put("script", this.baseLocale.getScript());
        fields.put("country", this.baseLocale.getRegion());
        fields.put("variant", this.baseLocale.getVariant());
        fields.put("extensions", this.localeExtensions == null ? String.EMPTY : this.localeExtensions.getID());
        fields.put("hashcode", -1);
        out.writeFields();
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = in.readFields();
        String language = (String) fields.get("language", String.EMPTY);
        String script = (String) fields.get("script", String.EMPTY);
        String country = (String) fields.get("country", String.EMPTY);
        String variant = (String) fields.get("variant", String.EMPTY);
        String extStr = (String) fields.get("extensions", String.EMPTY);
        this.baseLocale = BaseLocale.getInstance(convertOldISOCodes(language), script, country, variant);
        if (extStr != null && !extStr.isEmpty()) {
            try {
                InternalLocaleBuilder bldr = new InternalLocaleBuilder();
                bldr.setExtensions(extStr);
                this.localeExtensions = bldr.getLocaleExtensions();
                return;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage());
            }
        }
        this.localeExtensions = null;
    }

    private Object readResolve() throws ObjectStreamException {
        return getInstance(this.baseLocale.getLanguage(), this.baseLocale.getScript(), this.baseLocale.getRegion(), this.baseLocale.getVariant(), this.localeExtensions);
    }

    private static String convertOldISOCodes(String language) {
        return BaseLocale.convertOldISOCodes(LocaleUtils.toLowerString(language).intern());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LocaleExtensions getCompatibilityExtensions(String language, String script, String country, String variant) {
        if (LocaleUtils.caseIgnoreMatch(language, "ja") && script.isEmpty() && LocaleUtils.caseIgnoreMatch(country, "jp") && "JP".equals(variant)) {
            LocaleExtensions extensions = LocaleExtensions.CALENDAR_JAPANESE;
            return extensions;
        }
        if (!LocaleUtils.caseIgnoreMatch(language, "th") || !script.isEmpty() || !LocaleUtils.caseIgnoreMatch(country, "th") || !"TH".equals(variant)) {
            return null;
        }
        LocaleExtensions extensions2 = LocaleExtensions.NUMBER_THAI;
        return extensions2;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public enum Category {
        DISPLAY("user.language.display", "user.script.display", "user.country.display", "user.variant.display", "user.extensions.display"),
        FORMAT("user.language.format", "user.script.format", "user.country.format", "user.variant.format", "user.extensions.format");

        final String countryKey;
        final String extensionsKey;
        final String languageKey;
        final String scriptKey;
        final String variantKey;

        Category(String languageKey, String scriptKey, String countryKey, String variantKey, String extensionsKey) {
            this.languageKey = languageKey;
            this.scriptKey = scriptKey;
            this.countryKey = countryKey;
            this.variantKey = variantKey;
            this.extensionsKey = extensionsKey;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Builder {
        private final InternalLocaleBuilder localeBuilder = new InternalLocaleBuilder();

        public Builder setLocale(Locale locale) {
            try {
                this.localeBuilder.setLocale(locale.baseLocale, locale.localeExtensions);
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
            this.localeBuilder.setLanguageTag(tag);
            return this;
        }

        public Builder setLanguage(String language) {
            try {
                this.localeBuilder.setLanguage(language);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder setScript(String script) {
            try {
                this.localeBuilder.setScript(script);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder setRegion(String region) {
            try {
                this.localeBuilder.setRegion(region);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder setVariant(String variant) {
            try {
                this.localeBuilder.setVariant(variant);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder setExtension(char key, String value) {
            try {
                this.localeBuilder.setExtension(key, value);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder setUnicodeLocaleKeyword(String key, String type) {
            try {
                this.localeBuilder.setUnicodeLocaleKeyword(key, type);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder addUnicodeLocaleAttribute(String attribute) {
            try {
                this.localeBuilder.addUnicodeLocaleAttribute(attribute);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder removeUnicodeLocaleAttribute(String attribute) {
            Objects.requireNonNull(attribute);
            try {
                this.localeBuilder.removeUnicodeLocaleAttribute(attribute);
                return this;
            } catch (LocaleSyntaxException e) {
                throw new IllformedLocaleException(e.getMessage(), e.getErrorIndex());
            }
        }

        public Builder clear() {
            this.localeBuilder.clear();
            return this;
        }

        public Builder clearExtensions() {
            this.localeBuilder.clearExtensions();
            return this;
        }

        public Locale build() {
            BaseLocale baseloc = this.localeBuilder.getBaseLocale();
            LocaleExtensions extensions = this.localeBuilder.getLocaleExtensions();
            if (extensions == null && !baseloc.getVariant().isEmpty()) {
                extensions = Locale.getCompatibilityExtensions(baseloc.getLanguage(), baseloc.getScript(), baseloc.getRegion(), baseloc.getVariant());
            }
            return Locale.getInstance(baseloc, extensions);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class LanguageRange {
        public static final double MAX_WEIGHT = 1.0d;
        public static final double MIN_WEIGHT = 0.0d;
        private volatile int hash;
        private final String range;
        private final double weight;

        public LanguageRange(String range) {
            this(range, 1.0d);
        }

        public LanguageRange(String range, double weight) {
            if (range == null) {
                throw new NullPointerException();
            }
            if (weight < 0.0d || weight > 1.0d) {
                throw new IllegalArgumentException("weight=" + weight);
            }
            String range2 = range.toLowerCase(Locale.ROOT);
            boolean isIllFormed = Locale.$assertionsDisabled;
            String[] subtags = range2.split(LanguageTag.SEP);
            if (isSubtagIllFormed(subtags[0], true) || range2.endsWith(LanguageTag.SEP)) {
                isIllFormed = true;
            } else {
                int i = 1;
                while (true) {
                    if (i >= subtags.length) {
                        break;
                    }
                    if (!isSubtagIllFormed(subtags[i], Locale.$assertionsDisabled)) {
                        i++;
                    } else {
                        isIllFormed = true;
                        break;
                    }
                }
            }
            if (isIllFormed) {
                throw new IllegalArgumentException("range=" + range2);
            }
            this.range = range2;
            this.weight = weight;
        }

        private static boolean isSubtagIllFormed(String subtag, boolean isFirstSubtag) {
            if (subtag.isEmpty() || subtag.length() > 8) {
                return true;
            }
            if (subtag.equals("*")) {
                return Locale.$assertionsDisabled;
            }
            char[] charArray = subtag.toCharArray();
            if (isFirstSubtag) {
                for (char c : charArray) {
                    if (c < 'a' || c > 'z') {
                        return true;
                    }
                }
            } else {
                for (char c2 : charArray) {
                    if (c2 < '0' || ((c2 > '9' && c2 < 'a') || c2 > 'z')) {
                        return true;
                    }
                }
            }
            return Locale.$assertionsDisabled;
        }

        public String getRange() {
            return this.range;
        }

        public double getWeight() {
            return this.weight;
        }

        public static List<LanguageRange> parse(String ranges) {
            return LocaleMatcher.parse(ranges);
        }

        public static List<LanguageRange> parse(String ranges, Map<String, List<String>> map) {
            return mapEquivalents(parse(ranges), map);
        }

        public static List<LanguageRange> mapEquivalents(List<LanguageRange> priorityList, Map<String, List<String>> map) {
            return LocaleMatcher.mapEquivalents(priorityList, map);
        }

        public int hashCode() {
            int h = this.hash;
            if (h == 0) {
                int h2 = (17 * 37) + this.range.hashCode();
                long bitsWeight = Double.doubleToLongBits(this.weight);
                h = (h2 * 37) + ((int) ((bitsWeight >>> 32) ^ bitsWeight));
                if (h != 0) {
                    this.hash = h;
                }
            }
            return h;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LanguageRange) {
                LanguageRange other = (LanguageRange) obj;
                if (this.range.equals(other.range) && this.weight == other.weight) {
                    return true;
                }
            }
            return Locale.$assertionsDisabled;
        }

        public String toString() {
            return this.weight == 1.0d ? this.range : this.range + ";q=" + this.weight;
        }
    }

    public static List<Locale> filter(List<LanguageRange> priorityList, Collection<Locale> locales, FilteringMode mode) {
        return LocaleMatcher.filter(priorityList, locales, mode);
    }

    public static List<Locale> filter(List<LanguageRange> priorityList, Collection<Locale> locales) {
        return filter(priorityList, locales, FilteringMode.AUTOSELECT_FILTERING);
    }

    public static List<String> filterTags(List<LanguageRange> priorityList, Collection<String> tags, FilteringMode mode) {
        return LocaleMatcher.filterTags(priorityList, tags, mode);
    }

    public static List<String> filterTags(List<LanguageRange> priorityList, Collection<String> tags) {
        return filterTags(priorityList, tags, FilteringMode.AUTOSELECT_FILTERING);
    }

    public static Locale lookup(List<LanguageRange> priorityList, Collection<Locale> locales) {
        return LocaleMatcher.lookup(priorityList, locales);
    }

    public static String lookupTag(List<LanguageRange> priorityList, Collection<String> tags) {
        return LocaleMatcher.lookupTag(priorityList, tags);
    }
}
