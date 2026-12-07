package com.yunke.helper.ui.newMain.material.screen;
final synthetic class MaterialEditScreenKt$MaterialEditScreen$onAddTextMessage$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    MaterialEditScreenKt$MaterialEditScreen$onAddTextMessage$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel) this.receiver).n(p2);
        return;
    }

    public final String getName()
    {
        return "addTextMessage";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel);
    }

    public final String getSignature()
    {
        return "addTextMessage(Ljava/lang/String;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((String) p1));
        return kotlin.Unit.INSTANCE;
    }
}
