package com.yunke.util;
public class g {
    private static int c = 0;
    private static int d = 0;
    private static boolean e = False;
    private static int f;
    private static android.view.Display g;
    private int a;
    private int b;

    static g()
    {
        return;
    }

    public g()
    {
        return;
    }

    public g(int p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public static int a()
    {
        return com.yunke.util.g.f;
    }

    public static int b()
    {
        return com.yunke.util.g.c;
    }

    public static int c()
    {
        return com.yunke.util.g.d;
    }

    public static int d(int p1)
    {
        if (p1 != 2) {
            return com.yunke.util.g.b();
        } else {
            return com.yunke.util.g.c();
        }
    }

    public static int e(int p1)
    {
        if (p1 != 2) {
            return com.yunke.util.g.c();
        } else {
            return com.yunke.util.g.b();
        }
    }

    public static void f(android.app.Activity p2)
    {
        if (!com.yunke.util.g.e) {
            int v0_3 = new android.util.DisplayMetrics();
            p2.getWindowManager().getDefaultDisplay().getRealMetrics(v0_3);
            com.yunke.util.g.c = v0_3.heightPixels;
            com.yunke.util.g.d = v0_3.widthPixels;
            com.yunke.util.g.f = v0_3.densityDpi;
            com.yunke.util.g.g = p2.getWindowManager().getDefaultDisplay();
            com.yunke.util.g.e = 1;
            return;
        } else {
            return;
        }
    }

    public static int h(int p1, int p2)
    {
        if ((p2 != 0) && (com.yunke.util.g.e)) {
            p1 = ((p1 * p2) / com.yunke.util.g.d);
        }
        return p1;
    }

    public static int j(int p1, int p2)
    {
        if ((p2 != 0) && (com.yunke.util.g.e)) {
            p1 = ((p1 * p2) / com.yunke.util.g.c);
        }
        return p1;
    }

    public static int l(int p1, int p2)
    {
        if ((p2 != 0) && (com.yunke.util.g.e)) {
            p1 = ((p1 * com.yunke.util.g.d) / p2);
        }
        return p1;
    }

    public static int n(int p1, int p2)
    {
        if ((p2 != 0) && (com.yunke.util.g.e)) {
            p1 = ((p1 * com.yunke.util.g.c) / p2);
        }
        return p1;
    }

    public int g(int p2)
    {
        return com.yunke.util.g.h(p2, this.a);
    }

    public int i(int p2)
    {
        return com.yunke.util.g.j(p2, this.b);
    }

    public int k(int p2)
    {
        return com.yunke.util.g.l(p2, this.a);
    }

    public int m(int p2)
    {
        return com.yunke.util.g.n(p2, this.b);
    }

    public void o(int p1)
    {
        this.b = p1;
        return;
    }

    public void p(int p1)
    {
        this.a = p1;
        return;
    }

    public void q(int p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }
}
