package com.yunke.home.data.checker;
public final class FinalChecker extends com.yunke.home.data.checker.BaseChecker {
    public static final com.yunke.home.data.checker.FinalChecker$Companion Companion;
    public final com.yunke.api.live.model.LiveInfo c;

    static FinalChecker()
    {
        com.yunke.home.data.checker.FinalChecker.Companion = new com.yunke.home.data.checker.FinalChecker$Companion(0);
        return;
    }

    public FinalChecker(com.yunke.api.live.model.LiveInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        super(108);
        super.c = p2;
        return;
    }

    public static final synthetic Object h(com.yunke.home.data.checker.FinalChecker p0, boolean p1, kotlin.coroutines.c p2)
    {
        return p0.m(p1, p2);
    }

    public static final synthetic com.yunke.api.live.model.LiveInfo i(com.yunke.home.data.checker.FinalChecker p0)
    {
        return p0.c;
    }

    public static final synthetic boolean j(com.yunke.home.data.checker.FinalChecker p0)
    {
        return p0.n();
    }

    public static final synthetic boolean k(com.yunke.home.data.checker.FinalChecker p0)
    {
        return p0.o();
    }

    public static final synthetic Object l(com.yunke.home.data.checker.FinalChecker p0, j4.a p1, j4.a p2, kotlin.coroutines.c p3)
    {
        return p0.p(p1, p2, p3);
    }

    public Object a(android.content.Context p1, com.yunke.home.data.checker.a p2, kotlin.coroutines.c p3)
    {
        return com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.c(), "重启直播进程(远控需重新连接)");
    }

    public Object f(android.content.Context p3, com.yunke.home.data.checker.a p4, java.util.List p5, kotlin.coroutines.c p6)
    {
        p5.add(kotlinx.coroutines.flow.e.x(new com.yunke.home.data.checker.FinalChecker$processChecker$2(this, 0)));
        kotlin.l v2_3 = this.d();
        if (v2_3 == null) {
            return kotlin.l.a;
        } else {
            kotlin.l v2_1 = v2_3.f(p3, p4, p5, p6);
            if (v2_1 != kotlin.coroutines.intrinsics.a.e()) {
                return kotlin.l.a;
            } else {
                return v2_1;
            }
        }
    }

    public final Object m(boolean p6, kotlin.coroutines.c p7)
    {
        String v0_1 = new com.yunke.home.data.checker.FinalChecker$ensureMainProcessAuth$authorized$1(p6);
        if (!((Boolean) v0_1.invoke()).booleanValue()) {
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("主进程未授权，在主进程发起 LanSoContext.init，needGreen=");
            v3_1.append(p6);
            Object[] v2_0 = new Object[0];
            timber.log.Timber.a.k(v3_1.toString(), v2_0);
            return this.p(v0_1, com.yunke.home.data.checker.FinalChecker$ensureMainProcessAuth$2.INSTANCE, p7);
        } else {
            Object[] v7_2 = new StringBuilder();
            v7_2.append("主进程已授权 needGreen=");
            v7_2.append(p6);
            v7_2.append("，跳过主进程 init");
            Object[] v7_3 = new Object[0];
            timber.log.Timber.a.a(v7_2.toString(), v7_3);
            return d4.a.a(1);
        }
    }

    public final boolean n()
    {
        if ((!this.c.getTaskInfo().isLiveGreen()) && (!this.c.getTaskInfo().isLiveMix())) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean o()
    {
        if ((this.c.getTaskInfo().isLiveAction()) && ((!this.c.getTaskInfo().hasPaster()) && (!this.c.getTaskInfo().isLiveStudio()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final Object p(j4.a p8, j4.a p9, kotlin.coroutines.c p10)
    {
        com.yunke.home.data.checker.FinalChecker$waitForAuth$1 v0_2;
        if (!(p10 instanceof com.yunke.home.data.checker.FinalChecker$waitForAuth$1)) {
            v0_2 = new com.yunke.home.data.checker.FinalChecker$waitForAuth$1(this, p10);
        } else {
            v0_2 = ((com.yunke.home.data.checker.FinalChecker$waitForAuth$1) p10);
            Object v1_2 = ((com.yunke.home.data.checker.FinalChecker$waitForAuth$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.FinalChecker$waitForAuth$1) p10).label = (v1_2 - -2147483648);
            }
        }
        Object v7_5;
        long v8_1;
        Object v7_1 = v0_2.result;
        Object v10_1 = kotlin.coroutines.intrinsics.a.e();
        Object v1_1 = v0_2.label;
        if (v1_1 == null) {
            kotlin.e.b(v7_1);
            if (!((Boolean) p8.invoke()).booleanValue()) {
                p9.invoke();
                v7_5 = p8;
                v8_1 = (System.currentTimeMillis() + 30000);
            } else {
                return d4.a.a(1);
            }
        } else {
            if (v1_1 != 1) {
                Object v7_7 = new IllegalStateException;
                v7_7("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_7;
            } else {
                v8_1 = v0_2.J$0;
                Object v1_4 = ((j4.a) v0_2.L$0);
                kotlin.e.b(v7_1);
                v7_5 = v1_4;
                if (((Boolean) v7_5.invoke()).booleanValue()) {
                    return d4.a.a(1);
                }
            }
        }
        if (System.currentTimeMillis() >= v8_1) {
            return v7_5.invoke();
        } else {
            long v3_5 = kotlin.time.c.t(500, kotlin.time.DurationUnit.MILLISECONDS);
            v0_2.L$0 = v7_5;
            v0_2.J$0 = v8_1;
            v0_2.label = 1;
            if (kotlinx.coroutines.DelayKt.c(v3_5, v0_2) != v10_1) {
            } else {
                return v10_1;
            }
        }
    }
}
