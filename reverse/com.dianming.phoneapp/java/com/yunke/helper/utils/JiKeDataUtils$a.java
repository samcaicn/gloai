package com.yunke.helper.utils;
final class JiKeDataUtils$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    JiKeDataUtils$a(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.utils.JiKeDataUtils$a(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.JiKeDataUtils$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            Boolean v2_3;
            kotlin.ResultKt.throwOnFailure(p2);
            if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                if (com.yunke.helper.util.g.P()) {
                    v2_3 = 0;
                } else {
                    v2_3 = "当前系统不适配，请联系管理员";
                }
            } else {
                v2_3 = "权限异常，请联系管理员";
            }
            Boolean v2_4;
            if (v2_3 == null) {
                v2_4 = 1;
            } else {
                com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, v2_3);
                v2_4 = 0;
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_4);
        }
    }
}
