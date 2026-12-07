package com.yunke.helper.ui.newMain;
final class NewMineViewModel$refreshSwitchEnterprise$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.newMain.NewMineViewModel c;

    NewMineViewModel$refreshSwitchEnterprise$1(com.yunke.helper.ui.newMain.NewMineViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.NewMineViewModel$refreshSwitchEnterprise$1 v0_1 = new com.yunke.helper.ui.newMain.NewMineViewModel$refreshSwitchEnterprise$1(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.NewMineViewModel$refreshSwitchEnterprise$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        com.yunke.helper.ui.newMain.NewMineViewModel v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v1_0 = this.a;
        int v2 = 1;
        try {
            if (!v1_0) {
                kotlin.ResultKt.throwOnFailure(p4);
                boolean v4_1 = com.yunke.helper.ui.newMain.NewMineViewModel.a(this.c);
                this.a = 1;
                p4 = v4_1.a(this);
                if (p4 != v0_0) {
                    boolean v4_6 = kotlin.Result.constructor-impl(((java.util.List) p4));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p4);
                }
            }
        } catch (boolean v4_4) {
            v4_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_4));
        }
        com.yunke.helper.ui.newMain.NewMineViewModel v0_2 = this.c;
        if (kotlin.Result.isSuccess-impl(v4_6)) {
            if (((java.util.List) v4_6).size() <= 1) {
                v2 = 0;
            }
            if (v2 != com.yunke.helper.ui.newMain.NewMineViewModel.b(v0_2)) {
                com.yunke.helper.ui.newMain.NewMineViewModel.d(v0_2, v2);
                com.yunke.helper.ui.newMain.NewMineViewModel.c(v0_2);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
