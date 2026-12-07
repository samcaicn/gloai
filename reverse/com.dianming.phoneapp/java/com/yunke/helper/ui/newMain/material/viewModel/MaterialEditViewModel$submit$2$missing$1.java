package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialEditViewModel$submit$2$missing$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.List b;

    MaterialEditViewModel$submit$2$missing$1(java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$missing$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$missing$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            Boolean v3_5 = this.b;
            int v0_1 = 0;
            if ((v3_5 == null) || (!v3_5.isEmpty())) {
                Boolean v3_1 = v3_5.iterator();
                while (v3_1.hasNext()) {
                    if (!((java.io.File) ((kotlin.Pair) v3_1.next()).getFirst()).exists()) {
                        v0_1 = 1;
                        break;
                    }
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_1);
        }
    }
}
