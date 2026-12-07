package com.yunke.material.frag;
public final class IndividualMaterialFragment$onItemClickListener$1 implements com.chad.library.adapter.base.listener.OnItemClickListener {
    final synthetic com.yunke.material.frag.IndividualMaterialFragment a;

    IndividualMaterialFragment$onItemClickListener$1(com.yunke.material.frag.IndividualMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        com.yunke.material.adapter.IndividualMaterialAdapter v6_1 = com.yunke.material.frag.IndividualMaterialFragment.A(this.a);
        com.yunke.material.adapter.IndividualMaterialAdapter v7_1 = 0;
        if (v6_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v6_1 = 0;
        }
        com.yunke.material.adapter.IndividualMaterialAdapter v6_4 = ((com.yunke.common.net.entity.MyIndividualMaterialEntity) v6_1.getData().get(p8));
        String v2_1 = com.yunke.util.GsonUtils.a.d(v6_4);
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---当前选中--");
        v3_1.append(v2_1);
        com.yunke.util.LogUtils.a.c(v3_1.toString());
        if (v6_4.isShow()) {
            v6_4.setSelect((v6_4.isSelect() ^ 1));
            com.yunke.material.adapter.IndividualMaterialAdapter v6_7 = com.yunke.material.frag.IndividualMaterialFragment.A(this.a);
            if (v6_7 != null) {
                v7_1 = v6_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v7_1.notifyItemChanged(p8);
        }
        return;
    }
}
