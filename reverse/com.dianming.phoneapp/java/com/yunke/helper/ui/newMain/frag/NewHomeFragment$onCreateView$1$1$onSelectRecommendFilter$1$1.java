package com.yunke.helper.ui.newMain.frag;
final synthetic class NewHomeFragment$onCreateView$1$1$onSelectRecommendFilter$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    NewHomeFragment$onCreateView$1$1$onSelectRecommendFilter$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel) this.receiver).n(p2);
        return;
    }

    public final String getName()
    {
        return "selectRecommendFilter";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel);
    }

    public final String getSignature()
    {
        return "selectRecommendFilter(Lcom/yunke/helper/ui/newMain/material/model/MaterialRecommendFilter;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter) p1));
        return kotlin.Unit.INSTANCE;
    }
}
