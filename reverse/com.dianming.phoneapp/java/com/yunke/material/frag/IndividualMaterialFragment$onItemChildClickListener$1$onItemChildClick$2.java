package com.yunke.material.frag;
public final class IndividualMaterialFragment$onItemChildClickListener$1$onItemChildClick$2 implements com.yunke.material.dialog.IndividualMaterialMoreDialog$OnClickListener {
    final synthetic com.yunke.material.frag.IndividualMaterialFragment a;
    final synthetic int b;

    IndividualMaterialFragment$onItemChildClickListener$1$onItemChildClick$2(com.yunke.material.frag.IndividualMaterialFragment p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = com.yunke.material.frag.IndividualMaterialFragment.A(this.a);
        String v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = v0_4.getData().iterator();
        while (v0_1.hasNext()) {
            ((com.yunke.common.net.entity.MyIndividualMaterialEntity) v0_1.next()).setShow(1);
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = com.yunke.material.frag.IndividualMaterialFragment.A(this.a);
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.notifyDataSetChanged();
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = com.yunke.material.frag.IndividualMaterialFragment.x(this.a);
        if (v0_6 != null) {
            v2 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.moreDown.setVisibility(0);
        return;
    }

    public void onDelete()
    {
        com.lxj.xpopup.core.BasePopupView v0_3 = new com.lxj.xpopup.XPopup$Builder(this.a.getContext()).Z(1);
        com.yunke.material.frag.IndividualMaterialFragment$onItemChildClickListener$1$onItemChildClick$2$onDelete$1 v2_0 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext()");
        v0_3.r(new com.yunke.material.dialog.IndividualMaterialDeleteDialog(v2_0).a0(new com.yunke.material.frag.IndividualMaterialFragment$onItemChildClickListener$1$onItemChildClick$2$onDelete$1(this.a, this.b))).P();
        return;
    }
}
