package com.yunke.helper.ui.newMain.screen;
final class HomeScreenKt$HomeScreen$8$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic androidx.compose.foundation.lazy.LazyListState b;
    final synthetic androidx.compose.runtime.MutableState c;

    HomeScreenKt$HomeScreen$8$1(androidx.compose.foundation.lazy.LazyListState p1, androidx.compose.runtime.MutableState p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$8$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$8$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        androidx.compose.runtime.MutableState v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            if (this.b.getFirstVisibleItemIndex() != 0) {
                Object v5_4 = (this.b.getLayoutInfo().getViewportEndOffset() - this.b.getLayoutInfo().getViewportStartOffset());
                if (com.yunke.helper.ui.newMain.screen.HomeScreenKt.access$HomeScreen$lambda$22(this.c) < v5_4) {
                    com.yunke.helper.ui.newMain.screen.HomeScreenKt.access$HomeScreen$lambda$23(this.c, v5_4);
                }
            } else {
                com.yunke.helper.ui.newMain.screen.HomeScreenKt.access$HomeScreen$lambda$23(this.c, 0);
            }
            Object v5_8 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$8$1$1(this.b));
            androidx.compose.runtime.MutableState v1_10 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$8$1$2(this.c);
            this.a = 1;
            if (v5_8.collect(v1_10, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
