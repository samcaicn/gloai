package com.yunke.yunxiaozhi.ui;
 class ForgetPasswordActivity$4 implements com.yunke.yunxiaozhi.data.ApiClient$JsonCallback {
    final synthetic com.yunke.yunxiaozhi.ui.ForgetPasswordActivity this$0;
    final synthetic String val$code;

    ForgetPasswordActivity$4(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p1, String p2)
    {
        this.this$0 = p1;
        this.val$code = p2;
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
            com.yunke.yunxiaozhi.common.XzLog.toast(v0_1, com.yunke.yunxiaozhi.ui.LoginUiHelper.optMessage(p3, v0_1.getString(com.yunke.yunxiaozhi.R$string.forget_code_invalid)));
        } else {
            com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$602(this.this$0, this.val$code);
            com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$700(this.this$0);
            com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$500(this.this$0, 3);
        }
        return;
    }
}
