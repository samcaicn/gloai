package com.yunke.lib_common.util;
public final class DateUtil {
    public static final com.yunke.lib_common.util.DateUtil INSTANCE;
    private static java.util.Calendar calendar;

    static DateUtil()
    {
        com.yunke.lib_common.util.DateUtil.INSTANCE = new com.yunke.lib_common.util.DateUtil();
        com.yunke.lib_common.util.DateUtil.calendar = java.util.Calendar.getInstance();
        return;
    }

    private DateUtil()
    {
        return;
    }

    public static final int getDay()
    {
        return com.yunke.lib_common.util.DateUtil.calendar.get(5);
    }

    public static final String getDayToString(String p1)
    {
        p1.getClass();
        switch (p1.hashCode()) {
            case 1537:
                if (p1.equals("01")) {
                    return "1";
                } else {
                }
            case 1538:
                if (p1.equals("02")) {
                    return "2";
                } else {
                }
            case 1539:
                if (p1.equals("03")) {
                    return "3";
                } else {
                }
            case 1540:
                if (p1.equals("04")) {
                    return "4";
                } else {
                }
            case 1541:
                if (p1.equals("05")) {
                    return "5";
                } else {
                }
            case 1542:
                if (p1.equals("06")) {
                    return "6";
                } else {
                }
            case 1543:
                if (p1.equals("07")) {
                    return "7";
                } else {
                }
            case 1544:
                if (p1.equals("08")) {
                    return "8";
                } else {
                }
            case 1545:
                if (p1.equals("09")) {
                    return "9";
                } else {
                }
            default:
        }
        return p1;
    }

    public static final String getMontToString()
    {
        switch (com.yunke.lib_common.util.DateUtil.getMonth()) {
            case 2:
                return "二月";
            case 3:
                return "三月";
            case 4:
                return "四月";
            case 5:
                return "五月";
            case 6:
                return "六月";
            case 7:
                return "七月";
            case 8:
                return "八月";
            case 9:
                return "九月";
            case 10:
                return "十月";
            case 11:
                return "十一月";
            case 12:
                return "十二月";
            default:
                return "一月";
        }
    }

    public static final String getMontToString(String p1)
    {
        p1.getClass();
        String v0_2 = p1.hashCode();
        switch (v0_2) {
            case 1537:
                p1.equals("01");
                break;
            case 1538:
                if (p1.equals("02")) {
                    return "二月";
                } else {
                }
            case 1539:
                if (p1.equals("03")) {
                    return "三月";
                } else {
                }
            case 1540:
                if (p1.equals("04")) {
                    return "四月";
                } else {
                }
            case 1541:
                if (p1.equals("05")) {
                    return "五月";
                } else {
                }
            case 1542:
                if (p1.equals("06")) {
                    return "六月";
                } else {
                }
            case 1543:
                if (p1.equals("07")) {
                    return "七月";
                } else {
                }
            case 1544:
                if (p1.equals("08")) {
                    return "八月";
                } else {
                }
            case 1545:
                if (p1.equals("09")) {
                    return "九月";
                } else {
                }
            default:
                switch (v0_2) {
                    case 1567:
                        if (p1.equals("10")) {
                            return "十月";
                        } else {
                        }
                    case 1568:
                        if (p1.equals("11")) {
                            return "十一月";
                        } else {
                        }
                    case 1569:
                        if (p1.equals("12")) {
                            return "十二月";
                        } else {
                        }
                    default:
                }
        }
        return "一月";
    }

    public static final int getMonth()
    {
        return (com.yunke.lib_common.util.DateUtil.calendar.get(2) + 1);
    }

