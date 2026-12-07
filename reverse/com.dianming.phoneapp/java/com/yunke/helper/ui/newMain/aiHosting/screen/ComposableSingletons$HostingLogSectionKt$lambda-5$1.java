package com.yunke.helper.ui.newMain.aiHosting.screen;
final class ComposableSingletons$HostingLogSectionKt$lambda-5$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt$lambda-5$1 a;

    static ComposableSingletons$HostingLogSectionKt$lambda-5$1()
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt$lambda-5$1.a = new com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt$lambda-5$1();
        return;
    }

    ComposableSingletons$HostingLogSectionKt$lambda-5$1()
    {
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p9, androidx.compose.runtime.Composer p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$this$item");
        if (((p11 & 81) == 16) && (p10.getSkipping())) {
            p10.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2140555964, p11, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt.lambda-5.<anonymous> (HostingLogSection.kt:1381)");
            }
            int v11_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v11_2.w1(), 0, 2, 0), com.yunke.helper.compose.theme.AppColors.a.G0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(0, 0, v11_2.v1(), v11_2.v1(), 3, 0)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), p10, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
