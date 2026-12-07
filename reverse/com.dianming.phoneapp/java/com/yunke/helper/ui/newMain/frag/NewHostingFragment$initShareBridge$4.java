package com.yunke.helper.ui.newMain.frag;
final class NewHostingFragment$initShareBridge$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.frag.NewHostingFragment a;
    final synthetic kotlin.jvm.functions.Function0 b;

    NewHostingFragment$initShareBridge$4(com.yunke.helper.ui.newMain.frag.NewHostingFragment p1, kotlin.jvm.functions.Function0 p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.VipInfoEntity p1)
    {
        com.yunke.helper.ui.newMain.frag.NewHostingFragment.o(this.a).A();
        this.b.invoke();
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.VipInfoEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
