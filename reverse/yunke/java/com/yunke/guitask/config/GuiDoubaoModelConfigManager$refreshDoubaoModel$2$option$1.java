package com.yunke.guitask.config;
final class GuiDoubaoModelConfigManager$refreshDoubaoModel$2$option$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    int label;

    public GuiDoubaoModelConfigManager$refreshDoubaoModel$2$option$1(kotlin.coroutines.c p2)
    {
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p1)
    {
        this = new com.yunke.guitask.config.GuiDoubaoModelConfigManager$refreshDoubaoModel$2$option$1;
        this(p1);
        return this;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.guitask.config.GuiDoubaoModelConfigManager$refreshDoubaoModel$2$option$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.guitask.api.GetOptionRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p5);
            String v5_3 = com.yunke.guitask.config.GuiDoubaoModelConfigManager.a(com.yunke.guitask.config.GuiDoubaoModelConfigManager.a);
            com.yunke.guitask.api.GetOptionRequest v1_0 = new com.yunke.guitask.api.GetOptionRequest("app_gui_doubao_model");
            this.label = 1;
            IllegalStateException v4_1 = v5_3.a(v1_0, this);
            if (v4_1 != v0) {
                return v4_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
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
