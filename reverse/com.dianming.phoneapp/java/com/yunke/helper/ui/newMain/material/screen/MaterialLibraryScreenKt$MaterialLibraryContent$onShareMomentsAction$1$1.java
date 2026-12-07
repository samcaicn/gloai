package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryContent$onShareMomentsAction$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic kotlin.jvm.functions.Function2 b;

    MaterialLibraryScreenKt$MaterialLibraryContent$onShareMomentsAction$1$1(kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function2 p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "row");
        kotlin.jvm.functions.Function1 v0_4 = com.yunke.helper.ui.newMain.material.model.MaterialActionType.d.b();
        if (v0_4 != null) {
            this.b.invoke(p4.m(), Integer.valueOf(v0_4.intValue()));
        }
        this.a.invoke(p4);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
