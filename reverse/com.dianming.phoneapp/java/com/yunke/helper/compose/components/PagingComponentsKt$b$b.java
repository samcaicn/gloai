package com.yunke.helper.compose.components;
final class PagingComponentsKt$b$b implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic androidx.paging.compose.LazyPagingItems a;
    final synthetic androidx.compose.runtime.MutableState b;

    PagingComponentsKt$b$b(androidx.paging.compose.LazyPagingItems p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final Object a(boolean p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.compose.components.PagingComponentsKt$b$b$a v0_2;
        if (!(p6 instanceof com.yunke.helper.compose.components.PagingComponentsKt$b$b$a)) {
            v0_2 = new com.yunke.helper.compose.components.PagingComponentsKt$b$b$a(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.compose.components.PagingComponentsKt$b$b$a) p6);
            Object v1_2 = ((com.yunke.helper.compose.components.PagingComponentsKt$b$b$a) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.compose.components.PagingComponentsKt$b$b$a) p6).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.compose.components.PagingComponentsKt$b$b v5_4;
        int v6_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            if (p5 != null) {
                com.yunke.helper.compose.components.PagingComponentsKt$b$b v5_2 = new com.yunke.helper.compose.components.PagingComponentsKt$b$b$b(this.a, 0);
                v0_2.a = this;
                v0_2.d = 1;
                if (kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(3000, v5_2, v0_2) != v1_1) {
                    v5_4 = this;
                    com.yunke.helper.compose.components.PagingComponentsKt.access$rememberPagingPullRefreshState$lambda$5(v5_4.b, 0);
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v5_4 = ((com.yunke.helper.compose.components.PagingComponentsKt$b$b) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((Boolean) p1).booleanValue(), p2);
    }
}
