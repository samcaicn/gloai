package com.yunke.home.ui.interactionbank.comment;
public final class ShowCommentAdapter$a extends com.yunke.home.view.flow.a {
    public final synthetic com.yunke.home.databinding.ItemShowCommenBinding d;

    public ShowCommentAdapter$a(java.util.List p1, com.yunke.home.databinding.ItemShowCommenBinding p2)
    {
        this.d = p2;
        super(p1);
        return;
    }

    public int a()
    {
        return kotlin.ranges.a.h(super.a(), 4);
    }

    public bridge synthetic android.view.View d(com.yunke.home.view.flow.FlowLayout p1, int p2, Object p3)
    {
        return this.i(p1, p2, ((String) p3));
    }

    public android.view.View i(com.yunke.home.view.flow.FlowLayout p1, int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        android.content.Context v0_3 = this.d.tvCommentWords.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getContext(...)");
        return new com.yunke.home.view.CommentFilterWordView(v0_3, new com.yunke.home.ui.interactionbank.comment.ShowCommentAdapter$a$a(), p3);
    }
}
