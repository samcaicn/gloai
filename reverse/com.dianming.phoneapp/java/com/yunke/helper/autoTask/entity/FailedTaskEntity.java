package com.yunke.helper.autoTask.entity;
public final class FailedTaskEntity {
    public static final com.yunke.helper.autoTask.entity.FailedTaskEntity$Companion k = None;
    public static final int l = 0;
    public static final String m = "onError";
    public static final String n = "onFailure";
    public static final int o = 3;
    public static final long p = 604800000;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private int h;
    private final String i;
    private final long j;

    static FailedTaskEntity()
    {
        com.yunke.helper.autoTask.entity.FailedTaskEntity.k = new com.yunke.helper.autoTask.entity.FailedTaskEntity$Companion(0);
        com.yunke.helper.autoTask.entity.FailedTaskEntity.l = 8;
        return;
    }

    public FailedTaskEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8, int p9, String p10, long p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "failureReason");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "saveTime");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        this.j = p11;
        return;
    }

    public synthetic FailedTaskEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8, int p9, String p10, long p11, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 16) != 0) {
            p6 = 0;
        }
        if ((p13 & 64) != 0) {
            p8 = 0;
        }
        if ((p13 & 128) != 0) {
            p9 = 0;
        }
        if ((p13 & 256) != 0) {
            p10 = com.yunke.helper.autoTask.entity.FailedTaskEntity$Companion.a(com.yunke.helper.autoTask.entity.FailedTaskEntity.k);
        }
        if ((p13 & 512) != 0) {
            p11 = System.currentTimeMillis();
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic boolean A(com.yunke.helper.autoTask.entity.FailedTaskEntity p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 604800000;
        }
        return p0.z(p1);
    }

    public static synthetic boolean b(com.yunke.helper.autoTask.entity.FailedTaskEntity p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 3;
        }
        return p0.a(p1);
    }

    public static synthetic com.yunke.helper.autoTask.entity.FailedTaskEntity n(com.yunke.helper.autoTask.entity.FailedTaskEntity p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8, String p9, long p10, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.h;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.i;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.j;
        }
        return p0.m(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final void B(int p1)
    {
        this.h = p1;
        return;
    }

    public final boolean a(int p2)
    {
        if (this.h >= p2) {
            return 0;
        } else {
            return 1;
        }
    }

    public final String c()
    {
        return this.a;
    }

    public final long d()
    {
        return this.j;
    }

    public final String e()
    {
        return this.b;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.autoTask.entity.FailedTaskEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.autoTask.entity.FailedTaskEntity) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.autoTask.entity.FailedTaskEntity) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.autoTask.entity.FailedTaskEntity) p8).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.autoTask.entity.FailedTaskEntity) p8).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.autoTask.entity.FailedTaskEntity) p8).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.autoTask.entity.FailedTaskEntity) p8).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.autoTask.entity.FailedTaskEntity) p8).g)) {
                                            if (this.h == ((com.yunke.helper.autoTask.entity.FailedTaskEntity) p8).h) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.autoTask.entity.FailedTaskEntity) p8).i)) {
                                                    if (this.j == ((com.yunke.helper.autoTask.entity.FailedTaskEntity) p8).j) {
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
            return 1;
        }
    }

    public final String f()
    {
        return this.c;
    }

    public final String g()
    {
        return this.d;
    }

    public final String h()
    {
        return this.e;
    }

    public int hashCode()
    {
        int v1_4;
        int v0_4 = (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31);
        int v1_3 = this.e;
        int v2 = 0;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v0_10 = ((((v0_4 + v1_4) * 31) + this.f.hashCode()) * 31);
        int v1_7 = this.g;
        if (v1_7 != 0) {
            v2 = v1_7.hashCode();
        }
        return (((((((v0_10 + v2) * 31) + Integer.hashCode(this.h)) * 31) + this.i.hashCode()) * 31) + Long.hashCode(this.j));
    }

    public final String i()
    {
        return this.f;
    }

    public final String j()
    {
        return this.g;
    }

    public final int k()
    {
        return this.h;
    }

    public final String l()
    {
        return this.i;
    }

    public final com.yunke.helper.autoTask.entity.FailedTaskEntity m(String p14, String p15, String p16, String p17, String p18, String p19, String p20, int p21, String p22, long p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "taskData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "failureReason");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "saveTime");
        return new com.yunke.helper.autoTask.entity.FailedTaskEntity(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23);
    }

    public final String o()
    {
        return this.e;
    }

    public final long p()
    {
        return this.j;
    }

    public final String q()
    {
        return this.g;
    }

    public final String r()
    {
        return this.f;
    }

    public final int s()
    {
        return this.h;
    }

    public final String t()
    {
        return this.i;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        String v5 = this.f;
        String v6 = this.g;
        int v7 = this.h;
        String v8 = this.i;
        long v9 = this.j;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("FailedTaskEntity(taskKey=");
        v11_1.append(v0_0);
        v11_1.append(", userId=");
        v11_1.append(v1);
        v11_1.append(", taskType=");
        v11_1.append(v2);
        v11_1.append(", taskData=");
        v11_1.append(v3);
        v11_1.append(", appModelData=");
        v11_1.append(v4);
        v11_1.append(", failureReason=");
        v11_1.append(v5);
        v11_1.append(", failureMessage=");
        v11_1.append(v6);
        v11_1.append(", retryCount=");
        v11_1.append(v7);
        v11_1.append(", saveTime=");
        v11_1.append(v8);
        v11_1.append(", createTimestamp=");
        v11_1.append(v9);
        v11_1.append(")");
        return v11_1.toString();
    }

    public final String u()
    {
        return this.d;
    }

    public final String v()
    {
        return this.a;
    }

    public final String w()
    {
        return this.c;
    }

    public final String x()
    {
        return this.b;
    }

    public final com.yunke.helper.autoTask.entity.FailedTaskEntity y()
    {
        return com.yunke.helper.autoTask.entity.FailedTaskEntity.n(this, 0, 0, 0, 0, 0, 0, 0, (this.h + 1), 0, 0, 895, 0);
    }

    public final boolean z(long p5)
    {
        if ((System.currentTimeMillis() - this.j) <= p5) {
            return 0;
        } else {
            return 1;
        }
    }
}
