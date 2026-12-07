package com.yunke.helper.ui.newMain.screen;
final class WorkBenchScreenKt$WorkBenchScreen$4$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.List a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;
    final synthetic kotlin.jvm.functions.Function1 d;

    WorkBenchScreenKt$WorkBenchScreen$4$1$2(java.util.List p1, kotlin.jvm.functions.Function0 p2, int p3, kotlin.jvm.functions.Function1 p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyListScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "$this$LazyColumn");
        kotlin.jvm.functions.Function0 v3 = this.b;
        int v9 = this.c;
        kotlin.jvm.functions.Function1 v6 = this.d;
        java.util.Iterator v2_2 = this.a.iterator();
        int v11 = 0;
        while (v2_2.hasNext()) {
            androidx.compose.runtime.internal.ComposableLambda v4_1 = v2_2.next();
            int v12 = (v11 + 1);
            if (v11 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            androidx.compose.runtime.internal.ComposableLambda v4_2 = ((com.yunke.helper.ui.newMain.model.WorkSection) v4_1);
            String v5_1 = new StringBuilder();
            v5_1.append("header_");
            v5_1.append(v11);
            p17.item(v5_1.toString(), "sectionHeader", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-612055708, 1, new com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$4$1$2$1$1(v4_2, v11, v3, v9)));
            java.util.List v8_2 = kotlin.collections.CollectionsKt.chunked(v4_2.h(), 4);
            java.util.Iterator v14 = v8_2.iterator();
            int v7_4 = 0;
            while (v14.hasNext()) {
                androidx.compose.runtime.internal.ComposableLambda v4_5 = v14.next();
                int v15 = (v7_4 + 1);
                if (v7_4 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                String v5_5 = ((java.util.List) v4_5);
                androidx.compose.runtime.internal.ComposableLambda v4_7 = new StringBuilder();
                v4_7.append("row_");
                v4_7.append(v11);
                v4_7.append("_");
                v4_7.append(v7_4);
                p17.item(v4_7.toString(), "toolRow", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(577939805, 1, new com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$4$1$2$1$2$1(v5_5, v6, v7_4, v8_2, v9)));
                v7_4 = v15;
            }
            v11 = v12;
        }
        return;
    }
}
