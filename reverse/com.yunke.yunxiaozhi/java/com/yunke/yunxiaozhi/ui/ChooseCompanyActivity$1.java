package com.yunke.yunxiaozhi.ui;
 class ChooseCompanyActivity$1 implements com.yunke.yunxiaozhi.data.ApiClient$JsonCallback {
    final synthetic com.yunke.yunxiaozhi.ui.ChooseCompanyActivity this$0;

    ChooseCompanyActivity$1(com.yunke.yunxiaozhi.ui.ChooseCompanyActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onError(String p3)
    {
        if ((!this.this$0.isFinishing()) && (!this.this$0.isDestroyed())) {
            com.yunke.yunxiaozhi.common.XzLog.i("选择企业", new StringBuilder("免密拉取企业列表失败，直接跳转登录页选企业: ").append(p3).toString());
            com.yunke.yunxiaozhi.ui.ChooseCompanyActivity.access$500(this.this$0);
        }
        return;
    }

    public void onSuccess(org.json.JSONObject p6)
    {
        if ((!this.this$0.isFinishing()) && (!this.this$0.isDestroyed())) {
            com.yunke.yunxiaozhi.ui.ChooseCompanyActivity.access$000(this.this$0).setVisibility(8);
            int v1_1 = 1;
            com.yunke.yunxiaozhi.ui.ChooseCompanyActivity.access$100(this.this$0).setEnabled(1);
            int v0_6 = p6.optJSONArray("data");
            if ((!"10000".equals(p6.optString("code"))) && (!p6.optBoolean("success", 0))) {
                v1_1 = 0;
            }
            if ((v1_1 == 0) || ((v0_6 == 0) || (v0_6.length() <= 0))) {
                com.yunke.yunxiaozhi.common.XzLog.i("选择企业", new StringBuilder("免密拉取企业列表不可用，直接跳转登录页选企业 code=").append(p6.optString("code")).toString());
                com.yunke.yunxiaozhi.ui.ChooseCompanyActivity.access$500(this.this$0);
            } else {
                com.yunke.yunxiaozhi.data.AuthStore.saveIdentities(this.this$0, v0_6);
                com.yunke.yunxiaozhi.ui.ChooseCompanyActivity.access$200(this.this$0, v0_6.toString());
                com.yunke.yunxiaozhi.ui.ChooseCompanyActivity v6_7 = this.this$0;
                com.yunke.yunxiaozhi.ui.ChooseCompanyActivity.access$400(v6_7, com.yunke.yunxiaozhi.ui.ChooseCompanyActivity.access$300(v6_7));
                return;
            }
        }
        return;
    }
}
