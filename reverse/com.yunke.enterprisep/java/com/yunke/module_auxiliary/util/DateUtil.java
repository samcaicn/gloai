package com.yunke.module_auxiliary.util;
public final class DateUtil {
    public static final com.yunke.module_auxiliary.util.DateUtil INSTANCE;
    private static java.util.Calendar calendar;

    public static DateUtil()
    {
        com.yunke.module_auxiliary.util.DateUtil.INSTANCE = new com.yunke.module_auxiliary.util.DateUtil();
        com.yunke.module_auxiliary.util.DateUtil.calendar = java.util.Calendar.getInstance();
        return;
    }

    private DateUtil()
    {
        return;
    }

    public static final int getDay()
    {
        return com.yunke.module_auxiliary.util.DateUtil.calendar.get(5);
    }

    public static final String getDayToString(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "day");
        switch (p1.hashCode()) {
            case 1537:
                if (p1.equals("01")) {
                    p1 = "1";
                } else {
                }
                break;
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
        switch (com.yunke.module_auxiliary.util.DateUtil.getMonth()) {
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
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "month");
        String v0_5 = p1.hashCode();
        switch (v0_5) {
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
                switch (v0_5) {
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
        return (com.yunke.module_auxiliary.util.DateUtil.calendar.get(2) + 1);
    }

    private final String getTimeZoneText(java.util.TimeZone p3, boolean p4)
    {
        android.text.BidiFormatter v4_1 = new java.util.Date();
        android.text.TextDirectionHeuristic v0_5 = new java.text.SimpleDateFormat("ZZZZ");
        v0_5.setTimeZone(p3);
        String v3_2 = v0_5.format(v4_1);
        android.text.BidiFormatter v4_2 = android.text.BidiFormatter.getInstance();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "getInstance(...)");
        int v1_0 = 1;
        if (android.text.TextUtils.getLayoutDirectionFromLocale(java.util.Locale.getDefault()) != 1) {
            v1_0 = 0;
        }
        android.text.TextDirectionHeuristic v0_4;
        if (v1_0 == 0) {
            v0_4 = android.text.TextDirectionHeuristics.LTR;
        } else {
            v0_4 = android.text.TextDirectionHeuristics.RTL;
        }
        return v4_2.unicodeWrap(v3_2, v0_4);
    }

    public static final varargs String timeStampToDate(Long p4, String[] p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "format");
        if (p4 == null) {
            return "";
        } else {
            long v0_1;
            p4.longValue();
            if (p5.length != 0) {
                v0_1 = 0;
            } else {
                v0_1 = 1;
            }
            String v5_2;
            if (v0_1 == 0) {
                v5_2 = new java.text.SimpleDateFormat(p5[0], java.util.Locale.getDefault());
            } else {
                v5_2 = new java.text.SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss", java.util.Locale.getDefault());
            }
            long v0_7;
            if (p4.longValue() >= 1000000000000) {
                v0_7 = p4.longValue();
            } else {
                v0_7 = (p4.longValue() * ((long) 1000));
            }
            String v4_4 = v5_2.format(Long.valueOf(v0_7));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "format(...)");
            return v4_4;
        }
    }

    public final String basketballSecondsTimeToString(long p7)
    {
        try {
            String v2_0;
            String v2_1 = (p7 / ((long) 60));
            String v7_6 = (p7 - (((long) 60) * v2_1));
        } catch (String v7_2) {
            v7_2.printStackTrace();
            return "";
        }
        if (v2_1 >= 10) {
            v2_0 = String.valueOf(v2_1);
        } else {
            StringBuilder v4_1 = new StringBuilder("0");
            v4_1.append(v2_1);
            v2_0 = v4_1.toString();
        }
        String v7_1;
        if (v7_6 >= 10) {
            v7_1 = String.valueOf(v7_6);
        } else {
            String v0_4 = new StringBuilder("0");
            v0_4.append(v7_6);
            v7_1 = v0_4.toString();
        }
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append(v2_0);
        v8_1.append("\'");
        v8_1.append(v7_1);
        v8_1.append("\"");
        return v8_1.toString();
    }

    public final String basketballSecondsTimeToString2(long p7)
    {
        try {
            String v2_0;
            String v2_1 = (p7 / ((long) 60));
            String v7_5 = (p7 - (((long) 60) * v2_1));
        } catch (String v7_2) {
            v7_2.printStackTrace();
            return "";
        }
        if (v2_1 >= 10) {
            v2_0 = String.valueOf(v2_1);
        } else {
            StringBuilder v4_1 = new StringBuilder("0");
            v4_1.append(v2_1);
            v2_0 = v4_1.toString();
        }
        String v7_1;
        if (v7_5 >= 10) {
            v7_1 = String.valueOf(v7_5);
        } else {
            String v0_4 = new StringBuilder("0");
            v0_4.append(v7_5);
            v7_1 = v0_4.toString();
        }
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append(v2_0);
        v8_1.append(":");
        v8_1.append(v7_1);
        return v8_1.toString();
    }

    public final long dateToTime(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "pattern");
        if (p3 != null) {
            try {
                return new java.text.SimpleDateFormat(p2).parse(p3).getTime();
            } catch (Object v2_1) {
                kotlin.Result.box-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_1)));
            }
        }
        return System.currentTimeMillis();
    }

    public final String footballSecondsTimeToString(long p3)
    {
        try {
            String v3_3 = (p3 / ((long) 60));
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append(v3_3);
            v0_3.append("\'");
            return v0_3.toString();
        } catch (String v3_1) {
            v3_1.printStackTrace();
            return "";
        }
    }

    public final String formatTimeFromTimestamp(long p11)
    {
        String v11_4;
        java.time.format.DateTimeFormatter v0_0 = java.time.Instant.now();
        String v11_1 = java.time.Instant.ofEpochMilli(p11);
        java.time.ZoneId v12 = java.time.ZoneId.systemDefault();
        java.time.format.DateTimeFormatter v0_1 = (java.time.Duration.between(v11_1, v0_0).getSeconds() / ((long) 60));
        long v2_2 = (v0_1 / ((long) 60));
        long v4_2 = (v2_2 / ((long) 24));
        if (v0_1 >= 1) {
            if (v0_1 >= 60) {
                if (v2_2 >= 24) {
                    if (v4_2 != 1) {
                        if (v4_2 != 2) {
                            v11_4 = v11_1.atZone(v12).toLocalDateTime().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd", java.util.Locale.getDefault()));
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v11_4);
                        } else {
                            v11_4 = "前天";
                        }
                    } else {
                        v11_4 = "昨天";
                    }
                } else {
                    v11_4 = androidx.work.impl.f.g(v2_2, "小时前");
                }
            } else {
                v11_4 = androidx.work.impl.f.g(v0_1, "分钟前");
            }
        } else {
            v11_4 = "刚刚";
        }
        return v11_4;
    }

    public final String getChineseCalendar(long p3)
    {
        String v3_27 = new android.icu.util.ChineseCalendar(new java.util.Date(p3)).get(5);
        switch (v3_27) {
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
                return String.valueOf(v3_27);
        }
    }

    public final long getDateAgo(long p3)
    {
        return java.time.LocalDateTime.now().minus(p3, java.time.temporal.ChronoUnit.DAYS).toEpochSecond(java.time.ZoneOffset.UTC);
    }

    public final String getDateAndWeek(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "format");
        String v0_8 = kotlin.text.StringsKt.K(p7, new String[] {"-"}));
        StringBuffer v1_1 = new StringBuffer();
        if (v0_8.size() >= 3) {
            String[] v2_3;
            if (((String) v0_8.get(2)).length() <= 2) {
                v2_3 = ((String) v0_8.get(2));
            } else {
                v2_3 = ((String) v0_8.get(2)).substring(0, 3);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "substring(...)");
            }
            v1_1.append(v2_3);
            v1_1.append(" ");
            v1_1.append(this.getMonthToEn(((String) v0_8.get(0))));
            v1_1.append(" ");
            v1_1.append(com.yunke.module_auxiliary.util.DateUtil.getDayToString(((String) v0_8.get(1))));
            if (kotlin.jvm.internal.Intrinsics.areEqual(p7, com.yunke.module_auxiliary.util.DateUtil.timeStampToDate(Long.valueOf(System.currentTimeMillis()), new String[] {"MM-dd-EEEE"})))) {
                v1_1.append(", Today");
            }
            p7 = v1_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p7, "toString(...)");
        }
        return p7;
    }

    public final String getDayAndMon(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "format");
        String v0_4 = kotlin.text.StringsKt.K(p5, new String[] {"-"}));
        StringBuffer v1_1 = new StringBuffer();
        if (v0_4.size() >= 2) {
            v1_1.append(this.getMonthToEn(((String) v0_4.get(0))));
            v1_1.append(" ");
            v1_1.append(com.yunke.module_auxiliary.util.DateUtil.getDayToString(((String) v0_4.get(1))));
            p5 = v1_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "toString(...)");
        }
        return p5;
    }

    public final String getMonth(java.time.LocalDate p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "currentDate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "pattern");
        String v2_1 = p2.format(java.time.format.DateTimeFormatter.ofPattern(p3));
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
        return v2_1;
    }

    public final String getMonthToEn(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "month");
        boolean v0_8 = p2.hashCode();
        switch (v0_8) {
            case 1537:
                if (p2.equals("01")) {
                    return "Jan";
                } else {
                }
            case 1538:
                if (p2.equals("02")) {
                    return "Feb";
                } else {
                }
            case 1539:
                if (p2.equals("03")) {
                    return "Mar";
                } else {
                }
            case 1540:
                if (p2.equals("04")) {
                    return "Apr";
                } else {
                }
            case 1541:
                if (p2.equals("05")) {
                    return "May";
                } else {
                }
            case 1542:
                if (p2.equals("06")) {
                    return "Jun";
                } else {
                }
            case 1543:
                if (p2.equals("07")) {
                    return "Jul";
                } else {
                }
            case 1544:
                if (p2.equals("08")) {
                    return "Aug";
                } else {
                }
            case 1545:
                if (p2.equals("09")) {
                    return "Sept";
                } else {
                }
            default:
                switch (v0_8) {
                    case 1567:
                        if (p2.equals("10")) {
                            return "Oct";
                        } else {
                        }
                    case 1568:
                        if (p2.equals("11")) {
                            return "Nov";
                        } else {
                        }
                    case 1569:
                        if (p2.equals("12")) {
                            return "Dec";
                        } else {
                        }
                    default:
                }
        }
        return p2;
    }

    public final String getNextTimeInterval(String p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "pattern");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "currentTimeStr");
        String v3_2 = java.time.format.DateTimeFormatter.ofPattern(p3);
        String v3_1 = java.time.LocalTime.parse(p4, v3_2).plusMinutes(((long) p5)).format(v3_2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format(...)");
        return v3_1;
    }

    public final String getTimeZone()
    {
        String v0_0 = java.util.Calendar.getInstance();
        java.util.Calendar v7 = java.util.Calendar.getInstance();
        v0_0.setTimeZone(v7.getTimeZone());
        v0_0.set(v7.get(1), 11, 31, 13, 0, 0);
        return this.getTimeZoneText(v7.getTimeZone(), 1);
    }

    public final long getTimestampForDate(int p1, int p2, int p3)
    {
        return java.time.LocalDate.of(p1, p2, p3).atStartOfDay(java.time.ZoneOffset.UTC).toInstant().toEpochMilli();
    }

    public final String timeToMinutes(long p3)
    {
        if (p3 > 0) {
            try {
                return String.valueOf(((p3 / ((long) 1000)) / ((long) 60)));
            } catch (Exception v3_2) {
                v3_2.printStackTrace();
            }
        }
        return "";
    }

    public final String timeToString(long p7)
    {
        try {
            String v2_0;
            String v7_1 = (p7 / ((long) 1000));
            String v2_1 = (v7_1 / ((long) 60));
            String v7_7 = (v7_1 - (((long) 60) * v2_1));
        } catch (String v7_3) {
            v7_3.printStackTrace();
            return "";
        }
        if (v2_1 >= 10) {
            v2_0 = String.valueOf(v2_1);
        } else {
            StringBuilder v4_1 = new StringBuilder("0");
            v4_1.append(v2_1);
            v2_0 = v4_1.toString();
        }
        String v7_2;
        if (v7_7 >= 10) {
            v7_2 = String.valueOf(v7_7);
        } else {
            String v0_4 = new StringBuilder("0");
            v0_4.append(v7_7);
            v7_2 = v0_4.toString();
        }
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append(v2_0);
        v8_1.append("\'");
        v8_1.append(v7_2);
        v8_1.append("\"");
        return v8_1.toString();
    }

    public final String timestampToString(long p9)
    {
        String v2_0;
        String v2_1 = (p9 / ((long) 3600));
        String v0_4 = ((p9 % ((long) 3600)) / ((long) 60));
        String v9_3 = (p9 % ((long) 60));
        if (v2_1 >= 10) {
            v2_0 = String.valueOf(v2_1);
        } else {
            v2_0 = g.i("0", v2_1);
        }
        String v0_2;
        if (v0_4 >= 10) {
            v0_2 = String.valueOf(v0_4);
        } else {
            v0_2 = g.i("0", v0_4);
        }
        String v9_1;
        if (v9_3 >= 10) {
            v9_1 = String.valueOf(v9_3);
        } else {
            v9_1 = g.i("0", v9_3);
        }
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append(v2_0);
        v10_1.append(":");
        v10_1.append(v0_2);
        v10_1.append(":");
        v10_1.append(v9_1);
        return v10_1.toString();
    }
}
