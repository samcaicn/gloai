package com.android.icu.util;

import android.icu.util.AnnualTimeZoneRule;
import android.icu.util.BasicTimeZone;
import android.icu.util.DateTimeRule;
import android.icu.util.InitialTimeZoneRule;
import android.icu.util.TimeArrayTimeZoneRule;
import android.icu.util.TimeZone;
import android.icu.util.TimeZoneRule;
import android.icu.util.TimeZoneTransition;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.ZoneOffset;
import java.time.zone.ZoneOffsetTransition;
import java.time.zone.ZoneOffsetTransitionRule;
import java.time.zone.ZoneRules;
import java.time.zone.ZoneRulesException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ExtendedTimeZone {
    private final TimeZone timezone;

    private ExtendedTimeZone(String id) {
        this.timezone = TimeZone.getTimeZone(id);
    }

    public static ExtendedTimeZone getInstance(String id) {
        return new ExtendedTimeZone(id);
    }

    public static void clearDefaultTimeZone() {
        TimeZone.setICUDefault(null);
    }

    public TimeZone getTimeZone() {
        return this.timezone;
    }

    public ZoneRules createZoneRules() {
        Iterator<Map.Entry<Long, TimeArrayTimeZoneRule>> it;
        int i;
        if (!(this.timezone instanceof BasicTimeZone)) {
            throw zoneRulesException("timezone is " + this.timezone.getClass().getCanonicalName() + " which is not instance of BasicTimeZone");
        }
        BasicTimeZone basicTimeZone = (BasicTimeZone) this.timezone;
        TimeZoneRule[] timeZoneRules = basicTimeZone.getTimeZoneRules();
        if (timeZoneRules.length == 0) {
            throw zoneRulesException("Got 0 time zone rules");
        }
        ZoneOffset baseStandardOffset = null;
        ZoneOffset baseWallOffset = null;
        NavigableMap<Long, TimeArrayTimeZoneRule> rulesByStartTime = new TreeMap<>();
        boolean hasRecurringRules = false;
        int length = timeZoneRules.length;
        int i2 = 0;
        while (i2 < length) {
            TimeZoneRule timeZoneRule = timeZoneRules[i2];
            if (timeZoneRule instanceof InitialTimeZoneRule) {
                InitialTimeZoneRule initialTimeZoneRule = (InitialTimeZoneRule) timeZoneRule;
                baseStandardOffset = standardOffset(initialTimeZoneRule);
                baseWallOffset = fullOffset(initialTimeZoneRule);
                i = i2;
            } else if (timeZoneRule instanceof TimeArrayTimeZoneRule) {
                TimeArrayTimeZoneRule timeArrayTimeZoneRule = (TimeArrayTimeZoneRule) timeZoneRule;
                long[] startTimes = timeArrayTimeZoneRule.getStartTimes();
                int length2 = startTimes.length;
                int i3 = 0;
                while (i3 < length2) {
                    rulesByStartTime.put(Long.valueOf(utcStartTime(startTimes[i3], timeArrayTimeZoneRule)), timeArrayTimeZoneRule);
                    i3++;
                    i2 = i2;
                }
                i = i2;
            } else {
                i = i2;
                if (timeZoneRule instanceof AnnualTimeZoneRule) {
                    hasRecurringRules = true;
                } else {
                    throw zoneRulesException("Unrecognized time zone rule " + timeZoneRule.getClass() + ".");
                }
            }
            i2 = i + 1;
        }
        List<ZoneOffsetTransition> standardOffsetTransitionList = new ArrayList<>();
        List<ZoneOffsetTransition> transitionList = new ArrayList<>();
        ZoneOffset lastStandardOffset = baseStandardOffset;
        ZoneOffset lastWallOffset = baseWallOffset;
        Iterator<Map.Entry<Long, TimeArrayTimeZoneRule>> it2 = rulesByStartTime.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<Long, TimeArrayTimeZoneRule> entry = it2.next();
            long startTime = entry.getKey().longValue();
            TimeArrayTimeZoneRule timeZoneRule2 = entry.getValue();
            TimeZoneRule[] timeZoneRules2 = timeZoneRules;
            ZoneOffset ruleStandardOffset = standardOffset(timeZoneRule2);
            if (ruleStandardOffset.equals(lastStandardOffset)) {
                it = it2;
            } else {
                it = it2;
                ZoneOffsetTransition zoneOffsetTransition = ZoneOffsetTransition.of(localDateTime(startTime, lastStandardOffset), lastStandardOffset, ruleStandardOffset);
                standardOffsetTransitionList.add(zoneOffsetTransition);
                lastStandardOffset = ruleStandardOffset;
            }
            ZoneOffset ruleWallOffset = fullOffset(timeZoneRule2);
            if (!lastWallOffset.equals(ruleWallOffset)) {
                ZoneOffsetTransition zoneOffsetTransition2 = ZoneOffsetTransition.of(localDateTime(startTime, lastWallOffset), lastWallOffset, ruleWallOffset);
                transitionList.add(zoneOffsetTransition2);
                lastWallOffset = ruleWallOffset;
            }
            timeZoneRules = timeZoneRules2;
            it2 = it;
        }
        List<ZoneOffsetTransitionRule> lastRules = new ArrayList<>();
        if (hasRecurringRules) {
            List<AnnualTimeZoneRule> annualTimeZoneRules = new ArrayList<>();
            TimeZoneTransition firstTransitionToAnnualRule = basicTimeZone.getNextTransition(rulesByStartTime.lastKey().longValue(), false);
            AnnualTimeZoneRule firstAnnualRule = (AnnualTimeZoneRule) firstTransitionToAnnualRule.getTo();
            AnnualTimeZoneRule currentTimeZoneRule = firstAnnualRule;
            long currentUnixEpochTime = firstTransitionToAnnualRule.getTime();
            while (true) {
                annualTimeZoneRules.add(currentTimeZoneRule);
                TimeZoneTransition firstTransitionToAnnualRule2 = firstTransitionToAnnualRule;
                if (annualTimeZoneRules.size() > 16) {
                    throw zoneRulesException("More than 16 annual transitions found.");
                }
                ZoneOffset ruleStandardOffset2 = standardOffset(currentTimeZoneRule);
                if (!lastStandardOffset.equals(ruleStandardOffset2)) {
                    standardOffsetTransitionList.add(ZoneOffsetTransition.of(localDateTime(currentUnixEpochTime, lastStandardOffset), lastStandardOffset, ruleStandardOffset2));
                    lastStandardOffset = ruleStandardOffset2;
                }
                int currentYear = Instant.ofEpochMilli(currentUnixEpochTime).atOffset(lastWallOffset).getYear();
                ZoneOffsetTransition recurringRuleTransition = createZoneOffsetTransitionRule(currentTimeZoneRule, lastStandardOffset, lastWallOffset).createTransition(currentYear);
                if (!lastWallOffset.equals(recurringRuleTransition.getOffsetAfter())) {
                    transitionList.add(ZoneOffsetTransition.of(localDateTime(currentUnixEpochTime, lastWallOffset), lastWallOffset, recurringRuleTransition.getOffsetAfter()));
                    lastWallOffset = recurringRuleTransition.getOffsetAfter();
                }
                TimeZoneTransition nextTransition = basicTimeZone.getNextTransition(currentUnixEpochTime, false);
                currentUnixEpochTime = nextTransition.getTime();
                currentTimeZoneRule = (AnnualTimeZoneRule) nextTransition.getTo();
                if (currentTimeZoneRule == null) {
                    throw zoneRulesException("No transitions after " + currentUnixEpochTime + " for a timezone with recurring rules");
                }
                if (currentTimeZoneRule.isEquivalentTo(firstAnnualRule)) {
                    for (AnnualTimeZoneRule annualTimeZoneRule : annualTimeZoneRules) {
                        BasicTimeZone basicTimeZone2 = basicTimeZone;
                        ZoneOffsetTransitionRule zoneOffsetTransitionRule = createZoneOffsetTransitionRule(annualTimeZoneRule, lastStandardOffset, lastWallOffset);
                        lastWallOffset = zoneOffsetTransitionRule.getOffsetAfter();
                        lastRules.add(zoneOffsetTransitionRule);
                        basicTimeZone = basicTimeZone2;
                    }
                    int firstRuleIndex = 0;
                    while (firstRuleIndex < annualTimeZoneRules.size() && firstAnnualRule.getStartYear() == annualTimeZoneRules.get(firstRuleIndex).getStartYear()) {
                        firstRuleIndex++;
                    }
                    Collections.rotate(lastRules, -firstRuleIndex);
                } else {
                    firstTransitionToAnnualRule = firstTransitionToAnnualRule2;
                }
            }
        }
        return ZoneRules.of(baseStandardOffset, baseWallOffset, standardOffsetTransitionList, transitionList, lastRules);
    }

    private ZoneOffsetTransitionRule createZoneOffsetTransitionRule(AnnualTimeZoneRule annualTimeZoneRule, ZoneOffset lastStandardOffset, ZoneOffset lastWallOffset) {
        int dayOfMonthIndicator;
        DayOfWeek dayOfWeek;
        int dayOfMonthIndicator2;
        boolean timeEndOfDay;
        LocalTime switchDateTime;
        DateTimeRule dateTimeRule = annualTimeZoneRule.getRule();
        Month month = Month.of(dateTimeRule.getRuleMonth() + 1);
        switch (dateTimeRule.getDateRuleType()) {
            case 0:
                int dayOfMonthIndicator3 = dateTimeRule.getRuleDayOfMonth();
                dayOfMonthIndicator = dayOfMonthIndicator3;
                dayOfWeek = null;
                break;
            case 1:
                int weekInMonth = dateTimeRule.getRuleWeekInMonth();
                if (weekInMonth > 0) {
                    dayOfMonthIndicator2 = ((weekInMonth - 1) * 7) + 1;
                } else {
                    if (weekInMonth >= 0) {
                        throw zoneRulesException("Invalid DateTimeRule in " + annualTimeZoneRule + ". Non-zero weekInMonth expected in " + dateTimeRule);
                    }
                    dayOfMonthIndicator2 = ((weekInMonth + 1) * 7) - 1;
                }
                DayOfWeek dayOfWeek2 = dayOfWeek(dateTimeRule);
                dayOfMonthIndicator = dayOfMonthIndicator2;
                dayOfWeek = dayOfWeek2;
                break;
            case 2:
                int dayOfMonthIndicator4 = dateTimeRule.getRuleDayOfMonth();
                DayOfWeek dayOfWeek3 = dayOfWeek(dateTimeRule);
                dayOfMonthIndicator = dayOfMonthIndicator4;
                dayOfWeek = dayOfWeek3;
                break;
            case 3:
                int dayOfMonthIndicator5 = (dateTimeRule.getRuleDayOfMonth() - month.maxLength()) - 1;
                DayOfWeek dayOfWeek4 = dayOfWeek(dateTimeRule);
                dayOfMonthIndicator = dayOfMonthIndicator5;
                dayOfWeek = dayOfWeek4;
                break;
            default:
                throw zoneRulesException("Unexpected dateTimeRule.dateRuleType=" + dateTimeRule.getTimeRuleType() + " in " + annualTimeZoneRule);
        }
        int dayOfMonthIndicator6 = dateTimeRule.getRuleMillisInDay();
        if (dayOfMonthIndicator6 == 86400000) {
            timeEndOfDay = true;
            switchDateTime = LocalTime.MIDNIGHT;
        } else {
            timeEndOfDay = false;
            switchDateTime = LocalTime.ofNanoOfDay(dateTimeRule.getRuleMillisInDay() * 1000000);
        }
        ZoneOffsetTransitionRule.TimeDefinition timeDefinition = timeDefinition(annualTimeZoneRule);
        return ZoneOffsetTransitionRule.of(month, dayOfMonthIndicator, dayOfWeek, switchDateTime, timeEndOfDay, timeDefinition, lastStandardOffset, lastWallOffset, fullOffset(annualTimeZoneRule));
    }

    private ZoneOffsetTransitionRule.TimeDefinition timeDefinition(AnnualTimeZoneRule annualTimeZoneRule) {
        DateTimeRule dateTimeRule = annualTimeZoneRule.getRule();
        switch (dateTimeRule.getTimeRuleType()) {
            case 0:
                return ZoneOffsetTransitionRule.TimeDefinition.WALL;
            case 1:
                return ZoneOffsetTransitionRule.TimeDefinition.STANDARD;
            case 2:
                return ZoneOffsetTransitionRule.TimeDefinition.UTC;
            default:
                throw zoneRulesException("Unexpected dateTimeRule.timeRuleType=" + dateTimeRule.getTimeRuleType() + " in AnnualTimeZoneRule: " + annualTimeZoneRule);
        }
    }

    private long utcStartTime(long startTime, TimeArrayTimeZoneRule timeZoneRule) {
        switch (timeZoneRule.getTimeType()) {
            case 0:
                return (startTime - timeZoneRule.getRawOffset()) - timeZoneRule.getDSTSavings();
            case 1:
                return startTime - timeZoneRule.getRawOffset();
            case 2:
                return startTime;
            default:
                throw zoneRulesException("Unexpected timeType in " + timeZoneRule);
        }
    }

    private ZoneRulesException zoneRulesException(String message) {
        return new ZoneRulesException("Failed to build ZoneRules for " + this.timezone.getID() + ". " + message);
    }

    private static LocalDateTime localDateTime(long epochMillis, ZoneOffset zoneOffset) {
        return Instant.ofEpochMilli(epochMillis).atOffset(zoneOffset).toLocalDateTime();
    }

    private static DayOfWeek dayOfWeek(DateTimeRule dateTimeRule) {
        return DayOfWeek.SUNDAY.plus(dateTimeRule.getRuleDayOfWeek() - 1);
    }

    private static ZoneOffset standardOffset(TimeZoneRule timeZoneRule) {
        return toOffset(timeZoneRule.getRawOffset());
    }

    private static ZoneOffset fullOffset(TimeZoneRule timeZoneRule) {
        return toOffset(timeZoneRule.getRawOffset() + timeZoneRule.getDSTSavings());
    }

    private static ZoneOffset toOffset(int rawOffset) {
        return ZoneOffset.ofTotalSeconds(rawOffset / 1000);
    }
}
