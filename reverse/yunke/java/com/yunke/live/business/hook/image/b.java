package com.yunke.live.business.hook.image;
public final class b {
    public volatile byte[] a;
    public volatile int b;
    public volatile int c;
    public java.nio.ByteBuffer d;
    public long e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final java.util.concurrent.locks.ReentrantLock j;
    public byte[] k;
    public volatile long l;

    public b()
    {
        this.f = 1920;
        this.g = 1080;
        this.h = 1920;
        this.i = 1080;
        this.j = new java.util.concurrent.locks.ReentrantLock();
        return;
    }

    public final void a()
    {
        java.util.concurrent.locks.ReentrantLock v0 = this.j;
        v0.lock();
        try {
            this.k = 0;
            this.a = 0;
            this.l = 0;
            this.b = 0;
            this.c = 0;
            this.d = 0;
            this.f = 1920;
            this.g = 1080;
            this.h = 1920;
            this.i = 1080;
            v0.unlock();
            return;
        } catch (Throwable v4_1) {
            v0.unlock();
            throw v4_1;
        }
    }

    public final void b()
    {
        java.util.concurrent.locks.ReentrantLock v0 = this.j;
        v0.lock();
        try {
            this.k = 0;
            v0.unlock();
            return;
        } catch (Throwable v2_1) {
            v0.unlock();
            throw v2_1;
        }
    }

    public final byte[] c()
    {
        java.util.concurrent.locks.ReentrantLock v0 = this.j;
        v0.lock();
        int v1_0 = this.k;
        if (v1_0 != 0) {
            this.a = v1_0;
            this.k = 0;
        }
        byte[] v2_1 = this.a;
        v0.unlock();
        return v2_1;
    }

    public final int d()
    {
        return this.c;
    }

    public final long e()
    {
        return this.l;
    }

    public final int f()
    {
        return this.b;
    }

    public final java.nio.ByteBuffer g()
    {
        if ((System.currentTimeMillis() - this.e) <= 10000) {
            return this.d;
        } else {
            this.d = 0;
            return 0;
        }
    }

    public final void h(byte[] p2, int p3, int p4)
    {
        java.util.concurrent.locks.ReentrantLock v0 = this.j;
        v0.lock();
        this.b = p3;
        this.c = p4;
        if (p2 != 0) {
            if (this.a == null) {
                this.a = p2;
            } else {
                if (this.k != null) {
                    com.yunke.live.business.avsync.h.a.h();
                }
                this.k = p2;
            }
            this.l = android.os.SystemClock.elapsedRealtimeNanos();
            v0.unlock();
            return;
        } else {
            v0.unlock();
            return;
        }
    }

    public final void i(android.graphics.Bitmap p4)
    {
        if (p4 != null) {
            if ((p4.getWidth() == this.f) && (p4.getHeight() == this.g)) {
                long v0_1 = java.nio.ByteBuffer.allocate(p4.getByteCount());
                p4.copyPixelsToBuffer(v0_1);
                this.d = v0_1;
            } else {
                this.d = m3.b.a.a(p4, this.f, this.g);
            }
            this.e = System.currentTimeMillis();
            return;
        } else {
            java.nio.ByteBuffer v4_2 = this.d;
            if (v4_2 != null) {
                v4_2.clear();
            }
            this.d = 0;
            return;
        }
    }

    public final void j(int p1, int p2)
    {
        this.f = p1;
        this.g = p2;
        return;
    }
}
