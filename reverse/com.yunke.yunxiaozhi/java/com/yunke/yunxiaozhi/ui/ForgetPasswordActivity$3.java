package com.yunke.yunxiaozhi.ui;
 class ForgetPasswordActivity$3 implements com.yunke.yunxiaozhi.data.ApiClient$JsonCallback {
    final synthetic com.yunke.yunxiaozhi.ui.ForgetPasswordActivity this$0;
    final synthetic boolean val$advanceToCodeStep;
    final synthetic String val$phone;

    ForgetPasswordActivity$3(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p1, String p2, boolean p3)
    {
        this.this$0 = p1;
        this.val$phone = p2;
        this.val$advanceToCodeStep = p3;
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
            int v0_1 = this.this$0;
            com.yunke.yunxiaozhi.common.XzLog.toast(v0_1, com.yunke.yunxiaozhi.ui.LoginUiHelper.optMessage(p3, v0_1.getString(com.yunke.yunxiaozhi.R$string.login_net_bad)));
        } else {
            com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$302(this.this$0, this.val$phone);
            com.yunke.yunxiaozhi.ui.ForgetPasswordActivity v3_3 = this.this$0;
            com.yunke.yunxiaozhi.common.XzLog.toast(v3_3, v3_3.getString(com.yunke.yunxiaozhi.R$string.login_code_sent));
            com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$400(this.this$0);
            if (this.val$advanceToCodeStep) {
                com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$500(this.this$0, 2);
            }
        }
        return;
    }
}
