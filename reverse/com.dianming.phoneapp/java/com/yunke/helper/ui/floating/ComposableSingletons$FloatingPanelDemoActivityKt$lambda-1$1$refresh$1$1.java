package com.yunke.helper.ui.floating;
final class ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$refresh$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.MutableState a;

    ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$refresh$1$1(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "msg");
        androidx.compose.runtime.MutableState v0_1 = this.a;
        boolean v1_1 = com.yunke.helper.floating.FloatingPanelManager.a.i("demo_panel");
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append(p4);
        v2_2.append("（isShowing=");
        v2_2.append(v1_1);
        v2_2.append("）");
        com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1.a(v0_1, v2_2.toString());
        return;
    }
}
