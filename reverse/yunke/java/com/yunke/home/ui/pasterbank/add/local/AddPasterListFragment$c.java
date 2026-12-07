package com.yunke.home.ui.pasterbank.add.local;
public final class AddPasterListFragment$c implements c1.b {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment a;

    public AddPasterListFragment$c(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p2)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.J(this.a), "new")) || (((com.yunke.home.databinding.FragmentAddPasterListBinding) this.a.getVb()).etGroup.getText().toString().length() != 0)) {
            if (!com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.G(this.a).getItems().isEmpty()) {
                com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.L(this.a);
                return;
            } else {
                com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment v1_3 = this.a.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v1_3, "您还没有上传贴片文件");
                return;
            }
        } else {
            com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment v1_5 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "requireContext(...)");
            com.yunke.base.utils.s.a.a(v1_5, "请输入分组名称");
            return;
        }
    }
}
