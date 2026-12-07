package com.yunke.helper.ui;
public final class GroupAnnouncementActivity$initTitleBar$1$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.GroupAnnouncementActivity a;

    GroupAnnouncementActivity$initTitleBar$1$1(com.yunke.helper.ui.GroupAnnouncementActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        this.a.finish();
        return;
    }

    public void onTitleRightClick(android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "v");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(this.a, "群发公告", "144");
        return;
    }
}
