package com.yunke.helper.utils;
final class JiKeDataUtils$d$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest b;
    final synthetic String c;

    JiKeDataUtils$d$a(com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.utils.JiKeDataUtils$d$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.JiKeDataUtils$d$a) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v1_1 = this.b;
            String v3 = this.c;
            this.a = 1;
            IllegalStateException v5_1 = com.yunke.helper.script.jiKe.JiKeWechatScript.a.l(v1_1, v3, this);
            if (v5_1 != v0_0) {
                return v5_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
                return p5;
            }
        }
    }
}
