package com.yunke.helper.ui.newMain;
public final class NewMainActivity$materialInterfaceIni$1 implements com.yunke.material.g0 {
    final synthetic android.content.Context a;

    NewMainActivity$materialInterfaceIni$1(android.content.Context p1)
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
        String v0_1 = com.yunke.common.i.d().getToken();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getUser().token");
        return v0_1;
    }

    public String c()
    {
        String v0_0 = com.yunke.helper.vip.c.b;
        if (v0_0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "appid");
            int v1_1 = (v0_0.length() - 1);
            int v4 = 0;
            int v5 = 0;
            while (v4 <= v1_1) {
                int v6_0;
                if (v5 != 0) {
                    v6_0 = v1_1;
                } else {
                    v6_0 = v4;
                }
                int v6_3;
                if (kotlin.jvm.internal.Intrinsics.compare(v0_0.charAt(v6_0), 32) > 0) {
                    v6_3 = 0;
                } else {
                    v6_3 = 1;
                }
                if (v5 != 0) {
                    if (v6_3 == 0) {
                        break;
                    }
                    v1_1--;
                } else {
                    if (v6_3 != 0) {
                        v4++;
                    } else {
                        v5 = 1;
                    }
                }
            }
            if (!android.text.TextUtils.isEmpty(v0_0.subSequence(v4, (v1_1 + 1)).toString())) {
                String v0_4 = com.yunke.helper.vip.c.b;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "{\n                      …pid\n                    }");
                return v0_4;
            }
        }
        String v0_6 = com.yunke.common.utils.b0.h("key_appid", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "{\n                      …\"\")\n                    }");
        return v0_6;
    }

    public void d(com.yunke.common.net.entity.material.ImageViewLocationEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "entity");
        com.yunke.common.utils.b0.s("json_browser_photo_entity", new com.google.gson.Gson().toJson(p3));
        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_look_photo", this.a);
        return;
    }

    public void e(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "videoUrl");
        com.yunke.common.utils.b0.s("key_url_browser_video", p3);
        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_look_video", this.a);
        return;
    }

    public String f()
    {
        String v0_1 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getUser().userId");
        return v0_1;
    }

    public android.app.Application g()
    {
        android.app.Application v0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "mContext");
        return v0;
    }
}
