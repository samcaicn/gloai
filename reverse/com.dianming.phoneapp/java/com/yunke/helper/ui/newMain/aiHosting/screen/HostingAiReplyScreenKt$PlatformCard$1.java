package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingAiReplyScreenKt$PlatformCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic androidx.compose.runtime.MutableState b;
    final synthetic java.util.List c;
    final synthetic kotlin.jvm.functions.Function1 d;

    HostingAiReplyScreenKt$PlatformCard$1(kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.MutableState p2, java.util.List p3, kotlin.jvm.functions.Function1 p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p63, androidx.compose.runtime.Composer p64, int p65)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p63, "$this$HostingCard");
        if (((p65 & 81) == 16) && (p64.getSkipping())) {
            p64.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(257034436, p65, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.PlatformCard.<anonymous> (HostingAiReplyScreen.kt:312)");
            }
            androidx.compose.runtime.Composer v1_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            java.util.Iterator v2_8 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v1_1, v26.n(), 0, 2, 0);
            com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel v3_2 = this.a;
            androidx.compose.ui.platform.ViewConfiguration v6_0 = this.b;
            androidx.compose.runtime.Composer v7_1 = this.c;
            float v9_1 = this.d;
            p64.startReplaceableGroup(-483455358);
            int v11_0 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v27 = androidx.compose.ui.Alignment.Companion;
            int v12_11 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v11_0.getTop(), v27.getStart(), p64, 0);
            p64.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.Composer v15_6 = ((androidx.compose.ui.unit.Density) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_25 = ((androidx.compose.ui.unit.LayoutDirection) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v14_10 = ((androidx.compose.ui.platform.ViewConfiguration) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v28 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_10 = v28.getConstructor();
            java.util.Iterator v2_32 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_8);
            if (p64.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p64.startReusableNode();
            if (!p64.getInserting()) {
                p64.useNode();
            } else {
                p64.createNode(v13_10);
            }
            p64.disableReusing();
            int v13_11 = androidx.compose.runtime.Updater.constructor-impl(p64);
            androidx.compose.runtime.Updater.set-impl(v13_11, v12_11, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_11, v15_6, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_11, v10_25, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_11, v14_10, v28.getSetViewConfiguration());
            p64.enableReusing();
            v2_32.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p64)), p64, Integer.valueOf(0));
            p64.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function1 v4_0 = v27.getCenterVertically();
            kotlin.jvm.functions.Function0 v5_0 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_1, 0, 1, 0), 0, v26.o5(), 0, 0, 13, 0);
            p64.startReplaceableGroup(693286680);
            kotlin.jvm.functions.Function1 v4_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v11_0.getStart(), v4_0, p64, 48);
            p64.startReplaceableGroup(-1323940314);
            int v10_6 = ((androidx.compose.ui.unit.Density) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_2 = ((androidx.compose.ui.unit.LayoutDirection) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v15_0 = v28.getConstructor();
            kotlin.jvm.functions.Function0 v5_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_0);
            if (p64.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p64.startReusableNode();
            if (!p64.getInserting()) {
                p64.useNode();
            } else {
                p64.createNode(v15_0);
            }
            p64.disableReusing();
            androidx.compose.runtime.Composer v15_1 = androidx.compose.runtime.Updater.constructor-impl(p64);
            androidx.compose.runtime.Updater.set-impl(v15_1, v4_1, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_1, v10_6, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_1, v13_2, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_1, v14_2, v28.getSetViewConfiguration());
            p64.enableReusing();
            v5_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p64)), p64, Integer.valueOf(0));
            p64.startReplaceableGroup(2058660585);
            p64.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function0 v5_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v27.getTopStart(), 0, p64, 0);
            p64.startReplaceableGroup(-1323940314);
            int v12_5 = ((androidx.compose.ui.unit.Density) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_5 = ((androidx.compose.ui.unit.LayoutDirection) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v14_5 = ((androidx.compose.ui.platform.ViewConfiguration) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v15_2 = v28.getConstructor();
            kotlin.jvm.functions.Function1 v4_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_1);
            if (p64.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p64.startReusableNode();
            if (!p64.getInserting()) {
                p64.useNode();
            } else {
                p64.createNode(v15_2);
            }
            p64.disableReusing();
            androidx.compose.runtime.Composer v15_3 = androidx.compose.runtime.Updater.constructor-impl(p64);
            androidx.compose.runtime.Updater.set-impl(v15_3, v5_3, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_3, v12_5, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_3, v13_5, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_3, v14_5, v28.getSetViewConfiguration());
            p64.enableReusing();
            v4_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p64)), p64, Integer.valueOf(0));
            p64.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function1 v4_11 = com.yunke.helper.compose.theme.AppColors.a.O3();
            int v12_7 = v26.R5();
            long v14_6 = v26.Q6();
            int v10_13 = androidx.compose.ui.text.font.FontWeight.Companion.getMedium();
            java.util.List v30_1 = new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
            p64.startReplaceableGroup(1157296644);
            int v20_1 = p64.changed(v6_0);
            boolean v0_2 = p64.rememberedValue();
            if ((v20_1 != 0) || (v0_2 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v0_2 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$PlatformCard$1$1$1$1$1$1(v6_0);
                p64.updateRememberedValue(v0_2);
            }
            p64.endReplaceableGroup();
            androidx.compose.ui.Modifier$Companion v38_1 = v1_1;
            androidx.compose.runtime.MutableState v63_1 = v6_0;
            androidx.compose.foundation.layout.Arrangement v61 = v11_0;
            kotlin.jvm.functions.Function1 v60 = v9_1;
            kotlin.jvm.functions.Function0 v31_2 = v3_2;
            java.util.List v30_2 = v7_1;
            androidx.compose.material3.TextKt.Text--4IGK_g("选择回复平台", com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v1_1, ((kotlin.jvm.functions.Function0) v0_2), p64, 6), v4_11, v12_7, 0, v10_13, 0, 0, 0, 0, v14_6, 0, 0, 0, 0, 0, v30_1, p64, 200070, 6, 64464);
            androidx.compose.runtime.Composer v1_3 = p64;
            java.util.Iterator v2_13 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.access$PlatformCard$lambda$17(v63_1);
            p64.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function1 v4_14 = v63_1;
            com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel v3_4 = p64.changed(v4_14);
            kotlin.jvm.functions.Function0 v5_11 = p64.rememberedValue();
            if ((v3_4 != null) || (v5_11 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_11 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$PlatformCard$1$1$1$1$2$1(v4_14);
                p64.updateRememberedValue(v5_11);
            }
            p64.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingHintBubbleKt.HostingHintBubble(v2_13, "回复平台和间隔时间请合理设置，不建议选择3个及以上的平台数量的同时，将间隔时间设置为5分钟，否则会存在消息太多，回复不过来的情况哦", ((kotlin.jvm.functions.Function0) v5_11), p64, 48);
            p64.endReplaceableGroup();
            p64.endNode();
            p64.endReplaceableGroup();
            p64.endReplaceableGroup();
            androidx.compose.ui.platform.ViewConfiguration v6_1 = v38_1;
            kotlin.jvm.functions.Function0 v5_15 = v6_1;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v6_1, 1065353216, 0, 2, 0), p64, 0);
            java.util.Iterator v2_16 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v5_15, v31_2, p64, 54);
            p64.startReplaceableGroup(733328855);
            com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel v3_11 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v27.getTopStart(), 0, p64, 0);
            p64.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function1 v4_18 = ((androidx.compose.ui.unit.Density) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.platform.ViewConfiguration v6_4 = ((androidx.compose.ui.unit.LayoutDirection) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v7_5 = ((androidx.compose.ui.platform.ViewConfiguration) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function2 v8_3 = v28.getConstructor();
            java.util.Iterator v2_17 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_16);
            if (p64.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p64.startReusableNode();
            if (!p64.getInserting()) {
                p64.useNode();
            } else {
                p64.createNode(v8_3);
            }
            p64.disableReusing();
            kotlin.jvm.functions.Function2 v8_4 = androidx.compose.runtime.Updater.constructor-impl(p64);
            androidx.compose.runtime.Updater.set-impl(v8_4, v3_11, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_4, v4_18, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_4, v6_4, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_4, v7_5, v28.getSetViewConfiguration());
            p64.enableReusing();
            v2_17.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_3)), v1_3, Integer.valueOf(0));
            p64.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier$Companion v38_2 = v5_15;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231313, p64, 0), "回复平台设置", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v5_15, v26.O5(), 0, 0, 0, 14, 0), v26.N5()), 0, 0, 0, 0, p64, 440, 120);
            androidx.compose.runtime.Composer v1_5 = p64;
            p64.endReplaceableGroup();
            p64.endNode();
            p64.endReplaceableGroup();
            p64.endReplaceableGroup();
            p64.endReplaceableGroup();
            p64.endNode();
            p64.endReplaceableGroup();
            p64.endReplaceableGroup();
            java.util.Iterator v2_22 = v61.spacedBy-0680j_4(v26.E6());
            com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel v3_21 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v38_2, 0, v26.n5(), 0, v26.m5(), 5, 0);
            p64.startReplaceableGroup(-483455358);
            java.util.Iterator v2_23 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v2_22, v27.getStart(), p64, 6);
            p64.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function1 v4_26 = ((androidx.compose.ui.unit.Density) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v5_21 = ((androidx.compose.ui.unit.LayoutDirection) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_9 = ((androidx.compose.ui.platform.ViewConfiguration) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v7_9 = v28.getConstructor();
            com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel v3_22 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_21);
            if (p64.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p64.startReusableNode();
            if (!p64.getInserting()) {
                p64.useNode();
            } else {
                p64.createNode(v7_9);
            }
            p64.disableReusing();
            androidx.compose.runtime.Composer v7_10 = androidx.compose.runtime.Updater.constructor-impl(p64);
            androidx.compose.runtime.Updater.set-impl(v7_10, v2_23, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_10, v4_26, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_10, v5_21, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_10, v6_9, v28.getSetViewConfiguration());
            p64.enableReusing();
            v3_22.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_5)), v1_5, Integer.valueOf(0));
            p64.startReplaceableGroup(2058660585);
            p64.startReplaceableGroup(-379313553);
            java.util.Iterator v2_30 = v30_2.iterator();
            while (v2_30.hasNext()) {
                kotlin.jvm.functions.Function1 v4_32;
                com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel v3_25 = ((com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel) v2_30.next());
                kotlin.jvm.functions.Function1 v4_28 = v3_25.h();
                p64.startReplaceableGroup(1157296644);
                kotlin.jvm.functions.Function1 v4_29 = p64.changed(v4_28);
                kotlin.jvm.functions.Function0 v5_22 = p64.rememberedValue();
                if ((v4_29 == null) && (v5_22 != androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v4_32 = v60;
                } else {
                    v4_32 = v60;
                    v5_22 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$PlatformCard$1$1$2$1$onToggle$1$1(v4_32, v3_25);
                    p64.updateRememberedValue(v5_22);
                }
                p64.endReplaceableGroup();
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.access$PlatformRow(v3_25, ((kotlin.jvm.functions.Function0) v5_22), p64, 0);
                v60 = v4_32;
            }
            p64.endReplaceableGroup();
            p64.endReplaceableGroup();
            p64.endNode();
            p64.endReplaceableGroup();
            p64.endReplaceableGroup();
            p64.endReplaceableGroup();
            p64.endNode();
            p64.endReplaceableGroup();
            p64.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.layout.BoxScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
