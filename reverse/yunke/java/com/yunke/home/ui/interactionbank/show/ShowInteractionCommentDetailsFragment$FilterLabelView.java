package com.yunke.home.ui.interactionbank.show;
public final class ShowInteractionCommentDetailsFragment$FilterLabelView extends androidx.constraintlayout.widget.ConstraintLayout {
    public final synthetic com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment a;

    public ShowInteractionCommentDetailsFragment$FilterLabelView(com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment p2, android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        this.a = p2;
        super(p3);
        android.widget.ImageView v1_1 = com.yunke.home.databinding.ItemCommentFilterWordBinding.inflate(android.view.LayoutInflater.from(super.getContext()), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "inflate(...)");
        v1_1.tvTitle.setText(p4);
        v1_1.tvTitle.setTextColor(android.graphics.Color.parseColor("#FF1677FF"));
        v1_1.clItem.setBackgroundResource(com.yunke.home.R$drawable.shape_tiktok_filter_word_card_seleced);
        android.widget.ImageView v1_2 = v1_1.ivClose;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "ivClose");
        x.c.e(v1_2);
        return;
    }
}
