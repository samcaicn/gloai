package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarKeywordAddItemView extends androidx.constraintlayout.widget.ConstraintLayout {
    public final j4.a a;

    public ShopCarKeywordAddItemView(android.content.Context p2, j4.a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onClick");
        super(p2);
        super.a = p3;
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = com.yunke.home.databinding.ItemShopcarChildKeywordAddBinding.inflate(android.view.LayoutInflater.from(p2), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "inflate(...)");
        v2_1.getRoot().setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.j(super));
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAddItemView p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAddItemView.b(p0, p1);
        return;
    }

    public static final void b(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAddItemView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.a.invoke();
        return;
    }
}
