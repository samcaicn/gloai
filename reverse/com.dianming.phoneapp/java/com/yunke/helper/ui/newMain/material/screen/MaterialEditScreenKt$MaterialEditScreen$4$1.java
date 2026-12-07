package com.yunke.helper.ui.newMain.material.screen;
final synthetic class MaterialEditScreenKt$MaterialEditScreen$4$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    MaterialEditScreenKt$MaterialEditScreen$4$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(int p2)
    {
        ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel) this.receiver).G(p2);
        return;
    }

    public final String getName()
    {
        return "removeMessage";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel);
    }

    public final String getSignature()
    {
        return "removeMessage(I)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Number) p1).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
