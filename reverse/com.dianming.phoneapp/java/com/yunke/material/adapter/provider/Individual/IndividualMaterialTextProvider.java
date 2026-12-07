package com.yunke.material.adapter.provider.Individual;
public final class IndividualMaterialTextProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public IndividualMaterialTextProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.common.net.entity.MyIndividualMaterialEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        p2.setText(com.yunke.material.R$id.tv_content, p3.getContent());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.MyIndividualMaterialEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT.getType();
    }

    public int getLayoutId()
    {
        return com.yunke.material.R$layout.item_individual_material_text_provider;
    }
}
