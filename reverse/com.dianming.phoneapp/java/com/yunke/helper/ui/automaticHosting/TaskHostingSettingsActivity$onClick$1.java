package com.yunke.helper.ui.automaticHosting;
public final class TaskHostingSettingsActivity$onClick$1 implements com.yunke.helper.dialog.PassWordSettingDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity a;

    TaskHostingSettingsActivity$onClick$1(com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.M(this.a, "");
        android.widget.RadioButton v0_1 = com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.J(this.a);
        int v1_1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.notPasswordRadio.setChecked(1);
        android.widget.RadioButton v0_4 = com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.J(this.a);
        if (v0_4 != null) {
            v1_1 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.havePasswordRadio.setChecked(0);
        return;
    }

    public void b(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "password");
        com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity v0_8 = com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.J(this.a);
        int v1_0 = 0;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.notPasswordRadio.setChecked(android.text.TextUtils.isEmpty(p5));
        com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity v0_3 = com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.J(this.a);
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.havePasswordRadio.setChecked((android.text.TextUtils.isEmpty(p5) ^ 1));
        if (!android.text.TextUtils.isEmpty(p5)) {
            com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.M(this.a, p5);
        }
        return;
    }
}
