package com.yunke.helper.compose.components;
final class PagingComponentsKt$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic int b;
    final synthetic androidx.paging.compose.LazyPagingItems c;
    final synthetic androidx.compose.runtime.MutableState d;

    PagingComponentsKt$d(int p1, androidx.paging.compose.LazyPagingItems p2, androidx.compose.runtime.MutableState p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.compose.components.PagingComponentsKt$d(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.PagingComponentsKt$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            if (this.b > com.yunke.helper.compose.components.PagingComponentsKt.access$rememberPagingRefresher$lambda$1(this.d)) {
                this.c.refresh();
            }
            com.yunke.helper.compose.components.PagingComponentsKt.access$rememberPagingRefresher$lambda$2(this.d, this.b);
            return kotlin.Unit.INSTANCE;
        }
    }
}
