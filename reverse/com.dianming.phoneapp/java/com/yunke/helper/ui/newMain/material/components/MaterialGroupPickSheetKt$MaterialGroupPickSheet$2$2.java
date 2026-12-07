package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.List a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;

    MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2(java.util.List p1, kotlin.jvm.functions.Function1 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyListScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p8)
    {
        int v6_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$this$LazyColumn");
        androidx.compose.runtime.internal.ComposableLambda v0_2 = this.a;
        com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2$invoke$$inlined$items$2 v1_2 = com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2$1.a;
        int v3_1 = this.b;
        int v4 = this.c;
        int v5 = v0_2.size();
        if (v1_2 == null) {
            v6_0 = 0;
        } else {
            v6_0 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2$invoke$$inlined$items$1(v1_2, v0_2);
        }
        p8.items(v5, v6_0, new com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2$invoke$$inlined$items$2(com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2$2.a, v0_2), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-632812321, 1, new com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2$invoke$$inlined$items$3(v0_2, v3_1, v4)));
        return;
    }
}
