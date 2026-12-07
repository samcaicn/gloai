package com.yunke.home.ui.group.interaction;
public final class InteractionRemoteGroupFragment$e implements com.yunke.home.ui.dialog.AddGroupDialog$a {
    public final synthetic com.yunke.home.ui.dialog.AddGroupDialog a;
    public final synthetic com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment b;

    public InteractionRemoteGroupFragment$e(com.yunke.home.ui.dialog.AddGroupDialog p1, com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.a.p();
        com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel.f(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment.P(this.b), p3, 0, 2, 0);
        return;
    }
}
