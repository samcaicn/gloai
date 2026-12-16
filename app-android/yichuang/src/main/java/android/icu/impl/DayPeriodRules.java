package android.icu.impl;

import android.icu.impl.UResource;
import android.icu.util.ICUException;
import android.icu.util.ULocale;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class DayPeriodRules {
    private static final DayPeriodRulesData DATA = loadData();
    private DayPeriod[] dayPeriodForHour;
    private boolean hasMidnight;
    private boolean hasNoon;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum DayPeriod {
        MIDNIGHT,
        NOON,
        MORNING1,
        AFTERNOON1,
        EVENING1,
        NIGHT1,
        MORNING2,
        AFTERNOON2,
        EVENING2,
        NIGHT2,
        AM,
        PM;

        public static DayPeriod[] VALUES = values();

        /* JADX INFO: Access modifiers changed from: private */
        public static DayPeriod fromStringOrNull(CharSequence str) {
            if ("midnight".contentEquals(str)) {
                return MIDNIGHT;
            }
            if ("noon".contentEquals(str)) {
                return NOON;
            }
            if ("morning1".contentEquals(str)) {
                return MORNING1;
            }
            if ("afternoon1".contentEquals(str)) {
                return AFTERNOON1;
            }
            if ("evening1".contentEquals(str)) {
                return EVENING1;
            }
            if ("night1".contentEquals(str)) {
                return NIGHT1;
            }
            if ("morning2".contentEquals(str)) {
                return MORNING2;
            }
            if ("afternoon2".contentEquals(str)) {
                return AFTERNOON2;
            }
            if ("evening2".contentEquals(str)) {
                return EVENING2;
            }
            if ("night2".contentEquals(str)) {
                return NIGHT2;
            }
            if ("am".contentEquals(str)) {
                return AM;
            }
            if ("pm".contentEquals(str)) {
                return PM;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum CutoffType {
        BEFORE,
        AFTER,
        FROM,
        AT;

        /* JADX INFO: Access modifiers changed from: private */
        public static CutoffType fromStringOrNull(CharSequence str) {
            if ("from".contentEquals(str)) {
                return FROM;
            }
            if ("before".contentEquals(str)) {
                return BEFORE;
            }
            if ("after".contentEquals(str)) {
                return AFTER;
            }
            if ("at".contentEquals(str)) {
                return AT;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class DayPeriodRulesData {
        Map<String, Integer> localesToRuleSetNumMap;
        int maxRuleSetNum;
        DayPeriodRules[] rules;

        private DayPeriodRulesData() {
            this.localesToRuleSetNumMap = new HashMap();
            this.maxRuleSetNum = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class DayPeriodRulesDataSink extends UResource.Sink {
        private CutoffType cutoffType;
        private int[] cutoffs;
        private DayPeriodRulesData data;
        private DayPeriod period;
        private int ruleSetNum;

        private DayPeriodRulesDataSink(DayPeriodRulesData data) {
            this.cutoffs = new int[25];
            this.data = data;
        }

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            UResource.Table dayPeriodData = value.getTable();
            for (int i = 0; dayPeriodData.getKeyAndValue(i, key, value); i++) {
                if (key.contentEquals("locales")) {
                    UResource.Table locales = value.getTable();
                    for (int j = 0; locales.getKeyAndValue(j, key, value); j++) {
                        int setNum = DayPeriodRules.parseSetNum(value.getString());
                        this.data.localesToRuleSetNumMap.put(key.toString(), Integer.valueOf(setNum));
                    }
                } else if (key.contentEquals("rules")) {
                    UResource.Table rules = value.getTable();
                    processRules(rules, key, value);
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
        
            r2 = r11.data.rules[r11.ruleSetNum].dayPeriodForHour;
            r3 = r2.length;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x009d, code lost:
        
            if (r4 >= r3) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x009f, code lost:
        
            r5 = r2[r4];
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00a1, code lost:
        
            if (r5 == null) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00a3, code lost:
        
            r4 = r4 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00ad, code lost:
        
            throw new android.icu.util.ICUException("Rules in data don't cover all 24 hours (they should).");
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ae, code lost:
        
            r0 = r0 + 1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void processRules(android.icu.impl.UResource.Table r12, android.icu.impl.UResource.Key r13, android.icu.impl.UResource.Value r14) {
            /*
                r11 = this;
                r0 = 0
            L1:
                boolean r1 = r12.getKeyAndValue(r0, r13, r14)
                if (r1 == 0) goto Lb2
                java.lang.String r1 = r13.toString()
                int r1 = android.icu.impl.DayPeriodRules.m9$$Nest$smparseSetNum(r1)
                r11.ruleSetNum = r1
                android.icu.impl.DayPeriodRules$DayPeriodRulesData r1 = r11.data
                android.icu.impl.DayPeriodRules[] r1 = r1.rules
                int r2 = r11.ruleSetNum
                android.icu.impl.DayPeriodRules r3 = new android.icu.impl.DayPeriodRules
                r4 = 0
                r3.<init>()
                r1[r2] = r3
                android.icu.impl.UResource$Table r1 = r14.getTable()
                r2 = 0
            L24:
                boolean r3 = r1.getKeyAndValue(r2, r13, r14)
                r4 = 0
                if (r3 == 0) goto L90
                android.icu.impl.DayPeriodRules$DayPeriod r3 = android.icu.impl.DayPeriodRules.DayPeriod.m11$$Nest$smfromStringOrNull(r13)
                r11.period = r3
                android.icu.impl.DayPeriodRules$DayPeriod r3 = r11.period
                if (r3 == 0) goto L88
                android.icu.impl.UResource$Table r3 = r14.getTable()
                r5 = 0
            L3a:
                boolean r6 = r3.getKeyAndValue(r5, r13, r14)
                if (r6 == 0) goto L75
                int r6 = r14.getType()
                if (r6 != 0) goto L52
                android.icu.impl.DayPeriodRules$CutoffType r6 = android.icu.impl.DayPeriodRules.CutoffType.m10$$Nest$smfromStringOrNull(r13)
                java.lang.String r7 = r14.getString()
                r11.addCutoff(r6, r7)
                goto L72
            L52:
                android.icu.impl.DayPeriodRules$CutoffType r6 = android.icu.impl.DayPeriodRules.CutoffType.m10$$Nest$smfromStringOrNull(r13)
                r11.cutoffType = r6
                android.icu.impl.UResource$Array r6 = r14.getArray()
                int r7 = r6.getSize()
                r8 = 0
            L61:
                if (r8 >= r7) goto L72
                r6.getValue(r8, r14)
                android.icu.impl.DayPeriodRules$CutoffType r9 = r11.cutoffType
                java.lang.String r10 = r14.getString()
                r11.addCutoff(r9, r10)
                int r8 = r8 + 1
                goto L61
            L72:
                int r5 = r5 + 1
                goto L3a
            L75:
                r11.setDayPeriodForHoursFromCutoffs()
                r5 = 0
            L79:
                int[] r6 = r11.cutoffs
                int r6 = r6.length
                if (r5 >= r6) goto L85
                int[] r6 = r11.cutoffs
                r6[r5] = r4
                int r5 = r5 + 1
                goto L79
            L85:
                int r2 = r2 + 1
                goto L24
            L88:
                android.icu.util.ICUException r3 = new android.icu.util.ICUException
                java.lang.String r4 = "Unknown day period in data."
                r3.<init>(r4)
                throw r3
            L90:
                android.icu.impl.DayPeriodRules$DayPeriodRulesData r2 = r11.data
                android.icu.impl.DayPeriodRules[] r2 = r2.rules
                int r3 = r11.ruleSetNum
                r2 = r2[r3]
                android.icu.impl.DayPeriodRules$DayPeriod[] r2 = android.icu.impl.DayPeriodRules.m5$$Nest$fgetdayPeriodForHour(r2)
                int r3 = r2.length
            L9d:
                if (r4 >= r3) goto Lae
                r5 = r2[r4]
                if (r5 == 0) goto La6
                int r4 = r4 + 1
                goto L9d
            La6:
                android.icu.util.ICUException r2 = new android.icu.util.ICUException
                java.lang.String r3 = "Rules in data don't cover all 24 hours (they should)."
                r2.<init>(r3)
                throw r2
            Lae:
                int r0 = r0 + 1
                goto L1
            Lb2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.DayPeriodRules.DayPeriodRulesDataSink.processRules(android.icu.impl.UResource$Table, android.icu.impl.UResource$Key, android.icu.impl.UResource$Value):void");
        }

        private void addCutoff(CutoffType type, String hourStr) {
            if (type == null) {
                throw new ICUException("Cutoff type not recognized.");
            }
            int hour = parseHour(hourStr);
            int[] iArr = this.cutoffs;
            iArr[hour] = iArr[hour] | (1 << type.ordinal());
        }

        private void setDayPeriodForHoursFromCutoffs() {
            DayPeriodRules rule = this.data.rules[this.ruleSetNum];
            for (int startHour = 0; startHour <= 24; startHour++) {
                if ((this.cutoffs[startHour] & (1 << CutoffType.AT.ordinal())) > 0) {
                    if (startHour == 0 && this.period == DayPeriod.MIDNIGHT) {
                        rule.hasMidnight = true;
                    } else if (startHour == 12 && this.period == DayPeriod.NOON) {
                        rule.hasNoon = true;
                    } else {
                        throw new ICUException("AT cutoff must only be set for 0:00 or 12:00.");
                    }
                }
                if ((this.cutoffs[startHour] & (1 << CutoffType.FROM.ordinal())) > 0 || (this.cutoffs[startHour] & (1 << CutoffType.AFTER.ordinal())) > 0) {
                    int hour = startHour + 1;
                    while (hour != startHour) {
                        if (hour == 25) {
                            hour = 0;
                        }
                        if ((this.cutoffs[hour] & (1 << CutoffType.BEFORE.ordinal())) <= 0) {
                            hour++;
                        } else {
                            rule.add(startHour, hour, this.period);
                        }
                    }
                    throw new ICUException("FROM/AFTER cutoffs must have a matching BEFORE cutoff.");
                }
            }
        }

        private static int parseHour(String str) {
            int firstColonPos = str.indexOf(58);
            if (firstColonPos < 0 || !str.substring(firstColonPos).equals(":00")) {
                throw new ICUException("Cutoff time must end in \":00\".");
            }
            String hourStr = str.substring(0, firstColonPos);
            if (firstColonPos != 1 && firstColonPos != 2) {
                throw new ICUException("Cutoff time must begin with h: or hh:");
            }
            int hour = Integer.parseInt(hourStr);
            if (hour < 0 || hour > 24) {
                throw new ICUException("Cutoff hour must be between 0 and 24, inclusive.");
            }
            return hour;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class DayPeriodRulesCountSink extends UResource.Sink {
        private DayPeriodRulesData data;

        private DayPeriodRulesCountSink(DayPeriodRulesData data) {
            this.data = data;
        }

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            UResource.Table rules = value.getTable();
            for (int i = 0; rules.getKeyAndValue(i, key, value); i++) {
                int setNum = DayPeriodRules.parseSetNum(key.toString());
                if (setNum > this.data.maxRuleSetNum) {
                    this.data.maxRuleSetNum = setNum;
                }
            }
        }
    }

    private DayPeriodRules() {
        this.hasMidnight = false;
        this.hasNoon = false;
        this.dayPeriodForHour = new DayPeriod[24];
    }

    public static DayPeriodRules getInstance(ULocale locale) {
        String localeCode = locale.getBaseName();
        if (localeCode.isEmpty()) {
            localeCode = "root";
        }
        Integer ruleSetNum = null;
        while (ruleSetNum == null) {
            Integer ruleSetNum2 = DATA.localesToRuleSetNumMap.get(localeCode);
            ruleSetNum = ruleSetNum2;
            if (ruleSetNum != null) {
                break;
            }
            localeCode = ULocale.getFallback(localeCode);
            if (localeCode.isEmpty()) {
                break;
            }
        }
        if (ruleSetNum == null || DATA.rules[ruleSetNum.intValue()] == null) {
            return null;
        }
        return DATA.rules[ruleSetNum.intValue()];
    }

    public double getMidPointForDayPeriod(DayPeriod dayPeriod) {
        int startHour = getStartHourForDayPeriod(dayPeriod);
        int endHour = getEndHourForDayPeriod(dayPeriod);
        double midPoint = (startHour + endHour) / 2.0d;
        if (startHour > endHour) {
            double midPoint2 = midPoint + 12.0d;
            if (midPoint2 >= 24.0d) {
                return midPoint2 - 24.0d;
            }
            return midPoint2;
        }
        return midPoint;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static DayPeriodRulesData loadData() {
        DayPeriodRulesData dayPeriodRulesData = new DayPeriodRulesData();
        ICUResourceBundle bundleInstance = ICUResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "dayPeriods", ICUResourceBundle.ICU_DATA_CLASS_LOADER, true);
        bundleInstance.getAllItemsWithFallback("rules", new DayPeriodRulesCountSink(dayPeriodRulesData));
        dayPeriodRulesData.rules = new DayPeriodRules[dayPeriodRulesData.maxRuleSetNum + 1];
        bundleInstance.getAllItemsWithFallback("", new DayPeriodRulesDataSink(dayPeriodRulesData));
        return dayPeriodRulesData;
    }

    private int getStartHourForDayPeriod(DayPeriod dayPeriod) throws IllegalArgumentException {
        if (dayPeriod == DayPeriod.MIDNIGHT) {
            return 0;
        }
        if (dayPeriod == DayPeriod.NOON) {
            return 12;
        }
        if (this.dayPeriodForHour[0] == dayPeriod && this.dayPeriodForHour[23] == dayPeriod) {
            for (int i = 22; i >= 1; i--) {
                if (this.dayPeriodForHour[i] != dayPeriod) {
                    return i + 1;
                }
            }
        } else {
            for (int i2 = 0; i2 <= 23; i2++) {
                if (this.dayPeriodForHour[i2] == dayPeriod) {
                    return i2;
                }
            }
        }
        throw new IllegalArgumentException();
    }

    private int getEndHourForDayPeriod(DayPeriod dayPeriod) {
        if (dayPeriod == DayPeriod.MIDNIGHT) {
            return 0;
        }
        if (dayPeriod == DayPeriod.NOON) {
            return 12;
        }
        if (this.dayPeriodForHour[0] == dayPeriod && this.dayPeriodForHour[23] == dayPeriod) {
            for (int i = 1; i <= 22; i++) {
                if (this.dayPeriodForHour[i] != dayPeriod) {
                    return i;
                }
            }
        } else {
            for (int i2 = 23; i2 >= 0; i2--) {
                if (this.dayPeriodForHour[i2] == dayPeriod) {
                    return i2 + 1;
                }
            }
        }
        throw new IllegalArgumentException();
    }

    public boolean hasMidnight() {
        return this.hasMidnight;
    }

    public boolean hasNoon() {
        return this.hasNoon;
    }

    public DayPeriod getDayPeriodForHour(int hour) {
        return this.dayPeriodForHour[hour];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void add(int startHour, int limitHour, DayPeriod period) {
        int i = startHour;
        while (i != limitHour) {
            if (i == 24) {
                i = 0;
            }
            this.dayPeriodForHour[i] = period;
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int parseSetNum(String setNumStr) {
        if (!setNumStr.startsWith("set")) {
            throw new ICUException("Set number should start with \"set\".");
        }
        String numStr = setNumStr.substring(3);
        return Integer.parseInt(numStr);
    }
}
