package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialTopBar$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialViewType a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;
    final synthetic kotlin.jvm.functions.Function0 d;

    MaterialLibraryScreenKt$MaterialTopBar$1(com.yunke.helper.ui.newMain.material.model.MaterialViewType p1, kotlin.jvm.functions.Function0 p2, int p3, kotlin.jvm.functions.Function0 p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-232349999, p19, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialTopBar.<anonymous> (MaterialLibraryScreen.kt:781)");
            }
            int v2_12 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            int v3_4 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v10 = com.yunke.helper.compose.theme.AppDimensions.a;
            String v4_4 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v3_4, 0, 0, v10.Gb(), 0, 11, 0);
            String v5_3 = this.a;
            kotlin.jvm.functions.Function0 v6_1 = this.b;
            int v7_1 = this.c;
            kotlin.jvm.functions.Function0 v8_1 = this.d;
            p18.startReplaceableGroup(693286680);
            int v2_13 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v2_12, p18, 48);
            p18.startReplaceableGroup(-1323940314);
            Integer v9_7 = ((androidx.compose.ui.unit.Density) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v12_2 = ((androidx.compose.ui.unit.LayoutDirection) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v14 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v15_0 = v14.getConstructor();
            String v4_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_4);
            if (p18.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p18.startReusableNode();
            if (!p18.getInserting()) {
                p18.useNode();
            } else {
                p18.createNode(v15_0);
            }
            p18.disableReusing();
            androidx.compose.runtime.Composer v15_1 = androidx.compose.runtime.Updater.constructor-impl(p18);
            androidx.compose.runtime.Updater.set-impl(v15_1, v2_13, v14.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_1, v9_7, v14.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_1, v12_2, v14.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_1, v13_2, v14.getSetViewConfiguration());
            p18.enableReusing();
            v4_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p18)), p18, Integer.valueOf(0));
            p18.startReplaceableGroup(2058660585);
            p18.startReplaceableGroup(-495154772);
            if (v5_3 == com.yunke.helper.ui.newMain.material.model.MaterialViewType.h) {
                com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.access$TopBarAction(2131231613, "管理分组", v6_1, p18, ((v7_1 & 896) | 48));
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_4, v10.Hb()), p18, 6);
            }
            p18.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.access$TopBarAction(2131231603, "新建素材", v8_1, p18, (((v7_1 >> 3) & 896) | 48));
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
