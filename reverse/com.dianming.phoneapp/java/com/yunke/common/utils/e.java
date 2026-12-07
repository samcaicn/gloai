package com.yunke.common.utils;
public class e {
    public static long a = 3600000;
    private static final long b = 60000;
    private static final long c = 3600000;
    private static final long d = 86400000;
    private static final long e = 2678400000;
    private static final long f = 32140800000;

    static e()
    {
        return;
    }

    public e()
    {
        return;
    }

    public static boolean A(String p5)
    {
        try {
            int v5_4 = new java.text.SimpleDateFormat("yyyy年MM月dd").parse(p5.trim());
            java.util.Date v0_3 = java.util.Calendar.getInstance();
            boolean v2_0 = java.util.Calendar.getInstance();
            v2_0.add(2, -6);
        } catch (java.text.ParseException) {
            return 0;
        }
        if ((!v5_4.after(v2_0.getTime())) || (v5_4.after(v0_3.getTime()))) {
            return 0;
        } else {
            return 1;
        }
    }

    private static int[] B(String p7, boolean p8)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            int[] v7_5 = p7.split(":");
            try {
                if ((v7_5.length >= 2) && (v7_5.length <= 3)) {
                    int[] v7_1;
                    int v4_1 = Integer.parseInt(v7_5[0]);
                    int v5_2 = Integer.parseInt(v7_5[1]);
                    if (v7_5.length != 3) {
                        v7_1 = 0;
                    } else {
                        v7_1 = Integer.parseInt(v7_5[2]);
                    }
                    if ((v4_1 != 24) || ((v5_2 != 0) || (v7_1 != null))) {
                        if (v4_1 >= 0) {
                            if (v4_1 <= 23) {
                                if (v5_2 >= 0) {
                                    if (v5_2 <= 59) {
                                        if (v7_1 >= null) {
                                            if (v7_1 <= 59) {
                                                return new int[] {v4_1, v5_2, v7_1});
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                    } else {
                        if (p8 == 0) {
                            return 0;
                        } else {
                            return new int[] {24, 0, 0});
                        }
                    }
                }
            } catch (NumberFormatException) {
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static long C(String p2)
    {
        try {
            return java.time.ZonedDateTime.parse(p2, java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME).toInstant().toEpochMilli();
        } catch (Exception) {
            return 0;
        }
    }

    public static java.util.Date D(String p2)
    {
        try {
            int v2_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(p2);
        } catch (java.text.ParseException) {
            v2_1 = 0;
        }
        System.out.println(v2_1);
        return v2_1;
    }

    public static long E(String p2)
    {
        try {
            return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(p2).getTime();
        } catch (Exception) {
            return 0;
        }
    }

    public static long F(String p1, String p2)
    {
        try {
            return new java.text.SimpleDateFormat(p2).parse(p1).getTime();
        } catch (Exception) {
            return 0;
        }
    }

    public static String G(String p2)
    {
        try {
            return new java.text.SimpleDateFormat("yyyy年MM月dd日").format(new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(p2));
        } catch (Exception) {
            return "";
        }
    }

    public static String H(String p3)
    {
        try {
            String v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            java.text.SimpleDateFormat v1_2 = new java.text.SimpleDateFormat("MM-dd HH:mm");
            String v3_3 = v0_2.parse(p3);
        } catch (java.text.ParseException) {
            System.out.println("Date format is incorrect.");
            return "";
        }
        if (v3_3 == null) {
            return "";
        } else {
            return v1_2.format(v3_3);
        }
    }

    public static String I(String p2, String p3)
    {
        try {
            java.text.SimpleDateFormat v0_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            java.text.SimpleDateFormat v1_2 = new java.text.SimpleDateFormat(p3);
            String v2_3 = v0_1.parse(p2);
        } catch (java.text.ParseException) {
            System.out.println("Date format is incorrect.");
            return "";
        }
        if (v2_3 == null) {
            return "";
        } else {
            return v1_2.format(v2_3);
        }
    }

    public static String J(String p1, String p2, String p3)
    {
        try {
            java.text.SimpleDateFormat v0_1 = new java.text.SimpleDateFormat(p2);
            String v2_2 = new java.text.SimpleDateFormat(p3);
            String v1_3 = v0_1.parse(p1);
        } catch (java.text.ParseException) {
            System.out.println("Date format is incorrect.");
            return "";
        }
        if (v1_3 == null) {
            return "";
        } else {
            return v2_2.format(v1_3);
        }
    }

    public static String K(long p2)
    {
        return new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date(p2));
    }

    public static String L(long p2)
    {
        return new java.text.SimpleDateFormat("MM-dd HH:mm").format(new java.util.Date(p2));
    }

    public static String M(long p2)
    {
        return new java.text.SimpleDateFormat("yyyy-MM-dd MM-dd HH:mm").format(new java.util.Date(p2));
    }

    public static String N(long p1, String p3)
    {
        try {
            return new java.text.SimpleDateFormat(p3).format(new java.util.Date(p1));
        } catch (String v1_2) {
            v1_2.getMessage();
            return "";
        }
    }

    public static boolean a(java.util.Date p1, java.util.Date p2, java.util.Date p3)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        v0.setTime(p1);
        int v1_5 = java.util.Calendar.getInstance();
        v1_5.setTime(p2);
        java.util.Calendar v2_1 = java.util.Calendar.getInstance();
        v2_1.setTime(p3);
        if ((!v0.after(v1_5)) || (!v0.before(v2_1))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static int b(long p3, long p5)
    {
        StringBuilder v0_1 = new java.util.Date(p3);
        int v3_2 = new java.util.Date(p5);
        com.yunke.util.LogUtils v4 = com.yunke.util.LogUtils.a;
        String v5_10 = new StringBuilder();
        v5_10.append("oldDate");
        v5_10.append(v0_1);
        v5_10.append("---currentDate:");
        v5_10.append(v3_2);
        v4.c(v5_10.toString());
        if (v3_2.before(v0_1)) {
            v3_2.setTime((v3_2.getTime() + 86400000));
        }
        String v5_6 = (v3_2.getTime() - v0_1.getTime());
        int v3_3 = ((int) (v5_6 / 60000));
        StringBuilder v0_6 = new StringBuilder();
        v0_6.append("timeDifferenceMillis");
        v0_6.append(v5_6);
        v0_6.append("---minutesDifference:");
        v0_6.append(v3_3);
        v4.c(v0_6.toString());
        return v3_3;
    }

    public static long c(long p2)
    {
        try {
            java.text.SimpleDateFormat v0_1 = new java.text.SimpleDateFormat("yyyy-MM-dd");
            long v2_3 = v0_1.parse(v0_1.format(new java.util.Date(p2)));
        } catch (java.text.ParseException) {
            v2_3 = 0;
        }
        return v2_3.getTime();
    }

    public static String d(java.util.Date p2)
    {
        try {
            return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(p2);
        } catch (Exception) {
            return "";
        }
    }

    public static String e(String p1)
    {
        String v1_2 = java.util.regex.Pattern.compile("(\\d{4}-\\d{2}-\\d{2})").matcher(p1);
        if (!v1_2.find()) {
            return "";
        } else {
            return v1_2.group(1);
        }
    }

    public static String f()
    {
        try {
            String v0_0 = java.util.Calendar.getInstance();
            v0_0.add(5, -6);
            return new java.text.SimpleDateFormat("yyyy-MM-dd").format(v0_0.getTime());
        } catch (Exception) {
            return "";
        }
    }

    public static String g()
    {
        return new java.text.SimpleDateFormat("MM-dd", java.util.Locale.getDefault()).format(java.util.Calendar.getInstance().getTime());
    }

    public static Long h(java.util.Date p2)
    {
        long v0_0 = java.util.Calendar.getInstance();
        v0_0.setTime(p2);
        v0_0.set(11, 0);
        v0_0.set(12, 0);
        v0_0.set(13, 0);
        v0_0.set(14, 0);
        return Long.valueOf(v0_0.getTimeInMillis());
    }

    public static String i(String p5)
    {
        StringBuffer v0_1 = new StringBuffer();
        try {
            java.util.Calendar v1 = java.util.Calendar.getInstance();
            v1.setTime(new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).parse(p5));
            v0_1.append(new java.text.SimpleDateFormat("MM-dd", java.util.Locale.getDefault()).format(v1.getTime()));
            switch (v1.get(7)) {
                case 1:
                    v0_1.append("  周日");
                    break;
                case 2:
                    v0_1.append("  周一");
                    break;
                case 3:
                    v0_1.append("  周二");
                    break;
                case 4:
                    v0_1.append("  周三");
                    break;
                case 5:
                    v0_1.append("  周四");
                    break;
                case 6:
                    v0_1.append("  周五");
                    break;
                case 7:
                    v0_1.append("  周六");
                    break;
                default:
            }
        } catch (java.text.ParseException) {
        }
        return v0_1.toString();
    }

    public static Long j(java.util.Date p2)
    {
        long v0_0 = java.util.Calendar.getInstance();
        v0_0.setTime(p2);
        v0_0.set(11, 0);
        v0_0.set(12, 0);
        v0_0.set(13, 0);
        v0_0.set(14, 0);
        return Long.valueOf(v0_0.getTimeInMillis());
    }

    public static Long k(java.util.Date p2)
    {
        long v0_0 = java.util.Calendar.getInstance();
        v0_0.setTime(p2);
        v0_0.set(11, 23);
        v0_0.set(12, 59);
        v0_0.set(13, 59);
        v0_0.set(14, 999);
        return Long.valueOf(v0_0.getTimeInMillis());
    }

    public static String l(int p2)
    {
        try {
            java.text.SimpleDateFormat v0_0 = java.util.Calendar.getInstance();
            v0_0.add(5, p2);
            return new java.text.SimpleDateFormat("yyyy-MM-dd").format(v0_0.getTime());
        } catch (Exception) {
            return "";
        }
    }

    public static long m(long p7)
    {
        long v0_4;
        long v0_0 = System.currentTimeMillis();
        if (p7 >= v0_0) {
            v0_4 = (p7 - v0_0);
        } else {
            v0_4 = (v0_0 - p7);
        }
        long v7_6 = (v0_4 / 86400000);
        long v2_0 = ((v0_4 / 3600000) - (24 * v7_6));
        long v7_3 = (60 * v2_0);
        long v0_3 = (((v0_4 / 60000) - (v7_6 * 1440)) - v7_3);
        if (v0_3 <= 0) {
            v0_3 = 0;
        }
        if (v2_0 <= 0) {
            return v0_3;
        } else {
            return (v7_3 + v0_3);
        }
    }

    public static String n(java.util.Date p4)
    {
        if (p4 != null) {
            String v0_13 = (new java.util.Date().getTime() - p4.getTime());
            if (v0_13 <= 32140800000) {
                if (v0_13 <= 2678400000) {
                    if (v0_13 <= 86400000) {
                        if (v0_13 <= 3600000) {
                            if (v0_13 <= 60000) {
                                return "刚刚";
                            } else {
                                String v0_2 = (v0_13 / 60000);
                                String v4_6 = new StringBuilder();
                                v4_6.append(v0_2);
                                v4_6.append("分钟前");
                                return v4_6.toString();
                            }
                        } else {
                            String v0_4 = (v0_13 / 3600000);
                            String v4_9 = new StringBuilder();
                            v4_9.append(v0_4);
                            v4_9.append("个小时前");
                            return v4_9.toString();
                        }
                    } else {
                        String v0_7 = (v0_13 / 86400000);
                        String v4_12 = new StringBuilder();
                        v4_12.append(v0_7);
                        v4_12.append("天前");
                        return v4_12.toString();
                    }
                } else {
                    return new java.text.SimpleDateFormat("MM-dd HH:mm").format(p4);
                }
            } else {
                return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(p4);
            }
        } else {
            return 0;
        }
    }

    public static String o(long p9, long p11)
    {
        StringBuilder v11_1;
        if (p9 >= p11) {
            v11_1 = (p9 - p11);
        } else {
            v11_1 = (p11 - p9);
        }
        String v9_2 = (v11_1 / 86400000);
        long v0_1 = ((v11_1 / 3600000) - (24 * v9_2));
        long v2_3 = (((v11_1 / 60000) - (1440 * v9_2)) - (v0_1 * 60));
        StringBuilder v11_5 = ((((v11_1 / 1000) - (86400 * v9_2)) - (3600 * v0_1)) - (60 * v2_3));
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("date1 与 date2 相差 ");
        v5_1.append(v9_2);
        v5_1.append("天");
        v5_1.append(v0_1);
        v5_1.append("小时");
        v5_1.append(v2_3);
        v5_1.append("分");
        v5_1.append(v11_5);
        v5_1.append("秒");
        System.out.println(v5_1.toString());
        StringBuilder v11_9 = new StringBuilder();
        if (v9_2 > 0) {
            v11_9.append(v9_2);
            v11_9.append("天");
        }
        if (v0_1 > 0) {
            v11_9.append(v0_1);
            v11_9.append("小时");
        }
        if (v2_3 > 0) {
            v11_9.append(v2_3);
            v11_9.append("分");
        }
        return v11_9.toString();
    }

    public static String p(Integer p7)
    {
        if (p7 == null) {
            return "0秒";
        } else {
            Object[] v7_2;
            String v0_4;
            String v0_5 = ((double) p7.intValue());
            Object[] v7_6 = ((int) (v0_5 / 4660134898793709568));
            Integer v2_0 = Integer.valueOf(v7_6);
            int v3_3 = ((int) ((v0_5 / 4633641066610819072) - ((double) (v7_6 * 60))));
            Integer v4 = Integer.valueOf(v3_3);
            String v0_3 = Integer.valueOf(((int) ((v0_5 - ((double) (v3_3 * 60))) - ((double) (v7_6 * 3600)))));
            if (v7_6 <= null) {
                if (v3_3 <= 0) {
                    v7_2 = new Object[1];
                    v7_2[0] = v0_3;
                    v0_4 = "%1$,d秒";
                } else {
                    v7_2 = new Object[2];
                    v7_2[0] = v4;
                    v7_2[1] = v0_3;
                    v0_4 = "%1$,d分%2$,d秒";
                }
            } else {
                v7_2 = new Object[3];
                v7_2[0] = v2_0;
                v7_2[1] = v4;
                v7_2[2] = v0_3;
                v0_4 = "%1$,d时%2$,d分%3$,d秒";
            }
            return String.format(v0_4, v7_2);
        }
    }

    public static String q(long p14)
    {
        long v2 = (p14 / 86400);
        long v6_1 = ((p14 / 3600) - (24 * v2));
        long v10_1 = (((p14 / 60) - (1440 * v2)) - (v6_1 * 60));
        String v14_3 = (((p14 - (86400 * v2)) - (3600 * v6_1)) - (60 * v10_1));
        StringBuilder v0_3 = new StringBuilder();
        if (v2 > 0) {
            v0_3.append(v2);
            v0_3.append("天");
        }
        if (v6_1 > 0) {
            v0_3.append(v6_1);
            v0_3.append("小时");
        }
        if (v10_1 > 0) {
            v0_3.append(v10_1);
            v0_3.append("分");
        }
        if (v14_3 > 0) {
            v0_3.append(v14_3);
            v0_3.append("秒");
        }
        return v0_3.toString();
    }

    public static String r()
    {
        try {
            return new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
        } catch (Exception) {
            return "";
        }
    }

    public static String s()
    {
        try {
            String v0_0 = java.util.Calendar.getInstance();
            v0_0.add(5, -1);
            return new java.text.SimpleDateFormat("yyyy-MM-dd").format(v0_0.getTime());
        } catch (Exception) {
            return "";
        }
    }

    public static boolean t(String p6, String p7)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p6)) {
                if (!android.text.TextUtils.isEmpty(p7)) {
                    if ("00:00".equals(p7)) {
                        p7 = "24:00";
                    }
                    if ("00:00:00".equals(p7)) {
                        p7 = "24:00:00";
                    }
                    int[] v6_1 = com.yunke.common.utils.e.B(p6, 0);
                    int v7_1 = com.yunke.common.utils.e.B(p7, 1);
                    if (v6_1 != null) {
                        if (v7_1 != 0) {
                            if ((v6_1[0] == 24) && ((v6_1[1] == 0) && (v6_1[2] == 0))) {
                                v6_1 = new int[] {0, 0, 0});
                            }
                            int v2_6 = (((v6_1[0] * 3600) + (v6_1[1] * 60)) + v6_1[2]);
                            int[] v6_6 = (((v7_1[0] * 3600) + (v7_1[1] * 60)) + v7_1[2]);
                            int v7_3 = java.util.Calendar.getInstance();
                            int v3_9 = (((v7_3.get(11) * 3600) + (v7_3.get(12) * 60)) + v7_3.get(13));
                            if (v2_6 != v6_6) {
                                if (v6_6 <= v2_6) {
                                    if ((v3_9 < v2_6) && (v3_9 >= v6_6)) {
                                        return 0;
                                    }
                                } else {
                                    if ((v3_9 < v2_6) || (v3_9 >= v6_6)) {
                                        return 0;
                                    } else {
                                        return 1;
                                    }
                                }
                            } else {
                                return 1;
                            }
                        } else {
                        }
                    }
                } else {
                }
            }
        } catch (Exception) {
        }
        return 1;
    }

    public static boolean u(String p6, String p7)
    {
        if ((!android.text.TextUtils.isEmpty(p6)) && (!android.text.TextUtils.isEmpty(p7))) {
            if (p7.equals("00:00")) {
                p7 = "24:00";
            }
            int v0_1 = java.util.Calendar.getInstance();
            int v2_1 = v0_1.get(11);
            int v0_2 = v0_1.get(12);
            int v6_1 = p6.split(":");
            int v5_1 = Integer.parseInt(v6_1[0]);
            int v6_3 = Integer.parseInt(v6_1[1]);
            int v7_1 = p7.split(":");
            int v3_3 = Integer.parseInt(v7_1[0]);
            int vtmp12 = Integer.parseInt(v7_1[1]);
            int v2_3 = ((v2_1 * 60) + v0_2);
            if ((v2_3 < ((v5_1 * 60) + v6_3)) || (v2_3 >= ((v3_3 * 60) + vtmp12))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            com.yunke.util.j.d("----当前工作时间异常，设置全天---");
            return 1;
        }
    }

    public static boolean v(String p5, String p6)
    {
        if ((!android.text.TextUtils.isEmpty(p5)) && (!android.text.TextUtils.isEmpty(p6))) {
            if ("00:00".equals(p6)) {
                p6 = "24:00";
            }
            int v5_1 = p5.split(":");
            int v3_3 = ((Integer.parseInt(v5_1[0]) * 60) + Integer.parseInt(v5_1[1]));
            int v5_4 = p6.split(":");
            int v6_4 = ((Integer.parseInt(v5_4[0]) * 60) + Integer.parseInt(v5_4[1]));
            int v5_7 = java.util.Calendar.getInstance();
            int v0_5 = ((v5_7.get(11) * 60) + v5_7.get(12));
            if (v6_4 > v3_3) {
                if ((v0_5 < v3_3) || (v0_5 >= v6_4)) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                if ((v0_5 < v3_3) && (v0_5 >= v6_4)) {
                    return 0;
                } else {
                    return 1;
                }
            }
        } else {
            return 1;
        }
    }

    public static boolean w(String p2)
    {
        if (Integer.parseInt(p2.replaceAll("年", "")) != java.util.Calendar.getInstance().get(1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean x(String p1)
    {
        try {
            return java.time.LocalDate.parse(p1, java.time.format.DateTimeFormatter.ofPattern("yyyy-M-d")).isAfter(java.time.LocalDate.now());
        } catch (java.time.format.DateTimeParseException) {
            return 0;
        }
    }

    public static boolean y(String p5)
    {
        try {
            int v5_1;
            long v1_0 = com.yunke.common.utils.e.r();
            java.text.SimpleDateFormat v2_1 = new java.text.SimpleDateFormat("yyyy-MM-dd");
            long v3_3 = new java.text.SimpleDateFormat("yyyy年MM月dd日");
        } catch (Exception) {
            return 0;
        }
        if (!p5.contains("年")) {
            v5_1 = v2_1.parse(p5);
        } else {
            v5_1 = v3_3.parse(p5);
        }
        if (v5_1.getTime() != v2_1.parse(v1_0).getTime()) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean z(String p5)
    {
        try {
            int v5_4 = new java.text.SimpleDateFormat("yyyy年MM月dd").parse(p5.trim());
            java.util.Date v0_3 = java.util.Calendar.getInstance();
            boolean v2_0 = java.util.Calendar.getInstance();
            v2_0.add(2, -1);
        } catch (java.text.ParseException) {
            return 0;
        }
        if ((!v5_4.after(v2_0.getTime())) || (v5_4.after(v0_3.getTime()))) {
            return 0;
        } else {
            return 1;
        }
    }
}
