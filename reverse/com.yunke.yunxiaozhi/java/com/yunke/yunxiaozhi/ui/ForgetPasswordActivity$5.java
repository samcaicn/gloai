package com.yunke.yunxiaozhi.ui;
 class ForgetPasswordActivity$5 implements com.yunke.yunxiaozhi.data.ApiClient$JsonCallback {
    final synthetic com.yunke.yunxiaozhi.ui.ForgetPasswordActivity this$0;

    ForgetPasswordActivity$5(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onError(String p2)
    {
        com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$102(this.this$0, 0);
        com.yunke.yunxiaozhi.ui.ForgetPasswordActivity v2_1 = this.this$0;
        com.yunke.yunxiaozhi.common.XzLog.toast(v2_1, v2_1.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
        return;
    }

    public void onSuccess(org.json.JSONObject p3)
    {
        com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$102(this.this$0, 0);
        if (!"10000".equals(p3.optString("code"))) {
            com.yunke.yunxiaozhi.ui.ForgetPasswordActivity v0_1 = this.this$0;
            com.yunke.yunxiaozhi.common.XzLog.toast(v0_1, com.yunke.yunxiaozhi.ui.LoginUiHelper.optMessage(p3, v0_1.getString(com.yunke.yunxiaozhi.R$string.login_net_bad)));
        } else {
            String v3_2 = this.this$0;
            com.yunke.yunxiaozhi.common.XzLog.toast(v3_2, v3_2.getString(com.yunke.yunxiaozhi.R$string.forget_reset_success));
            String v3_4 = new android.content.Intent();
            v3_4.putExtra("extra_phone", com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$300(this.this$0));
            this.this$0.setResult(-1, v3_4);
            this.this$0.finish();
        }
        return;
    }
}
