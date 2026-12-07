package com.yunke.helper.utils;
final class JiKeDataUtils$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest b;
    final synthetic String c;

    JiKeDataUtils$d(com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.utils.JiKeDataUtils$d(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.JiKeDataUtils$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b.o(), "1")) {
                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.utils.JiKeDataUtils$d$b(this.b, this.c, 0), "企业微信搜索加好友");
            } else {
                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.utils.JiKeDataUtils$d$a(this.b, this.c, 0), "微信搜索加好友");
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
