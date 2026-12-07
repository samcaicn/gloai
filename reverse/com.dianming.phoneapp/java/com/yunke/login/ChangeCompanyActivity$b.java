package com.yunke.login;
 class ChangeCompanyActivity$b extends com.yunke.net.a {
    final synthetic com.yunke.login.ChangeCompanyActivity a;

    ChangeCompanyActivity$b(com.yunke.login.ChangeCompanyActivity p1)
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

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        com.yunke.common.utils.f.a();
        com.yunke.login.ChangeCompanyActivity.T(this.a, ((com.yunke.common.net.entity.ApplyBindCompanyStatusEntity) p4.getData()).getCreateCompany());
        if (com.yunke.login.ChangeCompanyActivity.Q(this.a) == null) {
            com.yunke.login.ChangeCompanyActivity.S(this.a).setVisibility(8);
            com.yunke.login.ChangeCompanyActivity.P(this.a).setVisibility(0);
            return;
        } else {
            if (!"Pass".equals(com.yunke.login.ChangeCompanyActivity.Q(this.a).getProcessResult())) {
                if (!"Pending".equals(com.yunke.login.ChangeCompanyActivity.Q(this.a).getProcessResult())) {
                    if (!"Refuse".equals(com.yunke.login.ChangeCompanyActivity.Q(this.a).getProcessResult())) {
                        com.yunke.login.ChangeCompanyActivity.S(this.a).setVisibility(8);
                        com.yunke.login.ChangeCompanyActivity.P(this.a).setVisibility(0);
                        return;
                    } else {
                        com.yunke.common.utils.t.e("申请被拒绝！");
                        com.yunke.login.ChangeCompanyActivity.S(this.a).setVisibility(8);
                        com.yunke.login.ChangeCompanyActivity.P(this.a).setVisibility(0);
                        return;
                    }
                } else {
                    this.a.v.setText("您提交的开通企业申请正在审核");
                    com.yunke.login.ChangeCompanyActivity.S(this.a).setVisibility(0);
                    com.yunke.login.ChangeCompanyActivity.P(this.a).setVisibility(8);
                    return;
                }
            } else {
                com.yunke.common.utils.t.e("申请通过！");
                this.a.finish();
                return;
            }
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
