package com.yunke.yunxiaozhi.ui;
 class LoginActivity$1 implements com.yunke.yunxiaozhi.widget.PrivacyAgreementDialog$OnDecisionListener {
    final synthetic com.yunke.yunxiaozhi.ui.LoginActivity this$0;
    final synthetic Runnable val$onAgreed;

    LoginActivity$1(com.yunke.yunxiaozhi.ui.LoginActivity p1, Runnable p2)
    {
        this.this$0 = p1;
        this.val$onAgreed = p2;
        return;
    }

    public void onAgree()
    {
        com.yunke.yunxiaozhi.data.AuthStore.setPrivacyAgreed(this.this$0, 1);
        com.yunke.yunxiaozhi.ui.LoginActivity.access$000(this.this$0, 1);
        Runnable v0_2 = this.val$onAgreed;
        if (v0_2 != null) {
            v0_2.run();
        }
        return;
    }

    public void onDisagree()
    {
        com.yunke.yunxiaozhi.ui.LoginActivity.access$000(this.this$0, 0);
        if (this.val$onAgreed != null) {
            com.yunke.yunxiaozhi.ui.LoginActivity v0_2 = this.this$0;
            com.yunke.yunxiaozhi.common.XzLog.toast(v0_2, v0_2.getString(com.yunke.yunxiaozhi.R$string.login_agreement_required));
        }
        return;
    }
}
