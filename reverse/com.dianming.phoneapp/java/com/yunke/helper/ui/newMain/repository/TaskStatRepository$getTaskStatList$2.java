package com.yunke.helper.ui.newMain.repository;
final class TaskStatRepository$getTaskStatList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic int b;
    final synthetic int c;
    final synthetic int d;

    TaskStatRepository$getTaskStatList$2(int p1, int p2, int p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskStatList$2(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskStatList$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        com.yunke.common.net.entity.TaskStatListEntity v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p11);
            com.yunke.common.net.entity.TaskStatListEntity v11_1 = com.yunke.common.net.d.with().b1(new com.yunke.common.net.request.FunctionListBody(this.b, this.c, this.d, 0, 8, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "with()\n                .…um, pageSize = pageSize))");
            this.a = 1;
            p11 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v11_1, this);
            if (p11 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
            }
        }
        com.yunke.common.net.entity.TaskStatListEntity v11_6 = ((com.yunke.common.net.entity.TaskStatListEntity) ((com.yunke.entity.YunkeDataEntity) p11).getData());
        if (v11_6 != null) {
            return v11_6;
        } else {
            return new com.yunke.common.net.entity.TaskStatListEntity(0, 0, 0, 7, 0);
        }
    }
}
