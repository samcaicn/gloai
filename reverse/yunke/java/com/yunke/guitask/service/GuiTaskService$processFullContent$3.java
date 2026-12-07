package com.yunke.guitask.service;
final class GuiTaskService$processFullContent$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $waitTime;
    int label;
    final synthetic com.yunke.guitask.service.GuiTaskService this$0;

    public GuiTaskService$processFullContent$3(long p1, com.yunke.guitask.service.GuiTaskService p3, kotlin.coroutines.c p4)
    {
        this.$waitTime = p1;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.guitask.service.GuiTaskService$processFullContent$3(this.$waitTime, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.guitask.service.GuiTaskService$processFullContent$3) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            long v4 = this.$waitTime;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(v4, this) != v0_0) {
                if (!com.yunke.guitask.service.GuiTaskService.i(this.this$0)) {
                    String v1_2 = new Object[0];
                    timber.log.Timber.a.v(this.this$0.J()).a("自动开始下一轮任务", v1_2);
                    com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().b("开始下一轮");
                    com.yunke.guitask.service.GuiTaskService v7_8 = this.this$0;
                    String v1_4 = com.yunke.guitask.service.GuiTaskService.c(v7_8);
                    this.label = 2;
                    if (com.yunke.guitask.service.GuiTaskService.k(v7_8, v1_4, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    Object[] v0_1 = new Object[0];
                    timber.log.Timber.a.v(this.this$0.J()).a("任务已停止，不再进行下一轮", v0_1);
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p7);
            } else {
                if (v1_1 != 2) {
                    kotlin.l v6_6 = new IllegalStateException;
                    v6_6("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_6;
                } else {
                    kotlin.e.b(p7);
                }
            }
        }
        return kotlin.l.a;
    }
}
