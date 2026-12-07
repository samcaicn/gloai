package com.yunke.helper.ui.newMain.frag;
final synthetic class NewMineFragment$onCreateView$1$1$onFunctionClick$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    NewMineFragment$onCreateView$1$1$onFunctionClick$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.MineFunctionUiModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        com.yunke.helper.ui.newMain.frag.NewMineFragment.p(((com.yunke.helper.ui.newMain.frag.NewMineFragment) this.receiver), p2);
        return;
    }

    public final String getName()
    {
        return "onFunctionClick";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.frag.NewMineFragment);
    }

    public final String getSignature()
    {
        return "onFunctionClick(Lcom/yunke/helper/ui/newMain/MineFunctionUiModel;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.MineFunctionUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
