package com.yunke.guitask.service;
final class GuiTaskService$processFullContent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.guitask.service.GuiTaskService this$0;

    public GuiTaskService$processFullContent$2(com.yunke.guitask.service.GuiTaskService p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.guitask.service.GuiTaskService$processFullContent$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.guitask.service.GuiTaskService$processFullContent$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        long v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p4);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(3000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        com.yunke.guitask.service.GuiTaskService.e(this.this$0).clear();
        com.yunke.guitask.service.GuiTaskService.o(this.this$0, "");
        com.yunke.guitask.service.GuiTaskService.s(this.this$0, "");
        this.this$0.S(0);
        com.yunke.guitask.service.GuiTaskService.l(this.this$0, 0);
        if (com.yunke.guitask.service.GuiTaskService.f(this.this$0)) {
            com.yunke.guitask.window.TaskExecuteWindow.a.a();
        }
        this.this$0.stopSelf();
        return kotlin.l.a;
    }
}
