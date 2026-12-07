package com.yunke.helper.ui.newMain.frag;
final synthetic class NewHomeFragment$onCreateView$1$1$onToolClick$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    NewHomeFragment$onCreateView$1$1$onToolClick$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.model.CommonFunctionItem p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        com.yunke.helper.ui.newMain.frag.NewHomeFragment.t(((com.yunke.helper.ui.newMain.frag.NewHomeFragment) this.receiver), p2);
        return;
    }

    public final String getName()
    {
        return "onHomeToolClick";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.frag.NewHomeFragment);
    }

    public final String getSignature()
    {
        return "onHomeToolClick(Lcom/yunke/helper/ui/newMain/model/CommonFunctionItem;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.model.CommonFunctionItem) p1));
        return kotlin.Unit.INSTANCE;
    }
}
