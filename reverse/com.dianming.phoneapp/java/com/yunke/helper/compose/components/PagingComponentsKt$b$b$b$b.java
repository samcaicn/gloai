package com.yunke.helper.compose.components;
final class PagingComponentsKt$b$b$b$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    synthetic Object b;

    PagingComponentsKt$b$b$b$b(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final Object a(androidx.paging.LoadState p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.PagingComponentsKt$b$b$b$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.compose.components.PagingComponentsKt$b$b$b$b v0_1 = new com.yunke.helper.compose.components.PagingComponentsKt$b$b$b$b(p3);
        v0_1.b = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((androidx.paging.LoadState) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(((((androidx.paging.LoadState) this.b) instanceof androidx.paging.LoadState$Loading) ^ 1));
        }
    }
}
