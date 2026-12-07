package com.yunke.helper.ui.newMain.viewModel;
final class CusListViewModel$pagedList$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function4 {
    int a;
    synthetic Object b;
    synthetic Object c;

    CusListViewModel$pagedList$3(kotlin.coroutines.Continuation p2)
    {
        super(4, p2);
        return;
    }

    public final Object a(String p1, com.yunke.helper.ui.newMain.model.NoReplyType p2, int p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.viewModel.CusListViewModel$pagedList$3 v3_1 = new com.yunke.helper.ui.newMain.viewModel.CusListViewModel$pagedList$3(p4);
        v3_1.b = p1;
        v3_1.c = p2;
        return v3_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        return this.a(((String) p1), ((com.yunke.helper.ui.newMain.model.NoReplyType) p2), ((Number) p3).intValue(), ((kotlin.coroutines.Continuation) p4));
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            return kotlin.TuplesKt.to(((String) this.b), ((com.yunke.helper.ui.newMain.model.NoReplyType) this.c));
        }
    }
}
