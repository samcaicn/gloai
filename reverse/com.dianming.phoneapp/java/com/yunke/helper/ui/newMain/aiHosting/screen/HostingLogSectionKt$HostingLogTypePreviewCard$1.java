package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingLogSectionKt$HostingLogTypePreviewCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.List a;

    HostingLogSectionKt$HostingLogTypePreviewCard$1(java.util.List p1)
    {
        this.a = p1;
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
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$this$LazyColumn");
        p8.item("log_header", "logHeader", com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt.INSTANCE.getLambda-4$ui_yxz_dRelease());
        kotlin.jvm.functions.Function3 v0_1 = this.a.iterator();
        String v1_0 = 0;
        while (v0_1.hasNext()) {
            String v2_3 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) v0_1.next());
            if ((v1_0 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0.J(), v2_3.J()))) {
                String v4_2 = v2_3.Q();
                int v5_2 = new StringBuilder();
                v5_2.append("log_date_");
                v5_2.append(v4_2);
                p8.item(v5_2.toString(), "logDate", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1189344188, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTypePreviewCard$1$1$1(v2_3, v1_0)));
            }
            p8.item(v2_3.Q(), "logRow", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1072876031, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTypePreviewCard$1$1$2(v2_3)));
            v1_0 = v2_3;
        }
        p8.item("log_card_end", "logEnd", com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt.INSTANCE.getLambda-5$ui_yxz_dRelease());
        return;
    }
}
