package com.yunke.helper.compose.components.pullrefresh;
final class PullToRefreshKt$e extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic boolean a;
    final synthetic float b;
    final synthetic long c;
    final synthetic int d;
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState e;

    PullToRefreshKt$e(boolean p1, float p2, long p3, int p5, com.yunke.helper.compose.components.pullrefresh.PullRefreshState p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p5;
        this.e = p6;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p20, int p21)
    {
        if (((p21 & 11) == 2) && (p20.getSkipping())) {
            p20.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1612595052, p21, -1, "com.yunke.helper.compose.components.pullrefresh.PullRefreshIndicator.<anonymous> (PullToRefresh.kt:282)");
            }
            float v1_4 = androidx.compose.ui.Alignment.Companion.getCenter();
            int v2_7 = androidx.compose.ui.Modifier.Companion;
            float v3_3 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_7, 0, 1, 0);
            androidx.compose.ui.Modifier v4_4 = this.a;
            int v6_2 = this.b;
            int v7_2 = this.c;
            int v9_1 = this.d;
            int v10_1 = this.e;
            p20.startReplaceableGroup(733328855);
            float v1_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_4, 0, p20, 6);
            p20.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v11_5 = ((androidx.compose.ui.unit.Density) p20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v13_2 = ((androidx.compose.ui.unit.LayoutDirection) p20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) p20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v15 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v12_1 = v15.getConstructor();
            float v3_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_3);
            if (p20.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p20.startReusableNode();
            if (!p20.getInserting()) {
                p20.useNode();
            } else {
                p20.createNode(v12_1);
            }
            p20.disableReusing();
            androidx.compose.runtime.Composer v12_2 = androidx.compose.runtime.Updater.constructor-impl(p20);
            androidx.compose.runtime.Updater.set-impl(v12_2, v1_5, v15.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_2, v11_5, v15.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_2, v13_2, v15.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_2, v14_2, v15.getSetViewConfiguration());
            p20.enableReusing();
            v3_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p20)), p20, Integer.valueOf(0));
            p20.startReplaceableGroup(2058660585);
            if (v4_4 == null) {
                boolean v0_13 = v7_2;
                p20.startReplaceableGroup(-841267897);
                com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.access$CircularArrowIndicator-3IgeMak(v10_1.q(), v0_13, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_7, v6_2), p20, (((v9_1 >> 9) & 112) | 384), 0);
                p20.endReplaceableGroup();
            } else {
                p20.startReplaceableGroup(-841268122);
                androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_7, v6_2), v7_2, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4612811918334230528)), 0, 0, p20, (((v9_1 >> 9) & 112) | 390), 24);
                p20.endReplaceableGroup();
            }
            p20.endReplaceableGroup();
            p20.endNode();
            p20.endReplaceableGroup();
            p20.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
