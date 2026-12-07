package com.yunke.helper.assistreply.screen;
public final class AssistReminderScreenKt {

    public static final void AssistReminderScreen(kotlin.jvm.functions.Function1 p70, androidx.compose.runtime.Composer p71, int p72)
    {
        String v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p70, "onConfirm");
        androidx.compose.runtime.Composer v9_6 = p71.startRestartGroup(-781876307);
        if ((p72 & 14) != 0) {
            v3_0 = p72;
        } else {
            String v3_2;
            if (!v9_6.changedInstance(p70)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_0 = (p72 | v3_2);
        }
        if (((v3_0 & 11) == 2) && (v9_6.getSkipping())) {
            v9_6.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-781876307, v3_0, -1, "com.yunke.helper.assistreply.screen.AssistReminderScreen (AssistReminderScreen.kt:54)");
            }
            v9_6.startReplaceableGroup(-492369756);
            androidx.compose.ui.Modifier$Companion v2_4 = v9_6.rememberedValue();
            androidx.compose.runtime.Composer$Companion v28 = androidx.compose.runtime.Composer.Companion;
            if (v2_4 == v28.getEmpty()) {
                v2_4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
                v9_6.updateRememberedValue(v2_4);
            }
            v9_6.endReplaceableGroup();
            androidx.compose.ui.Modifier$Companion v2_6 = ((androidx.compose.runtime.MutableState) v2_4);
            String v3_31 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.graphics.Color$Companion v29 = androidx.compose.ui.graphics.Color.Companion;
            int v6_27 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_31, 0, 1, 0), androidx.compose.ui.graphics.Color.copy-wmQWz5c$default(v29.getBlack-0d7_KjU(), 1056964608, 0, 0, 0, 14, 0), 0, 2, 0);
            androidx.compose.ui.Alignment$Companion v30 = androidx.compose.ui.Alignment.Companion;
            long v7_23 = v30.getCenter();
            v9_6.startReplaceableGroup(733328855);
            long v7_24 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v7_23, 0, v9_6, 6);
            v9_6.startReplaceableGroup(-1323940314);
            int v4_39 = ((androidx.compose.ui.unit.Density) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v5_52 = ((androidx.compose.ui.unit.LayoutDirection) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_23 = ((androidx.compose.ui.platform.ViewConfiguration) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v31 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_11 = v31.getConstructor();
            int v6_48 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_27);
            if (v9_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_6.startReusableNode();
            if (!v9_6.getInserting()) {
                v9_6.useNode();
            } else {
                v9_6.createNode(v13_11);
            }
            v9_6.disableReusing();
            int v13_0 = androidx.compose.runtime.Updater.constructor-impl(v9_6);
            androidx.compose.runtime.Updater.set-impl(v13_0, v7_24, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_0, v4_39, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_0, v5_52, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_0, v11_23, v31.getSetViewConfiguration());
            v9_6.enableReusing();
            v6_48.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_6)), v9_6, Integer.valueOf(0));
            v9_6.startReplaceableGroup(2058660585);
            long v5_3 = androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_31, androidx.compose.ui.unit.Dp.constructor-impl(1133903872));
            v9_6.startReplaceableGroup(733328855);
            int v6_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v30.getTopStart(), 0, v9_6, 0);
            v9_6.startReplaceableGroup(-1323940314);
            long v7_3 = ((androidx.compose.ui.unit.Density) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_2 = ((androidx.compose.ui.unit.LayoutDirection) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_3 = ((androidx.compose.ui.platform.ViewConfiguration) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_0 = v31.getConstructor();
            long v5_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_3);
            if (v9_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_6.startReusableNode();
            if (!v9_6.getInserting()) {
                v9_6.useNode();
            } else {
                v9_6.createNode(v8_0);
            }
            v9_6.disableReusing();
            int v8_1 = androidx.compose.runtime.Updater.constructor-impl(v9_6);
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_1, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v7_3, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v11_2, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v14_3, v31.getSetViewConfiguration());
            v9_6.enableReusing();
            v5_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_6)), v9_6, Integer.valueOf(0));
            v9_6.startReplaceableGroup(2058660585);
            int v14_4 = v3_31;
            int v32_0 = v2_6;
            int v10_0 = v9_6;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231353, v9_6, 0), 0, androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.matchParentSize(v3_31), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillBounds(), 0, 0, v10_0, 24632, 104);
            androidx.compose.runtime.Composer v9_1 = v10_0;
            String v3_5 = ((float) 29);
            int v4_9 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14_4, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(v3_5), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)), androidx.compose.ui.unit.Dp.constructor-impl(v3_5), 0, 8, 0);
            v9_1.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v35 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            long v5_10 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v35.getTop(), v30.getStart(), v9_1, 0);
            v9_1.startReplaceableGroup(-1323940314);
            long v7_8 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_6 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_3 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_4 = v31.getConstructor();
            int v4_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_9);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v11_4);
            }
            v9_1.disableReusing();
            int v11_5 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v11_5, v5_10, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_5, v7_8, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_5, v8_6, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_5, v10_3, v31.getSetViewConfiguration());
            v9_1.enableReusing();
            v4_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistPanelTokens v34 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
            androidx.compose.ui.text.font.FontWeight$Companion v36 = androidx.compose.ui.text.font.FontWeight.Companion;
            com.yunke.helper.assistreply.screen.AssistReminderScreenKt.GradientText-WxQOpUA("辅助回复", v34.G(), androidx.compose.ui.unit.TextUnitKt.getSp(21), v36.getSemiBold(), 0, v9_1, 3510, 16);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_4, androidx.compose.ui.unit.Dp.constructor-impl(((float) 2))), v9_1, 6);
            com.yunke.helper.assistreply.screen.AssistReminderScreenKt.GradientText-WxQOpUA("会按当前会话生成AI推荐话术", v34.F(), androidx.compose.ui.unit.TextUnitKt.getSp(15), v36.getMedium(), 0, v9_1, 3510, 16);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_4, androidx.compose.ui.unit.Dp.constructor-impl(((float) 28))), v9_1, 6);
            String v3_18 = v30.getCenterVertically();
            v9_1.startReplaceableGroup(693286680);
            String v3_19 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v35.getStart(), v3_18, v9_1, 48);
            v9_1.startReplaceableGroup(-1323940314);
            long v5_23 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_17 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v7_13 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_9 = v31.getConstructor();
            int v10_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v14_4);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v8_9);
            }
            v9_1.disableReusing();
            int v8_10 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v8_10, v3_19, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_10, v5_23, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_10, v6_17, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_10, v7_13, v31.getSetViewConfiguration());
            v9_1.enableReusing();
            v10_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistReminderScreenKt.GradientText-WxQOpUA("每张卡支持三个手势", v34.E(), androidx.compose.ui.unit.TextUnitKt.getSp(18), v36.getMedium(), 0, v9_1, 3510, 16);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14_4, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), v9_1, 6);
            int v10_9 = v9_1;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231356, v9_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v14_4, androidx.compose.ui.unit.Dp.constructor-impl(((float) 20)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 18))), 0, 0, 0, 0, v10_9, 440, 120);
            androidx.compose.runtime.Composer v9_3 = v10_9;
            v9_3.endReplaceableGroup();
            v9_3.endNode();
            v9_3.endReplaceableGroup();
            v9_3.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_4, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), v9_3, 6);
            int v23_1 = new androidx.compose.ui.text.TextStyle;
            v23_1(v34.D(), androidx.compose.ui.unit.TextUnitKt.getSp(15), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.unit.TextUnitKt.getSp(30), 0, 0, 0, 0, 0, 4128764, 0);
            androidx.compose.runtime.Composer v24_3 = v9_3;
            androidx.compose.ui.Modifier$Companion v2_7 = v14_4;
            androidx.compose.material.TextKt.Text--4IGK_g("单击卡片 → 填充输入框\n双击卡片 → 直接发送\n长按卡片 → 复制话术", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v23_1, v24_3, 6, 0, 65534);
            androidx.compose.runtime.Composer v9_5 = v24_3;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_7, androidx.compose.ui.unit.Dp.constructor-impl(((float) 20))), v9_5, 6);
            int v4_23 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_7, 0, 1, 0);
            String v3_44 = v30.getCenter();
            v9_5.startReplaceableGroup(733328855);
            String v3_45 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_44, 0, v9_5, 6);
            v9_5.startReplaceableGroup(-1323940314);
            long v5_35 = ((androidx.compose.ui.unit.Density) v9_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_26 = ((androidx.compose.ui.unit.LayoutDirection) v9_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v7_21 = ((androidx.compose.ui.platform.ViewConfiguration) v9_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_15 = v31.getConstructor();
            int v4_24 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_23);
            if (v9_5.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_5.startReusableNode();
            if (!v9_5.getInserting()) {
                v9_5.useNode();
            } else {
                v9_5.createNode(v8_15);
            }
            v9_5.disableReusing();
            int v8_16 = androidx.compose.runtime.Updater.constructor-impl(v9_5);
            androidx.compose.runtime.Updater.set-impl(v8_16, v3_45, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_16, v5_35, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_16, v6_26, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_16, v7_21, v31.getSetViewConfiguration());
            v9_5.enableReusing();
            v4_24.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_5)), v9_5, Integer.valueOf(0));
            v9_5.startReplaceableGroup(2058660585);
            int v4_30 = androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_7, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 45))), v34.B(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50), 0, 4, 0);
            v9_5.startReplaceableGroup(511388516);
            long v7_22 = v32_0;
            int v6_29 = (v9_5.changed(p70) | v9_5.changed(v7_22));
            int v8_18 = v9_5.rememberedValue();
            if ((v6_29 != 0) || (v8_18 == v28.getEmpty())) {
                v8_18 = new com.yunke.helper.assistreply.screen.AssistReminderScreenKt$a(p70, v7_22);
                v9_5.updateRememberedValue(v8_18);
            }
            v9_5.endReplaceableGroup();
            int v4_31 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v4_30, ((kotlin.jvm.functions.Function0) v8_18), v9_5, 0);
            int v8_21 = v30.getCenter();
            v9_5.startReplaceableGroup(733328855);
            int v8_22 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v8_21, 0, v9_5, 6);
            v9_5.startReplaceableGroup(-1323940314);
            int v6_35 = ((androidx.compose.ui.unit.Density) v9_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_18 = ((androidx.compose.ui.unit.LayoutDirection) v9_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_17 = ((androidx.compose.ui.platform.ViewConfiguration) v9_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v12_7 = v31.getConstructor();
            int v4_32 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_31);
            if (v9_5.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_5.startReusableNode();
            if (!v9_5.getInserting()) {
                v9_5.useNode();
            } else {
                v9_5.createNode(v12_7);
            }
            v9_5.disableReusing();
            long v12_8 = androidx.compose.runtime.Updater.constructor-impl(v9_5);
            androidx.compose.runtime.Updater.set-impl(v12_8, v8_22, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_8, v6_35, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_8, v10_18, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_8, v11_17, v31.getSetViewConfiguration());
            v9_5.enableReusing();
            v4_32.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_5)), v9_5, Integer.valueOf(0));
            v9_5.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v24_5 = v9_5;
            int v69 = v7_22;
            androidx.compose.material.TextKt.Text--4IGK_g("知道了", 0, v29.getWhite-0d7_KjU(), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, v36.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24_5, 200070, 0, 131026);
            androidx.compose.runtime.Composer v9_8 = v24_5;
            v9_8.endReplaceableGroup();
            v9_8.endNode();
            v9_8.endReplaceableGroup();
            v9_8.endReplaceableGroup();
            v9_8.endReplaceableGroup();
            v9_8.endNode();
            v9_8.endReplaceableGroup();
            v9_8.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_7, androidx.compose.ui.unit.Dp.constructor-impl(((float) 7))), v9_8, 6);
            String v3_58 = v30.getCenterVertically();
            int v4_37 = v35.getCenter();
            androidx.compose.ui.Modifier v1_5 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_7, 0, 1, 0), 0, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)), 7, 0);
            v9_8.startReplaceableGroup(1157296644);
            long v7_26 = v69;
            long v5_43 = v9_8.changed(v7_26);
            int v6_40 = v9_8.rememberedValue();
            if ((v5_43 != 0) || (v6_40 == v28.getEmpty())) {
                v6_40 = new com.yunke.helper.assistreply.screen.AssistReminderScreenKt$b(v7_26);
                v9_8.updateRememberedValue(v6_40);
            }
            v9_8.endReplaceableGroup();
            androidx.compose.ui.Modifier v1_6 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v1_5, ((kotlin.jvm.functions.Function0) v6_40), v9_8, 6);
            v9_8.startReplaceableGroup(693286680);
            String v3_59 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v4_37, v3_58, v9_8, 54);
            v9_8.startReplaceableGroup(-1323940314);
            int v4_42 = ((androidx.compose.ui.unit.Density) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v5_50 = ((androidx.compose.ui.unit.LayoutDirection) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_46 = ((androidx.compose.ui.platform.ViewConfiguration) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_26 = v31.getConstructor();
            androidx.compose.ui.Modifier v1_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_6);
            if (v9_8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_8.startReusableNode();
            if (!v9_8.getInserting()) {
                v9_8.useNode();
            } else {
                v9_8.createNode(v8_26);
            }
            androidx.compose.ui.Modifier v1_9;
            v9_8.disableReusing();
            int v8_27 = androidx.compose.runtime.Updater.constructor-impl(v9_8);
            androidx.compose.runtime.Updater.set-impl(v8_27, v3_59, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_27, v4_42, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_27, v5_50, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_27, v6_46, v31.getSetViewConfiguration());
            v9_8.enableReusing();
            v1_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_8)), v9_8, Integer.valueOf(0));
            v9_8.startReplaceableGroup(2058660585);
            if (!com.yunke.helper.assistreply.screen.AssistReminderScreenKt.AssistReminderScreen$lambda$1(v7_26)) {
                v1_9 = 2131231354;
            } else {
                v1_9 = 2131231355;
            }
            int v10_25 = v9_8;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v1_9, v9_8, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_7, androidx.compose.ui.unit.Dp.constructor-impl(((float) 15))), 0, 0, 0, 0, v10_25, 440, 120);
            androidx.compose.runtime.Composer v9_10 = v10_25;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v2_7, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), v9_10, 6);
            androidx.compose.runtime.Composer v24_7 = v9_10;
            androidx.compose.material.TextKt.Text--4IGK_g("不再提示", 0, v34.C(), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24_7, 3462, 0, 131058);
            v9_6 = v24_7;
            v9_6.endReplaceableGroup();
            v9_6.endNode();
            v9_6.endReplaceableGroup();
            v9_6.endReplaceableGroup();
            v9_6.endReplaceableGroup();
            v9_6.endNode();
            v9_6.endReplaceableGroup();
            v9_6.endReplaceableGroup();
            v9_6.endReplaceableGroup();
            v9_6.endNode();
            v9_6.endReplaceableGroup();
            v9_6.endReplaceableGroup();
            v9_6.endReplaceableGroup();
            v9_6.endNode();
            v9_6.endReplaceableGroup();
            v9_6.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_4 = v9_6.endRestartGroup();
        if (v0_4) {
            v0_4.updateScope(new com.yunke.helper.assistreply.screen.AssistReminderScreenKt$c(p70, p72));
            return;
        } else {
            return;
        }
    }

    private static final boolean AssistReminderScreen$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void AssistReminderScreen$lambda$2(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final void GradientText-WxQOpUA(String p41, androidx.compose.ui.graphics.Brush p42, long p43, androidx.compose.ui.text.font.FontWeight p45, androidx.compose.ui.Modifier p46, androidx.compose.runtime.Composer p47, int p48, int p49)
    {
        int v2_0;
        int v8_1;
        String v1_2 = p47.startRestartGroup(-579067496);
        if ((p49 & 1) == 0) {
            v8_1 = p41;
            if ((p48 & 14) != 0) {
                v2_0 = p48;
            } else {
                int v2_4;
                if (!v1_2.changed(p41)) {
                    v2_4 = 2;
                } else {
                    v2_4 = 4;
                }
                v2_0 = (v2_4 | p48);
            }
        } else {
            v2_0 = (p48 | 6);
            v8_1 = p41;
        }
        long v10_1;
        if ((p49 & 2) == 0) {
            v10_1 = p42;
            if ((p48 & 112) == 0) {
                long v3_4;
                if (!v1_2.changed(p42)) {
                    v3_4 = 16;
                } else {
                    v3_4 = 32;
                }
                v2_0 |= v3_4;
            }
        } else {
            v2_0 |= 48;
            v10_1 = p42;
        }
        long v12_1;
        if ((p49 & 4) == 0) {
            v12_1 = p43;
            if ((p48 & 896) == 0) {
                long v3_8;
                if (!v1_2.changed(p43)) {
                    v3_8 = 128;
                } else {
                    v3_8 = 256;
                }
                v2_0 |= v3_8;
            }
        } else {
            v2_0 |= 384;
            v12_1 = p43;
        }
        int v14_1;
        if ((p49 & 8) == 0) {
            v14_1 = p45;
            if ((p48 & 7168) == 0) {
                long v3_12;
                if (!v1_2.changed(p45)) {
                    v3_12 = 1024;
                } else {
                    v3_12 = 2048;
                }
                v2_0 |= v3_12;
            }
        } else {
            v2_0 |= 3072;
            v14_1 = p45;
        }
        int v4_2;
        long v3_13 = (p49 & 16);
        if (v3_13 == 0) {
            if ((57344 & p48) != 0) {
                v4_2 = p46;
            } else {
                String v5_2;
                v4_2 = p46;
                if (!v1_2.changed(p46)) {
                    v5_2 = 8192;
                } else {
                    v5_2 = 16384;
                }
                v2_0 |= v5_2;
            }
        } else {
            v2_0 |= 24576;
        }
        if (((46811 & v2_0) == 9362) && (v1_2.getSkipping())) {
            v1_2.skipToGroupEnd();
            String v29_1 = v1_2;
            long v6_0 = v4_2;
        } else {
            long v3_14;
            if (v3_13 == 0) {
                v3_14 = v4_2;
            } else {
                v3_14 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-579067496, v2_0, -1, "com.yunke.helper.assistreply.screen.GradientText (AssistReminderScreen.kt:186)");
            }
            v29_1 = v1_2;
            long v9_1 = v3_14;
            androidx.compose.material.TextKt.Text--4IGK_g(v8_1, v9_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(v10_1, 0, v12_1, v14_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0), v29_1, ((v2_0 & 14) | ((v2_0 >> 9) & 112)), 0, 65532);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v6_0 = v9_1;
        }
        long v9_2 = v29_1.endRestartGroup();
        if (v9_2 != 0) {
            v9_2.updateScope(new com.yunke.helper.assistreply.screen.AssistReminderScreenKt$d(p41, p42, p43, p45, v6_0, p48, p49));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewAssistReminder(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.ScopeUpdateScope v10_2 = p10.startRestartGroup(-17448838);
        if ((p11 == 0) && (v10_2.getSkipping())) {
            v10_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-17448838, p11, -1, "com.yunke.helper.assistreply.screen.PreviewAssistReminder (AssistReminderScreen.kt:205)");
            }
            boolean v0_6 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.ui.Modifier.Companion, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 32)), 0, 0, 13, 0);
            androidx.compose.runtime.SkippableUpdater v1_2 = androidx.compose.ui.Alignment.Companion.getTopCenter();
            v10_2.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v1_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_2, 0, v10_2, 6);
            v10_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v4_4 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v5_3 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_3 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v7_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v8_1 = v7_1.getConstructor();
            boolean v0_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_6);
            if (v10_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_2.startReusableNode();
            if (!v10_2.getInserting()) {
                v10_2.useNode();
            } else {
                v10_2.createNode(v8_1);
            }
            v10_2.disableReusing();
            androidx.compose.runtime.Composer v8_2 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
            androidx.compose.runtime.Updater.set-impl(v8_2, v1_3, v7_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v4_4, v7_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v5_3, v7_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v6_3, v7_1.getSetViewConfiguration());
            v10_2.enableReusing();
            v0_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
            v10_2.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistReminderScreenKt.AssistReminderScreen(com.yunke.helper.assistreply.screen.AssistReminderScreenKt$e.a, v10_2, 6);
            v10_2.endReplaceableGroup();
            v10_2.endNode();
            v10_2.endReplaceableGroup();
            v10_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_1 = v10_2.endRestartGroup();
        if (v10_1 != null) {
            v10_1.updateScope(new com.yunke.helper.assistreply.screen.AssistReminderScreenKt$f(p11));
            return;
        } else {
            return;
        }
    }

    public static final synthetic boolean access$AssistReminderScreen$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.assistreply.screen.AssistReminderScreenKt.AssistReminderScreen$lambda$1(p0);
    }

    public static final synthetic void access$AssistReminderScreen$lambda$2(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.assistreply.screen.AssistReminderScreenKt.AssistReminderScreen$lambda$2(p0, p1);
        return;
    }

    public static final synthetic void access$GradientText-WxQOpUA(String p0, androidx.compose.ui.graphics.Brush p1, long p2, androidx.compose.ui.text.font.FontWeight p4, androidx.compose.ui.Modifier p5, androidx.compose.runtime.Composer p6, int p7, int p8)
    {
        com.yunke.helper.assistreply.screen.AssistReminderScreenKt.GradientText-WxQOpUA(p0, p1, p2, p4, p5, p6, p7, p8);
        return;
    }

    public static final synthetic void access$PreviewAssistReminder(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistReminderScreenKt.PreviewAssistReminder(p0, p1);
        return;
    }
}
