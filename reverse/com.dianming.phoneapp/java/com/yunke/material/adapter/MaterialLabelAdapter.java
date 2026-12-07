package com.yunke.material.adapter;
public final class MaterialLabelAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {

    public MaterialLabelAdapter()
    {
        super(com.yunke.material.R$layout.item_material_lable_card, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.common.net.entity.MaterialLabelEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        String v1_2 = p6.isSelected();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("------更新标签内容:");
        v2_1.append(v1_2);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        int v0_1 = com.yunke.material.R$id.tv_name;
        p5.setText(v0_1, p6.getContent());
        ((android.widget.TextView) p5.getView(v0_1)).setSelected(p6.isSelected());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.MaterialLabelEntity) p2));
        return;
    }
}
