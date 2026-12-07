package com.yunke.helper.ui.materialHome.frag;
final class HomeMineFragment$bindLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$bindLiveData$3(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p2)
    {
        java.util.Objects.toString(com.yunke.helper.ui.materialHome.frag.HomeMineFragment.t(this.a).b().getValue());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "it");
        if (p2.booleanValue()) {
            this.a.X("激活码查询");
            this.a.X("会员激活");
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
