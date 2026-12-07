package com.yunke.helper.action;
public class LabelSettingMem {
    private static String a;
    private static String b;
    private static boolean c;
    public static java.util.concurrent.LinkedBlockingQueue d;
    private static boolean e;
    private static java.util.List f;
    public static java.util.List g;
    private static java.util.List h;
    private static int i;
    private static java.util.List j;

    static LabelSettingMem()
    {
        com.yunke.helper.action.LabelSettingMem.d = new java.util.concurrent.LinkedBlockingQueue();
        return;
    }

    public LabelSettingMem()
    {
        return;
    }

    public static void A(boolean p0)
    {
        com.yunke.helper.action.LabelSettingMem.e = p0;
        return;
    }

    public static void B(boolean p0)
    {
        com.yunke.helper.action.LabelSettingMem.c = p0;
        return;
    }

    public static void a(String p1)
    {
        com.yunke.helper.action.LabelSettingMem.j.add(p1);
        return;
    }

    public static void b(String p1)
    {
        com.yunke.helper.action.LabelSettingMem.h.add(p1);
        return;
    }

    public static void c(String p1)
    {
        com.yunke.helper.action.LabelSettingMem.g.add(p1);
        return;
    }

    public static void d()
    {
        java.util.List v0_0 = com.yunke.helper.action.LabelSettingMem.g;
        if (v0_0 != null) {
            v0_0.clear();
        }
        java.util.List v0_1 = com.yunke.helper.action.LabelSettingMem.h;
        if (v0_1 != null) {
            v0_1.clear();
        }
        return;
    }

    public static void e()
    {
        com.yunke.helper.action.LabelSettingMem.g.clear();
        com.yunke.helper.action.LabelSettingMem.f.clear();
        com.yunke.helper.action.LabelSettingMem.f.addAll(com.yunke.helper.action.LabelSettingMem.h);
        com.yunke.helper.action.LabelSettingMem.h.clear();
        return;
    }

    public static boolean f(String p6)
    {
        java.util.Iterator v0_1 = com.yunke.helper.action.LabelSettingMem.f.iterator();
        while (v0_1.hasNext()) {
            boolean v1_0 = ((String) v0_1.next());
            if (com.yunke.helper.action.LabelSettingMem.i != 2) {
                if (v1_0.equals(p6)) {
                    com.yunke.util.j.a("标签选择", "111");
                    return 1;
                }
            } else {
                if (p6.contains(v1_0)) {
                    com.yunke.util.j.a("标签选择", "222");
                    return 1;
                }
            }
        }
        return 0;
    }

    public static String g(boolean p0)
    {
        if (p0 == null) {
            return ((String) com.yunke.helper.action.LabelSettingMem.d.poll());
        } else {
            return ((String) com.yunke.helper.action.LabelSettingMem.d.peek());
        }
    }

    public static boolean h()
    {
        return com.yunke.helper.action.LabelSettingMem.f.isEmpty();
    }

    public static java.util.List i()
    {
        return com.yunke.helper.action.LabelSettingMem.g;
    }

    public static int j()
    {
        return com.yunke.helper.action.LabelSettingMem.g.size();
    }

    public static String k()
    {
        return com.yunke.helper.action.LabelSettingMem.a;
    }

    public static String l()
    {
        return com.yunke.helper.action.LabelSettingMem.b;
    }

    public static int m()
    {
        return com.yunke.helper.action.LabelSettingMem.i;
    }

    public static boolean n(String p1)
    {
        return com.yunke.helper.action.LabelSettingMem.j.contains(p1);
    }

    public static boolean o(String p1)
    {
        return com.yunke.helper.action.LabelSettingMem.h.contains(p1);
    }

    public static boolean p(String p1)
    {
        return com.yunke.helper.action.LabelSettingMem.g.contains(p1);
    }

    public static boolean q()
    {
        return com.yunke.helper.action.LabelSettingMem.e;
    }

    public static boolean r()
    {
        return com.yunke.helper.action.LabelSettingMem.c;
    }

    public static void s(String p1)
    {
        com.yunke.helper.action.LabelSettingMem.f.remove(p1);
        return;
    }

    public static void t()
    {
        com.yunke.helper.action.LabelSettingMem.e = 0;
        com.yunke.helper.action.LabelSettingMem.b = "0";
        com.yunke.helper.action.LabelSettingMem.c = 0;
        return;
    }

    public static void u(String p1)
    {
        com.yunke.helper.action.LabelSettingMem.g = new java.util.ArrayList();
        com.yunke.helper.action.LabelSettingMem.h = new java.util.ArrayList();
        com.yunke.helper.action.LabelSettingMem.f = new java.util.ArrayList();
        com.yunke.helper.action.LabelSettingMem.f.addAll(java.util.Arrays.asList(p1.split(",")));
        return;
    }

    public static void v(String p1, String p2)
    {
        com.yunke.helper.action.LabelSettingMem.e = 1;
        com.yunke.helper.action.LabelSettingMem.a = p1;
        com.yunke.helper.action.LabelSettingMem.b = p2;
        com.yunke.helper.action.LabelSettingMem.d.clear();
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.action.LabelSettingMem.a)) {
            com.yunke.helper.action.LabelSettingMem.d.addAll(java.util.Arrays.asList(com.yunke.helper.action.LabelSettingMem.a.split(",")));
        }
        return;
    }

    public static void w(String p0, String p1, int p2)
    {
        com.yunke.helper.action.LabelSettingMem.v(p0, p1);
        com.yunke.helper.action.LabelSettingMem.i = p2;
        if (p2 == 2) {
            com.yunke.helper.action.LabelSettingMem.j = new java.util.ArrayList();
        }
        return;
    }

    public static void x(String p1, java.util.List p2)
    {
        com.yunke.helper.action.LabelSettingMem.g = new java.util.ArrayList();
        com.yunke.helper.action.LabelSettingMem.h = new java.util.ArrayList();
        com.yunke.helper.action.LabelSettingMem.f = new java.util.ArrayList();
        com.yunke.helper.action.LabelSettingMem.f.addAll(java.util.Arrays.asList(p1.split(",")));
        if ((p2 != null) && (p2.size() > 0)) {
            com.yunke.helper.action.LabelSettingMem.g.addAll(p2);
        }
        return;
    }

    public static void y(String p0, java.util.List p1, int p2)
    {
        com.yunke.helper.action.LabelSettingMem.x(p0, p1);
        com.yunke.helper.action.LabelSettingMem.i = p2;
        return;
    }

    public static void z(String p0)
    {
        com.yunke.helper.action.LabelSettingMem.b = p0;
        return;
    }
}
