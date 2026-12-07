package com.yunke.home.ui.pasterbank.add.local.layer;
final class PasterViewModel$checkLsAuthStatus$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel this$0;

    public PasterViewModel$checkLsAuthStatus$1(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$checkLsAuthStatus$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$checkLsAuthStatus$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p6);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(1000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
        return kotlin.l.a;
    }
}
