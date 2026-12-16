package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

/* compiled from: ToolbarManagerProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class al {
    private static volatile ak a;
    private static volatile ak b;
    private static volatile ak c;
    private static volatile c d;
    private static volatile ak e;

    private al() {
    }

    public static ak a() {
        if (a == null) {
            synchronized (al.class) {
                if (a == null) {
                    a = new ak(true);
                }
            }
        }
        return a;
    }

    public static ak b() {
        if (b == null) {
            synchronized (al.class) {
                if (b == null) {
                    b = new ak(false);
                }
            }
        }
        return b;
    }

    public static n c() {
        if (c == null) {
            synchronized (al.class) {
                if (c == null) {
                    c = new ak(false);
                }
            }
        }
        return c;
    }

    public static n d() {
        if (e == null) {
            synchronized (al.class) {
                if (e == null) {
                    e = new ak(true);
                }
            }
        }
        return e;
    }

    public static n e() {
        if (d == null) {
            synchronized (al.class) {
                if (d == null) {
                    d = new c(a(), b());
                }
            }
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void f() {
        synchronized (al.class) {
            if (a != null) {
                a.a(true);
            }
            if (b != null) {
                b.a(true);
            }
            if (c != null) {
                c.a(true);
            }
            if (e != null) {
                e.a(true);
            }
            a = new ak(true);
            b = new ak(false);
            c = new ak(false);
            d = new c(a, b);
            e = new ak(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void g() {
        synchronized (al.class) {
            if (b != null) {
                b.a(true);
            }
            if (a != null) {
                a.a(true);
            }
            if (c != null) {
                c.a(true);
            }
            if (e != null) {
                e.a(true);
            }
            d = null;
            b = null;
            a = null;
            c = null;
            e = null;
        }
    }
}
