package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudListViewModel$deleteScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $categoryId;
    final synthetic long $scriptId;
    int label;
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel this$0;

    public LiveScriptCloudListViewModel$deleteScript$1(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p1, long p2, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$scriptId = p2;
        this.$categoryId = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$deleteScript$1(this.this$0, this.$scriptId, this.$categoryId, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$deleteScript$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p7);
                com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel v7_8 = com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.c(this.this$0);
                long v4 = this.$scriptId;
                this.label = 1;
                if (v7_8.p(v4, this) != v0_0) {
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.e(this.this$0).setValue(new p.a(kotlin.l.a));
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel v7_4 = this.this$0;
                    Object[] v1_3 = this.$categoryId;
                    this.label = 2;
                    if (com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.a(v7_4, v1_3, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 == 1) {
                    kotlin.e.b(p7);
                } else {
                    if (v1_0 != 2) {
                        androidx.lifecycle.MutableLiveData v6_2 = new IllegalStateException;
                        v6_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v6_2;
                    } else {
                        kotlin.e.b(p7);
                    }
                }
            }
        } catch (com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel v7_6) {
            Object[] v1_5 = new Object[0];
            timber.log.Timber.a.t(v7_6, "delete cloud script failed", v1_5);
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.e(this.this$0).setValue(new p.b(v7_6));
        }
        return kotlin.l.a;
    }
}
