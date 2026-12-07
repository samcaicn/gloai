package com.yunke.material.adapter.provider.Individual;
public final class IndividualMaterialLinkProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public IndividualMaterialLinkProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p12, com.yunke.common.net.entity.MyIndividualMaterialEntity p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "item");
        String v1_1 = p13.getTitle();
        if (v1_1 == null) {
            v1_1 = "";
        }
        p12.setText(com.yunke.material.R$id.tv_content, v1_1);
        String v1_0 = p13.getRemark();
        if (v1_0 == null) {
            v1_0 = "";
        }
        String v5;
        p12.setText(com.yunke.material.R$id.tv_desc, v1_0);
        android.content.Context v4 = this.getContext();
        int v13_1 = p13.getImagePath();
        if (v13_1 != 0) {
            v5 = v13_1;
        } else {
            v5 = "";
        }
        com.yunke.common.util.GlideUtils.z(com.yunke.common.util.GlideUtils.a, v4, v5, ((android.widget.ImageView) p12.getView(com.yunke.material.R$id.iv_link)), 1084227584, 0, 16, 0);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.MyIndividualMaterialEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.getType();
    }

    public int getLayoutId()
    {
        return com.yunke.material.R$layout.item_individual_material_link_provider;
    }
}
