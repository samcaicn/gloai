package com.yunke.material;
 class PublishMaterialActivity$e extends com.zhy.view.flowlayout.b {
    final synthetic com.yunke.material.PublishMaterialActivity d;

    PublishMaterialActivity$e(com.yunke.material.PublishMaterialActivity p1, java.util.List p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public bridge synthetic android.view.View d(com.zhy.view.flowlayout.FlowLayout p1, int p2, Object p3)
    {
        return this.k(p1, p2, ((com.yunke.common.net.entity.PublishLabelGroupEntity) p3));
    }

    public android.view.View k(com.zhy.view.flowlayout.FlowLayout p2, int p3, com.yunke.common.net.entity.PublishLabelGroupEntity p4)
    {
        android.view.View v2_2 = android.view.LayoutInflater.from(this.d).inflate(com.yunke.helper.material.R$layout.item_material_lable_individual_flow, 0);
        android.widget.CheckedTextView v3_0 = ((android.widget.CheckedTextView) v2_2.findViewById(com.yunke.helper.material.R$id.tv_name));
        v3_0.setText(p4.getContent());
        v3_0.setChecked(p4.isSelected());
        return v2_2;
    }
}
