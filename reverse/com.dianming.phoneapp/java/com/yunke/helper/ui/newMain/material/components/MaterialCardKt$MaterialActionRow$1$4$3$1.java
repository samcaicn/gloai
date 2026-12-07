package com.yunke.helper.ui.newMain.material.components;
final class MaterialCardKt$MaterialActionRow$1$4$3$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic androidx.compose.runtime.MutableState b;

    MaterialCardKt$MaterialActionRow$1$4$3$1(kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialActionType p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.access$MaterialActionRow$lambda$23$lambda$18(this.b, 0);
        this.a.invoke(p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialActionType) p1));
        return kotlin.Unit.INSTANCE;
    }
}
