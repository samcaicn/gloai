package com.android.i18n.timezone;

import com.android.i18n.timezone.CountryTimeZones;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class CountryZonesFinder {
    private final List<CountryTimeZones> countryTimeZonesList;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CountryZonesFinder(List<CountryTimeZones> countryTimeZonesList) {
        this.countryTimeZonesList = new ArrayList(countryTimeZonesList);
    }

    public static CountryZonesFinder createForTests(List<CountryTimeZones> countryTimeZonesList) {
        return new CountryZonesFinder(countryTimeZonesList);
    }

    public List<String> lookupAllCountryIsoCodes() {
        List<String> isoCodes = new ArrayList<>(this.countryTimeZonesList.size());
        for (CountryTimeZones countryTimeZones : this.countryTimeZonesList) {
            isoCodes.add(countryTimeZones.getCountryIso());
        }
        return Collections.unmodifiableList(isoCodes);
    }

    public List<CountryTimeZones> lookupCountryTimeZonesForZoneId(String zoneId) {
        List<CountryTimeZones> matches = new ArrayList<>(2);
        for (CountryTimeZones countryTimeZones : this.countryTimeZonesList) {
            boolean match = false;
            List<CountryTimeZones.TimeZoneMapping> countryTimeZoneMappings = countryTimeZones.getTimeZoneMappings();
            for (CountryTimeZones.TimeZoneMapping timeZoneMapping : countryTimeZoneMappings) {
                if (timeZoneMapping.getTimeZoneId().equals(zoneId) || timeZoneMapping.getAlternativeIds().contains(zoneId)) {
                    match = true;
                    break;
                }
            }
            if (match) {
                matches.add(countryTimeZones);
            }
        }
        return Collections.unmodifiableList(matches);
    }

    public CountryTimeZones lookupCountryTimeZones(String countryIso) {
        String normalizedCountryIso = XmlUtils.normalizeCountryIso(countryIso);
        for (CountryTimeZones countryTimeZones : this.countryTimeZonesList) {
            if (countryTimeZones.getCountryIso().equals(normalizedCountryIso)) {
                return countryTimeZones;
            }
        }
        return null;
    }

    public String findCanonicalTimeZoneId(String timeZoneId) {
        for (CountryTimeZones countryTimeZones : this.countryTimeZonesList) {
            List<CountryTimeZones.TimeZoneMapping> countryTimeZoneMappings = countryTimeZones.getTimeZoneMappings();
            for (CountryTimeZones.TimeZoneMapping timeZoneMapping : countryTimeZoneMappings) {
                if (timeZoneMapping.getTimeZoneId().equals(timeZoneId) || timeZoneMapping.getAlternativeIds().contains(timeZoneId)) {
                    return timeZoneMapping.getTimeZoneId();
                }
            }
        }
        return null;
    }
}
