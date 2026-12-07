package com.yunke.yunxiaozhi.ui;
 class ForgetPasswordActivity$6 extends java.util.TimerTask {
    final synthetic com.yunke.yunxiaozhi.ui.ForgetPasswordActivity this$0;

    ForgetPasswordActivity$6(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic void lambda$run$0$com-yunke-yunxiaozhi-ui-ForgetPasswordActivity$6()
    {
        if ((!this.this$0.isFinishing()) && (!this.this$0.isDestroyed())) {
            com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$810(this.this$0);
            if (com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$800(this.this$0) > 0) {
                com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$900(this.this$0);
            } else {
                com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$700(this.this$0);
            }
        }
        return;
    }

    public void run()
    {
        this.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$6$$ExternalSyntheticLambda0(this));
        return;
    }
}
