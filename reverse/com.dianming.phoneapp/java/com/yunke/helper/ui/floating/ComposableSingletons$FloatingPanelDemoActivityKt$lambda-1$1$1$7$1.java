package com.yunke.helper.ui.floating;
final class ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$7$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.runtime.MutableState a;
    final synthetic androidx.compose.runtime.MutableState b;

    ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$7$1(androidx.compose.runtime.MutableState p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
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
        String v0_0 = com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode.values();
        androidx.compose.runtime.MutableState v1_3 = com.yunke.helper.ui.aitalk.repository.AITalkRepository.a;
        String v0_1 = v0_0[((kotlin.collections.ArraysKt.indexOf(v0_0, v1_3.b()) + 1) % v0_0.length)];
        v1_3.d(v0_1);
        com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1.b(this.a, v0_1.name());
        com.yunke.helper.floating.FloatingPanelManager.e("aitalk_panel");
        com.yunke.helper.floating.FloatingPanelManager.a.m(com.yunke.helper.ui.aitalk.AITalkPanelKt.getAitalkPanel());
        androidx.compose.runtime.MutableState v1_4 = this.b;
        String v0_2 = v0_1.name();
        StringBuilder v2_3 = new StringBuilder();
        v2_3.append("Mock 切到 ");
        v2_3.append(v0_2);
        v2_3.append("，面板已重开");
        com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1.a(v1_4, v2_3.toString());
        return;
    }
}
