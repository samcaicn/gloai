package com.yunke.helper.ui.task;
final class TaskDataUtils$startAddGreetings$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.common.net.AutoMaticFriendVerificationModel b;
    final synthetic boolean c;
    final synthetic java.util.ArrayList d;
    final synthetic boolean e;

    TaskDataUtils$startAddGreetings$1(com.yunke.common.net.AutoMaticFriendVerificationModel p1, boolean p2, java.util.ArrayList p3, boolean p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(1, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p7)
    {
        return new com.yunke.helper.ui.task.TaskDataUtils$startAddGreetings$1(this.b, this.c, this.d, this.e, p7);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.task.TaskDataUtils$startAddGreetings$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            com.yunke.common.net.AutoMaticFriendVerificationModel v2_1 = this.b;
            boolean v3 = this.c;
            java.util.ArrayList v5 = this.d;
            boolean v6 = this.e;
            this.a = 1;
            IllegalStateException v11_1 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.j0(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a, v2_1, v3, 0, v5, v6, this, 4, 0);
            if (v11_1 != v0_0) {
                return v11_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
                return p11;
            }
        }
    }
}
