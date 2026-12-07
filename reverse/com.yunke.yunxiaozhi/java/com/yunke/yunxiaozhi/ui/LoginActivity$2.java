package com.yunke.yunxiaozhi.ui;
 class LoginActivity$2 implements com.yunke.yunxiaozhi.data.ApiClient$JsonCallback {
    final synthetic com.yunke.yunxiaozhi.ui.LoginActivity this$0;
    final synthetic String val$phone;

    LoginActivity$2(com.yunke.yunxiaozhi.ui.LoginActivity p1, String p2)
    {
        this.this$0 = p1;
        this.val$phone = p2;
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

    public void onSuccess(org.json.JSONObject p5)
    {
        String v0_1 = com.yunke.yunxiaozhi.ui.LoginUiHelper.optMessage(p5, "");
        if ((!v0_1.contains("用户未注册")) && ((!v0_1.contains("用户不存在")) && (!v0_1.contains("账号未注册")))) {
            if (("10000".equals(p5.optString("code"))) || (android.text.TextUtils.isEmpty(v0_1))) {
                com.yunke.yunxiaozhi.ui.LoginActivity.access$300(this.this$0, this.val$phone);
            } else {
                com.yunke.yunxiaozhi.ui.LoginActivity.access$100(this.this$0).set(0);
                com.yunke.yunxiaozhi.ui.LoginActivity.access$200(this.this$0).setEnabled(1);
                com.yunke.yunxiaozhi.common.XzLog.toast(this.this$0, v0_1);
            }
        } else {
            com.yunke.yunxiaozhi.ui.LoginActivity.access$100(this.this$0).set(0);
            com.yunke.yunxiaozhi.ui.LoginActivity.access$200(this.this$0).setEnabled(1);
            com.yunke.yunxiaozhi.ui.LoginSessionExecutor.showUnregisteredDialog(this.this$0);
        }
        return;
    }
}
