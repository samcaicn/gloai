package com.yunke.helper.ui.newMain.screen;
final class TaskCreateSheetKt$TaskCreateSheet$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic int b;
    final synthetic kotlin.jvm.functions.Function1 c;

    TaskCreateSheetKt$TaskCreateSheet$1(kotlin.jvm.functions.Function0 p1, int p2, kotlin.jvm.functions.Function1 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p66, int p67)
    {
        if (((p67 & 11) == 2) && (p66.getSkipping())) {
            p66.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(559747753, p67, -1, "com.yunke.helper.ui.newMain.screen.TaskCreateSheet.<anonymous> (TaskCreateSheet.kt:127)");
            }
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v1_3 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(v26.Uf(), v26.Uf(), 0, 0, 12, 0);
            java.util.List v2_3 = androidx.compose.ui.Modifier.Companion;
            int v1_16 = androidx.compose.foundation.layout.SizeKt.heightIn-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_3, 0, 1, 0), v1_3), com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.access$getTaskCreateSheetBrush$p(), v1_3, 0, 4, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl((((float) ((android.content.res.Configuration) p66.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration())).screenHeightDp) * 1062836634)), 1, 0);
            kotlin.jvm.functions.Function2 v7_16 = this.a;
            int v9_4 = this.b;
            int v10_3 = this.c;
            p66.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v27 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v28 = androidx.compose.ui.Alignment.Companion;
            int v12_9 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v27.getTop(), v28.getStart(), p66, 0);
            p66.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v15_9 = ((androidx.compose.ui.unit.Density) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function1 v3_20 = ((androidx.compose.ui.unit.LayoutDirection) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_9 = ((androidx.compose.ui.platform.ViewConfiguration) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v29 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Modifier$Companion v14_10 = v29.getConstructor();
            int v1_17 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_16);
            if (p66.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p66.startReusableNode();
            if (!p66.getInserting()) {
                p66.useNode();
            } else {
                p66.createNode(v14_10);
            }
            p66.disableReusing();
            androidx.compose.ui.Modifier$Companion v14_0 = androidx.compose.runtime.Updater.constructor-impl(p66);
            androidx.compose.runtime.Updater.set-impl(v14_0, v12_9, v29.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_0, v15_9, v29.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_0, v3_20, v29.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_0, v11_9, v29.getSetViewConfiguration());
            p66.enableReusing();
            v1_17.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p66)), p66, Integer.valueOf(0));
            p66.startReplaceableGroup(2058660585);
            int v11_1 = v28.getCenterVertically();
            int v12_2 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_3, 0, 1, 0), v26.Xe(), v26.bf(), v26.Xe(), 0, 8, 0);
            p66.startReplaceableGroup(693286680);
            int v11_2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v27.getStart(), v11_1, p66, 48);
            p66.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier$Companion v14_4 = ((androidx.compose.ui.unit.Density) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v15_2 = ((androidx.compose.ui.unit.LayoutDirection) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.unit.LayoutDirection v4_3 = ((androidx.compose.ui.platform.ViewConfiguration) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.platform.ViewConfiguration v5_1 = v29.getConstructor();
            int v12_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_2);
            if (p66.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p66.startReusableNode();
            if (!p66.getInserting()) {
                p66.useNode();
            } else {
                p66.createNode(v5_1);
            }
            p66.disableReusing();
            androidx.compose.ui.platform.ViewConfiguration v5_2 = androidx.compose.runtime.Updater.constructor-impl(p66);
            androidx.compose.runtime.Updater.set-impl(v5_2, v11_2, v29.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_2, v14_4, v29.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_2, v15_2, v29.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_2, v4_3, v29.getSetViewConfiguration());
            p66.enableReusing();
            v12_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p66)), p66, Integer.valueOf(0));
            p66.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier$Companion v34_1 = v2_3;
            kotlin.jvm.functions.Function0 v35 = v7_16;
            int v67_1 = v9_4;
            kotlin.jvm.functions.Function1 v63 = v10_3;
            androidx.compose.material.TextKt.Text--4IGK_g("任务", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.getTaskTitleBrush(), 0, v26.Cg(), androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505842, 0), p66, 6, 0, 65534);
            int v1_4 = p66;
            androidx.compose.ui.platform.ViewConfiguration v5_6 = v34_1;
            androidx.compose.ui.Modifier$Companion v14_8 = v5_6;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v5_6, 1065353216, 0, 2, 0), p66, 0);
            java.util.List v2_6 = v28.getCenter();
            kotlin.jvm.functions.Function1 v3_7 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v14_8, v26.kf()), v35, p66, ((v67_1 & 112) | 6));
            p66.startReplaceableGroup(733328855);
            java.util.List v2_7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_6, 0, p66, 6);
            p66.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.LayoutDirection v4_17 = ((androidx.compose.ui.unit.Density) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.platform.ViewConfiguration v5_10 = ((androidx.compose.ui.unit.LayoutDirection) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v6_9 = ((androidx.compose.ui.platform.ViewConfiguration) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function2 v7_2 = v29.getConstructor();
            kotlin.jvm.functions.Function1 v3_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_7);
            if (p66.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p66.startReusableNode();
            if (!p66.getInserting()) {
                p66.useNode();
            } else {
                p66.createNode(v7_2);
            }
            p66.disableReusing();
            kotlin.jvm.functions.Function2 v7_4 = androidx.compose.runtime.Updater.constructor-impl(p66);
            androidx.compose.runtime.Updater.set-impl(v7_4, v2_7, v29.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_4, v4_17, v29.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_4, v5_10, v29.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_4, v6_9, v29.getSetViewConfiguration());
            p66.enableReusing();
            v3_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_4)), v1_4, Integer.valueOf(0));
            p66.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231875, p66, 0), "关闭", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v14_8, v26.Ze()), 0, 0, 0, 0, p66, 440, 120);
            p66.endReplaceableGroup();
            p66.endNode();
            p66.endReplaceableGroup();
            p66.endReplaceableGroup();
            p66.endReplaceableGroup();
            p66.endNode();
            p66.endReplaceableGroup();
            p66.endReplaceableGroup();
            int v1_10 = androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE.weight(v14_8, 1065353216, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, p66, 0, 1), 0, 0, 0, 14, 0), v26.Xe(), 0, 2, 0));
            p66.startReplaceableGroup(-483455358);
            java.util.List v2_20 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v27.getTop(), v28.getStart(), p66, 0);
            p66.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function1 v3_16 = ((androidx.compose.ui.unit.Density) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v4_23 = ((androidx.compose.ui.unit.LayoutDirection) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_15 = ((androidx.compose.ui.platform.ViewConfiguration) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v6_11 = v29.getConstructor();
            int v1_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_10);
            if (p66.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p66.startReusableNode();
            if (!p66.getInserting()) {
                p66.useNode();
            } else {
                p66.createNode(v6_11);
            }
            p66.disableReusing();
            androidx.compose.runtime.Composer v6_12 = androidx.compose.runtime.Updater.constructor-impl(p66);
            androidx.compose.runtime.Updater.set-impl(v6_12, v2_20, v29.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_12, v3_16, v29.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_12, v4_23, v29.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_12, v5_15, v29.getSetViewConfiguration());
            p66.enableReusing();
            v1_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p66)), p66, Integer.valueOf(0));
            p66.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_8, v26.Ue()), p66, 6);
            int v1_15 = ((v67_1 & 896) | 70);
            kotlin.jvm.functions.Function1 v3_17 = v63;
            com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.access$TaskCreateGroupCard("微信任务", com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.access$getWechatCreateItems$p(), v3_17, p66, v1_15);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_8, v26.Ue()), p66, 6);
            com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.access$TaskCreateGroupCard("抖音任务", com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.access$getTiktokCreateItems$p(), v3_17, p66, v1_15);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_8, v26.Ue()), p66, 6);
            com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.access$TaskCreateGroupCard("小红书任务", com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.access$getXhsCreateItems$p(), v3_17, p66, v1_15);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_8, v26.Xe()), p66, 6);
            p66.endReplaceableGroup();
            p66.endNode();
            p66.endReplaceableGroup();
            p66.endReplaceableGroup();
            p66.endReplaceableGroup();
            p66.endNode();
            p66.endReplaceableGroup();
            p66.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
