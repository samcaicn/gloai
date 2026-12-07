package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialEditViewModel$submit$2$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel b;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState c;
    final synthetic java.util.List d;
    final synthetic java.util.List e;

    MaterialEditViewModel$submit$2$2$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p1, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState p2, java.util.List p3, java.util.List p4, kotlin.coroutines.Continuation p5)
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
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$2$1(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$2$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p11);
            com.yunke.helper.ui.newMain.material.repository.MaterialRepository v3 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.d(this.b);
            String v4 = this.c.x();
            Integer v5 = this.c.z();
            java.util.List v6 = this.d;
            java.util.List v7 = this.e;
            String v8 = kotlin.text.StringsKt.trim(this.c.F()).toString();
            this.a = 1;
            IllegalStateException v11_5 = v3.j(v4, v5, v6, v7, v8, this);
            if (v11_5 != v0_0) {
                return v11_5;
            } else {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
                return p11;
            }
        }
    }
}
