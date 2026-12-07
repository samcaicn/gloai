package com.yunke.common.thread;
 class c$d implements com.yunke.common.thread.c$c {
    private final android.os.Handler a;
    private Object b;
    private Throwable c;
    private boolean d;
    private boolean e;
    private final java.util.List f;
    private final java.util.List g;

    private c$d()
    {
        this.a = new android.os.Handler(android.os.Looper.getMainLooper());
        this.f = new java.util.ArrayList();
        this.g = new java.util.ArrayList();
        return;
    }

    synthetic c$d(com.yunke.common.thread.h p1)
    {
        return;
    }

    public static synthetic void d(com.yunke.common.thread.c$d p0, com.yunke.common.thread.c$a p1)
    {
        p0.getClass();
        try {
            p1.a(p0.b);
        } catch (Throwable) {
        }
        return;
    }

    public static synthetic void e(com.yunke.common.thread.c$a p0, Object p1)
    {
        try {
            p0.a(p1);
        } catch (Throwable) {
        }
        return;
    }

    public static synthetic void f(com.yunke.common.thread.c$d p0, com.yunke.common.thread.c$b p1)
    {
        p0.getClass();
        try {
            p1.a(p0.c);
        } catch (Throwable) {
        }
        return;
    }

    public static synthetic void g(com.yunke.common.thread.c$b p0, Throwable p1)
    {
        try {
            p0.a(p1);
        } catch (Throwable) {
        }
        return;
    }

    public com.yunke.common.thread.c$c a(com.yunke.common.thread.c$a p1)
    {
        return this.c(p1);
    }

    public com.yunke.common.thread.c$c b(com.yunke.common.thread.c$b p4)
    {
        this.g.add(p4);
        if ((this.d) && (!this.e)) {
            this.a.post(new com.yunke.common.thread.e(p4, this.c));
        }
        return this;
    }

    public com.yunke.common.thread.c$c c(com.yunke.common.thread.c$a p4)
    {
        this.f.add(p4);
        if ((this.d) && (this.e)) {
            this.a.post(new com.yunke.common.thread.f(p4, this.b));
        }
        return this;
    }

    void h(Throwable p4)
    {
        if (!this.d) {
            this.d = 1;
            this.e = 0;
            this.c = p4;
            java.util.Iterator v4_1 = new java.util.ArrayList(this.g).iterator();
            while (v4_1.hasNext()) {
                this.a.post(new com.yunke.common.thread.g(this, ((com.yunke.common.thread.c$b) v4_1.next())));
            }
            return;
        } else {
            return;
        }
    }

    void i(Object p4)
    {
        if (!this.d) {
            this.d = 1;
            this.e = 1;
            this.b = p4;
            java.util.Iterator v4_1 = new java.util.ArrayList(this.f).iterator();
            while (v4_1.hasNext()) {
                this.a.post(new com.yunke.common.thread.d(this, ((com.yunke.common.thread.c$a) v4_1.next())));
            }
            return;
        } else {
            return;
        }
    }
}
