package com.yunke.login;
 class BIndCompanyActivity$b extends com.yunke.net.a {
    final synthetic com.yunke.login.BIndCompanyActivity a;

    BIndCompanyActivity$b(com.yunke.login.BIndCompanyActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.common.utils.f.a();
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.common.utils.f.a();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p6)
    {
        com.yunke.common.utils.f.a();
        com.yunke.login.BIndCompanyActivity.T(this.a, ((com.yunke.common.net.entity.ApplyBindCompanyStatusEntity) p6.getData()).getBindCompany());
        if ((com.yunke.login.BIndCompanyActivity.Q(this.a) == null) || (com.yunke.login.BIndCompanyActivity.Q(this.a).size() <= 0)) {
            com.yunke.login.BIndCompanyActivity.S(this.a).setVisibility(8);
            com.yunke.login.BIndCompanyActivity.P(this.a).setVisibility(0);
            return;
        } else {
            android.view.View v6_12 = com.yunke.login.BIndCompanyActivity.Q(this.a).iterator();
            while (v6_12.hasNext()) {
                String v2_2 = ((com.yunke.common.net.entity.ApplyBindCompanyStatusEntity$BindCompanyBean) v6_12.next());
                if ("Pending".equals(v2_2.getProcessResult())) {
                    com.yunke.login.BIndCompanyActivity.U(this.a, v2_2);
                    this.a.v.setText("您提交的绑定企业申请正在审核");
                    com.yunke.login.BIndCompanyActivity.S(this.a).setVisibility(0);
                    com.yunke.login.BIndCompanyActivity.P(this.a).setVisibility(8);
                    break;
                }
            }
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
