package com.yunke.yunxiaozhi.ui;
 class LoginActivity$3 extends java.util.TimerTask {
    final synthetic com.yunke.yunxiaozhi.ui.LoginActivity this$0;

    LoginActivity$3(com.yunke.yunxiaozhi.ui.LoginActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic void lambda$run$0$com-yunke-yunxiaozhi-ui-LoginActivity$3()
    {
        if ((!this.this$0.isFinishing()) && (!this.this$0.isDestroyed())) {
            com.yunke.yunxiaozhi.ui.LoginActivity.access$410(this.this$0);
            if (com.yunke.yunxiaozhi.ui.LoginActivity.access$400(this.this$0) > 0) {
                android.widget.TextView v0_4 = com.yunke.yunxiaozhi.ui.LoginActivity.access$200(this.this$0);
                String v1_0 = this.this$0;
                Object[] v3_1 = new Object[1];
                v3_1[0] = Integer.valueOf(com.yunke.yunxiaozhi.ui.LoginActivity.access$400(this.this$0));
                v0_4.setText(v1_0.getString(com.yunke.yunxiaozhi.R$string.login_resend_countdown, v3_1));
            } else {
                com.yunke.yunxiaozhi.ui.LoginActivity.access$500(this.this$0);
            }
        }
        return;
    }

    public void run()
    {
        this.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.LoginActivity$3$$ExternalSyntheticLambda0(this));
        return;
    }
}
