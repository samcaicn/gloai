package com.yunke.home.ui.goods;
public final class GoodsDetailActivity$MainPicAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    public final java.util.List a;
    public final j4.p b;

    public GoodsDetailActivity$MainPicAdapter(java.util.List p2, j4.p p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "urls");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bind");
        this.a = p2;
        this.b = p3;
        return;
    }

    public void e(com.yunke.home.ui.goods.GoodsDetailActivity$MainPicAdapter$Holder p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        j4.p v0_1 = this.b;
        android.widget.ImageView v2_1 = p2.a();
        String v1_1 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.e0(this.a, p3));
        if (v1_1 == null) {
            v1_1 = "";
        }
        v0_1.invoke(v2_1, v1_1);
        return;
    }

    public com.yunke.home.ui.goods.GoodsDetailActivity$MainPicAdapter$Holder f(android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        android.view.View v1_3 = android.view.LayoutInflater.from(p2.getContext()).inflate(com.yunke.home.R$layout.item_goods_detail_banner, p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
        return new com.yunke.home.ui.goods.GoodsDetailActivity$MainPicAdapter$Holder(v1_3);
    }

    public int getItemCount()
    {
        return this.a.size();
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.e(((com.yunke.home.ui.goods.GoodsDetailActivity$MainPicAdapter$Holder) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.f(p1, p2);
    }
}
