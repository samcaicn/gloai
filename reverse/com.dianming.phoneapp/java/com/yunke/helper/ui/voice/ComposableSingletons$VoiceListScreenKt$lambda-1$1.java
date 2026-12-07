package com.yunke.helper.ui.voice;
final class ComposableSingletons$VoiceListScreenKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.voice.ComposableSingletons$VoiceListScreenKt$lambda-1$1 a;

    static ComposableSingletons$VoiceListScreenKt$lambda-1$1()
    {
        com.yunke.helper.ui.voice.ComposableSingletons$VoiceListScreenKt$lambda-1$1.a = new com.yunke.helper.ui.voice.ComposableSingletons$VoiceListScreenKt$lambda-1$1();
        return;
    }

    ComposableSingletons$VoiceListScreenKt$lambda-1$1()
    {
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p11, androidx.compose.runtime.Composer p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$this$item");
        if (((p13 & 81) == 16) && (p12.getSkipping())) {
            p12.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2134440369, p13, -1, "com.yunke.helper.ui.voice.ComposableSingletons$VoiceListScreenKt.lambda-1.<anonymous> (VoiceListScreen.kt:138)");
            }
            boolean v11_8 = androidx.compose.ui.Alignment.Companion.getCenter();
            androidx.compose.ui.Modifier$Companion v13_1 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Modifier v0_6 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v13_1, 0, 1, 0), com.yunke.helper.compose.theme.AppDimensions.a.Xe());
            p12.startReplaceableGroup(733328855);
            boolean v11_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v11_8, 0, p12, 6);
            p12.startReplaceableGroup(-1323940314);
            long v1_9 = ((androidx.compose.ui.unit.Density) p12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            float v3_3 = ((androidx.compose.ui.unit.LayoutDirection) p12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v4_3 = ((androidx.compose.ui.platform.ViewConfiguration) p12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v5 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v6_1 = v5.getConstructor();
            androidx.compose.ui.Modifier v0_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_6);
            if (p12.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p12.startReusableNode();
            if (!p12.getInserting()) {
                p12.useNode();
            } else {
                p12.createNode(v6_1);
            }
            p12.disableReusing();
            int v6_2 = androidx.compose.runtime.Updater.constructor-impl(p12);
            androidx.compose.runtime.Updater.set-impl(v6_2, v11_10, v5.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_2, v1_9, v5.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_2, v3_3, v5.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_2, v4_3, v5.getSetViewConfiguration());
            p12.enableReusing();
            v0_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p12)), p12, Integer.valueOf(0));
            p12.startReplaceableGroup(2058660585);
            androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v13_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 24))), com.yunke.helper.compose.theme.AppColors.a.I0(), androidx.compose.ui.unit.Dp.constructor-impl(((float) 2)), 0, 0, p12, 438, 24);
            p12.endReplaceableGroup();
            p12.endNode();
            p12.endReplaceableGroup();
            p12.endReplaceableGroup();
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
