package com.yunke.material.adapter.provider.Individual;
public final class IndividualMaterialEmptyProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final com.yunke.material.adapter.provider.Individual.IndividualMaterialEmptyProvider$Companion a = None;
    public static final int b = 255;

    static IndividualMaterialEmptyProvider()
    {
        com.yunke.material.adapter.provider.Individual.IndividualMaterialEmptyProvider.a = new com.yunke.material.adapter.provider.Individual.IndividualMaterialEmptyProvider$Companion(0);
        return;
    }

    public IndividualMaterialEmptyProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.common.net.entity.MyIndividualMaterialEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.MyIndividualMaterialEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return -1;
    }

    public int getLayoutId()
    {
        return com.yunke.material.R$layout.item_individual_material_empty_provider;
    }
}
