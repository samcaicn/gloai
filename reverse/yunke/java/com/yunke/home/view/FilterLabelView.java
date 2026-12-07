package com.yunke.home.view;
public final class FilterLabelView extends androidx.constraintlayout.widget.ConstraintLayout {
    public final com.yunke.home.view.FilterLabelView$a a;

    public FilterLabelView(android.content.Context p2, com.yunke.home.view.FilterLabelView$a p3, com.yunke.home.model.vo.ChooseLabelVO p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mListener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        super(p2);
        super.a = p3;
        com.yunke.home.view.h v3_1 = com.yunke.home.databinding.ItemCommentFilterWordBinding.inflate(android.view.LayoutInflater.from(p2), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "inflate(...)");
        v3_1.tvTitle.setText(p4.getName());
        v3_1.tvTitle.setTextColor(android.graphics.Color.parseColor("#FF1677FF"));
        v3_1.clItem.setBackground(p2.getDrawable(com.yunke.home.R$drawable.shape_tiktok_filter_word_card_seleced));
        android.widget.ImageView v2_2 = v3_1.ivClose;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "ivClose");
        x.c.r(v2_2);
        v3_1.ivClose.setOnClickListener(new com.yunke.home.view.h(super));
        return;
    }

    public static synthetic void a(com.yunke.home.view.FilterLabelView p0, android.view.View p1)
    {
        com.yunke.home.view.FilterLabelView.b(p0, p1);
        return;
    }

    public static final void b(com.yunke.home.view.FilterLabelView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.a.onDelete();
        return;
    }

    public final com.yunke.home.view.FilterLabelView$a getMListener()
    {
        return this.a;
    }
}
