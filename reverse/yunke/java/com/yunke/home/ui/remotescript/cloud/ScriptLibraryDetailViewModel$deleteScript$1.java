package com.yunke.home.ui.remotescript.cloud;
final class ScriptLibraryDetailViewModel$deleteScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $scriptId;
    int label;
    final synthetic com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel this$0;

    public ScriptLibraryDetailViewModel$deleteScript$1(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$scriptId = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel$deleteScript$1(this.this$0, this.$scriptId, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel$deleteScript$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                androidx.lifecycle.MutableLiveData v6_7 = com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel.a(this.this$0);
                long v3 = this.$scriptId;
                this.label = 1;
                if (v6_7.p(v3, this) != v0_0) {
                    com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel.b(this.this$0).setValue(new p.a(kotlin.l.a));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v6_3) {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.t(v6_3, "delete script library failed", v1_2);
            com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel.b(this.this$0).setValue(new p.b(v6_3));
        }
        return kotlin.l.a;
    }
}
