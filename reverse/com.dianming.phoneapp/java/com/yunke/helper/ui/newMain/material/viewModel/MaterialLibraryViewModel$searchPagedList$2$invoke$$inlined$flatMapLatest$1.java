package com.yunke.helper.ui.newMain.material.viewModel;
public final class MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$flatMapLatest$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3 {
    int a;
    private synthetic Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel d;

    public MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$flatMapLatest$1(kotlin.coroutines.Continuation p1, com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p2)
    {
        this.d = p2;
        super(3, p1);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.invoke(((kotlinx.coroutines.flow.FlowCollector) p1), p2, ((kotlin.coroutines.Continuation) p3));
    }

    public final Object invoke(kotlinx.coroutines.flow.FlowCollector p3, Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$flatMapLatest$1 v0_1 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$flatMapLatest$1(p5, this.d);
        v0_1.b = p3;
        v0_1.c = p4;
        return v0_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p15)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.flow.Flow v1_2 = this.a;
        if (v1_2 == null) {
            kotlinx.coroutines.flow.Flow v1_3;
            kotlin.ResultKt.throwOnFailure(p15);
            Object v15_6 = ((kotlinx.coroutines.flow.FlowCollector) this.b);
            kotlinx.coroutines.flow.Flow v1_1 = ((String) ((kotlin.Pair) this.c).component1());
            if ((v1_1 != null) && (!kotlin.text.StringsKt.isBlank(v1_1))) {
                v1_3 = new androidx.paging.Pager(new androidx.paging.PagingConfig(10, 0, 0, 10, 0, 0, 50, 0), 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$2$1(this.d, v1_1), 2, 0).getFlow();
            } else {
                v1_3 = kotlinx.coroutines.flow.FlowKt.emptyFlow();
            }
            this.a = 1;
            if (kotlinx.coroutines.flow.FlowKt.emitAll(v15_6, v1_3, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p15);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
