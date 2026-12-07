package com.yunke.home.ui.group.interaction;
public final class InteractionRemoteGroupFragment$a implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment a;
    public final synthetic com.yunke.home.model.vo.GroupVO b;

    public InteractionRemoteGroupFragment$a(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p1, com.yunke.home.model.vo.GroupVO p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment.P(this.a).e(p2, this.b.getGroupId());
        return;
    }
}
