package com.yunke.home.ui.group.paster;
public final class RemotePasterManageGroupFragment$e implements com.yunke.home.ui.dialog.AddGroupDialog$a {
    public final synthetic com.yunke.home.ui.dialog.AddGroupDialog a;
    public final synthetic com.yunke.home.ui.group.paster.RemotePasterManageGroupFragment b;

    public RemotePasterManageGroupFragment$e(com.yunke.home.ui.dialog.AddGroupDialog p1, com.yunke.home.ui.group.paster.RemotePasterManageGroupFragment p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.a.p();
        com.yunke.home.ui.group.paster.RemotePasterGroupViewModel.f(com.yunke.home.ui.group.paster.RemotePasterManageGroupFragment.P(this.b), p3, 0, 2, 0);
        return;
    }
}
