package android.icu.impl;

import android.icu.impl.locale.BaseLocale;
import android.icu.impl.number.range.StandardPluralRanges;
import android.icu.text.PluralRules;
import android.icu.util.ULocale;
import android.icu.util.UResourceBundle;
import java.text.ParseException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class PluralRulesLoader extends PluralRules.Factory {
    public static final PluralRulesLoader loader = new PluralRulesLoader();
    private Map<String, String> localeIdToCardinalRulesId;
    private Map<String, String> localeIdToOrdinalRulesId;
    private final Map<String, PluralRules> pluralRulesCache = new HashMap();
    private Map<String, ULocale> rulesIdToEquivalentULocale;

    private PluralRulesLoader() {
    }

    @Override // android.icu.text.PluralRules.Factory
    public ULocale[] getAvailableULocales() {
        Set<String> keys = getLocaleIdToRulesIdMap(PluralRules.PluralType.CARDINAL).keySet();
        Set<ULocale> locales = new LinkedHashSet<>(keys.size());
        Iterator<String> iter = keys.iterator();
        while (iter.hasNext()) {
            locales.add(ULocale.createCanonical(iter.next()));
        }
        return (ULocale[]) locales.toArray(new ULocale[0]);
    }

    @Override // android.icu.text.PluralRules.Factory
    public ULocale getFunctionalEquivalent(ULocale locale, boolean[] isAvailable) {
        if (isAvailable != null && isAvailable.length > 0) {
            String localeId = ULocale.canonicalize(locale.getBaseName());
            Map<String, String> idMap = getLocaleIdToRulesIdMap(PluralRules.PluralType.CARDINAL);
            isAvailable[0] = idMap.containsKey(localeId);
        }
        String rulesId = getRulesIdForLocale(locale, PluralRules.PluralType.CARDINAL);
        if (rulesId == null || rulesId.trim().length() == 0) {
            return ULocale.ROOT;
        }
        ULocale result = getRulesIdToEquivalentULocaleMap().get(rulesId);
        if (result == null) {
            return ULocale.ROOT;
        }
        return result;
    }

    private Map<String, String> getLocaleIdToRulesIdMap(PluralRules.PluralType type) {
        checkBuildRulesIdMaps();
        return type == PluralRules.PluralType.CARDINAL ? this.localeIdToCardinalRulesId : this.localeIdToOrdinalRulesId;
    }

    private Map<String, ULocale> getRulesIdToEquivalentULocaleMap() {
        checkBuildRulesIdMaps();
        return this.rulesIdToEquivalentULocale;
    }

    private void checkBuildRulesIdMaps() {
        boolean haveMap;
        Map<String, String> tempLocaleIdToCardinalRulesId;
        Map<String, String> tempLocaleIdToOrdinalRulesId;
        Map<String, ULocale> tempRulesIdToEquivalentULocale;
        synchronized (this) {
            haveMap = this.localeIdToCardinalRulesId != null;
        }
        if (!haveMap) {
            try {
                UResourceBundle pluralb = getPluralBundle();
                UResourceBundle localeb = pluralb.get("locales");
                tempLocaleIdToCardinalRulesId = new TreeMap<>();
                tempRulesIdToEquivalentULocale = new HashMap<>();
                for (int i = 0; i < localeb.getSize(); i++) {
                    UResourceBundle b = localeb.get(i);
                    String id = b.getKey();
                    String value = b.getString().intern();
                    tempLocaleIdToCardinalRulesId.put(id, value);
                    if (!tempRulesIdToEquivalentULocale.containsKey(value)) {
                        tempRulesIdToEquivalentULocale.put(value, new ULocale(id));
                    }
                }
                UResourceBundle localeb2 = pluralb.get("locales_ordinals");
                tempLocaleIdToOrdinalRulesId = new TreeMap<>();
                for (int i2 = 0; i2 < localeb2.getSize(); i2++) {
                    UResourceBundle b2 = localeb2.get(i2);
                    tempLocaleIdToOrdinalRulesId.put(b2.getKey(), b2.getString().intern());
                }
            } catch (MissingResourceException e) {
                tempLocaleIdToCardinalRulesId = Collections.emptyMap();
                tempLocaleIdToOrdinalRulesId = Collections.emptyMap();
                tempRulesIdToEquivalentULocale = Collections.emptyMap();
            }
            synchronized (this) {
                if (this.localeIdToCardinalRulesId == null) {
                    this.localeIdToCardinalRulesId = tempLocaleIdToCardinalRulesId;
                    this.localeIdToOrdinalRulesId = tempLocaleIdToOrdinalRulesId;
                    this.rulesIdToEquivalentULocale = tempRulesIdToEquivalentULocale;
                }
            }
        }
    }

    public String getRulesIdForLocale(ULocale locale, PluralRules.PluralType type) {
        String rulesId;
        int ix;
        Map<String, String> idMap = getLocaleIdToRulesIdMap(type);
        String localeId = ULocale.canonicalize(locale.getBaseName());
        while (true) {
            rulesId = idMap.get(localeId);
            if (rulesId != null || (ix = localeId.lastIndexOf(BaseLocale.SEP)) == -1) {
                break;
            }
            localeId = localeId.substring(0, ix);
        }
        return rulesId;
    }

    public PluralRules getOrCreateRulesForLocale(ULocale locale, PluralRules.PluralType type) {
        boolean hasRules;
        String rulesId = getRulesIdForLocale(locale, type);
        if (rulesId == null || rulesId.trim().length() == 0) {
            return null;
        }
        String rangesId = StandardPluralRanges.getSetForLocale(locale);
        String cacheKey = rulesId + "/" + rangesId;
        PluralRules rules = null;
        synchronized (this.pluralRulesCache) {
            hasRules = this.pluralRulesCache.containsKey(cacheKey);
            if (hasRules) {
                rules = this.pluralRulesCache.get(cacheKey);
            }
        }
        if (!hasRules) {
            try {
                UResourceBundle pluralb = getPluralBundle();
                UResourceBundle rulesb = pluralb.get("rules");
                UResourceBundle setb = rulesb.get(rulesId);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < setb.getSize(); i++) {
                    UResourceBundle b = setb.get(i);
                    if (i > 0) {
                        sb.append("; ");
                    }
                    sb.append(b.getKey());
                    sb.append(": ");
                    sb.append(b.getString());
                }
                StandardPluralRanges ranges = StandardPluralRanges.forSet(rangesId);
                rules = PluralRules.newInternal(sb.toString(), ranges);
            } catch (ParseException e) {
            } catch (MissingResourceException e2) {
            }
            synchronized (this.pluralRulesCache) {
                if (this.pluralRulesCache.containsKey(cacheKey)) {
                    rules = this.pluralRulesCache.get(cacheKey);
                } else {
                    this.pluralRulesCache.put(cacheKey, rules);
                }
            }
        }
        return rules;
    }

    public UResourceBundle getPluralBundle() throws MissingResourceException {
        return ICUResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "plurals", ICUResourceBundle.ICU_DATA_CLASS_LOADER, true);
    }

    @Override // android.icu.text.PluralRules.Factory
    public PluralRules forLocale(ULocale locale, PluralRules.PluralType type) {
        PluralRules rules = getOrCreateRulesForLocale(locale, type);
        if (rules == null) {
            return PluralRules.DEFAULT;
        }
        return rules;
    }

    @Override // android.icu.text.PluralRules.Factory
    public boolean hasOverride(ULocale locale) {
        return false;
    }
}
