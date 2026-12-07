package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarKeywordAdapter$bindItem$1$1 extends com.yunke.home.view.flow.a {
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder d;
    public final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter e;
    public final synthetic com.yunke.api.studio.model.ShopCarKeywordVO f;

    public ShopCarKeywordAdapter$bindItem$1$1(com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter p2, com.yunke.api.studio.model.ShopCarKeywordVO p3, java.util.List p4)
    {
        this.d = p1;
        this.e = p2;
        this.f = p3;
        super(p4);
        return;
    }

    public int a()
    {
        return super.a();
    }

    public bridge synthetic android.view.View d(com.yunke.home.view.flow.FlowLayout p1, int p2, Object p3)
    {
        return this.i(p1, p2, ((String) p3));
    }

    public android.view.View i(com.yunke.home.view.flow.FlowLayout p3, int p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "model");
        if (p4 != null) {
            android.content.Context v0_0 = ((com.yunke.home.databinding.ItemShopCarKeywordBinding) this.d.a()).tvCommentWords.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "getContext(...)");
            return new com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordItemView(v0_0, p5, new com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter$bindItem$1$1$getView$2(this.f, p5, this.d));
        } else {
            android.content.Context v5_5 = ((com.yunke.home.databinding.ItemShopCarKeywordBinding) this.d.a()).tvCommentWords.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "getContext(...)");
            return new com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAddItemView(v5_5, new com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter$bindItem$1$1$getView$1(this.e, this.d));
        }
    }
}
