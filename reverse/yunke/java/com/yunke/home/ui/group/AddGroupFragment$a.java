package com.yunke.home.ui.group;
public final class AddGroupFragment$a implements c1.b {
    public final synthetic com.yunke.home.ui.group.AddGroupFragment a;

    public AddGroupFragment$a(com.yunke.home.ui.group.AddGroupFragment p1)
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
        if (((com.yunke.home.databinding.FragmentAddGroupBinding) this.a.getVb()).etGroup.getText().toString().length() != 0) {
            com.yunke.home.ui.group.AddGroupFragment.z(this.a);
            return;
        } else {
            com.yunke.home.ui.group.AddGroupFragment v1_3 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
            com.yunke.base.utils.s.a.a(v1_3, "请输入分组名称");
            return;
        }
    }
}