    private final String getTimeZoneText(java.util.TimeZone p2, boolean p3)
    {
        android.text.TextDirectionHeuristic v3_2;
        String v1_0 = new java.util.Date;
        v1_0();
        android.text.TextDirectionHeuristic v3_4 = new java.text.SimpleDateFormat("ZZZZ");
        v3_4.setTimeZone(p2);
        String v1_2 = v3_4.format(v1_0);
        android.text.BidiFormatter v2_1 = android.text.BidiFormatter.getInstance();
        v2_1.getClass();
        if (android.text.TextUtils.getLayoutDirectionFromLocale(java.util.Locale.getDefault()) != 1) {
            v3_2 = android.text.TextDirectionHeuristics.LTR;
        } else {
            v3_2 = android.text.TextDirectionHeuristics.RTL;
        }
        return v2_1.unicodeWrap(v1_2, v3_2);
    }

    public final String basketballSecondsTimeToString(long p6)
    {
        try {
            String v5_1;
            long v2 = (p6 / 60);
            String v6_2 = (p6 - (60 * v2));
        } catch (String v5_2) {
            v5_2.printStackTrace();
            return "";
        }
        if (v2 >= 10) {
            v5_1 = String.valueOf(v2);
        } else {
            String v5_0 = new StringBuilder;
            v5_0("0");
            v5_0.append(v2);
            v5_1 = v5_0.toString();
        }
        String v6_1;
        if (v6_2 >= 10) {
            v6_1 = String.valueOf(v6_2);
        } else {
            StringBuilder v0_4 = new StringBuilder("0");
            v0_4.append(v6_2);
            v6_1 = v0_4.toString();
        }
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append(v5_1);
        v7_1.append("分");
        v7_1.append(v6_1);
        v7_1.append("秒");
        return v7_1.toString();
    }

    public final String basketballSecondsTimeToString2(long p6)
    {
        try {
            String v5_1;
            long v2 = (p6 / 60);
            String v6_2 = (p6 - (60 * v2));
        } catch (String v5_2) {
            v5_2.printStackTrace();
            return "";
        }
        if (v2 >= 10) {
            v5_1 = String.valueOf(v2);
        } else {
            String v5_0 = new StringBuilder;
            v5_0("0");
            v5_0.append(v2);
            v5_1 = v5_0.toString();
        }
        String v6_1;
        if (v6_2 >= 10) {
            v6_1 = String.valueOf(v6_2);
        } else {
            StringBuilder v0_4 = new StringBuilder("0");
            v0_4.append(v6_2);
            v6_1 = v0_4.toString();
        }
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append(v5_1);
        v7_1.append(":");
        v7_1.append(v6_1);
        return v7_1.toString();
    }

