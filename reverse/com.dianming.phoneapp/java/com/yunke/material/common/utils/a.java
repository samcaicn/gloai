package com.yunke.material.common.utils;
public class a {

    public a()
    {
        return;
    }

    public static long A(String p2)
    {
        try {
            return new java.text.SimpleDateFormat("yyyy-MM-dd").parse(p2).getTime();
        } catch (java.text.ParseException) {
            return -1;
        }
    }

    public static String B(long p10)
    {
        String v10_2 = (p10 - System.currentTimeMillis());
        StringBuilder v0_2 = new StringBuilder();
        String v10_6 = ((v10_2 / 1000) / 60);
        long v3_1 = (v10_6 / 60);
        com.yunke.material.common.utils.a.h((v3_1 / 24), "天", v0_2);
        com.yunke.material.common.utils.a.h((v3_1 % 24), "小时", v0_2);
        com.yunke.material.common.utils.a.h((v10_6 % 60), "分钟", v0_2);
        v0_2.append("后");
        return v0_2.toString();
    }

    public static long C(String p2)
    {
        try {
            return new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss.SSS").parse(p2).getTime();
        } catch (java.text.ParseException) {
            return -1;
        }
    }

    public static String D(long p2)
    {
        return com.yunke.material.common.utils.a.G(com.yunke.material.common.utils.a.i(p2, java.util.TimeZone.getTimeZone("GMT"), java.util.TimeZone.getDefault()).getTime());
    }

    public static String E(String p2)
    {
        return com.yunke.material.common.utils.a.D(com.yunke.material.common.utils.a.C(p2));
    }

    public static String F(long p0)
    {
        return com.yunke.material.common.utils.a.G(p0);
    }

    private static String G(long p4)
    {
        long v0_2 = ((System.currentTimeMillis() - p4) / ((long) 60000));
        int v4_8 = 60;
        String v5_4 = 0;
        while (v0_2 >= 0) {
            if (v5_4 == null) {
                long v2_1 = v0_2 cmp 3;
                if (v2_1 >= 0) {
                    if ((v2_1 >= 0) && (v0_2 < 60)) {
                        int v4_3 = new StringBuilder();
                        v4_3.append(v0_2);
                        v4_3.append("分钟前");
                        return v4_3.toString();
                    }
                } else {
                    return "刚刚";
                }
            } else {
                if (v5_4 == 1) {
                    if (v0_2 >= 24) {
                        v4_8 = 24;
                    } else {
                        int v4_10 = new StringBuilder();
                        v4_10.append(v0_2);
                        v4_10.append("小时前");
                        return v4_10.toString();
                    }
                } else {
                    if (v5_4 == 2) {
                        if (v0_2 >= 30) {
                            v4_8 = 30;
                        } else {
                            int v4_15 = new StringBuilder();
                            v4_15.append(v0_2);
                            v4_15.append("天前");
                            return v4_15.toString();
                        }
                    } else {
                        if (v5_4 == 3) {
                            if (v0_2 >= 12) {
                                v4_8 = 12;
                            } else {
                                int v4_19 = new StringBuilder();
                                v4_19.append(v0_2);
                                v4_19.append("个月前");
                                return v4_19.toString();
                            }
                        } else {
                            if (v5_4 == 4) {
                                int v4_22 = new StringBuilder();
                                v4_22.append(v0_2);
                                v4_22.append("年前");
                                return v4_22.toString();
                            }
                        }
                    }
                }
            }
            v0_2 /= ((long) v4_8);
            v5_4++;
        }
        return 0;
    }

