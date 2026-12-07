package com.yunke.module_base.util;
public final class DateUtil {
    public static final com.yunke.module_base.util.DateUtil INSTANCE;
    private static java.util.Calendar calendar;

    static DateUtil()
    {
        com.yunke.module_base.util.DateUtil.INSTANCE = new com.yunke.module_base.util.DateUtil();
        com.yunke.module_base.util.DateUtil.calendar = java.util.Calendar.getInstance();
        return;
    }

    private DateUtil()
    {
        return;
    }

    public static final int getDay()
    {
        return com.yunke.module_base.util.DateUtil.calendar.get(5);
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
        switch (com.yunke.module_base.util.DateUtil.getMonth()) {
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
        return (com.yunke.module_base.util.DateUtil.calendar.get(2) + 1);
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
        v7_1.append("\'");
        v7_1.append(v6_1);
        v7_1.append("\"");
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
            v1_2.append(com.yunke.module_base.util.DateUtil.getDayToString(((String) v0_6.get(1))));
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
            v1_2.append(com.yunke.module_base.util.DateUtil.getDayToString(((String) v0_2.get(1))));
            String v5_7 = v1_2.toString();
            v5_7.getClass();
            return v5_7;
        }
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

    public final String getTimeZone()
    {
        java.util.TimeZone v0_0 = java.util.Calendar.getInstance();
        java.util.Calendar v7 = java.util.Calendar.getInstance();
        v0_0.setTimeZone(v7.getTimeZone());
        v0_0.set(v7.get(1), 11, 31, 13, 0, 0);
        return this.getTimeZoneText(v7.getTimeZone(), 1);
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

    public final String timestampToString(long p8)
    {
        String v7_0;
        long v2_0 = (p8 / 3600);
        String v0_3 = ((p8 % 3600) / 60);
        String v8_2 = (p8 % 60);
        if (v2_0 >= 10) {
            v7_0 = String.valueOf(v2_0);
        } else {
            v7_0 = s12.d(v2_0, "0");
        }
        String v0_1;
        if (v0_3 >= 10) {
            v0_1 = String.valueOf(v0_3);
        } else {
            v0_1 = s12.d(v0_3, "0");
        }
        String v8_1;
        if (v8_2 >= 10) {
            v8_1 = String.valueOf(v8_2);
        } else {
            v8_1 = s12.d(v8_2, "0");
        }
        return qq0.i(v7_0, ":", v0_1, ":", v8_1);
    }
}
