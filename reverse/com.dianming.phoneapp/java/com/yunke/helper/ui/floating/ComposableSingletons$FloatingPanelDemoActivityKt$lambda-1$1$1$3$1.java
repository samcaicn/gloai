package com.yunke.helper.ui.floating;
final class ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$3$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.runtime.MutableState a;

    ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$3$1(androidx.compose.runtime.MutableState p1)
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
        String v1_1;
        androidx.compose.runtime.MutableState v0_2;
        if (!com.yunke.helper.floating.FloatingPanelManager.a.m(com.yunke.helper.ui.aitalk.AITalkPanelKt.getAitalkPanel())) {
            v0_2 = this.a;
            v1_1 = "无权限，已跳授权页";
        } else {
            v0_2 = this.a;
            v1_1 = "AITalk show 成功";
        }
        com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1.a(v0_2, v1_1);
        return;
    }
}
