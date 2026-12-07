package com.yunke.yunxiaozhi.ui;
 class UserProfileActivity$1 implements com.yunke.yunxiaozhi.data.ApiClient$JsonCallback {
    final synthetic com.yunke.yunxiaozhi.ui.UserProfileActivity this$0;

    UserProfileActivity$1(com.yunke.yunxiaozhi.ui.UserProfileActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onError(String p3)
    {
        com.yunke.yunxiaozhi.common.XzLog.e("UserProfile", new StringBuilder("用户信息接口请求失败，保留本地缓存：").append(p3).toString());
        return;
    }

    public void onSuccess(org.json.JSONObject p3)
    {
        if ((!this.this$0.isFinishing()) && (!this.this$0.isDestroyed())) {
            if (String.valueOf(p3.opt("code")).equals("10000")) {
                com.yunke.yunxiaozhi.ui.UserProfileActivity v0_4 = this.this$0;
                com.yunke.yunxiaozhi.ui.UserProfileActivity.access$002(v0_4, com.yunke.yunxiaozhi.ui.UserProfileActivity.access$000(v0_4).overlayBy(com.yunke.yunxiaozhi.model.UserProfile.fromResponse(p3)));
                com.yunke.yunxiaozhi.ui.UserProfileActivity.access$100(this.this$0);
            } else {
                com.yunke.yunxiaozhi.common.XzLog.i("UserProfile", "用户信息接口未成功返回，保留本地缓存");
                return;
            }
        }
        return;
    }
}
