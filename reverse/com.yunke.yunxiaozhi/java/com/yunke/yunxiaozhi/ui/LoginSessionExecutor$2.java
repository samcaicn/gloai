package com.yunke.yunxiaozhi.ui;
 class LoginSessionExecutor$2 implements com.yunke.yunxiaozhi.data.ApiClient$JsonCallback {
    final synthetic android.app.Activity val$activity;
    final synthetic org.json.JSONArray val$allIdentities;
    final synthetic org.json.JSONObject val$fallbackData;
    final synthetic org.json.JSONObject val$identity;
    final synthetic String val$loginSource;
    final synthetic Runnable val$onAuthExpired;
    final synthetic Runnable val$onFailed;
    final synthetic String val$phone;
    final synthetic String val$saveBaseUrl;
    final synthetic String val$token;

    LoginSessionExecutor$2(org.json.JSONObject p1, android.app.Activity p2, String p3, org.json.JSONObject p4, String p5, String p6, org.json.JSONArray p7, String p8, Runnable p9, Runnable p10)
    {
        this.val$fallbackData = p1;
        this.val$activity = p2;
        this.val$saveBaseUrl = p3;
        this.val$identity = p4;
        this.val$phone = p5;
        this.val$token = p6;
        this.val$allIdentities = p7;
        this.val$loginSource = p8;
        this.val$onFailed = p9;
        this.val$onAuthExpired = p10;
        return;
    }

    public void onError(String p2)
    {
        if ((this.val$onAuthExpired == null) || (!"HTTP 401".equals(p2))) {
            android.app.Activity v2_7 = this.val$onFailed;
            if (v2_7 != null) {
                v2_7.run();
            }
            if ((!this.val$activity.isFinishing()) && (!this.val$activity.isDestroyed())) {
                android.app.Activity v2_4 = this.val$activity;
                com.yunke.yunxiaozhi.common.XzLog.toast(v2_4, v2_4.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
            }
            return;
        } else {
            this.val$onAuthExpired.run();
            return;
        }
    }

    public void onSuccess(org.json.JSONObject p10)
    {
        if (!"10000".equals(p10.optString("code"))) {
            if ((this.val$onAuthExpired == null) || (!com.yunke.yunxiaozhi.ui.LoginSessionExecutor.isAuthExpiredResponse(p10))) {
                android.app.Activity v0_2 = this.val$onFailed;
                if (v0_2 != null) {
                    v0_2.run();
                }
                com.yunke.yunxiaozhi.ui.LoginSessionExecutor.handleAuthError(this.val$activity, p10);
                return;
            } else {
                this.val$onAuthExpired.run();
                return;
            }
        } else {
            Runnable v10_2 = p10.optJSONObject("data");
            if (v10_2 == null) {
                v10_2 = this.val$fallbackData;
                if (v10_2 == null) {
                    v10_2 = new org.json.JSONObject();
                }
            }
            com.yunke.yunxiaozhi.ui.LoginSessionExecutor.access$100(this.val$activity, this.val$saveBaseUrl, v10_2, this.val$identity, this.val$phone, this.val$token, this.val$allIdentities, this.val$loginSource, this.val$onFailed);
            return;
        }
    }
}
