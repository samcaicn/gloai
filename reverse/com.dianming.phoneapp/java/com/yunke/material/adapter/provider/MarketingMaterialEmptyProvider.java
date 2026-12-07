package com.yunke.material.adapter.provider;
public final class MarketingMaterialEmptyProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final com.yunke.material.adapter.provider.MarketingMaterialEmptyProvider$Companion a = None;
    public static final int b = 255;

    static MarketingMaterialEmptyProvider()
    {
        com.yunke.material.adapter.provider.MarketingMaterialEmptyProvider.a = new com.yunke.material.adapter.provider.MarketingMaterialEmptyProvider$Companion(0);
        return;
    }

    public MarketingMaterialEmptyProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.common.net.entity.material.MaterialEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.material.MaterialEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return -1;
    }

    public int getLayoutId()
    {
        return com.yunke.material.R$layout.item_material_empty_provider;
    }
}
