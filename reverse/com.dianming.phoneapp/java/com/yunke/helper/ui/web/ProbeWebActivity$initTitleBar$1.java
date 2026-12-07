package com.yunke.helper.ui.web;
public final class ProbeWebActivity$initTitleBar$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.web.ProbeWebActivity a;

    ProbeWebActivity$initTitleBar$1(com.yunke.helper.ui.web.ProbeWebActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        com.yunke.helper.ui.web.ProbeWebActivity v2_4 = com.yunke.helper.ui.web.ProbeWebActivity.K(this.a);
        if (v2_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v2_4 = 0;
        }
        if (!v2_4.back()) {
            this.a.finish();
        }
        return;
    }

    public void onTitleRightClick(android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "v");
        com.yunke.helper.dialog.ShareLinkImgDialog v3_2 = com.yunke.helper.dialog.ShareLinkImgDialog.b.a();
        v3_2.m(new com.yunke.helper.ui.web.ProbeWebActivity$initTitleBar$1$onTitleRightClick$1(this.a));
        v3_2.show(this.a.getSupportFragmentManager(), "");
        return;
    }
}
