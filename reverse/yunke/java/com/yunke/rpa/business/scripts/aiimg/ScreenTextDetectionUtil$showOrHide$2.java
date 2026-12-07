package com.yunke.rpa.business.scripts.aiimg;
final class ScreenTextDetectionUtil$showOrHide$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $show;
    int label;

    public ScreenTextDetectionUtil$showOrHide$2(boolean p1, kotlin.coroutines.c p2)
    {
        this.$show = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$showOrHide$2(this.$show, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$showOrHide$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        e1.g v1_2 = this.label;
        int v2 = 8;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p7);
                Object v7_1;
                Object v7_6 = this.$show;
                e1.g vtmp2 = e1.g.q("task_execute_log");
                if (v7_6 == null) {
                    v7_1 = 8;
                } else {
                    v7_1 = 0;
                }
                vtmp2.V(v7_1);
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(800, this) == v0) {
                    return v0;
                }
            } else {
                if (v1_2 != 1) {
                    boolean v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (Exception) {
            return kotlin.l.a;
        }
        boolean v6_2 = this.$show;
        e1.g vtmp3 = e1.g.q("script_task_cancel");
        if (v6_2) {
            v2 = 0;
        }
        vtmp3.V(v2);
        return kotlin.l.a;
    }
}
