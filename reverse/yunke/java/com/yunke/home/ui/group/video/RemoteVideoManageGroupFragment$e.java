package com.yunke.home.ui.group.video;
public final class RemoteVideoManageGroupFragment$e implements com.yunke.home.ui.dialog.AddGroupDialog$a {
    public final synthetic com.yunke.home.ui.dialog.AddGroupDialog a;
    public final synthetic com.yunke.home.ui.group.video.RemoteVideoManageGroupFragment b;

    public RemoteVideoManageGroupFragment$e(com.yunke.home.ui.dialog.AddGroupDialog p1, com.yunke.home.ui.group.video.RemoteVideoManageGroupFragment p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.a.p();
        com.yunke.home.ui.group.video.RemoteVideoGroupViewModel.f(com.yunke.home.ui.group.video.RemoteVideoManageGroupFragment.P(this.b), p3, 0, 2, 0);
        return;
    }
}
