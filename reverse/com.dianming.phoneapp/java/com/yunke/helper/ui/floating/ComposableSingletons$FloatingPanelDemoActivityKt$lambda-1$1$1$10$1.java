package com.yunke.helper.ui.floating;
final class ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$10$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic kotlin.jvm.functions.Function1 a;

    ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$10$1(kotlin.jvm.functions.Function1 p1)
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
        com.yunke.helper.floating.FloatingPanelManager.e("demo_panel");
        this.a.invoke("destroy 完成");
        return;
    }
}
