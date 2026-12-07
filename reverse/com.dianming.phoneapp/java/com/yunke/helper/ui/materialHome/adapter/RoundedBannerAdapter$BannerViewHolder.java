package com.yunke.helper.ui.materialHome.adapter;
public final class RoundedBannerAdapter$BannerViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private final android.widget.ImageView a;
    final synthetic com.yunke.helper.ui.materialHome.adapter.RoundedBannerAdapter b;

    public RoundedBannerAdapter$BannerViewHolder(com.yunke.helper.ui.materialHome.adapter.RoundedBannerAdapter p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "itemView");
        this.b = p2;
        super(p3);
        android.widget.ImageView v2_2 = p3.findViewById(2131363584);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "itemView.findViewById(R.id.iv_image)");
        super.a = ((android.widget.ImageView) v2_2);
        return;
    }

    public final android.widget.ImageView a()
    {
        return this.a;
    }
}
