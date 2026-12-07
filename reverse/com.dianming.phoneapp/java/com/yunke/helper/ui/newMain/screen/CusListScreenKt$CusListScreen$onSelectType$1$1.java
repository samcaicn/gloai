package com.yunke.helper.ui.newMain.screen;
final synthetic class CusListScreenKt$CusListScreen$onSelectType$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    CusListScreenKt$CusListScreen$onSelectType$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.model.NoReplyType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.newMain.viewModel.CusListViewModel) this.receiver).k(p2);
        return;
    }

    public final String getName()
    {
        return "selectTabType";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.viewModel.CusListViewModel);
    }

    public final String getSignature()
    {
        return "selectTabType(Lcom/yunke/helper/ui/newMain/model/NoReplyType;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.model.NoReplyType) p1));
        return kotlin.Unit.INSTANCE;
    }
}
