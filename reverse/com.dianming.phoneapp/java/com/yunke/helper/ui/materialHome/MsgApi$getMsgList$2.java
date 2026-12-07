package com.yunke.helper.ui.materialHome;
final class MsgApi$getMsgList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic int b;
    final synthetic int c;

    MsgApi$getMsgList$2(int p1, int p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.materialHome.MsgApi$getMsgList$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.MsgApi$getMsgList$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        retrofit2.Call v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            retrofit2.Call v1_0 = com.yunke.common.net.d.witchNewWxz().O0(new com.yunke.common.net.request.PagingBody().pageNum(this.b).pageSize(this.c));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "witchNewWxz().getMsgList…eNum).pageSize(pageSize))");
            this.a = 1;
            IllegalStateException v6_1 = com.yunke.helper.ui.materialHome.MsgApi.a.a(v1_0, this);
            if (v6_1 != v0_0) {
                return v6_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
                return p6;
            }
        }
    }
}
