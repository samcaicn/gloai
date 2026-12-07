package com.yunke.helper.ui.newMain.frag;
final class NewTaskFragment$onCreateView$2$1$onTimelineTaskClick$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.frag.NewTaskFragment a;

    NewTaskFragment$onCreateView$2$1$onTimelineTaskClick$1$1(com.yunke.helper.ui.newMain.frag.NewTaskFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.model.TimelineCardUiModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "card");
        this.a.startActivity(new android.content.Intent(this.a.requireContext(), com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity).putExtra("task_key", p5.k()));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.model.TimelineCardUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
