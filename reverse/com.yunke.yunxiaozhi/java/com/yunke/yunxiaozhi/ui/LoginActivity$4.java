package com.yunke.yunxiaozhi.ui;
 class LoginActivity$4 implements com.yunke.yunxiaozhi.data.ApiClient$JsonCallback {
    final synthetic com.yunke.yunxiaozhi.ui.LoginActivity this$0;
    final synthetic String val$phone;
    final synthetic String val$secret;

    LoginActivity$4(com.yunke.yunxiaozhi.ui.LoginActivity p1, String p2, String p3)
    {
        this.this$0 = p1;
        this.val$phone = p2;
        this.val$secret = p3;
        return;
    }

    public void onError(String p2)
    {
        com.yunke.yunxiaozhi.ui.LoginActivity.access$600(this.this$0, 0);
        com.yunke.yunxiaozhi.ui.LoginActivity v2_1 = this.this$0;
        com.yunke.yunxiaozhi.common.XzLog.toast(v2_1, v2_1.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
        return;
    }

    public void onSuccess(org.json.JSONObject p9)
    {
        if (!"10000".equals(p9.optString("code"))) {
            com.yunke.yunxiaozhi.ui.LoginActivity.access$600(this.this$0, 0);
            com.yunke.yunxiaozhi.ui.LoginSessionExecutor.handleAuthError(this.this$0, p9);
            return;
        } else {
            org.json.JSONArray v4 = p9.optJSONArray("data");
            if ((v4 != null) && (v4.length() != 0)) {
                com.yunke.yunxiaozhi.ui.LoginActivity v2 = this.this$0;
                com.yunke.yunxiaozhi.ui.LoginActivity.access$900(v2, com.yunke.yunxiaozhi.ui.LoginActivity.access$700(v2, v4), v4, this.val$phone, this.val$secret, (com.yunke.yunxiaozhi.ui.LoginActivity.access$800(this.this$0) ^ 1));
                return;
            } else {
                com.yunke.yunxiaozhi.ui.LoginActivity.access$600(this.this$0, 0);
                boolean v9_5 = this.this$0;
                com.yunke.yunxiaozhi.common.XzLog.toast(v9_5, v9_5.getString(com.yunke.yunxiaozhi.R$string.login_identity_empty));
                return;
            }
        }
    }
}
