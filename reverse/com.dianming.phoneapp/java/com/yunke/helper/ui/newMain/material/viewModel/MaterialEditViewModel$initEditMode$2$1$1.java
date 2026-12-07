package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialEditViewModel$initEditMode$2$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel b;
    final synthetic String c;

    MaterialEditViewModel$initEditMode$2$1$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$initEditMode$2$1$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$initEditMode$2$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            IllegalStateException v4_5 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.d(this.b);
            String v1_1 = this.c;
            this.a = 1;
            IllegalStateException v4_1 = v4_5.f(v1_1, this);
            if (v4_1 != v0_0) {
                return v4_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
                return p4;
            }
        }
    }
}
