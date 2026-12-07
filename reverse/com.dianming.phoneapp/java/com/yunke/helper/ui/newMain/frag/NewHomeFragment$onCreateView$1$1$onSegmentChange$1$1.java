package com.yunke.helper.ui.newMain.frag;
final synthetic class NewHomeFragment$onCreateView$1$1$onSegmentChange$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    NewHomeFragment$onCreateView$1$1$onSegmentChange$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(int p2)
    {
        ((com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel) this.receiver).o(p2);
        return;
    }

    public final String getName()
    {
        return "selectSegment";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel);
    }

    public final String getSignature()
    {
        return "selectSegment(I)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Number) p1).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
