package com.yunke.home.ui.newai.agents.create;
final class ALCreateAgentViewModel$loadModels$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel this$0;

    public ALCreateAgentViewModel$loadModels$1(com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel$loadModels$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel$loadModels$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource$Companion v0_1;
        Object[] v1_2;
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                v1_2 = this.this$0.getModelList();
                com.android.lib.base.data.Resource v5_6 = com.android.lib.base.data.Resource.Companion;
                com.yunke.home.data.ALRepository v3_1 = com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel.b(this.this$0);
                this.L$0 = v1_2;
                this.L$1 = v5_6;
                this.label = 1;
                String v2_0 = v3_1.q(this);
                if (v2_0 != v0_0) {
                    v0_1 = v5_6;
                    p5 = v2_0;
                    v1_2.setValue(v0_1.success(p5));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    v0_1 = ((com.android.lib.base.data.Resource$Companion) this.L$1);
                    v1_2 = ((androidx.lifecycle.MutableLiveData) this.L$0);
                    kotlin.e.b(p5);
                }
            }
        } catch (com.android.lib.base.data.Resource v5_2) {
            Object[] v1_4 = new Object[0];
            timber.log.Timber.a.t(v5_2, "load AL models failed", v1_4);
            this.this$0.getModelList().setValue(com.android.lib.base.data.Resource.Companion.error(v5_2));
        }
        return kotlin.l.a;
    }
}
