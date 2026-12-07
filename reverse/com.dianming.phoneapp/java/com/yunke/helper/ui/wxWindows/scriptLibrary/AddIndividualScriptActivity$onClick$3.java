package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddIndividualScriptActivity$onClick$3 implements com.yunke.helper.dialog.MaterialLabelWheelDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity a;

    AddIndividualScriptActivity$onClick$3(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity p3)
    {
        if (p3 != null) {
            android.widget.TextView v0_0 = this.a;
            com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.Q(v0_0, Integer.parseInt(p3.a()));
            android.widget.TextView v0_2 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.L(v0_0);
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.tvLabel.setText(p3.b());
        }
        return;
    }
}
