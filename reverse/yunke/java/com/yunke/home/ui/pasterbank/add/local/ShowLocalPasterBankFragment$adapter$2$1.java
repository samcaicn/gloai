package com.yunke.home.ui.pasterbank.add.local;
final class ShowLocalPasterBankFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment this$0;

    public ShowLocalPasterBankFragment$adapter$2$1(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p5)
    {
        androidx.fragment.app.FragmentManager v0_2 = this.this$0.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireActivity(...)");
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment v4_1 = this.this$0;
        androidx.fragment.app.FragmentTransaction v1_2 = v0_2.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "beginTransaction(...)");
        androidx.fragment.app.FragmentManager v0_1 = v0_2.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getSupportFragmentManager(...)");
        new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_1, v1_2);
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.T(v4_1, p5);
        v1_2.commit();
        return;
    }
}
