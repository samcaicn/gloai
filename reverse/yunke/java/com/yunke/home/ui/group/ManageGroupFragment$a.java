package com.yunke.home.ui.group;
public final class ManageGroupFragment$a implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.ui.group.ManageGroupFragment a;
    public final synthetic com.yunke.home.model.vo.GroupVO b;

    public ManageGroupFragment$a(com.yunke.home.ui.group.ManageGroupFragment p1, com.yunke.home.model.vo.GroupVO p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        this.a.T().j(this.b.getGroupId(), p2);
        return;
    }
}
