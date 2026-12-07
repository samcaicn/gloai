package com.yunke.helper.compose.components;
public final class BgScrollTranslationKt {

    public static final synthetic int access$bgScrollWithList$lambda$3(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.compose.components.BgScrollTranslationKt.bgScrollWithList$lambda$3(p0);
    }

    public static final androidx.compose.ui.Modifier bgScrollWithList(androidx.compose.ui.Modifier p5, androidx.compose.foundation.lazy.LazyListState p6, androidx.compose.runtime.Composer p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "listState");
        p7.startReplaceableGroup(-488614313);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-488614313, p8, -1, "com.yunke.helper.compose.components.bgScrollWithList (BgScrollTranslation.kt:37)");
        }
        p7.startReplaceableGroup(-492369756);
        androidx.compose.runtime.snapshots.SnapshotStateMap v1_0 = p7.rememberedValue();
        androidx.compose.runtime.Composer$Companion v2_1 = androidx.compose.runtime.Composer.Companion;
        if (v1_0 == v2_1.getEmpty()) {
            v1_0 = androidx.compose.runtime.SnapshotStateKt.mutableStateMapOf();
            p7.updateRememberedValue(v1_0);
        }
        p7.endReplaceableGroup();
        androidx.compose.runtime.snapshots.SnapshotStateMap v1_1 = ((androidx.compose.runtime.snapshots.SnapshotStateMap) v1_0);
        androidx.compose.runtime.State v8_2 = ((p8 >> 3) & 14);
        p7.startReplaceableGroup(511388516);
        int v3_3 = (p7.changed(p6) | p7.changed(v1_1));
        kotlin.jvm.functions.Function2 v4_1 = p7.rememberedValue();
        if ((v3_3 != 0) || (v4_1 == v2_1.getEmpty())) {
            v4_1 = new com.yunke.helper.compose.components.BgScrollTranslationKt$a(p6, v1_1, 0);
            p7.updateRememberedValue(v4_1);
        }
        p7.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(p6, ((kotlin.jvm.functions.Function2) v4_1), p7, (v8_2 | 64));
        p7.startReplaceableGroup(-492369756);
        androidx.compose.runtime.State v8_4 = p7.rememberedValue();
        if (v8_4 == v2_1.getEmpty()) {
            v8_4 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new com.yunke.helper.compose.components.BgScrollTranslationKt$c(p6, v1_1));
            p7.updateRememberedValue(v8_4);
        }
        p7.endReplaceableGroup();
        androidx.compose.runtime.State v8_7 = ((androidx.compose.runtime.State) v8_4);
        p7.startReplaceableGroup(1157296644);
        boolean v6_2 = p7.changed(v8_7);
        kotlin.jvm.functions.Function1 v0_5 = p7.rememberedValue();
        if ((v6_2) || (v0_5 == v2_1.getEmpty())) {
            v0_5 = new com.yunke.helper.compose.components.BgScrollTranslationKt$b(v8_7);
            p7.updateRememberedValue(v0_5);
        }
        p7.endReplaceableGroup();
        androidx.compose.ui.Modifier v5_1 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(p5, ((kotlin.jvm.functions.Function1) v0_5));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        p7.endReplaceableGroup();
        return v5_1;
    }

    private static final int bgScrollWithList$lambda$3(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).intValue();
    }
}
