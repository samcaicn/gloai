package android.icu.util;

import android.icu.impl.CalendarAstronomer;
import android.icu.impl.Grego;
import android.icu.util.BasicTimeZone;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class RuleBasedTimeZone extends BasicTimeZone {
    private static final long serialVersionUID = 7580833058949327935L;
    private AnnualTimeZoneRule[] finalRules;
    private List<TimeZoneRule> historicRules;
    private transient List<TimeZoneTransition> historicTransitions;
    private final InitialTimeZoneRule initialRule;
    private volatile transient boolean isFrozen;
    private transient boolean upToDate;

    public RuleBasedTimeZone(String id, InitialTimeZoneRule initialRule) {
        super(id);
        this.isFrozen = false;
        this.initialRule = initialRule;
    }

    public void addTransitionRule(TimeZoneRule rule) {
        if (isFrozen()) {
            throw new UnsupportedOperationException("Attempt to modify a frozen RuleBasedTimeZone instance.");
        }
        if (!rule.isTransitionRule()) {
            throw new IllegalArgumentException("Rule must be a transition rule");
        }
        if ((rule instanceof AnnualTimeZoneRule) && ((AnnualTimeZoneRule) rule).getEndYear() == Integer.MAX_VALUE) {
            if (this.finalRules == null) {
                this.finalRules = new AnnualTimeZoneRule[2];
                this.finalRules[0] = (AnnualTimeZoneRule) rule;
            } else if (this.finalRules[1] == null) {
                this.finalRules[1] = (AnnualTimeZoneRule) rule;
            } else {
                throw new IllegalStateException("Too many final rules");
            }
        } else {
            if (this.historicRules == null) {
                this.historicRules = new ArrayList();
            }
            this.historicRules.add(rule);
        }
        this.upToDate = false;
    }

    @Override // android.icu.util.TimeZone
    public int getOffset(int era, int year, int month, int day, int dayOfWeek, int milliseconds) {
        int year2;
        if (era != 0) {
            year2 = year;
        } else {
            year2 = 1 - year;
        }
        long time = (Grego.fieldsToDay(year2, month, day) * CalendarAstronomer.DAY_MS) + milliseconds;
        int[] offsets = new int[2];
        getOffset(time, true, 3, 1, offsets);
        return offsets[0] + offsets[1];
    }

    @Override // android.icu.util.TimeZone
    public void getOffset(long time, boolean local, int[] offsets) {
        getOffset(time, local, 4, 12, offsets);
    }

    @Override // android.icu.util.BasicTimeZone
    public void getOffsetFromLocal(long date, BasicTimeZone.LocalOption nonExistingTimeOpt, BasicTimeZone.LocalOption duplicatedTimeOpt, int[] offsets) {
        int nonExistingTimeOptVal = getLocalOptionValue(nonExistingTimeOpt);
        int duplicatedTimeOptVal = getLocalOptionValue(duplicatedTimeOpt);
        getOffset(date, true, nonExistingTimeOptVal, duplicatedTimeOptVal, offsets);
    }

    @Override // android.icu.util.TimeZone
    public int getRawOffset() {
        long now = System.currentTimeMillis();
        int[] offsets = new int[2];
        getOffset(now, false, offsets);
        return offsets[0];
    }

    @Override // android.icu.util.TimeZone
    public boolean inDaylightTime(Date date) {
        int[] offsets = new int[2];
        getOffset(date.getTime(), false, offsets);
        return offsets[1] != 0;
    }

    @Override // android.icu.util.TimeZone
    public void setRawOffset(int offsetMillis) {
        throw new UnsupportedOperationException("setRawOffset in RuleBasedTimeZone is not supported.");
    }

    @Override // android.icu.util.TimeZone
    public boolean useDaylightTime() {
        long now = System.currentTimeMillis();
        int[] offsets = new int[2];
        getOffset(now, false, offsets);
        if (offsets[1] != 0) {
            return true;
        }
        TimeZoneTransition tt = getNextTransition(now, false);
        if (tt == null || tt.getTo().getDSTSavings() == 0) {
            return false;
        }
        return true;
    }

    @Override // android.icu.util.TimeZone
    public boolean observesDaylightTime() {
        long time = System.currentTimeMillis();
        int[] offsets = new int[2];
        getOffset(time, false, offsets);
        if (offsets[1] != 0) {
            return true;
        }
        BitSet checkFinals = this.finalRules == null ? null : new BitSet(this.finalRules.length);
        while (true) {
            TimeZoneTransition tt = getNextTransition(time, false);
            if (tt == null) {
                break;
            }
            TimeZoneRule toRule = tt.getTo();
            if (toRule.getDSTSavings() != 0) {
                return true;
            }
            if (checkFinals != null) {
                for (int i = 0; i < this.finalRules.length; i++) {
                    if (this.finalRules[i].equals(toRule)) {
                        checkFinals.set(i);
                    }
                }
                int i2 = checkFinals.cardinality();
                if (i2 == this.finalRules.length) {
                    break;
                }
            }
            time = tt.getTime();
        }
        return false;
    }

    @Override // android.icu.util.TimeZone
    public boolean hasSameRules(TimeZone other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RuleBasedTimeZone)) {
            return false;
        }
        RuleBasedTimeZone otherRBTZ = (RuleBasedTimeZone) other;
        if (!this.initialRule.isEquivalentTo(otherRBTZ.initialRule)) {
            return false;
        }
        if (this.finalRules != null && otherRBTZ.finalRules != null) {
            for (int i = 0; i < this.finalRules.length; i++) {
                if (!(this.finalRules[i] == null && otherRBTZ.finalRules[i] == null) && (this.finalRules[i] == null || otherRBTZ.finalRules[i] == null || !this.finalRules[i].isEquivalentTo(otherRBTZ.finalRules[i]))) {
                    return false;
                }
            }
        } else if (this.finalRules != null || otherRBTZ.finalRules != null) {
            return false;
        }
        if (this.historicRules != null && otherRBTZ.historicRules != null) {
            if (this.historicRules.size() != otherRBTZ.historicRules.size()) {
                return false;
            }
            for (TimeZoneRule rule : this.historicRules) {
                boolean foundSameRule = false;
                Iterator<TimeZoneRule> it = otherRBTZ.historicRules.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TimeZoneRule orule = it.next();
                    if (rule.isEquivalentTo(orule)) {
                        foundSameRule = true;
                        break;
                    }
                }
                if (!foundSameRule) {
                    return false;
                }
            }
        } else if (this.historicRules != null || otherRBTZ.historicRules != null) {
            return false;
        }
        return true;
    }

    @Override // android.icu.util.BasicTimeZone
    public TimeZoneRule[] getTimeZoneRules() {
        int size = this.historicRules != null ? 1 + this.historicRules.size() : 1;
        if (this.finalRules != null) {
            if (this.finalRules[1] != null) {
                size += 2;
            } else {
                size++;
            }
        }
        TimeZoneRule[] rules = new TimeZoneRule[size];
        rules[0] = this.initialRule;
        int idx = 1;
        if (this.historicRules != null) {
            while (idx < this.historicRules.size() + 1) {
                rules[idx] = this.historicRules.get(idx - 1);
                idx++;
            }
        }
        if (this.finalRules != null) {
            int idx2 = idx + 1;
            rules[idx] = this.finalRules[0];
            if (this.finalRules[1] != null) {
                rules[idx2] = this.finalRules[1];
            }
        }
        return rules;
    }

    @Override // android.icu.util.BasicTimeZone
    public TimeZoneTransition getNextTransition(long base, boolean inclusive) {
        TimeZoneTransition tzt;
        complete();
        if (this.historicTransitions == null) {
            return null;
        }
        boolean isFinal = false;
        TimeZoneTransition tzt2 = this.historicTransitions.get(0);
        long tt = tzt2.getTime();
        if (tt <= base && (!inclusive || tt != base)) {
            int idx = this.historicTransitions.size() - 1;
            TimeZoneTransition tzt3 = this.historicTransitions.get(idx);
            long tt2 = tzt3.getTime();
            if (inclusive && tt2 == base) {
                tzt2 = tzt3;
            } else if (tt2 <= base) {
                if (this.finalRules == null) {
                    return null;
                }
                Date start0 = this.finalRules[0].getNextStart(base, this.finalRules[1].getRawOffset(), this.finalRules[1].getDSTSavings(), inclusive);
                Date start1 = this.finalRules[1].getNextStart(base, this.finalRules[0].getRawOffset(), this.finalRules[0].getDSTSavings(), inclusive);
                if (start1.after(start0)) {
                    tzt = new TimeZoneTransition(start0.getTime(), this.finalRules[1], this.finalRules[0]);
                } else {
                    tzt = new TimeZoneTransition(start1.getTime(), this.finalRules[0], this.finalRules[1]);
                }
                TimeZoneTransition result = tzt;
                isFinal = true;
                tzt2 = result;
            } else {
                int idx2 = idx - 1;
                tzt2 = tzt3;
                while (idx2 > 0) {
                    TimeZoneTransition tzt4 = this.historicTransitions.get(idx2);
                    tt2 = tzt4.getTime();
                    if (tt2 < base || (!inclusive && tt2 == base)) {
                        break;
                    }
                    idx2--;
                    tzt2 = tzt4;
                }
            }
        }
        TimeZoneRule from = tzt2.getFrom();
        TimeZoneRule to = tzt2.getTo();
        if (from.getRawOffset() == to.getRawOffset() && from.getDSTSavings() == to.getDSTSavings()) {
            if (isFinal) {
                return null;
            }
            TimeZoneTransition result2 = getNextTransition(tzt2.getTime(), false);
            return result2;
        }
        return tzt2;
    }

    @Override // android.icu.util.BasicTimeZone
    public TimeZoneTransition getPreviousTransition(long base, boolean inclusive) {
        TimeZoneTransition tzt;
        TimeZoneTransition result;
        TimeZoneTransition tzt2;
        complete();
        if (this.historicTransitions == null) {
            return null;
        }
        TimeZoneTransition tzt3 = this.historicTransitions.get(0);
        long tt = tzt3.getTime();
        if (inclusive && tt == base) {
            result = tzt3;
        } else {
            if (tt >= base) {
                return null;
            }
            int idx = this.historicTransitions.size() - 1;
            TimeZoneTransition tzt4 = this.historicTransitions.get(idx);
            long tt2 = tzt4.getTime();
            if (inclusive && tt2 == base) {
                result = tzt4;
            } else if (tt2 < base) {
                if (this.finalRules == null) {
                    tzt2 = tzt4;
                } else {
                    Date start0 = this.finalRules[0].getPreviousStart(base, this.finalRules[1].getRawOffset(), this.finalRules[1].getDSTSavings(), inclusive);
                    Date start1 = this.finalRules[1].getPreviousStart(base, this.finalRules[0].getRawOffset(), this.finalRules[0].getDSTSavings(), inclusive);
                    if (start1.before(start0)) {
                        tzt2 = new TimeZoneTransition(start0.getTime(), this.finalRules[1], this.finalRules[0]);
                    } else {
                        tzt2 = new TimeZoneTransition(start1.getTime(), this.finalRules[0], this.finalRules[1]);
                    }
                }
                result = tzt2;
            } else {
                for (int idx2 = idx - 1; idx2 >= 0; idx2--) {
                    tzt4 = this.historicTransitions.get(idx2);
                    tt2 = tzt4.getTime();
                    if (tt2 < base || (inclusive && tt2 == base)) {
                        tzt = tzt4;
                        break;
                    }
                }
                tzt = tzt4;
                result = tzt;
            }
        }
        TimeZoneRule from = result.getFrom();
        TimeZoneRule to = result.getTo();
        if (from.getRawOffset() == to.getRawOffset() && from.getDSTSavings() == to.getDSTSavings()) {
            return getPreviousTransition(result.getTime(), false);
        }
        return result;
    }

    @Override // android.icu.util.TimeZone
    public Object clone() {
        if (isFrozen()) {
            return this;
        }
        return cloneAsThawed();
    }

    private void complete() {
        long lastTransitionTime;
        boolean z;
        TimeZoneRule nextRule;
        Date d;
        int curDstSavings;
        int curDstSavings2;
        if (this.upToDate) {
            return;
        }
        if (this.finalRules != null && this.finalRules[1] == null) {
            throw new IllegalStateException("Incomplete final rules");
        }
        if (this.historicRules == null && this.finalRules == null) {
            z = true;
        } else {
            TimeZoneRule curRule = this.initialRule;
            long lastTransitionTime2 = Grego.MIN_MILLIS;
            if (this.historicRules == null) {
                lastTransitionTime = -184303902528000000L;
            } else {
                BitSet done = new BitSet(this.historicRules.size());
                while (true) {
                    int curStdOffset = curRule.getRawOffset();
                    int i = curRule.getDSTSavings();
                    long nextTransitionTime = 183882168921600000L;
                    TimeZoneRule nextRule2 = null;
                    int i2 = 0;
                    while (i2 < this.historicRules.size()) {
                        if (done.get(i2)) {
                            curDstSavings = i;
                            curDstSavings2 = i2;
                        } else {
                            TimeZoneRule r = this.historicRules.get(i2);
                            int i3 = i;
                            curDstSavings = i;
                            curDstSavings2 = i2;
                            Date d2 = r.getNextStart(lastTransitionTime2, curStdOffset, i3, false);
                            if (d2 == null) {
                                done.set(curDstSavings2);
                            } else if (r != curRule && (!r.getName().equals(curRule.getName()) || r.getRawOffset() != curRule.getRawOffset() || r.getDSTSavings() != curRule.getDSTSavings())) {
                                long tt = d2.getTime();
                                if (tt < nextTransitionTime) {
                                    nextTransitionTime = tt;
                                    nextRule2 = r;
                                }
                            }
                        }
                        i2 = curDstSavings2 + 1;
                        i = curDstSavings;
                    }
                    int curDstSavings3 = i;
                    if (nextRule2 == null) {
                        boolean bDoneAll = true;
                        int j = 0;
                        while (true) {
                            if (j >= this.historicRules.size()) {
                                break;
                            }
                            if (done.get(j)) {
                                j++;
                            } else {
                                bDoneAll = false;
                                break;
                            }
                        }
                        if (bDoneAll) {
                            break;
                        }
                    }
                    if (this.finalRules == null) {
                        nextRule = nextRule2;
                    } else {
                        for (int i4 = 0; i4 < 2; i4++) {
                            if (this.finalRules[i4] != curRule && (d = this.finalRules[i4].getNextStart(lastTransitionTime2, curStdOffset, curDstSavings3, false)) != null) {
                                long tt2 = d.getTime();
                                if (tt2 < nextTransitionTime) {
                                    nextTransitionTime = tt2;
                                    nextRule2 = this.finalRules[i4];
                                }
                            }
                        }
                        nextRule = nextRule2;
                    }
                    if (nextRule == null) {
                        break;
                    }
                    if (this.historicTransitions == null) {
                        this.historicTransitions = new ArrayList();
                    }
                    this.historicTransitions.add(new TimeZoneTransition(nextTransitionTime, curRule, nextRule));
                    lastTransitionTime2 = nextTransitionTime;
                    curRule = nextRule;
                }
                lastTransitionTime = lastTransitionTime2;
            }
            if (this.finalRules == null) {
                z = true;
            } else {
                if (this.historicTransitions == null) {
                    this.historicTransitions = new ArrayList();
                }
                Date d0 = this.finalRules[0].getNextStart(lastTransitionTime, curRule.getRawOffset(), curRule.getDSTSavings(), false);
                Date d1 = this.finalRules[1].getNextStart(lastTransitionTime, curRule.getRawOffset(), curRule.getDSTSavings(), false);
                if (d1.after(d0)) {
                    this.historicTransitions.add(new TimeZoneTransition(d0.getTime(), curRule, this.finalRules[0]));
                    z = true;
                    this.historicTransitions.add(new TimeZoneTransition(this.finalRules[1].getNextStart(d0.getTime(), this.finalRules[0].getRawOffset(), this.finalRules[0].getDSTSavings(), false).getTime(), this.finalRules[0], this.finalRules[1]));
                } else {
                    this.historicTransitions.add(new TimeZoneTransition(d1.getTime(), curRule, this.finalRules[1]));
                    z = true;
                    this.historicTransitions.add(new TimeZoneTransition(this.finalRules[0].getNextStart(d1.getTime(), this.finalRules[1].getRawOffset(), this.finalRules[1].getDSTSavings(), false).getTime(), this.finalRules[1], this.finalRules[0]));
                }
            }
        }
        this.upToDate = z;
    }

    private void getOffset(long time, boolean local, int NonExistingTimeOpt, int DuplicatedTimeOpt, int[] offsets) {
        complete();
        TimeZoneRule rule = null;
        if (this.historicTransitions == null) {
            rule = this.initialRule;
        } else {
            long tstart = getTransitionTime(this.historicTransitions.get(0), local, NonExistingTimeOpt, DuplicatedTimeOpt);
            if (time < tstart) {
                rule = this.initialRule;
            } else {
                int idx = this.historicTransitions.size() - 1;
                long tend = getTransitionTime(this.historicTransitions.get(idx), local, NonExistingTimeOpt, DuplicatedTimeOpt);
                if (time > tend) {
                    if (this.finalRules != null) {
                        rule = findRuleInFinal(time, local, NonExistingTimeOpt, DuplicatedTimeOpt);
                    }
                    if (rule == null) {
                        rule = this.historicTransitions.get(idx).getTo();
                    }
                } else {
                    while (idx >= 0 && time < getTransitionTime(this.historicTransitions.get(idx), local, NonExistingTimeOpt, DuplicatedTimeOpt)) {
                        idx--;
                    }
                    rule = this.historicTransitions.get(idx).getTo();
                }
            }
        }
        offsets[0] = rule.getRawOffset();
        offsets[1] = rule.getDSTSavings();
    }

    private TimeZoneRule findRuleInFinal(long time, boolean local, int NonExistingTimeOpt, int DuplicatedTimeOpt) {
        if (this.finalRules == null || this.finalRules.length != 2 || this.finalRules[0] == null || this.finalRules[1] == null) {
            return null;
        }
        long base = time;
        if (local) {
            int localDelta = getLocalDelta(this.finalRules[1].getRawOffset(), this.finalRules[1].getDSTSavings(), this.finalRules[0].getRawOffset(), this.finalRules[0].getDSTSavings(), NonExistingTimeOpt, DuplicatedTimeOpt);
            base -= localDelta;
        }
        Date start0 = this.finalRules[0].getPreviousStart(base, this.finalRules[1].getRawOffset(), this.finalRules[1].getDSTSavings(), true);
        long base2 = time;
        if (local) {
            int localDelta2 = getLocalDelta(this.finalRules[0].getRawOffset(), this.finalRules[0].getDSTSavings(), this.finalRules[1].getRawOffset(), this.finalRules[1].getDSTSavings(), NonExistingTimeOpt, DuplicatedTimeOpt);
            base2 -= localDelta2;
        }
        Date start1 = this.finalRules[1].getPreviousStart(base2, this.finalRules[0].getRawOffset(), this.finalRules[0].getDSTSavings(), true);
        if (start0 != null && start1 != null) {
            return start0.after(start1) ? this.finalRules[0] : this.finalRules[1];
        }
        if (start0 != null) {
            return this.finalRules[0];
        }
        if (start1 != null) {
            return this.finalRules[1];
        }
        return null;
    }

    private static long getTransitionTime(TimeZoneTransition tzt, boolean local, int NonExistingTimeOpt, int DuplicatedTimeOpt) {
        long time = tzt.getTime();
        if (local) {
            return time + getLocalDelta(tzt.getFrom().getRawOffset(), tzt.getFrom().getDSTSavings(), tzt.getTo().getRawOffset(), tzt.getTo().getDSTSavings(), NonExistingTimeOpt, DuplicatedTimeOpt);
        }
        return time;
    }

    private static int getLocalDelta(int rawBefore, int dstBefore, int rawAfter, int dstAfter, int NonExistingTimeOpt, int DuplicatedTimeOpt) {
        int offsetBefore = rawBefore + dstBefore;
        int offsetAfter = rawAfter + dstAfter;
        boolean stdToDst = false;
        boolean dstToStd = dstBefore != 0 && dstAfter == 0;
        if (dstBefore == 0 && dstAfter != 0) {
            stdToDst = true;
        }
        if (offsetAfter - offsetBefore >= 0) {
            if (((NonExistingTimeOpt & 3) == 1 && dstToStd) || ((NonExistingTimeOpt & 3) == 3 && stdToDst)) {
                return offsetBefore;
            }
            if (((NonExistingTimeOpt & 3) == 1 && stdToDst) || ((NonExistingTimeOpt & 3) == 3 && dstToStd)) {
                return offsetAfter;
            }
            if ((NonExistingTimeOpt & 12) == 12) {
                return offsetBefore;
            }
            return offsetAfter;
        }
        if (((DuplicatedTimeOpt & 3) == 1 && dstToStd) || ((DuplicatedTimeOpt & 3) == 3 && stdToDst)) {
            return offsetAfter;
        }
        if (((DuplicatedTimeOpt & 3) == 1 && stdToDst) || ((DuplicatedTimeOpt & 3) == 3 && dstToStd)) {
            return offsetBefore;
        }
        if ((DuplicatedTimeOpt & 12) == 4) {
            return offsetBefore;
        }
        return offsetAfter;
    }

    @Override // android.icu.util.TimeZone, android.icu.util.Freezable
    public boolean isFrozen() {
        return this.isFrozen;
    }

    @Override // android.icu.util.TimeZone, android.icu.util.Freezable
    public TimeZone freeze() {
        complete();
        this.isFrozen = true;
        return this;
    }

    @Override // android.icu.util.TimeZone, android.icu.util.Freezable
    public TimeZone cloneAsThawed() {
        RuleBasedTimeZone tz = (RuleBasedTimeZone) super.cloneAsThawed();
        if (this.historicRules != null) {
            tz.historicRules = new ArrayList(this.historicRules);
        }
        if (this.finalRules != null) {
            tz.finalRules = (AnnualTimeZoneRule[]) this.finalRules.clone();
        }
        tz.isFrozen = false;
        return tz;
    }
}
