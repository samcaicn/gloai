package com.yunke.home.ui.unlogin;
final class UnLoginFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.unlogin.UnLoginFragment this$0;

    public UnLoginFragment$subscribe$1(com.yunke.home.ui.unlogin.UnLoginFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.ui.MainViewModel$a) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.ui.MainViewModel$a p2)
    {
        if (p2 != null) {
            if ((com.yunke.home.ui.unlogin.UnLoginFragment.F(this.this$0) == null) && (this.this$0.isAdded())) {
                com.yunke.home.ui.unlogin.UnLoginFragment.P(this.this$0, p2);
            }
            return;
        } else {
            com.yunke.home.ui.unlogin.UnLoginFragment.E(this.this$0);
            return;
        }
    }
}
