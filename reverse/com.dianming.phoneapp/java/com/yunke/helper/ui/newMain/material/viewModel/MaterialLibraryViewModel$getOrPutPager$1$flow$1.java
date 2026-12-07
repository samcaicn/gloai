package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$getOrPutPager$1$flow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3 {
    int a;
    synthetic Object b;
    synthetic Object c;

    MaterialLibraryViewModel$getOrPutPager$1$flow$1(kotlin.coroutines.Continuation p2)
    {
        super(3, p2);
        return;
    }

    public final Object a(androidx.paging.PagingData p2, java.util.Set p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$getOrPutPager$1$flow$1 v0_1 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$getOrPutPager$1$flow$1(p4);
        v0_1.b = p2;
        v0_1.c = p3;
        return v0_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(((androidx.paging.PagingData) p1), ((java.util.Set) p2), ((kotlin.coroutines.Continuation) p3));
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            androidx.paging.PagingData v4_5 = ((androidx.paging.PagingData) this.b);
            String v0_2 = ((java.util.Set) this.c);
            if (!v0_2.isEmpty()) {
                return androidx.paging.PagingDataTransforms.filter(v4_5, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$getOrPutPager$1$flow$1$1(v0_2, 0));
            } else {
                return v4_5;
            }
        }
    }
}
