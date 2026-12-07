package com.yunke.helper.ui.materialHome;
public final class MaterialLabelSettingActivity$onItemChildClickListener$1$1 implements com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity a;
    final synthetic int b;

    MaterialLabelSettingActivity$onItemChildClickListener$1$1(com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel v0_1 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.L(this.a);
        String v1_5 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_5 = 0;
        }
        String v1_3 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v1_5.getData().get(this.b)).getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "mAdapter.data[position].id");
        v0_1.j(v1_3);
        return;
    }

    public void b()
    {
        return;
    }
}
