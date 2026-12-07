package com.yunke.helper.ui.materialHome.viewModel;
final class HomeMsgViewModel$clickMsg$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel b;
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel c;

    HomeMsgViewModel$clickMsg$1(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p1, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$clickMsg$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$clickMsg$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgUiEvent$OpenTaskDetails v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.Unit v5_6 = com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel.d(this.b);
            com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgUiEvent$OpenTaskDetails v1_0 = new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgUiEvent$OpenTaskDetails(this.c.m());
            this.a = 1;
            if (v5_6.send(v1_0, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
