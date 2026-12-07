package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryContent$onCardAction$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic kotlin.jvm.functions.Function2 b;
    final synthetic androidx.compose.runtime.MutableState c;

    MaterialLibraryScreenKt$MaterialLibraryContent$onCardAction$1$1(kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function2 p2, androidx.compose.runtime.MutableState p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(2);
        return;
    }

    public final void a(String p3, com.yunke.helper.ui.newMain.material.model.MaterialActionType p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        kotlin.jvm.functions.Function2 v0_4 = com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$onCardAction$1$1$WhenMappings.a[p4.ordinal()];
        if (v0_4 == 1) {
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.access$MaterialLibraryContent$lambda$25(this.c, p3);
            return;
        } else {
            if (v0_4 == 2) {
                this.a.invoke(p3);
                return;
            } else {
                kotlin.jvm.functions.Function1 v4_3 = p4.b();
                if (v4_3 != null) {
                    this.b.invoke(p3, v4_3);
                }
                return;
            }
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((com.yunke.helper.ui.newMain.material.model.MaterialActionType) p2));
        return kotlin.Unit.INSTANCE;
    }
}
