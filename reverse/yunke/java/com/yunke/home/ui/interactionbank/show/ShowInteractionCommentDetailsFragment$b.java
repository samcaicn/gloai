package com.yunke.home.ui.interactionbank.show;
public final class ShowInteractionCommentDetailsFragment$b extends com.yunke.home.view.flow.a {
    public final synthetic com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment d;

    public ShowInteractionCommentDetailsFragment$b(com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment p1, java.util.List p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public bridge synthetic android.view.View d(com.yunke.home.view.flow.FlowLayout p1, int p2, Object p3)
    {
        return this.i(p1, p2, ((String) p3));
    }

    public android.view.View i(com.yunke.home.view.flow.FlowLayout p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment v1_1 = this.d;
        android.content.Context v3_1 = v1_1.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        return new com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment$FilterLabelView(v1_1, v3_1, p4);
    }
}
