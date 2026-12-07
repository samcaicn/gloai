package com.yunke.versioncontrol.utils;
public class TimeUtil {
    public static final String LOCATION_DATE_TIME_FORMATE = "yyyy-MM-dd HH:mm:ss";
    public static final String LOCATION_DATE_TIME_FORMATE1 = "yyyyMMddHHmmss";
    public static final int LOCATION_DEFAULT_END_HOUR = 21;
    public static final int LOCATION_DEFAULT_START_HOUR = 8;
    private static final String TAG = "TimeUtil";
    public static final String TIME_FORMAT_STANDARD = "yyyy-MM-dd HH:mm:ss";

    public TimeUtil()
    {
        return;
    }

    public static String getDateString(long p2)
    {
        return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date(p2));
    }

    public static String getDateTimeFromLong(long p2)
    {
        if (p2 > 0) {
            return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date(p2));
        } else {
            return "";
        }
    }

    public static int getDayOfHour()
    {
        return java.time.LocalTime.now().getHour();
    }

    public static int getDayOfMinute()
    {
        return java.time.LocalTime.now().getMinute();
    }

    public static int getDayOfSecond()
    {
        return java.time.LocalTime.now().getSecond();
    }

    public static int getDayOfWeek()
    {
        return java.time.LocalDate.now().getDayOfWeek().getValue();
    }

    public static String stampToDate(long p2)
    {
        try {
            return new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date(p2));
        } catch (int v2_3) {
            B2.a.v(v2_3, new StringBuilder("stampToDate caught > "), com.yunke.versioncontrol.utils.TimeUtil.TAG, v2_3);
            return 0;
        }
    }
}
