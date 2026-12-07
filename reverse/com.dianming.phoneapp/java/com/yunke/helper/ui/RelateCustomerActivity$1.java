package com.yunke.helper.ui;
 class RelateCustomerActivity$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.RelateCustomerActivity a;

    RelateCustomerActivity$1(com.yunke.helper.ui.RelateCustomerActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.RelateCustomerActivity.K(this.a).setSelected(("1".equals(p3) ^ 1));
        com.yunke.helper.ui.RelateCustomerActivity.L(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.RelateCustomerActivity.K(this.a).setText(String.format("从第%s个微信好友开始关联", new Object[] {Integer.valueOf(com.yunke.helper.ui.RelateCustomerActivity.J(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.RelateCustomerActivity.J(this.a) <= 1) {
            com.yunke.helper.ui.RelateCustomerActivity.K(this.a).setSelected(0);
            com.yunke.helper.ui.RelateCustomerActivity.L(this.a, 1);
            com.yunke.helper.ui.RelateCustomerActivity.K(this.a).setText(String.format("从第%s个微信好友开始关联", new Object[] {Integer.valueOf(com.yunke.helper.ui.RelateCustomerActivity.J(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.RelateCustomerActivity.K(this.a).setSelected(1);
            return;
        }
    }
}
