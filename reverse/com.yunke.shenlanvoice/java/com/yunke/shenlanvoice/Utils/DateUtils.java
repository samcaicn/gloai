package com.yunke.shenlanvoice.Utils;
public class DateUtils {

    public DateUtils()
    {
        return;
    }

    public static long StringTOLong(String p2)
    {
        try {
            if (!com.yunke.shenlanvoice.Utils.DateUtils.isNotEmptyWithTrim(p2)) {
                return 0;
            } else {
                return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(p2).getTime();
            }
        } catch (java.text.ParseException) {
            return 0;
        }
    }

    public static String formatTimestamp(String p8)
    {
        java.text.SimpleDateFormat v0_0 = Long.valueOf(p8).longValue();
        long v2_2 = (System.currentTimeMillis() - v0_0);
        if (v2_2 >= java.util.concurrent.TimeUnit.MINUTES.toMillis(1)) {
            long v4_1 = java.util.concurrent.TimeUnit.MILLISECONDS.toMinutes(v2_2);
            if (v4_1 >= 60) {
                long v4_2 = java.util.concurrent.TimeUnit.MILLISECONDS.toHours(v2_2);
                if (v4_2 >= 24) {
                    long v2_0 = java.util.concurrent.TimeUnit.MILLISECONDS.toDays(v2_2);
                    if (v2_0 >= 31) {
                        String v8_9 = java.util.Calendar.getInstance();
                        v8_9.setTimeInMillis(v0_0);
                        return new java.text.SimpleDateFormat("yyyy年MM月").format(v8_9.getTime());
                    } else {
                        return new StringBuilder().append(v2_0).append("天前").toString();
                    }
                } else {
                    return new StringBuilder().append(v4_2).append("小时前").toString();
                }
            } else {
                return new StringBuilder().append(v4_1).append("分钟前").toString();
            }
        } else {
            return "刚刚";
        }
    }

    public static String getCurrentMMDDHH()
    {
        return new java.text.SimpleDateFormat("MM月dd日HH时mm分").format(new java.util.Date());
    }

    public static String getCurrentTime()
    {
        return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date(System.currentTimeMillis()));
    }

    public static String getCurrentYMDTime()
    {
        return new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date(System.currentTimeMillis()));
    }

    public static java.util.Date getDateFromString(String p2)
    {
        try {
            int v2_1 = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(p2);
        } catch (Exception) {
            v2_1 = 0;
        }
        return v2_1;
    }

    public static String getyyyymmddString(long p2)
    {
        return new java.text.SimpleDateFormat("yyyy-MM-dd").format(Long.valueOf(p2));
    }

    public static boolean isNotEmptyWithTrim(String p0)
    {
        if ((p0 == 0) || (p0.trim().length() <= 0)) {
            int v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        return v0_3;
    }

    public static String millSecond2time(long p8)
    {
        if (p8 != 0) {
            p8 /= 1000;
        }
        String v8_7 = (p8 % 86400);
        String v4_2 = (v8_7 / 3600);
        String v8_1 = (v8_7 % 3600);
        long v6 = (v8_1 / 60);
        String v8_2 = (v8_1 % 60);
        if (v4_2 > 0) {
            v6 += (v4_2 * 60);
        }
        StringBuilder v3_1;
        StringBuilder v0_4 = new StringBuilder().append("");
        if (v6 >= 10) {
            v3_1 = Long.valueOf(v6);
        } else {
            v3_1 = new StringBuilder().append("0").append(v6).toString();
        }
        String v8_3;
        StringBuilder v0_8 = new StringBuilder().append(v0_4.append(v3_1).append(":").toString());
        if (v8_2 >= 10) {
            v8_3 = Long.valueOf(v8_2);
        } else {
            v8_3 = new StringBuilder().append("0").append(v8_2).toString();
        }
        return v0_8.append(v8_3).toString();
    }
}
