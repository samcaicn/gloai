package com.yunke.material.adapter.provider;
public final class MarketingMaterialImageProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public MarketingMaterialImageProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.common.net.entity.material.MaterialEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        com.yunke.common.view.NineGridImageView v2_2 = ((com.yunke.common.view.NineGridImageView) p2.getView(com.yunke.material.R$id.image));
        v2_2.setAdapter(new com.yunke.material.adapter.provider.MarketingMaterialImageProvider$convert$1(v2_2, p3));
        v2_2.setImagesData(p3.getPics());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.material.MaterialEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType();
    }

    public int getLayoutId()
    {
        return com.yunke.material.R$layout.item_material_image_provider;
    }
}
