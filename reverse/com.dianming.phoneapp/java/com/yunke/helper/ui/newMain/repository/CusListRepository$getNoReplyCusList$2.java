package com.yunke.helper.ui.newMain.repository;
final class CusListRepository$getNoReplyCusList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic int b;
    final synthetic int c;
    final synthetic int d;
    final synthetic String e;

    CusListRepository$getNoReplyCusList$2(int p1, int p2, int p3, String p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.ui.newMain.repository.CusListRepository$getNoReplyCusList$2(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.repository.CusListRepository$getNoReplyCusList$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            java.util.List v11_8 = com.yunke.common.net.d.with();
            com.yunke.common.net.request.NoReplyCusBody v3_0 = new com.yunke.common.net.request.NoReplyCusBody(0, 0, 0, 0, 15, 0);
            int v4_1 = this.c;
            int v5_1 = this.d;
            String v6_1 = this.e;
            v3_0.setType(this.b);
            v3_0.setPageNum(v4_1);
            v3_0.setPageSize(v5_1);
            v3_0.setUserWxId(v6_1);
            java.util.List v11_1 = v11_8.H0(v3_0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "with().getNoReplyCusList…         },\n            )");
            this.a = 1;
            p11 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v11_1, this);
            if (p11 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
            }
        }
        java.util.List v11_7;
        java.util.List v11_6 = ((com.yunke.entity.YunKeNewListEntity) ((com.yunke.entity.YunkeDataEntity) p11).getData());
        if (v11_6 == null) {
            v11_7 = 0;
        } else {
            v11_7 = v11_6.getList();
        }
        if (v11_7 == null) {
            v11_7 = kotlin.collections.CollectionsKt.emptyList();
        }
        return v11_7;
    }
}
