package com.yunke.helper.ui.login.adapter;
 class LoginListEnterpriseAdapter$2 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter$ViewHolder a;
    final synthetic com.yunke.common.net.entity.CompanyConfigEntity b;
    final synthetic com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter c;

    LoginListEnterpriseAdapter$2(com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter p1, com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter$ViewHolder p2, com.yunke.common.net.entity.CompanyConfigEntity p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void onClick(android.view.View p2)
    {
        com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter v2_1 = this.a.a;
        v2_1.setChecked((v2_1.isChecked() ^ 1));
        this.b.setmTemp(this.a.a.isChecked());
        if (this.a.a.isChecked()) {
            this.c.c(this.a.c.getText().toString());
        }
        return;
    }
}
