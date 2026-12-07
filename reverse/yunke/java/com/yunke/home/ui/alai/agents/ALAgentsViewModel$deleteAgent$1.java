package com.yunke.home.ui.alai.agents;
final class ALAgentsViewModel$deleteAgent$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $agentId;
    final synthetic boolean $isCurrent;
    int label;
    final synthetic com.yunke.home.ui.alai.agents.ALAgentsViewModel this$0;

    public ALAgentsViewModel$deleteAgent$1(com.yunke.home.ui.alai.agents.ALAgentsViewModel p1, String p2, boolean p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$agentId = p2;
        this.$isCurrent = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.alai.agents.ALAgentsViewModel$deleteAgent$1(this.this$0, this.$agentId, this.$isCurrent, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.alai.agents.ALAgentsViewModel$deleteAgent$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource v5_1;
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            com.android.lib.base.data.Resource v5_7 = com.yunke.home.ui.alai.agents.ALAgentsViewModel.b(this.this$0);
            Object[] v1_6 = this.$agentId;
            this.label = 1;
            v5_1 = v5_7.j(v1_6, this);
            if (v5_1 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                kotlin.e.b(p5);
                v5_1 = ((kotlin.Result) p5).unbox-impl();
            }
        }
        com.android.lib.base.data.Resource$Companion v0_1 = this.this$0;
        if (kotlin.Result.isSuccess-impl(v5_1)) {
            com.yunke.home.ui.alai.agents.ALAgentsViewModel.a(v0_1, this.$agentId, this.$isCurrent);
            v0_1.j().setValue(com.android.lib.base.data.Resource.Companion.success(kotlin.l.a));
        }
        kotlin.l v4_2 = this.this$0;
        com.android.lib.base.data.Resource v5_4 = kotlin.Result.exceptionOrNull-impl(v5_1);
        if (v5_4 != null) {
            Object[] v1_5 = new Object[0];
            timber.log.Timber.a.t(v5_4, "delete AL agent failed", v1_5);
            v4_2.j().setValue(com.android.lib.base.data.Resource.Companion.error(v5_4));
        }
        return kotlin.l.a;
    }
}
