package com.yunke.helper.ui.newMain.material.screen;
final synthetic class MaterialLibraryScreenKt$MaterialLibraryScreen$onRefresh$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function0 {

    MaterialLibraryScreenKt$MaterialLibraryScreen$onRefresh$1$1(Object p2)
    {
        super(0, p2);
        return;
    }

    public final String getName()
    {
        return "refresh";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel);
    }

    public final String getSignature()
    {
        return "refresh()V";
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel) this.receiver).I();
        return;
    }
}
