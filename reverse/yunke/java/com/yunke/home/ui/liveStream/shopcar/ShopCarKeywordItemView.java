package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarKeywordItemView extends androidx.constraintlayout.widget.ConstraintLayout {
    public final j4.a a;

    public ShopCarKeywordItemView(android.content.Context p2, String p3, j4.a p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onDelClick");
        super(p2);
        super.a = p4;
        android.widget.ImageView v2_1 = com.yunke.home.databinding.ItemShopcarChildKeywordBinding.inflate(android.view.LayoutInflater.from(p2), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "inflate(...)");
        v2_1.tvTitle.setText(p3);
        v2_1.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.k(super));
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordItemView p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordItemView.b(p0, p1);
        return;
    }

    public static final void b(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordItemView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.a.invoke();
        return;
    }
}
