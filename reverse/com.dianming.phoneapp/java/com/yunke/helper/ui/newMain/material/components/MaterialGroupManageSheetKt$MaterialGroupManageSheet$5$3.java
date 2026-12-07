package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.List a;
    final synthetic androidx.compose.runtime.MutableState b;
    final synthetic androidx.compose.runtime.MutableState c;
    final synthetic Integer d;
    final synthetic kotlin.jvm.functions.Function2 e;
    final synthetic int f;
    final synthetic kotlin.jvm.functions.Function1 g;
    final synthetic kotlin.jvm.functions.Function1 h;

    MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3(java.util.List p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3, Integer p4, kotlin.jvm.functions.Function2 p5, int p6, kotlin.jvm.functions.Function1 p7, kotlin.jvm.functions.Function1 p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyListScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p13)
    {
        androidx.compose.runtime.internal.ComposableLambda v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$this$LazyColumn");
        int v2_0 = this.a;
        int v0_2 = com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$1.a;
        int v3_1 = this.b;
        androidx.compose.runtime.MutableState v4 = this.c;
        Integer v5 = this.d;
        kotlin.jvm.functions.Function2 v6 = this.e;
        int v7 = this.f;
        kotlin.jvm.functions.Function1 v8 = this.g;
        kotlin.jvm.functions.Function1 v9 = this.h;
        int v10 = v2_0.size();
        if (v0_2 == 0) {
            v1_0 = 0;
        } else {
            v1_0 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$invoke$$inlined$itemsIndexed$1(v0_2, v2_0);
        }
        p13.items(v10, v1_0, new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$invoke$$inlined$itemsIndexed$2(v2_0), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1091073711, 1, new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$invoke$$inlined$itemsIndexed$3(v2_0, v3_1, v4, v5, v6, v7, v8, v9)));
        return;
    }
}
