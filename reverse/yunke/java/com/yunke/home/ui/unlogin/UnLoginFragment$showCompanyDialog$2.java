package com.yunke.home.ui.unlogin;
final class UnLoginFragment$showCompanyDialog$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.MainViewModel$a $pending;
    final synthetic com.yunke.home.ui.unlogin.UnLoginFragment this$0;

    public UnLoginFragment$showCompanyDialog$2(com.yunke.home.ui.unlogin.UnLoginFragment p1, com.yunke.home.ui.MainViewModel$a p2)
    {
        this.this$0 = p1;
        this.$pending = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.base.model.account.CompanyOption) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.base.model.account.CompanyOption p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "option");
        com.yunke.home.ui.unlogin.UnLoginFragment.L(this.this$0, this.$pending, p2);
        return;
    }
}
