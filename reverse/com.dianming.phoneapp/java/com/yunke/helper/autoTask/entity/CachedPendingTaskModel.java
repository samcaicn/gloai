package com.yunke.helper.autoTask.entity;
public final class CachedPendingTaskModel {
    public static final com.yunke.helper.autoTask.entity.CachedPendingTaskModel$Companion h = None;
    public static final int i = 0;
    public static final String j = "onError";
    public static final String k = "onFailure";
    public static final long l = 604800000;
    private final com.yunke.repository.db.table.PendingTasksModel a;
    private final long b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;

    static CachedPendingTaskModel()
    {
        com.yunke.helper.autoTask.entity.CachedPendingTaskModel.h = new com.yunke.helper.autoTask.entity.CachedPendingTaskModel$Companion(0);
        com.yunke.helper.autoTask.entity.CachedPendingTaskModel.i = 8;
        return;
    }

    public CachedPendingTaskModel(com.yunke.repository.db.table.PendingTasksModel p2, long p3, String p5, String p6, String p7, String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "baseModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "saveDate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "saveMonthDay");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "failureReason");
        this.a = p2;
        this.b = p3;
        this.c = p5;
        this.d = p6;
        this.e = p7;
        this.f = p8;
        this.g = p9;
        return;
    }

    public synthetic CachedPendingTaskModel(com.yunke.repository.db.table.PendingTasksModel p10, long p11, String p13, String p14, String p15, String p16, String p17, int p18, kotlin.jvm.internal.DefaultConstructorMarker p19)
    {
        if ((p18 & 2) != 0) {
            p11 = System.currentTimeMillis();
        }
        if ((p18 & 4) != 0) {
            p13 = com.yunke.helper.autoTask.entity.CachedPendingTaskModel.h.c();
        }
        String v5;
        if ((p18 & 8) == 0) {
            v5 = p14;
        } else {
            v5 = com.yunke.helper.autoTask.entity.CachedPendingTaskModel.h.d();
        }
        String v7;
        if ((p18 & 32) == 0) {
            v7 = p16;
        } else {
            v7 = 0;
        }
        String v8;
        if ((p18 & 64) == 0) {
            v8 = p17;
        } else {
            v8 = 0;
        }
        this(p10, p11, p13, v5, p15, v7, v8);
        return;
    }

    public static synthetic com.yunke.helper.autoTask.entity.CachedPendingTaskModel i(com.yunke.helper.autoTask.entity.CachedPendingTaskModel p0, com.yunke.repository.db.table.PendingTasksModel p1, long p2, String p4, String p5, String p6, String p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p9 & 4) != 0) {
            p4 = p0.c;
        }
        if ((p9 & 8) != 0) {
            p5 = p0.d;
        }
        if ((p9 & 16) != 0) {
            p6 = p0.e;
        }
        if ((p9 & 32) != 0) {
            p7 = p0.f;
        }
        if ((p9 & 64) != 0) {
            p8 = p0.g;
        }
        return p0.h(p1, p2, p4, p5, p6, p7, p8);
    }

    public static synthetic boolean u(com.yunke.helper.autoTask.entity.CachedPendingTaskModel p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 604800000;
        }
        return p0.t(p1);
    }

    public final com.yunke.repository.db.table.PendingTasksModel a()
    {
        return this.a;
    }

    public final long b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final String e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.autoTask.entity.CachedPendingTaskModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.autoTask.entity.CachedPendingTaskModel) p8).a)) {
                    if (this.b == ((com.yunke.helper.autoTask.entity.CachedPendingTaskModel) p8).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.autoTask.entity.CachedPendingTaskModel) p8).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.autoTask.entity.CachedPendingTaskModel) p8).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.autoTask.entity.CachedPendingTaskModel) p8).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.autoTask.entity.CachedPendingTaskModel) p8).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.autoTask.entity.CachedPendingTaskModel) p8).g)) {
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
            return 1;
        }
    }

    public final String f()
    {
        return this.f;
    }

    public final String g()
    {
        return this.g;
    }

    public final com.yunke.helper.autoTask.entity.CachedPendingTaskModel h(com.yunke.repository.db.table.PendingTasksModel p11, long p12, String p14, String p15, String p16, String p17, String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "baseModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "saveDate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "saveMonthDay");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "failureReason");
        return new com.yunke.helper.autoTask.entity.CachedPendingTaskModel(p11, p12, p14, p15, p16, p17, p18);
    }

    public int hashCode()
    {
        String v1_6;
        int v0_7 = (((((((((this.a.hashCode() * 31) + Long.hashCode(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31);
        String v1_5 = this.f;
        int v2 = 0;
        if (v1_5 != null) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v0_10 = ((v0_7 + v1_6) * 31);
        String v1_7 = this.g;
        if (v1_7 != null) {
            v2 = v1_7.hashCode();
        }
        return (v0_10 + v2);
    }

    public final String j()
    {
        return this.g;
    }

    public final com.yunke.repository.db.table.PendingTasksModel k()
    {
        return this.a;
    }

    public final String l()
    {
        return this.f;
    }

    public final String m()
    {
        return this.e;
    }

    public final String n()
    {
        return this.c;
    }

    public final String o()
    {
        return this.d;
    }

    public final long p()
    {
        return this.b;
    }

    public final String q()
    {
        return this.a.getTaskKey();
    }

    public final String r()
    {
        return this.a.getTaskType();
    }

    public final String s()
    {
        return this.a.getUserId();
    }

    public final boolean t(long p5)
    {
        if ((System.currentTimeMillis() - this.b) <= p5) {
            return 0;
        } else {
            return 1;
        }
    }

    public String toString()
    {
        String v0_0 = this.a;
        long v1 = this.b;
        String v3 = this.c;
        String v4 = this.d;
        String v5 = this.e;
        String v6 = this.f;
        String v7 = this.g;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("CachedPendingTaskModel(baseModel=");
        v8_1.append(v0_0);
        v8_1.append(", saveTime=");
        v8_1.append(v1);
        v8_1.append(", saveDate=");
        v8_1.append(v3);
        v8_1.append(", saveMonthDay=");
        v8_1.append(v4);
        v8_1.append(", failureReason=");
        v8_1.append(v5);
        v8_1.append(", failureMessage=");
        v8_1.append(v6);
        v8_1.append(", appModelJson=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }

    public final boolean v()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.c, com.yunke.helper.autoTask.entity.CachedPendingTaskModel.h.c());
    }

    public final com.yunke.repository.db.table.PendingTasksModel w()
    {
        return com.yunke.repository.db.table.PendingTasksModel.copy$default(this.a, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
    }
}
