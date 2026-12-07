package com.yunke.home.ui.timbre;
final class MySpeakListViewModel$loadList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.timbre.MySpeakListViewModel this$0;

    public MySpeakListViewModel$loadList$1(com.yunke.home.ui.timbre.MySpeakListViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.timbre.MySpeakListViewModel$loadList$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.timbre.MySpeakListViewModel$loadList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                java.util.List v4_5 = com.yunke.home.ui.timbre.MySpeakListViewModel.a(this.this$0);
                this.label = 1;
                p4 = v4_5.J(this);
                if (p4 != v0_0) {
                    com.yunke.home.ui.timbre.MySpeakListViewModel.b(this.this$0).setValue(new p.a(((java.util.List) p4)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v3_1 = new IllegalStateException;
                    v3_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v3_1;
                } else {
                    kotlin.e.b(p4);
                }
            }
        } catch (java.util.List v4_2) {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.t(v4_2, "getMySpeakList error", v1_2);
            com.yunke.home.ui.timbre.MySpeakListViewModel.b(this.this$0).setValue(new p.b(v4_2));
        }
        return kotlin.l.a;
    }
}
