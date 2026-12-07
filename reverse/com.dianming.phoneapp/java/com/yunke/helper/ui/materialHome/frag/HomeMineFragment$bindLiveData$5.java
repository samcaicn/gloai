package com.yunke.helper.ui.materialHome.frag;
final class HomeMineFragment$bindLiveData$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$bindLiveData$5(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p3)
    {
        if (!p3.booleanValue()) {
            this.a.X("赚钱");
        }
        if ((com.yunke.login.l0.A().x()) && (!p3.booleanValue())) {
            this.a.X("邀请好友");
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
