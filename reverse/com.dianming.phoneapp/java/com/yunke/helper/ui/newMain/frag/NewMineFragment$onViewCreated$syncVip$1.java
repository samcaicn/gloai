package com.yunke.helper.ui.newMain.frag;
final class NewMineFragment$onViewCreated$syncVip$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.frag.NewMineFragment a;

    NewMineFragment$onViewCreated$syncVip$1(com.yunke.helper.ui.newMain.frag.NewMineFragment p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        com.yunke.helper.ui.newMain.NewMineViewModel v0_1 = com.yunke.helper.ui.newMain.frag.NewMineFragment.o(this.a);
        boolean v1_0 = ((Boolean) com.yunke.helper.ui.newMain.frag.NewMineFragment.n(this.a).N().getValue());
        if (!v1_0) {
            v1_0 = Boolean.FALSE;
        }
        v0_1.j(v1_0.booleanValue(), ((com.yunke.common.net.entity.VipInfoEntity) com.yunke.helper.ui.newMain.frag.NewMineFragment.n(this.a).P().getValue()), ((String) com.yunke.helper.ui.newMain.frag.NewMineFragment.n(this.a).q().getValue()));
        return;
    }
}
