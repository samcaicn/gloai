package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingOverlayKt$HostingOverlay$1$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic boolean a;
    final synthetic Integer b;
    final synthetic int c;
    final synthetic kotlin.jvm.functions.Function2 d;

    HostingOverlayKt$HostingOverlay$1$4(boolean p1, Integer p2, int p3, kotlin.jvm.functions.Function2 p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.compose.animation.AnimatedVisibilityScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.animation.AnimatedVisibilityScope p24, androidx.compose.runtime.Composer p25, int p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(927644902, p26, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlay.<anonymous>.<anonymous> (HostingOverlay.kt:80)");
        }
        androidx.compose.runtime.SkippableUpdater v1_18;
        androidx.compose.runtime.SkippableUpdater v1_1 = com.yunke.helper.compose.theme.AppDimensions.a;
        int v11_0 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(v1_1.f6(), v1_1.f6(), 0, 0, 12, 0);
        if (!this.a) {
            v1_18 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
        } else {
            v1_18 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(com.yunke.helper.compose.theme.AppColors.a.n0()), androidx.compose.ui.graphics.Color.box-impl(androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU())})), 0, 0, 0, 14, 0), v11_0, 0, 4, 0), v11_0);
        }
        androidx.compose.runtime.SkippableUpdater v1_25 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v1_18, com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt$HostingOverlay$1$4$1.a, p25, 48);
        androidx.compose.ui.platform.ViewConfiguration v4_15 = this.b;
        int v11_1 = this.c;
        kotlin.jvm.functions.Function2 v12_1 = this.d;
        p25.startReplaceableGroup(733328855);
        androidx.compose.ui.Alignment$Companion v13_1 = androidx.compose.ui.Alignment.Companion;
        androidx.compose.runtime.Composer v5_13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v13_1.getTopStart(), 0, p25, 0);
        p25.startReplaceableGroup(-1323940314);
        int v7_5 = ((androidx.compose.ui.unit.Density) p25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v9_4 = ((androidx.compose.ui.unit.LayoutDirection) p25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v10_4 = ((androidx.compose.ui.platform.ViewConfiguration) p25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v16_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
        kotlin.jvm.functions.Function2 v6_9 = v16_1.getConstructor();
        androidx.compose.runtime.SkippableUpdater v1_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_25);
        if (p25.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        p25.startReusableNode();
        if (!p25.getInserting()) {
            p25.useNode();
        } else {
            p25.createNode(v6_9);
        }
        boolean v0_1;
        int v14_2;
        p25.disableReusing();
        kotlin.jvm.functions.Function2 v6_0 = androidx.compose.runtime.Updater.constructor-impl(p25);
        androidx.compose.runtime.Updater.set-impl(v6_0, v5_13, v16_1.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v6_0, v7_5, v16_1.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v6_0, v9_4, v16_1.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v6_0, v10_4, v16_1.getSetViewConfiguration());
        p25.enableReusing();
        v1_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p25)), p25, Integer.valueOf(0));
        p25.startReplaceableGroup(2058660585);
        p25.startReplaceableGroup(453384906);
        if (v4_15 == null) {
            v14_2 = 1;
            v0_1 = 0;
        } else {
            v14_2 = 1;
            v0_1 = 0;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v4_15.intValue(), p25, ((v11_1 >> 6) & 14)), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, p25, 25016, 104);
        }
        p25.endReplaceableGroup();
        boolean v0_2 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, v0_1, v14_2, 0);
        p25.startReplaceableGroup(-483455358);
        androidx.compose.runtime.SkippableUpdater v1_9 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v13_1.getStart(), p25, 0);
        p25.startReplaceableGroup(-1323940314);
        Integer v2_6 = ((androidx.compose.ui.unit.Density) p25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v3_6 = ((androidx.compose.ui.unit.LayoutDirection) p25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.platform.ViewConfiguration v4_8 = ((androidx.compose.ui.platform.ViewConfiguration) p25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.runtime.Composer v5_7 = v16_1.getConstructor();
        boolean v0_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_2);
        if (p25.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        p25.startReusableNode();
        if (!p25.getInserting()) {
            p25.useNode();
        } else {
            p25.createNode(v5_7);
        }
        p25.disableReusing();
        androidx.compose.runtime.Composer v5_9 = androidx.compose.runtime.Updater.constructor-impl(p25);
        androidx.compose.runtime.Updater.set-impl(v5_9, v1_9, v16_1.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v5_9, v2_6, v16_1.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v5_9, v3_6, v16_1.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v5_9, v4_8, v16_1.getSetViewConfiguration());
        p25.enableReusing();
        v0_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p25)), p25, Integer.valueOf(0));
        p25.startReplaceableGroup(2058660585);
        v12_1.invoke(p25, Integer.valueOf(((v11_1 >> 12) & 14)));
        p25.endReplaceableGroup();
        p25.endNode();
        p25.endReplaceableGroup();
        p25.endReplaceableGroup();
        p25.endReplaceableGroup();
        p25.endNode();
        p25.endReplaceableGroup();
        p25.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
