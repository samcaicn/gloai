package com.yunke.helper.action;
public class ActionFriendHead implements com.yunke.helper.action.Action {

    public ActionFriendHead()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p12)
    {
        if (!com.yunke.helper.task.data.t.i()) {
            this.b();
            com.yunke.helper.action.WechatCurrentActivity v12_5 = com.yunke.helper.accessibility.n.I("android.widget.ImageView");
            if (v12_5 != null) {
                android.graphics.Rect v2_1 = new android.graphics.Rect();
                v12_5.getBoundsInScreen(v2_1);
                if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.t.g())) {
                    com.yunke.helper.w0.g();
                    com.yunke.helper.action.WechatCurrentActivity v12_3 = com.yunke.util.LogUtils.a;
                    String v0_1 = new StringBuilder();
                    v0_1.append("-------------截屏222 微信 微信id");
                    v0_1.append(com.yunke.helper.task.data.t.g());
                    v0_1.append("rect =");
                    v0_1.append(v2_1.top);
                    v0_1.append(" ");
                    v0_1.append(v2_1.right);
                    v0_1.append(" ");
                    v0_1.append(v2_1.bottom);
                    v0_1.append(" ");
                    v0_1.append(v2_1.left);
                    v12_3.c(v0_1.toString());
                    String v0_3 = com.yunke.rpa.capture.ScreenCaptureRequest.b;
                    android.content.Context v1_6 = v0_3.a();
                    java.util.Objects.requireNonNull(v1_6);
                    if (v1_6.i(com.yunke.helper.a0.n().p().a())) {
                        v12_3.c("-------------截屏222 微信");
                        v0_3.a().f(com.yunke.helper.a0.n().p().a(), v2_1, com.yunke.helper.task.TaskId.get().mTaskKey, String.valueOf(com.yunke.helper.task.data.t.b()), 2, 1, com.yunke.helper.task.data.t.g(), com.yunke.helper.task.data.t.e(), com.yunke.helper.task.data.t.h(), com.yunke.helper.task.data.t.f());
                        com.yunke.helper.task.data.t.m(1);
                        com.yunke.helper.task.data.t.o(0);
                        com.yunke.helper.w0.h(1500);
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                    }
                }
            }
        }
        return;
    }

    public void b()
    {
        if (com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") != null) {
            com.yunke.helper.w0.h(1500);
            this.b();
        }
        return;
    }
}
