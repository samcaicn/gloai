package com.yunke.helper.ui;
 class ApplyObtainCashActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.ApplyObtainCashActivity a;

    ApplyObtainCashActivity$1(com.yunke.helper.ui.ApplyObtainCashActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if ((p4 != null) && (p4.getData() != null)) {
            int v0_4;
            com.yunke.helper.ui.ApplyObtainCashActivity.L(this.a, (((float) ((com.yunke.common.net.entity.WalletEntity) p4.getData()).getBalance()) / 1120403456));
            android.widget.TextView v4_4 = com.yunke.helper.ui.ApplyObtainCashActivity.K(this.a);
            if (com.yunke.helper.ui.ApplyObtainCashActivity.J(this.a) <= 0) {
                v0_4 = 4;
            } else {
                v0_4 = 0;
            }
            v4_4.setVisibility(v0_4);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
