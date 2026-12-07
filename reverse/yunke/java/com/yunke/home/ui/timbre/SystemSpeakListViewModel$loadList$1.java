package com.yunke.home.ui.timbre;
final class SystemSpeakListViewModel$loadList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.home.model.PublicVoiceListRequest $request;
    int label;
    final synthetic com.yunke.home.ui.timbre.SystemSpeakListViewModel this$0;

    public SystemSpeakListViewModel$loadList$1(com.yunke.home.ui.timbre.SystemSpeakListViewModel p1, com.yunke.api.home.model.PublicVoiceListRequest p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$request = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.timbre.SystemSpeakListViewModel$loadList$1(this.this$0, this.$request, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.timbre.SystemSpeakListViewModel$loadList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                java.util.List v4_5 = com.yunke.home.ui.timbre.SystemSpeakListViewModel.a(this.this$0);
                Object[] v1_5 = this.$request;
                this.label = 1;
                p4 = v4_5.U(v1_5, this);
                if (p4 != v0_0) {
                    com.yunke.home.ui.timbre.SystemSpeakListViewModel.c(this.this$0).setValue(new p.a(((java.util.List) p4)));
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
            timber.log.Timber.a.t(v4_2, "getSystemSpeakList error", v1_2);
            com.yunke.home.ui.timbre.SystemSpeakListViewModel.c(this.this$0).setValue(new p.b(v4_2));
        }
        return kotlin.l.a;
    }
}
