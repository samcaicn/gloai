package com.yunke.common.net;
public class d {
    private static String A = "https://wxz.weitanzhen.com/website/membership?token=";
    private static String B = "https://crm.yunkecn.com/sub-yunxiaozhi/";
    private static String C = "https://crm.yunkecn.com/sub-yunxiaozhi/pay/pack?";
    private static String D = "https://middleware.yunke.ai";
    private static com.yunke.common.net.e a = None;
    private static com.yunke.common.net.g b = None;
    private static com.yunke.common.net.i c = None;
    private static com.yunke.common.net.l d = None;
    private static com.yunke.common.net.q e = None;
    private static com.yunke.common.net.j f = None;
    private static com.yunke.common.net.n g = None;
    private static com.yunke.common.net.k h = None;
    private static com.yunke.common.net.r i = None;
    private static com.yunke.common.net.p j = None;
    private static com.yunke.common.net.o k = None;
    private static com.yunke.common.net.m l = None;
    private static String m = "https://ykphone.yunkecn.com";
    private static String n = "https://ykphone.yunkecn.com/usercenter/";
    private static String o = "https://wxz.yunkecn.com/api/";
    private static String p = "https://crm.yunkecn.com";
    private static String q = "https://crm.yunkecn.com";
    private static String r = "https://letssell.yunkecn.com/";
    private static String s = "https://ykphone.yunkecn.com";
    private static String t = "https://cms.yunkecn.com";
    private static String u = "http://wxz.et-b.cn/share/agreement.html";
    private static String v = "http://wxz.et-b.cn/share/Privacy.html";
    private static String w = "https://crm.yunkecn.com/wxz/";
    private static String x = "https://crm.yunkecn.com/";
    private static String y = "https://api.yunkecn.com/";
    private static String z = "https://work.weixin.qq.com/kfid/kfce99f21fae939f7bf";

    static d()
    {
        return;
    }

    private d()
    {
        return;
    }

    public static com.yunke.common.net.p A()
    {
        if (com.yunke.common.net.d.j == null) {
            com.yunke.common.net.d.j = ((com.yunke.common.net.p) new com.yunke.common.net.HttpConfigBaseUrl().d(com.yunke.common.net.p, com.yunke.common.net.d.x));
        }
        return com.yunke.common.net.d.j;
    }

    public static com.yunke.common.net.e B()
    {
        if (com.yunke.common.net.d.c == null) {
            com.yunke.common.net.d.a = ((com.yunke.common.net.e) new com.yunke.common.net.HttpConfigBaseUrl().d(com.yunke.common.net.e, com.yunke.common.net.d.m));
        }
        return com.yunke.common.net.d.a;
    }

    public static com.yunke.common.net.i C()
    {
        if (com.yunke.common.net.d.c == null) {
            com.yunke.common.net.d.c = ((com.yunke.common.net.i) new com.yunke.common.net.HttpConfigBaseUrl().d(com.yunke.common.net.i, com.yunke.common.net.d.n));
        }
        return com.yunke.common.net.d.c;
    }

    public static com.yunke.common.net.j D()
    {
        if (com.yunke.common.net.d.f == null) {
            com.yunke.common.net.d.f = ((com.yunke.common.net.j) new com.yunke.common.net.HttpConfigBaseUrl().d(com.yunke.common.net.j, com.yunke.common.net.d.q));
        }
        return com.yunke.common.net.d.f;
    }

    public static com.yunke.common.net.k E()
    {
        if (com.yunke.common.net.d.h == null) {
            com.yunke.common.net.d.h = ((com.yunke.common.net.k) new com.yunke.common.net.HttpConfigBaseUrl().d(com.yunke.common.net.k, com.yunke.common.net.d.s));
        }
        return com.yunke.common.net.d.h;
    }

    public static com.yunke.common.net.l F()
    {
        if (com.yunke.common.net.d.d == null) {
            com.yunke.common.net.d.d = ((com.yunke.common.net.l) new com.yunke.common.net.HttpConfigBaseUrl().d(com.yunke.common.net.l, com.yunke.common.net.d.p));
        }
        return com.yunke.common.net.d.d;
    }

    public static com.yunke.common.net.n G()
    {
        if (com.yunke.common.net.d.g == null) {
            com.yunke.common.net.d.g = ((com.yunke.common.net.n) new com.yunke.common.net.HttpConfigBaseUrl().d(com.yunke.common.net.n, com.yunke.common.net.d.r));
        }
        return com.yunke.common.net.d.g;
    }

    public static com.yunke.common.net.q H()
    {
        if (com.yunke.common.net.d.e == null) {
            com.yunke.common.net.d.e = ((com.yunke.common.net.q) new com.yunke.common.net.HttpConfigBaseUrl().d(com.yunke.common.net.q, com.yunke.common.net.d.t));
        }
        return com.yunke.common.net.d.e;
    }

    public static String a()
    {
        return com.yunke.common.net.d.C;
    }

    public static String b()
    {
        return "https://wxz.weitanzhen.com/website/privacypolicy";
    }

