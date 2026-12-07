package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel a;

    NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$6(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel p1)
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

    public final void invoke(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        this.a.updateGroupWeworkFriendTextText(p2);
        return;
    }
}
