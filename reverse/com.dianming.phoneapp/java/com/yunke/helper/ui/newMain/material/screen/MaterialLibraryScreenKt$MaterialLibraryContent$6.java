package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryContent$6 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic androidx.compose.runtime.snapshots.SnapshotStateMap b;
    final synthetic kotlin.Pair c;
    final synthetic androidx.paging.compose.LazyPagingItems d;
    final synthetic androidx.compose.foundation.lazy.LazyListState e;

    MaterialLibraryScreenKt$MaterialLibraryContent$6(androidx.compose.runtime.snapshots.SnapshotStateMap p1, kotlin.Pair p2, androidx.paging.compose.LazyPagingItems p3, androidx.compose.foundation.lazy.LazyListState p4, kotlin.coroutines.Continuation p5)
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
        return new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$2 v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            kotlin.Pair v5_1 = ((kotlin.Pair) this.b.get(this.c));
            if (v5_1 != null) {
                kotlin.jvm.internal.Ref$BooleanRef v4_1 = new kotlin.jvm.internal.Ref$BooleanRef();
                v4_1.element = (this.d.getLoadState().getRefresh() instanceof androidx.paging.LoadState$Loading);
                kotlin.jvm.internal.Ref$BooleanRef v9_1 = new kotlin.jvm.internal.Ref$BooleanRef();
                kotlin.Unit v11_8 = kotlinx.coroutines.flow.FlowKt.takeWhile(androidx.compose.runtime.SnapshotStateKt.snapshotFlow(new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$1(this.d)), new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$2(v9_1, 0));
                com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3 v3_2 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6$3(v4_1, v5_1, this.e, this.b, this.c, v9_1);
                this.a = 1;
                if (v11_8.collect(v3_2, this) == v0_0) {
                    return v0_0;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
