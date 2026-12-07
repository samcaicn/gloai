package com.yunke.helper.ui.newMain.viewModel;
final class NewHomeViewModel$recommendPagedList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3 {
    int a;
    synthetic Object b;

    NewHomeViewModel$recommendPagedList$2(kotlin.coroutines.Continuation p2)
    {
        super(3, p2);
        return;
    }

    public final Object a(com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p1, int p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$recommendPagedList$2 v2_1 = new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$recommendPagedList$2(p3);
        v2_1.b = p1;
        return v2_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(((com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter) p1), ((Number) p2).intValue(), ((kotlin.coroutines.Continuation) p3));
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            return ((com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter) this.b);
        }
    }
}
