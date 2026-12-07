package com.yunke.helper.ui.web;
public final class PayVipWebView$initTitleBar$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.web.PayVipWebView a;

    PayVipWebView$initTitleBar$1(com.yunke.helper.ui.web.PayVipWebView p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        if (!com.yunke.common.utils.b0.m()) {
            com.yunke.helper.ui.web.PayVipWebView v2_1 = com.yunke.helper.ui.web.PayVipWebView.J(this.a);
            if (v2_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
                v2_1 = 0;
            }
            if (!v2_1.back()) {
                this.a.P();
            }
            return;
        } else {
            this.a.finish();
            return;
        }
    }

    public void onTitleRightClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        if (!com.yunke.common.utils.b0.m()) {
            this.a.P();
            return;
        } else {
            this.a.finish();
            return;
        }
    }
}
