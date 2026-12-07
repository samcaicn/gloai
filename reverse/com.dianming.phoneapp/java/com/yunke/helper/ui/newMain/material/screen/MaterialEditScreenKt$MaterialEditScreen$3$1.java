package com.yunke.helper.ui.newMain.material.screen;
final synthetic class MaterialEditScreenKt$MaterialEditScreen$3$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function2 {

    MaterialEditScreenKt$MaterialEditScreen$3$1(Object p2)
    {
        super(2, p2);
        return;
    }

    public final void a(int p2, int p3)
    {
        ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel) this.receiver).C(p2, p3);
        return;
    }

    public final String getName()
    {
        return "moveMessage";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel);
    }

    public final String getSignature()
    {
        return "moveMessage(II)V";
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((Number) p1).intValue(), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
