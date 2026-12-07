package com.yunke.helper.ui.materialHome.aiWork.utils;
final class FriendVerificationTaskManager$executeActiveVerificationScriptWithCallback$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.repository.db.table.NotificationMessageModel b;

    FriendVerificationTaskManager$executeActiveVerificationScriptWithCallback$1(com.yunke.repository.db.table.NotificationMessageModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeActiveVerificationScriptWithCallback$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeActiveVerificationScriptWithCallback$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.table.NotificationMessageModel v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.repository.db.table.NotificationMessageModel v1_1 = this.b;
            this.a = 1;
            IllegalStateException v4_1 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.startTask(v1_1, 0, this);
            if (v4_1 != v0_0) {
                return v4_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
                return p4;
            }
        }
    }
}
