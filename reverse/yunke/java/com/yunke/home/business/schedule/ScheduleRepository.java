package com.yunke.home.business.schedule;
public final class ScheduleRepository {
    public final com.yunke.home.data.HomeLiveRepository a;

    public ScheduleRepository()
    {
        this(0, 1, 0);
        return;
    }

    public ScheduleRepository(com.yunke.home.data.HomeLiveRepository p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "homeLiveRepository");
        this.a = p2;
        return;
    }

    public synthetic ScheduleRepository(com.yunke.home.data.HomeLiveRepository p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = new com.yunke.home.data.HomeLiveRepository();
        }
        this(p1);
        return;
    }

    public final Object a(kotlin.coroutines.c p1)
    {
        return this.a.m(p1);
    }

    public final Object b(kotlin.coroutines.c p1)
    {
        return this.a.p(p1);
    }

    public final Object c(boolean p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.business.schedule.ScheduleRepository$getPreStartTaskInfoList$1 v0_2;
        if (!(p7 instanceof com.yunke.home.business.schedule.ScheduleRepository$getPreStartTaskInfoList$1)) {
            v0_2 = new com.yunke.home.business.schedule.ScheduleRepository$getPreStartTaskInfoList$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.business.schedule.ScheduleRepository$getPreStartTaskInfoList$1) p7);
            Object v1_2 = ((com.yunke.home.business.schedule.ScheduleRepository$getPreStartTaskInfoList$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.business.schedule.ScheduleRepository$getPreStartTaskInfoList$1) p7).label = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v7_1);
            if (p6 == null) {
                IllegalStateException v5_2 = this.a;
                v0_2.L$0 = 0;
                v0_2.label = 2;
                IllegalStateException v5_3 = v5_2.q(v0_2);
                if (v5_3 != v1_1) {
                    return v5_3;
                }
            } else {
                v0_2.L$0 = this;
                v0_2.label = 1;
                if (this.a(v0_2) != v1_1) {
                }
            }
        } else {
            if (v2_0 == 1) {
                this = ((com.yunke.home.business.schedule.ScheduleRepository) v0_2.L$0);
                kotlin.e.b(v7_1);
            } else {
                if (v2_0 != 2) {
                    IllegalStateException v5_4 = new IllegalStateException;
                    v5_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_4;
                } else {
                    kotlin.e.b(v7_1);
                    return v7_1;
                }
            }
        }
        return v1_1;
    }
}
