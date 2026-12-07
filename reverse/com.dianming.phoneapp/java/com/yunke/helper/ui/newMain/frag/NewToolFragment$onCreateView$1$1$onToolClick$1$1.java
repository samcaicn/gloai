package com.yunke.helper.ui.newMain.frag;
final synthetic class NewToolFragment$onCreateView$1$1$onToolClick$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    NewToolFragment$onCreateView$1$1$onToolClick$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.model.WorkTool p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        com.yunke.helper.ui.newMain.frag.NewToolFragment.o(((com.yunke.helper.ui.newMain.frag.NewToolFragment) this.receiver), p2);
        return;
    }

    public final String getName()
    {
        return "onToolClick";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.frag.NewToolFragment);
    }

    public final String getSignature()
    {
        return "onToolClick(Lcom/yunke/helper/ui/newMain/model/WorkTool;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.model.WorkTool) p1));
        return kotlin.Unit.INSTANCE;
    }
}
