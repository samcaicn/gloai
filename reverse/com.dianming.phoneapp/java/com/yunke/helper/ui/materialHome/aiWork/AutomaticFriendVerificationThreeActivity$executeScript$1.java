package com.yunke.helper.ui.materialHome.aiWork;
final class AutomaticFriendVerificationThreeActivity$executeScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    AutomaticFriendVerificationThreeActivity$executeScript$1(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationThreeActivity$executeScript$1(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationThreeActivity$executeScript$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p9);
            com.yunke.helper.autoTask.AutoTaskScriptUtil.b(com.yunke.helper.autoTask.AutoTaskScriptUtil.a, "", 0, 1, 0, 8, 0);
            return kotlin.Unit.INSTANCE;
        }
    }
}
