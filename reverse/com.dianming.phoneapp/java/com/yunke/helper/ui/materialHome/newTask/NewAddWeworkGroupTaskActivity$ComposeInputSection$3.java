package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivity$ComposeInputSection$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity b;
    final synthetic androidx.compose.runtime.MutableState c;

    NewAddWeworkGroupTaskActivity$ComposeInputSection$3(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p1, androidx.compose.runtime.MutableState p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$3(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$3) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p9);
            if (com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.T(this.c) > 0) {
                com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity v0_1 = this.b;
                com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.d0(v0_1, 0, com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(v0_1).getEndTime(), com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.b).getStartTime(), com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.b).getEndTime(), new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$3$1(this.b), com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$3$2.a, com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$3$3.a);
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
