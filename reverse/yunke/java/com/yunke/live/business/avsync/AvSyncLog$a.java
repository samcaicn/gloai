package com.yunke.live.business.avsync;
public final class AvSyncLog$a {
    public final int a;
    public final com.yunke.live.business.avsync.h$b b;
    public final long c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    public AvSyncLog$a(int p2, com.yunke.live.business.avsync.h$b p3, long p4, int p6, int p7, int p8, int p9, int p10, int p11, int p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "snap");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p6;
        this.e = p7;
        this.f = p8;
        this.g = p9;
        this.h = p10;
        this.i = p11;
        this.j = p12;
        this.k = p13;
        return;
    }

    public final int a()
    {
        return this.d;
    }

    public final int b()
    {
        return this.h;
    }

    public final int c()
    {
        return this.k;
    }

    public final int d()
    {
        return this.j;
    }

    public final int e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.live.business.avsync.AvSyncLog$a)) {
                if (this.a == ((com.yunke.live.business.avsync.AvSyncLog$a) p8).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.live.business.avsync.AvSyncLog$a) p8).b)) {
                        if (this.c == ((com.yunke.live.business.avsync.AvSyncLog$a) p8).c) {
                            if (this.d == ((com.yunke.live.business.avsync.AvSyncLog$a) p8).d) {
                                if (this.e == ((com.yunke.live.business.avsync.AvSyncLog$a) p8).e) {
                                    if (this.f == ((com.yunke.live.business.avsync.AvSyncLog$a) p8).f) {
                                        if (this.g == ((com.yunke.live.business.avsync.AvSyncLog$a) p8).g) {
                                            if (this.h == ((com.yunke.live.business.avsync.AvSyncLog$a) p8).h) {
                                                if (this.i == ((com.yunke.live.business.avsync.AvSyncLog$a) p8).i) {
                                                    if (this.j == ((com.yunke.live.business.avsync.AvSyncLog$a) p8).j) {
                                                        if (this.k == ((com.yunke.live.business.avsync.AvSyncLog$a) p8).k) {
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
            return 1;
        }
    }

    public final int f()
    {
        return this.f;
    }

    public final long g()
    {
        return this.c;
    }

    public final int h()
    {
        return this.i;
    }

    public int hashCode()
    {
        int v1 = 31;
        return (Integer.hashCode(this.k) + com.yunke.live.business.avsync.i.a(this.j, com.yunke.live.business.avsync.i.a(this.i, com.yunke.live.business.avsync.i.a(this.h, com.yunke.live.business.avsync.i.a(this.g, com.yunke.live.business.avsync.i.a(this.f, com.yunke.live.business.avsync.i.a(this.e, com.yunke.live.business.avsync.i.a(this.d, com.yunke.live.business.avsync.j.a(this.c, ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * v1), v1), 31), 31), 31), 31), 31), 31), 31));
    }

    public final int i()
    {
        return this.a;
    }

    public final int j()
    {
        return this.g;
    }

    public final com.yunke.live.business.avsync.h$b k()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.live.business.avsync.h$b v1 = this.b;
        long v2 = this.c;
        int v4 = this.d;
        int v5 = this.e;
        int v6 = this.f;
        int v7 = this.g;
        int v8 = this.h;
        int v9 = this.i;
        int v10 = this.j;
        String v13_1 = this.k;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("StatRow(mode=");
        v11_1.append(v0_0);
        v11_1.append(", snap=");
        v11_1.append(v1);
        v11_1.append(", estVTotalMs=");
        v11_1.append(v2);
        v11_1.append(", aOutMs=");
        v11_1.append(v4);
        v11_1.append(", dCurMs=");
        v11_1.append(v5);
        v11_1.append(", dTargetMs=");
        v11_1.append(v6);
        v11_1.append(", residMs=");
        v11_1.append(v7);
        v11_1.append(", audioOut=");
        v11_1.append(v8);
        v11_1.append(", hookQueueCount=");
        v11_1.append(v9);
        v11_1.append(", cpuPct=");
        v11_1.append(v10);
        v11_1.append(", baselineKMs=");
        v11_1.append(v13_1);
        v11_1.append(")");
        return v11_1.toString();
    }
}
