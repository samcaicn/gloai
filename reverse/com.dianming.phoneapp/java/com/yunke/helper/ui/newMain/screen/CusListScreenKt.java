package com.yunke.helper.ui.newMain.screen;
public final class CusListScreenKt {
    private static final androidx.compose.ui.graphics.Brush WakeupAvatarBrush;
    private static final androidx.compose.ui.graphics.Brush WakeupCardBrush;
    private static final androidx.compose.foundation.shape.RoundedCornerShape WakeupCardShape;
    private static final androidx.compose.foundation.shape.RoundedCornerShape WakeupGreetingShape;
    private static final androidx.compose.ui.graphics.Brush WakeupNameBrush;
    private static final androidx.compose.foundation.shape.RoundedCornerShape WakeupPopupShape;
    private static final androidx.compose.foundation.shape.RoundedCornerShape WakeupTabBarShape;
    private static final androidx.compose.foundation.shape.RoundedCornerShape WakeupTabPillShape;
    private static final androidx.compose.ui.graphics.Brush WakeupTabTextBrush;
    private static final java.util.List previewCards;

    static CusListScreenKt()
    {
        java.util.List v0_0 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTabBarShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_0.xh());
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTabPillShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_0.Bh());
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupCardShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_0.ah());
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupPopupShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_0.ph());
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupGreetingShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_0.ih());
        com.yunke.helper.ui.newMain.model.CusUiModel v1_7 = androidx.compose.ui.graphics.Brush.Companion;
        java.util.List v0_6 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupCardBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v1_7, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.c4()), androidx.compose.ui.graphics.Color.box-impl(v0_6.b4())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupAvatarBrush = androidx.compose.ui.graphics.Brush$Companion.linearGradient-mHitzGk$default(v1_7, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.a4()), androidx.compose.ui.graphics.Color.box-impl(v0_6.Z3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupNameBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v1_7, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.X3()), androidx.compose.ui.graphics.Color.box-impl(v0_6.A3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTabTextBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v1_7, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.i4()), androidx.compose.ui.graphics.Color.box-impl(v0_6.h4())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.previewCards = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.model.CusUiModel[] {new com.yunke.helper.ui.newMain.model.CusUiModel("k1", "李晓霞", "李", 0, "XX-8886666", "最后触达：今天10:00  未回复·3小时", 0, com.yunke.helper.ui.newMain.model.CusTag.b, 8, 0), new com.yunke.helper.ui.newMain.model.CusUiModel("k2", "张大强", "张", 0, "XX-8886666", "最后触达：9月3日17:00  未回复·2天", 0, com.yunke.helper.ui.newMain.model.CusTag.c, 8, 0), new com.yunke.helper.ui.newMain.model.CusUiModel("k3", "王小美", "王", 0, "XX-8886666", "最后触达：今天09:12  未回复·5小时", "你好呀，朋友推荐我来找你，说你们家售后很靠谱。", com.yunke.helper.ui.newMain.model.CusTag.d, 8, 0)}));
        return;
    }

    private static final void CusCard(com.yunke.helper.ui.newMain.model.CusUiModel p80, kotlin.jvm.functions.Function1 p81, androidx.compose.runtime.Composer p82, int p83)
    {
        String v4_17;
        int v11_4 = p82.startRestartGroup(-616815391);
        if ((p83 & 14) != 0) {
            v4_17 = p83;
        } else {
            String v4_16;
            if (!v11_4.changed(p80)) {
                v4_16 = 2;
            } else {
                v4_16 = 4;
            }
            v4_17 = (v4_16 | p83);
        }
        if ((p83 & 112) == 0) {
            androidx.compose.ui.Modifier v5_6;
            if (!v11_4.changedInstance(p81)) {
                v5_6 = 16;
            } else {
                v5_6 = 32;
            }
            v4_17 |= v5_6;
        }
        if (((v4_17 & 91) == 18) && (v11_4.getSkipping())) {
            v11_4.skipToGroupEnd();
            androidx.compose.runtime.Composer v25_0 = v11_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-616815391, v4_17, -1, "com.yunke.helper.ui.newMain.screen.CusCard (CusListScreen.kt:422)");
            }
            v11_4.startReplaceableGroup(511388516);
            String v3_12 = (v11_4.changed(p80) | v11_4.changed(p81));
            String v4_44 = v11_4.rememberedValue();
            if ((v3_12 != null) || (v4_44 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_44 = new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusCard$onCardCopy$1$1(p81, p80);
                v11_4.updateRememberedValue(v4_44);
            }
            v11_4.endReplaceableGroup();
            String v3_19 = ((kotlin.jvm.functions.Function0) v4_44);
            int v15_2 = androidx.compose.ui.Modifier.Companion;
            int v7_16 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v15_2, 0, 1, 0);
            v11_4.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v29 = androidx.compose.ui.Alignment.Companion;
            int v9_27 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v29.getTopStart(), 0, v11_4, 0);
            v11_4.startReplaceableGroup(-1323940314);
            long v13_24 = ((androidx.compose.ui.unit.Density) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v8_40 = ((androidx.compose.ui.unit.LayoutDirection) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            String v14_5 = ((androidx.compose.ui.platform.ViewConfiguration) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v30 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_27 = v30.getConstructor();
            int v7_24 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_16);
            if (v11_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_4.startReusableNode();
            if (!v11_4.getInserting()) {
                v11_4.useNode();
            } else {
                v11_4.createNode(v12_27);
            }
            v11_4.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v11_4);
            androidx.compose.runtime.Updater.set-impl(v12_1, v9_27, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v13_24, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v8_40, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v14_5, v30.getSetViewConfiguration());
            v11_4.enableReusing();
            v7_24.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_4)), v11_4, Integer.valueOf(0));
            v11_4.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppDimensions v31 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v21_4 = com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupCardShape;
            com.yunke.helper.compose.theme.AppColors v32 = com.yunke.helper.compose.theme.AppColors.a;
            long v8_7 = v21_4;
            androidx.compose.ui.graphics.Color$Companion v33 = androidx.compose.ui.graphics.Color.Companion;
            int v7_5 = androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v15_2, 0, 1, 0), v31.jg(), v21_4, 0, v32.t3(), v32.t3(), 4, 0), v8_7), com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupCardBrush, 0, 0, 6, 0), v31.bh(), v33.getWhite-0d7_KjU(), v8_7);
            v11_4.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v34 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v9_10 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v34.getTop(), v29.getStart(), v11_4, 0);
            v11_4.startReplaceableGroup(-1323940314);
            int v10_6 = ((androidx.compose.ui.unit.Density) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_8 = ((androidx.compose.ui.unit.LayoutDirection) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v13_5 = ((androidx.compose.ui.platform.ViewConfiguration) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v8_9 = v30.getConstructor();
            int v7_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_5);
            if (v11_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_4.startReusableNode();
            if (!v11_4.getInserting()) {
                v11_4.useNode();
            } else {
                v11_4.createNode(v8_9);
            }
            long v8_13;
            v11_4.disableReusing();
            long v8_10 = androidx.compose.runtime.Updater.constructor-impl(v11_4);
            androidx.compose.runtime.Updater.set-impl(v8_10, v9_10, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_10, v10_6, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_10, v12_8, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_10, v13_5, v30.getSetViewConfiguration());
            v11_4.enableReusing();
            v7_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_4)), v11_4, Integer.valueOf(0));
            v11_4.startReplaceableGroup(2058660585);
            int v7_7 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v15_2, 0, 1, 0);
            if (p80.n() != null) {
                v8_13 = v31.Yg();
            } else {
                v8_13 = v31.Xg();
            }
            int v7_8 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v7_7, v8_13), v31.Vg(), 0, 0, 0, 14, 0);
            long v8_14 = v29.getCenterVertically();
            v11_4.startReplaceableGroup(693286680);
            long v8_15 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v34.getStart(), v8_14, v11_4, 48);
            v11_4.startReplaceableGroup(-1323940314);
            long v13_8 = ((androidx.compose.ui.unit.Density) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            String v4_27 = ((androidx.compose.ui.unit.LayoutDirection) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v5_10 = ((androidx.compose.ui.platform.ViewConfiguration) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v6_9 = v30.getConstructor();
            int v7_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_8);
            if (v11_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_4.startReusableNode();
            if (!v11_4.getInserting()) {
                v11_4.useNode();
            } else {
                v11_4.createNode(v6_9);
            }
            kotlin.Unit v0_13;
            String v3_9;
            kotlin.jvm.functions.Function3 v82_1;
            v11_4.disableReusing();
            long v6_10 = androidx.compose.runtime.Updater.constructor-impl(v11_4);
            androidx.compose.runtime.Updater.set-impl(v6_10, v8_15, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_10, v13_8, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_10, v4_27, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_10, v5_10, v30.getSetViewConfiguration());
            v11_4.enableReusing();
            v7_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_4)), v11_4, Integer.valueOf(0));
            v11_4.startReplaceableGroup(2058660585);
            String v4_31 = p80.l();
            if ((v4_31 != null) && (v4_31.length() != 0)) {
                v11_4.startReplaceableGroup(-1667948991);
                String v4_34 = p80.l();
                if (v4_34 == null) {
                    v4_34 = "";
                }
                int v23 = 0;
                int v24 = -1323940314;
                com.yunke.helper.compose.components.GlideCircleAvatarKt.GlideCircleAvatar-GQHYyFg(v4_34, v31.Sg(), 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 0)), 0, v11_4, 24624, 44);
                v11_4.endReplaceableGroup();
                v82_1 = v3_19;
                v3_9 = v15_2;
                v0_13 = 6;
            } else {
                v11_4.startReplaceableGroup(-1667949692);
                String v4_38 = androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v15_2, v31.Sg()), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupAvatarBrush, 0, 0, 6, 0);
                androidx.compose.ui.Modifier v5_18 = v29.getCenter();
                v11_4.startReplaceableGroup(733328855);
                androidx.compose.ui.Modifier v5_19 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_18, 0, v11_4, 6);
                v11_4.startReplaceableGroup(-1323940314);
                int v9_17 = ((androidx.compose.ui.unit.Density) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v10_11 = ((androidx.compose.ui.unit.LayoutDirection) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v12_13 = ((androidx.compose.ui.platform.ViewConfiguration) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                long v13_10 = v30.getConstructor();
                String v4_39 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_38);
                if (v11_4.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v11_4.startReusableNode();
                if (!v11_4.getInserting()) {
                    v11_4.useNode();
                } else {
                    v11_4.createNode(v13_10);
                }
                v11_4.disableReusing();
                long v13_11 = androidx.compose.runtime.Updater.constructor-impl(v11_4);
                androidx.compose.runtime.Updater.set-impl(v13_11, v5_19, v30.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v13_11, v9_17, v30.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v13_11, v10_11, v30.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v13_11, v12_13, v30.getSetViewConfiguration());
                v11_4.enableReusing();
                v4_39.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_4)), v11_4, Integer.valueOf(0));
                v11_4.startReplaceableGroup(2058660585);
                androidx.compose.runtime.Composer v25_3 = v11_4;
                int v43 = 2;
                androidx.compose.ui.unit.Density v45 = -1323940314;
                v82_1 = v3_19;
                v3_9 = v15_2;
                v0_13 = 6;
                androidx.compose.material3.TextKt.Text--4IGK_g(p80.k(), 0, v33.getWhite-0d7_KjU(), v31.Tg(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_3, 200064, 0, 131026);
                v11_4 = v25_3;
                v11_4.endReplaceableGroup();
                v11_4.endNode();
                v11_4.endReplaceableGroup();
                v11_4.endReplaceableGroup();
                v11_4.endReplaceableGroup();
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_9, v31.Ug()), v11_4, v0_13);
            androidx.compose.ui.Modifier v5_27 = v3_9;
            String v3_15 = androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v5_27, 1065353216, 0, 2, 0);
            String v4_48 = v5_27;
            v11_4.startReplaceableGroup(-483455358);
            long v6_20 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v34.getTop(), v29.getStart(), v11_4, 0);
            v11_4.startReplaceableGroup(-1323940314);
            long v8_25 = ((androidx.compose.ui.unit.Density) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_21 = ((androidx.compose.ui.unit.LayoutDirection) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_17 = ((androidx.compose.ui.platform.ViewConfiguration) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_17 = v30.getConstructor();
            String v3_16 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_15);
            if (v11_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_4.startReusableNode();
            if (!v11_4.getInserting()) {
                v11_4.useNode();
            } else {
                v11_4.createNode(v12_17);
            }
            v11_4.disableReusing();
            int v12_18 = androidx.compose.runtime.Updater.constructor-impl(v11_4);
            androidx.compose.runtime.Updater.set-impl(v12_18, v6_20, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_18, v8_25, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_18, v9_21, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_18, v10_17, v30.getSetViewConfiguration());
            v11_4.enableReusing();
            v3_16.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_4)), v11_4, Integer.valueOf(0));
            v11_4.startReplaceableGroup(2058660585);
            androidx.compose.ui.text.font.FontWeight$Companion v35_1 = androidx.compose.ui.text.font.FontWeight.Companion;
            androidx.compose.runtime.Composer v25_4 = v11_4;
            androidx.compose.ui.text.TextStyle v48_1 = com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupNameBrush;
            String v42_2 = v4_48;
            androidx.compose.material3.TextKt.Text--4IGK_g(p80.o(), 0, 0, v31.lh(), 0, v35_1.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(v48_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0), v25_4, 199680, 1572864, 65494);
            int v11_6 = v25_4;
            String v4_52 = v29.getCenterVertically();
            v11_6.startReplaceableGroup(693286680);
            String v4_53 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v34.getStart(), v4_52, v11_6, 48);
            v11_6.startReplaceableGroup(-1323940314);
            long v6_31 = ((androidx.compose.ui.unit.Density) v11_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v8_31 = ((androidx.compose.ui.unit.LayoutDirection) v11_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_24 = ((androidx.compose.ui.platform.ViewConfiguration) v11_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_19 = v30.getConstructor();
            int v12_20 = androidx.compose.ui.layout.LayoutKt.materializerOf(v42_2);
            if (v11_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_6.startReusableNode();
            if (!v11_6.getInserting()) {
                v11_6.useNode();
            } else {
                v11_6.createNode(v10_19);
            }
            v11_6.disableReusing();
            int v10_20 = androidx.compose.runtime.Updater.constructor-impl(v11_6);
            androidx.compose.runtime.Updater.set-impl(v10_20, v4_53, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_20, v6_31, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_20, v8_31, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_20, v9_24, v30.getSetViewConfiguration());
            v11_6.enableReusing();
            v12_20.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_6)), v11_6, Integer.valueOf(0));
            v11_6.startReplaceableGroup(2058660585);
            String v4_60 = p80.r();
            long v6_34 = new StringBuilder();
            v6_34.append("微信号：");
            v6_34.append(v4_60);
            androidx.compose.runtime.Composer v25_6 = v11_6;
            androidx.compose.material3.TextKt.Text--4IGK_g(v6_34.toString(), 0, v32.o3(), v31.Rg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_6, 3456, 0, 131058);
            int v11_8 = v25_6;
            String v14_2 = v42_2;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14_2, v31.nf()), v11_8, 6);
            String v4_65 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v14_2, v31.eh()), 0, 0, 0, v82_1, 7, 0);
            androidx.compose.ui.Modifier v5_33 = v29.getCenter();
            v11_8.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v5_34 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_33, 0, v11_8, 6);
            v11_8.startReplaceableGroup(-1323940314);
            long v6_39 = ((androidx.compose.ui.unit.Density) v11_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_21 = ((androidx.compose.ui.unit.LayoutDirection) v11_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v8_36 = ((androidx.compose.ui.platform.ViewConfiguration) v11_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_28 = v30.getConstructor();
            String v4_66 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_65);
            if (v11_8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_8.startReusableNode();
            if (!v11_8.getInserting()) {
                v11_8.useNode();
            } else {
                v11_8.createNode(v9_28);
            }
            v11_8.disableReusing();
            int v9_29 = androidx.compose.runtime.Updater.constructor-impl(v11_8);
            androidx.compose.runtime.Updater.set-impl(v9_29, v5_34, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_29, v6_39, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_29, v7_21, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_29, v8_36, v30.getSetViewConfiguration());
            v11_8.enableReusing();
            v4_66.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_8)), v11_8, Integer.valueOf(0));
            v11_8.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231956, v11_8, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v14_2, v31.fh()), 0, 0, 0, 0, v11_8, 440, 120);
            v11_8.endReplaceableGroup();
            v11_8.endNode();
            v11_8.endReplaceableGroup();
            v11_8.endReplaceableGroup();
            v11_8.endReplaceableGroup();
            v11_8.endNode();
            v11_8.endReplaceableGroup();
            v11_8.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_2, v31.nf()), v11_8, 6);
            androidx.compose.runtime.Composer v25_7 = v11_8;
            String v3_20 = v14_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(p80.q(), 0, v32.y3(), v31.th(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_7, 3456, 0, 131058);
            int v11_10 = v25_7;
            v11_10.endReplaceableGroup();
            v11_10.endNode();
            v11_10.endReplaceableGroup();
            v11_10.endReplaceableGroup();
            v11_10.endReplaceableGroup();
            v11_10.endNode();
            v11_10.endReplaceableGroup();
            v11_10.endReplaceableGroup();
            String v39 = p80.n();
            v11_10.startReplaceableGroup(-1197709227);
            if (v39 != null) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_20, v31.wf()), v11_10, 6);
                String v4_75 = v3_20;
                String v14_6 = v4_75;
                String v3_25 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.heightIn-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v4_75, v31.hh(), 0, v31.hh(), v31.uf(), 2, 0), 0, 1, 0), v31.kh(), 0, 2, 0), com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupGreetingShape), v33.getWhite-0d7_KjU(), 0, 2, 0), v31.Xe(), v31.Se());
                v11_10.startReplaceableGroup(-483455358);
                String v4_82 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v34.getTop(), v29.getStart(), v11_10, 0);
                v11_10.startReplaceableGroup(-1323940314);
                long v6_51 = ((androidx.compose.ui.unit.Density) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v7_27 = ((androidx.compose.ui.unit.LayoutDirection) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                long v8_45 = ((androidx.compose.ui.platform.ViewConfiguration) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v9_32 = v30.getConstructor();
                String v3_26 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_25);
                if (v11_10.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v11_10.startReusableNode();
                if (!v11_10.getInserting()) {
                    v11_10.useNode();
                } else {
                    v11_10.createNode(v9_32);
                }
                v11_10.disableReusing();
                int v9_33 = androidx.compose.runtime.Updater.constructor-impl(v11_10);
                androidx.compose.runtime.Updater.set-impl(v9_33, v4_82, v30.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v9_33, v6_51, v30.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v9_33, v7_27, v30.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v9_33, v8_45, v30.getSetViewConfiguration());
                v11_10.enableReusing();
                v3_26.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_10)), v11_10, Integer.valueOf(0));
                v11_10.startReplaceableGroup(2058660585);
                String v3_27 = v29.getCenterVertically();
                v11_10.startReplaceableGroup(693286680);
                String v3_0 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v34.getStart(), v3_27, v11_10, 48);
                v11_10.startReplaceableGroup(-1323940314);
                kotlin.Unit v0_3 = ((androidx.compose.ui.unit.Density) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                String v4_3 = ((androidx.compose.ui.unit.LayoutDirection) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                long v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v7_0 = v30.getConstructor();
                long v8_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v14_6);
                if (v11_10.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v11_10.startReusableNode();
                if (!v11_10.getInserting()) {
                    v11_10.useNode();
                } else {
                    v11_10.createNode(v7_0);
                }
                v11_10.disableReusing();
                int v7_1 = androidx.compose.runtime.Updater.constructor-impl(v11_10);
                androidx.compose.runtime.Updater.set-impl(v7_1, v3_0, v30.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v7_1, v0_3, v30.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v7_1, v4_3, v30.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v7_1, v6_2, v30.getSetViewConfiguration());
                v11_10.enableReusing();
                v8_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_10)), v11_10, Integer.valueOf(0));
                v11_10.startReplaceableGroup(2058660585);
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231957, v11_10, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v14_6, v31.jh()), 0, 0, 0, 0, v11_10, 440, 120);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14_6, v31.tf()), v11_10, 6);
                long v8_2 = v31.Rg();
                String v3_5 = v35_1.getMedium();
                int v24_0 = new androidx.compose.ui.text.TextStyle;
                v24_0(v48_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0);
                v25_0 = v11_10;
                String v3_6 = v14_6;
                androidx.compose.material3.TextKt.Text--4IGK_g("加好友打招呼语", 0, 0, v8_2, 0, v3_5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24_0, v25_0, 199686, 1572864, 65494);
                int v11_1 = v25_0;
                v11_1.endReplaceableGroup();
                v11_1.endNode();
                v11_1.endReplaceableGroup();
                v11_1.endReplaceableGroup();
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_6, v31.Re()), v11_1, 6);
                androidx.compose.material3.TextKt.Text--4IGK_g(v39, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v3_6, androidx.compose.ui.unit.Dp.constructor-impl((v31.jh() + v31.tf())), 0, 2, 0), v32.e4(), v31.Rg(), 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 2, 0, 0, 0, v25_0, 3504, 3120, 120816);
                v25_0.endReplaceableGroup();
                v25_0.endNode();
                v25_0.endReplaceableGroup();
                v25_0.endReplaceableGroup();
            } else {
                v25_0 = v11_10;
            }
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            v25_0.endNode();
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            v25_0.endNode();
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        kotlin.Unit v0_12 = v25_0.endRestartGroup();
        if (v0_12 != null) {
            v0_12.updateScope(new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusCard$2(p80, p81, p83));
            return;
        } else {
            return;
        }
    }

    private static final void CusList(androidx.paging.compose.LazyPagingItems p16, kotlin.jvm.functions.Function1 p17, androidx.compose.runtime.Composer p18, int p19)
    {
        com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusList$2 v4_0;
        androidx.compose.runtime.Composer v13 = p18.startRestartGroup(-943417903);
        if ((p19 & 14) != 0) {
            v4_0 = p19;
        } else {
            com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusList$2 v4_2;
            if (!v13.changed(p16)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_0 = (v4_2 | p19);
        }
        if ((p19 & 112) == 0) {
            androidx.compose.foundation.layout.PaddingValues v6_2;
            if (!v13.changedInstance(p17)) {
                v6_2 = 16;
            } else {
                v6_2 = 32;
            }
            v4_0 |= v6_2;
        }
        if (((v4_0 & 91) == 18) && (v13.getSkipping())) {
            v13.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-943417903, v4_0, -1, "com.yunke.helper.ui.newMain.screen.CusList (CusListScreen.kt:381)");
            }
            androidx.compose.foundation.layout.PaddingValues v6_8 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v6_8.Zg(), 0, 2, 0), 0, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, v6_8.gh(), 0, v6_8.Bf(), 5, 0), 0, androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v6_8.Wg()), 0, 0, 0, new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusList$1(p16, p17, v4_0), v13, 24966, 234);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_5 = v13.endRestartGroup();
        if (v3_5 != null) {
            v3_5.updateScope(new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusList$2(p16, p17, p19));
            return;
        } else {
            return;
        }
    }

    public static final void CusListContent(com.yunke.helper.ui.newMain.model.CusListType p48, com.yunke.helper.ui.newMain.viewModel.CusUiListState p49, androidx.paging.compose.LazyPagingItems p50, boolean p51, kotlin.jvm.functions.Function0 p52, kotlin.jvm.functions.Function0 p53, kotlin.jvm.functions.Function0 p54, kotlin.jvm.functions.Function1 p55, kotlin.jvm.functions.Function1 p56, kotlin.jvm.functions.Function0 p57, kotlin.jvm.functions.Function1 p58, androidx.compose.runtime.Composer p59, int p60, int p61)
    {
        kotlin.jvm.functions.Function0 v7_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p48, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p49, "uiState");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "pagingItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p52, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "onSwitchClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p54, "onDismissPopup");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p55, "onSelectAccount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p56, "onSelectType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "onRefresh");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "onCopy");
        kotlin.jvm.functions.Function0 v6_1 = p59.startRestartGroup(1565322739);
        if ((p60 & 14) != 0) {
            v7_0 = p60;
        } else {
            kotlin.jvm.functions.Function0 v7_9;
            if (!v6_1.changed(p48)) {
                v7_9 = 2;
            } else {
                v7_9 = 4;
            }
            v7_0 = (v7_9 | p60);
        }
        if ((p60 & 112) == 0) {
            String v16_7;
            if (!v6_1.changed(p49)) {
                v16_7 = 16;
            } else {
                v16_7 = 32;
            }
            v7_0 |= v16_7;
        }
        if ((p60 & 896) == 0) {
            kotlin.jvm.functions.Function1 v5_54;
            if (!v6_1.changed(p50)) {
                v5_54 = 128;
            } else {
                v5_54 = 256;
            }
            v7_0 |= v5_54;
        }
        if ((p60 & 7168) == 0) {
            kotlin.jvm.functions.Function1 v5_63;
            if (!v6_1.changed(p51)) {
                v5_63 = 1024;
            } else {
                v5_63 = 2048;
            }
            v7_0 |= v5_63;
        }
        if ((57344 & p60) == 0) {
            kotlin.jvm.functions.Function1 v5_73;
            if (!v6_1.changedInstance(p52)) {
                v5_73 = 8192;
            } else {
                v5_73 = 16384;
            }
            v7_0 |= v5_73;
        }
        if ((458752 & p60) == 0) {
            kotlin.jvm.functions.Function1 v5_77;
            if (!v6_1.changedInstance(p53)) {
                v5_77 = 65536;
            } else {
                v5_77 = 131072;
            }
            v7_0 |= v5_77;
        }
        if ((3670016 & p60) == 0) {
            kotlin.jvm.functions.Function1 v5_83;
            if (!v6_1.changedInstance(p54)) {
                v5_83 = 524288;
            } else {
                v5_83 = 1048576;
            }
            v7_0 |= v5_83;
        }
        if ((29360128 & p60) == 0) {
            kotlin.jvm.functions.Function1 v5_1;
            if (!v6_1.changedInstance(p55)) {
                v5_1 = 4194304;
            } else {
                v5_1 = 8388608;
            }
            v7_0 |= v5_1;
        }
        if ((234881024 & p60) == 0) {
            kotlin.jvm.functions.Function1 v5_5;
            if (!v6_1.changedInstance(p56)) {
                v5_5 = 33554432;
            } else {
                v5_5 = 67108864;
            }
            v7_0 |= v5_5;
        }
        if ((1879048192 & p60) == 0) {
            kotlin.jvm.functions.Function1 v5_10;
            if (!v6_1.changedInstance(p57)) {
                v5_10 = 268435456;
            } else {
                v5_10 = 536870912;
            }
            v7_0 |= v5_10;
        }
        kotlin.jvm.functions.Function0 v7_2;
        kotlin.jvm.functions.Function1 v5_11 = v7_0;
        if ((p61 & 14) != 0) {
            v7_2 = p61;
        } else {
            kotlin.jvm.functions.Function0 v7_4;
            if (!v6_1.changedInstance(p58)) {
                v7_4 = 2;
            } else {
                v7_4 = 4;
            }
            v7_2 = (p61 | v7_4);
        }
        if (((v5_11 & 1533916891) == 306783378) && (((v7_2 & 11) == 2) && (v6_1.getSkipping()))) {
            v6_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1565322739, v5_11, v7_2, "com.yunke.helper.ui.newMain.screen.CusListContent (CusListScreen.kt:145)");
            }
            int v26_0;
            kotlin.jvm.functions.Function0 v0_6 = p50.getLoadState().getRefresh();
            int v59_1 = v5_11;
            if (p50.getItemCount() != 0) {
                v26_0 = 0;
            } else {
                v26_0 = 1;
            }
            int v27_0 = androidx.paging.compose.LazyPagingItems.$stable;
            int v28_0 = ((v59_1 >> 6) & 14);
            int v41 = v59_1;
            long v29_0 = v7_2;
            kotlin.jvm.functions.Function1 v5_16 = com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingPullRefreshState(p50, p57, 0, v6_1, ((v27_0 | v28_0) | ((v59_1 >> 24) & 112)), 4);
            long v4_0 = v5_16.a();
            kotlin.jvm.functions.Function1 v5_18 = v5_16.b();
            kotlin.jvm.functions.Function0 v7_6 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppColors v43 = com.yunke.helper.compose.theme.AppColors.a;
            String v16_1 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_6, 0, 1, 0), v43.b3(), 0, 2, 0);
            v6_1.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v44 = androidx.compose.ui.Alignment.Companion;
            int v1_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v44.getTopStart(), 0, v6_1, 0);
            v6_1.startReplaceableGroup(-1323940314);
            int v8_12 = ((androidx.compose.ui.unit.Density) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v2_5 = ((androidx.compose.ui.unit.LayoutDirection) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            boolean v45 = v5_18;
            kotlin.jvm.functions.Function1 v5_23 = ((androidx.compose.ui.platform.ViewConfiguration) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v34_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v11_0 = v34_0.getConstructor();
            kotlin.jvm.functions.Function2 v12_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_1);
            if (v6_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_1.startReusableNode();
            if (!v6_1.getInserting()) {
                v6_1.useNode();
            } else {
                v6_1.createNode(v11_0);
            }
            v6_1.disableReusing();
            long v11_1 = androidx.compose.runtime.Updater.constructor-impl(v6_1);
            androidx.compose.runtime.Updater.set-impl(v11_1, v1_4, v34_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_12, v34_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v2_5, v34_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v5_23, v34_0.getSetViewConfiguration());
            v6_1.enableReusing();
            v12_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_1)), v6_1, Integer.valueOf(0));
            v6_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v6_1, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v7_6, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v6_1, 25016, 104);
            int v8_15 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_6, 0, 1, 0), v6_1, 6);
            v6_1.startReplaceableGroup(-483455358);
            kotlin.jvm.functions.Function2 v12_3 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            long v11_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v12_3.getTop(), v44.getStart(), v6_1, 0);
            v6_1.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function1 v5_35 = ((androidx.compose.ui.unit.Density) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v15_5 = ((androidx.compose.ui.unit.LayoutDirection) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v1_13 = ((androidx.compose.ui.platform.ViewConfiguration) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v19_2 = v8_15;
            int v8_16 = v34_0.getConstructor();
            long v20_2 = v12_3;
            kotlin.jvm.functions.Function2 v12_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v19_2);
            if (v6_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_1.startReusableNode();
            if (!v6_1.getInserting()) {
                v6_1.useNode();
            } else {
                v6_1.createNode(v8_16);
            }
            v6_1.disableReusing();
            int v8_17 = androidx.compose.runtime.Updater.constructor-impl(v6_1);
            androidx.compose.runtime.Updater.set-impl(v8_17, v11_5, v34_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_17, v5_35, v34_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_17, v15_5, v34_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_17, v1_13, v34_0.getSetViewConfiguration());
            v6_1.enableReusing();
            v12_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_1)), v6_1, Integer.valueOf(0));
            v6_1.startReplaceableGroup(2058660585);
            int v2_13 = (v41 >> 9);
            com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTopBar(p48.e(), p52, p53, v6_1, (v2_13 & 1008));
            v6_1.startReplaceableGroup(-1163599936);
            if (p48.d()) {
                com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTabRow(p49.h(), p56, v6_1, ((v41 >> 21) & 112));
            }
            v6_1.endReplaceableGroup();
            int v1_22 = com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.pullRefresh(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_6, 0, 1, 0), v4_0);
            v6_1.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function1 v5_43 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v44.getTopStart(), 0, v6_1, 0);
            v6_1.startReplaceableGroup(-1323940314);
            int v8_23 = ((androidx.compose.ui.unit.Density) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v11_9 = ((androidx.compose.ui.unit.LayoutDirection) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function2 v12_7 = ((androidx.compose.ui.platform.ViewConfiguration) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v15_6 = v34_0.getConstructor();
            int v1_23 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_22);
            if (v6_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_1.startReusableNode();
            if (!v6_1.getInserting()) {
                v6_1.useNode();
            } else {
                v6_1.createNode(v15_6);
            }
            kotlin.jvm.functions.Function0 v0_9;
            v6_1.disableReusing();
            androidx.compose.runtime.Composer v15_7 = androidx.compose.runtime.Updater.constructor-impl(v6_1);
            boolean v47 = v4_0;
            androidx.compose.runtime.Updater.set-impl(v15_7, v5_43, v34_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_7, v8_23, v34_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_7, v11_9, v34_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_7, v12_7, v34_0.getSetViewConfiguration());
            v6_1.enableReusing();
            v1_23.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_1)), v6_1, Integer.valueOf(0));
            v6_1.startReplaceableGroup(2058660585);
            if ((v26_0 == 0) || (p49.g())) {
                if ((v26_0 == 0) || ((!(v0_6 instanceof androidx.paging.LoadState$Loading)) || (p49.i().length() <= 0))) {
                    if ((v26_0 == 0) || (!(v0_6 instanceof androidx.paging.LoadState$Error))) {
                        v0_9 = v7_6;
                        v6_1.startReplaceableGroup(-768329729);
                        com.yunke.helper.ui.newMain.screen.CusListScreenKt.CusList(p50, p58, v6_1, ((v27_0 | v28_0) | ((v29_0 << 3) & 112)));
                        v6_1.endReplaceableGroup();
                    } else {
                        v6_1.startReplaceableGroup(-768330920);
                        kotlin.jvm.functions.Function0 v0_11 = v44.getCenterHorizontally();
                        int v1_32 = v20_2.getCenter();
                        long v4_11 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_6, 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v6_1, 0, 1), 0, 0, 0, 14, 0), 0, 0, 0, new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListContent$1$1$1$3(p50), 7, 0);
                        v6_1.startReplaceableGroup(-483455358);
                        kotlin.jvm.functions.Function0 v0_12 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v1_32, v0_11, v6_1, 54);
                        v6_1.startReplaceableGroup(-1323940314);
                        int v1_35 = ((androidx.compose.ui.unit.Density) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                        kotlin.jvm.functions.Function1 v5_51 = ((androidx.compose.ui.unit.LayoutDirection) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                        int v8_29 = ((androidx.compose.ui.platform.ViewConfiguration) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                        long v11_11 = v34_0.getConstructor();
                        long v4_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_11);
                        if (v6_1.getApplier() == null) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        v6_1.startReusableNode();
                        if (!v6_1.getInserting()) {
                            v6_1.useNode();
                        } else {
                            v6_1.createNode(v11_11);
                        }
                        v6_1.disableReusing();
                        long v11_12 = androidx.compose.runtime.Updater.constructor-impl(v6_1);
                        androidx.compose.runtime.Updater.set-impl(v11_12, v0_12, v34_0.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.set-impl(v11_12, v1_35, v34_0.getSetDensity());
                        androidx.compose.runtime.Updater.set-impl(v11_12, v5_51, v34_0.getSetLayoutDirection());
                        androidx.compose.runtime.Updater.set-impl(v11_12, v8_29, v34_0.getSetViewConfiguration());
                        v6_1.enableReusing();
                        v4_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_1)), v6_1, Integer.valueOf(0));
                        v6_1.startReplaceableGroup(2058660585);
                        kotlin.jvm.functions.Function0 v0_18 = com.yunke.helper.compose.theme.AppDimensions.a;
                        kotlin.jvm.functions.Function0 v37 = v6_1;
                        androidx.compose.material3.TextKt.Text--4IGK_g("网络异常,稍后重试", 0, v43.J3(), v0_18.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v37, 3462, 0, 131058);
                        String v16_9 = v7_6;
                        v0_9 = v16_9;
                        androidx.compose.material3.TextKt.Text--4IGK_g("点击重试", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v16_9, 0, v0_18.Se(), 0, 0, 13, 0), v43.I0(), v0_18.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v37, 3510, 0, 131056);
                        v6_1.endReplaceableGroup();
                        v6_1.endNode();
                        v6_1.endReplaceableGroup();
                        v6_1.endReplaceableGroup();
                        v6_1.endReplaceableGroup();
                    }
                } else {
                    v6_1.startReplaceableGroup(-768331426);
                    kotlin.jvm.functions.Function0 v0_20 = v44.getCenter();
                    int v1_38 = androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_6, 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v6_1, 0, 1), 0, 0, 0, 14, 0);
                    v6_1.startReplaceableGroup(733328855);
                    kotlin.jvm.functions.Function0 v0_21 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_20, 0, v6_1, 6);
                    v6_1.startReplaceableGroup(-1323940314);
                    long v4_17 = ((androidx.compose.ui.unit.Density) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                    kotlin.jvm.functions.Function1 v5_62 = ((androidx.compose.ui.unit.LayoutDirection) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                    int v8_34 = ((androidx.compose.ui.platform.ViewConfiguration) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                    long v11_16 = v34_0.getConstructor();
                    int v1_39 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_38);
                    if (v6_1.getApplier() == null) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    v6_1.startReusableNode();
                    if (!v6_1.getInserting()) {
                        v6_1.useNode();
                    } else {
                        v6_1.createNode(v11_16);
                    }
                    v6_1.disableReusing();
                    long v11_17 = androidx.compose.runtime.Updater.constructor-impl(v6_1);
                    androidx.compose.runtime.Updater.set-impl(v11_17, v0_21, v34_0.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.set-impl(v11_17, v4_17, v34_0.getSetDensity());
                    androidx.compose.runtime.Updater.set-impl(v11_17, v5_62, v34_0.getSetLayoutDirection());
                    androidx.compose.runtime.Updater.set-impl(v11_17, v8_34, v34_0.getSetViewConfiguration());
                    v6_1.enableReusing();
                    v1_39.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_1)), v6_1, Integer.valueOf(0));
                    v6_1.startReplaceableGroup(2058660585);
                    androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(0, v43.I0(), 0, 0, 0, v6_1, 48, 29);
                    v6_1.endReplaceableGroup();
                    v6_1.endNode();
                    v6_1.endReplaceableGroup();
                    v6_1.endReplaceableGroup();
                    v6_1.endReplaceableGroup();
                    v0_9 = v7_6;
                }
            } else {
                v6_1.startReplaceableGroup(-768332285);
                kotlin.jvm.functions.Function0 v0_28 = v44.getCenter();
                int v1_42 = androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_6, 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v6_1, 0, 1), 0, 0, 0, 14, 0);
                v6_1.startReplaceableGroup(733328855);
                kotlin.jvm.functions.Function0 v0_29 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_28, 0, v6_1, 6);
                v6_1.startReplaceableGroup(-1323940314);
                long v4_22 = ((androidx.compose.ui.unit.Density) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                kotlin.jvm.functions.Function1 v5_72 = ((androidx.compose.ui.unit.LayoutDirection) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v8_37 = ((androidx.compose.ui.platform.ViewConfiguration) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                long v11_19 = v34_0.getConstructor();
                int v1_43 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_42);
                if (v6_1.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v6_1.startReusableNode();
                if (!v6_1.getInserting()) {
                    v6_1.useNode();
                } else {
                    v6_1.createNode(v11_19);
                }
                v6_1.disableReusing();
                long v11_20 = androidx.compose.runtime.Updater.constructor-impl(v6_1);
                androidx.compose.runtime.Updater.set-impl(v11_20, v0_29, v34_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v11_20, v4_22, v34_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v11_20, v5_72, v34_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v11_20, v8_37, v34_0.getSetViewConfiguration());
                v6_1.enableReusing();
                v1_43.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_1)), v6_1, Integer.valueOf(0));
                v6_1.startReplaceableGroup(2058660585);
                androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(0, v43.I0(), 0, 0, 0, v6_1, 48, 29);
                v6_1.endReplaceableGroup();
                v6_1.endNode();
                v6_1.endReplaceableGroup();
                v6_1.endReplaceableGroup();
                v6_1.endReplaceableGroup();
            }
            com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.PullRefreshIndicator-jB83MbM(v45, v47, androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v0_9, v44.getTopCenter()), 0, 0, 0, v6_1, 0, 56);
            v6_1.endReplaceableGroup();
            v6_1.endNode();
            v6_1.endReplaceableGroup();
            v6_1.endReplaceableGroup();
            v6_1.endReplaceableGroup();
            v6_1.endNode();
            v6_1.endReplaceableGroup();
            v6_1.endReplaceableGroup();
            v6_1.startReplaceableGroup(-506275677);
            if ((p51) && (!p49.j().isEmpty())) {
                kotlin.jvm.functions.Function0 v7_10 = v6_1;
                com.yunke.helper.ui.newMain.screen.CusListScreenKt.WxAccountPopup(p49.j(), p49.i(), p55, p54, v7_10, ((((v41 >> 15) & 896) | 8) | (v2_13 & 7168)));
                v6_1 = v7_10;
            }
            v6_1.endReplaceableGroup();
            v6_1.endReplaceableGroup();
            v6_1.endNode();
            v6_1.endReplaceableGroup();
            v6_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.Composer v15_8 = v6_1.endRestartGroup();
        if (v15_8 != null) {
            v15_8.updateScope(new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListContent$2(p48, p49, p50, p51, p52, p53, p54, p55, p56, p57, p58, p60, p61));
            return;
        } else {
            return;
        }
    }

    public static final void CusListScreen(com.yunke.helper.ui.newMain.viewModel.CusListViewModel p18, kotlin.jvm.functions.Function0 p19, kotlin.jvm.functions.Function1 p20, androidx.compose.runtime.Composer p21, int p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "onCopyWxAlias");
        androidx.compose.runtime.Composer v12_0 = p21.startRestartGroup(307044196);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(307044196, p22, -1, "com.yunke.helper.ui.newMain.screen.CusListScreen (CusListScreen.kt:106)");
        }
        androidx.compose.runtime.Composer v10_2 = v12_0;
        com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListScreen$1 v2_4 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p18.h(), 0, 0, 0, v10_2, 8, 7);
        int v3_5 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(p18.d(), 0, v10_2, 8, 1);
        v10_2.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v6_4 = v10_2.rememberedValue();
        kotlin.jvm.functions.Function1 v8_6 = androidx.compose.runtime.Composer.Companion;
        if (v6_4 == v8_6.getEmpty()) {
            v6_4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
            v10_2.updateRememberedValue(v6_4);
        }
        v10_2.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v6_6 = ((androidx.compose.runtime.MutableState) v6_4);
        v10_2.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v7_2 = v10_2.rememberedValue();
        if (v7_2 == v8_6.getEmpty()) {
            v7_2 = new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListScreen$onSwitchClick$1$1(v6_6);
            v10_2.updateRememberedValue(v7_2);
        }
        v10_2.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v7_4 = ((kotlin.jvm.functions.Function0) v7_2);
        v10_2.startReplaceableGroup(-492369756);
        boolean v4_4 = v10_2.rememberedValue();
        if (v4_4 == v8_6.getEmpty()) {
            v4_4 = new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListScreen$onDismissPopup$1$1(v6_6);
            v10_2.updateRememberedValue(v4_4);
        }
        v10_2.endReplaceableGroup();
        boolean v4_6 = ((kotlin.jvm.functions.Function0) v4_4);
        v10_2.startReplaceableGroup(1157296644);
        kotlin.jvm.functions.Function1 v11_5 = v10_2.changed(p18);
        androidx.compose.runtime.Composer v12_3 = v10_2.rememberedValue();
        if ((v11_5 != null) || (v12_3 == v8_6.getEmpty())) {
            v12_3 = new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListScreen$onSelectAccount$1$1(p18, v6_6);
            v10_2.updateRememberedValue(v12_3);
        }
        v10_2.endReplaceableGroup();
        androidx.compose.runtime.Composer v12_5 = ((kotlin.jvm.functions.Function1) v12_3);
        v10_2.startReplaceableGroup(1157296644);
        kotlin.jvm.functions.Function1 v11_7 = v10_2.changed(p18);
        int v13_5 = v10_2.rememberedValue();
        if ((v11_7 != null) || (v13_5 == v8_6.getEmpty())) {
            v13_5 = new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListScreen$onSelectType$1$1(p18);
            v10_2.updateRememberedValue(v13_5);
        }
        v10_2.endReplaceableGroup();
        int v13_0 = ((kotlin.reflect.KFunction) v13_5);
        v10_2.startReplaceableGroup(1157296644);
        kotlin.jvm.functions.Function1 v11_0 = v10_2.changed(p18);
        int v14_0 = v10_2.rememberedValue();
        if ((v11_0 != null) || (v14_0 == v8_6.getEmpty())) {
            v14_0 = new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListScreen$onRefresh$1$1(p18);
            v10_2.updateRememberedValue(v14_0);
        }
        v10_2.endReplaceableGroup();
        int v14_2 = ((kotlin.reflect.KFunction) v14_0);
        v10_2.startReplaceableGroup(1157296644);
        kotlin.jvm.functions.Function1 v9_0 = v10_2.changed(p20);
        kotlin.jvm.functions.Function1 v11_2 = v10_2.rememberedValue();
        if ((v9_0 != null) || (v11_2 == v8_6.getEmpty())) {
            v10_2.updateRememberedValue(p20);
            v11_2 = p20;
        }
        v10_2.endReplaceableGroup();
        androidx.compose.runtime.Composer v12_1 = v10_2;
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.CusListContent(p18.g(), com.yunke.helper.ui.newMain.screen.CusListScreenKt.CusListScreen$lambda$0(v2_4), v3_5, com.yunke.helper.ui.newMain.screen.CusListScreenKt.CusListScreen$lambda$2(v6_6), p19, v7_4, v4_6, v12_5, ((kotlin.jvm.functions.Function1) v13_0), ((kotlin.jvm.functions.Function0) v14_2), ((kotlin.jvm.functions.Function1) v11_2), v12_1, (((p22 << 9) & 57344) | ((androidx.paging.compose.LazyPagingItems.$stable << 6) | 1769472)), 0);
        androidx.compose.runtime.Composer v10_1 = v12_1;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v1_2 = v10_1.endRestartGroup();
        if (v1_2 != null) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListScreen$1(p18, p19, p20, p22));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.newMain.viewModel.CusUiListState CusListScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.viewModel.CusUiListState) p0.getValue());
    }

    private static final boolean CusListScreen$lambda$2(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void CusListScreen$lambda$3(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final void CusListScreenPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.ScopeUpdateScope v10_2 = p10.startRestartGroup(-28499240);
        if ((p11 == 0) && (v10_2.getSkipping())) {
            v10_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-28499240, p11, -1, "com.yunke.helper.ui.newMain.screen.CusListScreenPreview (CusListScreen.kt:710)");
            }
            v10_2.startReplaceableGroup(-483455358);
            boolean v0_8 = androidx.compose.ui.Modifier.Companion;
            int v1_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v10_2, 0);
            v10_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v2_11 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_3 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v6 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_0 = v6.getConstructor();
            kotlin.jvm.functions.Function3 v8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_8);
            if (v10_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_2.startReusableNode();
            if (!v10_2.getInserting()) {
                v10_2.useNode();
            } else {
                v10_2.createNode(v7_0);
            }
            v10_2.disableReusing();
            androidx.compose.runtime.Composer v7_1 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
            androidx.compose.runtime.Updater.set-impl(v7_1, v1_4, v6.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v2_11, v6.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v4_3, v6.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v5_2, v6.getSetViewConfiguration());
            v10_2.enableReusing();
            v8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
            v10_2.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTopBar(com.yunke.helper.ui.newMain.model.CusListType.e.e(), com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListScreenPreview$1$1.a, com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListScreenPreview$1$2.a, v10_2, 438);
            com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTabRow(com.yunke.helper.ui.newMain.model.NoReplyType.c, com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListScreenPreview$1$3.a, v10_2, 54);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_8, com.yunke.helper.compose.theme.AppDimensions.a.Wg()), v10_2, 6);
            v10_2.startReplaceableGroup(1408191529);
            boolean v0_3 = com.yunke.helper.ui.newMain.screen.CusListScreenKt.previewCards.iterator();
            while (v0_3.hasNext()) {
                com.yunke.helper.ui.newMain.screen.CusListScreenKt.CusCard(((com.yunke.helper.ui.newMain.model.CusUiModel) v0_3.next()), com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListScreenPreview$1$4$1.a, v10_2, 48);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.Wg()), v10_2, 6);
            }
            v10_2.endReplaceableGroup();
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
            v10_1.updateScope(new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusListScreenPreview$2(p11));
            return;
        } else {
            return;
        }
    }

    private static final void WakeupTabRow(com.yunke.helper.ui.newMain.model.NoReplyType p65, kotlin.jvm.functions.Function1 p66, androidx.compose.runtime.Composer p67, int p68)
    {
        int v5_0;
        com.yunke.helper.ui.newMain.screen.CusListScreenKt$WakeupTabRow$2 v4_6 = p67.startRestartGroup(1063064469);
        if ((p68 & 14) != 0) {
            v5_0 = p68;
        } else {
            int v5_2;
            if (!v4_6.changed(p65)) {
                v5_2 = 2;
            } else {
                v5_2 = 4;
            }
            v5_0 = (v5_2 | p68);
        }
        if ((p68 & 112) == 0) {
            int v7_10;
            if (!v4_6.changedInstance(p66)) {
                v7_10 = 16;
            } else {
                v7_10 = 32;
            }
            v5_0 |= v7_10;
        }
        if (((v5_0 & 91) == 18) && (v4_6.getSkipping())) {
            v4_6.skipToGroupEnd();
            com.yunke.helper.ui.newMain.screen.CusListScreenKt$WakeupTabRow$2 v25_0 = v4_6;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1063064469, v5_0, -1, "com.yunke.helper.ui.newMain.screen.WakeupTabRow (CusListScreen.kt:307)");
            }
            boolean v3_8 = androidx.compose.ui.Modifier.Companion;
            int v5_14 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v9_6 = 0;
            int v10_6 = 1;
            int v14_21 = com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTabBarShape;
            int v7_19 = com.yunke.helper.compose.theme.AppColors.a;
            int v7_20 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v3_8, v5_14.yh(), 0, 2, 0), 0, 1, 0), v5_14.wh()), v5_14.jg(), v14_21, 0, v7_19.t3(), v7_19.t3(), 4, 0), v14_21), v7_19.g4(), 0, 2, 0);
            v4_6.startReplaceableGroup(733328855);
            int v12_18 = androidx.compose.ui.Alignment.Companion;
            long v13_12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v12_18.getTopStart(), 0, v4_6, 0);
            v4_6.startReplaceableGroup(-1323940314);
            androidx.compose.ui.text.font.FontWeight v11_11 = ((androidx.compose.ui.unit.Density) v4_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v6_19 = ((androidx.compose.ui.unit.LayoutDirection) v4_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_0 = ((androidx.compose.ui.platform.ViewConfiguration) v4_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v18_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_0 = v18_0.getConstructor();
            int v7_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_20);
            if (v4_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_6.startReusableNode();
            if (!v4_6.getInserting()) {
                v4_6.useNode();
            } else {
                v4_6.createNode(v14_0);
            }
            v4_6.disableReusing();
            int v14_1 = androidx.compose.runtime.Updater.constructor-impl(v4_6);
            androidx.compose.runtime.Updater.set-impl(v14_1, v13_12, v18_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_1, v11_11, v18_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_1, v6_19, v18_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_1, v15_0, v18_0.getSetViewConfiguration());
            v4_6.enableReusing();
            v7_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_6)), v4_6, Integer.valueOf(0));
            v4_6.startReplaceableGroup(2058660585);
            boolean v3_1 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_8, 0, 1, 0), 0, v5_14.Ah(), 1, 0);
            v4_6.startReplaceableGroup(693286680);
            int v5_7 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v12_18.getTop(), v4_6, 0);
            v4_6.startReplaceableGroup(-1323940314);
            int v7_6 = ((androidx.compose.ui.unit.Density) v4_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v8_7 = ((androidx.compose.ui.unit.LayoutDirection) v4_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.text.font.FontWeight v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v4_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_0 = v18_0.getConstructor();
            boolean v3_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_1);
            if (v4_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_6.startReusableNode();
            if (!v4_6.getInserting()) {
                v4_6.useNode();
            } else {
                v4_6.createNode(v12_0);
            }
            v4_6.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v4_6);
            androidx.compose.runtime.Updater.set-impl(v12_1, v5_7, v18_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v7_6, v18_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v8_7, v18_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v11_2, v18_0.getSetViewConfiguration());
            v4_6.enableReusing();
            v3_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_6)), v4_6, Integer.valueOf(0));
            v4_6.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v21_0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            v4_6.startReplaceableGroup(1537197875);
            boolean v3_4 = com.yunke.helper.ui.newMain.model.NoReplyType.values();
            int v5_13 = v3_4.length;
            int v7_11 = 0;
            while (v7_11 < v5_13) {
                androidx.compose.ui.text.font.FontWeight v11_3;
                long v8_8 = v3_4[v7_11];
                if (v8_8 != p65) {
                    v11_3 = 0;
                } else {
                    v11_3 = v10_6;
                }
                int v14_5;
                int v22_0 = androidx.compose.ui.Modifier.Companion;
                androidx.compose.foundation.layout.RowScopeInstance v32 = v21_0;
                int v12_4 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(androidx.compose.foundation.layout.RowScope.weight$default(v21_0, v22_0, 1065353216, 0, 2, 0), 0, v10_6, v9_6), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4615063718147915776)), 0, 2, v9_6);
                if (v11_3 == null) {
                    v14_5 = v22_0;
                } else {
                    int v14_7 = com.yunke.helper.compose.theme.AppColors.a;
                    v14_5 = androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(v22_0, com.yunke.helper.compose.theme.AppDimensions.a.D8(), com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTabPillShape, 0, v14_7.t3(), v14_7.t3(), 4, 0);
                }
                int v12_6 = androidx.compose.ui.draw.ClipKt.clip(v12_4.then(v14_5), com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTabPillShape);
                if (v11_3 != null) {
                    v22_0 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(v22_0, com.yunke.helper.compose.theme.AppColors.a.Y3(), 0, 2, 0);
                }
                int v12_7 = v12_6.then(v22_0);
                v4_6.startReplaceableGroup(511388516);
                int v14_13 = (v4_6.changed(p66) | v4_6.changed(v8_8));
                int v9_0 = v4_6.rememberedValue();
                if ((v14_13 != 0) || (v9_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v9_0 = new com.yunke.helper.ui.newMain.screen.CusListScreenKt$WakeupTabRow$1$1$1$1$1(p66, v8_8);
                    v4_6.updateRememberedValue(v9_0);
                }
                v4_6.endReplaceableGroup();
                int v9_3 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v12_7, ((kotlin.jvm.functions.Function0) v9_0), v4_6, 0);
                int v12_9 = androidx.compose.ui.Alignment.Companion.getCenter();
                v4_6.startReplaceableGroup(733328855);
                int v10_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v12_9, 0, v4_6, 6);
                v4_6.startReplaceableGroup(-1323940314);
                int v14_19 = ((androidx.compose.ui.unit.Density) v4_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v12_13 = ((androidx.compose.ui.unit.LayoutDirection) v4_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                long v13_6 = ((androidx.compose.ui.platform.ViewConfiguration) v4_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.foundation.layout.RowScopeInstance v21_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
                int v15_2 = v21_1.getConstructor();
                int v9_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_3);
                if (v4_6.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v4_6.startReusableNode();
                if (!v4_6.getInserting()) {
                    v4_6.useNode();
                } else {
                    v4_6.createNode(v15_2);
                }
                int v39_0;
                com.yunke.helper.ui.newMain.screen.CusListScreenKt$WakeupTabRow$2 v25_4;
                int v38_0;
                int v29;
                int v35_0;
                v4_6.disableReusing();
                int v15_3 = androidx.compose.runtime.Updater.constructor-impl(v4_6);
                androidx.compose.runtime.Updater.set-impl(v15_3, v10_2, v21_1.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v15_3, v14_19, v21_1.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v15_3, v12_13, v21_1.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v15_3, v13_6, v21_1.getSetViewConfiguration());
                v4_6.enableReusing();
                v9_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_6)), v4_6, Integer.valueOf(0));
                v4_6.startReplaceableGroup(2058660585);
                if (v11_3 == null) {
                    v35_0 = v5_13;
                    v39_0 = v7_11;
                    v29 = 1;
                    int v33 = -1323940314;
                    int v36 = 2;
                    v38_0 = 0;
                    v4_6.startReplaceableGroup(-1354686649);
                    v25_4 = v4_6;
                    androidx.compose.material3.TextKt.Text--4IGK_g(v8_8.c(), 0, com.yunke.helper.compose.theme.AppColors.a.V3(), com.yunke.helper.compose.theme.AppDimensions.a.Ch(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_4, 200064, 0, 131026);
                    v25_4.endReplaceableGroup();
                } else {
                    v4_6.startReplaceableGroup(-1354686988);
                    v25_4 = v4_6;
                    v29 = 1;
                    v38_0 = 0;
                    v39_0 = v7_11;
                    v35_0 = v5_13;
                    int v30 = 733328855;
                    androidx.compose.material3.TextKt.Text--4IGK_g(v8_8.c(), 0, 0, com.yunke.helper.compose.theme.AppDimensions.a.Ch(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTabTextBrush, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0), v25_4, 199680, 1572864, 65494);
                    v25_4.endReplaceableGroup();
                }
                v25_4.endReplaceableGroup();
                v25_4.endNode();
                v25_4.endReplaceableGroup();
                v25_4.endReplaceableGroup();
                v7_11 = (v39_0 + 1);
                v4_6 = v25_4;
                v10_6 = v29;
                v21_0 = v32;
                v5_13 = v35_0;
                v9_6 = v38_0;
            }
            v25_0 = v4_6;
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            v25_0.endNode();
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            v25_0.endNode();
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v3_6 = v25_0.endRestartGroup();
        if (v3_6) {
            v3_6.updateScope(new com.yunke.helper.ui.newMain.screen.CusListScreenKt$WakeupTabRow$2(p65, p66, p68));
            return;
        } else {
            return;
        }
    }

    private static final void WakeupTopBar(String p10, kotlin.jvm.functions.Function0 p11, kotlin.jvm.functions.Function0 p12, androidx.compose.runtime.Composer p13, int p14)
    {
        int v13_2;
        androidx.compose.runtime.Composer v7 = p13.startRestartGroup(1487857409);
        if ((p14 & 14) != 0) {
            v13_2 = p14;
        } else {
            int v13_1;
            if (!v7.changed(p10)) {
                v13_1 = 2;
            } else {
                v13_1 = 4;
            }
            v13_2 = (v13_1 | p14);
        }
        if ((p14 & 112) == 0) {
            String v1_2;
            if (!v7.changedInstance(p11)) {
                v1_2 = 16;
            } else {
                v1_2 = 32;
            }
            v13_2 |= v1_2;
        }
        if ((p14 & 896) == 0) {
            String v1_5;
            if (!v7.changedInstance(p12)) {
                v1_5 = 128;
            } else {
                v1_5 = 256;
            }
            v13_2 |= v1_5;
        }
        if (((v13_2 & 731) == 146) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
            String v1_8 = p10;
            kotlin.jvm.functions.Function0 v2_1 = p11;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1487857409, v13_2, -1, "com.yunke.helper.ui.newMain.screen.WakeupTopBar (CusListScreen.kt:272)");
            }
            v1_8 = p10;
            v2_1 = p11;
            com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw(p10, p11, 2131231884, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v7, -1846612388, 1, new com.yunke.helper.ui.newMain.screen.CusListScreenKt$WakeupTopBar$1(p12)), v7, ((196608 | (v13_2 & 14)) | (v13_2 & 112)), 24);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_2 = v7.endRestartGroup();
        if (v10_2 != null) {
            v10_2.updateScope(new com.yunke.helper.ui.newMain.screen.CusListScreenKt$WakeupTopBar$2(v1_8, v2_1, p12, p14));
            return;
        } else {
            return;
        }
    }

    private static final void WxAccountPopup(java.util.List p37, String p38, kotlin.jvm.functions.Function1 p39, kotlin.jvm.functions.Function0 p40, androidx.compose.runtime.Composer p41, int p42)
    {
        androidx.compose.runtime.Composer v13_2 = p41.startRestartGroup(-1544818823);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1544818823, p42, -1, "com.yunke.helper.ui.newMain.screen.WxAccountPopup (CusListScreen.kt:601)");
        }
        com.yunke.helper.ui.newMain.screen.CusListScreenKt$WxAccountPopup$2 v0_1 = androidx.compose.ui.Modifier.Companion;
        int v12_2 = com.yunke.helper.compose.theme.AppColors.a;
        androidx.compose.ui.graphics.painter.Painter v6_8 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_1, 0, 1, 0), v12_2.f4(), 0, 2, 0), p40, v13_2, ((p42 >> 6) & 112));
        v13_2.startReplaceableGroup(733328855);
        int v7_17 = androidx.compose.ui.Alignment.Companion;
        int v10_4 = 0;
        int v9_20 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v7_17.getTopStart(), 0, v13_2, 0);
        int v11_3 = -1323940314;
        v13_2.startReplaceableGroup(-1323940314);
        int v14_9 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v15_6 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v2_32 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v16_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v1_5 = v16_2.getConstructor();
        androidx.compose.ui.graphics.painter.Painter v6_15 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_8);
        if (v13_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v13_2.startReusableNode();
        if (!v13_2.getInserting()) {
            v13_2.useNode();
        } else {
            v13_2.createNode(v1_5);
        }
        v13_2.disableReusing();
        int v1_7 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
        androidx.compose.runtime.Updater.set-impl(v1_7, v9_20, v16_2.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v1_7, v14_9, v16_2.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v1_7, v15_6, v16_2.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v1_7, v2_32, v16_2.getSetViewConfiguration());
        v13_2.enableReusing();
        v6_15.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(0));
        int v1_4 = 2058660585;
        v13_2.startReplaceableGroup(2058660585);
        com.yunke.helper.ui.newMain.screen.CusListScreenKt$WxAccountPopup$2 v0_0 = com.yunke.helper.compose.theme.AppDimensions.a;
        long v19_1 = com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupPopupShape;
        com.yunke.helper.ui.newMain.screen.CusListScreenKt$WxAccountPopup$2 v0_4 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v0_1, v7_17.getTopEnd()), 0, v0_0.rh(), v0_0.nh(), 0, 9, 0), v0_0.sh()), v0_0.jg(), v19_1, 0, v12_2.t3(), v12_2.t3(), 4, 0), v19_1), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0);
        v13_2.startReplaceableGroup(-483455358);
        int v2_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v7_17.getStart(), v13_2, 0);
        v13_2.startReplaceableGroup(-1323940314);
        androidx.compose.ui.graphics.painter.Painter v4_5 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.ui.graphics.painter.Painter v6_2 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v9_0 = v16_2.getConstructor();
        com.yunke.helper.ui.newMain.screen.CusListScreenKt$WxAccountPopup$2 v0_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_4);
        if (v13_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v13_2.startReusableNode();
        if (!v13_2.getInserting()) {
            v13_2.useNode();
        } else {
            v13_2.createNode(v9_0);
        }
        v13_2.disableReusing();
        int v9_1 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
        androidx.compose.runtime.Updater.set-impl(v9_1, v2_7, v16_2.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v9_1, v4_5, v16_2.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v9_1, v6_2, v16_2.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v9_1, v7_2, v16_2.getSetViewConfiguration());
        v13_2.enableReusing();
        v0_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(0));
        v13_2.startReplaceableGroup(2058660585);
        v13_2.startReplaceableGroup(527063813);
        com.yunke.helper.ui.newMain.screen.CusListScreenKt$WxAccountPopup$2 v0_8 = p37.iterator();
        int v2_13 = 0;
        while (v0_8.hasNext()) {
            androidx.compose.ui.graphics.painter.Painter v4_9 = v0_8.next();
            int v33 = (v2_13 + 1);
            if (v2_13 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            androidx.compose.ui.graphics.painter.Painter v4_10 = ((com.yunke.helper.ui.newMain.model.CusWxAccountUiModel) v4_9);
            v13_2.startReplaceableGroup(-1769748007);
            if (v2_13 > 0) {
                int v7_4 = com.yunke.helper.compose.theme.AppDimensions.a;
                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.ui.Modifier.Companion, v7_4.oh(), 0, 2, 0), 0, 1, 0), v7_4.Qe()), com.yunke.helper.compose.theme.AppColors.a.d4(), 0, 2, 0), v13_2, v10_4);
            }
            v13_2.endReplaceableGroup();
            int v15_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v34 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v7_9 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v15_1, 0, 1, 0), v34.mh());
            v13_2.startReplaceableGroup(511388516);
            int v9_8 = (v13_2.changed(p39) | v13_2.changed(v4_10));
            int v12_7 = v13_2.rememberedValue();
            if ((v9_8 != 0) || (v12_7 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v12_7 = new com.yunke.helper.ui.newMain.screen.CusListScreenKt$WxAccountPopup$1$1$1$1$1(p39, v4_10);
                v13_2.updateRememberedValue(v12_7);
            }
            v13_2.endReplaceableGroup();
            androidx.compose.ui.graphics.painter.Painter v6_9 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v7_9, ((kotlin.jvm.functions.Function0) v12_7), v13_2, 6), v34.oh(), 0, 2, 0);
            int v7_13 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v13_2.startReplaceableGroup(693286680);
            int v2_22 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v7_13, v13_2, 48);
            v13_2.startReplaceableGroup(v11_3);
            int v7_16 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_18 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v20_3 = v10_4;
            int v10_3 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_1 = v16_0.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v6_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_9);
            if (v13_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_2.startReusableNode();
            if (!v13_2.getInserting()) {
                v13_2.useNode();
            } else {
                v13_2.createNode(v11_1);
            }
            v13_2.disableReusing();
            int v11_2 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
            androidx.compose.runtime.Updater.set-impl(v11_2, v2_22, v16_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_2, v7_16, v16_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_2, v9_18, v16_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_2, v10_3, v16_0.getSetViewConfiguration());
            v13_2.enableReusing();
            v6_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(v20_3));
            v13_2.startReplaceableGroup(v1_4);
            int v2_29 = v15_1;
            androidx.compose.runtime.Composer v27_1 = v13_2;
            int v1_3 = v20_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(v4_10.e(), androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v15_1, 1065353216, 0, 2, 0), com.yunke.helper.compose.theme.AppColors.a.A3(), v34.qh(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_1, 3456, 0, 131056);
            androidx.compose.runtime.Composer v13_1 = v27_1;
            v13_1.startReplaceableGroup(-1769746831);
            if (kotlin.jvm.internal.Intrinsics.areEqual(v4_10.f(), p38)) {
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231955, v13_1, v1_3), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v2_29, v34.dh(), v34.ch()), 0, 0, 0, 0, v13_1, 440, 120);
            }
            androidx.compose.runtime.Composer v27_2 = v13_1;
            v27_2.endReplaceableGroup();
            v27_2.endReplaceableGroup();
            v27_2.endNode();
            v27_2.endReplaceableGroup();
            v27_2.endReplaceableGroup();
            v10_4 = v1_3;
            v13_2 = v27_2;
            v2_13 = v33;
            v11_3 = -1323940314;
            v1_4 = 2058660585;
        }
        androidx.compose.runtime.Composer v27_0 = v13_2;
        v27_0.endReplaceableGroup();
        v27_0.endReplaceableGroup();
        v27_0.endNode();
        v27_0.endReplaceableGroup();
        v27_0.endReplaceableGroup();
        v27_0.endReplaceableGroup();
        v27_0.endNode();
        v27_0.endReplaceableGroup();
        v27_0.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.ui.graphics.painter.Painter v6_4 = v27_0.endRestartGroup();
        if (v6_4 != null) {
            v6_4.updateScope(new com.yunke.helper.ui.newMain.screen.CusListScreenKt$WxAccountPopup$2(p37, p38, p39, p40, p42));
            return;
        } else {
            return;
        }
    }

    private static final void WxAccountPopupPreview(androidx.compose.runtime.Composer p7, int p8)
    {
        androidx.compose.runtime.Composer v5 = p7.startRestartGroup(-849438743);
        if ((p8 == 0) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-849438743, p8, -1, "com.yunke.helper.ui.newMain.screen.WxAccountPopupPreview (CusListScreen.kt:724)");
            }
            com.yunke.helper.ui.newMain.screen.CusListScreenKt.WxAccountPopup(kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.model.CusWxAccountUiModel[] {new com.yunke.helper.ui.newMain.model.CusWxAccountUiModel("wxid_a", "ZhangQiang-888666"), new com.yunke.helper.ui.newMain.model.CusWxAccountUiModel("wxid_b", "ZhangQiang-555333"), new com.yunke.helper.ui.newMain.model.CusWxAccountUiModel("wxid_c", "ZhangQiang-888222")})), "wxid_c", com.yunke.helper.ui.newMain.screen.CusListScreenKt$WxAccountPopupPreview$1.a, com.yunke.helper.ui.newMain.screen.CusListScreenKt$WxAccountPopupPreview$2.a, v5, 3510);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_6 = v5.endRestartGroup();
        if (v7_6 != null) {
            v7_6.updateScope(new com.yunke.helper.ui.newMain.screen.CusListScreenKt$WxAccountPopupPreview$3(p8));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$CusCard(com.yunke.helper.ui.newMain.model.CusUiModel p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.CusCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$CusList(androidx.paging.compose.LazyPagingItems p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.CusList(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$CusListScreen$lambda$3(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.CusListScreen$lambda$3(p0, p1);
        return;
    }

    public static final synthetic void access$CusListScreenPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.CusListScreenPreview(p0, p1);
        return;
    }

    public static final synthetic void access$WakeupTabRow(com.yunke.helper.ui.newMain.model.NoReplyType p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTabRow(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$WakeupTopBar(String p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WakeupTopBar(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$WxAccountPopup(java.util.List p0, String p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WxAccountPopup(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$WxAccountPopupPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.WxAccountPopupPreview(p0, p1);
        return;
    }
}
