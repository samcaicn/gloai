package com.yunke.helper.ui.web;
public final class WindowWebActivity$initTitleBar$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.web.WindowWebActivity a;

    WindowWebActivity$initTitleBar$1(com.yunke.helper.ui.web.WindowWebActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p3)
    {
        p3 = this.a;
        com.demon.corektx.ActivityResultApiKt.finishResult(p3, new kotlin.Pair[] {kotlin.TuplesKt.to("type", Integer.valueOf(com.yunke.helper.ui.web.WindowWebActivity.M(p3)))}));
        return;
    }

    public void onTitleRightClick(android.view.View p1)
    {
        return;
    }
}
