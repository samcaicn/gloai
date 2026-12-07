package com.yunke.material.frag;
public final class IndividualMaterialFragment$bindLiveData$3$1 extends com.zhy.view.flowlayout.b {
    final synthetic com.yunke.material.frag.IndividualMaterialFragment d;

    IndividualMaterialFragment$bindLiveData$3$1(com.yunke.material.frag.IndividualMaterialFragment p1, java.util.List p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public bridge synthetic android.view.View d(com.zhy.view.flowlayout.FlowLayout p1, int p2, Object p3)
    {
        return this.k(p1, p2, ((com.yunke.common.net.entity.MaterialLabelEntity) p3));
    }

    public void f(int p6, android.view.View p7)
    {
        com.yunke.material.vm.IndividualMaterialViewModel v7_5 = com.yunke.material.frag.IndividualMaterialFragment.B(this.d);
        com.yunke.material.adapter.MaterialLabelAdapter v1 = 0;
        if (v7_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v7_5 = 0;
        }
        com.yunke.material.vm.IndividualMaterialViewModel v7_1 = v7_5.getData().iterator();
        while (v7_1.hasNext()) {
            com.yunke.material.adapter.MaterialLabelAdapter v2_10 = ((com.yunke.common.net.entity.MaterialLabelEntity) v7_1.next());
            int v3_0 = v2_10.getId();
            String v4_1 = com.yunke.material.frag.IndividualMaterialFragment.B(this.d);
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
                v4_1 = 0;
            }
            if (!v3_0.equals(((com.yunke.common.net.entity.MaterialLabelEntity) v4_1.getData().get(p6)).getId())) {
                v2_10.setSelected(0);
            } else {
                v2_10.setSelected((v2_10.isSelected() ^ 1));
            }
        }
        com.yunke.material.vm.IndividualMaterialViewModel v7_3 = com.yunke.material.frag.IndividualMaterialFragment.C(this.d);
        if (v7_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelFlowAdapter");
            v7_3 = 0;
        }
        v7_3.e();
        com.yunke.material.vm.IndividualMaterialViewModel v7_7 = com.yunke.material.frag.IndividualMaterialFragment.D(this.d);
        com.yunke.material.adapter.MaterialLabelAdapter v2_2 = com.yunke.material.frag.IndividualMaterialFragment.B(this.d);
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v2_2 = 0;
        }
        String v6_1;
        if (!((com.yunke.common.net.entity.MaterialLabelEntity) v2_2.getData().get(p6)).isSelected()) {
            v6_1 = "";
        } else {
            com.yunke.material.adapter.MaterialLabelAdapter v2_8 = com.yunke.material.frag.IndividualMaterialFragment.B(this.d);
            if (v2_8 != null) {
                v1 = v2_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            }
            v6_1 = ((com.yunke.common.net.entity.MaterialLabelEntity) v1.getData().get(p6)).getId();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "if (mLabelAdapter.data[p…data[position].id else \"\"");
        v7_7.h(v6_1);
        return;
    }

    public android.view.View k(com.zhy.view.flowlayout.FlowLayout p2, int p3, com.yunke.common.net.entity.MaterialLabelEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "publishLableEntity");
        android.view.View v2_1 = android.view.LayoutInflater.from(this.d.getContext()).inflate(com.yunke.material.R$layout.item_material_lable_flow_card, 0);
        String v3_3 = ((android.widget.CheckedTextView) v2_1.findViewById(com.yunke.material.R$id.tv_name));
        v3_3.setText(p4.getContent());
        v3_3.setChecked(p4.isSelected());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "rl");
        return v2_1;
    }
}
