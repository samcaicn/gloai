package com.yunke.helper.ui.materialHome.aiWork;
final class AiWeChatGrowUpNewActivity$startTask$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity b;

    AiWeChatGrowUpNewActivity$startTask$1$1(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity$startTask$1$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity$startTask$1$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p9);
            IllegalStateException v9_5 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity.L(this.b);
            this.a = 1;
            IllegalStateException v9_1 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a0(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a, v9_5, 0, 0, this, 4, 0);
            if (v9_1 != v0_0) {
                return v9_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p9);
                return p9;
            }
        }
    }
}
