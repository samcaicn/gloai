package com.yunke.live.business.avsync;
public final class h$b {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final int n;

    public h$b(long p1, long p3, long p5, long p7, long p9, long p11, long p13, long p15, long p17, long p19, long p21, long p23, long p25, int p27)
    {
        this.a = p1;
        this.b = p3;
        this.c = p5;
        this.d = p7;
        this.e = p9;
        this.f = p11;
        this.g = p13;
        this.h = p15;
        this.i = p17;
        this.j = p19;
        this.k = p21;
        this.l = p23;
        this.m = p25;
        this.n = p27;
        return;
    }

    public final long a()
    {
        return this.g;
    }

    public final long b()
    {
        return this.e;
    }

    public final long c()
    {
        return this.f;
    }

    public final long d()
    {
        return this.d;
    }

    public final long e()
    {
        return this.a;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.live.business.avsync.h$b)) {
                if (this.a == ((com.yunke.live.business.avsync.h$b) p8).a) {
                    if (this.b == ((com.yunke.live.business.avsync.h$b) p8).b) {
                        if (this.c == ((com.yunke.live.business.avsync.h$b) p8).c) {
                            if (this.d == ((com.yunke.live.business.avsync.h$b) p8).d) {
                                if (this.e == ((com.yunke.live.business.avsync.h$b) p8).e) {
                                    if (this.f == ((com.yunke.live.business.avsync.h$b) p8).f) {
                                        if (this.g == ((com.yunke.live.business.avsync.h$b) p8).g) {
                                            if (this.h == ((com.yunke.live.business.avsync.h$b) p8).h) {
                                                if (this.i == ((com.yunke.live.business.avsync.h$b) p8).i) {
                                                    if (this.j == ((com.yunke.live.business.avsync.h$b) p8).j) {
                                                        if (this.k == ((com.yunke.live.business.avsync.h$b) p8).k) {
                                                            if (this.l == ((com.yunke.live.business.avsync.h$b) p8).l) {
                                                                if (this.m == ((com.yunke.live.business.avsync.h$b) p8).m) {
                                                                    if (this.n == ((com.yunke.live.business.avsync.h$b) p8).n) {
                                                                        return 1;
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                return 0;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final long f()
    {
        return this.b;
    }

    public final long g()
    {
        return this.c;
    }

    public final long h()
    {
        return this.j;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.n) + com.yunke.live.business.avsync.j.a(this.m, com.yunke.live.business.avsync.j.a(this.l, com.yunke.live.business.avsync.j.a(this.k, com.yunke.live.business.avsync.j.a(this.j, com.yunke.live.business.avsync.j.a(this.i, com.yunke.live.business.avsync.j.a(this.h, com.yunke.live.business.avsync.j.a(this.g, com.yunke.live.business.avsync.j.a(this.f, com.yunke.live.business.avsync.j.a(this.e, com.yunke.live.business.avsync.j.a(this.d, com.yunke.live.business.avsync.j.a(this.c, com.yunke.live.business.avsync.j.a(this.b, (Long.hashCode(this.a) * 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31));
    }

    public final long i()
    {
        return this.h;
    }

    public final long j()
    {
        return this.i;
    }

    public final long k()
    {
        return this.m;
    }

    public final long l()
    {
        return this.k;
    }

    public final long m()
    {
        return this.l;
    }

    public final int n()
    {
        return this.n;
    }

    public String toString()
    {
        long v1 = this.a;
        long v3 = this.b;
        long v5 = this.c;
        long v7 = this.d;
        long v9 = this.e;
        long v11 = this.f;
        long v17 = this.h;
        long v19 = this.i;
        long v21 = this.j;
        long v23 = this.k;
        long v25 = this.l;
        long v13_4 = this.m;
        String v0_1 = this.n;
        long v27 = this.g;
        StringBuilder v15_1 = new StringBuilder();
        int v16 = v0_1;
        v15_1.append("Snapshot(fpsIn=");
        v15_1.append(v1);
        v15_1.append(", fpsOut=");
        v15_1.append(v3);
        v15_1.append(", fpsRepl=");
        v15_1.append(v5);
        v15_1.append(", dupSlot=");
        v15_1.append(v7);
        v15_1.append(", compP50=");
        v15_1.append(v9);
        v15_1.append(", compP95=");
        v15_1.append(v11);
        v15_1.append(", compMax=");
        v15_1.append(v27);
        v15_1.append(", holdP50=");
        v15_1.append(v17);
        v15_1.append(", holdP95=");
        v15_1.append(v19);
        v15_1.append(", holdMax=");
        v15_1.append(v21);
        v15_1.append(", lP50=");
        v15_1.append(v23);
        v15_1.append(", lP95=");
        v15_1.append(v25);
        v15_1.append(", lMax=");
        v15_1.append(v13_4);
        v15_1.append(", sampleCount=");
        v15_1.append(v16);
        v15_1.append(")");
        return v15_1.toString();
    }
}
