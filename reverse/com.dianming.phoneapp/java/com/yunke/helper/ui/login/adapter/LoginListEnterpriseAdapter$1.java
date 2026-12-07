package com.yunke.helper.ui.login.adapter;
 class LoginListEnterpriseAdapter$1 implements android.view.View$OnClickListener {
    final synthetic com.yunke.common.net.entity.CompanyConfigEntity a;
    final synthetic com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter$ViewHolder b;
    final synthetic com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter c;

    LoginListEnterpriseAdapter$1(com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter p1, com.yunke.common.net.entity.CompanyConfigEntity p2, com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter$ViewHolder p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void onClick(android.view.View p2)
    {
        this.a.setmTemp(this.b.a.isChecked());
        if (this.b.a.isChecked()) {
            this.c.c(this.b.c.getText().toString());
        }
        return;
    }
}
