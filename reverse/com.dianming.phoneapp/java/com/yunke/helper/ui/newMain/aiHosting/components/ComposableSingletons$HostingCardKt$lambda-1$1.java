package com.yunke.helper.ui.newMain.aiHosting.components;
final class ComposableSingletons$HostingCardKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.newMain.aiHosting.components.ComposableSingletons$HostingCardKt$lambda-1$1 a;

    static ComposableSingletons$HostingCardKt$lambda-1$1()
    {
        com.yunke.helper.ui.newMain.aiHosting.components.ComposableSingletons$HostingCardKt$lambda-1$1.a = new com.yunke.helper.ui.newMain.aiHosting.components.ComposableSingletons$HostingCardKt$lambda-1$1();
        return;
    }

    ComposableSingletons$HostingCardKt$lambda-1$1()
    {
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p2, androidx.compose.runtime.Composer p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$this$HostingCard");
        if (((p4 & 81) == 16) && (p3.getSkipping())) {
            p3.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1560430820, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.components.ComposableSingletons$HostingCardKt.lambda-1.<anonymous> (HostingCard.kt:53)");
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.layout.BoxScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