    public static String H(String p5, String p6, boolean p7)
    {
        if (!com.yunke.material.common.utils.b.o(p6)) {
            StringBuilder v0_10 = new java.text.SimpleDateFormat("yyyy-MM-dd");
            try {
                String v5_5 = (Math.abs((v0_10.parse(p5).getTime() - v0_10.parse(p6).getTime())) / ((long) 60000));
                StringBuilder v0_2 = 60;
                int v2_2 = 0;
            } catch (java.text.ParseException) {
                return "0";
            }
            while (v5_5 >= 0) {
                if (v2_2 == 0) {
                    long v3_3 = v5_5 cmp 3;
                    if (v3_3 >= 0) {
                        if ((v3_3 >= 0) && (v5_5 < 60)) {
                            String v5_6;
                            StringBuilder v0_4 = new StringBuilder();
                            v0_4.append(v5_5);
                            if (!p7) {
                                v5_6 = "分钟";
                            } else {
                                v5_6 = "分钟前";
                            }
                            v0_4.append(v5_6);
                            return v0_4.toString();
                        }
                    } else {
                        return "刚刚";
                    }
                } else {
                    if (v2_2 == 1) {
                        if (v5_5 >= 24) {
                            v0_2 = 24;
                        } else {
                            String v5_9;
                            StringBuilder v0_9 = new StringBuilder();
                            v0_9.append(v5_5);
                            if (!p7) {
                                v5_9 = "小时";
                            } else {
                                v5_9 = "小时前";
                            }
                            v0_9.append(v5_9);
                            return v0_9.toString();
                        }
                    } else {
                        if (v2_2 == 2) {
                            if (v5_5 >= 365) {
                                v0_2 = 360;
                            } else {
                                String v5_11;
                                StringBuilder v0_14 = new StringBuilder();
                                v0_14.append(v5_5);
                                if (!p7) {
                                    v5_11 = "天";
                                } else {
                                    v5_11 = "天前";
                                }
                                v0_14.append(v5_11);
                                return v0_14.toString();
                            }
                        } else {
                            String v5_13;
                            StringBuilder v0_16 = new StringBuilder();
                            v0_16.append(v5_5);
                            if (!p7) {
                                v5_13 = "年";
                            } else {
                                v5_13 = "年前";
                            }
                            v0_16.append(v5_13);
                            return v0_16.toString();
                        }
                    }
                }
                v5_5 /= ((long) v0_2);
                v2_2++;
            }
            return "0";
        } else {
            return "0";
        }
    }

    public static String I(String p6, boolean p7)
    {
        if (!com.yunke.material.common.utils.b.o(p6)) {
            try {
                long v4_2 = ((System.currentTimeMillis() - new java.text.SimpleDateFormat("yyyy-MM-dd").parse(p6).getTime()) / ((long) 60000));
                String v6_2 = 60;
                int v0_1 = 0;
            } catch (java.text.ParseException) {
                return "0";
            }
            while (v4_2 >= 0) {
                if (v0_1 == 0) {
                    long v2_5 = v4_2 cmp 3;
                    if (v2_5 >= 0) {
                        if ((v2_5 >= 0) && (v4_2 < 60)) {
                            String v7_1;
                            String v6_4 = new StringBuilder();
                            v6_4.append(v4_2);
                            if (p7 == null) {
                                v7_1 = "分钟";
                            } else {
                                v7_1 = "分钟前";
                            }
                            v6_4.append(v7_1);
                            return v6_4.toString();
                        }
                    } else {
                        return "刚刚";
                    }
                } else {
                    if (v0_1 == 1) {
                        if (v4_2 >= 24) {
                            v6_2 = 24;
                        } else {
                            String v7_2;
                            String v6_10 = new StringBuilder();
                            v6_10.append(v4_2);
                            if (p7 == null) {
                                v7_2 = "小时";
                            } else {
                                v7_2 = "小时前";
                            }
                            v6_10.append(v7_2);
                            return v6_10.toString();
                        }
                    } else {
                        if (v0_1 == 2) {
                            if (v4_2 >= 365) {
                                v6_2 = 360;
                            } else {
                                String v7_3;
                                String v6_15 = new StringBuilder();
                                v6_15.append(v4_2);
                                if (p7 == null) {
                                    v7_3 = "天";
                                } else {
                                    v7_3 = "天前";
                                }
                                v6_15.append(v7_3);
                                return v6_15.toString();
                            }
                        } else {
                            String v7_4;
                            String v6_18 = new StringBuilder();
                            v6_18.append(v4_2);
                            if (p7 == null) {
                                v7_4 = "年";
                            } else {
                                v7_4 = "年前";
                            }
                            v6_18.append(v7_4);
                            return v6_18.toString();
                        }
                    }
                }
                v4_2 /= ((long) v6_2);
                v0_1++;
            }
            return "0";
        } else {
            return "0";
        }
    }

