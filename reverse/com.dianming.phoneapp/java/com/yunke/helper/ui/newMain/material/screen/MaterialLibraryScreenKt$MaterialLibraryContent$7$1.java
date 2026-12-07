package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryContent$7$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState b;
    final synthetic androidx.compose.foundation.lazy.LazyListState c;

    MaterialLibraryScreenKt$MaterialLibraryContent$7$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState p1, androidx.compose.foundation.lazy.LazyListState p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$7$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$7$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p10);
            if (this.b.y() > 0) {
                androidx.compose.foundation.lazy.LazyListState v3 = this.c;
                this.a = 1;
                if (androidx.compose.foundation.lazy.LazyListState.scrollToItem$default(v3, 0, 0, this, 2, 0) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
