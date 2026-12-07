package com.yunke.home.ui.group;
public final class ManageGroupFragment$b implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.group.ManageGroupFragment a;
    public final synthetic int b;

    public ManageGroupFragment$b(com.yunke.home.ui.group.ManageGroupFragment p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        com.yunke.home.ui.group.ManageGroupAdapter v0_9 = ((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.group.ManageGroupFragment.N(this.a).getItem(this.b));
        if (v0_9 != null) {
            com.yunke.home.ui.group.ManageGroupAdapter v0_10 = v0_9.getGroupId();
            if (v0_10 != null) {
                this.a.T().c(v0_10);
                int v1_2 = this.b;
                Object[] v2_1 = new StringBuilder();
                v2_1.append("删除：");
                v2_1.append(v1_2);
                Object[] v2_3 = new Object[0];
                timber.log.Timber.a.a(v2_1.toString(), v2_3);
                if (com.yunke.home.ui.group.ManageGroupFragment.N(this.a).f() != 1) {
                    com.yunke.home.ui.group.ManageGroupFragment.N(this.a).removeAt(this.b);
                } else {
                    com.yunke.home.ui.group.ManageGroupFragment.N(this.a).clear();
                    return;
                }
            }
        }
        return;
    }
}
