package com.yunke.helper.ui.newMain.screen;
public final class TaskTimelineComponentsKt {
    private static final androidx.compose.ui.graphics.Brush PillDoneBrush;
    private static final androidx.compose.ui.graphics.Brush PillExpiredBrush;
    private static final androidx.compose.ui.graphics.Brush PillFailedBrush;
    private static final androidx.compose.ui.graphics.Brush PillNotStartedBrush;
    private static final androidx.compose.ui.graphics.Brush PillProgressBrush;
    private static final androidx.compose.foundation.shape.RoundedCornerShape TimelineCardShape;
    private static final androidx.compose.foundation.shape.RoundedCornerShape TimelinePillShape;

    static TaskTimelineComponentsKt()
    {
        androidx.compose.foundation.shape.RoundedCornerShape v0_0 = androidx.compose.ui.graphics.Brush.Companion;
        com.yunke.helper.compose.theme.AppColors v7 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.PillProgressBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.n3()), androidx.compose.ui.graphics.Color.box-impl(v7.m3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.PillDoneBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.f3()), androidx.compose.ui.graphics.Color.box-impl(v7.e3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.PillFailedBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.j3()), androidx.compose.ui.graphics.Color.box-impl(v7.i3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.PillExpiredBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.h3()), androidx.compose.ui.graphics.Color.box-impl(v7.g3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.PillNotStartedBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.l3()), androidx.compose.ui.graphics.Color.box-impl(v7.k3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.compose.theme.AppDimensions v2_15 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.TimelinePillShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 0)), v2_15.cg(), androidx.compose.ui.unit.Dp.constructor-impl(((float) 0)), v2_15.cg());
        com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.TimelineCardShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v2_15.ig());
        return;
    }

    public static final void TimelineCard(com.yunke.helper.ui.newMain.model.TimelineCardUiModel p77, kotlin.jvm.functions.Function1 p78, androidx.compose.ui.Modifier p79, androidx.compose.runtime.Composer p80, int p81, int p82)
    {
        int v3_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p77, "card");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p78, "onClick");
        androidx.compose.runtime.Composer v12_0 = p80.startRestartGroup(2033306609);
        if ((p82 & 1) == 0) {
            if ((p81 & 14) != 0) {
                v3_2 = p81;
            } else {
                int v3_5;
                if (!v12_0.changed(p77)) {
                    v3_5 = 2;
                } else {
                    v3_5 = 4;
                }
                v3_2 = (v3_5 | p81);
            }
        } else {
            v3_2 = (p81 | 6);
        }
        if ((p82 & 2) == 0) {
            if ((p81 & 112) == 0) {
                androidx.compose.ui.Alignment v5_3;
                if (!v12_0.changedInstance(p78)) {
                    v5_3 = 16;
                } else {
                    v5_3 = 32;
                }
                v3_2 |= v5_3;
            }
        } else {
            v3_2 |= 48;
        }
        androidx.compose.foundation.layout.BoxScopeInstance v6_15;
        androidx.compose.ui.Alignment v5_4 = (p82 & 4);
        if (v5_4 == null) {
            if ((p81 & 896) != 0) {
                v6_15 = p79;
            } else {
                long v7_18;
                v6_15 = p79;
                if (!v12_0.changed(p79)) {
                    v7_18 = 128;
                } else {
                    v7_18 = 256;
                }
                v3_2 |= v7_18;
            }
        } else {
            v3_2 |= 384;
        }
        if (((v3_2 & 731) == 146) && (v12_0.getSkipping())) {
            v12_0.skipToGroupEnd();
            int v3_11 = v6_15;
        } else {
            androidx.compose.ui.Alignment v5_11;
            if (v5_4 == null) {
                v5_11 = v6_15;
            } else {
                v5_11 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2033306609, v3_2, -1, "com.yunke.helper.ui.newMain.screen.TimelineCard (TaskTimelineComponents.kt:99)");
            }
            v12_0.startReplaceableGroup(511388516);
            boolean v0_19 = (v12_0.changed(p77) | v12_0.changed(p78));
            int v3_14 = v12_0.rememberedValue();
            if ((v0_19) || (v3_14 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_14 = new com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$TimelineCard$onCardClick$1$1(p78, p77);
                v12_0.updateRememberedValue(v3_14);
            }
            v12_0.endReplaceableGroup();
            int v17_7 = ((kotlin.jvm.functions.Function0) v3_14);
            long v7_32 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v5_11, 0, 1, 0);
            v12_0.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v30 = androidx.compose.ui.Alignment.Companion;
            int v9_23 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v30.getTopStart(), 0, v12_0, 0);
            v12_0.startReplaceableGroup(-1323940314);
            int v13_2 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v14_2 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v31 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_0 = v31.getConstructor();
            long v7_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_32);
            if (v12_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_0.startReusableNode();
            if (!v12_0.getInserting()) {
                v12_0.useNode();
            } else {
                v12_0.createNode(v10_0);
            }
            v12_0.disableReusing();
            int v10_1 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
            androidx.compose.runtime.Updater.set-impl(v10_1, v9_23, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v13_2, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v14_2, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v15_2, v31.getSetViewConfiguration());
            v12_0.enableReusing();
            v7_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
            v12_0.startReplaceableGroup(2058660585);
            int v9_1 = v30.getCenterVertically();
            int v10_2 = androidx.compose.ui.Modifier.Companion;
            boolean v0_0 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v20_0 = com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.TimelineCardShape;
            int v3_3 = androidx.compose.ui.graphics.Color.Companion;
            int v13_3 = v20_0;
            int v3_6 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v10_2, 0, 1, 0), v0_0.jg(), v20_0, 0, v3_3.getWhite-0d7_KjU(), v3_3.getWhite-0d7_KjU(), 4, 0), v13_3), com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.getTaskGlassCardBrush(), 0, 0, 6, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4609434218613702656)), v3_3.getWhite-0d7_KjU(), v13_3), 0, 0, 0, v17_7, 7, 0);
            v12_0.startReplaceableGroup(693286680);
            androidx.compose.foundation.layout.Arrangement v32 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            long v7_4 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v32.getStart(), v9_1, v12_0, 48);
            v12_0.startReplaceableGroup(-1323940314);
            int v9_4 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_7 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v14_9 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_4 = v31.getConstructor();
            int v3_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_6);
            if (v12_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_0.startReusableNode();
            if (!v12_0.getInserting()) {
                v12_0.useNode();
            } else {
                v12_0.createNode(v15_4);
            }
            v12_0.disableReusing();
            int v15_5 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
            androidx.compose.runtime.Updater.set-impl(v15_5, v7_4, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_5, v9_4, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_5, v13_7, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_5, v14_9, v31.getSetViewConfiguration());
            v12_0.enableReusing();
            v3_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
            v12_0.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.BoxScopeInstance v6_10 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v10_2, v0_0.sg()), v0_0.tg(), 0, 0, 0, 14, 0);
            v12_0.startReplaceableGroup(733328855);
            long v7_8 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v30.getTopStart(), 0, v12_0, 0);
            v12_0.startReplaceableGroup(-1323940314);
            int v9_8 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_10 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v14_12 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_6 = v31.getConstructor();
            androidx.compose.foundation.layout.BoxScopeInstance v6_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_10);
            if (v12_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_0.startReusableNode();
            if (!v12_0.getInserting()) {
                v12_0.useNode();
            } else {
                v12_0.createNode(v15_6);
            }
            v12_0.disableReusing();
            int v15_7 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
            androidx.compose.runtime.Updater.set-impl(v15_7, v7_8, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_7, v9_8, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_7, v13_10, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_7, v14_12, v31.getSetViewConfiguration());
            v12_0.enableReusing();
            v6_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
            v12_0.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppColors v33 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.text.font.FontWeight$Companion v34 = androidx.compose.ui.text.font.FontWeight.Companion;
            androidx.compose.runtime.Composer v26_2 = v12_0;
            int v38 = 693286680;
            int v39 = v5_11;
            androidx.compose.ui.Modifier$Companion v41 = v10_2;
            com.yunke.helper.compose.theme.AppDimensions v79_2 = v0_0;
            androidx.compose.material.TextKt.Text--4IGK_g(p77.l(), 0, v33.z3(), v0_0.Ag(), 0, v34.getMedium(), 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v26_2, 200064, 3072, 122834);
            androidx.compose.runtime.Composer v12_2 = v26_2;
            v12_2.endReplaceableGroup();
            v12_2.endNode();
            v12_2.endReplaceableGroup();
            v12_2.endReplaceableGroup();
            androidx.compose.ui.Modifier$Companion v19_4 = v41;
            int v3_10 = v19_4;
            androidx.compose.ui.Alignment v5_7 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v19_4, 1065353216, 0, 2, 0), 0, v79_2.rg(), v79_2.Mf(), v79_2.rg(), 1, 0);
            v12_2.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.BoxScopeInstance v6_19 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v32.getTop(), v30.getStart(), v12_2, 0);
            v12_2.startReplaceableGroup(-1323940314);
            int v8_13 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_14 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_6 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_1 = v31.getConstructor();
            androidx.compose.ui.Alignment v5_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_7);
            if (v12_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_2.startReusableNode();
            if (!v12_2.getInserting()) {
                v12_2.useNode();
            } else {
                v12_2.createNode(v11_1);
            }
            androidx.compose.foundation.layout.BoxScopeInstance v6_27;
            v12_2.disableReusing();
            int v11_2 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
            androidx.compose.runtime.Updater.set-impl(v11_2, v6_19, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_2, v8_13, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_2, v9_14, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_2, v10_6, v31.getSetViewConfiguration());
            v12_2.enableReusing();
            v5_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
            v12_2.startReplaceableGroup(2058660585);
            if (p77.m().length() <= 15) {
                v6_27 = p77.m();
            } else {
                androidx.compose.foundation.layout.BoxScopeInstance v6_29 = kotlin.text.StringsKt.take(p77.m(), 15);
                int v8_18 = new StringBuilder();
                v8_18.append(v6_29);
                v8_18.append("...");
                v6_27 = v8_18.toString();
            }
            androidx.compose.runtime.Composer v26_3 = v12_2;
            androidx.compose.material.TextKt.Text--4IGK_g(v6_27, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.getTaskTitleBrush(), 0, v79_2.Ag(), v34.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0), v26_3, 0, 3120, 55294);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_10, v79_2.nf()), v26_3, 6);
            androidx.compose.material.TextKt.Text--4IGK_g(p77.n(), 0, v33.o3(), v79_2.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_3, 3456, 0, 131058);
            androidx.compose.runtime.Composer v12_6 = v26_3;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_10, v79_2.rf()), v12_6, 6);
            androidx.compose.ui.Alignment v5_17 = v30.getCenterVertically();
            v12_6.startReplaceableGroup(693286680);
            androidx.compose.ui.Alignment v5_18 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v32.getStart(), v5_17, v12_6, 48);
            v12_6.startReplaceableGroup(-1323940314);
            boolean v0_7 = ((androidx.compose.ui.unit.Density) v12_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.foundation.layout.BoxScopeInstance v6_40 = ((androidx.compose.ui.unit.LayoutDirection) v12_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v7_28 = ((androidx.compose.ui.platform.ViewConfiguration) v12_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_20 = v31.getConstructor();
            int v9_17 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_10);
            if (v12_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_6.startReusableNode();
            if (!v12_6.getInserting()) {
                v12_6.useNode();
            } else {
                v12_6.createNode(v8_20);
            }
            v12_6.disableReusing();
            int v8_21 = androidx.compose.runtime.Updater.constructor-impl(v12_6);
            androidx.compose.runtime.Updater.set-impl(v8_21, v5_18, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_21, v0_7, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_21, v6_40, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_21, v7_28, v31.getSetViewConfiguration());
            v12_6.enableReusing();
            v9_17.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_6)), v12_6, Integer.valueOf(0));
            v12_6.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231889, v12_6, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_10, v79_2.Vf()), 0, 0, 0, 0, v12_6, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_10, v79_2.if()), v12_6, 6);
            androidx.compose.runtime.Composer v26_4 = v12_6;
            androidx.compose.material.TextKt.Text--4IGK_g(p77.i(), 0, v33.y3(), v79_2.vg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_4, 3456, 0, 131058);
            v12_0 = v26_4;
            v12_0.endReplaceableGroup();
            v12_0.endNode();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            v12_0.endNode();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            v12_0.endNode();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.TimelineStatusPill(p77.j(), androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v3_10, v30.getTopEnd()), v12_0, 0, 0);
            v12_0.endReplaceableGroup();
            v12_0.endNode();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_11 = v39;
        }
        androidx.compose.foundation.layout.BoxScopeInstance v6_44 = v12_0.endRestartGroup();
        if (v6_44 != null) {
            v6_44.updateScope(new com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$TimelineCard$2(p77, p78, v3_11, p81, p82));
            return;
        } else {
            return;
        }
    }

    private static final void TimelineCardPreview(androidx.compose.runtime.Composer p11, int p12)
    {
        androidx.compose.runtime.Composer v4 = p11.startRestartGroup(-327177971);
        if ((p12 == 0) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-327177971, p12, -1, "com.yunke.helper.ui.newMain.screen.TimelineCardPreview (TaskTimelineComponents.kt:220)");
            }
            com.yunke.helper.ui.newMain.model.TimelineStatus[] v0_9 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.b3(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)));
            com.yunke.helper.ui.newMain.model.TimelineCardUiModel v1_10 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)));
            v4.startReplaceableGroup(-483455358);
            com.yunke.helper.ui.newMain.model.TimelineCardUiModel v1_11 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v1_10, androidx.compose.ui.Alignment.Companion.getStart(), v4, 6);
            v4.startReplaceableGroup(-1323940314);
            com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$TimelineCardPreview$1$1$1 v2_12 = ((androidx.compose.ui.unit.Density) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v3_6 = ((androidx.compose.ui.unit.LayoutDirection) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_4 = ((androidx.compose.ui.platform.ViewConfiguration) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v7_1 = v6_2.getConstructor();
            com.yunke.helper.ui.newMain.model.TimelineStatus[] v0_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_9);
            if (v4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4.startReusableNode();
            if (!v4.getInserting()) {
                v4.useNode();
            } else {
                v4.createNode(v7_1);
            }
            v4.disableReusing();
            int v7_2 = androidx.compose.runtime.Updater.constructor-impl(v4);
            androidx.compose.runtime.Updater.set-impl(v7_2, v1_11, v6_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_2, v2_12, v6_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_2, v3_6, v6_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_2, v5_4, v6_2.getSetViewConfiguration());
            v4.enableReusing();
            v0_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4)), v4, Integer.valueOf(0));
            v4.startReplaceableGroup(2058660585);
            v4.startReplaceableGroup(653853106);
            com.yunke.helper.ui.newMain.model.TimelineStatus[] v0_3 = com.yunke.helper.ui.newMain.model.TimelineStatus.values();
            int v7_0 = v0_3.length;
            int v8_0 = 0;
            while (v8_0 < v7_0) {
                com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.TimelineCard(((com.yunke.helper.ui.newMain.model.TimelineCardUiModel) com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$TimelineCardPreview$card$1.a.invoke(v0_3[v8_0])), com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$TimelineCardPreview$1$1$1.a, 0, v4, 48, 4);
                v8_0++;
            }
            v4.endReplaceableGroup();
            v4.endReplaceableGroup();
            v4.endNode();
            v4.endReplaceableGroup();
            v4.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v11_3 = v4.endRestartGroup();
        if (v11_3) {
            v11_3.updateScope(new com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$TimelineCardPreview$2(p12));
            return;
        } else {
            return;
        }
    }

    public static final void TimelineStatusPill(com.yunke.helper.ui.newMain.model.TimelineStatus p29, androidx.compose.ui.Modifier p30, androidx.compose.runtime.Composer p31, int p32, int p33)
    {
        int v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "status");
        boolean v4_4 = p31.startRestartGroup(-779674614);
        if ((p33 & 1) == 0) {
            if ((p32 & 14) != 0) {
                v5_1 = p32;
            } else {
                int v5_4;
                if (!v4_4.changed(p29)) {
                    v5_4 = 2;
                } else {
                    v5_4 = 4;
                }
                v5_1 = (v5_4 | p32);
            }
        } else {
            v5_1 = (p32 | 6);
        }
        androidx.compose.runtime.SkippableUpdater v7_6;
        long v6_4 = (p33 & 2);
        if (v6_4 == 0) {
            if ((p32 & 112) != 0) {
                v7_6 = p30;
            } else {
                long v8_3;
                v7_6 = p30;
                if (!v4_4.changed(p30)) {
                    v8_3 = 16;
                } else {
                    v8_3 = 32;
                }
                v5_1 |= v8_3;
            }
        } else {
            v5_1 |= 48;
        }
        if (((v5_1 & 91) == 18) && (v4_4.getSkipping())) {
            v4_4.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v25 = v4_4;
            com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$TimelineStatusPill$2 v3_1 = v7_6;
        } else {
            int v5_9;
            if (v6_4 == 0) {
                v5_9 = v7_6;
            } else {
                v5_9 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-779674614, p32, -1, "com.yunke.helper.ui.newMain.screen.TimelineStatusPill (TaskTimelineComponents.kt:195)");
            }
            com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$TimelineStatusPill$2 v3_4 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v6_10 = androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v5_9, v3_4.dg()), v3_4.bg()), com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.TimelinePillShape), com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.pillBrush(p29), 0, 0, 6, 0);
            androidx.compose.runtime.SkippableUpdater v7_11 = androidx.compose.ui.Alignment.Companion.getCenter();
            v4_4.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v7_12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v7_11, 0, v4_4, 6);
            v4_4.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v9_5 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_4 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.text.font.FontWeight v11_4 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v13_0 = v12_2.getConstructor();
            long v6_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_10);
            if (v4_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_4.startReusableNode();
            if (!v4_4.getInserting()) {
                v4_4.useNode();
            } else {
                v4_4.createNode(v13_0);
            }
            v4_4.disableReusing();
            long v13_1 = androidx.compose.runtime.Updater.constructor-impl(v4_4);
            androidx.compose.runtime.Updater.set-impl(v13_1, v7_12, v12_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v9_5, v12_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_4, v12_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v11_4, v12_2.getSetViewConfiguration());
            v4_4.enableReusing();
            v6_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(0));
            v4_4.startReplaceableGroup(2058660585);
            v25 = v4_4;
            v3_1 = v5_9;
            androidx.compose.material.TextKt.Text--4IGK_g(p29.b(), 0, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v3_4.ug(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v25, 200064, 3072, 122834);
            v25.endReplaceableGroup();
            v25.endNode();
            v25.endReplaceableGroup();
            v25.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v4_2 = v25.endRestartGroup();
        if (v4_2) {
            v4_2.updateScope(new com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$TimelineStatusPill$2(p29, v3_1, p32, p33));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$TimelineCardPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.TimelineCardPreview(p0, p1);
        return;
    }

    private static final androidx.compose.ui.graphics.Brush pillBrush(com.yunke.helper.ui.newMain.model.TimelineStatus p1)
    {
        switch (com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$WhenMappings.a[p1.ordinal()]) {
            case 1:
                return com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.PillProgressBrush;
            case 2:
                return com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.PillDoneBrush;
            case 3:
                return com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.PillFailedBrush;
            case 4:
                return com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.PillExpiredBrush;
            case 5:
                return com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.PillNotStartedBrush;
            case 6:
                return com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.PillNotStartedBrush;
            default:
                throw new kotlin.NoWhenBranchMatchedException();
        }
    }
}
