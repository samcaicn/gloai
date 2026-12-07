package com.yunke.home.ui.pasterbank.add.home;
public final class PasterBankHomeFragment extends com.android.lib.base.fragment.BaseUIFragment {

    public PasterBankHomeFragment()
    {
        return;
    }

    public static synthetic void A(com.yunke.home.ui.pasterbank.add.home.PasterBankHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.home.PasterBankHomeFragment.F(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.pasterbank.add.home.PasterBankHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.home.PasterBankHomeFragment.G(p0, p1);
        return;
    }

    private final void C()
    {
        androidx.fragment.app.FragmentManager v9_1 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "requireActivity(...)");
        androidx.fragment.app.FragmentTransaction v0_2 = v9_1.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "beginTransaction(...)");
        androidx.fragment.app.FragmentManager v9_2 = v9_1.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_2, v0_2), 0, new com.yunke.home.ui.group.paster.RemotePasterManageGroupFragment(), 0, 0, 13, 0);
        v0_2.commit();
        return;
    }

    private final void D()
    {
        ((com.yunke.home.databinding.FragmentPasterBankHomeBinding) this.getVb()).ivBack.setOnClickListener(new u2.a(this));
        ((com.yunke.home.databinding.FragmentPasterBankHomeBinding) this.getVb()).tvManageGroup.setOnClickListener(new u2.b(this));
        ((com.yunke.home.databinding.FragmentPasterBankHomeBinding) this.getVb()).ivManageGroup.setOnClickListener(new u2.c(this));
        ((com.yunke.home.databinding.FragmentPasterBankHomeBinding) this.getVb()).vp.setUserInputEnabled(0);
        ((com.yunke.home.databinding.FragmentPasterBankHomeBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.pasterbank.add.home.PasterBankHomeFragment$setupViews$4(this));
        return;
    }

    public static final void E(com.yunke.home.ui.pasterbank.add.home.PasterBankHomeFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.android.lib.base.fragment.tools.b.c(p2, 0, 1, 0);
        return;
    }

    public static final void F(com.yunke.home.ui.pasterbank.add.home.PasterBankHomeFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.C();
        return;
    }

    public static final void G(com.yunke.home.ui.pasterbank.add.home.PasterBankHomeFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.C();
        return;
    }

    public static synthetic void z(com.yunke.home.ui.pasterbank.add.home.PasterBankHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.home.PasterBankHomeFragment.E(p0, p1);
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.D();
        return;
    }
}
