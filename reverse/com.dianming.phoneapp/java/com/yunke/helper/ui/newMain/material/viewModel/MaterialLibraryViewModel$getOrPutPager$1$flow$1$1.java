package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$getOrPutPager$1$flow$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    synthetic Object b;
    final synthetic java.util.Set c;

    MaterialLibraryViewModel$getOrPutPager$1$flow$1$1(java.util.Set p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final Object a(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$getOrPutPager$1$flow$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$getOrPutPager$1$flow$1$1 v0_1 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$getOrPutPager$1$flow$1$1(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((this.c.contains(((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) this.b).m()) ^ 1));
        }
    }
}
