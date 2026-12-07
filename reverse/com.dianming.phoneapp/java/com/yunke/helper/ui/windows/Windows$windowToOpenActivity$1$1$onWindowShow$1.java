package com.yunke.helper.ui.windows;
final class Windows$windowToOpenActivity$1$1$onWindowShow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.hjq.window.n b;
    final synthetic android.content.Context c;
    final synthetic android.content.Intent d;

    Windows$windowToOpenActivity$1$1$onWindowShow$1(com.hjq.window.n p1, android.content.Context p2, android.content.Intent p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.windows.Windows$windowToOpenActivity$1$1$onWindowShow$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.windows.Windows$windowToOpenActivity$1$1$onWindowShow$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.Unit v8_1;
            kotlin.ResultKt.throwOnFailure(p8);
            if (this.b != null) {
                v8_1 = 0;
            } else {
                v8_1 = 1;
            }
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("---script_task--show");
            v1_1.append(v8_1);
            com.yunke.util.j.a("AutoTaskQueueService", v1_1.toString());
            com.yunke.util.j.c("AutoTaskQueueService", "悬浮窗显示，准备启动Activity");
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                com.yunke.util.j.c("AutoTaskQueueService", "悬浮窗延时结束，开始启动Activity");
                com.yunke.helper.autoTask.AiTaskAutoUtil.a.k2(this.c, this.d);
                this.a = 2;
                if (kotlinx.coroutines.DelayKt.delay(500, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.ResultKt.throwOnFailure(p8);
            } else {
                if (v1_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p8);
                }
            }
        }
        kotlin.Unit v8_10 = this.b;
        if (v8_10 != null) {
            v8_10.j();
        }
        com.yunke.util.j.a("AutoTaskQueueService", "---script_task--cancel");
        return kotlin.Unit.INSTANCE;
    }
}
