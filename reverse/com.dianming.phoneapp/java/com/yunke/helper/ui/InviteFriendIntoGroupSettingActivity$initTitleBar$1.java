package com.yunke.helper.ui;
public final class InviteFriendIntoGroupSettingActivity$initTitleBar$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity a;

    InviteFriendIntoGroupSettingActivity$initTitleBar$1(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(this.a, "拉人进群", "26");
        return;
    }
}
