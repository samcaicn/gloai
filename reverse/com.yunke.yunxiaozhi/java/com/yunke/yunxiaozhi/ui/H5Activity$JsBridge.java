package com.yunke.yunxiaozhi.ui;
 class H5Activity$JsBridge {
    final synthetic com.yunke.yunxiaozhi.ui.H5Activity this$0;

    private H5Activity$JsBridge(com.yunke.yunxiaozhi.ui.H5Activity p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic H5Activity$JsBridge(com.yunke.yunxiaozhi.ui.H5Activity p1, com.yunke.yunxiaozhi.ui.H5Activity$1 p2)
    {
        this(p1);
        return;
    }

    public String getAuth()
    {
        String v0_1 = new org.json.JSONObject();
        try {
            v0_1.put("userId", com.yunke.yunxiaozhi.data.AuthStore.getUserId(this.this$0));
            v0_1.put("token", com.yunke.yunxiaozhi.data.AuthStore.getToken(this.this$0));
            v0_1.put("companyCode", com.yunke.yunxiaozhi.data.AuthStore.getCompanyCode(this.this$0));
            v0_1.put("loginSource", com.yunke.yunxiaozhi.data.AuthStore.getLoginSource(this.this$0));
        } catch (org.json.JSONException v1_3) {
            com.yunke.yunxiaozhi.common.XzLog.e("H5", "getAuth 序列化失败", v1_3);
        }
        return v0_1.toString();
    }

    synthetic void lambda$logout$3$com-yunke-yunxiaozhi-ui-H5Activity$JsBridge()
    {
        com.yunke.yunxiaozhi.ui.H5Activity.access$700(this.this$0, 0, "logout");
        return;
    }

    synthetic void lambda$onAuthExpired$1$com-yunke-yunxiaozhi-ui-H5Activity$JsBridge()
    {
        com.yunke.yunxiaozhi.ui.H5Activity.access$700(this.this$0, 1, "onAuthExpired");
        return;
    }

    synthetic void lambda$openCustomerSelect$0$com-yunke-yunxiaozhi-ui-H5Activity$JsBridge()
    {
        this.this$0.openCustomerSelect();
        return;
    }

    synthetic void lambda$openUserProfile$5$com-yunke-yunxiaozhi-ui-H5Activity$JsBridge()
    {
        if ((!this.this$0.isFinishing()) && (!this.this$0.isDestroyed())) {
            this.this$0.startActivity(new android.content.Intent(this.this$0, com.yunke.yunxiaozhi.ui.UserProfileActivity));
        }
        return;
    }

    synthetic void lambda$switchAccount$4$com-yunke-yunxiaozhi-ui-H5Activity$JsBridge()
    {
        com.yunke.yunxiaozhi.ui.H5Activity.access$600(this.this$0);
        return;
    }

    synthetic void lambda$tokenInvalid$2$com-yunke-yunxiaozhi-ui-H5Activity$JsBridge()
    {
        com.yunke.yunxiaozhi.ui.H5Activity.access$700(this.this$0, 1, "tokenInvalid");
        return;
    }

    public void logout()
    {
        this.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$JsBridge$$ExternalSyntheticLambda3(this));
        return;
    }

    public void onAuthExpired()
    {
        this.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$JsBridge$$ExternalSyntheticLambda1(this));
        return;
    }

    public void openCustomerSelect()
    {
        this.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$JsBridge$$ExternalSyntheticLambda4(this));
        return;
    }

    public void openUserProfile()
    {
        this.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$JsBridge$$ExternalSyntheticLambda0(this));
        return;
    }

    public void saveImage(String p2)
    {
        com.yunke.yunxiaozhi.ui.H5Activity.access$500(this.this$0, p2);
        return;
    }

    public void switchAccount()
    {
        this.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$JsBridge$$ExternalSyntheticLambda2(this));
        return;
    }

    public void tokenInvalid()
    {
        this.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$JsBridge$$ExternalSyntheticLambda5(this));
        return;
    }
}
