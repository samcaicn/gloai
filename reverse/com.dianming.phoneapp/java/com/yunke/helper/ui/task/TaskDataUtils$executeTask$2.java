package com.yunke.helper.ui.task;
final class TaskDataUtils$executeTask$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;
    final synthetic com.yunke.common.net.entity.TaskMassFriendsEntity c;
    final synthetic com.yunke.repository.db.table.AppInstanceModel d;

    TaskDataUtils$executeTask$2(com.yunke.common.net.entity.TaskEntity p1, com.yunke.common.net.entity.TaskMassFriendsEntity p2, com.yunke.repository.db.table.AppInstanceModel p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.task.TaskDataUtils$executeTask$2(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.task.TaskDataUtils$executeTask$2) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.entity.TaskEntity v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            com.yunke.common.net.entity.TaskEntity v1_1 = this.b;
            com.yunke.common.net.entity.TaskMassFriendsEntity v3 = this.c;
            com.yunke.repository.db.table.AppInstanceModel v4 = this.d;
            this.a = 1;
            IllegalStateException v6_1 = com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript.a.c(v1_1, v3, v4, this);
            if (v6_1 != v0_0) {
                return v6_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
                return p6;
            }
        }
    }
}
