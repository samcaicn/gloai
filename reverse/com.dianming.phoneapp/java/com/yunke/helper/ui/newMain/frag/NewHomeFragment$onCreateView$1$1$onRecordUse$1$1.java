package com.yunke.helper.ui.newMain.frag;
final synthetic class NewHomeFragment$onCreateView$1$1$onRecordUse$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function2 {

    NewHomeFragment$onCreateView$1$1$onRecordUse$1$1(Object p2)
    {
        super(2, p2);
        return;
    }

    public final void a(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel) this.receiver).l(p2, p3);
        return;
    }

    public final String getName()
    {
        return "recordUse";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel);
    }

    public final String getSignature()
    {
        return "recordUse(Ljava/lang/String;I)V";
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
