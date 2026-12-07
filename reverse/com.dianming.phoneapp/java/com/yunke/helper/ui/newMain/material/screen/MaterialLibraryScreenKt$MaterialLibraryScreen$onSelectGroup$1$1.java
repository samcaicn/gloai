package com.yunke.helper.ui.newMain.material.screen;
final synthetic class MaterialLibraryScreenKt$MaterialLibraryScreen$onSelectGroup$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    MaterialLibraryScreenKt$MaterialLibraryScreen$onSelectGroup$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(Integer p2)
    {
        ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel) this.receiver).K(p2);
        return;
    }

    public final String getName()
    {
        return "selectGroup";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel);
    }

    public final String getSignature()
    {
        return "selectGroup(Ljava/lang/Integer;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
