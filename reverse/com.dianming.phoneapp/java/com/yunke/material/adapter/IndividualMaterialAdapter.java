package com.yunke.material.adapter;
public final class IndividualMaterialAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {

    public IndividualMaterialAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.material.adapter.provider.Individual.IndividualMaterialImageProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.Individual.IndividualMaterialTextProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.Individual.IndividualMaterialVideoProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.Individual.IndividualMaterialLinkProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.Individual.IndividualMaterialFileProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.Individual.IndividualMaterialEmptyProvider());
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p7, com.yunke.common.net.entity.MyIndividualMaterialEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        super.convert(p7, p8);
        if (p7.getItemViewType() != -1) {
            int v3_1;
            int v0_7 = com.yunke.material.R$id.checkbox;
            int v2 = 1;
            p7.setGone(v0_7, (p8.isShow() ^ 1));
            ((android.widget.CheckBox) p7.getView(v0_7)).setChecked(p8.isSelect());
            int v1_3 = com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE;
            if (v1_3.getType() != p8.getType()) {
                v3_1 = 0;
            } else {
                v3_1 = 1;
            }
            p7.setGone(com.yunke.material.R$id.ll_share, v3_1);
            if (v1_3.getType() != p8.getType()) {
                v2 = 0;
            }
            p7.setGone(com.yunke.material.R$id.textVIew, v2);
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.MyIndividualMaterialEntity) p2));
        return;
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        int v2_4 = ((com.yunke.common.net.entity.MyIndividualMaterialEntity) p2.get(p3)).getType();
        if ((v2_4 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT.getType()) && ((v2_4 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType()) && ((v2_4 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO.getType()) && (v2_4 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.getType())))) {
            if (v2_4 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE.getType()) {
                return -1;
            } else {
                return v2_4;
            }
        } else {
            return v2_4;
        }
    }
}
