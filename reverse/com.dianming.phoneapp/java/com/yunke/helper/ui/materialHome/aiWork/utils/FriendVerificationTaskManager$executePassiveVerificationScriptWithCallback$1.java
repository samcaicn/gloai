package com.yunke.helper.ui.materialHome.aiWork.utils;
final class FriendVerificationTaskManager$executePassiveVerificationScriptWithCallback$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.common.net.AutoMaticFriendVerificationModel b;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode c;
    final synthetic java.util.ArrayList d;

    FriendVerificationTaskManager$executePassiveVerificationScriptWithCallback$1(com.yunke.common.net.AutoMaticFriendVerificationModel p1, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p2, java.util.ArrayList p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executePassiveVerificationScriptWithCallback$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executePassiveVerificationScriptWithCallback$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            com.yunke.common.net.AutoMaticFriendVerificationModel v2_1 = this.b;
            boolean v3_0 = this.c.j();
            boolean v4_1 = this.c.k();
            java.util.ArrayList v5 = this.d;
            this.a = 1;
            IllegalStateException v11_1 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.j0(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a, v2_1, v3_0, v4_1, v5, 0, this, 16, 0);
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
