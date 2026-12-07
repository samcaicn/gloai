package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingPlatformSettingScreenKt$OcclusionCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic androidx.compose.runtime.MutableState a;
    final synthetic boolean b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic int d;

    HostingPlatformSettingScreenKt$OcclusionCard$1(androidx.compose.runtime.MutableState p1, boolean p2, kotlin.jvm.functions.Function0 p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p62, androidx.compose.runtime.Composer p63, int p64)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p62, "$this$HostingCard");
        if (((p64 & 81) == 16) && (p63.getSkipping())) {
            p63.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2009079324, p64, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.OcclusionCard.<anonymous> (HostingPlatformSettingScreen.kt:329)");
            }
            String v1_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            float v5_9 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_1, 0, 1, 0), v26.q5(), v26.r5(), v26.q5(), v26.p5());
            float v6_3 = this.a;
            int v7_6 = this.b;
            int v9_3 = this.c;
            int v10_3 = this.d;
            p63.startReplaceableGroup(-483455358);
            int v11_2 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v27 = androidx.compose.ui.Alignment.Companion;
            int v12_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v11_2.getTop(), v27.getStart(), p63, 0);
            p63.startReplaceableGroup(-1323940314);
            int v15_7 = ((androidx.compose.ui.unit.Density) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v2_30 = ((androidx.compose.ui.unit.LayoutDirection) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function0 v3_35 = ((androidx.compose.ui.platform.ViewConfiguration) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v28 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Modifier v4_22 = v28.getConstructor();
            float v5_15 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_9);
            if (p63.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p63.startReusableNode();
            if (!p63.getInserting()) {
                p63.useNode();
            } else {
                p63.createNode(v4_22);
            }
            p63.disableReusing();
            androidx.compose.ui.Modifier v4_23 = androidx.compose.runtime.Updater.constructor-impl(p63);
            androidx.compose.runtime.Updater.set-impl(v4_23, v12_6, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_23, v15_7, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_23, v2_30, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_23, v3_35, v28.getSetViewConfiguration());
            p63.enableReusing();
            v5_15.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p63)), p63, Integer.valueOf(0));
            p63.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function0 v3_1 = v27.getCenterVertically();
            p63.startReplaceableGroup(693286680);
            kotlin.jvm.functions.Function0 v3_2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v11_2.getStart(), v3_1, p63, 48);
            p63.startReplaceableGroup(-1323940314);
            float v5_3 = ((androidx.compose.ui.unit.Density) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_2 = ((androidx.compose.ui.unit.LayoutDirection) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_2 = ((androidx.compose.ui.platform.ViewConfiguration) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v4_1 = v28.getConstructor();
            int v12_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_1);
            if (p63.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p63.startReusableNode();
            if (!p63.getInserting()) {
                p63.useNode();
            } else {
                p63.createNode(v4_1);
            }
            p63.disableReusing();
            androidx.compose.ui.Modifier v4_2 = androidx.compose.runtime.Updater.constructor-impl(p63);
            androidx.compose.runtime.Updater.set-impl(v4_2, v3_2, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_2, v5_3, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_2, v14_2, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_2, v15_2, v28.getSetViewConfiguration());
            p63.enableReusing();
            v12_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p63)), p63, Integer.valueOf(0));
            p63.startReplaceableGroup(2058660585);
            int v30_1 = v10_3;
            kotlin.jvm.functions.Function0 v38_1 = v9_3;
            androidx.compose.foundation.layout.Arrangement v60 = v11_2;
            androidx.compose.runtime.MutableState v59_0 = v6_3;
            boolean v0_2 = v1_1;
            boolean v29_2 = v7_6;
            androidx.compose.material3.TextKt.Text--4IGK_g("仅自动对话时状态蒙层", 0, com.yunke.helper.compose.theme.AppColors.a.O3(), v26.x5(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, v26.Q6(), 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p63, 200070, 6, 64466);
            androidx.compose.runtime.Composer v8_2 = p63;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_2, v26.f5()), p63, 6);
            p63.startReplaceableGroup(733328855);
            String v1_7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v27.getTopStart(), 0, p63, 0);
            p63.startReplaceableGroup(-1323940314);
            int v2_13 = ((androidx.compose.ui.unit.Density) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v3_14 = ((androidx.compose.ui.unit.LayoutDirection) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v4_8 = ((androidx.compose.ui.platform.ViewConfiguration) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            float v5_6 = v28.getConstructor();
            float v6_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_2);
            if (p63.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p63.startReusableNode();
            if (!p63.getInserting()) {
                p63.useNode();
            } else {
                p63.createNode(v5_6);
            }
            p63.disableReusing();
            float v5_7 = androidx.compose.runtime.Updater.constructor-impl(p63);
            androidx.compose.runtime.Updater.set-impl(v5_7, v1_7, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_7, v2_13, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_7, v3_14, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_7, v4_8, v28.getSetViewConfiguration());
            p63.enableReusing();
            v6_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_2)), v8_2, Integer.valueOf(0));
            p63.startReplaceableGroup(2058660585);
            String v1_14 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231309, p63, 0);
            p63.startReplaceableGroup(1157296644);
            int v2_16 = v59_0;
            kotlin.jvm.functions.Function0 v3_15 = p63.changed(v2_16);
            androidx.compose.ui.Modifier v4_9 = p63.rememberedValue();
            if ((v3_15 != null) || (v4_9 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_9 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$OcclusionCard$1$1$1$1$1$1(v2_16);
                p63.updateRememberedValue(v4_9);
            }
            p63.endReplaceableGroup();
            androidx.compose.runtime.MutableState v32_2 = v2_16;
            androidx.compose.foundation.ImageKt.Image(v1_14, "遮挡生效条件提示", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v0_2, ((kotlin.jvm.functions.Function0) v4_9), v8_2, 6), 0, 0, v26.g5(), 0, 11, 0), v26.e5()), 0, 0, 0, 0, v8_2, 56, 120);
            String v1_15 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.access$OcclusionCard$lambda$24(v32_2);
            p63.startReplaceableGroup(1157296644);
            int v2_18 = v32_2;
            kotlin.jvm.functions.Function0 v3_20 = p63.changed(v2_18);
            androidx.compose.ui.Modifier v4_14 = p63.rememberedValue();
            if ((v3_20 != null) || (v4_14 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_14 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$OcclusionCard$1$1$1$1$2$1(v2_18);
                p63.updateRememberedValue(v4_14);
            }
            p63.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingHintBubbleKt.HostingHintBubble(v1_15, "状态蒙层显示是否生效必须满足以下条件：\n 1. 微信或企业微信开启对应能力\n 2. 托管没有选择任务\n 3. 回复平台只能是微信或企业微信，\n   需和已配置平台保持一致", ((kotlin.jvm.functions.Function0) v4_14), p63, 48);
            p63.endReplaceableGroup();
            p63.endNode();
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
            p63.endNode();
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
            String v1_17 = v60.spacedBy-0680j_4(v26.b5());
            int v2_22 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_2, 0, 1, 0), 0, v26.y5(), 0, 0, 13, 0);
            p63.startReplaceableGroup(693286680);
            String v1_18 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v1_17, v27.getTop(), p63, 6);
            p63.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function0 v3_30 = ((androidx.compose.ui.unit.Density) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v4_19 = ((androidx.compose.ui.unit.LayoutDirection) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            float v5_12 = ((androidx.compose.ui.platform.ViewConfiguration) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            float v6_4 = v28.getConstructor();
            int v2_23 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_22);
            if (p63.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p63.startReusableNode();
            if (!p63.getInserting()) {
                p63.useNode();
            } else {
                p63.createNode(v6_4);
            }
            p63.disableReusing();
            float v6_5 = androidx.compose.runtime.Updater.constructor-impl(p63);
            androidx.compose.runtime.Updater.set-impl(v6_5, v1_18, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_5, v3_30, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_5, v4_19, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_5, v5_12, v28.getSetViewConfiguration());
            p63.enableReusing();
            v2_23.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_2)), v8_2, Integer.valueOf(0));
            p63.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function0 v3_32 = v38_1;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt.HostingGradientChip-3GLzNTs("显示", v29_2, v3_32, androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_2, v26.d5()), v26.u2(), v26.c5(), 0, p63, (((v30_1 << 3) & 112) | 224646), 64);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt.HostingGradientChip-3GLzNTs("不显示", (v29_2 ^ 1), v3_32, androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_2, v26.d5()), v26.u2(), v26.c5(), 0, p63, 224646, 64);
            p63.endReplaceableGroup();
            p63.endNode();
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
            p63.endNode();
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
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
