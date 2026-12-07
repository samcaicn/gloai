package com.yunke.material.frag;
public final class IndividualMaterialFragment$onItemChildClickListener$1$onItemChildClick$2$onDelete$1 implements com.yunke.material.dialog.IndividualMaterialDeleteDialog$OnClickListener {
    final synthetic com.yunke.material.frag.IndividualMaterialFragment a;
    final synthetic int b;

    IndividualMaterialFragment$onItemChildClickListener$1$onItemChildClick$2$onDelete$1(com.yunke.material.frag.IndividualMaterialFragment p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onClick()
    {
        com.yunke.material.frag.IndividualMaterialFragment v0 = this.a;
        java.util.List v1_4 = com.yunke.material.frag.IndividualMaterialFragment.A(v0);
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_4 = 0;
        }
        java.util.List v1_2 = ((com.yunke.common.net.entity.MyIndividualMaterialEntity) v1_4.getData().get(this.b)).getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mAdapter.data[position].id");
        com.yunke.material.frag.IndividualMaterialFragment.K(v0, kotlin.collections.CollectionsKt.listOf(v1_2), this.b, 0, 4, 0);
        return;
    }
}
