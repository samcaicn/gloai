package com.yunke.helper.compose.components;
public final class CalendarCardKt {
    private static final androidx.compose.foundation.shape.RoundedCornerShape CalendarArrowBoxShape;
    private static final androidx.compose.foundation.shape.RoundedCornerShape CalendarCardShape;
    private static final androidx.compose.foundation.shape.RoundedCornerShape CalendarCircleShape;
    private static final String[] LUNAR_DAY_NAMES;
    private static final String[] LUNAR_MONTH_NAMES;
    private static final java.util.List WEEKDAY_LABELS;

    static CalendarCardKt()
    {
        String v2 = "三";
        String v4 = "五";
        com.yunke.helper.compose.components.CalendarCardKt.WEEKDAY_LABELS = kotlin.collections.CollectionsKt.listOf(new String[] {"一", "日"}));
        String v3 = "初三";
        String v5 = "初五";
        String v7 = "初七";
        String v9 = "初九";
        String v11 = "十一";
        String v13 = "十三";
        String v15 = "十五";
        String v17 = "十七";
        String v19 = "十九";
        String v21 = "廿一";
        String v23 = "廿三";
        String v25 = "廿五";
        String v27 = "廿七";
        com.yunke.helper.compose.components.CalendarCardKt.LUNAR_DAY_NAMES = new String[] {"初一", "三十"});
        v3 = "三月";
        v5 = "五月";
        v7 = "七月";
        v9 = "九月";
        com.yunke.helper.compose.components.CalendarCardKt.LUNAR_MONTH_NAMES = new String[] {"正月", "腊月"});
        com.yunke.helper.compose.components.CalendarCardKt.CalendarCardShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.O7());
        com.yunke.helper.compose.components.CalendarCardKt.CalendarCircleShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape();
        com.yunke.helper.compose.components.CalendarCardKt.CalendarArrowBoxShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)));
        return;
    }

    public static final void CalendarCard(java.time.LocalDate p26, java.time.YearMonth p27, boolean p28, androidx.compose.ui.Modifier p29, java.time.LocalDate p30, java.util.Set p31, kotlin.jvm.functions.Function1 p32, kotlin.jvm.functions.Function1 p33, kotlin.jvm.functions.Function0 p34, androidx.compose.runtime.Composer p35, int p36, int p37)
    {
        androidx.compose.ui.Modifier v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "selectedDate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "currentYearMonth");
        boolean v3_0 = p35.startRestartGroup(1656804243);
        if ((p37 & 8) == 0) {
            v4_2 = p29;
        } else {
            v4_2 = androidx.compose.ui.Modifier.Companion;
        }
        java.util.Set v6_0;
        java.time.LocalDate v5_3;
        if ((p37 & 16) == 0) {
            v5_3 = p30;
            v6_0 = p36;
        } else {
            v5_3 = java.time.LocalDate.now();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "now()");
            v6_0 = (p36 & -57345);
        }
        kotlin.jvm.functions.Function1 v7_2;
        if ((p37 & 32) == 0) {
            v7_2 = p31;
        } else {
            v7_2 = kotlin.collections.SetsKt.emptySet();
        }
        kotlin.jvm.functions.Function1 v8_2;
        if ((p37 & 64) == 0) {
            v8_2 = p32;
        } else {
            v8_2 = com.yunke.helper.compose.components.CalendarCardKt$a.a;
        }
        kotlin.jvm.functions.Function0 v9_2;
        if ((p37 & 128) == 0) {
            v9_2 = p33;
        } else {
            v9_2 = com.yunke.helper.compose.components.CalendarCardKt$b.a;
        }
        int v10_2;
        if ((p37 & 256) == 0) {
            v10_2 = p34;
        } else {
            v10_2 = com.yunke.helper.compose.components.CalendarCardKt$c.a;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1656804243, v6_0, -1, "com.yunke.helper.compose.components.CalendarCard (CalendarCard.kt:72)");
        }
        com.yunke.helper.compose.theme.AppDimensions v14 = com.yunke.helper.compose.theme.AppDimensions.a;
        boolean v18_2 = com.yunke.helper.compose.components.CalendarCardKt.CalendarCardShape;
        com.yunke.helper.compose.components.CalendarCardKt$f v0_17 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.compose.components.CalendarCardKt$f v0_21 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_2, 0, 1, 0), v14.N7(), 0, 2, 0), v14.jg(), v18_2, 0, v0_17.R0(), v0_17.R0(), 4, 0), v18_2), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0);
        v3_0.startReplaceableGroup(-483455358);
        java.time.LocalDate v1_19 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v3_0, 0);
        v3_0.startReplaceableGroup(-1323940314);
        androidx.compose.runtime.ScopeUpdateScope v12_2 = ((androidx.compose.ui.unit.Density) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.ui.unit.LayoutDirection v15_2 = ((androidx.compose.ui.unit.LayoutDirection) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.platform.ViewConfiguration v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v16_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
        java.time.LocalDate v30_1 = v0_21;
        com.yunke.helper.compose.components.CalendarCardKt$f v0_0 = v16_0.getConstructor();
        androidx.compose.ui.Modifier v17_0 = v4_2;
        androidx.compose.ui.Modifier v4_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v30_1);
        if (v3_0.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v3_0.startReusableNode();
        if (!v3_0.getInserting()) {
            v3_0.useNode();
        } else {
            v3_0.createNode(v0_0);
        }
        java.time.YearMonth v2_1;
        java.time.LocalDate v5_2;
        v3_0.disableReusing();
        com.yunke.helper.compose.components.CalendarCardKt$f v0_1 = androidx.compose.runtime.Updater.constructor-impl(v3_0);
        java.time.LocalDate v30_2 = v5_3;
        androidx.compose.runtime.Updater.set-impl(v0_1, v1_19, v16_0.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v0_1, v12_2, v16_0.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v0_1, v15_2, v16_0.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v0_1, v13_2, v16_0.getSetViewConfiguration());
        v3_0.enableReusing();
        v4_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_0)), v3_0, Integer.valueOf(0));
        v3_0.startReplaceableGroup(2058660585);
        if (!p28) {
            v5_2 = v30_2;
            v2_1 = v3_0;
            v2_1.startReplaceableGroup(1672286921);
            java.time.LocalDate v1_5 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_5, v14.Ve()), v2_1, 6);
            com.yunke.helper.compose.components.CalendarCardKt.WeekRow(p26, v30_2, v7_2, v8_2, v2_1, (((v6_0 >> 9) & 7168) | 584));
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_5, v14.rf()), v2_1, 6);
            com.yunke.helper.compose.components.CalendarCardKt.ExpandToggle(v10_2, v2_1, ((v6_0 >> 24) & 14));
            v2_1.endReplaceableGroup();
        } else {
            v3_0.startReplaceableGroup(1672286007);
            java.time.LocalDate v1_8 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_8, v14.Ue()), v3_0, 6);
            com.yunke.helper.compose.components.CalendarCardKt.MonthHeader(p27, new com.yunke.helper.compose.components.CalendarCardKt$d(v9_2, p27), new com.yunke.helper.compose.components.CalendarCardKt$e(v9_2, p27), v3_0, 8);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_8, v14.Ue()), v3_0, 6);
            com.yunke.helper.compose.components.CalendarCardKt.WeekdayHeader(v3_0, 0);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_8, v14.Ue()), v3_0, 6);
            java.util.Set v31_2 = v30_2;
            int v34_2 = v3_0;
            com.yunke.helper.compose.components.CalendarCardKt.MonthGrid(p27, p26, v31_2, v7_2, v8_2, v34_2, (((v6_0 >> 6) & 57344) | 4680));
            v5_2 = v31_2;
            v2_1 = v34_2;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_8, v14.zf()), v2_1, 6);
            com.yunke.helper.compose.components.CalendarCardKt.CollapseToggle(v10_2, v2_1, ((v6_0 >> 24) & 14));
            v2_1.endReplaceableGroup();
        }
        v2_1.endReplaceableGroup();
        v2_1.endNode();
        v2_1.endReplaceableGroup();
        v2_1.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v12_4 = v2_1.endRestartGroup();
        if (v12_4 != null) {
            v12_4.updateScope(new com.yunke.helper.compose.components.CalendarCardKt$f(p26, p27, p28, v17_0, v5_2, v7_2, v8_2, v9_2, v10_2, p36, p37));
            return;
        } else {
            return;
        }
    }

    private static final void CalendarCardPreview(androidx.compose.runtime.Composer p13, int p14)
    {
        androidx.compose.runtime.Composer v10 = p13.startRestartGroup(-1615380221);
        if ((p14 == 0) && (v10.getSkipping())) {
            v10.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1615380221, p14, -1, "com.yunke.helper.compose.components.CalendarCardPreview (CalendarCard.kt:433)");
            }
            v10.startReplaceableGroup(-483455358);
            boolean v13_8 = androidx.compose.ui.Modifier.Companion;
            java.time.LocalDate v0_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v10, 0);
            v10.startReplaceableGroup(-1323940314);
            java.time.LocalDate v1_10 = ((androidx.compose.ui.unit.Density) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v3_5 = ((androidx.compose.ui.unit.LayoutDirection) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v4_4 = ((androidx.compose.ui.platform.ViewConfiguration) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v5_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            java.util.Set v6_2 = v5_1.getConstructor();
            int v7_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_8);
            if (v10.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10.startReusableNode();
            if (!v10.getInserting()) {
                v10.useNode();
            } else {
                v10.createNode(v6_2);
            }
            v10.disableReusing();
            java.util.Set v6_3 = androidx.compose.runtime.Updater.constructor-impl(v10);
            androidx.compose.runtime.Updater.set-impl(v6_3, v0_7, v5_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_3, v1_10, v5_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_3, v3_5, v5_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_3, v4_4, v5_1.getSetViewConfiguration());
            v10.enableReusing();
            v7_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10)), v10, Integer.valueOf(0));
            v10.startReplaceableGroup(2058660585);
            java.time.LocalDate v1_12 = java.time.LocalDate.now();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_12, "now()");
            java.time.YearMonth v2_2 = java.time.YearMonth.now();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "now()");
            com.yunke.helper.compose.components.CalendarCardKt.CalendarCard(v1_12, v2_2, 0, 0, 0, kotlin.collections.SetsKt.setOf(new java.time.LocalDate[] {java.time.LocalDate.now(), java.time.LocalDate.now().plusDays(2)})), 0, 0, 0, v10, 262600, 472);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v13_8, com.yunke.helper.compose.theme.AppDimensions.a.Se()), v10, 6);
            java.time.LocalDate v1_3 = java.time.LocalDate.now();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "now()");
            java.time.YearMonth v2_0 = java.time.YearMonth.now();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "now()");
            com.yunke.helper.compose.components.CalendarCardKt.CalendarCard(v1_3, v2_0, 1, 0, 0, kotlin.collections.SetsKt.setOf(new java.time.LocalDate[] {java.time.LocalDate.now(), java.time.LocalDate.now().plusDays(3)})), 0, 0, 0, v10, 262600, 472);
            v10.endReplaceableGroup();
            v10.endNode();
            v10.endReplaceableGroup();
            v10.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v13_7 = v10.endRestartGroup();
        if (v13_7) {
            v13_7.updateScope(new com.yunke.helper.compose.components.CalendarCardKt$g(p14));
            return;
        } else {
            return;
        }
    }

    private static final void CollapseToggle(kotlin.jvm.functions.Function0 p31, androidx.compose.runtime.Composer p32, int p33)
    {
        androidx.compose.ui.graphics.painter.Painter v3_7;
        androidx.compose.runtime.Composer v10_2 = p32.startRestartGroup(1843182214);
        if ((p33 & 14) != 0) {
            v3_7 = p33;
        } else {
            androidx.compose.ui.graphics.painter.Painter v3_1;
            if (!v10_2.changedInstance(p31)) {
                v3_1 = 2;
            } else {
                v3_1 = 4;
            }
            v3_7 = (v3_1 | p33);
        }
        if (((v3_7 & 11) == 2) && (v10_2.getSkipping())) {
            v10_2.skipToGroupEnd();
            androidx.compose.runtime.Composer v24_1 = v10_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1843182214, v3_7, -1, "com.yunke.helper.compose.components.CollapseToggle (CalendarCard.kt:347)");
            }
            com.yunke.helper.compose.components.CalendarCardKt$h v2_3 = androidx.compose.ui.Modifier.Companion;
            int v7_6 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_3, 0, 1, 0);
            v10_2.startReplaceableGroup(-483455358);
            int v8_7 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v11_4 = androidx.compose.ui.Alignment.Companion;
            int v9_11 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v8_7.getTop(), v11_4.getStart(), v10_2, 0);
            v10_2.startReplaceableGroup(-1323940314);
            int v14_4 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_4 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_10 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v16_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            kotlin.jvm.functions.Function2 v13_6 = v16_2.getConstructor();
            int v7_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_6);
            if (v10_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_2.startReusableNode();
            if (!v10_2.getInserting()) {
                v10_2.useNode();
            } else {
                v10_2.createNode(v13_6);
            }
            v10_2.disableReusing();
            kotlin.jvm.functions.Function2 v13_7 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
            androidx.compose.runtime.Updater.set-impl(v13_7, v9_11, v16_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_7, v14_4, v16_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_7, v15_4, v16_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_7, v12_10, v16_2.getSetViewConfiguration());
            v10_2.enableReusing();
            v7_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
            v10_2.startReplaceableGroup(2058660585);
            int v7_3 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_3, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912))), v7_3.O0(), 0, 2, 0), v10_2, 0);
            com.yunke.helper.compose.theme.AppDimensions v28 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_3, v28.nf()), v10_2, 6);
            androidx.compose.ui.graphics.painter.Painter v3_6 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_3, 0, 1, 0), p31, v10_2, (((v3_7 << 3) & 112) | 6)), 0, v28.rf(), 1, 0);
            androidx.compose.ui.Modifier v5_0 = v8_7.getCenter();
            int v6_0 = v11_4.getCenterVertically();
            v10_2.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v5_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v5_0, v6_0, v10_2, 54);
            v10_2.startReplaceableGroup(-1323940314);
            int v6_4 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_4 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_8 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_0 = v16_2.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v3_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_6);
            if (v10_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_2.startReusableNode();
            if (!v10_2.getInserting()) {
                v10_2.useNode();
            } else {
                v10_2.createNode(v11_0);
            }
            v10_2.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
            androidx.compose.runtime.Updater.set-impl(v11_1, v5_1, v16_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v6_4, v16_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_4, v16_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_8, v16_2.getSetViewConfiguration());
            v10_2.enableReusing();
            v3_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
            v10_2.startReplaceableGroup(2058660585);
            v24_1 = v10_2;
            androidx.compose.material.TextKt.Text--4IGK_g("收起", 0, v7_3.M0(), v28.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24_1, 3462, 0, 131058);
            androidx.compose.runtime.Composer v10_1 = v24_1;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v2_3, v28.cf()), v10_1, 6);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231381, v10_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_3, v28.V7()), 0, 0, 0, 0, v10_1, 440, 120);
            v24_1.endReplaceableGroup();
            v24_1.endNode();
            v24_1.endReplaceableGroup();
            v24_1.endReplaceableGroup();
            v24_1.endReplaceableGroup();
            v24_1.endNode();
            v24_1.endReplaceableGroup();
            v24_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_5 = v24_1.endRestartGroup();
        if (v0_5) {
            v0_5.updateScope(new com.yunke.helper.compose.components.CalendarCardKt$h(p31, p33));
            return;
        } else {
            return;
        }
    }

    private static final void DayCell(java.time.LocalDate p37, boolean p38, boolean p39, boolean p40, String p41, boolean p42, String p43, kotlin.jvm.functions.Function1 p44, androidx.compose.ui.Modifier p45, androidx.compose.runtime.Composer p46, int p47, int p48)
    {
        androidx.compose.ui.Modifier v9;
        java.time.LocalDate v1_15 = p46.startRestartGroup(782676164);
        if ((p48 & 256) == 0) {
            v9 = p45;
        } else {
            v9 = androidx.compose.ui.Modifier.Companion;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(782676164, p47, -1, "com.yunke.helper.compose.components.DayCell (CalendarCard.kt:260)");
        }
        com.yunke.helper.compose.components.CalendarCardKt$k v0_2;
        if (!p39) {
            v0_2 = String.valueOf(p37.getDayOfMonth());
        } else {
            v0_2 = "今";
        }
        boolean v3_16 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(v9, 0, 1, 0), new com.yunke.helper.compose.components.CalendarCardKt$i(p44, p37), v1_15, 0);
        boolean v6_2 = androidx.compose.ui.Alignment.Companion;
        androidx.compose.runtime.ScopeUpdateScope v12_18 = v6_2.getCenter();
        v1_15.startReplaceableGroup(733328855);
        androidx.compose.runtime.ScopeUpdateScope v12_21 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v12_18, 0, v1_15, 6);
        v1_15.startReplaceableGroup(-1323940314);
        int v11_19 = ((androidx.compose.ui.unit.Density) v1_15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        long v13_13 = ((androidx.compose.ui.unit.LayoutDirection) v1_15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.platform.ViewConfiguration v14_9 = ((androidx.compose.ui.platform.ViewConfiguration) v1_15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v36 = androidx.compose.ui.node.ComposeUiNode.Companion;
        boolean v4_9 = v36.getConstructor();
        boolean v3_19 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_16);
        if (v1_15.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v1_15.startReusableNode();
        if (!v1_15.getInserting()) {
            v1_15.useNode();
        } else {
            v1_15.createNode(v4_9);
        }
        int v11_0;
        v1_15.disableReusing();
        boolean v4_10 = androidx.compose.runtime.Updater.constructor-impl(v1_15);
        androidx.compose.runtime.Updater.set-impl(v4_10, v12_21, v36.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v4_10, v11_19, v36.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v4_10, v13_13, v36.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v4_10, v14_9, v36.getSetViewConfiguration());
        v1_15.enableReusing();
        v3_19.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_15)), v1_15, Integer.valueOf(0));
        v1_15.startReplaceableGroup(2058660585);
        String v5_0 = v6_2.getCenterHorizontally();
        if ((!p38) || (p42)) {
            v11_0 = androidx.compose.ui.Modifier.Companion;
        } else {
            int v11_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            v11_0 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.ui.draw.DrawModifierKt.drawBehind(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.components.CalendarCardKt$j.a), 0, v11_2.if(), 0, v11_2.tf(), 5, 0);
        }
        v1_15.startReplaceableGroup(-483455358);
        String v5_1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v5_0, v1_15, 48);
        v1_15.startReplaceableGroup(-1323940314);
        androidx.compose.runtime.ScopeUpdateScope v12_6 = ((androidx.compose.ui.unit.Density) v1_15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        long v13_3 = ((androidx.compose.ui.unit.LayoutDirection) v1_15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.platform.ViewConfiguration v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) v1_15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        long v15_0 = v36.getConstructor();
        int v11_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_0);
        if (v1_15.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v1_15.startReusableNode();
        if (!v1_15.getInserting()) {
            v1_15.useNode();
        } else {
            v1_15.createNode(v15_0);
        }
        int v11_4;
        String v5_3;
        v1_15.disableReusing();
        long v15_1 = androidx.compose.runtime.Updater.constructor-impl(v1_15);
        androidx.compose.runtime.Updater.set-impl(v15_1, v5_1, v36.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v15_1, v12_6, v36.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v15_1, v13_3, v36.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v15_1, v14_2, v36.getSetViewConfiguration());
        v1_15.enableReusing();
        v11_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_15)), v1_15, Integer.valueOf(0));
        v1_15.startReplaceableGroup(2058660585);
        v1_15.startReplaceableGroup(1200829218);
        if (p43 == null) {
            v11_4 = v1_15;
            v5_3 = 733328855;
        } else {
            int v11_6;
            boolean v3_10 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v15_2 = v3_10.vg();
            if ((!p38) && (!p39)) {
                v11_6 = com.yunke.helper.compose.theme.AppColors.a.Q0();
            } else {
                v11_6 = com.yunke.helper.compose.theme.AppColors.a.M0();
            }
            kotlin.jvm.functions.Function3 v32_0 = v1_15;
            v5_3 = 733328855;
            androidx.compose.material.TextKt.Text--4IGK_g(p43, 0, v11_6, v15_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v32_0, (((p47 >> 18) & 14) | 3072), 0, 131058);
            v11_4 = v32_0;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, v3_10.tf()), v11_4, 6);
        }
        v11_4.endReplaceableGroup();
        v11_4.startReplaceableGroup(v5_3);
        boolean v3_14 = androidx.compose.ui.Modifier.Companion;
        String v5_7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_2.getTopStart(), 0, v11_4, 0);
        v11_4.startReplaceableGroup(-1323940314);
        androidx.compose.runtime.ScopeUpdateScope v12_13 = ((androidx.compose.ui.unit.Density) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        long v13_7 = ((androidx.compose.ui.unit.LayoutDirection) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.platform.ViewConfiguration v14_5 = ((androidx.compose.ui.platform.ViewConfiguration) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        long v15_3 = v36.getConstructor();
        java.time.LocalDate v1_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_14);
        if (v11_4.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v11_4.startReusableNode();
        if (!v11_4.getInserting()) {
            v11_4.useNode();
        } else {
            v11_4.createNode(v15_3);
        }
        androidx.compose.runtime.ScopeUpdateScope v12_15;
        v11_4.disableReusing();
        long v15_4 = androidx.compose.runtime.Updater.constructor-impl(v11_4);
        String v46_1 = v0_2;
        androidx.compose.runtime.Updater.set-impl(v15_4, v5_7, v36.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v15_4, v12_13, v36.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v15_4, v13_7, v36.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v15_4, v14_5, v36.getSetViewConfiguration());
        v11_4.enableReusing();
        v1_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_4)), v11_4, Integer.valueOf(0));
        v11_4.startReplaceableGroup(2058660585);
        com.yunke.helper.compose.components.CalendarCardKt$k v0_10 = com.yunke.helper.compose.theme.AppDimensions.a;
        long v15_5 = v0_10.xg();
        int v18_5 = androidx.compose.ui.text.font.FontWeight.Companion.getBlack();
        if ((!p38) || (p42)) {
            if ((!p38) && (!p39)) {
                v12_15 = com.yunke.helper.compose.theme.AppColors.a.N0();
            } else {
                v12_15 = com.yunke.helper.compose.theme.AppColors.a.M0();
            }
        } else {
            v12_15 = androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU();
        }
        kotlin.jvm.functions.Function3 v32_1 = v11_4;
        androidx.compose.material.TextKt.Text--4IGK_g(v46_1, 0, v12_15, v15_5, 0, v18_5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v32_1, 199680, 0, 131026);
        int v11_14 = v32_1;
        v11_14.startReplaceableGroup(1200830249);
        if (p40) {
            boolean v4_6;
            java.time.LocalDate v1_11 = androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4$default(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v3_14, v6_2.getTopEnd()), v0_10.if(), 0, 2, 0), v0_10.U7());
            if ((!p38) || (p42)) {
                v4_6 = com.yunke.helper.compose.theme.AppColors.a.M0();
            } else {
                v4_6 = androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU();
            }
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU(v1_11, v4_6, com.yunke.helper.compose.components.CalendarCardKt.CalendarCircleShape), v11_14, 0);
        }
        com.yunke.helper.compose.components.CalendarCardKt$k v0_12;
        v11_14.endReplaceableGroup();
        v11_14.endReplaceableGroup();
        v11_14.endNode();
        v11_14.endReplaceableGroup();
        v11_14.endReplaceableGroup();
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_14, v0_10.if()), v11_14, 6);
        long v15_6 = v0_10.Gg();
        if ((!p38) || (p42)) {
            if ((!p38) && (!p39)) {
                v0_12 = com.yunke.helper.compose.theme.AppColors.a.Q0();
            } else {
                v0_12 = com.yunke.helper.compose.theme.AppColors.a.M0();
            }
        } else {
            v0_12 = androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU();
        }
        kotlin.jvm.functions.Function3 v32_2 = v11_14;
        androidx.compose.material.TextKt.Text--4IGK_g(p41, 0, v0_12, v15_6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v32_2, (((p47 >> 12) & 14) | 3072), 0, 131058);
        v32_2.endReplaceableGroup();
        v32_2.endNode();
        v32_2.endReplaceableGroup();
        v32_2.endReplaceableGroup();
        v32_2.endReplaceableGroup();
        v32_2.endNode();
        v32_2.endReplaceableGroup();
        v32_2.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v12_22 = v32_2.endRestartGroup();
        if (v12_22 != null) {
            v12_22.updateScope(new com.yunke.helper.compose.components.CalendarCardKt$k(p37, p38, p39, p40, p41, p42, p43, p44, v9, p47, p48));
            return;
        } else {
            return;
        }
    }

    private static final void ExpandToggle(kotlin.jvm.functions.Function0 p18, androidx.compose.runtime.Composer p19, int p20)
    {
        androidx.compose.ui.graphics.painter.Painter v3_6;
        androidx.compose.runtime.Composer v10 = p19.startRestartGroup(885063603);
        if ((p20 & 14) != 0) {
            v3_6 = p20;
        } else {
            androidx.compose.ui.graphics.painter.Painter v3_3;
            if (!v10.changedInstance(p18)) {
                v3_3 = 2;
            } else {
                v3_3 = 4;
            }
            v3_6 = (v3_3 | p20);
        }
        if (((v3_6 & 11) == 2) && (v10.getSkipping())) {
            v10.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(885063603, v3_6, -1, "com.yunke.helper.compose.components.ExpandToggle (CalendarCard.kt:383)");
            }
            boolean v2_3 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.graphics.painter.Painter v3_11 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v4_9 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_3, 0, 1, 0), p18, v10, (((v3_6 << 3) & 112) | 6)), 0, 0, 0, v3_11.cf(), 7, 0);
            int v6_4 = androidx.compose.ui.Alignment.Companion.getCenter();
            v10.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v5_9 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_4, 0, v10, 6);
            v10.startReplaceableGroup(-1323940314);
            int v6_8 = ((androidx.compose.ui.unit.Density) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_3 = ((androidx.compose.ui.unit.LayoutDirection) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_3 = ((androidx.compose.ui.platform.ViewConfiguration) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_2 = v11_2.getConstructor();
            int v4_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_9);
            if (v10.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10.startReusableNode();
            if (!v10.getInserting()) {
                v10.useNode();
            } else {
                v10.createNode(v12_2);
            }
            v10.disableReusing();
            int v12_3 = androidx.compose.runtime.Updater.constructor-impl(v10);
            androidx.compose.runtime.Updater.set-impl(v12_3, v5_9, v11_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_3, v6_8, v11_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_3, v8_3, v11_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_3, v9_3, v11_2.getSetViewConfiguration());
            v10.enableReusing();
            v4_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10)), v10, Integer.valueOf(0));
            v10.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231378, v10, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_3, v3_11.V7()), 0, 0, 0, 0, v10, 440, 120);
            v10.endReplaceableGroup();
            v10.endNode();
            v10.endReplaceableGroup();
            v10.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_1 = v10.endRestartGroup();
        if (v2_1) {
            v2_1.updateScope(new com.yunke.helper.compose.components.CalendarCardKt$l(p18, p20));
            return;
        } else {
            return;
        }
    }

    private static final void MonthArrow(int p18, kotlin.jvm.functions.Function0 p19, androidx.compose.runtime.Composer p20, int p21)
    {
        com.yunke.helper.compose.components.CalendarCardKt$m v4_2;
        androidx.compose.runtime.Composer v11 = p20.startRestartGroup(-204965967);
        if ((p21 & 14) != 0) {
            v4_2 = p21;
        } else {
            com.yunke.helper.compose.components.CalendarCardKt$m v4_1;
            if (!v11.changed(p18)) {
                v4_1 = 2;
            } else {
                v4_1 = 4;
            }
            v4_2 = (v4_1 | p21);
        }
        if ((p21 & 112) == 0) {
            int v5_2;
            if (!v11.changedInstance(p19)) {
                v5_2 = 16;
            } else {
                v5_2 = 32;
            }
            v4_2 |= v5_2;
        }
        if (((v4_2 & 91) == 18) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-204965967, v4_2, -1, "com.yunke.helper.compose.components.MonthArrow (CalendarCard.kt:155)");
            }
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p18, v11, (v4_2 & 14)), 0, com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.R7()), com.yunke.helper.compose.components.CalendarCardKt.CalendarArrowBoxShape), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), p19, v11, (v4_2 & 112)), 0, 0, 0, 0, v11, 56, 120);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_4 = v11.endRestartGroup();
        if (v3_4 != null) {
            v3_4.updateScope(new com.yunke.helper.compose.components.CalendarCardKt$m(p18, p19, p21));
            return;
        } else {
            return;
        }
    }

    private static final void MonthGrid(java.time.YearMonth p21, java.time.LocalDate p22, java.time.LocalDate p23, java.util.Set p24, kotlin.jvm.functions.Function1 p25, androidx.compose.runtime.Composer p26, int p27)
    {
        int v2_1 = p26.startRestartGroup(-1234698153);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1234698153, p27, -1, "com.yunke.helper.compose.components.MonthGrid (CalendarCard.kt:219)");
        }
        v2_1.startReplaceableGroup(1157296644);
        java.time.LocalDate v3_0 = v2_1.changed(p21);
        java.util.Set v4_1 = v2_1.rememberedValue();
        if ((v3_0 != null) || (v4_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
            v4_1 = com.yunke.helper.compose.components.CalendarCardKt.monthCells(p21);
            v2_1.updateRememberedValue(v4_1);
        }
        v2_1.endReplaceableGroup();
        java.util.Set v4_2 = ((java.util.List) v4_1);
        v2_1.startReplaceableGroup(1157296644);
        com.yunke.helper.compose.components.CalendarCardKt$n v0_2 = v2_1.changed(p21);
        java.time.LocalDate v3_3 = v2_1.rememberedValue();
        if ((v0_2 != null) || (v3_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
            v3_3 = com.yunke.helper.compose.components.CalendarCardKt.monthLunarLabels(p21);
            v2_1.updateRememberedValue(v3_3);
        }
        v2_1.endReplaceableGroup();
        java.time.LocalDate v3_4 = ((java.util.Map) v3_3);
        java.util.Set v4_4 = kotlin.collections.CollectionsKt.chunked(v4_2, 7).iterator();
        while (v4_4.hasNext()) {
            int v5_5 = ((java.util.List) v4_4.next());
            int v7_14 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), com.yunke.helper.compose.theme.AppDimensions.a.P7());
            v2_1.startReplaceableGroup(693286680);
            int v10_0 = 0;
            androidx.compose.ui.Modifier v8_16 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), androidx.compose.ui.Alignment.Companion.getTop(), v2_1, 0);
            v2_1.startReplaceableGroup(-1323940314);
            boolean v9_9 = ((androidx.compose.ui.unit.Density) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.foundation.layout.RowScopeInstance v11_2 = ((androidx.compose.ui.unit.LayoutDirection) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier$Companion v12_2 = ((androidx.compose.ui.platform.ViewConfiguration) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_0 = v13_0.getConstructor();
            int v7_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_14);
            if (v2_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_1.startReusableNode();
            if (!v2_1.getInserting()) {
                v2_1.useNode();
            } else {
                v2_1.createNode(v14_0);
            }
            v2_1.disableReusing();
            int v14_1 = androidx.compose.runtime.Updater.constructor-impl(v2_1);
            androidx.compose.runtime.Updater.set-impl(v14_1, v8_16, v13_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_1, v9_9, v13_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_1, v11_2, v13_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_1, v12_2, v13_0.getSetViewConfiguration());
            v2_1.enableReusing();
            v7_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_1)), v2_1, Integer.valueOf(0));
            v2_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v11_3 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            v2_1.startReplaceableGroup(1663766028);
            java.util.Iterator v19 = v5_5.iterator();
            while (v19.hasNext()) {
                androidx.compose.foundation.layout.RowScopeInstance v20_1;
                int v2_2;
                int v7_7;
                int v7_6 = ((java.time.LocalDate) v19.next());
                if (v7_6 != 0) {
                    v2_1.startReplaceableGroup(1043889717);
                    androidx.compose.ui.Modifier v8_9 = kotlin.jvm.internal.Intrinsics.areEqual(v7_6, p22);
                    boolean v9_2 = kotlin.jvm.internal.Intrinsics.areEqual(v7_6, p23);
                    int v17_0 = v10_0;
                    int v10_1 = p24.contains(v7_6);
                    int v14_4 = ((String) v3_4.get(v7_6));
                    if (v14_4 == 0) {
                        v14_4 = "";
                    }
                    v20_1 = v11_3;
                    int v16_2 = v2_1;
                    v2_2 = v17_0;
                    com.yunke.helper.compose.components.CalendarCardKt.DayCell(v7_6, v8_9, v9_2, v10_1, v14_4, 0, 0, p25, androidx.compose.foundation.layout.RowScope.weight$default(v11_3, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v16_2, (((p27 << 9) & 29360128) | 1769480), 0);
                    v7_7 = v16_2;
                    v7_7.endReplaceableGroup();
                } else {
                    v2_1.startReplaceableGroup(1043889633);
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(v11_3, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v2_1, v10_0);
                    v2_1.endReplaceableGroup();
                    v7_7 = v2_1;
                    v2_2 = v10_0;
                    v20_1 = v11_3;
                }
                v10_0 = v2_2;
                v2_1 = v7_7;
                v11_3 = v20_1;
            }
            int v7_4 = v2_1;
            int v2_0 = v10_0;
            androidx.compose.foundation.layout.RowScopeInstance v20_0 = v11_3;
            v7_4.endReplaceableGroup();
            v7_4.startReplaceableGroup(521205038);
            int v5_1 = (7 - v5_5.size());
            while (v10_0 < v5_1) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(v20_0, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v7_4, v2_0);
                v10_0++;
            }
            v7_4.endReplaceableGroup();
            v7_4.endReplaceableGroup();
            v7_4.endNode();
            v7_4.endReplaceableGroup();
            v7_4.endReplaceableGroup();
            v2_1 = v7_4;
        }
        int v7_10 = v2_1;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        int v7_11 = v7_10.endRestartGroup();
        if (v7_11 != 0) {
            v7_11.updateScope(new com.yunke.helper.compose.components.CalendarCardKt$n(p21, p22, p23, p24, p25, p27));
            return;
        } else {
            return;
        }
    }

    private static final void MonthHeader(java.time.YearMonth p29, kotlin.jvm.functions.Function0 p30, kotlin.jvm.functions.Function0 p31, androidx.compose.runtime.Composer p32, int p33)
    {
        com.yunke.helper.compose.components.CalendarCardKt$o v4_7 = p32.startRestartGroup(2094527993);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(2094527993, p33, -1, "com.yunke.helper.compose.components.MonthHeader (CalendarCard.kt:132)");
        }
        androidx.compose.runtime.ScopeUpdateScope v3_8 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)), 0, 2, 0);
        java.time.YearMonth v5_13 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getSpaceBetween();
        long v6_6 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
        v4_7.startReplaceableGroup(693286680);
        java.time.YearMonth v5_14 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v5_13, v6_6, v4_7, 54);
        v4_7.startReplaceableGroup(-1323940314);
        long v6_10 = ((androidx.compose.ui.unit.Density) v4_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.ui.unit.LayoutDirection v7_5 = ((androidx.compose.ui.unit.LayoutDirection) v4_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        long v8_4 = ((androidx.compose.ui.platform.ViewConfiguration) v4_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v9 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v10_1 = v9.getConstructor();
        androidx.compose.runtime.ScopeUpdateScope v3_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_8);
        if (v4_7.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v4_7.startReusableNode();
        if (!v4_7.getInserting()) {
            v4_7.useNode();
        } else {
            v4_7.createNode(v10_1);
        }
        v4_7.disableReusing();
        int v10_2 = androidx.compose.runtime.Updater.constructor-impl(v4_7);
        androidx.compose.runtime.Updater.set-impl(v10_2, v5_14, v9.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v10_2, v6_10, v9.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v10_2, v7_5, v9.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v10_2, v8_4, v9.getSetViewConfiguration());
        v4_7.enableReusing();
        v3_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_7)), v4_7, Integer.valueOf(0));
        v4_7.startReplaceableGroup(2058660585);
        com.yunke.helper.compose.components.CalendarCardKt.MonthArrow(2131231379, p30, v4_7, (p33 & 112));
        androidx.compose.runtime.ScopeUpdateScope v3_0 = p29.getYear();
        java.time.YearMonth v5_1 = p29.getMonthValue();
        long v6_1 = new StringBuilder();
        v6_1.append(v3_0);
        v6_1.append("年");
        v6_1.append(v5_1);
        v6_1.append("月");
        androidx.compose.runtime.Composer v25 = v4_7;
        androidx.compose.material.TextKt.Text--4IGK_g(v6_1.toString(), 0, com.yunke.helper.compose.theme.AppColors.a.N0(), com.yunke.helper.compose.theme.AppDimensions.a.yg(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25, 200064, 0, 131026);
        androidx.compose.runtime.ScopeUpdateScope v3_5 = v25;
        com.yunke.helper.compose.components.CalendarCardKt.MonthArrow(2131231380, p31, v3_5, ((p33 >> 3) & 112));
        v3_5.endReplaceableGroup();
        v3_5.endNode();
        v3_5.endReplaceableGroup();
        v3_5.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v3_6 = v3_5.endRestartGroup();
        if (v3_6 != null) {
            v3_6.updateScope(new com.yunke.helper.compose.components.CalendarCardKt$o(p29, p30, p31, p33));
            return;
        } else {
            return;
        }
    }

    private static final void WeekRow(java.time.LocalDate p20, java.time.LocalDate p21, java.util.Set p22, kotlin.jvm.functions.Function1 p23, androidx.compose.runtime.Composer p24, int p25)
    {
        androidx.compose.runtime.Composer v15 = p24.startRestartGroup(632959296);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(632959296, p25, -1, "com.yunke.helper.compose.components.WeekRow (CalendarCard.kt:189)");
        }
        com.yunke.helper.compose.components.CalendarCardKt$p v0_1 = com.yunke.helper.compose.components.CalendarCardKt.mondayOfWeek(p20);
        v15.startReplaceableGroup(1157296644);
        java.time.LocalDate v1_5 = v15.changed(v0_1);
        java.time.LocalDate v2_1 = v15.rememberedValue();
        if ((v1_5 != null) || (v2_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
            v2_1 = com.yunke.helper.compose.components.CalendarCardKt.weekLunarLabels(v0_1);
            v15.updateRememberedValue(v2_1);
        }
        v15.endReplaceableGroup();
        java.time.LocalDate v2_2 = ((java.util.Map) v2_1);
        java.time.LocalDate v1_11 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), com.yunke.helper.compose.theme.AppDimensions.a.Q7());
        v15.startReplaceableGroup(693286680);
        java.util.Set v3_13 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), androidx.compose.ui.Alignment.Companion.getTop(), v15, 0);
        v15.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function1 v4_9 = ((androidx.compose.ui.unit.Density) v15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.foundation.layout.RowScopeInstance v7_7 = ((androidx.compose.ui.unit.LayoutDirection) v15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        boolean v8_7 = ((androidx.compose.ui.platform.ViewConfiguration) v15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        boolean v9_9 = androidx.compose.ui.node.ComposeUiNode.Companion;
        String v10_2 = v9_9.getConstructor();
        java.time.LocalDate v1_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_11);
        if (v15.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v15.startReusableNode();
        if (!v15.getInserting()) {
            v15.useNode();
        } else {
            v15.createNode(v10_2);
        }
        v15.disableReusing();
        String v10_3 = androidx.compose.runtime.Updater.constructor-impl(v15);
        androidx.compose.runtime.Updater.set-impl(v10_3, v3_13, v9_9.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v10_3, v4_9, v9_9.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v10_3, v7_7, v9_9.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v10_3, v8_7, v9_9.getSetViewConfiguration());
        v15.enableReusing();
        v1_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15)), v15, Integer.valueOf(0));
        v15.startReplaceableGroup(2058660585);
        androidx.compose.foundation.layout.RowScopeInstance v7_0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
        v15.startReplaceableGroup(1149603130);
        java.time.LocalDate v1_2 = 0;
        while (v1_2 < 7) {
            androidx.compose.runtime.ScopeUpdateScope v6_1 = v0_1.plusDays(((long) v1_2));
            kotlin.jvm.functions.Function1 v4_2 = kotlin.jvm.internal.Intrinsics.areEqual(v6_1, p20);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "date");
            androidx.compose.ui.Modifier v14_0 = kotlin.jvm.internal.Intrinsics.areEqual(v6_1, p21);
            int v16_0 = p22.contains(v6_1);
            boolean v9_1 = ((String) v2_2.get(v6_1));
            if (!v9_1) {
                v9_1 = "";
            }
            androidx.compose.foundation.layout.RowScopeInstance v19 = v7_0;
            com.yunke.helper.compose.components.CalendarCardKt.DayCell(v6_1, v4_2, v14_0, v16_0, v9_1, 1, ((String) com.yunke.helper.compose.components.CalendarCardKt.WEEKDAY_LABELS.get(v1_2)), p23, androidx.compose.foundation.layout.RowScope.weight$default(v7_0, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v15, (((p25 << 12) & 29360128) | 196616), 0);
            v1_2++;
            v7_0 = v19;
        }
        v15.endReplaceableGroup();
        v15.endReplaceableGroup();
        v15.endNode();
        v15.endReplaceableGroup();
        v15.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v6_0 = v15.endRestartGroup();
        if (v6_0 != null) {
            v6_0.updateScope(new com.yunke.helper.compose.components.CalendarCardKt$p(p20, p21, p22, p23, p25));
            return;
        } else {
            return;
        }
    }

    private static final void WeekdayHeader(androidx.compose.runtime.Composer p28, int p29)
    {
        com.yunke.helper.compose.components.CalendarCardKt$q v23_0;
        com.yunke.helper.compose.components.CalendarCardKt$q v2_3 = p28.startRestartGroup(-1466508728);
        if ((p29 == 0) && (v2_3.getSkipping())) {
            v2_3.skipToGroupEnd();
            v23_0 = v2_3;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1466508728, p29, -1, "com.yunke.helper.compose.components.WeekdayHeader (CalendarCard.kt:173)");
            }
            boolean v1_4 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
            v2_3.startReplaceableGroup(693286680);
            androidx.compose.foundation.layout.RowScopeInstance v3_8 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), androidx.compose.ui.Alignment.Companion.getTop(), v2_3, 0);
            v2_3.startReplaceableGroup(-1323940314);
            long v4_14 = ((androidx.compose.ui.unit.Density) v2_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v6_4 = ((androidx.compose.ui.unit.LayoutDirection) v2_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_3 = ((androidx.compose.ui.platform.ViewConfiguration) v2_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_3 = v8_1.getConstructor();
            boolean v1_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_4);
            if (v2_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_3.startReusableNode();
            if (!v2_3.getInserting()) {
                v2_3.useNode();
            } else {
                v2_3.createNode(v9_3);
            }
            v2_3.disableReusing();
            int v9_4 = androidx.compose.runtime.Updater.constructor-impl(v2_3);
            androidx.compose.runtime.Updater.set-impl(v9_4, v3_8, v8_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_4, v4_14, v8_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_4, v6_4, v8_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_4, v7_3, v8_1.getSetViewConfiguration());
            v2_3.enableReusing();
            v1_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_3)), v2_3, Integer.valueOf(0));
            v2_3.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v3_3 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            v2_3.startReplaceableGroup(-540648136);
            boolean v1_9 = com.yunke.helper.compose.components.CalendarCardKt.WEEKDAY_LABELS.iterator();
            while (v1_9.hasNext()) {
                androidx.compose.foundation.layout.RowScopeInstance v27 = v3_3;
                com.yunke.helper.compose.components.CalendarCardKt$q v23_1 = v2_3;
                androidx.compose.material.TextKt.Text--4IGK_g(((String) v1_9.next()), androidx.compose.foundation.layout.RowScope.weight$default(v3_3, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), com.yunke.helper.compose.theme.AppColors.a.Q0(), com.yunke.helper.compose.theme.AppDimensions.a.vg(), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, v23_1, 3456, 0, 130544);
                v2_3 = v23_1;
                v3_3 = v27;
            }
            v23_0 = v2_3;
            v23_0.endReplaceableGroup();
            v23_0.endReplaceableGroup();
            v23_0.endNode();
            v23_0.endReplaceableGroup();
            v23_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_2 = v23_0.endRestartGroup();
        if (v1_2) {
            v1_2.updateScope(new com.yunke.helper.compose.components.CalendarCardKt$q(p29));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$CalendarCardPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.CalendarCardKt.CalendarCardPreview(p0, p1);
        return;
    }

    public static final synthetic void access$CollapseToggle(kotlin.jvm.functions.Function0 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.compose.components.CalendarCardKt.CollapseToggle(p0, p1, p2);
        return;
    }

    public static final synthetic void access$DayCell(java.time.LocalDate p0, boolean p1, boolean p2, boolean p3, String p4, boolean p5, String p6, kotlin.jvm.functions.Function1 p7, androidx.compose.ui.Modifier p8, androidx.compose.runtime.Composer p9, int p10, int p11)
    {
        com.yunke.helper.compose.components.CalendarCardKt.DayCell(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static final synthetic void access$ExpandToggle(kotlin.jvm.functions.Function0 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.compose.components.CalendarCardKt.ExpandToggle(p0, p1, p2);
        return;
    }

    public static final synthetic void access$MonthArrow(int p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.compose.components.CalendarCardKt.MonthArrow(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MonthGrid(java.time.YearMonth p0, java.time.LocalDate p1, java.time.LocalDate p2, java.util.Set p3, kotlin.jvm.functions.Function1 p4, androidx.compose.runtime.Composer p5, int p6)
    {
        com.yunke.helper.compose.components.CalendarCardKt.MonthGrid(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$MonthHeader(java.time.YearMonth p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.compose.components.CalendarCardKt.MonthHeader(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$WeekRow(java.time.LocalDate p0, java.time.LocalDate p1, java.util.Set p2, kotlin.jvm.functions.Function1 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.compose.components.CalendarCardKt.WeekRow(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$WeekdayHeader(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.CalendarCardKt.WeekdayHeader(p0, p1);
        return;
    }

    private static final String lunarOf(java.time.LocalDate p3)
    {
        String v3_8 = com.haibin.calendarview.g.e(p3.getYear(), p3.getMonthValue(), p3.getDayOfMonth());
        String v3_1 = v3_8[2];
        if (v3_1 != 1) {
            return com.yunke.helper.compose.components.CalendarCardKt.LUNAR_DAY_NAMES[((v3_1 - 1) % 30)];
        } else {
            return com.yunke.helper.compose.components.CalendarCardKt.LUNAR_MONTH_NAMES[((v3_8[1] - 1) % 12)];
        }
    }

    public static final java.time.LocalDate mondayOfWeek(java.time.LocalDate p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "date");
        java.time.LocalDate v2_1 = p2.minusDays(((long) (p2.getDayOfWeek().getValue() - 1)));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "date.minusDays((date.day…Week.value - 1).toLong())");
        return v2_1;
    }

    public static final java.util.List monthCells(java.time.YearMonth p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "ym");
        java.util.Iterator v1_6 = (p5.atDay(1).getDayOfWeek().getValue() - 1);
        java.util.ArrayList v2_1 = new java.util.ArrayList(v1_6);
        java.time.LocalDate v3_0 = 0;
        while (v3_0 < v1_6) {
            v2_1.add(0);
            v3_0++;
        }
        java.util.Iterator v1_1 = new kotlin.ranges.IntRange(1, p5.lengthOfMonth());
        java.util.ArrayList v0_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_1, 10));
        java.util.Iterator v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            v0_3.add(p5.atDay(((kotlin.collections.IntIterator) v1_2).nextInt()));
        }
        return kotlin.collections.CollectionsKt.plus(v2_1, v0_3);
    }

    public static final java.util.Map monthLunarLabels(java.time.YearMonth p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "ym");
        java.util.Iterator v0_3 = new kotlin.ranges.IntRange(1, p5.lengthOfMonth());
        java.util.LinkedHashMap v2_2 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_3, 10)), 16));
        java.util.Iterator v0_1 = v0_3.iterator();
        while (v0_1.hasNext()) {
            Object v1_5 = ((kotlin.collections.IntIterator) v0_1).nextInt();
            Object v3_0 = p5.atDay(v1_5);
            Object v1_6 = p5.atDay(v1_5);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "ym.atDay(d)");
            Object v1_8 = kotlin.TuplesKt.to(v3_0, com.yunke.helper.compose.components.CalendarCardKt.lunarOf(v1_6));
            v2_2.put(v1_8.getFirst(), v1_8.getSecond());
        }
        return v2_2;
    }

    public static final java.util.Map weekLunarLabels(java.time.LocalDate p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "monday");
        java.util.Iterator v0_3 = new kotlin.ranges.IntRange(0, 6);
        java.util.LinkedHashMap v2_2 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_3, 10)), 16));
        java.util.Iterator v0_1 = v0_3.iterator();
        while (v0_1.hasNext()) {
            Object v3_0 = ((long) ((kotlin.collections.IntIterator) v0_1).nextInt());
            Object v1_6 = p5.plusDays(v3_0);
            Object v3_1 = p5.plusDays(v3_0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "monday.plusDays(d.toLong())");
            Object v1_8 = kotlin.TuplesKt.to(v1_6, com.yunke.helper.compose.components.CalendarCardKt.lunarOf(v3_1));
            v2_2.put(v1_8.getFirst(), v1_8.getSecond());
        }
        return v2_2;
    }
}
