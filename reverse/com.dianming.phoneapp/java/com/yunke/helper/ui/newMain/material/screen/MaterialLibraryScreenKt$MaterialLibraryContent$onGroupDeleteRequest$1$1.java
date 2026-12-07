package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryContent$onGroupDeleteRequest$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic androidx.compose.runtime.MutableState b;

    MaterialLibraryScreenKt$MaterialLibraryContent$onGroupDeleteRequest$1$1(kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "group");
        if (p2.f() != 0) {
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.access$MaterialLibraryContent$lambda$44(this.b, p2);
            return;
        } else {
            this.a.invoke(Integer.valueOf(p2.g()));
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
