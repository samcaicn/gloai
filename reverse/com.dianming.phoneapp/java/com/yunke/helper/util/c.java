package com.yunke.helper.util;
public class c {

    public c()
    {
        return;
    }

    public static String a(String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            StringBuilder v2_6 = new StringBuilder();
            v2_6.append("当前是否包括空白自负：  ");
            v2_6.append(p4.contains("‮"));
            com.yunke.util.LogUtils.a.c(v2_6.toString());
            if (!p4.contains("‮")) {
                p4 = com.yunke.helper.util.c.f(p4);
            } else {
                p4 = com.yunke.helper.util.c.f(com.yunke.helper.util.c.b(p4));
                return p4;
            }
        }
        return p4;
    }

    private static String b(String p6)
    {
        StringBuilder v0_1 = new StringBuilder();
        int v1_1 = 0;
        while (v1_1 < p6.length()) {
            String v2_1 = String.valueOf(p6.charAt(v1_1));
            com.yunke.util.LogUtils v3 = com.yunke.util.LogUtils.a;
            int v4_1 = new StringBuilder();
            v4_1.append("当前位置 =");
            v4_1.append(v1_1);
            v3.c(v4_1.toString());
            if (!"‮".equals(v2_1)) {
                v0_1.append(v2_1);
            } else {
                int v4_5 = (v1_1 + 2);
                if (v4_5 > p6.length()) {
                } else {
                    String v2_4 = new StringBuilder();
                    v2_4.append(p6.charAt((v1_1 + 1)));
                    v2_4.append(p6.charAt(v4_5));
                    int v1_6 = new StringBuilder();
                    v1_6.append("反转前的字符串=");
                    v1_6.append(v2_4);
                    v3.c(v1_6.toString());
                    int v1_10 = new StringBuffer(v2_4.toString()).reverse();
                    String v2_7 = new StringBuilder();
                    v2_7.append("反转后的字符串=");
                    v2_7.append(v1_10);
                    v3.c(v2_7.toString());
                    v0_1.append(v1_10);
                    v1_1 = v4_5;
                }
            }
            v1_1++;
        }
        int v1_12 = new StringBuilder();
        v1_12.append("text =");
        v1_12.append(v0_1);
        com.yunke.util.LogUtils.a.c(v1_12.toString());
        return v0_1.toString();
    }

    public static double c(String p14, String p15)
    {
        int v3_4;
        double v0_0 = p14.length();
        int v1 = p15.length();
        if (v0_0 != 0) {
            v3_4 = 0;
        } else {
            v3_4 = v1;
        }
        if (v1 == 0) {
            v3_4 = v0_0;
        }
        if ((v0_0 != 0) && (v1 != 0)) {
            int v3_0 = (v0_0 + 1);
            int v6_0 = new int[2];
            v6_0[1] = (v1 + 1);
            v6_0[0] = v3_0;
            int v3_3 = ((int[][]) reflect.Array.newInstance(Integer.TYPE, v6_0));
            int v5_1 = 0;
            int v6_1 = 0;
            while (v5_1 <= v0_0) {
                v3_3[v5_1][0] = v6_1;
                v6_1++;
                v5_1++;
            }
            int v5_2 = 0;
            int v6_2 = 0;
            while (v5_2 <= v1) {
                v3_3[0][v5_2] = v6_2;
                v6_2++;
                v5_2++;
            }
            int[] v14_1 = p14.toCharArray();
            char[] v15_1 = p15.toCharArray();
            int v5_3 = 1;
            while (v5_3 <= v0_0) {
                int v6_3 = 1;
                while (v6_3 <= v1) {
                    int v9_1;
                    int v8_0 = (v5_3 - 1);
                    int v10_0 = (v6_3 - 1);
                    if (v14_1[v8_0] != v15_1[v10_0]) {
                        v9_1 = 1;
                    } else {
                        v9_1 = 0;
                    }
                    int v8_1 = v3_3[v8_0];
                    int v12 = v3_3[v5_3];
                    int v8_3 = (v8_1[v10_0] + v9_1);
                    v12[v6_3] = Math.min((v8_1[v6_3] + 1), (v12[v10_0] + 1));
                    int v9_3 = v3_3[v5_3];
                    v9_3[v6_3] = Math.min(v9_3[v6_3], v8_3);
                    v6_3++;
                }
                v5_3++;
            }
            v3_4 = v3_3[v0_0][v1];
        }
        return new java.math.BigDecimal((4607182418800017408 - ((((double) v3_4) * 4607182418800017408) / ((double) Math.max(v0_0, v1))))).setScale(2, java.math.RoundingMode.HALF_UP).doubleValue();
    }

    private static boolean d(int p1)
    {
        if ((p1 <= 1998) || (p1 >= 40869)) {
            return 0;
        } else {
            return 1;
        }
    }

    private static String e(String p11)
    {
        StringBuilder v0_1 = new StringBuilder();
        int v3 = 0;
        String v4 = 0;
        int v6_1 = 0;
        com.yunke.util.LogUtils v5_1 = -1;
        while (v3 < p11.length()) {
            if (v4 == null) {
                if (v3 > v5_1) {
                    if (v5_1 == -1) {
                        if ("[".equals(String.valueOf(p11.charAt(v3)))) {
                            com.yunke.util.LogUtils.a.c("当前字符  找到[");
                            boolean v7_18 = (v3 + 1);
                            while ((v7_18 < (v3 + 6)) && (v7_18 < p11.length())) {
                                if (!"]".equals(String.valueOf(p11.charAt(v3)))) {
                                    v7_18++;
                                } else {
                                    com.yunke.util.LogUtils.a.c("当前字符  找到]");
                                    v5_1 = v7_18;
                                    break;
                                }
                            }
                        }
                        if (v3 > 0) {
                            boolean v7_19 = (v3 + 2);
                            if ((v7_19 < p11.length()) && (v3 <= (p11.length() - 1))) {
                                v6_1--;
                                if (v6_1 <= 0) {
                                    if ((!com.yunke.helper.util.c.d(p11.codePointAt(v3))) || ((!com.yunke.helper.util.c.d(p11.codePointAt((v3 - 1)))) || ((!com.yunke.helper.util.c.d(p11.codePointAt((v3 + 1)))) || (!com.yunke.helper.util.c.d(p11.codePointAt(v7_19)))))) {
                                        if (v4 == null) {
                                            v0_1.append(p11.charAt(v3));
                                            boolean v8_4 = new StringBuilder();
                                            v8_4.append("跳过处理倒序==i=");
                                            v8_4.append(v3);
                                            v8_4.append("    ");
                                            v8_4.append(p11.charAt(v3));
                                            com.yunke.util.LogUtils.a.c(v8_4.toString());
                                        } else {
                                            int v6_0 = com.yunke.util.LogUtils.a;
                                            v6_0.c("reverse== true");
                                            v0_1.append("‮");
                                            v0_1.append(p11.charAt((v3 + 1)));
                                            v0_1.append(p11.charAt(v3));
                                            v0_1.append("‬");
                                            boolean v7_13 = ((int) (Math.floor((Math.random() * 4613937818241073152)) + 4613937818241073152));
                                            boolean v8_7 = new StringBuilder();
                                            v8_7.append("MDFFFFFFFFF   ");
                                            v8_7.append(v7_13);
                                            v6_0.c(v8_7.toString());
                                            v6_1 = v7_13;
                                        }
                                        v3++;
                                    } else {
                                        v4 = 1;
                                    }
                                }
                            }
                        }
                        boolean v8_21 = new StringBuilder();
                        v8_21.append("不符合反转条件  ");
                        v8_21.append(v3);
                        com.yunke.util.LogUtils.a.c(v8_21.toString());
                    }
                } else {
                    boolean v8_1 = new StringBuilder();
                    v8_1.append("当前是表情位置");
                    v8_1.append(v3);
                    com.yunke.util.LogUtils.a.c(v8_1.toString());
                }
            } else {
                v4 = 0;
            }
        }
        String v1_1 = new StringBuilder();
        v1_1.append("ssssssss== =");
        v1_1.append(v0_1);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        return v0_1.toString();
    }

    private static String f(String p16)
    {
        StringBuilder v1_1 = new StringBuilder();
        String v2_12 = -1;
        int v6_0 = -1;
        int v4 = 0;
        String v5 = 0;
        int v7_0 = 0;
        while (v4 < p16.length()) {
            if (v5 == null) {
                if (v4 > v6_0) {
                    int v8_5 = com.yunke.util.LogUtils.a;
                    String v9_5 = new StringBuilder();
                    v9_5.append("c>=nnnnn=======");
                    v9_5.append(v4);
                    v8_5.c(v9_5.toString());
                    if ((v6_0 == v2_12) && ("[".equals(String.valueOf(p16.charAt(v4))))) {
                        v8_5.c("当前字符  找到[");
                        int v8_6 = (v4 + 1);
                        while (v8_6 < (v4 + 6)) {
                            if ((v8_6 >= p16.length()) || (!"]".equals(String.valueOf(p16.charAt(v8_6))))) {
                                v8_6++;
                            } else {
                                com.yunke.util.LogUtils.a.c("当前字符  找到]");
                                v6_0 = v8_6;
                                break;
                            }
                        }
                    }
                    if ((v2_12 == v6_0) && (v4 > 0)) {
                        int v8_7 = (v4 + 2);
                        if ((v8_7 < p16.length()) && (v4 <= (p16.length() - 1))) {
                            String v9_20 = p16.codePointAt(v4);
                            int v11_1 = p16.codePointAt((v4 - 1));
                            int v12 = (v4 + 1);
                            int v13 = p16.codePointAt(v12);
                            int v14 = p16.codePointAt(v8_7);
                            com.yunke.util.LogUtils v15 = com.yunke.util.LogUtils.a;
                            String v2_15 = new StringBuilder();
                            v2_15.append("当前：  ");
                            v2_15.append(p16.charAt(v4));
                            v2_15.append("   下一个   ");
                            v2_15.append(p16.charAt(v12));
                            v2_15.append("   第三个   ");
                            v2_15.append(p16.charAt(v8_7));
                            v15.c(v2_15.toString());
                            String v2_2 = new StringBuilder();
                            v2_2.append("当前字符codePointAt:  ");
                            v2_2.append(v9_20);
                            v2_2.append("     codePointAtChild  ");
                            v2_2.append(v11_1);
                            v2_2.append("   pointAt:  ");
                            v2_2.append(v13);
                            v2_2.append("   pointAt2:  ");
                            v2_2.append(v14);
                            v15.c(v2_2.toString());
                            if ((v9_20 <= 19968) || (v9_20 >= 40869)) {
                                if (v5 == null) {
                                    v1_1.append(p16.charAt(v4));
                                    int v3_12 = new StringBuilder();
                                    v3_12.append("跳过处理倒序==i=");
                                    v3_12.append(v4);
                                    v3_12.append("    ");
                                    v3_12.append(p16.charAt(v4));
                                    com.yunke.util.LogUtils.a.c(v3_12.toString());
                                } else {
                                    String v2_10 = com.yunke.util.LogUtils.a;
                                    v2_10.c("i111== true");
                                    v1_1.append("‮");
                                    v1_1.append(p16.charAt((v4 + 1)));
                                    v1_1.append(p16.charAt(v4));
                                    v1_1.append("‬");
                                    v7_0 = ((int) (Math.floor((Math.random() * 4613937818241073152)) + 4613937818241073152));
                                    int v3_21 = new StringBuilder();
                                    v3_21.append("MDFFFFFFFFF   ");
                                    v3_21.append(v7_0);
                                    v2_10.c(v3_21.toString());
                                }
                                v4++;
                                v2_12 = -1;
                            } else {
                                v7_0--;
                                if ((v7_0 > 0) || ((v11_1 <= 19968) || ((v11_1 >= 40869) || ((v13 <= 19968) || ((v13 >= 40869) || ((v14 <= 19968) || (v14 >= 40869))))))) {
                                } else {
                                    v15.c("当前啊啊啊啊   i111 = true");
                                    v5 = 1;
                                }
                            }
                        }
                    }
                    int v3_24 = new StringBuilder();
                    v3_24.append("表情范围  i=");
                    v3_24.append(v4);
                    com.yunke.util.LogUtils.a.c(v3_24.toString());
                } else {
                    String v9_1 = new StringBuilder();
                    v9_1.append("i=======");
                    v9_1.append(v4);
                    com.yunke.util.LogUtils.a.c(v9_1.toString());
                }
            } else {
                v5 = 0;
            }
        }
        String v2_4 = new StringBuilder();
        v2_4.append("ssssssss== =");
        v2_4.append(v1_1);
        com.yunke.util.LogUtils.a.c(v2_4.toString());
        return v1_1.toString();
    }
}
