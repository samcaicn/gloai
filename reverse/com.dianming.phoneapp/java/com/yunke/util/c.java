package com.yunke.util;
public class c {
    private static String a = "";
    private static String b = "";
    private static int c = 0;
    private static boolean d = False;

    static c()
    {
        return;
    }

    private c()
    {
        return;
    }

    private static String a(String p2)
    {
        StringBuffer v0_1 = new StringBuffer();
        v0_1.append(com.yunke.util.c.b);
        v0_1.append("(");
        v0_1.append(com.yunke.util.c.a);
        v0_1.append(":");
        v0_1.append(com.yunke.util.c.c);
        v0_1.append(")");
        v0_1.append(p2);
        return v0_1.toString();
    }

    public static void b(String p1)
    {
        if (com.yunke.util.c.f()) {
            com.yunke.util.c.d(new Throwable().getStackTrace());
            com.yunke.util.c.a(p1);
            return;
        } else {
            return;
        }
    }

    public static void c(String p1)
    {
        if (com.yunke.util.c.f()) {
            com.yunke.util.c.d(new Throwable().getStackTrace());
            com.yunke.util.c.a(p1);
            return;
        } else {
            return;
        }
    }

    private static void d(StackTraceElement[] p2)
    {
        com.yunke.util.c.a = p2[1].getFileName();
        com.yunke.util.c.b = p2[1].getMethodName();
        com.yunke.util.c.c = p2[1].getLineNumber();
        return;
    }

    public static void e(String p1)
    {
        if (com.yunke.util.c.f()) {
            com.yunke.util.c.d(new Throwable().getStackTrace());
            com.yunke.util.c.a(p1);
            return;
        } else {
            return;
        }
    }

    private static boolean f()
    {
        return com.yunke.util.c.d;
    }

    public static void g(boolean p0)
    {
        com.yunke.util.c.d = p0;
        return;
    }

    public static void h(String p1)
    {
        if (com.yunke.util.c.f()) {
            com.yunke.util.c.d(new Throwable().getStackTrace());
            com.yunke.util.c.a(p1);
            return;
        } else {
            return;
        }
    }

    public static void i(String p1)
    {
        if (com.yunke.util.c.f()) {
            com.yunke.util.c.d(new Throwable().getStackTrace());
            com.yunke.util.c.a(p1);
            return;
        } else {
            return;
        }
    }

    public static void j(String p1)
    {
        if (com.yunke.util.c.f()) {
            com.yunke.util.c.d(new Throwable().getStackTrace());
            com.yunke.util.c.a(p1);
            return;
        } else {
            return;
        }
    }
}
