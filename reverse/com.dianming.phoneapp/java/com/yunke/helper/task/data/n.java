package com.yunke.helper.task.data;
public class n {
    private static int a;
    private static int b;
    private static int c;
    private static java.util.List d;
    private static java.util.List e;
    private static int f;
    private static String g;
    private static String h;
    private static String i;
    private static int j;
    private static int k;
    private static boolean l;

    public n()
    {
        return;
    }

    public static void a(String p1)
    {
        if (com.yunke.helper.task.data.n.e == null) {
            com.yunke.helper.task.data.n.e = new java.util.ArrayList();
        }
        if (!com.yunke.helper.task.data.n.e.contains(p1)) {
            com.yunke.helper.task.data.n.e.add(p1);
        }
        return;
    }

    public static void b()
    {
        String v0_2;
        com.yunke.helper.task.data.n.a = (com.yunke.helper.task.data.n.a + 1);
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.n.h)) {
            v0_2 = "";
        } else {
            String v0_6 = new StringBuilder();
            v0_6.append("本次操作将");
            v0_6.append(com.yunke.helper.task.data.n.i);
            v0_6.append(com.yunke.helper.task.data.n.h);
            v0_6.append(" 个");
            v0_6.append(com.yunke.helper.task.data.n.g);
            v0_2 = v0_6.toString();
        }
        int v1_7;
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.n.h)) {
            v1_7 = 0;
        } else {
            v1_7 = ((com.yunke.helper.task.data.n.a * 100) / Integer.parseInt(com.yunke.helper.task.data.n.h));
        }
        String v3_2;
        String v2_3 = new StringBuilder();
        v2_3.append("成功添加");
        String v3_1 = com.yunke.helper.task.data.n.j;
        com.yunke.helper.a0$i v4_0 = "-";
        if (v3_1 <= null) {
            v3_2 = "-";
        } else {
            v3_2 = Integer.valueOf(v3_1);
        }
        v2_3.append(v3_2);
        v2_3.append("个");
        String v2_4 = v2_3.toString();
        String v3_5 = new StringBuilder();
        v3_5.append("，");
        StringBuilder v5_1 = com.yunke.helper.task.data.n.k;
        if (v5_1 > null) {
            v4_0 = Integer.valueOf(v5_1);
        }
        v3_5.append(v4_0);
        v3_5.append("个号码无效");
        String v3_6 = v3_5.toString();
        com.yunke.helper.a0$i v4_3 = com.yunke.helper.a0.n().p();
        StringBuilder v5_3 = new StringBuilder();
        v5_3.append(v2_4);
        v5_3.append(v3_6);
        v4_3.v(v0_2, v5_3.toString(), v1_7);
        return;
    }

    public static void c()
    {
        com.yunke.helper.task.data.n.b = (com.yunke.helper.task.data.n.b + 1);
        return;
    }

    public static void d(String p1)
    {
        if (!com.yunke.helper.task.data.n.d.contains(p1)) {
            com.yunke.helper.task.data.n.d.add(p1);
            com.yunke.helper.task.data.n.c = (com.yunke.helper.task.data.n.c + 1);
        }
        return;
    }

    public static void e()
    {
        String v1_4;
        com.yunke.helper.task.data.n.a = (com.yunke.helper.task.data.n.a + 1);
        String v0_4 = new StringBuilder();
        v0_4.append("已");
        v0_4.append(com.yunke.helper.task.data.n.i);
        v0_4.append(com.yunke.helper.task.data.n.a);
        v0_4.append("个");
        v0_4.append(com.yunke.helper.task.data.n.g);
        String v0_2 = v0_4.toString();
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.n.h)) {
            v1_4 = "";
        } else {
            String v1_6 = new StringBuilder();
            v1_6.append("本次操作将");
            v1_6.append(com.yunke.helper.task.data.n.i);
            v1_6.append(com.yunke.helper.task.data.n.h);
            v1_6.append(" 个");
            v1_6.append(com.yunke.helper.task.data.n.g);
            v1_4 = v1_6.toString();
        }
        int v2_7;
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.n.h)) {
            v2_7 = 0;
        } else {
            v2_7 = ((com.yunke.helper.task.data.n.a * 100) / Integer.parseInt(com.yunke.helper.task.data.n.h));
        }
        com.yunke.helper.a0.n().p().v(v1_4, v0_2, v2_7);
        return;
    }

    public static String f()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.n.h)) {
            return "";
        } else {
            String v0_5 = new StringBuilder();
            v0_5.append("本次操作将");
            v0_5.append(com.yunke.helper.task.data.n.i);
            v0_5.append(com.yunke.helper.task.data.n.h);
            v0_5.append(" 个");
            v0_5.append(com.yunke.helper.task.data.n.g);
            return v0_5.toString();
        }
    }

    public static String g()
    {
        String v1_0;
        String v0_1 = new StringBuilder();
        v0_1.append("已");
        v0_1.append(com.yunke.helper.task.data.n.i);
        String v1_5 = com.yunke.helper.task.data.n.a;
        if (v1_5 <= null) {
            v1_0 = "--";
        } else {
            v1_0 = Integer.valueOf(v1_5);
        }
        v0_1.append(v1_0);
        v0_1.append("个");
        v0_1.append(com.yunke.helper.task.data.n.g);
        return v0_1.toString();
    }

    public static int h()
    {
        return com.yunke.helper.task.data.n.f;
    }

    public static java.util.List i()
    {
        return com.yunke.helper.task.data.n.e;
    }

    public static int j()
    {
        return com.yunke.helper.task.data.n.a;
    }

    public static int k()
    {
        return com.yunke.helper.task.data.n.b;
    }

    public static int l()
    {
        return com.yunke.helper.task.data.n.c;
    }

    public static String m()
    {
        return com.yunke.helper.task.data.n.i;
    }

    public static String n()
    {
        return com.yunke.helper.task.data.n.h;
    }

    public static String o()
    {
        return com.yunke.helper.task.data.n.g;
    }

    public static boolean p()
    {
        if (com.yunke.helper.task.data.n.a >= Integer.parseInt(com.yunke.helper.task.data.n.h)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void q()
    {
        String v1_0;
        com.yunke.helper.task.data.n.k = (com.yunke.helper.task.data.n.k + 1);
        String v0_4 = new StringBuilder();
        v0_4.append("成功添加");
        String v1_6 = com.yunke.helper.task.data.n.j;
        com.yunke.helper.a0$i v2_0 = "-";
        if (v1_6 <= null) {
            v1_0 = "-";
        } else {
            v1_0 = Integer.valueOf(v1_6);
        }
        v0_4.append(v1_0);
        v0_4.append("个");
        String v0_2 = v0_4.toString();
        String v1_3 = new StringBuilder();
        v1_3.append("，");
        StringBuilder v3_1 = com.yunke.helper.task.data.n.k;
        if (v3_1 > null) {
            v2_0 = Integer.valueOf(v3_1);
        }
        v1_3.append(v2_0);
        v1_3.append("个号码无效");
        String v1_4 = v1_3.toString();
        com.yunke.helper.a0$i v2_3 = com.yunke.helper.a0.n().p();
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append(v0_2);
        v3_3.append(v1_4);
        v2_3.z(v3_3.toString());
        return;
    }

    public static void r()
    {
        String v1_0;
        com.yunke.helper.task.data.n.j = (com.yunke.helper.task.data.n.j + 1);
        String v0_4 = new StringBuilder();
        v0_4.append("成功添加");
        String v1_6 = com.yunke.helper.task.data.n.j;
        com.yunke.helper.a0$i v2_0 = "-";
        if (v1_6 <= null) {
            v1_0 = "-";
        } else {
            v1_0 = Integer.valueOf(v1_6);
        }
        v0_4.append(v1_0);
        v0_4.append("个");
        String v0_2 = v0_4.toString();
        String v1_3 = new StringBuilder();
        v1_3.append("，");
        StringBuilder v3_1 = com.yunke.helper.task.data.n.k;
        if (v3_1 > null) {
            v2_0 = Integer.valueOf(v3_1);
        }
        v1_3.append(v2_0);
        v1_3.append("个号码无效");
        String v1_4 = v1_3.toString();
        com.yunke.helper.a0$i v2_3 = com.yunke.helper.a0.n().p();
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append(v0_2);
        v3_3.append(v1_4);
        v2_3.z(v3_3.toString());
        return;
    }

    public static void s()
    {
        com.yunke.helper.a0.n().p().z("正在执行，请勿操作");
        return;
    }

    public static void t(String p2, String p3, String p4)
    {
        com.yunke.helper.task.data.n.a = 0;
        com.yunke.helper.task.data.n.b = 0;
        com.yunke.helper.task.data.n.c = 0;
        com.yunke.helper.task.data.n.d = new java.util.ArrayList();
        com.yunke.helper.task.data.n.e = new java.util.ArrayList();
        if (android.text.TextUtils.isEmpty(p2)) {
            p2 = "客户";
        }
        com.yunke.helper.task.data.n.g = p2;
        if (android.text.TextUtils.isEmpty(p4)) {
            p4 = "发送";
        }
        com.yunke.helper.task.data.n.i = p4;
        com.yunke.helper.task.data.n.h = p3;
        com.yunke.helper.task.data.n.j = 0;
        com.yunke.helper.task.data.n.k = 0;
        return;
    }

    public static void u(int p0)
    {
        com.yunke.helper.task.data.n.f = p0;
        return;
    }
}
