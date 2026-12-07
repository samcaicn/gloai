package com.yunke.helper.ui.materialHome.viewModel;
final class HomeMsgViewModel$markRead$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel c;

    HomeMsgViewModel$markRead$1(String p1, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$markRead$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$markRead$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p4);
                String v1_1 = this.b;
                this.a = 1;
                if (com.yunke.helper.ui.materialHome.MsgApi.a.e(v1_1, this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p4);
                }
            }
        } catch (Exception) {
        } catch (kotlin.Unit v4_4) {
            com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel.b(this.c);
            throw v4_4;
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel.b(this.c);
        return kotlin.Unit.INSTANCE;
    }
}
