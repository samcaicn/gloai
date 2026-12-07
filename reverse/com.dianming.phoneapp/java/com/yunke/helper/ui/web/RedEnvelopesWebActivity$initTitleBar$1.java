package com.yunke.helper.ui.web;
public final class RedEnvelopesWebActivity$initTitleBar$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.web.RedEnvelopesWebActivity a;

    RedEnvelopesWebActivity$initTitleBar$1(com.yunke.helper.ui.web.RedEnvelopesWebActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        com.yunke.helper.ui.web.RedEnvelopesWebActivity v2_4 = com.yunke.helper.ui.web.RedEnvelopesWebActivity.J(this.a);
        if (v2_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v2_4 = 0;
        }
        if (!v2_4.back()) {
            this.a.finish();
        }
        return;
    }

    public void onTitleRightClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        this.a.finish();
        return;
    }
}
