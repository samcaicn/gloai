package com.yunke.home.ui.group.paster;
public final class RemotePasterManageGroupFragment$b implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.group.paster.RemotePasterManageGroupFragment a;
    public final synthetic int b;

    public RemotePasterManageGroupFragment$b(com.yunke.home.ui.group.paster.RemotePasterManageGroupFragment p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        String v0_3 = ((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.group.paster.RemotePasterManageGroupFragment.M(this.a).getItem(this.b));
        if (v0_3 != null) {
            String v0_4 = v0_3.getGroupId();
            if (v0_4 != null) {
                com.yunke.home.ui.group.paster.RemotePasterManageGroupFragment.P(this.a).g(v0_4, this.b);
            }
        }
        return;
    }
}
