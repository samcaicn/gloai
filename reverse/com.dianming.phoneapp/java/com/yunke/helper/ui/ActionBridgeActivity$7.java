package com.yunke.helper.ui;
 class ActionBridgeActivity$7 implements com.yunke.material.g0 {
    final synthetic com.yunke.helper.ui.ActionBridgeActivity a;

    ActionBridgeActivity$7(com.yunke.helper.ui.ActionBridgeActivity p1)
    {
        this.a = p1;
        return;
    }

    public String a()
    {
        return "https://www.yunkecn.com/fileupload/fileupload";
    }

    public String b()
    {
        return com.yunke.common.i.d().getToken();
    }

    public String c()
    {
        String v0_0 = com.yunke.helper.vip.c.b;
        if ((v0_0 != null) && (!android.text.TextUtils.isEmpty(v0_0.trim()))) {
            return com.yunke.helper.vip.c.b;
        } else {
            return com.yunke.common.utils.b0.h("key_appid", "");
        }
    }

    public void d(com.yunke.common.net.entity.material.ImageViewLocationEntity p3)
    {
        com.yunke.common.utils.b0.s("json_browser_photo_entity", new com.google.gson.Gson().toJson(p3));
        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_look_photo", this.a);
        return;
    }

    public void e(String p3)
    {
        com.yunke.common.utils.b0.s("key_url_browser_video", p3);
        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_look_video", this.a);
        return;
    }

    public String f()
    {
        return com.yunke.common.i.d().getUserId();
    }

    public android.app.Application g()
    {
        return com.yunke.helper.UiApp.mContext;
    }
}
