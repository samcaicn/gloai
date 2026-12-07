package com.yunke.material.adapter.provider.Individual;
public final class IndividualMaterialFileProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public IndividualMaterialFileProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.common.net.entity.MyIndividualMaterialEntity p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        String v1_3 = p10.getRemark();
        String v2_1 = "";
        if (v1_3 == null) {
            v1_3 = "";
        }
        p9.setText(com.yunke.material.R$id.tv_content, v1_3);
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE == com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p10.getType())) {
            android.widget.ImageView v9_2 = ((android.widget.ImageView) p9.getView(com.yunke.material.R$id.iv_link));
            if (!android.text.TextUtils.isEmpty(p10.getContent())) {
                String v0_6 = p10.getContent();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "item.content");
                if (!kotlin.text.StringsKt.endsWith$default(v0_6, ".", 0, 2, 0)) {
                    String v0_8 = p10.getContent();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "item.content");
                    String v2_0 = p10.getContent();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "item.content");
                    v2_1 = v0_8.substring((kotlin.text.StringsKt.lastIndexOf$default(v2_0, ".", 0, 0, 6, 0) + 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "this as java.lang.String).substring(startIndex)");
                }
            }
            int v10_6;
            int v10_5 = com.yunke.material.MaterialFileEnum.c.a(v2_1);
            if (v10_5 == 0) {
                v10_6 = com.yunke.material.R$drawable.icon_unknown;
            } else {
                v10_6 = v10_5.intValue();
            }
            v9_2.setImageResource(v10_6);
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.MyIndividualMaterialEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE.getType();
    }

    public int getLayoutId()
    {
        return com.yunke.material.R$layout.item_individual_material_file_provider;
    }
}
