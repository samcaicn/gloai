package com.yunke.helper.ui.newMain.screen;
final class MaterialRecommendSectionKt$materialRecommendSection$12$onRowAction$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic kotlin.jvm.functions.Function2 e;

    MaterialRecommendSectionKt$materialRecommendSection$12$onRowAction$1$1(kotlin.jvm.functions.Function1 p1, com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function2 p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialActionType p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel v0_5 = com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$12$onRowAction$1$1$WhenMappings.a[p3.ordinal()];
        if (v0_5 == 1) {
            this.a.invoke(this.b);
            return;
        } else {
            if (v0_5 == 2) {
                this.c.invoke(this.b);
                return;
            } else {
                if (v0_5 == 3) {
                    this.d.invoke(this.b);
                    return;
                } else {
                    this.e.invoke(this.b.j(), p3);
                    return;
                }
            }
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialActionType) p1));
        return kotlin.Unit.INSTANCE;
    }
}
