package com.yunke.helper.ui.newMain.frag;
final class NewHostingFragment$onCreateView$1$1$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.frag.NewHostingFragment b;

    NewHostingFragment$onCreateView$1$1$2(com.yunke.helper.ui.newMain.frag.NewHostingFragment p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$2$1 v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.Unit v5_1 = com.yunke.helper.ui.newMain.frag.NewHostingFragment.o(this.b).p();
            com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$2$1 v1_1 = new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$2$1(this.b);
            this.a = 1;
            if (v5_1.collect(v1_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
