package com.yunke.helper.ui.newMain;
final synthetic class NewMainActivity$initBottomBar$1$onTabClick$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    NewMainActivity$initBottomBar$1$onTabClick$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.screen.NewMainTab p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        com.yunke.helper.ui.newMain.NewMainActivity.V(((com.yunke.helper.ui.newMain.NewMainActivity) this.receiver), p2);
        return;
    }

    public final String getName()
    {
        return "onTabClick";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.NewMainActivity);
    }

    public final String getSignature()
    {
        return "onTabClick(Lcom/yunke/helper/ui/newMain/screen/NewMainTab;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.screen.NewMainTab) p1));
        return kotlin.Unit.INSTANCE;
    }
}
