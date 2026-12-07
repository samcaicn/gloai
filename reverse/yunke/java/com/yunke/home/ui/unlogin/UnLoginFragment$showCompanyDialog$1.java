package com.yunke.home.ui.unlogin;
final class UnLoginFragment$showCompanyDialog$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.MainViewModel$a $pending;
    final synthetic com.yunke.home.ui.unlogin.UnLoginFragment this$0;

    public UnLoginFragment$showCompanyDialog$1(com.yunke.home.ui.unlogin.UnLoginFragment p1, com.yunke.home.ui.MainViewModel$a p2)
    {
        this.this$0 = p1;
        this.$pending = p2;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        com.yunke.home.ui.unlogin.UnLoginFragment.H(this.this$0).L(0);
        if ((this.$pending.b()) && (this.this$0.isAdded())) {
            android.content.Context v1_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
            String v3_2 = this.this$0.getString(com.yunke.home.R$string.login_company_cancel_tip);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getString(...)");
            com.android.lib.base.utils.l.a.d(v1_1, v3_2);
        }
        return;
    }
}
