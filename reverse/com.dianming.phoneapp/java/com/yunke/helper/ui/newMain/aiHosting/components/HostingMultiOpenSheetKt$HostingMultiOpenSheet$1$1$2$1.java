package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingMultiOpenSheetKt$HostingMultiOpenSheet$1$1$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.List a;
    final synthetic kotlin.jvm.functions.Function2 b;
    final synthetic int c;

    HostingMultiOpenSheetKt$HostingMultiOpenSheet$1$1$2$1(java.util.List p1, kotlin.jvm.functions.Function2 p2, int p3)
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
        int v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$this$LazyColumn");
        androidx.compose.runtime.internal.ComposableLambda v0_3 = this.a;
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheet$1$1$2$1$invoke$$inlined$itemsIndexed$2 v1_2 = com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheet$1$1$2$1$1.a;
        int v2_1 = this.b;
        int v3 = this.c;
        int v4 = v0_3.size();
        if (v1_2 == null) {
            v5_1 = 0;
        } else {
            v5_1 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheet$1$1$2$1$invoke$$inlined$itemsIndexed$1(v1_2, v0_3);
        }
        p8.items(v4, v5_1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheet$1$1$2$1$invoke$$inlined$itemsIndexed$2(v0_3), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1091073711, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheet$1$1$2$1$invoke$$inlined$itemsIndexed$3(v0_3, v2_1, v3)));
        return;
    }
}
