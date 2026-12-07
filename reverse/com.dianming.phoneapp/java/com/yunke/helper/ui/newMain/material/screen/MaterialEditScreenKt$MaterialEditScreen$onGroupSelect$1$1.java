package com.yunke.helper.ui.newMain.material.screen;
final synthetic class MaterialEditScreenKt$MaterialEditScreen$onGroupSelect$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    MaterialEditScreenKt$MaterialEditScreen$onGroupSelect$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel) this.receiver).D(p2);
        return;
    }

    public final String getName()
    {
        return "onGroupSelect";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel);
    }

    public final String getSignature()
    {
        return "onGroupSelect(Lcom/yunke/helper/ui/newMain/material/model/MaterialGroupUiModel;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
