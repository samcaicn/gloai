package com.yunke.helper.ui.newMain.screen;
final class CusListScreenKt$WakeupTopBar$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;

    CusListScreenKt$WakeupTopBar$1(kotlin.jvm.functions.Function0 p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p18, int p19)
    {
        if (((p19 & 11) == 2) && (p18.getSkipping())) {
            p18.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1846612388, p19, -1, "com.yunke.helper.ui.newMain.screen.WakeupTopBar.<anonymous> (CusListScreen.kt:281)");
            }
            int v8_1 = androidx.compose.ui.Modifier.Companion;
            boolean v0_5 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v2_7 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v8_1, 0, 0, v0_5.Se(), 0, 11, 0), v0_5.pf()), 0, 0, 0, this.a, 7, 0);
            int v3_5 = androidx.compose.ui.Alignment.Companion.getCenter();
            p18.startReplaceableGroup(733328855);
            int v3_6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_5, 0, p18, 6);
            p18.startReplaceableGroup(-1323940314);
            int v4_7 = ((androidx.compose.ui.unit.Density) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_3 = ((androidx.compose.ui.unit.LayoutDirection) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_5 = ((androidx.compose.ui.platform.ViewConfiguration) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v10_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v11_2 = v10_2.getConstructor();
            androidx.compose.ui.Modifier v2_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_7);
            if (p18.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p18.startReusableNode();
            if (!p18.getInserting()) {
                p18.useNode();
            } else {
                p18.createNode(v11_2);
            }
            p18.disableReusing();
            androidx.compose.runtime.Composer v11_3 = androidx.compose.runtime.Updater.constructor-impl(p18);
            androidx.compose.runtime.Updater.set-impl(v11_3, v3_6, v10_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_3, v4_7, v10_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_3, v6_3, v10_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_3, v9_5, v10_2.getSetViewConfiguration());
            p18.enableReusing();
            v2_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p18)), p18, Integer.valueOf(0));
            p18.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231958, p18, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v8_1, v0_5.vh(), v0_5.uh()), 0, 0, 0, 0, p18, 440, 120);
            p18.endReplaceableGroup();
            p18.endNode();
            p18.endReplaceableGroup();
            p18.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
