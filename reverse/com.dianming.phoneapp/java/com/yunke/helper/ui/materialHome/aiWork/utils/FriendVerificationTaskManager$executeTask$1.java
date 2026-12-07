package com.yunke.helper.ui.materialHome.aiWork.utils;
final class FriendVerificationTaskManager$executeTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType b;
    final synthetic com.yunke.common.net.AutoMaticFriendVerificationModel c;
    final synthetic String d;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode e;
    final synthetic java.util.ArrayList f;

    FriendVerificationTaskManager$executeTask$1(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2, String p3, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p4, java.util.ArrayList p5, kotlin.coroutines.Continuation p6)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        return new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeTask$1(this.b, this.c, this.d, this.e, this.f, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeTask$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p8);
            com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager.c(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager.a, this.b, this.c, this.d, this.e, this.f);
            return kotlin.Unit.INSTANCE;
        }
    }
}
