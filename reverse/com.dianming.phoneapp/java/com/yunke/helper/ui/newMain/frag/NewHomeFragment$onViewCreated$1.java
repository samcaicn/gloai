package com.yunke.helper.ui.newMain.frag;
final class NewHomeFragment$onViewCreated$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.frag.NewHomeFragment a;

    NewHomeFragment$onViewCreated$1(com.yunke.helper.ui.newMain.frag.NewHomeFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.AppADSettingModel p2)
    {
        com.yunke.helper.ui.newMain.frag.NewHomeFragment.n(this.a, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.AppADSettingModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
