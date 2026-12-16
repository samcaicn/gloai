package android.icu.impl.duration.impl;

import android.icu.impl.duration.TimeUnit;
import android.icu.impl.duration.impl.DataRecord;
import android.icu.impl.duration.impl.Utils;
import android.icu.text.BreakIterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class PeriodFormatterData {
    private static final int FORM_DUAL = 2;
    private static final int FORM_HALF_SPELLED = 6;
    private static final int FORM_PAUCAL = 3;
    private static final int FORM_PLURAL = 0;
    private static final int FORM_SINGULAR = 1;
    private static final int FORM_SINGULAR_NO_OMIT = 5;
    private static final int FORM_SINGULAR_SPELLED = 4;
    public static boolean trace = false;
    final DataRecord dr;
    String localeName;

    public PeriodFormatterData(String localeName, DataRecord dr) {
        this.dr = dr;
        this.localeName = localeName;
        if (localeName == null) {
            throw new NullPointerException("localename is null");
        }
        if (dr == null) {
            throw new NullPointerException("data record is null");
        }
    }

    public int pluralization() {
        return this.dr.pl;
    }

    public boolean allowZero() {
        return this.dr.allowZero;
    }

    public boolean weeksAloneOnly() {
        return this.dr.weeksAloneOnly;
    }

    public int useMilliseconds() {
        return this.dr.useMilliseconds;
    }

    public boolean appendPrefix(int tl, int td, StringBuffer sb) {
        String prefix;
        if (this.dr.scopeData != null) {
            int ix = (tl * 3) + td;
            DataRecord.ScopeData sd = this.dr.scopeData[ix];
            if (sd != null && (prefix = sd.prefix) != null) {
                sb.append(prefix);
                return sd.requiresDigitPrefix;
            }
            return false;
        }
        return false;
    }

    public void appendSuffix(int tl, int td, StringBuffer sb) {
        String suffix;
        if (this.dr.scopeData != null) {
            int ix = (tl * 3) + td;
            DataRecord.ScopeData sd = this.dr.scopeData[ix];
            if (sd != null && (suffix = sd.suffix) != null) {
                if (trace) {
                    System.out.println("appendSuffix '" + suffix + "'");
                }
                sb.append(suffix);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x008f, code lost:
    
        if (r21 > 1000) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean appendUnit(android.icu.impl.duration.TimeUnit r20, int r21, int r22, int r23, boolean r24, boolean r25, boolean r26, boolean r27, boolean r28, java.lang.StringBuffer r29) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.duration.impl.PeriodFormatterData.appendUnit(android.icu.impl.duration.TimeUnit, int, int, int, boolean, boolean, boolean, boolean, boolean, java.lang.StringBuffer):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:67:0x009b. Please report as an issue. */
    public int appendCount(TimeUnit unit, boolean omitCount, boolean useDigitPrefix, int count, int cv, boolean useSep, String name, boolean last, StringBuffer sb) {
        String measure;
        String name2 = name;
        int cv2 = cv;
        if (cv2 == 2 && this.dr.halves == null) {
            cv2 = 0;
        }
        if (!omitCount && useDigitPrefix && this.dr.digitPrefix != null) {
            sb.append(this.dr.digitPrefix);
        }
        int index = unit.ordinal();
        switch (cv2) {
            case 0:
                if (!omitCount) {
                    appendInteger(count / 1000, 1, 10, sb);
                    break;
                }
                break;
            case 1:
                int val = count / 1000;
                if (unit == TimeUnit.MINUTE && ((this.dr.fiveMinutes != null || this.dr.fifteenMinutes != null) && val != 0 && val % 5 == 0)) {
                    if (this.dr.fifteenMinutes != null && (val == 15 || val == 45)) {
                        int val2 = val == 15 ? 1 : 3;
                        if (!omitCount) {
                            appendInteger(val2, 1, 10, sb);
                        }
                        name2 = this.dr.fifteenMinutes;
                        index = 8;
                        break;
                    } else if (this.dr.fiveMinutes != null) {
                        int val3 = val / 5;
                        if (!omitCount) {
                            appendInteger(val3, 1, 10, sb);
                        }
                        name2 = this.dr.fiveMinutes;
                        index = 9;
                        break;
                    }
                }
                if (!omitCount) {
                    appendInteger(val, 1, 10, sb);
                    break;
                }
                break;
            case 2:
                int v = count / BreakIterator.WORD_IDEO_LIMIT;
                int i = 0;
                if (v != 1 && !omitCount) {
                    appendCountValue(count, 1, 0, sb);
                }
                if ((v & 1) == 1) {
                    if (v == 1 && this.dr.halfNames != null && this.dr.halfNames[index] != null) {
                        sb.append(name2);
                        if (last) {
                            return index;
                        }
                        return -1;
                    }
                    int solox = v == 1 ? 0 : 1;
                    if (this.dr.genders != null && this.dr.halves.length > 2 && this.dr.genders[index] == 1) {
                        solox += 2;
                    }
                    if (this.dr.halfPlacements != null) {
                        i = this.dr.halfPlacements[solox & 1];
                    }
                    int hp = i;
                    String half = this.dr.halves[solox];
                    String measure2 = this.dr.measures == null ? null : this.dr.measures[index];
                    switch (hp) {
                        case 0:
                            sb.append(half);
                            break;
                        case 1:
                            if (measure2 != null) {
                                sb.append(measure2);
                                sb.append(half);
                                if (useSep && !omitCount) {
                                    sb.append(this.dr.countSep);
                                }
                                sb.append(name2);
                                return -1;
                            }
                            sb.append(name2);
                            sb.append(half);
                            if (last) {
                                return index;
                            }
                            return -1;
                        case 2:
                            if (measure2 != null) {
                                sb.append(measure2);
                            }
                            if (useSep && !omitCount) {
                                sb.append(this.dr.countSep);
                            }
                            sb.append(name2);
                            sb.append(half);
                            if (last) {
                                return index;
                            }
                            return -1;
                    }
                }
                break;
            default:
                int decimals = 1;
                switch (cv2) {
                    case 4:
                        decimals = 2;
                        break;
                    case 5:
                        decimals = 3;
                        break;
                }
                if (!omitCount) {
                    appendCountValue(count, 1, decimals, sb);
                    break;
                }
                break;
        }
        if (!omitCount && useSep) {
            sb.append(this.dr.countSep);
        }
        if (!omitCount && this.dr.measures != null && index < this.dr.measures.length && (measure = this.dr.measures[index]) != null) {
            sb.append(measure);
        }
        sb.append(name2);
        if (last) {
            return index;
        }
        return -1;
    }

    public void appendCountValue(int count, int integralDigits, int decimalDigits, StringBuffer sb) {
        int ival = count / 1000;
        if (decimalDigits == 0) {
            appendInteger(ival, integralDigits, 10, sb);
            return;
        }
        if (this.dr.requiresDigitSeparator && sb.length() > 0) {
            sb.append(' ');
        }
        appendDigits(ival, integralDigits, 10, sb);
        int dval = count % 1000;
        if (decimalDigits == 1) {
            dval /= 100;
        } else if (decimalDigits == 2) {
            dval /= 10;
        }
        sb.append(this.dr.decimalSep);
        appendDigits(dval, decimalDigits, decimalDigits, sb);
        if (this.dr.requiresDigitSeparator) {
            sb.append(' ');
        }
    }

    public void appendInteger(int num, int mindigits, int maxdigits, StringBuffer sb) {
        String name;
        if (this.dr.numberNames != null && num < this.dr.numberNames.length && (name = this.dr.numberNames[num]) != null) {
            sb.append(name);
            return;
        }
        if (this.dr.requiresDigitSeparator && sb.length() > 0) {
            sb.append(' ');
        }
        switch (this.dr.numberSystem) {
            case 0:
                appendDigits(num, mindigits, maxdigits, sb);
                break;
            case 1:
                sb.append(Utils.chineseNumber(num, Utils.ChineseDigits.TRADITIONAL));
                break;
            case 2:
                sb.append(Utils.chineseNumber(num, Utils.ChineseDigits.SIMPLIFIED));
                break;
            case 3:
                sb.append(Utils.chineseNumber(num, Utils.ChineseDigits.KOREAN));
                break;
        }
        if (this.dr.requiresDigitSeparator) {
            sb.append(' ');
        }
    }

    public void appendDigits(long num, int mindigits, int maxdigits, StringBuffer sb) {
        char[] buf = new char[maxdigits];
        int ix = maxdigits;
        while (ix > 0 && num > 0) {
            ix--;
            buf[ix] = (char) (this.dr.zero + (num % 10));
            num /= 10;
        }
        int e = maxdigits - mindigits;
        while (ix > e) {
            ix--;
            buf[ix] = this.dr.zero;
        }
        int e2 = maxdigits - ix;
        sb.append(buf, ix, e2);
    }

    public void appendSkippedUnit(StringBuffer sb) {
        if (this.dr.skippedUnitMarker != null) {
            sb.append(this.dr.skippedUnitMarker);
        }
    }

    public boolean appendUnitSeparator(TimeUnit timeUnit, boolean z, boolean z2, boolean z3, StringBuffer stringBuffer) {
        if ((z && this.dr.unitSep != null) || this.dr.shortUnitSep != null) {
            if (z && this.dr.unitSep != null) {
                int i = (z2 ? 2 : 0) + (z3 ? 1 : 0);
                stringBuffer.append(this.dr.unitSep[i]);
                return this.dr.unitSepRequiresDP != null && this.dr.unitSepRequiresDP[i];
            }
            stringBuffer.append(this.dr.shortUnitSep);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0154 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int computeForm(android.icu.impl.duration.TimeUnit r9, int r10, int r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.duration.impl.PeriodFormatterData.computeForm(android.icu.impl.duration.TimeUnit, int, int, boolean):int");
    }
}
