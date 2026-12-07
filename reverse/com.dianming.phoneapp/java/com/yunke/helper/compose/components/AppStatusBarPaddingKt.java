package com.yunke.helper.compose.components;
public final class AppStatusBarPaddingKt {

    public static final androidx.compose.ui.Modifier appStatusBarPadding(androidx.compose.ui.Modifier p8, androidx.compose.runtime.Composer p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "<this>");
        p9.startReplaceableGroup(-809029765);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-809029765, p10, -1, "com.yunke.helper.compose.components.appStatusBarPadding (AppStatusBarPadding.kt:27)");
        }
        boolean v10_3 = ((android.content.Context) p9.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()));
        p9.startReplaceableGroup(-492369756);
        androidx.compose.ui.unit.Density v0_2 = p9.rememberedValue();
        if (v0_2 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
            v0_2 = Integer.valueOf(z2.a.c(v10_3));
            p9.updateRememberedValue(v0_2);
        }
        p9.endReplaceableGroup();
        androidx.compose.ui.Modifier v8_1 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(p8, 0, ((androidx.compose.ui.unit.Density) p9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity())).toDp-u2uoSUM(((Number) v0_2).intValue()), 0, 0, 13, 0);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        p9.endReplaceableGroup();
        return v8_1;
    }
}
