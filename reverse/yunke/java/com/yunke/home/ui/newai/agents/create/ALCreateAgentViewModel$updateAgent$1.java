package com.yunke.home.ui.newai.agents.create;
final class ALCreateAgentViewModel$updateAgent$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $agentId;
    final synthetic String $avatar;
    final synthetic java.util.List $datasetIds;
    final synthetic String $description;
    final synthetic String $modelId;
    final synthetic String $name;
    final synthetic String $prompt;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel this$0;

    public ALCreateAgentViewModel$updateAgent$1(com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel p1, String p2, String p3, String p4, String p5, String p6, String p7, java.util.List p8, kotlin.coroutines.c p9)
    {
        this.this$0 = p1;
        this.$agentId = p2;
        this.$name = p3;
        this.$description = p4;
        this.$modelId = p5;
        this.$prompt = p6;
        this.$avatar = p7;
        this.$datasetIds = p8;
        super(2, p9);
        return;
    }

    public final kotlin.coroutines.c create(Object p11, kotlin.coroutines.c p12)
    {
        return new com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel$updateAgent$1(this.this$0, this.$agentId, this.$name, this.$description, this.$modelId, this.$prompt, this.$avatar, this.$datasetIds, p12);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel$updateAgent$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.android.lib.base.data.Resource$Companion v0_1;
        Object[] v1_2;
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p13);
                v1_2 = this.this$0.f();
                com.android.lib.base.data.Resource v13_6 = com.android.lib.base.data.Resource.Companion;
                com.yunke.home.data.ALRepository v3_1 = com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel.b(this.this$0);
                String v4 = this.$agentId;
                com.yunke.home.model.request.CreateAgentRequest v5_1 = com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel.a(this.this$0, this.$name, this.$description, this.$modelId, this.$prompt, this.$avatar, this.$datasetIds);
                this.L$0 = v1_2;
                this.L$1 = v13_6;
                this.label = 1;
                String v2_0 = v3_1.z(v4, v5_1, this);
                if (v2_0 != v0_0) {
                    v0_1 = v13_6;
                    p13 = v2_0;
                    v1_2.setValue(v0_1.success(p13));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v12_1 = new IllegalStateException;
                    v12_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_1;
                } else {
                    v0_1 = ((com.android.lib.base.data.Resource$Companion) this.L$1);
                    v1_2 = ((androidx.lifecycle.MutableLiveData) this.L$0);
                    kotlin.e.b(p13);
                }
            }
        } catch (com.android.lib.base.data.Resource$Companion v0_3) {
            com.android.lib.base.data.Resource v13_2 = v0_3;
            Object[] v1_4 = new Object[0];
            timber.log.Timber.a.t(v13_2, "update AL agent failed", v1_4);
            this.this$0.f().setValue(com.android.lib.base.data.Resource.Companion.error(v13_2));
        }
        return kotlin.l.a;
    }
}
