package com.yunke.guitask.service;
final class GuiTaskService$processGuiTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $taskDescription;
    int label;
    final synthetic com.yunke.guitask.service.GuiTaskService this$0;

    public GuiTaskService$processGuiTask$1(com.yunke.guitask.service.GuiTaskService p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$taskDescription = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.guitask.service.GuiTaskService$processGuiTask$1(this.this$0, this.$taskDescription, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.guitask.service.GuiTaskService$processGuiTask$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p6);
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(1000, this) != v0_0) {
                    com.yunke.guitask.window.AIWindowLogUtils v6_2 = this.this$0;
                    Object[] v1_0 = this.$taskDescription;
                    this.label = 2;
                    if (com.yunke.guitask.service.GuiTaskService.k(v6_2, v1_0, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(p6);
                } else {
                    if (v1_1 != 2) {
                        com.yunke.guitask.service.GuiTaskService v5_2 = new IllegalStateException;
                        v5_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v5_2;
                    } else {
                        kotlin.e.b(p6);
                    }
                }
            }
        } catch (com.yunke.guitask.window.AIWindowLogUtils v6_4) {
            Object[] v1_5 = new Object[0];
            timber.log.Timber.a.v(this.this$0.J()).f(v6_4, "处理GUI任务失败", v1_5);
            com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().b("缺少必要参数");
            this.this$0.stopSelf();
        }
        return kotlin.l.a;
    }
}
