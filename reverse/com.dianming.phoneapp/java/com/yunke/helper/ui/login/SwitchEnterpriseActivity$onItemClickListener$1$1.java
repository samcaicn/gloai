package com.yunke.helper.ui.login;
public final class SwitchEnterpriseActivity$onItemClickListener$1$1 implements com.yunke.helper.dialog.DeleteDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.login.SwitchEnterpriseActivity a;
    final synthetic int b;

    SwitchEnterpriseActivity$onItemClickListener$1$1(com.yunke.helper.ui.login.SwitchEnterpriseActivity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        com.yunke.common.util.a.a(this.a, "切换中...");
        com.yunke.helper.ui.login.SwitchEnterpriseActivity v0_1 = this.a;
        com.yunke.common.net.entity.CompanyConfigEntity v1_4 = com.yunke.helper.ui.login.SwitchEnterpriseActivity.L(v0_1);
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_4 = 0;
        }
        com.yunke.helper.ui.login.SwitchEnterpriseActivity.Q(v0_1, ((com.yunke.common.net.entity.CompanyConfigEntity) v1_4.getData().get(this.b)));
        return;
    }

    public void b()
    {
        java.util.Iterator v0_2 = com.yunke.helper.ui.login.SwitchEnterpriseActivity.L(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        java.util.Iterator v0_1 = v0_2.getData().iterator();
        while (v0_1.hasNext()) {
            ((com.yunke.common.net.entity.CompanyConfigEntity) v0_1.next()).setChecked(0);
            android.widget.CheckBox v3_4 = com.yunke.helper.ui.login.SwitchEnterpriseActivity.L(this.a);
            if (v3_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_4 = 0;
            }
            v3_4.notifyDataSetChanged();
            android.widget.CheckBox v3_6 = com.yunke.helper.ui.login.SwitchEnterpriseActivity.K(this.a);
            if (v3_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_6 = 0;
            }
            v3_6.checkbox.setChecked(1);
        }
        return;
    }
}
