package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel a;
    final synthetic androidx.compose.ui.Modifier b;
    final synthetic int c;
    final synthetic int d;

    NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$2(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel p1, androidx.compose.ui.Modifier p2, int p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt.GroupMemberSelectionView(this.a, this.b, p4, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.c | 1)), this.d);
        return;
    }
}