    public final long dateToTime(String p1, String p2)
    {
        p1.getClass();
        if (p2 != null) {
            try {
                Object v0_4 = new java.text.SimpleDateFormat;
                v0_4(p1);
                return v0_4.parse(p2).getTime();
            } catch (Object v0_0) {
                kotlin.Result.box-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_0)));
            }
        }
        return System.currentTimeMillis();
    }

    public final varargs long dateToTimeStamp(String p1, String[] p2)
    {
        p1.getClass();
        p2.getClass();
        try {
            return java.time.LocalDateTime.parse(p1, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")).atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
        } catch (long v0_3) {
            v0_3.printStackTrace();
            return 0;
        }
    }

    public final String footballSecondsTimeToString(long p3)
    {
        try {
            String v3_1 = (p3 / 60);
            String v2_2 = new StringBuilder;
            v2_2();
            v2_2.append(v3_1);
            v2_2.append("\'");
            return v2_2.toString();
        } catch (String v2_0) {
            v2_0.printStackTrace();
            return "";
        }
    }

    public final String formatTimeFromTimestamp(long p14)
    {
        String v13_0 = com.yunke.lib_common.BaseApplication.getContext();
        java.util.Locale v0_6 = java.time.Instant.now();
        java.time.LocalDateTime v14_5 = java.time.Instant.ofEpochMilli(p14);
        Object[] v15_4 = java.time.ZoneId.systemDefault();
        java.util.Locale v0_1 = (java.time.Duration.between(v14_5, v0_6).getSeconds() / 60);
        long v4 = (v0_1 / 60);
        long v8 = (v4 / 24);
        if (v0_1 >= 1) {
            if (v0_1 >= 60) {
                if (v4 >= 24) {
                    if (v8 != 1) {
                        if (v8 != 2) {
                            String v13_3 = v14_5.atZone(v15_4).toLocalDateTime().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd", java.util.Locale.getDefault()));
                            v13_3.getClass();
                            return v13_3;
                        } else {
                            String v13_4 = v13_0.getString(com.yunke.lib_common.R$string.time_day_before_yesterday);
                            v13_4.getClass();
                            return v13_4;
                        }
                    } else {
                        String v13_5 = v13_0.getString(com.yunke.lib_common.R$string.time_yesterday);
                        v13_5.getClass();
                        return v13_5;
                    }
                } else {
                    String v13_6 = v13_0.getString(com.yunke.lib_common.R$string.time_hours_ago, new Object[] {Long.valueOf(v4)}));
                    v13_6.getClass();
                    return v13_6;
                }
            } else {
                String v13_7 = v13_0.getString(com.yunke.lib_common.R$string.time_minutes_ago, new Object[] {Long.valueOf(v0_1)}));
                v13_7.getClass();
                return v13_7;
            }
        } else {
            String v13_8 = v13_0.getString(com.yunke.lib_common.R$string.time_just_now);
            v13_8.getClass();
            return v13_8;
        }
    }

    public final String getChineseCalendar(long p2)
    {
        String v1_0 = new android.icu.util.ChineseCalendar;
        v1_0(new java.util.Date(p2));
        String v1_26 = v1_0.get(5);
        switch (v1_26) {
            case 1:
                return "初一";
            case 2:
                return "初二";
            case 3:
                return "初三";
            case 4:
                return "初四";
            case 5:
                return "初五";
            case 6:
                return "初六";
            case 7:
                return "初七";
            case 8:
                return "初八";
            case 9:
                return "初九";
            case 10:
                return "初十";
            case 11:
                return "十一";
            case 12:
                return "十二";
            case 13:
                return "十三";
            case 14:
                return "十四";
            case 15:
                return "十五";
            case 16:
                return "十六";
            case 17:
                return "十七";
            case 18:
                return "十八";
            case 19:
                return "十九";
            case 20:
                return "二十";
            case 21:
                return "廿一";
            case 22:
                return "廿二";
            case 23:
                return "廿三";
            case 24:
                return "廿四";
            case 25:
                return "廿五";
            case 26:
                return "廿六";
            case 27:
                return "廿七";
            case 28:
                return "廿八";
            case 29:
                return "廿九";
            case 30:
                return "三十";
            default:
                return String.valueOf(v1_26);
        }
    }

    public final long getDateAgo(long p2)
    {
        return java.time.LocalDateTime.now().minus(p2, java.time.temporal.ChronoUnit.DAYS).toEpochSecond(java.time.ZoneOffset.UTC);
    }

    public final String getDateAndWeek(String p7)
    {
        p7.getClass();
        Long v0_6 = kotlin.text.StringsKt.S(p7, new String[] {"-"}), 0, 6);
        StringBuffer v1_2 = new StringBuffer();
        if (v0_6.size() < 3) {
            return p7;
        } else {
            String v3_3;
            if (((String) v0_6.get(2)).length() <= 2) {
                v3_3 = ((String) v0_6.get(2));
            } else {
                v3_3 = ((String) v0_6.get(2)).substring(0, 3);
            }
            v1_2.append(v3_3);
            v1_2.append(" ");
            v1_2.append(this.getMonthToEn(((String) v0_6.get(0))));
            v1_2.append(" ");
            v1_2.append(com.yunke.lib_common.util.DateUtil.getDayToString(((String) v0_6.get(1))));
            if (kotlin.jvm.internal.Intrinsics.areEqual(p7, this.timeStampToDate(Long.valueOf(System.currentTimeMillis()), new String[] {"MM-dd-EEEE"})))) {
                v1_2.append(", Today");
            }
            String v6_4 = v1_2.toString();
            v6_4.getClass();
            return v6_4;
        }
    }

    public final String getDayAndMon(String p6)
    {
        p6.getClass();
        java.util.List v0_2 = kotlin.text.StringsKt.S(p6, new String[] {"-"}), 0, 6);
        StringBuffer v1_2 = new StringBuffer();
        if (v0_2.size() < 2) {
            return p6;
        } else {
            v1_2.append(this.getMonthToEn(((String) v0_2.get(0))));
            v1_2.append(" ");
            v1_2.append(com.yunke.lib_common.util.DateUtil.getDayToString(((String) v0_2.get(1))));
            String v5_7 = v1_2.toString();
            v5_7.getClass();
            return v5_7;
        }
    }

    public final java.util.ArrayList getMWeekList()
    {
        java.util.ArrayList v8_0 = com.yunke.lib_common.BaseApplication.getContext();
        String v1 = v8_0.getString(com.yunke.lib_common.R$string.week_monday);
        v1.getClass();
        v8_0.getString(com.yunke.lib_common.R$string.week_tuesday).getClass();
        v8_0.getString(com.yunke.lib_common.R$string.week_wednesday).getClass();
        v8_0.getString(com.yunke.lib_common.R$string.week_thursday).getClass();
        v8_0.getString(com.yunke.lib_common.R$string.week_friday).getClass();
        v8_0.getString(com.yunke.lib_common.R$string.week_saturday).getClass();
        String v7 = v8_0.getString(com.yunke.lib_common.R$string.week_sunday);
        v7.getClass();
        return kotlin.collections.CollectionsKt.arrayListOf(new String[] {v1, v7}));
    }

    public final String getMonth(java.time.LocalDate p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        String v0_1 = p1.format(java.time.format.DateTimeFormatter.ofPattern(p2));
        v0_1.getClass();
        return v0_1;
    }

    public final String getMonthToEn(String p1)
    {
        p1.getClass();
        String v0_5 = p1.hashCode();
        switch (v0_5) {
            case 1537:
                if (p1.equals("01")) {
                    return "Jan";
                } else {
                }
            case 1538:
                if (p1.equals("02")) {
                    return "Feb";
                } else {
                }
            case 1539:
                if (p1.equals("03")) {
                    return "Mar";
                } else {
                }
            case 1540:
                if (p1.equals("04")) {
                    return "Apr";
                } else {
                }
            case 1541:
                if (p1.equals("05")) {
                    return "May";
                } else {
                }
            case 1542:
                if (p1.equals("06")) {
                    return "Jun";
                } else {
                }
            case 1543:
                if (p1.equals("07")) {
                    return "Jul";
                } else {
                }
            case 1544:
                if (p1.equals("08")) {
                    return "Aug";
                } else {
                }
            case 1545:
                if (p1.equals("09")) {
                    return "Sept";
                } else {
                }
            default:
                switch (v0_5) {
                    case 1567:
                        if (p1.equals("10")) {
                            return "Oct";
                        } else {
                        }
                    case 1568:
                        if (p1.equals("11")) {
                            return "Nov";
                        } else {
                        }
                    case 1569:
                        if (p1.equals("12")) {
                            return "Dec";
                        } else {
                        }
                    default:
                }
        }
        return p1;
    }

    public final String getNextTimeInterval(String p1, String p2, int p3)
    {
        p1.getClass();
        p2.getClass();
        String v0_1 = java.time.format.DateTimeFormatter.ofPattern(p1);
        String v0_0 = java.time.LocalTime.parse(p2, v0_1).plusMinutes(((long) p3)).format(v0_1);
        v0_0.getClass();
        return v0_0;
    }

    public final String getTimeZone()
    {
        java.util.TimeZone v0_0 = java.util.Calendar.getInstance();
        java.util.Calendar v7 = java.util.Calendar.getInstance();
        v0_0.setTimeZone(v7.getTimeZone());
        v0_0.set(v7.get(1), 11, 31, 13, 0, 0);
        return this.getTimeZoneText(v7.getTimeZone(), 1);
    }

    public final long getTimestampForDate(int p1, int p2, int p3)
    {
        return java.time.LocalDate.of(p1, p2, p3).atStartOfDay(java.time.ZoneOffset.UTC).toInstant().toEpochMilli();
    }

    public final String getWeekText(int p2)
    {
        if ((p2 < 0) || (p2 >= this.getMWeekList().size())) {
            return "";
        } else {
            String v1_1 = this.getMWeekList().get(p2);
            v1_1.getClass();
            return ((String) v1_1);
        }
    }

    public final varargs String timeStampToDate(Long p5, String[] p6)
    {
        p6.getClass();
        if (p5 == null) {
            return "";
        } else {
            String v4_0;
            if (p6.length != 0) {
                v4_0 = new java.text.SimpleDateFormat;
                v4_0(p6[0], java.util.Locale.getDefault());
            } else {
                v4_0 = new java.text.SimpleDateFormat;
                v4_0("yyyy年MM月dd日 HH:mm:ss", java.util.Locale.getDefault());
            }
            Long v5_1;
            if (p5.longValue() >= 1000000000000) {
                v5_1 = p5.longValue();
            } else {
                v5_1 = (p5.longValue() * 1000);
            }
            String v4_2 = v4_0.format(Long.valueOf(v5_1));
            v4_2.getClass();
            return v4_2;
        }
    }

    public final String timeToMinutes(long p3)
    {
        if (p3 > 0) {
            try {
                return String.valueOf(((p3 / 1000) / 60));
            } catch (Exception v2_1) {
                v2_1.printStackTrace();
            }
        }
        return "";
    }

    public final String timeToString(long p6)
    {
        try {
            String v5_0;
            String v6_1 = (p6 / 1000);
            long v2 = (v6_1 / 60);
            String v6_3 = (v6_1 - (60 * v2));
        } catch (String v5_2) {
            v5_2.printStackTrace();
            return "";
        }
        if (v2 >= 10) {
            v5_0 = String.valueOf(v2);
        } else {
            String v5_1 = new StringBuilder;
            v5_1("0");
            v5_1.append(v2);
            v5_0 = v5_1.toString();
        }
        String v6_2;
        if (v6_3 >= 10) {
            v6_2 = String.valueOf(v6_3);
        } else {
            StringBuilder v0_4 = new StringBuilder("0");
            v0_4.append(v6_3);
            v6_2 = v0_4.toString();
        }
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append(v5_0);
        v7_1.append("\'");
        v7_1.append(v6_2);
        v7_1.append("\"");
        return v7_1.toString();
    }

    public final String timestampToString(long p9)
    {
        String v8_0;
        long v2 = (p9 / 3600);
        String v0_3 = ((p9 % 3600) / 60);
        String v9_2 = (p9 % 60);
        if (v2 >= 10) {
            v8_0 = String.valueOf(v2);
        } else {
            v8_0 = s12.d(v2, "0");
        }
        String v0_1;
        if (v0_3 >= 10) {
            v0_1 = String.valueOf(v0_3);
        } else {
            v0_1 = s12.d(v0_3, "0");
        }
        String v9_1;
        if (v9_2 >= 10) {
            v9_1 = String.valueOf(v9_2);
        } else {
            v9_1 = s12.d(v9_2, "0");
        }
        if (v2 <= 0) {
            return ec4.c(v0_1, ":", v9_1);
        } else {
            return qq0.i(v8_0, ":", v0_1, ":", v9_1);
        }
    }
}
