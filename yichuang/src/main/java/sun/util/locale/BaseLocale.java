package sun.util.locale;

import android.compat.Compatibility;
import dalvik.system.VMRuntime;
import java.lang.ref.SoftReference;
import java.util.StringJoiner;
import sun.security.x509.PolicyInformation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class BaseLocale {
    public static final byte CANADA = 16;
    public static final byte CANADA_FRENCH = 17;
    public static final byte CHINESE = 6;
    public static final byte ENGLISH = 0;
    public static final byte FRANCE = 9;
    public static final byte FRENCH = 1;
    public static final byte GERMAN = 2;
    public static final byte GERMANY = 10;
    public static final byte ITALIAN = 3;
    public static final byte ITALY = 11;
    public static final byte JAPAN = 12;
    public static final byte JAPANESE = 4;
    public static final byte KOREA = 13;
    public static final byte KOREAN = 5;
    public static final byte NUM_CONSTANTS = 19;
    public static final byte ROOT = 18;
    public static final String SEP = "_";
    public static final byte SIMPLIFIED_CHINESE = 7;
    public static final byte TRADITIONAL_CHINESE = 8;
    public static final byte UK = 14;
    public static final byte US = 15;
    public static final long USE_NEW_ISO_LOCALE_CODES = 291868760;
    public static BaseLocale[] constantBaseLocales;
    private volatile int hash;
    private final String language;
    private final String region;
    private final String script;
    private final String variant;

    static {
        if (constantBaseLocales == null) {
            BaseLocale[] baseLocales = {createInstance("en", String.EMPTY), createInstance("fr", String.EMPTY), createInstance("de", String.EMPTY), createInstance("it", String.EMPTY), createInstance("ja", String.EMPTY), createInstance("ko", String.EMPTY), createInstance("zh", String.EMPTY), createInstance("zh", "CN"), createInstance("zh", "TW"), createInstance("fr", "FR"), createInstance("de", "DE"), createInstance("it", "IT"), createInstance("ja", "JP"), createInstance("ko", "KR"), createInstance("en", "GB"), createInstance("en", "US"), createInstance("en", "CA"), createInstance("fr", "CA"), createInstance(String.EMPTY, String.EMPTY)};
            constantBaseLocales = baseLocales;
        }
    }

    private static boolean useOldIsoCodes() {
        return VMRuntime.getSdkVersion() < 35 || !Compatibility.isChangeEnabled(USE_NEW_ISO_LOCALE_CODES);
    }

    private BaseLocale(String language, String script, String region, String variant, boolean normalize) {
        if (normalize) {
            this.language = LocaleUtils.toLowerString(language).intern();
            this.script = LocaleUtils.toTitleString(script).intern();
            this.region = LocaleUtils.toUpperString(region).intern();
            this.variant = variant.intern();
            return;
        }
        this.language = language;
        this.script = script;
        this.region = region;
        this.variant = variant;
    }

    private static BaseLocale createInstance(String language, String region) {
        return new BaseLocale(language, String.EMPTY, region, String.EMPTY, false);
    }

    public static BaseLocale getInstance(String language, String script, String region, String variant) {
        if (script == null) {
            script = String.EMPTY;
        }
        if (region == null) {
            region = String.EMPTY;
        }
        if (language == null) {
            language = null;
        }
        if (variant == null) {
            variant = String.EMPTY;
        }
        String language2 = LocaleUtils.toLowerString(language);
        String region2 = LocaleUtils.toUpperString(region);
        if (script.isEmpty() && variant.isEmpty()) {
            for (BaseLocale baseLocale : constantBaseLocales) {
                if (baseLocale.getLanguage().equals(language2) && baseLocale.getRegion().equals(region2)) {
                    return baseLocale;
                }
            }
        }
        if (!language2.isEmpty()) {
            language2 = convertOldISOCodes(language2);
        }
        Key key = new Key(language2, script, region2, variant, false);
        return Cache.CACHE.get(key);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String convertOldISOCodes(String language) {
        char c;
        switch (language.hashCode()) {
            case 3325:
                if (language.equals("he")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 3355:
                if (language.equals(PolicyInformation.ID)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3365:
                if (language.equals("in")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 3374:
                if (language.equals("iw")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3391:
                if (language.equals("ji")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 3856:
                if (language.equals("yi")) {
                    c = 4;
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
                return useOldIsoCodes() ? "iw" : "he";
            case 2:
            case 3:
                return useOldIsoCodes() ? "in" : PolicyInformation.ID;
            case 4:
            case 5:
                return useOldIsoCodes() ? "ji" : "yi";
            default:
                return language;
        }
    }

    public String getLanguage() {
        return this.language;
    }

    public String getScript() {
        return this.script;
    }

    public String getRegion() {
        return this.region;
    }

    public String getVariant() {
        return this.variant;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseLocale)) {
            return false;
        }
        BaseLocale other = (BaseLocale) obj;
        return this.language == other.language && this.script == other.script && this.region == other.region && this.variant == other.variant;
    }

    public String toString() {
        StringJoiner sj = new StringJoiner(", ");
        if (!this.language.isEmpty()) {
            sj.add("language=" + this.language);
        }
        if (!this.script.isEmpty()) {
            sj.add("script=" + this.script);
        }
        if (!this.region.isEmpty()) {
            sj.add("region=" + this.region);
        }
        if (!this.variant.isEmpty()) {
            sj.add("variant=" + this.variant);
        }
        return sj.toString();
    }

    public int hashCode() {
        int h = this.hash;
        if (h == 0 && (h = (((((this.language.hashCode() * 31) + this.script.hashCode()) * 31) + this.region.hashCode()) * 31) + this.variant.hashCode()) != 0) {
            this.hash = h;
        }
        return h;
    }

    public static void cleanCache() {
        Cache.CACHE.cleanStaleEntries();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Key {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final int hash;
        private BaseLocale holder;
        private final SoftReference<BaseLocale> holderRef;
        private final boolean normalized;

        public Key(String language, String script, String region, String variant, boolean normalize) {
            BaseLocale locale = new BaseLocale(language, script, region, variant, normalize);
            this.normalized = normalize;
            if (this.normalized) {
                this.holderRef = new SoftReference<>(locale);
                this.holder = locale;
            } else {
                this.holderRef = null;
                this.holder = locale;
            }
            this.hash = hashCode(locale);
        }

        public int hashCode() {
            return this.hash;
        }

        private int hashCode(BaseLocale locale) {
            int h = 0;
            String lang = locale.getLanguage();
            int len = lang.length();
            for (int i = 0; i < len; i++) {
                h = (h * 31) + LocaleUtils.toLower(lang.charAt(i));
            }
            String scrt = locale.getScript();
            int len2 = scrt.length();
            for (int i2 = 0; i2 < len2; i2++) {
                h = (h * 31) + LocaleUtils.toLower(scrt.charAt(i2));
            }
            String regn = locale.getRegion();
            int len3 = regn.length();
            for (int i3 = 0; i3 < len3; i3++) {
                h = (h * 31) + LocaleUtils.toLower(regn.charAt(i3));
            }
            String vart = locale.getVariant();
            int len4 = vart.length();
            for (int i4 = 0; i4 < len4; i4++) {
                h = (h * 31) + vart.charAt(i4);
            }
            return h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public BaseLocale getBaseLocale() {
            BaseLocale baseLocale = this.holder;
            if (baseLocale != null) {
                return baseLocale;
            }
            return this.holderRef.get();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof Key) && this.hash == ((Key) obj).hash) {
                BaseLocale other = ((Key) obj).getBaseLocale();
                BaseLocale locale = getBaseLocale();
                if (other != null && locale != null && LocaleUtils.caseIgnoreMatch(other.getLanguage(), locale.getLanguage()) && LocaleUtils.caseIgnoreMatch(other.getScript(), locale.getScript()) && LocaleUtils.caseIgnoreMatch(other.getRegion(), locale.getRegion()) && other.getVariant().equals(locale.getVariant())) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public static Key normalize(Key key) {
            if (key.normalized) {
                return key;
            }
            BaseLocale locale = key.holder;
            return new Key(locale.getLanguage(), locale.getScript(), locale.getRegion(), locale.getVariant(), true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void softenReferenceIfNormalized() {
            if (this.normalized) {
                this.holder = null;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Cache extends LocaleObjectCache<Key, BaseLocale> {
        private static final Cache CACHE = new Cache();

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // sun.util.locale.LocaleObjectCache
        public Key normalizeKey(Key key) {
            return Key.normalize(key);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // sun.util.locale.LocaleObjectCache
        public BaseLocale createObject(Key key) {
            Key key2 = Key.normalize(key);
            BaseLocale baseLocale = key2.getBaseLocale();
            key2.softenReferenceIfNormalized();
            return baseLocale;
        }
    }
}
