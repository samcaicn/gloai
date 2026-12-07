package com.yunke.helper.ui.materialHome.aiWork;
final class AiWeChatGrowUpNewActivity$startTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity b;

    AiWeChatGrowUpNewActivity$startTask$1(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity$startTask$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity$startTask$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity$startTask$1$1(this.b, 0), "AI微信成长", com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity$startTask$1$2.a);
            return kotlin.Unit.INSTANCE;
        }
    }
}
