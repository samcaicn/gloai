package com.yunke.home.ui.liveStream.shopcar;
final class ShopCarKeywordAdapter$bindItem$1$1$getView$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder $viewHolder;
    final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter this$0;

    public ShopCarKeywordAdapter$bindItem$1$1$getView$1(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2)
    {
        this.this$0 = p1;
        this.$viewHolder = p2;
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
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a("onAddKeywordClick", v1_1);
        com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter.w(this.this$0).invoke(Integer.valueOf(this.$viewHolder.getBindingAdapterPosition()));
        return;
    }
}
