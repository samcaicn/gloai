package com.yunke.material.common.utils;
public class b {
    static final int a = 160;
    static final int[] b;
    static final char[] c;

    static b()
    {
        char[] v0_1 = new int[24];
        v0_1 = {1601, 1637, 1833, 2078, 2274, 2302, 2433, 2594, 2787, 3106, 3212, 3472, 3635, 3722, 3730, 3858, 4027, 4086, 4390, 4558, 4684, 4925, 5249, 5600};
        com.yunke.material.common.utils.b.b = v0_1;
        char[] v0_3 = new char[23];
        v0_3 = {97, 98, 99, 100, 101, 102, 103, 104, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 119, 120, 121, 122};
        com.yunke.material.common.utils.b.c = v0_3;
        return;
    }

    public b()
    {
        return;
    }

    public static boolean A(String p2)
    {
        boolean v2_2 = p2.split("\\.");
        if (v2_2.length > 1) {
            boolean v2_4 = v2_2[(v2_2.length - 1)];
            if (!"png".equals(v2_4)) {
                if (!"jpg".equals(v2_4)) {
                    if ("gif".equals(v2_4)) {
                        return 1;
                    }
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        }
        return 0;
    }

    public static String B(String p2)
    {
        if (!com.yunke.material.common.utils.b.r(p2)) {
            return "";
        } else {
            return p2.replace(" ", "");
        }
    }

    public static String C(String p2)
    {
        try {
            if (p2.length() <= 1) {
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append("0");
                v0_2.append(p2);
                p2 = v0_2.toString();
            }
        } catch (Exception) {
        }
        return p2;
    }

    public static int a(String p4)
    {
        int v0_0 = 0;
        int v1 = 0;
        while (v0_0 < p4.length()) {
            int v2_1 = (v0_0 + 1);
            if (!p4.substring(v0_0, v2_1).matches("[一-龥]")) {
                v1++;
            } else {
                v1 += 2;
            }
            v0_0 = v2_1;
        }
        return v1;
    }

    public static String b(String p3)
    {
        if (com.yunke.material.common.utils.b.r(p3)) {
            float v0_3 = Float.valueOf(p3).floatValue();
            if (v0_3 > 1148846080) {
                p3 = String.valueOf(Math.round((v0_3 / 1148846080)));
            }
        }
        return p3;
    }

    public static boolean c(String p2)
    {
        if (!java.util.regex.Pattern.compile("[{]\"code\":[0-9]+,\"data\":\"(([^{\\[].*)||(\"\")),\"msg\":\"(([^{\\[].*)||(\"\"))\"[}]").matcher(p2.replace(" ", "")).matches()) {
            return 0;
        } else {
            return 1;
        }
    }

    static char d(byte[] p3)
    {
        int v0 = 0;
        int v1_0 = 0;
        while (v1_0 < p3.length) {
            p3[v1_0] = ((byte) (p3[v1_0] + -160));
            v1_0++;
        }
        int v1_3 = ((p3[0] * 100) + p3[1]);
        while (v0 < 23) {
            char v3_2 = com.yunke.material.common.utils.b.b;
            if ((v1_3 < v3_2[v0]) || (v1_3 >= v3_2[(v0 + 1)])) {
                v0++;
            } else {
                return com.yunke.material.common.utils.b.c[v0];
            }
        }
        return 45;
    }

    private static Character e(char p3)
    {
        try {
            Character v3_4 = String.valueOf(p3).getBytes("GBK");
            byte v1_2 = v3_4[0];
        } catch (java.io.UnsupportedEncodingException) {
            return 0;
        }
        if ((v1_2 >= 128) || (v1_2 <= 0)) {
            return Character.valueOf(com.yunke.material.common.utils.b.d(v3_4));
        } else {
            return 0;
        }
    }

    public static boolean f(String p1)
    {
        if ((!com.yunke.material.common.utils.b.r(p1)) || (p1.split("\\?").length <= 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static String[] g(String p2, String p3, String p4)
    {
        return p2.substring(p3.length(), (p2.length() - p3.length())).split(p4);
    }

    public static String h(int p10)
    {
        String v2 = "�?";
        String v4 = "�?";
        String v6 = "�?";
        return new String[] {"�?", "�?"})[p10];
    }

    public static String i(String p3)
    {
        if ((com.yunke.material.common.utils.b.r(p3)) && (p3.contains("."))) {
            String[] v0_5 = p3.split("\\.");
            if (v0_5.length > 1) {
                return v0_5[0];
            }
        }
        if (com.yunke.material.common.utils.b.o(p3)) {
            p3 = "0";
        }
        return p3;
    }

    public static String j(String p5, com.yunke.material.common.utils.b$a p6)
    {
        StringBuffer v0_1 = new StringBuffer();
        int v1 = p5.length();
        int v3 = 0;
        if ((com.yunke.material.common.utils.b$a.c == p6) && (p5.matches("\\p{ASCII}+"))) {
            return p5.substring(0, 1);
        }
        while (v3 < v1) {
            com.yunke.material.common.utils.b$a v2_0 = p5.charAt(v3);
            if ((v2_0 >> 7) != 0) {
                v0_1.append(String.valueOf(com.yunke.material.common.utils.b.e(v2_0).charValue()));
                if (com.yunke.material.common.utils.b$a.c == p6) {
                    break;
                }
            } else {
                if (com.yunke.material.common.utils.b$a.a == p6) {
                    v0_1.append(v2_0);
                }
            }
            v3++;
        }
        if (v0_1.length() != 0) {
            return v0_1.toString();
        } else {
            return 0;
        }
    }

    public static String k(String p1, int p2)
    {
        if (!com.yunke.material.common.utils.b.r(p1)) {
            return "";
        } else {
            if (p1.length() > p2) {
                p1 = p1.substring(0, p2).concat("...");
            }
            return p1;
        }
    }

    public static String l(String p2)
    {
        StringBuilder v0_1 = new StringBuilder(p2);
        v0_1.setCharAt(0, Character.toUpperCase(v0_1.charAt(0)));
        return v0_1.toString();
    }

    public static boolean m(String p1)
    {
        return String.valueOf(p1).matches("[一-龥]");
    }

    public static boolean n(String p1)
    {
        if (p1 == 0) {
            return 0;
        } else {
            return p1.matches("\\w+(\\.\\w+)*@\\w+(\\.\\w+)+");
        }
    }

    public static boolean o(String p0)
    {
        if ((p0 != 0) && (p0.trim().length() != 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean p(String p1)
    {
        if (p1.split(" ").length <= 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean q(String p1)
    {
        if (!com.yunke.material.common.utils.b.o(p1)) {
            return p1.contains("http");
        } else {
            return 0;
        }
    }

    public static boolean r(String p0)
    {
        if ((p0 == 0) || (p0.trim().length() <= 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean s(String p2)
    {
        if (p2 == 0) {
            return 0;
        } else {
            return p2.replace(" ", "").matches("[0-9]{7,15}");
        }
    }

    public static boolean t(String p1)
    {
        if (java.util.regex.Pattern.compile("[0-9]*").matcher(p1).matches()) {
            return 1;
        } else {
            return 0;
        }
    }

    public static boolean u(String p1)
    {
        if ((p1 == 0) || (!p1.matches("^{6,16}$"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean v(String p2)
    {
        if (p2 == 0) {
            return 0;
        } else {
            return p2.replace(" ", "").matches("1[0-9]{10}");
        }
    }

    public static boolean w(String p1)
    {
        if ((!com.yunke.material.common.utils.b.r(p1)) || (!p1.matches("^[0-9a-zA-Z一-龥-_]{2,15}$"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static String x(double p3, int p5)
    {
        String v0_1 = new StringBuilder();
        if (p5 != null) {
            v0_1.append("#.");
            int v2_1 = 0;
            while (v2_1 < p5) {
                v0_1.append("#");
                v2_1++;
            }
        } else {
            v0_1.append("#");
        }
        return new java.text.DecimalFormat(v0_1.toString()).format(p3);
    }

    public static String y(int p1)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(p1);
        v0_1.append("");
        return com.yunke.material.common.utils.b.z(v0_1.toString());
    }

    public static String z(String p9)
    {
        if ((!"".equals(p9)) && (p9 != null)) {
            long v1_1 = Long.parseLong(p9.trim());
            double v3_1 = ((double) v1_1);
            double v5_1 = Math.pow(4621819117588971520, 4616189618054758400);
            if (v3_1 < v5_1) {
                String v9_3 = new StringBuilder();
                v9_3.append(v1_1);
                v9_3.append("");
                return v9_3.toString();
            } else {
                String v9_5 = ((int) (v3_1 / v5_1));
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append(v9_5);
                v0_2.append("�?+");
                return v0_2.toString();
            }
        } else {
            return "0";
        }
    }
}
