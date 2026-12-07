package com.yunke.home.ui.task;
final class LiveTaskListFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.task.LiveTaskListFragment this$0;

    public LiveTaskListFragment$adapter$2$2(com.yunke.home.ui.task.LiveTaskListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p3)
    {
        String v3_3 = ((com.yunke.home.model.response.LiveTask) com.yunke.home.ui.task.LiveTaskListFragment.J(this.this$0).getItem(p3));
        if (v3_3 != null) {
            android.content.Context v2_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
            com.yunke.home.ui.task.detail.TaskDetailActivity.Companion.to(v2_1, v3_3.getId());
            return;
        } else {
            return;
        }
    }
}
