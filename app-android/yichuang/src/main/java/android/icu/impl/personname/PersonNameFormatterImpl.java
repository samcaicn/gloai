package android.icu.impl.personname;

import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.locale.LanguageTag;
import android.icu.impl.number.Padder;
import android.icu.lang.UScript;
import android.icu.text.PersonName;
import android.icu.text.PersonNameFormatter;
import android.icu.util.ULocale;
import android.icu.util.UResourceBundle;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class PersonNameFormatterImpl {
    static final Set<String> NON_DEFAULT_SCRIPTS = new HashSet(Arrays.asList("Hani", "Hira", "Kana"));
    private final boolean capitalizeSurname;
    private final PersonNameFormatter.DisplayOrder displayOrder;
    private final String foreignSpaceReplacement;
    private final PersonNameFormatter.Formality formality;
    private final Set<String> gnFirstLocales;
    private final PersonNamePattern[] gnFirstPatterns;
    private final String initialPattern;
    private final String initialSequencePattern;
    private final PersonNameFormatter.Length length;
    private final Locale locale;
    private final String nativeSpaceReplacement;
    private final Set<String> snFirstLocales;
    private final PersonNamePattern[] snFirstPatterns;
    private final PersonNameFormatter.Usage usage;

    public PersonNameFormatterImpl(Locale locale, PersonNameFormatter.Length length, PersonNameFormatter.Usage usage, PersonNameFormatter.Formality formality, PersonNameFormatter.DisplayOrder displayOrder, boolean surnameAllCaps) {
        this.length = length;
        this.usage = usage;
        this.formality = formality;
        this.displayOrder = displayOrder;
        this.capitalizeSurname = surnameAllCaps;
        ICUResourceBundle rb = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, locale);
        this.locale = locale;
        this.initialPattern = rb.getStringWithFallback("personNames/initialPattern/initial");
        this.initialSequencePattern = rb.getStringWithFallback("personNames/initialPattern/initialSequence");
        this.foreignSpaceReplacement = rb.getStringWithFallback("personNames/foreignSpaceReplacement");
        this.nativeSpaceReplacement = rb.getStringWithFallback("personNames/nativeSpaceReplacement");
        if (usage == PersonNameFormatter.Usage.MONOGRAM) {
            displayOrder = PersonNameFormatter.DisplayOrder.DEFAULT;
        } else if (displayOrder == PersonNameFormatter.DisplayOrder.SORTING) {
            usage = PersonNameFormatter.Usage.REFERRING;
        }
        String lengthStr = length != PersonNameFormatter.Length.DEFAULT ? length.toString().toLowerCase() : rb.getStringWithFallback("personNames/parameterDefault/length");
        String formalityStr = formality != PersonNameFormatter.Formality.DEFAULT ? formality.toString().toLowerCase() : rb.getStringWithFallback("personNames/parameterDefault/formality");
        String resourceNameBody = lengthStr + LanguageTag.SEP + usage.toString().toLowerCase() + LanguageTag.SEP + formalityStr;
        if (displayOrder != PersonNameFormatter.DisplayOrder.SORTING) {
            ICUResourceBundle gnFirstResource = rb.getWithFallback("personNames/namePattern/givenFirst-" + resourceNameBody);
            ICUResourceBundle snFirstResource = rb.getWithFallback("personNames/namePattern/surnameFirst-" + resourceNameBody);
            this.gnFirstPatterns = PersonNamePattern.makePatterns(asStringArray(gnFirstResource), this);
            this.snFirstPatterns = PersonNamePattern.makePatterns(asStringArray(snFirstResource), this);
            this.gnFirstLocales = new HashSet();
            Collections.addAll(this.gnFirstLocales, asStringArray(rb.getWithFallback("personNames/nameOrderLocales/givenFirst")));
            this.snFirstLocales = new HashSet();
            Collections.addAll(this.snFirstLocales, asStringArray(rb.getWithFallback("personNames/nameOrderLocales/surnameFirst")));
            return;
        }
        ICUResourceBundle patternResource = rb.getWithFallback("personNames/namePattern/sorting-" + resourceNameBody);
        this.gnFirstPatterns = PersonNamePattern.makePatterns(asStringArray(patternResource), this);
        this.snFirstPatterns = null;
        this.gnFirstLocales = null;
        this.snFirstLocales = null;
    }

    public PersonNameFormatterImpl(Locale locale, String[] gnFirstPatterns, String[] snFirstPatterns, String[] gnFirstLocales, String[] snFirstLocales) {
        this.length = PersonNameFormatter.Length.MEDIUM;
        this.usage = PersonNameFormatter.Usage.REFERRING;
        this.formality = PersonNameFormatter.Formality.FORMAL;
        this.displayOrder = PersonNameFormatter.DisplayOrder.DEFAULT;
        this.initialPattern = "{0}.";
        this.initialSequencePattern = "{0} {1}";
        this.capitalizeSurname = false;
        this.foreignSpaceReplacement = Padder.FALLBACK_PADDING_STRING;
        this.nativeSpaceReplacement = Padder.FALLBACK_PADDING_STRING;
        this.locale = locale;
        this.gnFirstPatterns = PersonNamePattern.makePatterns(gnFirstPatterns, this);
        this.snFirstPatterns = snFirstPatterns != null ? PersonNamePattern.makePatterns(snFirstPatterns, this) : null;
        if (gnFirstLocales != null) {
            this.gnFirstLocales = new HashSet();
            Collections.addAll(this.gnFirstLocales, gnFirstLocales);
        } else {
            this.gnFirstLocales = null;
        }
        if (snFirstLocales != null) {
            this.snFirstLocales = new HashSet();
            Collections.addAll(this.snFirstLocales, snFirstLocales);
        } else {
            this.snFirstLocales = null;
        }
    }

    public String toString() {
        return "PersonNameFormatter: " + this.displayOrder + LanguageTag.SEP + this.length + LanguageTag.SEP + this.usage + LanguageTag.SEP + this.formality + ", " + this.locale;
    }

    public String formatToString(PersonName name) {
        String result;
        Locale newFormattingLocale;
        Locale nameLocale = getNameLocale(name);
        String nameScript = getNameScript(name);
        if (!nameScriptMatchesLocale(nameScript, this.locale)) {
            if (formattingLocaleExists(nameLocale)) {
                newFormattingLocale = nameLocale;
            } else {
                newFormattingLocale = newLocaleWithScript(null, nameScript, nameLocale.getCountry());
            }
            PersonNameFormatterImpl nameLocaleFormatter = new PersonNameFormatterImpl(newFormattingLocale, this.length, this.usage, this.formality, this.displayOrder, this.capitalizeSurname);
            return nameLocaleFormatter.formatToString(name);
        }
        if (this.snFirstPatterns == null || nameIsGnFirst(name)) {
            result = getBestPattern(this.gnFirstPatterns, name).format(name);
        } else {
            result = getBestPattern(this.snFirstPatterns, name).format(name);
        }
        if (!this.nativeSpaceReplacement.equals(Padder.FALLBACK_PADDING_STRING) || !this.foreignSpaceReplacement.equals(Padder.FALLBACK_PADDING_STRING)) {
            if (localesMatch(nameLocale, this.locale)) {
                return result.replace(Padder.FALLBACK_PADDING_STRING, this.nativeSpaceReplacement);
            }
            return result.replace(Padder.FALLBACK_PADDING_STRING, this.foreignSpaceReplacement);
        }
        return result;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public PersonNameFormatter.Length getLength() {
        return this.length;
    }

    public PersonNameFormatter.Usage getUsage() {
        return this.usage;
    }

    public PersonNameFormatter.Formality getFormality() {
        return this.formality;
    }

    public PersonNameFormatter.DisplayOrder getDisplayOrder() {
        return this.displayOrder;
    }

    public boolean getSurnameAllCaps() {
        return this.capitalizeSurname;
    }

    public String getInitialPattern() {
        return this.initialPattern;
    }

    public String getInitialSequencePattern() {
        return this.initialSequencePattern;
    }

    public boolean shouldCapitalizeSurname() {
        return this.capitalizeSurname;
    }

    private String[] asStringArray(ICUResourceBundle resource) {
        if (resource.getType() == 0) {
            return new String[]{resource.getString()};
        }
        if (resource.getType() == 8) {
            return resource.getStringArray();
        }
        throw new IllegalStateException("Unsupported resource type " + resource.getType());
    }

    private boolean nameIsGnFirst(PersonName name) {
        if (this.displayOrder == PersonNameFormatter.DisplayOrder.FORCE_GIVEN_FIRST) {
            return true;
        }
        if (this.displayOrder == PersonNameFormatter.DisplayOrder.FORCE_SURNAME_FIRST) {
            return false;
        }
        if (name.getPreferredOrder() == PersonName.PreferredOrder.GIVEN_FIRST) {
            return true;
        }
        if (name.getPreferredOrder() == PersonName.PreferredOrder.SURNAME_FIRST) {
            return false;
        }
        Locale nameLocale = name.getNameLocale();
        if (nameLocale == null) {
            nameLocale = getNameLocale(name);
        }
        ULocale nameULocale = ULocale.forLocale(nameLocale);
        if (NON_DEFAULT_SCRIPTS.contains(nameULocale.getScript())) {
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(nameULocale);
            builder.setScript(null);
            nameULocale = ULocale.addLikelySubtags(builder.build());
        }
        String localeStr = nameULocale.getName();
        String languageCode = nameULocale.getLanguage();
        while (!this.gnFirstLocales.contains(localeStr)) {
            if (this.snFirstLocales.contains(localeStr)) {
                return false;
            }
            String undStr = localeStr.replaceAll("^" + languageCode, "und");
            if (this.gnFirstLocales.contains(undStr)) {
                return true;
            }
            if (this.snFirstLocales.contains(undStr)) {
                return false;
            }
            String parentLocaleStr = ICUResourceBundle.getParentLocaleID(localeStr, localeStr, ICUResourceBundle.OpenType.LOCALE_DEFAULT_ROOT);
            localeStr = parentLocaleStr != null ? parentLocaleStr : languageCode;
            if (localeStr == null) {
                return true;
            }
        }
        return true;
    }

    private PersonNamePattern getBestPattern(PersonNamePattern[] patterns, PersonName name) {
        if (patterns.length == 1) {
            return patterns[0];
        }
        int maxPopulatedFields = 0;
        int minEmptyFields = Integer.MAX_VALUE;
        PersonNamePattern bestPattern = null;
        for (PersonNamePattern pattern : patterns) {
            int populatedFields = pattern.numPopulatedFields(name);
            int emptyFields = pattern.numEmptyFields(name);
            if (populatedFields > maxPopulatedFields) {
                maxPopulatedFields = populatedFields;
                minEmptyFields = emptyFields;
                bestPattern = pattern;
            } else if (populatedFields == maxPopulatedFields && emptyFields < minEmptyFields) {
                minEmptyFields = emptyFields;
                bestPattern = pattern;
            }
        }
        return bestPattern;
    }

    private String getNameScript(PersonName name) {
        String givenName = name.getFieldValue(PersonName.NameField.SURNAME, Collections.emptySet());
        String surname = name.getFieldValue(PersonName.NameField.GIVEN, Collections.emptySet());
        String nameText = (surname != null ? surname : "") + (givenName != null ? givenName : "");
        int stringScript = 103;
        for (int i = 0; stringScript == 103 && i < nameText.length(); i++) {
            int c = nameText.codePointAt(i);
            int charScript = UScript.getScript(c);
            if (charScript != 0 && charScript != 1 && charScript != 103) {
                stringScript = charScript;
            }
        }
        return UScript.getShortName(stringScript);
    }

    private Locale newLocaleWithScript(Locale oldLocale, String scriptCode, String regionCode) {
        Locale workingLocale;
        String localeScript;
        if (scriptCode.equals("Zzzz")) {
            return oldLocale;
        }
        Locale.Builder builder = new Locale.Builder();
        if (oldLocale != null) {
            workingLocale = oldLocale;
            builder.setLocale(oldLocale);
            localeScript = ULocale.addLikelySubtags(ULocale.forLocale(oldLocale)).getScript();
        } else {
            ULocale tmpLocale = ULocale.addLikelySubtags(new ULocale("und_" + scriptCode));
            builder.setLanguage(tmpLocale.getLanguage());
            Locale workingLocale2 = ULocale.addLikelySubtags(new ULocale(tmpLocale.getLanguage())).toLocale();
            String localeScript2 = workingLocale2.getScript();
            if (regionCode != null) {
                builder.setRegion(regionCode);
            }
            workingLocale = workingLocale2;
            localeScript = localeScript2;
        }
        if (!scriptCode.equals(localeScript) && nameScriptMatchesLocale(scriptCode, workingLocale)) {
            scriptCode = localeScript;
        }
        builder.setScript(scriptCode);
        return builder.build();
    }

    private Locale getNameLocale(PersonName name) {
        return newLocaleWithScript(name.getNameLocale(), getNameScript(name), null);
    }

    private boolean nameScriptMatchesLocale(String nameScriptID, Locale formatterLocale) {
        if (nameScriptID.equals("Zzzz")) {
            return true;
        }
        int[] localeScripts = UScript.getCode(formatterLocale);
        int nameScript = UScript.getCodeFromName(nameScriptID);
        for (int localeScript : localeScripts) {
            if (localeScript == nameScript || ((localeScript == 73 && nameScript == 17) || (localeScript == 74 && nameScript == 17))) {
                return true;
            }
        }
        return false;
    }

    private boolean formattingLocaleExists(Locale formattingLocale) {
        String formattingLanguage = formattingLocale.getLanguage();
        ICUResourceBundle mainRB = ICUResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, ULocale.forLocale(formattingLocale), ICUResourceBundle.OpenType.LOCALE_DEFAULT_ROOT);
        if (!mainRB.getULocale().getLanguage().equals(formattingLanguage)) {
            return false;
        }
        ICUResourceBundle gnFirstResource = mainRB.getWithFallback("personNames/nameOrderLocales/givenFirst");
        ICUResourceBundle snFirstResource = mainRB.getWithFallback("personNames/nameOrderLocales/surnameFirst");
        return gnFirstResource.getULocale().getLanguage().equals(formattingLanguage) || snFirstResource.getULocale().getLanguage().equals(formattingLanguage);
    }

    private boolean localesMatch(Locale nameLocale, Locale formatterLocale) {
        String nameLanguage = nameLocale.getLanguage();
        String formatterLanguage = formatterLocale.getLanguage();
        if (nameLanguage.equals(formatterLanguage)) {
            return true;
        }
        if (nameLanguage.equals("ja") || nameLanguage.equals("zh")) {
            return formatterLanguage.equals("ja") || formatterLanguage.equals("zh");
        }
        return false;
    }
}
