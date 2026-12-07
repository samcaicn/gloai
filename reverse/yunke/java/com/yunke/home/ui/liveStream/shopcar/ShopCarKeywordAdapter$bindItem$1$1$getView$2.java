package com.yunke.home.ui.liveStream.shopcar;
final class ShopCarKeywordAdapter$bindItem$1$1$getView$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.api.studio.model.ShopCarKeywordVO $item;
    final synthetic String $model;
    final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder $viewHolder;

    public ShopCarKeywordAdapter$bindItem$1$1$getView$2(com.yunke.api.studio.model.ShopCarKeywordVO p1, String p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        this.$item = p1;
        this.$model = p2;
        this.$viewHolder = p3;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        this.$item.getKeywords().remove(this.$model);
        ((com.yunke.home.databinding.ItemShopCarKeywordBinding) this.$viewHolder.a()).tvCommentWords.getAdapter().e();
        return;
    }
}
