package android.icu.util;

import android.icu.impl.Grego;
import java.util.BitSet;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class BasicTimeZone extends TimeZone {

    @Deprecated
    protected static final int FORMER_LATTER_MASK = 12;

    @Deprecated
    protected static final int LOCAL_DST = 3;

    @Deprecated
    protected static final int LOCAL_FORMER = 4;

    @Deprecated
    protected static final int LOCAL_LATTER = 12;

    @Deprecated
    protected static final int LOCAL_STD = 1;
    private static final long MILLIS_PER_YEAR = 31536000000L;

    @Deprecated
    protected static final int STD_DST_MASK = 3;
    private static final long serialVersionUID = -3204278532246180932L;

    public abstract TimeZoneTransition getNextTransition(long j, boolean z);

    public abstract TimeZoneTransition getPreviousTransition(long j, boolean z);

    public abstract TimeZoneRule[] getTimeZoneRules();

    public boolean hasEquivalentTransitions(TimeZone tz, long start, long end) {
        return hasEquivalentTransitions(tz, start, end, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x019c, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean hasEquivalentTransitions(android.icu.util.TimeZone r19, long r20, long r22, boolean r24) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.util.BasicTimeZone.hasEquivalentTransitions(android.icu.util.TimeZone, long, long, boolean):boolean");
    }

    public TimeZoneRule[] getTimeZoneRules(long start) {
        long time;
        boolean z;
        AnnualTimeZoneRule ar;
        TimeZoneTransition tzt;
        boolean bFinalStd;
        BasicTimeZone basicTimeZone = this;
        TimeZoneRule[] all = getTimeZoneRules();
        TimeZoneTransition tzt2 = basicTimeZone.getPreviousTransition(start, true);
        if (tzt2 == null) {
            return all;
        }
        BitSet isProcessed = new BitSet(all.length);
        List<TimeZoneRule> filteredRules = new LinkedList<>();
        TimeZoneRule initial = new InitialTimeZoneRule(tzt2.getTo().getName(), tzt2.getTo().getRawOffset(), tzt2.getTo().getDSTSavings());
        filteredRules.add(initial);
        boolean z2 = false;
        isProcessed.set(0);
        int i = 1;
        while (i < all.length) {
            int i2 = i;
            Date d = all[i].getNextStart(start, initial.getRawOffset(), initial.getDSTSavings(), false);
            if (d == null) {
                isProcessed.set(i2);
            }
            i = i2 + 1;
        }
        long time2 = start;
        boolean bFinalStd2 = false;
        boolean bFinalDst = false;
        while (true) {
            if (bFinalStd2 && bFinalDst) {
                break;
            }
            TimeZoneTransition tzt3 = basicTimeZone.getNextTransition(time2, z2);
            if (tzt3 == null) {
                break;
            }
            time2 = tzt3.getTime();
            TimeZoneRule toRule = tzt3.getTo();
            int ruleIdx = 1;
            while (ruleIdx < all.length && !all[ruleIdx].equals(toRule)) {
                ruleIdx++;
            }
            if (ruleIdx >= all.length) {
                throw new IllegalStateException("The rule was not found");
            }
            if (!isProcessed.get(ruleIdx)) {
                if (toRule instanceof TimeArrayTimeZoneRule) {
                    TimeArrayTimeZoneRule tar = (TimeArrayTimeZoneRule) toRule;
                    long t = start;
                    time = time2;
                    while (true) {
                        tzt = basicTimeZone.getNextTransition(t, z2);
                        if (tzt != null && !tzt.getTo().equals(tar)) {
                            t = tzt.getTime();
                            basicTimeZone = this;
                            z2 = false;
                        }
                    }
                    if (tzt == null) {
                        bFinalStd = bFinalStd2;
                    } else {
                        Date firstStart = tar.getFirstStart(tzt.getFrom().getRawOffset(), tzt.getFrom().getDSTSavings());
                        if (firstStart.getTime() > start) {
                            filteredRules.add(tar);
                            bFinalStd = bFinalStd2;
                        } else {
                            long[] times = tar.getStartTimes();
                            int timeType = tar.getTimeType();
                            int idx = 0;
                            while (true) {
                                if (idx >= times.length) {
                                    bFinalStd = bFinalStd2;
                                    break;
                                }
                                long t2 = times[idx];
                                if (timeType != 1) {
                                    bFinalStd = bFinalStd2;
                                } else {
                                    bFinalStd = bFinalStd2;
                                    t2 -= tzt.getFrom().getRawOffset();
                                }
                                if (timeType == 0) {
                                    t2 -= tzt.getFrom().getDSTSavings();
                                }
                                if (t2 > start) {
                                    break;
                                }
                                idx++;
                                bFinalStd2 = bFinalStd;
                            }
                            int asize = times.length - idx;
                            if (asize > 0) {
                                long[] newtimes = new long[asize];
                                System.arraycopy(times, idx, newtimes, 0, asize);
                                TimeArrayTimeZoneRule newtar = new TimeArrayTimeZoneRule(tar.getName(), tar.getRawOffset(), tar.getDSTSavings(), newtimes, tar.getTimeType());
                                filteredRules.add(newtar);
                            }
                        }
                    }
                    bFinalStd2 = bFinalStd;
                    z = false;
                } else {
                    time = time2;
                    boolean bFinalStd3 = bFinalStd2;
                    if (!(toRule instanceof AnnualTimeZoneRule)) {
                        z = false;
                    } else {
                        AnnualTimeZoneRule ar2 = (AnnualTimeZoneRule) toRule;
                        Date firstStart2 = ar2.getFirstStart(tzt3.getFrom().getRawOffset(), tzt3.getFrom().getDSTSavings());
                        if (firstStart2.getTime() == tzt3.getTime()) {
                            filteredRules.add(ar2);
                            ar = ar2;
                            z = false;
                        } else {
                            int[] dfields = new int[6];
                            ar = ar2;
                            Grego.timeToFields(tzt3.getTime(), dfields);
                            z = false;
                            AnnualTimeZoneRule newar = new AnnualTimeZoneRule(ar.getName(), ar.getRawOffset(), ar.getDSTSavings(), ar.getRule(), dfields[0], ar.getEndYear());
                            filteredRules.add(newar);
                        }
                        if (ar.getEndYear() == Integer.MAX_VALUE) {
                            if (ar.getDSTSavings() == 0) {
                                bFinalStd2 = true;
                            } else {
                                bFinalDst = true;
                                bFinalStd2 = bFinalStd3;
                            }
                        }
                    }
                    bFinalStd2 = bFinalStd3;
                }
                isProcessed.set(ruleIdx);
                basicTimeZone = this;
                z2 = z;
                time2 = time;
            }
        }
        TimeZoneRule[] rules = (TimeZoneRule[]) filteredRules.toArray(new TimeZoneRule[filteredRules.size()]);
        return rules;
    }

    public TimeZoneRule[] getSimpleTimeZoneRulesNear(long date) {
        TimeZoneRule initialRule;
        int i;
        int initialRaw;
        String initialName;
        int initialDst;
        AnnualTimeZoneRule[] annualRules;
        long nextTransitionTime;
        int initialDst2;
        int initialRaw2;
        int initialDst3;
        AnnualTimeZoneRule[] annualRules2 = null;
        TimeZoneTransition tr = getNextTransition(date, false);
        if (tr != null) {
            String initialName2 = tr.getFrom().getName();
            int initialRaw3 = tr.getFrom().getRawOffset();
            int initialDst4 = tr.getFrom().getDSTSavings();
            long nextTransitionTime2 = tr.getTime();
            if (((tr.getFrom().getDSTSavings() != 0 || tr.getTo().getDSTSavings() == 0) && (tr.getFrom().getDSTSavings() == 0 || tr.getTo().getDSTSavings() != 0)) || date + MILLIS_PER_YEAR <= nextTransitionTime2) {
                initialRaw = initialRaw3;
                initialName = initialName2;
                initialDst = initialDst4;
            } else {
                AnnualTimeZoneRule[] annualRules3 = new AnnualTimeZoneRule[2];
                int[] dtfields = Grego.timeToFields(tr.getFrom().getRawOffset() + nextTransitionTime2 + tr.getFrom().getDSTSavings(), null);
                int weekInMonth = Grego.getDayOfWeekInMonth(dtfields[0], dtfields[1], dtfields[2]);
                DateTimeRule dtr = new DateTimeRule(dtfields[1], weekInMonth, dtfields[3], dtfields[5], 0);
                annualRules3[0] = new AnnualTimeZoneRule(tr.getTo().getName(), initialRaw3, tr.getTo().getDSTSavings(), dtr, dtfields[0], Integer.MAX_VALUE);
                if (tr.getTo().getRawOffset() == initialRaw3) {
                    TimeZoneTransition tr2 = getNextTransition(nextTransitionTime2, false);
                    if (tr2 != null) {
                        if (tr2.getFrom().getDSTSavings() != 0 || tr2.getTo().getDSTSavings() == 0) {
                            if (tr2.getFrom().getDSTSavings() == 0) {
                                annualRules = annualRules3;
                                nextTransitionTime = nextTransitionTime2;
                                initialDst2 = initialDst4;
                                initialRaw2 = initialRaw3;
                            } else if (tr2.getTo().getDSTSavings() != 0) {
                                annualRules = annualRules3;
                                nextTransitionTime = nextTransitionTime2;
                                initialDst2 = initialDst4;
                                initialRaw2 = initialRaw3;
                            }
                        }
                        if (nextTransitionTime2 + MILLIS_PER_YEAR > tr2.getTime()) {
                            annualRules = annualRules3;
                            dtfields = Grego.timeToFields(tr2.getFrom().getDSTSavings() + tr2.getTime() + tr2.getFrom().getRawOffset(), dtfields);
                            int weekInMonth2 = Grego.getDayOfWeekInMonth(dtfields[0], dtfields[1], dtfields[2]);
                            DateTimeRule dtr2 = new DateTimeRule(dtfields[1], weekInMonth2, dtfields[3], dtfields[5], 0);
                            AnnualTimeZoneRule secondRule = new AnnualTimeZoneRule(tr2.getTo().getName(), tr2.getTo().getRawOffset(), tr2.getTo().getDSTSavings(), dtr2, dtfields[0] - 1, Integer.MAX_VALUE);
                            nextTransitionTime = nextTransitionTime2;
                            initialDst2 = initialDst4;
                            initialRaw2 = initialRaw3;
                            Date d = secondRule.getPreviousStart(date, tr2.getFrom().getRawOffset(), tr2.getFrom().getDSTSavings(), true);
                            if (d != null && d.getTime() <= date && initialRaw2 == tr2.getTo().getRawOffset() && initialDst2 == tr2.getTo().getDSTSavings()) {
                                annualRules[1] = secondRule;
                            }
                        } else {
                            annualRules = annualRules3;
                            nextTransitionTime = nextTransitionTime2;
                            initialDst2 = initialDst4;
                            initialRaw2 = initialRaw3;
                        }
                    } else {
                        annualRules = annualRules3;
                        nextTransitionTime = nextTransitionTime2;
                        initialDst2 = initialDst4;
                        initialRaw2 = initialRaw3;
                    }
                } else {
                    annualRules = annualRules3;
                    nextTransitionTime = nextTransitionTime2;
                    initialDst2 = initialDst4;
                    initialRaw2 = initialRaw3;
                }
                if (annualRules[1] == null) {
                    TimeZoneTransition tr3 = getPreviousTransition(date, true);
                    if (tr3 != null) {
                        if (tr3.getFrom().getDSTSavings() != 0 || tr3.getTo().getDSTSavings() == 0) {
                            if (tr3.getFrom().getDSTSavings() == 0) {
                                initialDst3 = initialDst2;
                            } else if (tr3.getTo().getDSTSavings() != 0) {
                                initialDst3 = initialDst2;
                            }
                        }
                        int[] dtfields2 = Grego.timeToFields(tr3.getTime() + tr3.getFrom().getRawOffset() + tr3.getFrom().getDSTSavings(), dtfields);
                        int weekInMonth3 = Grego.getDayOfWeekInMonth(dtfields2[0], dtfields2[1], dtfields2[2]);
                        DateTimeRule dtr3 = new DateTimeRule(dtfields2[1], weekInMonth3, dtfields2[3], dtfields2[5], 0);
                        initialDst3 = initialDst2;
                        AnnualTimeZoneRule secondRule2 = new AnnualTimeZoneRule(tr3.getTo().getName(), initialRaw2, initialDst3, dtr3, annualRules[0].getStartYear() - 1, Integer.MAX_VALUE);
                        if (secondRule2.getNextStart(date, tr3.getFrom().getRawOffset(), tr3.getFrom().getDSTSavings(), false).getTime() > nextTransitionTime) {
                            annualRules[1] = secondRule2;
                        }
                    } else {
                        initialDst3 = initialDst2;
                    }
                } else {
                    initialDst3 = initialDst2;
                }
                if (annualRules[1] == null) {
                    annualRules2 = null;
                    initialRaw = initialRaw2;
                    initialName = initialName2;
                    initialDst = initialDst3;
                } else {
                    initialName = annualRules[0].getName();
                    initialRaw = annualRules[0].getRawOffset();
                    initialDst = annualRules[0].getDSTSavings();
                    annualRules2 = annualRules;
                }
            }
            TimeZoneRule initialRule2 = new InitialTimeZoneRule(initialName, initialRaw, initialDst);
            initialRule = initialRule2;
            i = 1;
        } else {
            TimeZoneTransition tr4 = getPreviousTransition(date, true);
            if (tr4 != null) {
                initialRule = new InitialTimeZoneRule(tr4.getTo().getName(), tr4.getTo().getRawOffset(), tr4.getTo().getDSTSavings());
                i = 1;
            } else {
                int[] offsets = new int[2];
                getOffset(date, false, offsets);
                i = 1;
                initialRule = new InitialTimeZoneRule(getID(), offsets[0], offsets[1]);
            }
        }
        if (annualRules2 == null) {
            TimeZoneRule[] result = new TimeZoneRule[i];
            result[0] = initialRule;
            return result;
        }
        TimeZoneRule[] result2 = new TimeZoneRule[3];
        result2[0] = initialRule;
        result2[i] = annualRules2[0];
        result2[2] = annualRules2[i];
        return result2;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum LocalOption {
        FORMER(4),
        LATTER(12),
        STANDARD_FORMER(5),
        STANDARD_LATTER(13),
        DAYLIGHT_FORMER(7),
        DAYLIGHT_LATTER(15);

        private int flagVal;

        LocalOption(int flagVal) {
            this.flagVal = flagVal;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public static int getLocalOptionValue(LocalOption locOpt) {
        return locOpt.flagVal;
    }

    public void getOffsetFromLocal(long date, LocalOption nonExistingTimeOpt, LocalOption duplicatedTimeOpt, int[] offsets) {
        throw new IllegalStateException("Not implemented");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BasicTimeZone() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public BasicTimeZone(String ID) {
        super(ID);
    }
}
