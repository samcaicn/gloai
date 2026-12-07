package com.yunke.helper.ui.newMain.frag;
final synthetic class NewTaskFragment$onCreateView$2$1$onDateSelected$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    NewTaskFragment$onCreateView$2$1$onDateSelected$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(java.time.LocalDate p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        com.yunke.helper.ui.newMain.frag.NewTaskFragment.p(((com.yunke.helper.ui.newMain.frag.NewTaskFragment) this.receiver), p2);
        return;
    }

    public final String getName()
    {
        return "onDateSelected";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.frag.NewTaskFragment);
    }

    public final String getSignature()
    {
        return "onDateSelected(Ljava/time/LocalDate;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.time.LocalDate) p1));
        return kotlin.Unit.INSTANCE;
    }
}
