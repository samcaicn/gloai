package com.yunke.helper.ui.newMain.screen;
final class HomeScreenKt$HomeScreen$onCardAction$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function2 a;

    HomeScreenKt$HomeScreen$onCardAction$1$1(kotlin.jvm.functions.Function2 p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(String p2, com.yunke.helper.ui.newMain.material.model.MaterialActionType p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        Integer v3_1 = p3.b();
        if (v3_1 != null) {
            this.a.invoke(p2, v3_1);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((com.yunke.helper.ui.newMain.material.model.MaterialActionType) p2));
        return kotlin.Unit.INSTANCE;
    }
}
