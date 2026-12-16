package android.icu.impl;

import android.icu.lang.UCharacterEnums;
import android.icu.util.AnnualTimeZoneRule;
import android.icu.util.BasicTimeZone;
import android.icu.util.DateTimeRule;
import android.icu.util.InitialTimeZoneRule;
import android.icu.util.SimpleTimeZone;
import android.icu.util.TimeArrayTimeZoneRule;
import android.icu.util.TimeZone;
import android.icu.util.TimeZoneRule;
import android.icu.util.TimeZoneTransition;
import android.icu.util.UResourceBundle;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Date;
import java.util.MissingResourceException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class OlsonTimeZone extends BasicTimeZone {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEBUG = ICUDebug.enabled("olson");
    private static final int MAX_OFFSET_SECONDS = 86400;
    private static final int SECONDS_PER_DAY = 86400;
    private static final String ZONEINFORES = "zoneinfo64";
    private static final int currentSerialVersion = 1;
    static final long serialVersionUID = -6281977362477515376L;
    private volatile String canonicalID;
    private double finalStartMillis;
    private int finalStartYear;
    private SimpleTimeZone finalZone;
    private transient SimpleTimeZone finalZoneWithStartYear;
    private transient TimeZoneTransition firstFinalTZTransition;
    private transient TimeZoneTransition firstTZTransition;
    private transient int firstTZTransitionIdx;
    private transient TimeArrayTimeZoneRule[] historicRules;
    private transient InitialTimeZoneRule initialRule;
    private volatile transient boolean isFrozen;
    private int serialVersionOnStream;
    private int transitionCount;
    private transient boolean transitionRulesInitialized;
    private long[] transitionTimes64;
    private int typeCount;
    private byte[] typeMapData;
    private int[] typeOffsets;

    @Override // android.icu.util.TimeZone
    public int getOffset(int era, int year, int month, int day, int dayOfWeek, int milliseconds) {
        if (month < 0 || month > 11) {
            throw new IllegalArgumentException("Month is not in the legal range: " + month);
        }
        return getOffset(era, year, month, day, dayOfWeek, milliseconds, Grego.monthLength(year, month));
    }

    public int getOffset(int era, int year, int month, int dom, int dow, int millis, int monthLength) {
        int year2;
        if (era == 1 || era == 0) {
            if (month >= 0 && month <= 11 && dom >= 1 && dom <= monthLength && dow >= 1 && dow <= 7 && millis >= 0 && millis < 86400000 && monthLength >= 28 && monthLength <= 31) {
                if (era != 0) {
                    year2 = year;
                } else {
                    year2 = -year;
                }
                if (this.finalZone != null && year2 >= this.finalStartYear) {
                    return this.finalZone.getOffset(era, year2, month, dom, dow, millis);
                }
                long time = (Grego.fieldsToDay(year2, month, dom) * CalendarAstronomer.DAY_MS) + millis;
                int[] offsets = new int[2];
                getHistoricalOffset(time, true, 3, 1, offsets);
                return offsets[0] + offsets[1];
            }
        }
        throw new IllegalArgumentException();
    }

    @Override // android.icu.util.TimeZone
    public void setRawOffset(int offsetMillis) {
        DateTimeRule start;
        DateTimeRule end;
        int sav;
        TimeZoneTransition tzt;
        if (isFrozen()) {
            throw new UnsupportedOperationException("Attempt to modify a frozen OlsonTimeZone instance.");
        }
        if (getRawOffset() == offsetMillis) {
            return;
        }
        long current = System.currentTimeMillis();
        if (current < this.finalStartMillis) {
            SimpleTimeZone stz = new SimpleTimeZone(offsetMillis, getID());
            boolean bDst = useDaylightTime();
            if (bDst) {
                TimeZoneRule[] currentRules = getSimpleTimeZoneRulesNear(current);
                if (currentRules.length != 3 && (tzt = getPreviousTransition(current, false)) != null) {
                    currentRules = getSimpleTimeZoneRulesNear(tzt.getTime() - 1);
                }
                if (currentRules.length == 3 && (currentRules[1] instanceof AnnualTimeZoneRule) && (currentRules[2] instanceof AnnualTimeZoneRule)) {
                    AnnualTimeZoneRule r1 = (AnnualTimeZoneRule) currentRules[1];
                    AnnualTimeZoneRule r2 = (AnnualTimeZoneRule) currentRules[2];
                    int offset1 = r1.getRawOffset() + r1.getDSTSavings();
                    int offset2 = r2.getRawOffset() + r2.getDSTSavings();
                    if (offset1 > offset2) {
                        start = r1.getRule();
                        end = r2.getRule();
                        sav = offset1 - offset2;
                    } else {
                        start = r2.getRule();
                        end = r1.getRule();
                        sav = offset2 - offset1;
                    }
                    stz.setStartRule(start.getRuleMonth(), start.getRuleWeekInMonth(), start.getRuleDayOfWeek(), start.getRuleMillisInDay());
                    stz.setEndRule(end.getRuleMonth(), end.getRuleWeekInMonth(), end.getRuleDayOfWeek(), end.getRuleMillisInDay());
                    stz.setDSTSavings(sav);
                } else {
                    stz.setStartRule(0, 1, 0);
                    stz.setEndRule(11, 31, 86399999);
                }
            }
            int[] fields = Grego.timeToFields(current, null);
            this.finalStartYear = fields[0];
            this.finalStartMillis = Grego.fieldsToDay(fields[0], 0, 1);
            if (bDst) {
                stz.setStartYear(this.finalStartYear);
            }
            this.finalZone = stz;
        } else {
            this.finalZone.setRawOffset(offsetMillis);
        }
        this.transitionRulesInitialized = false;
    }

    @Override // android.icu.util.TimeZone
    public Object clone() {
        if (isFrozen()) {
            return this;
        }
        return cloneAsThawed();
    }

    @Override // android.icu.util.TimeZone
    public void getOffset(long date, boolean local, int[] offsets) {
        if (this.finalZone != null && date >= this.finalStartMillis) {
            this.finalZone.getOffset(date, local, offsets);
        } else {
            getHistoricalOffset(date, local, 4, 12, offsets);
        }
    }

    @Override // android.icu.util.BasicTimeZone
    public void getOffsetFromLocal(long date, BasicTimeZone.LocalOption nonExistingTimeOpt, BasicTimeZone.LocalOption duplicatedTimeOpt, int[] offsets) {
        if (this.finalZone != null && date >= this.finalStartMillis) {
            this.finalZone.getOffsetFromLocal(date, nonExistingTimeOpt, duplicatedTimeOpt, offsets);
        } else {
            getHistoricalOffset(date, true, getLocalOptionValue(nonExistingTimeOpt), getLocalOptionValue(duplicatedTimeOpt), offsets);
        }
    }

    @Override // android.icu.util.TimeZone
    public int getRawOffset() {
        int[] ret = new int[2];
        getOffset(System.currentTimeMillis(), false, ret);
        return ret[0];
    }

    @Override // android.icu.util.TimeZone
    public boolean useDaylightTime() {
        long current = System.currentTimeMillis();
        if (this.finalZone != null && current >= this.finalStartMillis) {
            return this.finalZone != null && this.finalZone.useDaylightTime();
        }
        int[] fields = Grego.timeToFields(current, null);
        long start = Grego.fieldsToDay(fields[0], 0, 1) * 86400;
        long limit = Grego.fieldsToDay(fields[0] + 1, 0, 1) * 86400;
        for (int i = 0; i < this.transitionCount && this.transitionTimes64[i] < limit; i++) {
            if ((this.transitionTimes64[i] >= start && dstOffsetAt(i) != 0) || (this.transitionTimes64[i] > start && i > 0 && dstOffsetAt(i - 1) != 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.icu.util.TimeZone
    public boolean observesDaylightTime() {
        long current = System.currentTimeMillis();
        if (this.finalZone != null) {
            if (this.finalZone.useDaylightTime()) {
                return true;
            }
            if (current >= this.finalStartMillis) {
                return false;
            }
        }
        long currentSec = Grego.floorDivide(current, 1000L);
        int trsIdx = this.transitionCount - 1;
        if (dstOffsetAt(trsIdx) != 0) {
            return true;
        }
        while (trsIdx >= 0 && this.transitionTimes64[trsIdx] > currentSec) {
            if (dstOffsetAt(trsIdx - 1) != 0) {
                return true;
            }
            trsIdx--;
        }
        return false;
    }

    @Override // android.icu.util.TimeZone
    public int getDSTSavings() {
        if (this.finalZone != null) {
            return this.finalZone.getDSTSavings();
        }
        return super.getDSTSavings();
    }

    @Override // android.icu.util.TimeZone
    public boolean inDaylightTime(Date date) {
        int[] temp = new int[2];
        getOffset(date.getTime(), false, temp);
        return temp[1] != 0;
    }

    @Override // android.icu.util.TimeZone
    public boolean hasSameRules(TimeZone other) {
        if (this == other) {
            return true;
        }
        if (!super.hasSameRules(other) || !(other instanceof OlsonTimeZone)) {
            return false;
        }
        OlsonTimeZone o = (OlsonTimeZone) other;
        if (this.finalZone == null) {
            if (o.finalZone != null) {
                return false;
            }
        } else if (o.finalZone == null || this.finalStartYear != o.finalStartYear || !this.finalZone.hasSameRules(o.finalZone)) {
            return false;
        }
        return this.transitionCount == o.transitionCount && Arrays.equals(this.transitionTimes64, o.transitionTimes64) && this.typeCount == o.typeCount && Arrays.equals(this.typeMapData, o.typeMapData) && Arrays.equals(this.typeOffsets, o.typeOffsets);
    }

    public String getCanonicalID() {
        if (this.canonicalID == null) {
            synchronized (this) {
                if (this.canonicalID == null) {
                    this.canonicalID = getCanonicalID(getID());
                    if (this.canonicalID == null) {
                        this.canonicalID = getID();
                    }
                }
            }
        }
        return this.canonicalID;
    }

    private void constructEmpty() {
        this.transitionCount = 0;
        this.transitionTimes64 = null;
        this.typeMapData = null;
        this.typeCount = 1;
        this.typeOffsets = new int[]{0, 0};
        this.finalZone = null;
        this.finalStartYear = Integer.MAX_VALUE;
        this.finalStartMillis = Double.MAX_VALUE;
        this.transitionRulesInitialized = false;
    }

    public OlsonTimeZone(UResourceBundle top, UResourceBundle res, String id) {
        super(id);
        this.finalStartYear = Integer.MAX_VALUE;
        this.finalStartMillis = Double.MAX_VALUE;
        this.finalZone = null;
        this.canonicalID = null;
        this.serialVersionOnStream = 1;
        this.isFrozen = false;
        construct(top, res, id);
    }

    private void construct(UResourceBundle top, UResourceBundle res, String id) {
        String str;
        String str2;
        SimpleTimeZone simpleTimeZone;
        String str3 = "Invalid Format";
        if (top == null || res == null) {
            throw new IllegalArgumentException();
        }
        if (DEBUG) {
            System.out.println("OlsonTimeZone(" + res.getKey() + ")");
        }
        int[] transPost32 = null;
        int[] trans32 = null;
        int[] transPre32 = null;
        this.transitionCount = 0;
        try {
            UResourceBundle r = res.get("transPre32");
            transPre32 = r.getIntVector();
        } catch (MissingResourceException e) {
        }
        if (transPre32.length % 2 == 0) {
            this.transitionCount += transPre32.length / 2;
            try {
                UResourceBundle r2 = res.get("trans");
                trans32 = r2.getIntVector();
                this.transitionCount += trans32.length;
            } catch (MissingResourceException e2) {
            }
            try {
                UResourceBundle r3 = res.get("transPost32");
                transPost32 = r3.getIntVector();
            } catch (MissingResourceException e3) {
            }
            if (transPost32.length % 2 == 0) {
                this.transitionCount += transPost32.length / 2;
                if (this.transitionCount > 0) {
                    this.transitionTimes64 = new long[this.transitionCount];
                    int idx = 0;
                    if (transPre32 == null) {
                        str = "Invalid Format";
                    } else {
                        int i = 0;
                        for (int i2 = 2; i < transPre32.length / i2; i2 = 2) {
                            this.transitionTimes64[idx] = (transPre32[(i * 2) + 1] & 4294967295L) | ((transPre32[i * 2] & 4294967295L) << 32);
                            i++;
                            idx++;
                            str3 = str3;
                        }
                        str = str3;
                    }
                    if (trans32 != null) {
                        int i3 = 0;
                        while (i3 < trans32.length) {
                            this.transitionTimes64[idx] = trans32[i3];
                            i3++;
                            idx++;
                        }
                    }
                    if (transPost32 != null) {
                        int i4 = 0;
                        while (i4 < transPost32.length / 2) {
                            this.transitionTimes64[idx] = (transPost32[(i4 * 2) + 1] & 4294967295L) | ((transPost32[i4 * 2] & 4294967295L) << 32);
                            i4++;
                            idx++;
                            trans32 = trans32;
                            transPost32 = transPost32;
                        }
                    }
                } else {
                    str = "Invalid Format";
                    this.transitionTimes64 = null;
                }
                UResourceBundle r4 = res.get("typeOffsets");
                this.typeOffsets = r4.getIntVector();
                if (this.typeOffsets.length >= 2 && this.typeOffsets.length <= 32766 && this.typeOffsets.length % 2 == 0) {
                    this.typeCount = this.typeOffsets.length / 2;
                    if (this.transitionCount > 0) {
                        UResourceBundle r5 = res.get("typeMap");
                        this.typeMapData = r5.getBinary(null);
                        if (this.typeMapData == null || this.typeMapData.length != this.transitionCount) {
                            throw new IllegalArgumentException(str);
                        }
                        str2 = str;
                        simpleTimeZone = null;
                    } else {
                        str2 = str;
                        simpleTimeZone = null;
                        this.typeMapData = null;
                    }
                    this.finalZone = simpleTimeZone;
                    this.finalStartYear = Integer.MAX_VALUE;
                    this.finalStartMillis = Double.MAX_VALUE;
                    try {
                        String ruleID = res.getString("finalRule");
                        UResourceBundle r6 = res.get("finalRaw");
                        int ruleRaw = r6.getInt() * 1000;
                        UResourceBundle r7 = loadRule(top, ruleID);
                        int[] ruleData = r7.getIntVector();
                        if (ruleData != null && ruleData.length == 11) {
                            this.finalZone = new SimpleTimeZone(ruleRaw, id, ruleData[0], ruleData[1], ruleData[2], ruleData[3] * 1000, ruleData[4], ruleData[5], ruleData[6], ruleData[7], ruleData[8] * 1000, ruleData[9], ruleData[10] * 1000);
                            UResourceBundle r8 = res.get("finalYear");
                            this.finalStartYear = r8.getInt();
                            this.finalStartMillis = Grego.fieldsToDay(this.finalStartYear, 0, 1) * CalendarAstronomer.DAY_MS;
                            return;
                        }
                        throw new IllegalArgumentException(str2);
                    } catch (MissingResourceException e4) {
                        if (0 != 0) {
                            throw new IllegalArgumentException(str2);
                        }
                        return;
                    }
                }
                throw new IllegalArgumentException(str);
            }
            throw new IllegalArgumentException("Invalid Format");
        }
        throw new IllegalArgumentException("Invalid Format");
    }

    public OlsonTimeZone(String id) {
        super(id);
        this.finalStartYear = Integer.MAX_VALUE;
        this.finalStartMillis = Double.MAX_VALUE;
        this.finalZone = null;
        this.canonicalID = null;
        this.serialVersionOnStream = 1;
        this.isFrozen = false;
        UResourceBundle top = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, ZONEINFORES, ICUResourceBundle.ICU_DATA_CLASS_LOADER);
        UResourceBundle res = ZoneMeta.openOlsonResource(top, id);
        construct(top, res, id);
    }

    @Override // android.icu.util.TimeZone
    public void setID(String id) {
        if (isFrozen()) {
            throw new UnsupportedOperationException("Attempt to modify a frozen OlsonTimeZone instance.");
        }
        if (this.canonicalID == null) {
            this.canonicalID = getCanonicalID(getID());
            if (this.canonicalID == null) {
                this.canonicalID = getID();
            }
        }
        if (this.finalZone != null) {
            this.finalZone.setID(id);
        }
        super.setID(id);
        this.transitionRulesInitialized = false;
    }

    private void getHistoricalOffset(long date, boolean local, int NonExistingTimeOpt, int DuplicatedTimeOpt, int[] offsets) {
        int i = 0;
        int i2 = 1;
        if (this.transitionCount != 0) {
            long sec = Grego.floorDivide(date, 1000L);
            if (!local && sec < this.transitionTimes64[0]) {
                offsets[0] = initialRawOffset() * 1000;
                offsets[1] = initialDstOffset() * 1000;
                return;
            }
            int transIdx = this.transitionCount - 1;
            while (transIdx >= 0) {
                long transition = this.transitionTimes64[transIdx];
                if (local && sec >= transition - 86400) {
                    int offsetBefore = zoneOffsetAt(transIdx - 1);
                    int i3 = dstOffsetAt(transIdx + (-1)) != 0 ? i2 : i;
                    int offsetAfter = zoneOffsetAt(transIdx);
                    int i4 = dstOffsetAt(transIdx) != 0 ? i2 : i;
                    int i5 = (i3 == 0 || i4 != 0) ? i : i2;
                    int i6 = (i3 != 0 || i4 == 0) ? i : i2;
                    transition = offsetAfter - offsetBefore >= 0 ? (((NonExistingTimeOpt & 3) != i2 || i5 == 0) && ((NonExistingTimeOpt & 3) != 3 || i6 == 0)) ? (((NonExistingTimeOpt & 3) != 1 || i6 == 0) && ((NonExistingTimeOpt & 3) != 3 || i5 == 0)) ? (NonExistingTimeOpt & 12) == 12 ? transition + offsetBefore : transition + offsetAfter : transition + offsetAfter : transition + offsetBefore : (((DuplicatedTimeOpt & 3) != 1 || i5 == 0) && ((DuplicatedTimeOpt & 3) != 3 || i6 == 0)) ? (((DuplicatedTimeOpt & 3) != 1 || i6 == 0) && ((DuplicatedTimeOpt & 3) != 3 || i5 == 0)) ? (DuplicatedTimeOpt & 12) == 4 ? transition + offsetBefore : transition + offsetAfter : transition + offsetBefore : transition + offsetAfter;
                }
                if (sec >= transition) {
                    break;
                }
                transIdx--;
                i = 0;
                i2 = 1;
            }
            offsets[0] = rawOffsetAt(transIdx) * 1000;
            offsets[1] = dstOffsetAt(transIdx) * 1000;
            return;
        }
        offsets[0] = initialRawOffset() * 1000;
        offsets[1] = initialDstOffset() * 1000;
    }

    private int getInt(byte val) {
        return val & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED;
    }

    private int zoneOffsetAt(int transIdx) {
        int typeIdx = transIdx >= 0 ? getInt(this.typeMapData[transIdx]) * 2 : 0;
        return this.typeOffsets[typeIdx] + this.typeOffsets[typeIdx + 1];
    }

    private int rawOffsetAt(int transIdx) {
        int typeIdx = transIdx >= 0 ? getInt(this.typeMapData[transIdx]) * 2 : 0;
        return this.typeOffsets[typeIdx];
    }

    private int dstOffsetAt(int transIdx) {
        int typeIdx = transIdx >= 0 ? getInt(this.typeMapData[transIdx]) * 2 : 0;
        return this.typeOffsets[typeIdx + 1];
    }

    private int initialRawOffset() {
        return this.typeOffsets[0];
    }

    private int initialDstOffset() {
        return this.typeOffsets[1];
    }

    public String toString() {
        StringBuilder buf = new StringBuilder();
        buf.append(super.toString());
        buf.append('[');
        buf.append("transitionCount=" + this.transitionCount);
        buf.append(",typeCount=" + this.typeCount);
        buf.append(",transitionTimes=");
        if (this.transitionTimes64 != null) {
            buf.append('[');
            for (int i = 0; i < this.transitionTimes64.length; i++) {
                if (i > 0) {
                    buf.append(',');
                }
                buf.append(Long.toString(this.transitionTimes64[i]));
            }
            buf.append(']');
        } else {
            buf.append("null");
        }
        buf.append(",typeOffsets=");
        if (this.typeOffsets != null) {
            buf.append('[');
            for (int i2 = 0; i2 < this.typeOffsets.length; i2++) {
                if (i2 > 0) {
                    buf.append(',');
                }
                buf.append(Integer.toString(this.typeOffsets[i2]));
            }
            buf.append(']');
        } else {
            buf.append("null");
        }
        buf.append(",typeMapData=");
        if (this.typeMapData != null) {
            buf.append('[');
            for (int i3 = 0; i3 < this.typeMapData.length; i3++) {
                if (i3 > 0) {
                    buf.append(',');
                }
                buf.append(Byte.toString(this.typeMapData[i3]));
            }
        } else {
            buf.append("null");
        }
        buf.append(",finalStartYear=" + this.finalStartYear);
        buf.append(",finalStartMillis=" + this.finalStartMillis);
        buf.append(",finalZone=" + this.finalZone);
        buf.append(']');
        return buf.toString();
    }

    private static UResourceBundle loadRule(UResourceBundle top, String ruleid) {
        UResourceBundle r = top.get("Rules");
        return r.get(ruleid);
    }

    @Override // android.icu.util.TimeZone
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        OlsonTimeZone z = (OlsonTimeZone) obj;
        if (!Utility.arrayEquals(this.typeMapData, (Object) z.typeMapData)) {
            if (this.finalStartYear != z.finalStartYear) {
                return false;
            }
            if ((this.finalZone != null || z.finalZone != null) && (this.finalZone == null || z.finalZone == null || !this.finalZone.equals(z.finalZone) || this.transitionCount != z.transitionCount || this.typeCount != z.typeCount || !Utility.arrayEquals((Object) this.transitionTimes64, (Object) z.transitionTimes64) || !Utility.arrayEquals(this.typeOffsets, (Object) z.typeOffsets) || !Utility.arrayEquals(this.typeMapData, (Object) z.typeMapData))) {
                return false;
            }
        }
        return true;
    }

    @Override // android.icu.util.TimeZone
    public int hashCode() {
        int ret = (int) (((this.finalStartYear ^ ((this.finalStartYear >>> 4) + this.transitionCount)) ^ ((this.transitionCount >>> 6) + this.typeCount)) ^ ((((this.typeCount >>> 8) + Double.doubleToLongBits(this.finalStartMillis)) + (this.finalZone == null ? 0 : this.finalZone.hashCode())) + super.hashCode()));
        if (this.transitionTimes64 != null) {
            for (int i = 0; i < this.transitionTimes64.length; i++) {
                ret = (int) (ret + (this.transitionTimes64[i] ^ (this.transitionTimes64[i] >>> 8)));
            }
        }
        for (int i2 = 0; i2 < this.typeOffsets.length; i2++) {
            ret += this.typeOffsets[i2] ^ (this.typeOffsets[i2] >>> 8);
        }
        if (this.typeMapData != null) {
            for (int i3 = 0; i3 < this.typeMapData.length; i3++) {
                ret += this.typeMapData[i3] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED;
            }
        }
        return ret;
    }

    @Override // android.icu.util.BasicTimeZone
    public TimeZoneTransition getNextTransition(long base, boolean inclusive) {
        initTransitionRules();
        if (this.finalZone != null) {
            if (inclusive && base == this.firstFinalTZTransition.getTime()) {
                return this.firstFinalTZTransition;
            }
            if (base >= this.firstFinalTZTransition.getTime()) {
                if (this.finalZone.useDaylightTime()) {
                    return this.finalZoneWithStartYear.getNextTransition(base, inclusive);
                }
                return null;
            }
        }
        if (this.historicRules == null) {
            return null;
        }
        int ttidx = this.transitionCount;
        while (true) {
            ttidx--;
            if (ttidx < this.firstTZTransitionIdx) {
                break;
            }
            long t = this.transitionTimes64[ttidx] * 1000;
            if (base > t || (!inclusive && base == t)) {
                break;
            }
        }
        if (ttidx == this.transitionCount - 1) {
            return this.firstFinalTZTransition;
        }
        if (ttidx < this.firstTZTransitionIdx) {
            return this.firstTZTransition;
        }
        TimeZoneRule to = this.historicRules[getInt(this.typeMapData[ttidx + 1])];
        TimeZoneRule from = this.historicRules[getInt(this.typeMapData[ttidx])];
        long startTime = this.transitionTimes64[ttidx + 1] * 1000;
        if (from.getName().equals(to.getName()) && from.getRawOffset() == to.getRawOffset() && from.getDSTSavings() == to.getDSTSavings()) {
            return getNextTransition(startTime, false);
        }
        return new TimeZoneTransition(startTime, from, to);
    }

    @Override // android.icu.util.BasicTimeZone
    public TimeZoneTransition getPreviousTransition(long base, boolean inclusive) {
        initTransitionRules();
        if (this.finalZone != null) {
            if (inclusive && base == this.firstFinalTZTransition.getTime()) {
                return this.firstFinalTZTransition;
            }
            if (base > this.firstFinalTZTransition.getTime()) {
                if (this.finalZone.useDaylightTime()) {
                    return this.finalZoneWithStartYear.getPreviousTransition(base, inclusive);
                }
                return this.firstFinalTZTransition;
            }
        }
        if (this.historicRules == null) {
            return null;
        }
        int ttidx = this.transitionCount;
        while (true) {
            ttidx--;
            if (ttidx < this.firstTZTransitionIdx) {
                break;
            }
            long t = this.transitionTimes64[ttidx] * 1000;
            if (base > t || (inclusive && base == t)) {
                break;
            }
        }
        if (ttidx < this.firstTZTransitionIdx) {
            return null;
        }
        if (ttidx == this.firstTZTransitionIdx) {
            return this.firstTZTransition;
        }
        TimeZoneRule to = this.historicRules[getInt(this.typeMapData[ttidx])];
        TimeZoneRule from = this.historicRules[getInt(this.typeMapData[ttidx - 1])];
        long startTime = this.transitionTimes64[ttidx] * 1000;
        if (from.getName().equals(to.getName()) && from.getRawOffset() == to.getRawOffset() && from.getDSTSavings() == to.getDSTSavings()) {
            return getPreviousTransition(startTime, false);
        }
        return new TimeZoneTransition(startTime, from, to);
    }

    @Override // android.icu.util.BasicTimeZone
    public TimeZoneRule[] getTimeZoneRules() {
        initTransitionRules();
        int size = 1;
        if (this.historicRules != null) {
            for (int i = 0; i < this.historicRules.length; i++) {
                if (this.historicRules[i] != null) {
                    size++;
                }
            }
        }
        if (this.finalZone != null) {
            if (this.finalZone.useDaylightTime()) {
                size += 2;
            } else {
                size++;
            }
        }
        TimeZoneRule[] rules = new TimeZoneRule[size];
        int idx = 0 + 1;
        rules[0] = this.initialRule;
        if (this.historicRules != null) {
            for (int i2 = 0; i2 < this.historicRules.length; i2++) {
                if (this.historicRules[i2] != null) {
                    rules[idx] = this.historicRules[i2];
                    idx++;
                }
            }
        }
        if (this.finalZone != null) {
            if (this.finalZone.useDaylightTime()) {
                TimeZoneRule[] stzr = this.finalZoneWithStartYear.getTimeZoneRules();
                int idx2 = idx + 1;
                rules[idx] = stzr[1];
                int i3 = idx2 + 1;
                rules[idx2] = stzr[2];
            } else {
                int i4 = idx + 1;
                rules[idx] = new TimeArrayTimeZoneRule(getID() + "(STD)", this.finalZone.getRawOffset(), 0, new long[]{(long) this.finalStartMillis}, 2);
            }
        }
        return rules;
    }

    private synchronized void initTransitionRules() {
        TimeZoneRule firstFinalRule;
        String dstName;
        if (this.transitionRulesInitialized) {
            return;
        }
        this.initialRule = null;
        this.firstTZTransition = null;
        this.firstFinalTZTransition = null;
        this.historicRules = null;
        this.firstTZTransitionIdx = 0;
        this.finalZoneWithStartYear = null;
        String stdName = getID() + "(STD)";
        String dstName2 = getID() + "(DST)";
        int raw = initialRawOffset() * 1000;
        int dst = initialDstOffset() * 1000;
        this.initialRule = new InitialTimeZoneRule(dst == 0 ? stdName : dstName2, raw, dst);
        if (this.transitionCount > 0) {
            int transitionIdx = 0;
            while (transitionIdx < this.transitionCount && getInt(this.typeMapData[transitionIdx]) == 0) {
                this.firstTZTransitionIdx++;
                transitionIdx++;
            }
            if (transitionIdx != this.transitionCount) {
                long[] times = new long[this.transitionCount];
                int typeIdx = 0;
                while (true) {
                    long j = 1000;
                    if (typeIdx >= this.typeCount) {
                        break;
                    }
                    int nTimes = 0;
                    int transitionIdx2 = this.firstTZTransitionIdx;
                    while (transitionIdx2 < this.transitionCount) {
                        if (typeIdx != getInt(this.typeMapData[transitionIdx2])) {
                            dstName = dstName2;
                        } else {
                            long tt = this.transitionTimes64[transitionIdx2] * j;
                            dstName = dstName2;
                            if (tt < this.finalStartMillis) {
                                times[nTimes] = tt;
                                nTimes++;
                            }
                        }
                        transitionIdx2++;
                        dstName2 = dstName;
                        j = 1000;
                    }
                    String dstName3 = dstName2;
                    if (nTimes > 0) {
                        long[] startTimes = new long[nTimes];
                        System.arraycopy(times, 0, startTimes, 0, nTimes);
                        int raw2 = this.typeOffsets[typeIdx * 2] * 1000;
                        int dst2 = this.typeOffsets[(typeIdx * 2) + 1] * 1000;
                        if (this.historicRules == null) {
                            this.historicRules = new TimeArrayTimeZoneRule[this.typeCount];
                        }
                        this.historicRules[typeIdx] = new TimeArrayTimeZoneRule(dst2 == 0 ? stdName : dstName3, raw2, dst2, startTimes, 2);
                    }
                    typeIdx++;
                    dstName2 = dstName3;
                }
                int typeIdx2 = getInt(this.typeMapData[this.firstTZTransitionIdx]);
                this.firstTZTransition = new TimeZoneTransition(this.transitionTimes64[this.firstTZTransitionIdx] * 1000, this.initialRule, this.historicRules[typeIdx2]);
            }
        }
        if (this.finalZone != null) {
            long startTime = (long) this.finalStartMillis;
            if (this.finalZone.useDaylightTime()) {
                this.finalZoneWithStartYear = (SimpleTimeZone) this.finalZone.clone();
                this.finalZoneWithStartYear.setStartYear(this.finalStartYear);
                TimeZoneTransition tzt = this.finalZoneWithStartYear.getNextTransition(startTime, false);
                firstFinalRule = tzt.getTo();
                startTime = tzt.getTime();
            } else {
                this.finalZoneWithStartYear = this.finalZone;
                firstFinalRule = new TimeArrayTimeZoneRule(this.finalZone.getID(), this.finalZone.getRawOffset(), 0, new long[]{startTime}, 2);
            }
            TimeZoneRule prevRule = null;
            if (this.transitionCount > 0) {
                prevRule = this.historicRules[getInt(this.typeMapData[this.transitionCount - 1])];
            }
            if (prevRule == null) {
                prevRule = this.initialRule;
            }
            this.firstFinalTZTransition = new TimeZoneTransition(startTime, prevRule, firstFinalRule);
        }
        this.transitionRulesInitialized = true;
    }

    private void readObject(ObjectInputStream stream) throws IOException, ClassNotFoundException {
        stream.defaultReadObject();
        if (this.serialVersionOnStream < 1) {
            boolean initialized = false;
            String tzid = getID();
            if (tzid != null) {
                try {
                    UResourceBundle top = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, ZONEINFORES, ICUResourceBundle.ICU_DATA_CLASS_LOADER);
                    UResourceBundle res = ZoneMeta.openOlsonResource(top, tzid);
                    construct(top, res, tzid);
                    initialized = true;
                } catch (Exception e) {
                }
            }
            if (!initialized) {
                constructEmpty();
            }
        }
        this.transitionRulesInitialized = false;
    }

    @Override // android.icu.util.TimeZone, android.icu.util.Freezable
    public boolean isFrozen() {
        return this.isFrozen;
    }

    @Override // android.icu.util.TimeZone, android.icu.util.Freezable
    public TimeZone freeze() {
        this.isFrozen = true;
        return this;
    }

    @Override // android.icu.util.TimeZone, android.icu.util.Freezable
    public TimeZone cloneAsThawed() {
        OlsonTimeZone tz = (OlsonTimeZone) super.cloneAsThawed();
        if (this.finalZone != null) {
            tz.finalZone = (SimpleTimeZone) this.finalZone.clone();
        }
        tz.isFrozen = false;
        return tz;
    }
}