    public static int J(java.util.Date p1)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        v0.setTime(p1);
        return v0.get(1);
    }

    public static String K(long p8)
    {
        String v8_8 = ((p8 - System.currentTimeMillis()) / ((long) 60000));
        StringBuilder v0_2 = 60;
        int v1 = 0;
        while(true) {
            long v4_3 = v8_8 cmp 0;
            if (v4_3 < 0) {
                break;
            }
            if (v1 == 0) {
                if (v4_3 > 0) {
                    if ((v4_3 > 0) && (v8_8 < 60)) {
                        return "即将结束";
                    }
                } else {
                    return "已结束";
                }
            } else {
                if (v1 == 1) {
                    if (v8_8 >= 24) {
                        v0_2 = 24;
                    } else {
                        StringBuilder v0_5 = new StringBuilder();
                        v0_5.append("仅剩");
                        v0_5.append(v8_8);
                        v0_5.append("小时");
                        return v0_5.toString();
                    }
                } else {
                    if (v1 == 2) {
                        if (v8_8 >= 30) {
                            v0_2 = 30;
                        } else {
                            if (v8_8 >= 7) {
                                String v8_7 = (v8_8 % 7);
                                if (v8_7 != 0) {
                                    StringBuilder v0_11 = new StringBuilder();
                                    v0_11.append("仅剩");
                                    v0_11.append(v8_7);
                                    v0_11.append("周");
                                    return v0_11.toString();
                                } else {
                                    return "仅剩1周";
                                }
                            } else {
                                StringBuilder v0_13 = new StringBuilder();
                                v0_13.append("仅剩");
                                v0_13.append(v8_8);
                                v0_13.append("天");
                                return v0_13.toString();
                            }
                        }
                    } else {
                        if (v1 == 3) {
                            if (v8_8 >= 12) {
                                v0_2 = 12;
                            } else {
                                StringBuilder v0_16 = new StringBuilder();
                                v0_16.append("仅剩");
                                v0_16.append(v8_8);
                                v0_16.append("月");
                                return v0_16.toString();
                            }
                        } else {
                            if (v1 == 4) {
                                StringBuilder v0_18 = new StringBuilder();
                                v0_18.append("仅剩");
                                v0_18.append(v8_8);
                                v0_18.append("年");
                                return v0_18.toString();
                            }
                        }
                    }
                }
            }
            v8_8 /= ((long) v0_2);
            v1++;
        }
        return 0;
    }

    public static java.util.Date L(String p2)
    {
        try {
            if (!com.yunke.material.common.utils.b.r(p2)) {
                return new java.util.Date();
            } else {
                return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(p2);
            }
        } catch (java.text.ParseException) {
            return new java.util.Date();
        }
    }

    public static long M(String p2)
    {
        try {
            if (!com.yunke.material.common.utils.b.r(p2)) {
                return 0;
            } else {
                return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(p2).getTime();
            }
        } catch (java.text.ParseException) {
            return 0;
        }
    }

    public static int a(String p4, String p5)
    {
        try {
            long v0_6 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US);
            int v4_3 = 60;
            return ((int) (((((v0_6.parse(p4).getTime() - v0_6.parse(p5).getTime()) / 1000) / v4_3) / 24) / v4_3));
        } catch (java.text.ParseException) {
            return 0;
        }
    }

    public static int b(String p4, String p5)
    {
        try {
            int v4_1;
            long v0_5 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US);
        } catch (java.text.ParseException) {
            return 0;
        }
        if (!com.yunke.material.common.utils.b.o(p4)) {
            v4_1 = v0_5.parse(p4);
        } else {
            v4_1 = new java.util.Date();
        }
        java.util.Date v5_1;
        if (!com.yunke.material.common.utils.b.o(p5)) {
            v5_1 = v0_5.parse(p5);
        } else {
            v5_1 = new java.util.Date();
        }
        return ((int) ((((Math.abs((v4_1.getTime() - v5_1.getTime())) / 1000) / 60) / 24) / 60));
    }

    public static int c(String p5)
    {
        long v0_1 = new java.util.Date();
        long v1 = com.yunke.material.common.utils.a.M(p5);
        if (v1 <= 0) {
            return 0;
        } else {
            return ((int) ((Math.abs((v0_1.getTime() - v1)) / 1000) / 60));
        }
    }

    public static String d(java.util.Date p3)
    {
        if (p3 == null) {
            return "";
        } else {
            return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.US).format(p3);
        }
    }

    public static String e(java.util.Date p2, String p3)
    {
        if (p2 == null) {
            return "";
        } else {
            return new java.text.SimpleDateFormat(p3, java.util.Locale.US).format(p2);
        }
    }

    public static java.util.Date f(String p2)
    {
        try {
            if (!com.yunke.material.common.utils.b.r(p2)) {
                return new java.util.Date();
            } else {
                return new java.text.SimpleDateFormat("yyyy-MM-dd").parse(p2);
            }
        } catch (java.text.ParseException) {
            return new java.util.Date();
        }
    }

    public static String g(String p3)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        java.text.SimpleDateFormat v1_1 = new java.text.SimpleDateFormat("yyyy-MM-dd");
        v0.setTime(new java.util.Date());
        v0.add(5, Integer.parseInt(p3));
        return v1_1.format(v0.getTime());
    }

    private static StringBuilder h(long p2, String p4, StringBuilder p5)
    {
        if (p2 > 0) {
            p5.append(p2);
            p5.append(p4);
        }
        return p5;
    }

    public static java.util.Date i(long p1, java.util.TimeZone p3, java.util.TimeZone p4)
    {
        return com.yunke.material.common.utils.a.k(new java.util.Date(p1), p3, p4);
    }

    public static long j(long p3, java.util.TimeZone p5, java.util.TimeZone p6)
    {
        if (p3 <= 0) {
            return 0;
        } else {
            return (p3 - ((long) (p5.getRawOffset() - p6.getRawOffset())));
        }
    }

    public static java.util.Date k(java.util.Date p2, java.util.TimeZone p3, java.util.TimeZone p4)
    {
        if (p2 == 0) {
            return 0;
        } else {
            return new java.util.Date((p2.getTime() - ((long) (p3.getRawOffset() - p4.getRawOffset()))));
        }
    }

    public static String l(String p4)
    {
        String v1 = "18-25";
        if (!com.yunke.material.common.utils.b.o(p4)) {
            int v4_1;
            if (p4.length() <= 10) {
                try {
                    v4_1 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).parse(p4);
                } catch (java.text.ParseException) {
                    v4_1 = 0;
                }
            } else {
                v4_1 = com.yunke.material.common.utils.a.L(p4);
            }
            if (v4_1 != 0) {
                int v0_2 = java.util.Calendar.getInstance();
                int v3_1 = v0_2.get(1);
                v0_2.setTime(v4_1);
                int v4_2 = v0_2.get(1);
                int v0_3 = (v4_2 + 18);
                if (v0_3 <= v3_1) {
                    if ((v0_3 > v3_1) || ((v4_2 + 25) < v3_1)) {
                        if (((v4_2 + 25) >= v3_1) || ((v4_2 + 32) < v3_1)) {
                            v1 = "32岁以上";
                        } else {
                            v1 = "25-32";
                        }
                    }
                } else {
                    v1 = "18岁以下";
                }
                return v1;
            } else {
                return "18-25";
            }
        } else {
            return "18-25";
        }
    }

    public static String m(String p9, android.content.Context p10)
    {
        String v2_6;
        String v9_1 = com.yunke.material.common.utils.a.L(p9);
        int v10_2 = new java.util.Date();
        String v0_3 = new StringBuilder();
        v0_3.append(com.yunke.material.common.utils.a.J(v9_1));
        v0_3.append("");
        String v0_1 = v0_3.toString().substring(2);
        String v2_2 = new StringBuilder();
        v2_2.append("");
        v2_2.append(com.yunke.material.common.utils.a.y(v9_1));
        if (v2_2.toString().length() != 1) {
            v2_6 = new StringBuilder();
            v2_6.append("");
        } else {
            v2_6 = new StringBuilder();
            v2_6.append("0");
        }
        String v5_6;
        v2_6.append(com.yunke.material.common.utils.a.y(v9_1));
        String v2_8 = v2_6.toString();
        String v5_2 = new StringBuilder();
        v5_2.append("");
        v5_2.append(com.yunke.material.common.utils.a.q(v9_1));
        if (v5_2.toString().length() != 1) {
            v5_6 = new StringBuilder();
            v5_6.append("");
        } else {
            v5_6 = new StringBuilder();
            v5_6.append("0");
        }
        String v6_7;
        v5_6.append(com.yunke.material.common.utils.a.q(v9_1));
        String v5_8 = v5_6.toString();
        String v6_3 = new StringBuilder();
        v6_3.append("");
        v6_3.append(com.yunke.material.common.utils.a.v(v9_1));
        if (v6_3.toString().length() != 1) {
            v6_7 = new StringBuilder();
            v6_7.append("");
        } else {
            v6_7 = new StringBuilder();
            v6_7.append("0");
        }
        String v1_0;
        v6_7.append(com.yunke.material.common.utils.a.v(v9_1));
        String v6_9 = v6_7.toString();
        String v7_4 = new StringBuilder();
        v7_4.append("");
        v7_4.append(com.yunke.material.common.utils.a.x(v9_1));
        if (v7_4.toString().length() != 1) {
            int v3_8 = new StringBuilder();
            v3_8.append("");
            v3_8.append(com.yunke.material.common.utils.a.x(v9_1));
            v1_0 = v3_8.toString();
        } else {
            String v1_2 = new StringBuilder();
            v1_2.append("0");
            v1_2.append(com.yunke.material.common.utils.a.x(v9_1));
            v1_0 = v1_2.toString();
        }
        if ((com.yunke.material.common.utils.a.J(v9_1) != com.yunke.material.common.utils.a.J(v10_2)) || ((com.yunke.material.common.utils.a.y(v9_1) != com.yunke.material.common.utils.a.y(v10_2)) || (com.yunke.material.common.utils.a.q(v10_2) != com.yunke.material.common.utils.a.q(v9_1)))) {
            if (com.yunke.material.common.utils.a.J(v9_1) == com.yunke.material.common.utils.a.J(v10_2)) {
                String v9_4 = new StringBuilder();
                v9_4.append(v2_8);
                v9_4.append("-");
                v9_4.append(v5_8);
                v9_4.append(" ");
                v9_4.append(v6_9);
                v9_4.append(":");
                v9_4.append(v1_0);
                return v9_4.toString();
            } else {
                String v9_7 = new StringBuilder();
                v9_7.append(v0_1);
                v9_7.append("-");
                v9_7.append(v2_8);
                v9_7.append("-");
                v9_7.append(v5_8);
                v9_7.append(" ");
                v9_7.append(v6_9);
                v9_7.append(":");
                v9_7.append(v1_0);
                return v9_7.toString();
            }
        } else {
            String v9_10 = new StringBuilder();
            v9_10.append(v6_9);
            v9_10.append(":");
            v9_10.append(v1_0);
            return v9_10.toString();
        }
    }

    public static String n(String p13, android.content.Context p14)
    {
        String v6_6;
        int v0_1 = (((System.currentTimeMillis() - com.yunke.material.common.utils.a.L(p13).getTime()) / 1000) / 60);
        String v13_1 = com.yunke.material.common.utils.a.L(p13);
        String v14_1 = new java.util.Date();
        String v4_1 = new StringBuilder();
        v4_1.append(com.yunke.material.common.utils.a.J(v13_1));
        v4_1.append("");
        String v4_3 = v4_1.toString().substring(2);
        String v6_2 = new StringBuilder();
        v6_2.append("");
        v6_2.append(com.yunke.material.common.utils.a.y(v13_1));
        if (v6_2.toString().length() != 1) {
            v6_6 = new StringBuilder();
            v6_6.append("");
        } else {
            v6_6 = new StringBuilder();
            v6_6.append("0");
        }
        String v9_6;
        v6_6.append(com.yunke.material.common.utils.a.y(v13_1));
        String v6_8 = v6_6.toString();
        String v9_2 = new StringBuilder();
        v9_2.append("");
        v9_2.append(com.yunke.material.common.utils.a.q(v13_1));
        if (v9_2.toString().length() != 1) {
            v9_6 = new StringBuilder();
            v9_6.append("");
        } else {
            v9_6 = new StringBuilder();
            v9_6.append("0");
        }
        String v10_7;
        v9_6.append(com.yunke.material.common.utils.a.q(v13_1));
        String v9_8 = v9_6.toString();
        String v10_3 = new StringBuilder();
        v10_3.append("");
        v10_3.append(com.yunke.material.common.utils.a.v(v13_1));
        if (v10_3.toString().length() != 1) {
            v10_7 = new StringBuilder();
            v10_7.append("");
        } else {
            v10_7 = new StringBuilder();
            v10_7.append("0");
        }
        String v5_1;
        v10_7.append(com.yunke.material.common.utils.a.v(v13_1));
        String v10_9 = v10_7.toString();
        long v11_6 = new StringBuilder();
        v11_6.append("");
        v11_6.append(com.yunke.material.common.utils.a.x(v13_1));
        if (v11_6.toString().length() != 1) {
            long v7_1 = new StringBuilder();
            v7_1.append("");
            v7_1.append(com.yunke.material.common.utils.a.x(v13_1));
            v5_1 = v7_1.toString();
        } else {
            String v5_3 = new StringBuilder();
            v5_3.append("0");
            v5_3.append(com.yunke.material.common.utils.a.x(v13_1));
            v5_1 = v5_3.toString();
        }
        long v7_3 = v0_1 cmp 3;
        if (v7_3 >= 0) {
            if ((v7_3 < 0) || (v0_1 >= 60)) {
                if ((com.yunke.material.common.utils.a.J(v13_1) != com.yunke.material.common.utils.a.J(v14_1)) || ((com.yunke.material.common.utils.a.y(v13_1) != com.yunke.material.common.utils.a.y(v14_1)) || (com.yunke.material.common.utils.a.q(v14_1) != com.yunke.material.common.utils.a.q(v13_1)))) {
                    if ((com.yunke.material.common.utils.a.J(v13_1) != com.yunke.material.common.utils.a.J(v14_1)) || ((com.yunke.material.common.utils.a.y(v13_1) != com.yunke.material.common.utils.a.y(v14_1)) || ((com.yunke.material.common.utils.a.q(v14_1) - com.yunke.material.common.utils.a.q(v13_1)) != 1))) {
                        if (com.yunke.material.common.utils.a.J(v13_1) == com.yunke.material.common.utils.a.J(v14_1)) {
                            String v13_4 = new StringBuilder();
                            v13_4.append(v6_8);
                            v13_4.append("-");
                            v13_4.append(v9_8);
                            v13_4.append(" ");
                            v13_4.append(v10_9);
                            v13_4.append(":");
                            v13_4.append(v5_1);
                            return v13_4.toString();
                        } else {
                            String v13_7 = new StringBuilder();
                            v13_7.append(v4_3);
                            v13_7.append("-");
                            v13_7.append(v6_8);
                            v13_7.append("-");
                            v13_7.append(v9_8);
                            v13_7.append(" ");
                            v13_7.append(v10_9);
                            v13_7.append(":");
                            v13_7.append(v5_1);
                            return v13_7.toString();
                        }
                    } else {
                        String v13_10 = new StringBuilder();
                        v13_10.append("昨天 ");
                        v13_10.append(v10_9);
                        v13_10.append(":");
                        v13_10.append(v5_1);
                        return v13_10.toString();
                    }
                } else {
                    String v13_13 = new StringBuilder();
                    v13_13.append("今天 ");
                    v13_13.append(v10_9);
                    v13_13.append(":");
                    v13_13.append(v5_1);
                    return v13_13.toString();
                }
            } else {
                String v13_16 = new StringBuilder();
                v13_16.append(v0_1);
                v13_16.append("分钟前");
                return v13_16.toString();
            }
        } else {
            return "刚刚";
        }
    }

    public static String o(long p1, android.content.Context p3)
    {
        if (!android.text.format.DateUtils.isToday(p1)) {
            return android.text.format.DateFormat.getDateFormat(p3).format(Long.valueOf(p1));
        } else {
            return android.text.format.DateFormat.getTimeFormat(p3).format(Long.valueOf(p1));
        }
    }

    public static String p(String p2, android.content.Context p3)
    {
        long v0 = com.yunke.material.common.utils.a.C(p2);
        if (!android.text.format.DateUtils.isToday(v0)) {
            return android.text.format.DateFormat.getDateFormat(p3).format(Long.valueOf(v0));
        } else {
            return android.text.format.DateFormat.getTimeFormat(p3).format(Long.valueOf(v0));
        }
    }

    public static int q(java.util.Date p1)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        v0.setTime(p1);
        return v0.get(5);
    }

    public static String r(String p2)
    {
        try {
            return new java.text.SimpleDateFormat("MM月dd日").format(new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(p2));
        } catch (Exception) {
            return "";
        }
    }

    public static String s(long p1, String p3)
    {
        return new java.text.SimpleDateFormat(p3).format(new java.util.Date(p1));
    }

    public static String t(long p3)
    {
        return new java.text.SimpleDateFormat("yyyy-MM-dd").format(Long.valueOf(com.yunke.material.common.utils.a.j(p3, java.util.TimeZone.getTimeZone("GMT"), java.util.TimeZone.getDefault())));
    }

    public static String u(long p3)
    {
        return new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss.SSS").format(Long.valueOf(com.yunke.material.common.utils.a.j(p3, java.util.TimeZone.getTimeZone("GMT"), java.util.TimeZone.getDefault())));
    }

    public static int v(java.util.Date p1)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        v0.setTime(p1);
        return v0.get(11);
    }

    public static long w(java.util.Date p2)
    {
        long v0_0 = java.util.Calendar.getInstance();
        v0_0.setTime(p2);
        return v0_0.getTimeInMillis();
    }

    public static int x(java.util.Date p1)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        v0.setTime(p1);
        return v0.get(12);
    }

    public static int y(java.util.Date p1)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        v0.setTime(p1);
        return (v0.get(2) + 1);
    }

    public static int z(java.util.Date p1)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        v0.setTime(p1);
        return v0.get(13);
    }
}
