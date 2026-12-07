package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialMomentsList$1$3$onRowMediaClick$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel a;
    final synthetic kotlin.jvm.functions.Function2 b;

    MaterialLibraryScreenKt$MaterialMomentsList$1$3$onRowMediaClick$1$1(com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p1, kotlin.jvm.functions.Function2 p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "media");
        java.util.List v0_2 = this.a.j();
        kotlin.jvm.functions.Function2 v1 = this.b;
        java.util.Iterator v2 = v0_2.iterator();
        int v4 = 0;
        while (v2.hasNext()) {
            if (((com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel) v2.next()) != p7) {
                v4++;
            }
            v1.invoke(v0_2, Integer.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(v4, 0)));
            return;
        }
        v4 = -1;
        v1.invoke(v0_2, Integer.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(v4, 0)));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
