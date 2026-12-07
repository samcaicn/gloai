package com.yunke.yunxiaozhi.ui;
 class LoginActivity$5 implements com.yunke.yunxiaozhi.data.ApiClient$JsonCallback {
    final synthetic com.yunke.yunxiaozhi.ui.LoginActivity this$0;

    LoginActivity$5(com.yunke.yunxiaozhi.ui.LoginActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onError(String p2)
    {
        com.yunke.yunxiaozhi.ui.LoginActivity.access$100(this.this$0).set(0);
        com.yunke.yunxiaozhi.ui.LoginActivity.access$200(this.this$0).setEnabled(1);
        com.yunke.yunxiaozhi.ui.LoginActivity v2_1 = this.this$0;
        com.yunke.yunxiaozhi.common.XzLog.toast(v2_1, v2_1.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
        return;
    }

    public void onSuccess(org.json.JSONObject p3)
    {
        com.yunke.yunxiaozhi.ui.LoginActivity.access$100(this.this$0).set(0);
        if (!"10000".equals(p3.optString("code"))) {
            com.yunke.yunxiaozhi.ui.LoginActivity.access$200(this.this$0).setEnabled(1);
            com.yunke.yunxiaozhi.ui.LoginActivity v0_4 = this.this$0;
            com.yunke.yunxiaozhi.common.XzLog.toast(v0_4, com.yunke.yunxiaozhi.ui.LoginUiHelper.optMessage(p3, v0_4.getString(com.yunke.yunxiaozhi.R$string.login_net_bad)));
        } else {
            String v3_2 = this.this$0;
            com.yunke.yunxiaozhi.common.XzLog.toast(v3_2, v3_2.getString(com.yunke.yunxiaozhi.R$string.login_code_sent));
            com.yunke.yunxiaozhi.ui.LoginActivity.access$1000(this.this$0);
        }
        return;
    }
}
