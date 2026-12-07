package com.yunke.home.ui.alai.agents;
final class ALAgentsViewModel$getAgents$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.ui.alai.agents.ALAgentsViewModel this$0;

    public ALAgentsViewModel$getAgents$1(com.yunke.home.ui.alai.agents.ALAgentsViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.alai.agents.ALAgentsViewModel$getAgents$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.alai.agents.ALAgentsViewModel$getAgents$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.android.lib.base.data.Resource$Companion v0_1;
        String v1_2;
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                v1_2 = this.this$0.g();
                com.android.lib.base.data.Resource v6_1 = com.android.lib.base.data.Resource.Companion;
                com.yunke.home.data.ALRepository v4_1 = com.yunke.home.ui.alai.agents.ALAgentsViewModel.b(this.this$0);
                this.L$0 = v1_2;
                this.L$1 = v6_1;
                this.label = 1;
                Object v3_1 = v4_1.m(100, 0, this);
                if (v3_1 != v0_0) {
                    v0_1 = v6_1;
                    p6 = v3_1;
                    v1_2.setValue(v0_1.success(p6));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    v0_1 = ((com.android.lib.base.data.Resource$Companion) this.L$1);
                    v1_2 = ((androidx.lifecycle.MutableLiveData) this.L$0);
                    kotlin.e.b(p6);
                }
            }
        } catch (com.android.lib.base.data.Resource v6_3) {
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.t(v6_3, "get AL agents failed", v2_1);
            this.this$0.g().setValue(com.android.lib.base.data.Resource.Companion.error(v6_3));
        }
        return kotlin.l.a;
    }
}
