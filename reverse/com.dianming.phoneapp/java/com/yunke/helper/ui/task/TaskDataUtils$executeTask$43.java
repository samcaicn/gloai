package com.yunke.helper.ui.task;
final class TaskDataUtils$executeTask$43 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;
    final synthetic com.yunke.repository.db.table.AppInstanceModel c;

    TaskDataUtils$executeTask$43(com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.task.TaskDataUtils$executeTask$43(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.task.TaskDataUtils$executeTask$43) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            com.yunke.common.net.entity.TaskEntity v2_1 = this.b;
            com.yunke.repository.db.table.AppInstanceModel v3 = this.c;
            this.a = 1;
            if (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.J(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.a, v2_1, v3, 0, 0, this, 12, 0) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
            }
        }
        return "";
    }
}
