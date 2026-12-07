package com.yunke.helper.compose.components;
final class PagingComponentsKt$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic androidx.compose.runtime.MutableState b;
    final synthetic androidx.paging.compose.LazyPagingItems c;

    PagingComponentsKt$b(androidx.compose.runtime.MutableState p1, androidx.paging.compose.LazyPagingItems p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.compose.components.PagingComponentsKt$b(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.PagingComponentsKt$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.compose.components.PagingComponentsKt$b$b v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            kotlin.Unit v6_1 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(new com.yunke.helper.compose.components.PagingComponentsKt$b$a(this.b));
            com.yunke.helper.compose.components.PagingComponentsKt$b$b v1_1 = new com.yunke.helper.compose.components.PagingComponentsKt$b$b(this.c, this.b);
            this.a = 1;
            if (v6_1.collect(v1_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
