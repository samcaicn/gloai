package com.yunke.home.ui.interactionbank.add;
public final class AddInteractionCommentDetailsFragment$e extends com.yunke.home.view.flow.a {
    public final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment d;

    public AddInteractionCommentDetailsFragment$e(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p1, java.util.List p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public bridge synthetic android.view.View d(com.yunke.home.view.flow.FlowLayout p1, int p2, Object p3)
    {
        return this.i(p1, p2, ((com.yunke.home.model.vo.ChooseLabelVO) p3));
    }

    public android.view.View i(com.yunke.home.view.flow.FlowLayout p3, int p4, com.yunke.home.model.vo.ChooseLabelVO p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "model");
        android.content.Context v0_1 = this.d.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "requireContext(...)");
        return new com.yunke.home.view.FilterLabelView(v0_1, new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$e$a(this.d, p4), p5);
    }
}
