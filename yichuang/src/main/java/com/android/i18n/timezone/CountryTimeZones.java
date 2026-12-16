package com.android.i18n.timezone;

import android.icu.impl.PatternTokenizer;
import android.icu.util.TimeZone;
import com.android.i18n.util.Log;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class CountryTimeZones {
    private final String countryIso;
    private TimeZone defaultTimeZone;
    private final boolean defaultTimeZoneBoosted;
    private final String defaultTimeZoneId;
    private final boolean everUsesUtc;
    private final List<TimeZoneMapping> timeZoneMappings;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class TimeZoneMapping {
        private final List<String> alternativeIds;
        private final Long notUsedAfter;
        private final boolean shownInPicker;
        private TimeZone timeZone;
        private final String timeZoneId;

        /* JADX INFO: Access modifiers changed from: package-private */
        public TimeZoneMapping(String timeZoneId, boolean shownInPicker, Long notUsedAfter, List<String> alternativeIds) {
            this.timeZoneId = (String) Objects.requireNonNull(timeZoneId);
            this.shownInPicker = shownInPicker;
            this.notUsedAfter = notUsedAfter;
            this.alternativeIds = Collections.unmodifiableList(new ArrayList(alternativeIds));
        }

        public String getTimeZoneId() {
            return this.timeZoneId;
        }

        public boolean isShownInPickerAt(Instant time) {
            return this.shownInPicker && (this.notUsedAfter == null || this.notUsedAfter.longValue() >= time.toEpochMilli());
        }

        public List<String> getAlternativeIds() {
            return this.alternativeIds;
        }

        public TimeZone getTimeZone() {
            synchronized (this) {
                if (this.timeZone == null) {
                    TimeZone tz = TimeZone.getFrozenTimeZone(this.timeZoneId);
                    this.timeZone = tz;
                    if (TimeZone.UNKNOWN_ZONE_ID.equals(this.timeZone.getID())) {
                        throw new IllegalStateException("Invalid zone in TimeZoneMapping: " + this);
                    }
                }
            }
            if (TimeZone.UNKNOWN_ZONE_ID.equals(this.timeZone.getID())) {
                return null;
            }
            return this.timeZone;
        }

        boolean isEffectiveAt(long whenMillis) {
            return this.notUsedAfter == null || whenMillis <= this.notUsedAfter.longValue();
        }

        public static TimeZoneMapping createForTests(String timeZoneId, boolean showInPicker, Long notUsedAfter, List<String> alternativeIds) {
            return new TimeZoneMapping(timeZoneId, showInPicker, notUsedAfter, alternativeIds);
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            TimeZoneMapping that = (TimeZoneMapping) o;
            if (this.shownInPicker == that.shownInPicker && Objects.equals(this.timeZoneId, that.timeZoneId) && Objects.equals(this.notUsedAfter, that.notUsedAfter) && Objects.equals(this.alternativeIds, that.alternativeIds)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.timeZoneId, Boolean.valueOf(this.shownInPicker), this.notUsedAfter, this.alternativeIds);
        }

        public String toString() {
            return "TimeZoneMapping{timeZoneId='" + this.timeZoneId + PatternTokenizer.SINGLE_QUOTE + ", shownInPicker=" + this.shownInPicker + ", notUsedAfter=" + this.notUsedAfter + ", alternativeIds=" + this.alternativeIds + '}';
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static boolean containsTimeZoneId(List<TimeZoneMapping> timeZoneMappings, String timeZoneId) {
            for (TimeZoneMapping timeZoneMapping : timeZoneMappings) {
                if (timeZoneMapping.timeZoneId.equals(timeZoneId)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class OffsetResult {
        private final boolean isOnlyMatch;
        private final TimeZone timeZone;

        public OffsetResult(TimeZone timeZone, boolean isOnlyMatch) {
            this.timeZone = (TimeZone) Objects.requireNonNull(timeZone);
            this.isOnlyMatch = isOnlyMatch;
        }

        public TimeZone getTimeZone() {
            return this.timeZone;
        }

        public boolean isOnlyMatch() {
            return this.isOnlyMatch;
        }

        public String toString() {
            return "OffsetResult{timeZone(ID)='" + this.timeZone.getID() + PatternTokenizer.SINGLE_QUOTE + ", isOnlyMatch=" + this.isOnlyMatch + '}';
        }
    }

    private CountryTimeZones(String countryIso, String defaultTimeZoneId, boolean defaultTimeZoneBoosted, boolean everUsesUtc, List<TimeZoneMapping> timeZoneMappings) {
        this.countryIso = (String) Objects.requireNonNull(countryIso);
        this.defaultTimeZoneId = defaultTimeZoneId;
        this.defaultTimeZoneBoosted = defaultTimeZoneBoosted;
        this.everUsesUtc = everUsesUtc;
        this.timeZoneMappings = Collections.unmodifiableList(new ArrayList(timeZoneMappings));
    }

    public static CountryTimeZones createValidated(String countryIso, String defaultTimeZoneId, boolean defaultTimeZoneBoosted, boolean everUsesUtc, List<TimeZoneMapping> timeZoneMappings, String debugInfo) {
        String defaultTimeZoneId2 = defaultTimeZoneId;
        String[] validTimeZoneIdsArray = ZoneInfoDb.getInstance().getAvailableIDs();
        HashSet<String> validTimeZoneIdsSet = new HashSet<>(Arrays.asList(validTimeZoneIdsArray));
        List<TimeZoneMapping> validCountryTimeZoneMappings = new ArrayList<>();
        for (TimeZoneMapping timeZoneMapping : timeZoneMappings) {
            String timeZoneId = timeZoneMapping.timeZoneId;
            if (!validTimeZoneIdsSet.contains(timeZoneId)) {
                Log.w("Skipping invalid zone: " + timeZoneId + " at " + debugInfo);
            } else {
                validCountryTimeZoneMappings.add(timeZoneMapping);
            }
        }
        if (!validTimeZoneIdsSet.contains(defaultTimeZoneId)) {
            Log.w("Invalid default time zone ID: " + defaultTimeZoneId + " at " + debugInfo);
            defaultTimeZoneId2 = null;
        }
        String normalizedCountryIso = normalizeCountryIso(countryIso);
        return new CountryTimeZones(normalizedCountryIso, defaultTimeZoneId2, defaultTimeZoneBoosted, everUsesUtc, validCountryTimeZoneMappings);
    }

    public String getCountryIso() {
        return this.countryIso;
    }

    public boolean matchesCountryCode(String countryIso) {
        return this.countryIso.equals(normalizeCountryIso(countryIso));
    }

    public String getDefaultTimeZoneId() {
        return this.defaultTimeZoneId;
    }

    public synchronized TimeZone getDefaultTimeZone() {
        TimeZone timeZone;
        if (this.defaultTimeZone == null) {
            if (this.defaultTimeZoneId == null) {
                timeZone = TimeZone.UNKNOWN_ZONE;
            } else {
                timeZone = TimeZone.getFrozenTimeZone(this.defaultTimeZoneId);
            }
            this.defaultTimeZone = timeZone;
        }
        return TimeZone.UNKNOWN_ZONE_ID.equals(this.defaultTimeZone.getID()) ? null : this.defaultTimeZone;
    }

    public boolean isDefaultTimeZoneBoosted() {
        return this.defaultTimeZoneBoosted;
    }

    public List<TimeZoneMapping> getTimeZoneMappings() {
        return this.timeZoneMappings;
    }

    public boolean hasUtcZone(long whenMillis) {
        if (!this.everUsesUtc) {
            return false;
        }
        for (TimeZoneMapping timeZoneMapping : getEffectiveTimeZoneMappingsAt(whenMillis)) {
            TimeZone timeZone = timeZoneMapping.getTimeZone();
            if (timeZone != null && timeZone.getOffset(whenMillis) == 0) {
                return true;
            }
        }
        return false;
    }

    public OffsetResult lookupByOffsetWithBias(long whenMillis, TimeZone bias, int totalOffsetMillis, boolean isDst) {
        return lookupByOffsetWithBiasInternal(whenMillis, bias, totalOffsetMillis, Boolean.valueOf(isDst));
    }

    public OffsetResult lookupByOffsetWithBias(long whenMillis, TimeZone bias, int totalOffsetMillis) {
        return lookupByOffsetWithBiasInternal(whenMillis, bias, totalOffsetMillis, null);
    }

    public List<TimeZoneMapping> getEffectiveTimeZoneMappingsAt(long whenMillis) {
        ArrayList<TimeZoneMapping> filteredList = new ArrayList<>(this.timeZoneMappings.size());
        for (TimeZoneMapping timeZoneMapping : this.timeZoneMappings) {
            if (timeZoneMapping.isEffectiveAt(whenMillis)) {
                filteredList.add(timeZoneMapping);
            }
        }
        return Collections.unmodifiableList(filteredList);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CountryTimeZones that = (CountryTimeZones) o;
        if (this.defaultTimeZoneBoosted == that.defaultTimeZoneBoosted && this.everUsesUtc == that.everUsesUtc && this.countryIso.equals(that.countryIso) && Objects.equals(this.defaultTimeZoneId, that.defaultTimeZoneId) && this.timeZoneMappings.equals(that.timeZoneMappings)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.countryIso, this.defaultTimeZoneId, Boolean.valueOf(this.defaultTimeZoneBoosted), this.timeZoneMappings, Boolean.valueOf(this.everUsesUtc));
    }

    public String toString() {
        return "CountryTimeZones{countryIso='" + this.countryIso + PatternTokenizer.SINGLE_QUOTE + ", defaultTimeZoneId='" + this.defaultTimeZoneId + PatternTokenizer.SINGLE_QUOTE + ", defaultTimeZoneBoosted=" + this.defaultTimeZoneBoosted + ", timeZoneMappings=" + this.timeZoneMappings + ", everUsesUtc=" + this.everUsesUtc + '}';
    }

    private OffsetResult lookupByOffsetWithBiasInternal(long whenMillis, TimeZone bias, int totalOffsetMillis, Boolean isDst) {
        List<TimeZoneMapping> timeZoneMappings = getEffectiveTimeZoneMappingsAt(whenMillis);
        if (timeZoneMappings.isEmpty()) {
            return null;
        }
        TimeZone firstMatch = null;
        boolean biasMatched = false;
        boolean oneMatch = true;
        for (TimeZoneMapping timeZoneMapping : timeZoneMappings) {
            TimeZone match = timeZoneMapping.getTimeZone();
            if (match != null && offsetMatchesAtTime(whenMillis, match, totalOffsetMillis, isDst)) {
                if (firstMatch == null) {
                    firstMatch = match;
                } else {
                    oneMatch = false;
                }
                if (bias != null && match.getID().equals(bias.getID())) {
                    biasMatched = true;
                }
                if (firstMatch == null) {
                    continue;
                } else if (!oneMatch) {
                    if (bias == null || biasMatched) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (firstMatch == null) {
            return null;
        }
        TimeZone toReturn = biasMatched ? bias : firstMatch;
        return new OffsetResult(toReturn, oneMatch);
    }

    private static boolean offsetMatchesAtTime(long whenMillis, TimeZone timeZone, int totalOffsetMillis, Boolean isDst) {
        int[] offsets = new int[2];
        timeZone.getOffset(whenMillis, false, offsets);
        if (totalOffsetMillis != offsets[0] + offsets[1]) {
            return false;
        }
        if (isDst != null) {
            if (isDst.booleanValue() != (offsets[1] != 0)) {
                return false;
            }
        }
        return true;
    }

    private static String normalizeCountryIso(String countryIso) {
        return countryIso.toLowerCase(Locale.US);
    }
}
