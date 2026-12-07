package com.yunke.helper.ui.web;
public final class WebActivity$initTitleBar$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.web.WebActivity a;

    WebActivity$initTitleBar$1(com.yunke.helper.ui.web.WebActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.web.WebActivity.K(this.a), Boolean.TRUE)) {
            com.yunke.helper.ui.web.WebActivity v2_1 = com.yunke.helper.ui.web.WebActivity.J(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            if (v2_1.back()) {
                return;
            }
        }
        this.a.finish();
        return;
    }

    public void onTitleRightClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        return;
    }
}
