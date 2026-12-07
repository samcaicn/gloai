package com.yunke.helper.ui.newMain.frag;
final class NewTaskFragment$onCreateView$2$1$onAllClick$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.frag.NewTaskFragment a;

    NewTaskFragment$onCreateView$2$1$onAllClick$1$1(com.yunke.helper.ui.newMain.frag.NewTaskFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.screen.TaskSection p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "section");
        android.content.Context v1_1 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext()");
        com.yunke.helper.ui.newMain.TaskStatListActivity.c.a(v1_1, p4);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.screen.TaskSection) p1));
        return kotlin.Unit.INSTANCE;
    }
}
