package com.yunke.yunxiaozhi.ui;
 class LoginSessionExecutor$1 implements com.yunke.yunxiaozhi.data.ApiClient$JsonCallback {
    final synthetic android.app.Activity val$activity;
    final synthetic org.json.JSONArray val$allIdentities;
    final synthetic org.json.JSONObject val$identity;
    final synthetic Runnable val$onFailed;
    final synthetic String val$phone;
    final synthetic String val$targetBaseUrl;

    LoginSessionExecutor$1(android.app.Activity p1, String p2, org.json.JSONObject p3, String p4, org.json.JSONArray p5, Runnable p6)
    {
        this.val$activity = p1;
        this.val$targetBaseUrl = p2;
        this.val$identity = p3;
        this.val$phone = p4;
        this.val$allIdentities = p5;
        this.val$onFailed = p6;
        return;
    }

    public void onError(String p2)
    {
        android.app.Activity v2_0 = this.val$onFailed;
        if (v2_0 != null) {
            v2_0.run();
        }
        if ((!this.val$activity.isFinishing()) && (!this.val$activity.isDestroyed())) {
            android.app.Activity v2_1 = this.val$activity;
            com.yunke.yunxiaozhi.common.XzLog.toast(v2_1, v2_1.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
        }
        return;
    }

    public void onSuccess(org.json.JSONObject p14)
    {
        if ("10000".equals(p14.optString("code"))) {
            org.json.JSONObject v6 = p14.optJSONObject("data");
            if (v6 != null) {
                String v3 = this.val$targetBaseUrl;
                com.yunke.yunxiaozhi.ui.LoginSessionExecutor.access$000(this.val$activity, v3, v3, v6.optString("userId"), v6.optString("token"), v6, this.val$identity, this.val$phone, this.val$allIdentities, "self", this.val$onFailed, 0);
                return;
            }
        }
        android.app.Activity v0_1 = this.val$onFailed;
        if (v0_1 != null) {
            v0_1.run();
        }
        com.yunke.yunxiaozhi.ui.LoginSessionExecutor.handleAuthError(this.val$activity, p14);
        return;
    }
}
