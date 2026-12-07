package com.yunke.helper.ui.newMain.material.screen;
final synthetic class MaterialLibraryScreenKt$MaterialLibraryScreen$onGroupDragEnd$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    MaterialLibraryScreenKt$MaterialLibraryScreen$onGroupDragEnd$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(boolean p2)
    {
        ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel) this.receiver).E(p2);
        return;
    }

    public final String getName()
    {
        return "onGroupDragEnd";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel);
    }

    public final String getSignature()
    {
        return "onGroupDragEnd(Z)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
