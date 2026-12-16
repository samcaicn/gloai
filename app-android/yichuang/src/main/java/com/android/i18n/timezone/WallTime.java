package com.android.i18n.timezone;

import java.util.GregorianCalendar;
import java.util.TimeZone;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class WallTime {
    private final GregorianCalendar calendar = new GregorianCalendar(0, 0, 0, 0, 0, 0);
    private int gmtOffsetSeconds;
    private int hour;
    private int isDst;
    private int minute;
    private int month;
    private int monthDay;
    private int second;
    private int weekDay;
    private int year;
    private int yearDay;

    public WallTime() {
        this.calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public void localtime(int timeSeconds, ZoneInfoData zoneInfo) {
        int offsetIndex;
        try {
            int offsetSeconds = zoneInfo.getRawOffset() / 1000;
            if (zoneInfo.mTransitions.length == 0) {
                offsetIndex = 0;
            } else {
                int offsetIndex2 = zoneInfo.findOffsetIndexForTimeInSeconds(timeSeconds);
                if (offsetIndex2 == -1) {
                    offsetSeconds = zoneInfo.getEarliestRawOffset() / 1000;
                    offsetIndex = 0;
                } else {
                    offsetSeconds += zoneInfo.mOffsets[offsetIndex2];
                    offsetIndex = zoneInfo.mIsDsts[offsetIndex2];
                }
            }
            int wallTimeSeconds = checked32BitAdd(timeSeconds, offsetSeconds);
            this.calendar.setTimeInMillis(wallTimeSeconds * 1000);
            copyFieldsFromCalendar();
            this.isDst = offsetIndex;
            this.gmtOffsetSeconds = offsetSeconds;
        } catch (CheckedArithmeticException e) {
        }
    }

    public int mktime(ZoneInfoData zoneInfo) {
        int i;
        if (this.isDst > 0) {
            this.isDst = 1;
            i = 1;
        } else if (this.isDst < 0) {
            this.isDst = -1;
            i = -1;
        } else {
            i = 0;
        }
        this.isDst = i;
        copyFieldsToCalendar();
        long longWallTimeSeconds = this.calendar.getTimeInMillis() / 1000;
        if (-2147483648L > longWallTimeSeconds || longWallTimeSeconds > 2147483647L) {
            return -1;
        }
        int wallTimeSeconds = (int) longWallTimeSeconds;
        try {
            int rawOffsetSeconds = zoneInfo.getRawOffset() / 1000;
            int rawTimeSeconds = checked32BitSubtract(wallTimeSeconds, rawOffsetSeconds);
            if (zoneInfo.mTransitions.length == 0) {
                if (this.isDst > 0) {
                    return -1;
                }
                copyFieldsFromCalendar();
                this.isDst = 0;
                this.gmtOffsetSeconds = rawOffsetSeconds;
                return rawTimeSeconds;
            }
            int initialTransitionIndex = zoneInfo.findTransitionIndex(rawTimeSeconds);
            if (this.isDst < 0) {
                Integer result = doWallTimeSearch(zoneInfo, initialTransitionIndex, wallTimeSeconds, true);
                if (result == null) {
                    return -1;
                }
                return result.intValue();
            }
            Integer result2 = doWallTimeSearch(zoneInfo, initialTransitionIndex, wallTimeSeconds, true);
            if (result2 == null) {
                result2 = doWallTimeSearch(zoneInfo, initialTransitionIndex, wallTimeSeconds, false);
            }
            if (result2 == null) {
                result2 = -1;
            }
            return result2.intValue();
        } catch (CheckedArithmeticException e) {
            return -1;
        }
    }

    private Integer tryOffsetAdjustments(ZoneInfoData zoneInfo, int oldWallTimeSeconds, OffsetInterval targetInterval, int transitionIndex, int isDstToFind) throws CheckedArithmeticException {
        int[] offsetsToTry = getOffsetsOfType(zoneInfo, transitionIndex, isDstToFind);
        for (int i : offsetsToTry) {
            int rawOffsetSeconds = zoneInfo.getRawOffset() / 1000;
            int jOffsetSeconds = i + rawOffsetSeconds;
            int targetIntervalOffsetSeconds = targetInterval.getTotalOffsetSeconds();
            int adjustmentSeconds = targetIntervalOffsetSeconds - jOffsetSeconds;
            int adjustedWallTimeSeconds = checked32BitAdd(oldWallTimeSeconds, adjustmentSeconds);
            if (targetInterval.containsWallTime(adjustedWallTimeSeconds)) {
                int returnValue = checked32BitSubtract(adjustedWallTimeSeconds, targetIntervalOffsetSeconds);
                this.calendar.setTimeInMillis(adjustedWallTimeSeconds * 1000);
                copyFieldsFromCalendar();
                this.isDst = targetInterval.getIsDst();
                this.gmtOffsetSeconds = targetIntervalOffsetSeconds;
                return Integer.valueOf(returnValue);
            }
        }
        return null;
    }

    private static int[] getOffsetsOfType(ZoneInfoData zoneInfo, int startIndex, int isDst) {
        int[] offsets = new int[zoneInfo.mOffsets.length + 1];
        boolean[] seen = new boolean[zoneInfo.mOffsets.length];
        int numFound = 0;
        int delta = 0;
        boolean clampTop = false;
        boolean clampBottom = false;
        while (true) {
            delta *= -1;
            if (delta >= 0) {
                delta++;
            }
            int transitionIndex = startIndex + delta;
            if (delta < 0 && transitionIndex < -1) {
                clampBottom = true;
            } else if (delta > 0 && transitionIndex >= zoneInfo.mTypes.length) {
                clampTop = true;
            } else if (transitionIndex == -1) {
                if (isDst == 0) {
                    offsets[numFound] = 0;
                    numFound++;
                }
            } else {
                int type = zoneInfo.mTypes[transitionIndex] & 255;
                if (!seen[type]) {
                    if (zoneInfo.mIsDsts[type] == isDst) {
                        offsets[numFound] = zoneInfo.mOffsets[type];
                        numFound++;
                    }
                    seen[type] = true;
                }
            }
            if (clampTop && clampBottom) {
                int[] toReturn = new int[numFound];
                System.arraycopy(offsets, 0, toReturn, 0, numFound);
                return toReturn;
            }
        }
    }

    private Integer doWallTimeSearch(ZoneInfoData zoneInfo, int initialTransitionIndex, int wallTimeSeconds, boolean mustMatchDst) throws CheckedArithmeticException {
        int transitionIndexDelta;
        OffsetInterval offsetInterval;
        OffsetInterval offsetInterval2;
        int loop = 0;
        boolean clampTop = false;
        boolean clampBottom = false;
        while (true) {
            int transitionIndexDelta2 = (loop + 1) / 2;
            if (loop % 2 != 1) {
                transitionIndexDelta = transitionIndexDelta2;
            } else {
                transitionIndexDelta = transitionIndexDelta2 * (-1);
            }
            int loop2 = loop + 1;
            if ((transitionIndexDelta <= 0 || !clampTop) && (transitionIndexDelta >= 0 || !clampBottom)) {
                int currentTransitionIndex = initialTransitionIndex + transitionIndexDelta;
                offsetInterval = OffsetInterval.create(zoneInfo, currentTransitionIndex);
                if (offsetInterval == null) {
                    clampTop = (transitionIndexDelta > 0) | clampTop;
                    clampBottom |= transitionIndexDelta < 0;
                } else {
                    if (mustMatchDst) {
                        if (!offsetInterval.containsWallTime(wallTimeSeconds)) {
                            offsetInterval2 = offsetInterval;
                        } else {
                            if (this.isDst == -1 || offsetInterval.getIsDst() == this.isDst) {
                                break;
                            }
                            offsetInterval2 = offsetInterval;
                        }
                    } else if (this.isDst == offsetInterval.getIsDst()) {
                        offsetInterval2 = offsetInterval;
                    } else {
                        int isDstToFind = this.isDst;
                        offsetInterval2 = offsetInterval;
                        Integer returnValue = tryOffsetAdjustments(zoneInfo, wallTimeSeconds, offsetInterval, currentTransitionIndex, isDstToFind);
                        if (returnValue != null) {
                            return returnValue;
                        }
                    }
                    if (transitionIndexDelta > 0) {
                        boolean endSearch = offsetInterval2.getEndWallTimeSeconds() - ((long) wallTimeSeconds) > 86400;
                        if (endSearch) {
                            clampTop = true;
                        }
                    } else if (transitionIndexDelta < 0) {
                        boolean endSearch2 = ((long) wallTimeSeconds) - offsetInterval2.getStartWallTimeSeconds() >= 86400;
                        if (endSearch2) {
                            clampBottom = true;
                        }
                    }
                }
            }
            if (!clampTop || !clampBottom) {
                loop = loop2;
            } else {
                return null;
            }
        }
        int totalOffsetSeconds = offsetInterval.getTotalOffsetSeconds();
        int returnValue2 = checked32BitSubtract(wallTimeSeconds, totalOffsetSeconds);
        copyFieldsFromCalendar();
        this.isDst = offsetInterval.getIsDst();
        this.gmtOffsetSeconds = totalOffsetSeconds;
        return Integer.valueOf(returnValue2);
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public void setMonthDay(int monthDay) {
        this.monthDay = monthDay;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public void setMinute(int minute) {
        this.minute = minute;
    }

    public void setSecond(int second) {
        this.second = second;
    }

    public void setWeekDay(int weekDay) {
        this.weekDay = weekDay;
    }

    public void setYearDay(int yearDay) {
        this.yearDay = yearDay;
    }

    public void setIsDst(int isDst) {
        this.isDst = isDst;
    }

    public void setGmtOffset(int gmtoff) {
        this.gmtOffsetSeconds = gmtoff;
    }

    public int getYear() {
        return this.year;
    }

    public int getMonth() {
        return this.month;
    }

    public int getMonthDay() {
        return this.monthDay;
    }

    public int getHour() {
        return this.hour;
    }

    public int getMinute() {
        return this.minute;
    }

    public int getSecond() {
        return this.second;
    }

    public int getWeekDay() {
        return this.weekDay;
    }

    public int getYearDay() {
        return this.yearDay;
    }

    public int getGmtOffset() {
        return this.gmtOffsetSeconds;
    }

    public int getIsDst() {
        return this.isDst;
    }

    private void copyFieldsToCalendar() {
        this.calendar.set(1, this.year);
        this.calendar.set(2, this.month);
        this.calendar.set(5, this.monthDay);
        this.calendar.set(11, this.hour);
        this.calendar.set(12, this.minute);
        this.calendar.set(13, this.second);
        this.calendar.set(14, 0);
    }

    private void copyFieldsFromCalendar() {
        this.year = this.calendar.get(1);
        this.month = this.calendar.get(2);
        this.monthDay = this.calendar.get(5);
        this.hour = this.calendar.get(11);
        this.minute = this.calendar.get(12);
        this.second = this.calendar.get(13);
        this.weekDay = this.calendar.get(7) - 1;
        this.yearDay = this.calendar.get(6) - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class OffsetInterval {
        private final int endWallTimeSeconds;
        private final int isDst;
        private final int startWallTimeSeconds;
        private final int totalOffsetSeconds;

        public static OffsetInterval create(ZoneInfoData zoneInfo, int transitionIndex) {
            int endWallTimeSeconds;
            if (transitionIndex < -1 || transitionIndex >= zoneInfo.mTransitions.length) {
                return null;
            }
            if (transitionIndex == -1) {
                int totalOffsetSeconds = zoneInfo.getEarliestRawOffset() / 1000;
                int endWallTimeSeconds2 = WallTime.saturated32BitAdd(zoneInfo.mTransitions[0], totalOffsetSeconds);
                if (Integer.MIN_VALUE == endWallTimeSeconds2) {
                    return null;
                }
                return new OffsetInterval(Integer.MIN_VALUE, endWallTimeSeconds2, 0, totalOffsetSeconds);
            }
            int rawOffsetSeconds = zoneInfo.getRawOffset() / 1000;
            int type = zoneInfo.mTypes[transitionIndex] & 255;
            int totalOffsetSeconds2 = zoneInfo.mOffsets[type] + rawOffsetSeconds;
            if (transitionIndex == zoneInfo.mTransitions.length - 1) {
                endWallTimeSeconds = Integer.MAX_VALUE;
            } else {
                endWallTimeSeconds = WallTime.saturated32BitAdd(zoneInfo.mTransitions[transitionIndex + 1], totalOffsetSeconds2);
            }
            int isDst = zoneInfo.mIsDsts[type];
            int startWallTimeSeconds = WallTime.saturated32BitAdd(zoneInfo.mTransitions[transitionIndex], totalOffsetSeconds2);
            if (startWallTimeSeconds == endWallTimeSeconds) {
                return null;
            }
            return new OffsetInterval(startWallTimeSeconds, endWallTimeSeconds, isDst, totalOffsetSeconds2);
        }

        private OffsetInterval(int startWallTimeSeconds, int endWallTimeSeconds, int isDst, int totalOffsetSeconds) {
            this.startWallTimeSeconds = startWallTimeSeconds;
            this.endWallTimeSeconds = endWallTimeSeconds;
            this.isDst = isDst;
            this.totalOffsetSeconds = totalOffsetSeconds;
        }

        public boolean containsWallTime(long wallTimeSeconds) {
            return wallTimeSeconds >= ((long) this.startWallTimeSeconds) && wallTimeSeconds < ((long) this.endWallTimeSeconds);
        }

        public int getIsDst() {
            return this.isDst;
        }

        public int getTotalOffsetSeconds() {
            return this.totalOffsetSeconds;
        }

        public long getEndWallTimeSeconds() {
            return this.endWallTimeSeconds;
        }

        public long getStartWallTimeSeconds() {
            return this.startWallTimeSeconds;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class CheckedArithmeticException extends Exception {
        private CheckedArithmeticException() {
        }
    }

    private static int checked32BitAdd(long a, int b) throws CheckedArithmeticException {
        long result = b + a;
        if (result != ((int) result)) {
            throw new CheckedArithmeticException();
        }
        return (int) result;
    }

    private static int checked32BitSubtract(long a, int b) throws CheckedArithmeticException {
        long result = a - b;
        if (result != ((int) result)) {
            throw new CheckedArithmeticException();
        }
        return (int) result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int saturated32BitAdd(long a, int b) {
        long result = b + a;
        if (result > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (result < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) result;
    }
}
