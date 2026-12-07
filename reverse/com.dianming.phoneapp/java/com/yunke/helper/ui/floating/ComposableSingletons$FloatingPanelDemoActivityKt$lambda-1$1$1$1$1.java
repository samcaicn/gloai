package com.yunke.helper.ui.floating;
final class ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic kotlin.jvm.functions.Function1 a;

    ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$1$1(kotlin.jvm.functions.Function1 p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        String v1_2;
        if (!com.yunke.helper.floating.FloatingPanelManager.a.m(com.yunke.helper.ui.floating.FloatingPanelDemoKt.getDemoPanel())) {
            v1_2 = "无权限，已跳授权页";
        } else {
            v1_2 = "show 成功";
        }
        this.a.invoke(v1_2);
        return;
    }
}
