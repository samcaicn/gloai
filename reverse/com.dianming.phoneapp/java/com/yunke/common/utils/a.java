package com.yunke.common.utils;
public class a {
    public static java.util.ArrayList a = None;
    public static int b = 0;
    public static final int c = 255;

    static a()
    {
        return;
    }

    public a()
    {
        return;
    }

    public static void a(String p3)
    {
        java.util.Iterator v0_0 = com.yunke.common.utils.a.a;
        if ((v0_0 != null) && (!v0_0.isEmpty())) {
            java.util.Iterator v0_4 = new java.util.ArrayList(com.yunke.common.utils.a.a).iterator();
            while (v0_4.hasNext()) {
                android.app.Activity v1_2 = ((android.app.Activity) v0_4.next());
                if (v1_2.getClass().getName().equals(p3)) {
                    v1_2.finish();
                }
            }
        }
        return;
    }

    public static void b()
    {
        int v0_0 = com.yunke.common.utils.a.a;
        if ((v0_0 != 0) && (!v0_0.isEmpty())) {
            int v0_6 = new java.util.ArrayList(com.yunke.common.utils.a.a).iterator();
            while (v0_6.hasNext()) {
                ((android.app.Activity) v0_6.next()).finish();
            }
            com.yunke.common.utils.a.a.clear();
            com.yunke.common.utils.a.a = 0;
        }
        return;
    }

    public static void c(String p3)
    {
        java.util.Iterator v0_0 = com.yunke.common.utils.a.a;
        if ((v0_0 != null) && (!v0_0.isEmpty())) {
            java.util.Iterator v0_4 = new java.util.ArrayList(com.yunke.common.utils.a.a).iterator();
            while (v0_4.hasNext()) {
                android.app.Activity v1_2 = ((android.app.Activity) v0_4.next());
                if (!v1_2.getClass().getName().equals(p3)) {
                    v1_2.finish();
                }
            }
        }
        return;
    }

    public static android.app.Activity d()
    {
        android.app.Activity v0_0 = com.yunke.common.utils.a.a;
        if ((v0_0 == null) || (v0_0.isEmpty())) {
            com.yunke.util.LogUtils.a.c("-----没有新的啊，--去找Util");
            return com.yunke.common.utils.a.f();
        } else {
            android.app.Activity v0_1 = com.yunke.common.utils.a.a;
            return ((android.app.Activity) v0_1.get((v0_1.size() - 1)));
        }
    }

    public static android.app.Activity e()
    {
        int v0_0 = com.yunke.common.utils.a.a;
        if (v0_0 != 0) {
            int v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                android.app.Activity v1_1 = ((android.app.Activity) v0_1.next());
                if ("com.yunke.helper.ui.home.MainActivity".equals(v1_1.getClass().getName())) {
                    return v1_1;
                }
            }
        }
        return 0;
    }

    public static android.app.Activity f()
    {
        int v0_0 = com.blankj.utilcode.util.a.D();
        if (v0_0.size() <= 0) {
            com.yunke.util.LogUtils.a.c("-----Util也没有");
            return 0;
        } else {
            return ((android.app.Activity) v0_0.get((v0_0.size() - 1)));
        }
    }

    public static void g(android.app.Activity p1)
    {
        if (com.yunke.common.utils.a.a == null) {
            com.yunke.common.utils.a.a = new java.util.ArrayList();
        }
        if (!com.yunke.common.utils.a.a.contains(p1)) {
            com.yunke.common.utils.a.a.add(p1);
        }
        return;
    }

    public static void h(android.app.Activity p1)
    {
        java.util.ArrayList v0_0 = com.yunke.common.utils.a.a;
        if ((v0_0 != null) && (v0_0.contains(p1))) {
            com.yunke.common.utils.a.a.remove(p1);
        }
        return;
    }

    public static void i(android.app.Activity p0)
    {
        com.yunke.common.utils.a.b = (com.yunke.common.utils.a.b - 1);
        return;
    }

    public static void j(android.app.Activity p0)
    {
        com.yunke.common.utils.a.b = (com.yunke.common.utils.a.b + 1);
        return;
    }

    public static void k(android.app.Activity p2, androidx.fragment.app.Fragment p3, Class p4, android.os.Bundle p5, int p6, int p7, int p8)
    {
        if (p2 == null) {
            if (p3 != null) {
                androidx.fragment.app.FragmentActivity v2_1 = p3.getActivity();
                if (v2_1 != null) {
                    android.content.Intent v1_1 = new android.content.Intent(v2_1, p4);
                    if (p5 != null) {
                        v1_1.putExtras(p5);
                    }
                    if (-1 != p6) {
                        p3.startActivityForResult(v1_1, p6);
                    } else {
                        p3.startActivity(v1_1);
                    }
                    if ((p7 != 0) || (p8 != 0)) {
                        v2_1.overridePendingTransition(p7, p8);
                    }
                }
            }
        } else {
            android.content.Intent v3_2 = new android.content.Intent(p2, p4);
            if (p5 != null) {
                v3_2.putExtras(p5);
            }
            if (-1 != p6) {
                p2.startActivityForResult(v3_2, p6);
            } else {
                p2.startActivity(v3_2);
            }
            if ((p7 != 0) || (p8 != 0)) {
                p2.overridePendingTransition(p7, p8);
                return;
            }
        }
        return;
    }

    public static void l(android.app.Activity p7, Class p8)
    {
        com.yunke.common.utils.a.k(p7, 0, p8, 0, -1, 0, 0);
        return;
    }
}
