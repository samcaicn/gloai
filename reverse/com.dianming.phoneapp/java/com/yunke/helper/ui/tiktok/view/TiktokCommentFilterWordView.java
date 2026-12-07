package com.yunke.helper.ui.tiktok.view;
public final class TiktokCommentFilterWordView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int c = 8;
    private final android.content.Context a;
    private final com.yunke.helper.ui.tiktok.view.TiktokCommentFilterWordView$OnViewClickListener b;

    static TiktokCommentFilterWordView()
    {
        return;
    }

    public TiktokCommentFilterWordView(android.content.Context p2, com.yunke.helper.ui.tiktok.view.TiktokCommentFilterWordView$OnViewClickListener p3, com.yunke.repository.db.table.TokerTiktokLabelModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mListener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        super(p2);
        super.a = p2;
        super.b = p3;
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = com.yunke.helper.ui.databinding.ItemCommentFilterWordBinding.inflate(android.view.LayoutInflater.from(p2), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "inflate(LayoutInflater.from(mContext), this, true)");
        v3_2.tvTitle.setText(p4.getName());
        v3_2.tvTitle.setTextColor(android.graphics.Color.parseColor("#FF1677FF"));
        v3_2.clItem.setBackground(p2.getDrawable(2131233124));
        return;
    }

    public final android.content.Context getMContext()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.tiktok.view.TiktokCommentFilterWordView$OnViewClickListener getMListener()
    {
        return this.b;
    }
}
