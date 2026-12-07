package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivityKt$JoinNoticeSwitchView$1$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.ui.focus.FocusManager a;
    final synthetic kotlin.jvm.functions.Function1 b;

    NewAddWeworkGroupTaskActivityKt$JoinNoticeSwitchView$1$1$1$1(androidx.compose.ui.focus.FocusManager p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1).booleanValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(boolean p5)
    {
        if (p5 == null) {
            androidx.compose.ui.focus.FocusManager.clearFocus$default(this.a, 0, 1, 0);
        }
        this.b.invoke(Boolean.valueOf(p5));
        return;
    }
}
