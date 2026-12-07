package com.yunke.rpa.business.scripts.douyin;
final class DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$2$option$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    int label;

    public DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$2$option$1(kotlin.coroutines.c p2)
    {
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p1)
    {
        this = new com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$2$option$1;
        this(p1);
        return this;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$2$option$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.model.GetOptionRequest v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p5);
            com.yunke.live.model.GetOptionRequest v1_1 = new com.yunke.live.model.GetOptionRequest("app_dy_change_group_purchase_prompt");
            this.label = 1;
            IllegalStateException v4_1 = ((com.yunke.live.data.b) com.yunke.rpa.business.scripts.douyin.d.c.getValue()).h(v1_1, this);
            if (v4_1 != v0) {
                return v4_1;
            } else {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                IllegalStateException v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
                return p5;
            }
        }
    }
}
