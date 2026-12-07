package com.yunke.guitask.config;
final class GuiDoubaoModelConfigManager$refreshDoubaoModel$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public GuiDoubaoModelConfigManager$refreshDoubaoModel$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.guitask.config.GuiDoubaoModelConfigManager$refreshDoubaoModel$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.guitask.config.GuiDoubaoModelConfigManager$refreshDoubaoModel$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        String v3 = 0;
        if (v1_0 == null) {
            kotlin.e.b(p7);
            timber.log.Timber$b v7_7 = new com.yunke.guitask.config.GuiDoubaoModelConfigManager$refreshDoubaoModel$2$option$1(0);
            this.label = 1;
            p7 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v7_7, this, 1, 0);
            if (p7 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                kotlin.e.b(p7);
            }
        }
        if (((com.yunke.guitask.api.OptionInfo) p7) != null) {
            kotlin.l v6_2 = ((com.yunke.guitask.api.OptionInfo) p7).getOptionValue();
            if (v6_2 != null) {
                v3 = kotlin.text.StringsKt__StringsKt.T0(v6_2).toString();
            }
        }
        if ((v3 != null) && (v3.length() != 0)) {
            com.yunke.guitask.config.GuiDoubaoModelConfigManager.b(com.yunke.guitask.config.GuiDoubaoModelConfigManager.a).a("app_gui_doubao_model", v3, 3600000);
            timber.log.Timber$b v7_4 = timber.log.Timber.a.v("GuiDoubaoModelConfig");
            String v0_6 = new StringBuilder();
            v0_6.append("远端 GUI 豆包模型已更新: ");
            v0_6.append(v3);
            kotlin.l v6_5 = new Object[0];
            v7_4.k(v0_6.toString(), v6_5);
            return kotlin.l.a;
        } else {
            kotlin.l v6_7 = new Object[0];
            timber.log.Timber.a.v("GuiDoubaoModelConfig").r("未获取到远端 GUI 豆包模型，继续使用默认模型", v6_7);
            return kotlin.l.a;
        }
    }
}
