package com.yunke.home.ui.alai.agents;
final class ALAgentsViewModel$bindAgent$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.Agent $model;
    int label;
    final synthetic com.yunke.home.ui.alai.agents.ALAgentsViewModel this$0;

    public ALAgentsViewModel$bindAgent$1(com.yunke.home.ui.alai.agents.ALAgentsViewModel p1, com.yunke.home.model.response.Agent p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$model = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.alai.agents.ALAgentsViewModel$bindAgent$1(this.this$0, this.$model, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.alai.agents.ALAgentsViewModel$bindAgent$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.vo.IsChooseEmployeesModel v1_3 = this.label;
        try {
            if (v1_3 == null) {
                kotlin.e.b(p14);
                String v3_2 = new com.yunke.home.model.vo.PostInsertNumber(0, 0, 0, 0, 0, 0, 63, 0);
                androidx.lifecycle.MutableLiveData v14_2 = this.$model;
                v3_2.setPersonCreate(1);
                v3_2.setRobotId(v14_2.getId());
                v3_2.setName(v14_2.getName());
                v3_2.setLogo(v14_2.getAvatar());
                v3_2.setRobotType(6);
                androidx.lifecycle.MutableLiveData v14_3 = v14_2.getDescription();
                if (v14_3 == null) {
                    v14_3 = "";
                }
                v3_2.setDescription(v14_3);
                androidx.lifecycle.MutableLiveData v14_5 = com.yunke.home.ui.alai.agents.ALAgentsViewModel.c(this.this$0);
                this.label = 1;
                if (v14_5.q(v3_2, this) != v0_0) {
                    androidx.lifecycle.MutableLiveData v14_11 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
                    com.android.lib.base.data.Resource v0_4 = this.$model.getId();
                    com.yunke.home.model.vo.IsChooseEmployeesModel v1_8 = new StringBuilder();
                    v1_8.append("home_new_interactive_strategy_");
                    v1_8.append(v0_4);
                    com.android.lib.base.data.Resource v0_7 = ((com.yunke.home.model.vo.NewInteractiveStrategyVO) v14_11.d(v1_8.toString(), com.yunke.home.model.vo.NewInteractiveStrategyVO));
                    if (v0_7 == null) {
                        v0_7 = new com.yunke.home.model.vo.NewInteractiveStrategyVO(0, 0, 0, 0, 0, 0, 0, 127, 0);
                    }
                    v14_11.c("home_new_interactive_strategy_current", v0_7);
                    this.this$0.l().setValue(com.android.lib.base.data.Resource.Companion.success(new com.yunke.home.model.vo.IsChooseEmployeesModel(this.$model.getId(), 1)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_3 != 1) {
                    kotlin.l v13_2 = new IllegalStateException;
                    v13_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v13_2;
                } else {
                    kotlin.e.b(p14);
                }
            }
        } catch (com.android.lib.base.data.Resource v0_8) {
            androidx.lifecycle.MutableLiveData v14_12 = v0_8;
            com.yunke.home.model.vo.IsChooseEmployeesModel v1_11 = new Object[0];
            timber.log.Timber.a.t(v14_12, "bind AL agent failed", v1_11);
            this.this$0.l().setValue(com.android.lib.base.data.Resource.Companion.error(v14_12));
        }
        return kotlin.l.a;
    }
}
