package com.yunke.helper.ui.materialHome;
public final class NewMaterialGroupActivity$onClick$2 implements com.yunke.helper.dialog.MaterialLabelWheelDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.NewMaterialGroupActivity a;

    NewMaterialGroupActivity$onClick$2(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity p2)
    {
        if (p2 != null) {
            android.widget.TextView v0_0 = this.a;
            com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.S(v0_0, p2);
            android.widget.TextView v0_1 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.M(v0_0);
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.tvLabel.setText(p2.b());
        }
        return;
    }
}