    public static String c()
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.u()) {
            return "https://wxz.weitanzhen.com/";
        } else {
            String v0_4 = com.yunke.common.net.d.g();
            if (!v0_4.endsWith("/")) {
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append(v0_4);
                v2_2.append("/");
                return v2_2.toString();
            } else {
                return v0_4;
            }
        }
    }

    public static String d()
    {
        return com.yunke.common.net.d.p;
    }

    public static String e()
    {
        return com.yunke.common.net.d.v;
    }

    public static String f()
    {
        return com.yunke.common.net.d.u;
    }

    public static String g()
    {
        return com.yunke.common.net.d.t;
    }

    public static String h()
    {
        return com.yunke.common.net.d.o;
    }

    public static String i()
    {
        return com.yunke.common.net.d.w;
    }

    public static String j()
    {
        if (!com.yunke.common.utils.b0.b("server_is_yk_slave", 0)) {
            return "https://crm.yunkecn.com";
        } else {
            return com.yunke.common.net.d.p;
        }
    }

    public static String k()
    {
        if (!com.yunke.common.utils.b0.b("server_is_yk_slave", 0)) {
            return "https://wxz.yunkecn.com/api/";
        } else {
            return com.yunke.common.net.d.o;
        }
    }

    public static String l()
    {
        return com.yunke.common.net.d.A;
    }

    public static String m()
    {
        return com.yunke.common.net.d.z;
    }

    public static String n()
    {
        return com.yunke.common.net.d.B;
    }

    public static void o(String p2, String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.common.net.d.n = p3;
            com.yunke.common.net.d.c = 0;
        }
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.yunke.common.net.d.o = p2;
            com.yunke.common.net.d.b = 0;
        }
        return;
    }

    public static void p(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            com.yunke.common.net.d.s = p1;
            com.yunke.common.net.d.h = 0;
        }
        return;
    }

    public static void q(String p0, String p1, String p2)
    {
        com.yunke.common.net.d.u = p0;
        com.yunke.common.net.d.v = p1;
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.yunke.common.net.d.z = p2;
        }
        return;
    }

    public static void r()
    {
        com.yunke.common.net.d.m = "https://ykphone.yunkecn.com";
        com.yunke.common.net.d.n = "https://ykphone.yunkecn.com/usercenter/";
        com.yunke.common.net.d.o = "https://wxz.yunkecn.com/api/";
        com.yunke.common.net.d.p = "https://crm.yunkecn.com";
        com.yunke.common.net.d.t = "https://cms.yunkecn.com";
        com.yunke.common.net.d.r = "https://letssell.yunkecn.com/";
        com.yunke.common.net.d.w = "https://crm.yunkecn.com/wxz/";
        com.yunke.common.net.d.s = "https://ykphone.yunkecn.com";
        com.yunke.common.net.d.q = "https://crm.yunkecn.com";
        com.yunke.common.net.d.y = "https://api.yunkecn.com/";
        com.yunke.common.net.d.a = 0;
        com.yunke.common.net.d.b = 0;
        com.yunke.common.net.d.c = 0;
        com.yunke.common.net.d.d = 0;
        com.yunke.common.net.d.g = 0;
        com.yunke.common.net.d.h = 0;
        com.yunke.common.net.d.i = 0;
        com.yunke.common.net.d.j = 0;
        com.yunke.common.net.d.k = 0;
        com.yunke.common.net.d.f = 0;
        com.yunke.common.net.d.l = 0;
        return;
    }

    public static void s(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.common.net.d.n = p3;
            com.yunke.common.net.d.c = 0;
            if (p3.endsWith("usercenter/")) {
                p3 = p3.substring(0, (p3.length() - 11));
            }
            com.yunke.common.net.d.q = p3;
            com.yunke.common.net.d.f = 0;
        }
        return;
    }

    public static void t(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            com.yunke.common.net.d.w = p1;
            com.yunke.common.net.d.i = 0;
        }
        return;
    }

    public static void u(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            com.yunke.common.net.d.y = p1;
            com.yunke.common.net.d.l = 0;
        }
        return;
    }

    public static void v(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.yunke.common.net.d.x = p2.replaceAll("wxz/$", "").replaceAll("wxz$", "");
            com.yunke.common.net.d.j = 0;
        }
        return;
    }

    public static void w(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            com.yunke.common.net.d.t = p1;
            com.yunke.common.net.d.e = 0;
        }
        return;
    }

    public static com.yunke.common.net.r witchNewWxz()
    {
        if (com.yunke.common.net.d.i == null) {
            com.yunke.common.net.d.i = ((com.yunke.common.net.r) new com.yunke.common.net.HttpConfigBaseUrl().d(com.yunke.common.net.r, com.yunke.common.net.d.w));
        }
        return com.yunke.common.net.d.i;
    }

    public static com.yunke.common.net.g with()
    {
        if (com.yunke.common.net.d.b == null) {
            com.yunke.common.net.d.b = ((com.yunke.common.net.g) new com.yunke.common.net.HttpConfigBaseUrl().d(com.yunke.common.net.g, com.yunke.common.net.d.o));
        }
        return com.yunke.common.net.d.b;
    }

    public static void x(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            com.yunke.util.j.a("LogIntercepto", p1);
            com.yunke.common.net.d.o = p1;
            com.yunke.common.net.d.b = 0;
        }
        return;
    }

    public static com.yunke.common.net.m y()
    {
        if (com.yunke.common.net.d.l == null) {
            com.yunke.common.net.d.l = ((com.yunke.common.net.m) new com.yunke.common.net.HttpConfigBaseUrl().d(com.yunke.common.net.m, com.yunke.common.net.d.y));
        }
        return com.yunke.common.net.d.l;
    }

    public static com.yunke.common.net.o z()
    {
        if (com.yunke.common.net.d.k == null) {
            com.yunke.common.net.d.k = ((com.yunke.common.net.o) new com.yunke.common.net.HttpConfigBaseUrl().d(com.yunke.common.net.o, com.yunke.common.net.d.D));
        }
        return com.yunke.common.net.d.k;
    }
}
