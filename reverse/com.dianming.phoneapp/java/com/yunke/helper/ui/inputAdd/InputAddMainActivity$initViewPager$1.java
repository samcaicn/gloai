package com.yunke.helper.ui.inputAdd;
public final class InputAddMainActivity$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic com.yunke.helper.ui.inputAdd.InputAddMainActivity a;
    final synthetic java.util.List b;

    InputAddMainActivity$initViewPager$1(com.yunke.helper.ui.inputAdd.InputAddMainActivity p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p5)
    {
        com.yunke.util.LogUtils v0_4 = com.yunke.helper.ui.inputAdd.InputAddMainActivity.K(this.a);
        String v1_0 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.checkbox.setChecked(0);
        com.yunke.util.LogUtils v0_2 = com.yunke.helper.ui.inputAdd.InputAddMainActivity.K(this.a);
        if (v0_2 != null) {
            v1_0 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvAllText.setText("全选");
        com.yunke.util.LogUtils.a.c("----createFragm,ent6-----");
        if (p5 != null) {
            return new com.yunke.helper.ui.inputAdd.frag.InputAddedFragment();
        } else {
            return new com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment();
        }
    }

    public int getItemCount()
    {
        return this.b.size();
    }
}
