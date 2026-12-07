package com.yunke.helper.util;
public class b {
    private Process a;
    private java.io.BufferedReader b;
    private java.io.BufferedReader c;
    private java.io.DataOutputStream d;
    private final boolean e;
    private boolean f;
    java.util.concurrent.locks.ReadWriteLock g;
    private final StringBuffer h;

    public b()
    {
        this.f = 0;
        this.g = new java.util.concurrent.locks.ReentrantReadWriteLock();
        this.h = new StringBuffer();
        this.e = 1;
        return;
    }

    public b(boolean p2)
    {
        this.f = 0;
        this.g = new java.util.concurrent.locks.ReentrantReadWriteLock();
        this.h = new StringBuffer();
        this.e = p2;
        return;
    }

    static bridge synthetic java.io.BufferedReader a(com.yunke.helper.util.b p0)
    {
        return p0.c;
    }

    static bridge synthetic Process b(com.yunke.helper.util.b p0)
    {
        return p0.a;
    }

    static bridge synthetic StringBuffer c(com.yunke.helper.util.b p0)
    {
        return p0.h;
    }

    static bridge synthetic java.io.BufferedReader d(com.yunke.helper.util.b p0)
    {
        return p0.b;
    }

    static bridge synthetic void e(com.yunke.helper.util.b p0, boolean p1)
    {
        p0.f = p1;
        return;
    }

    public String f()
    {
        java.util.concurrent.locks.Lock v0_1 = this.g.readLock();
        v0_1.lock();
        try {
            new String(this.h);
            Throwable v1_3 = new String(this.h);
            v0_1.unlock();
            return v1_3;
        } catch (Throwable v1_0) {
            v0_1.unlock();
            throw v1_0;
        }
    }

    public boolean g()
    {
        return this.f;
    }

    public com.yunke.helper.util.b h(String p2)
    {
        return this.i(p2, -1);
    }

    public com.yunke.helper.util.b i(String p4, int p5)
    {
        try {
            if ((p4) && (p4.length() != 0)) {
                this.a = Runtime.getRuntime().exec("sh");
                this.f = 1;
                this.b = new java.io.BufferedReader(new java.io.InputStreamReader(this.a.getInputStream()));
                this.c = new java.io.BufferedReader(new java.io.InputStreamReader(this.a.getErrorStream()));
                Thread v0_7 = new java.io.DataOutputStream(this.a.getOutputStream());
                this.d = v0_7;
                v0_7.write(p4.getBytes());
                this.d.writeBytes("\n");
                this.d.flush();
                this.d.writeBytes("exit\n");
                this.d.flush();
                this.d.close();
                if (p5 > null) {
                    new Thread(new com.yunke.helper.util.b$a(this, p5)).start();
                }
                boolean v4_10 = new Thread(new com.yunke.helper.util.b$b(this));
                v4_10.start();
                Thread v5_4 = new Thread(new com.yunke.helper.util.b$c(this));
                v5_4.start();
                Thread v0_16 = new Thread(new com.yunke.helper.util.b$d(this, v4_10, v5_4));
                v0_16.start();
                if (this.e) {
                    v0_16.join();
                    return this;
                }
            }
        } catch (Exception) {
        }
        return this;
    }
}
