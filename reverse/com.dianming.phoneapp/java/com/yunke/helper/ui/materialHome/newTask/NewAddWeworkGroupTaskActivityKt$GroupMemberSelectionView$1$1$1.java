package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.ui.focus.FocusManager a;
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel b;

    NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$1(androidx.compose.ui.focus.FocusManager p1, com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel p2)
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
        androidx.compose.ui.focus.FocusManager.clearFocus$default(this.a, 0, 1, 0);
        this.b.updateGroupMemberMode(0);
        return;
    }
}
