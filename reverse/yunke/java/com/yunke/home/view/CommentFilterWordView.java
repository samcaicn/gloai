package com.yunke.home.view;
public final class CommentFilterWordView extends androidx.constraintlayout.widget.ConstraintLayout {
    public final android.content.Context a;
    public final com.yunke.home.view.CommentFilterWordView$a b;

    public CommentFilterWordView(android.content.Context p2, com.yunke.home.view.CommentFilterWordView$a p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mListener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        super(p2);
        super.a = p2;
        super.b = p3;
        android.widget.TextView v1_1 = com.yunke.home.databinding.ItemCommentFilterWordBinding.inflate(android.view.LayoutInflater.from(p2), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "inflate(...)");
        v1_1.tvTitle.setText(p4);
        return;
    }

    public final android.content.Context getMContext()
    {
        return this.a;
    }

    public final com.yunke.home.view.CommentFilterWordView$a getMListener()
    {
        return this.b;
    }
}
