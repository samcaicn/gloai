package com.android.icu.text;

import android.icu.impl.units.UnitsData;
import android.icu.text.TimeZoneNames;
import android.icu.util.TimeZone;
import android.icu.util.ULocale;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ExtendedTimeZoneNames {
    private static final Set<TimeZoneNames.NameType> DST_NAME_TYPES = Collections.unmodifiableSet(EnumSet.of(TimeZoneNames.NameType.LONG_DAYLIGHT, TimeZoneNames.NameType.SHORT_DAYLIGHT));
    private static final EnumSet<TimeZoneNames.NameType> STANDARD_AND_DST_TYPES = EnumSet.of(TimeZoneNames.NameType.SHORT_STANDARD, TimeZoneNames.NameType.LONG_STANDARD, TimeZoneNames.NameType.SHORT_DAYLIGHT, TimeZoneNames.NameType.LONG_DAYLIGHT);
    private final ULocale locale;
    private final TimeZoneNames timeZoneNames;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Match {
        private final boolean isDst;
        private final int matchLength;
        private final String tzId;

        private Match(int matchLength, String tzId, boolean isDst) {
            this.matchLength = matchLength;
            this.tzId = tzId;
            this.isDst = isDst;
        }

        public int getMatchLength() {
            return this.matchLength;
        }

        public String getTzId() {
            return this.tzId;
        }

        public boolean isDst() {
            return this.isDst;
        }
    }

    private ExtendedTimeZoneNames(ULocale locale) {
        this.locale = locale;
        this.timeZoneNames = TimeZoneNames.getInstance(locale);
    }

    public static ExtendedTimeZoneNames getInstance(ULocale locale) {
        return new ExtendedTimeZoneNames(locale);
    }

    public TimeZoneNames getTimeZoneNames() {
        return this.timeZoneNames;
    }

    public Match matchName(CharSequence text, int start, String currentTzId) {
        String timeZoneId;
        String currentTzId2 = TimeZone.getCanonicalID(currentTzId);
        Collection<TimeZoneNames.MatchInfo> matchedInfos = this.timeZoneNames.find(text, start, STANDARD_AND_DST_TYPES);
        if (matchedInfos.isEmpty()) {
            return null;
        }
        List<TimeZoneNames.MatchInfo> maxLengthMatchInfos = new ArrayList<>();
        int maxMatchedInfoLength = 0;
        for (TimeZoneNames.MatchInfo matchInfo : matchedInfos) {
            if (matchInfo.matchLength() > maxMatchedInfoLength) {
                maxMatchedInfoLength = matchInfo.matchLength();
                maxLengthMatchInfos.clear();
            }
            if (matchInfo.matchLength() >= maxMatchedInfoLength) {
                maxLengthMatchInfos.add(matchInfo);
            }
        }
        Set<String> metaZonesInCurrentZone = this.timeZoneNames.getAvailableMetaZoneIDs(currentTzId2);
        TimeZoneNames.MatchInfo tzMatchInfo = null;
        for (TimeZoneNames.MatchInfo matchInfo2 : maxLengthMatchInfos) {
            if (matchInfo2.tzID() != null && matchInfo2.tzID().equals(currentTzId2)) {
                return matchedTimeZone(matchInfo2.tzID(), matchInfo2);
            }
            if (matchInfo2.mzID() != null && metaZonesInCurrentZone.contains(matchInfo2.mzID())) {
                return matchedTimeZone(currentTzId2, matchInfo2);
            }
            if (matchInfo2.tzID() != null) {
                tzMatchInfo = matchInfo2;
            }
        }
        if (tzMatchInfo != null) {
            return matchedTimeZone(tzMatchInfo.tzID(), tzMatchInfo);
        }
        String region = this.locale.getCountry();
        if (region == null || region.isEmpty()) {
            region = UnitsData.Constants.DEFAULT_REGION;
        }
        for (TimeZoneNames.MatchInfo matchInfo3 : maxLengthMatchInfos) {
            if (matchInfo3.mzID() != null && (timeZoneId = this.timeZoneNames.getReferenceZoneID(matchInfo3.mzID(), region)) != null) {
                return matchedTimeZone(timeZoneId, matchInfo3);
            }
        }
        return null;
    }

    private static Match matchedTimeZone(String timeZoneId, TimeZoneNames.MatchInfo matchInfo) {
        return new Match(matchInfo.matchLength(), timeZoneId, DST_NAME_TYPES.contains(matchInfo.nameType()));
    }
}
