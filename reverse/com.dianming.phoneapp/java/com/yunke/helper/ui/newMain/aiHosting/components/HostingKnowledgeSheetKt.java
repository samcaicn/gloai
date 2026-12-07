package com.yunke.helper.ui.newMain.aiHosting.components;
public final class HostingKnowledgeSheetKt {

    public static final void HostingKnowledgeSheet(boolean p9, kotlin.jvm.functions.Function0 p10, kotlin.jvm.functions.Function0 p11, kotlin.jvm.functions.Function0 p12, androidx.compose.runtime.Composer p13, int p14)
    {
        int v13_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "onDismiss");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onLocalClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "onCloudClick");
        androidx.compose.runtime.Composer v6 = p13.startRestartGroup(-1437798590);
        if ((p14 & 14) != 0) {
            v13_1 = p14;
        } else {
            int v13_4;
            if (!v6.changed(p9)) {
                v13_4 = 2;
            } else {
                v13_4 = 4;
            }
            v13_1 = (v13_4 | p14);
        }
        if ((p14 & 112) == 0) {
            com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$HostingKnowledgeSheet$2 v1_3;
            if (!v6.changedInstance(p10)) {
                v1_3 = 16;
            } else {
                v1_3 = 32;
            }
            v13_1 |= v1_3;
        }
        if ((p14 & 896) == 0) {
            com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$HostingKnowledgeSheet$2 v1_6;
            if (!v6.changedInstance(p11)) {
                v1_6 = 128;
            } else {
                v1_6 = 256;
            }
            v13_1 |= v1_6;
        }
        if ((p14 & 7168) == 0) {
            com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$HostingKnowledgeSheet$2 v1_9;
            if (!v6.changedInstance(p12)) {
                v1_9 = 1024;
            } else {
                v1_9 = 2048;
            }
            v13_1 |= v1_9;
        }
        if (((v13_1 & 5851) == 1170) && (v6.getSkipping())) {
            v6.skipToGroupEnd();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$HostingKnowledgeSheet$2 v1_0 = p9;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1437798590, v13_1, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheet (HostingKnowledgeSheet.kt:42)");
            }
            v6.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$HostingKnowledgeSheet$2 v1_14 = v6.rememberedValue();
            kotlin.jvm.functions.Function0 v2_3 = androidx.compose.runtime.Composer.Companion;
            if (v1_14 == v2_3.getEmpty()) {
                v6.updateRememberedValue(p10);
                v1_14 = p10;
            }
            v6.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$HostingKnowledgeSheet$2 v1_15 = ((kotlin.jvm.functions.Function0) v1_14);
            v6.startReplaceableGroup(-492369756);
            Integer v3_2 = v6.rememberedValue();
            if (v3_2 == v2_3.getEmpty()) {
                v6.updateRememberedValue(p11);
                v3_2 = p11;
            }
            v6.endReplaceableGroup();
            Integer v3_3 = ((kotlin.jvm.functions.Function0) v3_2);
            v6.startReplaceableGroup(-492369756);
            int v0_6 = v6.rememberedValue();
            if (v0_6 == v2_3.getEmpty()) {
                v6.updateRememberedValue(p12);
                v0_6 = p12;
            }
            v6.endReplaceableGroup();
            v1_0 = p9;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt.HostingOverlay(p9, v1_15, Integer.valueOf(2131230864), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v6, -1072296823, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$HostingKnowledgeSheet$1(v1_15, v3_3, ((kotlin.jvm.functions.Function0) v0_6))), v6, ((v13_1 & 14) | 24624), 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v0_1 = v6.endRestartGroup();
        if (v0_1 != 0) {
            v0_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$HostingKnowledgeSheet$2(v1_0, p10, p11, p12, p14));
            return;
        } else {
            return;
        }
    }

    private static final void HostingKnowledgeSheetPreview(androidx.compose.runtime.Composer p7, int p8)
    {
        androidx.compose.runtime.Composer v5 = p7.startRestartGroup(-191183362);
        if ((p8 == 0) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-191183362, p8, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetPreview (HostingKnowledgeSheet.kt:135)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt.HostingKnowledgeSheet(1, com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$HostingKnowledgeSheetPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$HostingKnowledgeSheetPreview$2.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$HostingKnowledgeSheetPreview$3.a, v5, 3510);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_3 = v5.endRestartGroup();
        if (v7_3 != null) {
            v7_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$HostingKnowledgeSheetPreview$4(p8));
            return;
        } else {
            return;
        }
    }

    private static final void KnowledgeCard(String p47, int p48, kotlin.jvm.functions.Function0 p49, androidx.compose.ui.Modifier p50, androidx.compose.runtime.Composer p51, int p52, int p53)
    {
        int v4_0;
        int v13_1 = p51.startRestartGroup(1359094636);
        if ((p53 & 1) == 0) {
            if ((p52 & 14) != 0) {
                v4_0 = p52;
            } else {
                int v4_2;
                if (!v13_1.changed(p47)) {
                    v4_2 = 2;
                } else {
                    v4_2 = 4;
                }
                v4_0 = (v4_2 | p52);
            }
        } else {
            v4_0 = (p52 | 6);
        }
        if ((p53 & 2) == 0) {
            if ((p52 & 112) == 0) {
                String v6_5;
                if (!v13_1.changed(p48)) {
                    v6_5 = 16;
                } else {
                    v6_5 = 32;
                }
                v4_0 |= v6_5;
            }
        } else {
            v4_0 |= 48;
        }
        if ((p53 & 4) == 0) {
            if ((p52 & 896) == 0) {
                String v6_11;
                if (!v13_1.changedInstance(p49)) {
                    v6_11 = 128;
                } else {
                    v6_11 = 256;
                }
                v4_0 |= v6_11;
            }
        } else {
            v4_0 |= 384;
        }
        int v7_11;
        String v6_12 = (p53 & 8);
        if (v6_12 == null) {
            if ((p52 & 7168) != 0) {
                v7_11 = p50;
            } else {
                long v8_7;
                v7_11 = p50;
                if (!v13_1.changed(p50)) {
                    v8_7 = 1024;
                } else {
                    v8_7 = 2048;
                }
                v4_0 |= v8_7;
            }
        } else {
            v4_0 |= 3072;
        }
        if (((v4_0 & 5851) == 1170) && (v13_1.getSkipping())) {
            v13_1.skipToGroupEnd();
            int v4_3 = v7_11;
            androidx.compose.runtime.Composer v27_1 = v13_1;
        } else {
            String v6_13;
            if (v6_12 == null) {
                v6_13 = v7_11;
            } else {
                v6_13 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1359094636, v4_0, -1, "com.yunke.helper.ui.newMain.aiHosting.components.KnowledgeCard (HostingKnowledgeSheet.kt:89)");
            }
            boolean v0_28 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier$Companion v16_4 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_28.A2());
            int v24_2 = com.yunke.helper.compose.theme.AppColors.a;
            int v11_3 = v16_4;
            int v11_0 = (v4_0 >> 3);
            long v10_2 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_13, 0, 1, 0), v0_28.l(), v16_4, 0, v24_2.U1(), v24_2.U1(), 4, 0), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v11_3), v11_3), p49, v13_1, (v11_0 & 112)), 0, 0, 0, v0_28.y2(), 7, 0);
            v13_1.startReplaceableGroup(733328855);
            int v12_2 = androidx.compose.ui.Alignment.Companion;
            int v14_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v12_2.getTopStart(), 0, v13_1, 0);
            v13_1.startReplaceableGroup(-1323940314);
            long v15_5 = ((androidx.compose.ui.unit.Density) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_2 = ((androidx.compose.ui.unit.LayoutDirection) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v8_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v18_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_0 = v18_1.getConstructor();
            long v10_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_2);
            if (v13_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_1.startReusableNode();
            if (!v13_1.getInserting()) {
                v13_1.useNode();
            } else {
                v13_1.createNode(v9_0);
            }
            v13_1.disableReusing();
            int v9_1 = androidx.compose.runtime.Updater.constructor-impl(v13_1);
            long v20_3 = v0_28;
            androidx.compose.runtime.Updater.set-impl(v9_1, v14_3, v18_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v15_5, v18_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v7_2, v18_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v8_2, v18_1.getSetViewConfiguration());
            v13_1.enableReusing();
            v10_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_1)), v13_1, Integer.valueOf(0));
            v13_1.startReplaceableGroup(2058660585);
            int v7_4 = v12_2.getCenterHorizontally();
            long v8_3 = androidx.compose.ui.Modifier.Companion;
            int v9_3 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v8_3, 0, 1, 0);
            v13_1.startReplaceableGroup(-483455358);
            int v7_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v7_4, v13_1, 48);
            v13_1.startReplaceableGroup(-1323940314);
            long v10_11 = ((androidx.compose.ui.unit.Density) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_7 = ((androidx.compose.ui.unit.LayoutDirection) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_6 = ((androidx.compose.ui.platform.ViewConfiguration) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v15_6 = v18_1.getConstructor();
            int v9_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_3);
            if (v13_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_1.startReusableNode();
            if (!v13_1.getInserting()) {
                v13_1.useNode();
            } else {
                v13_1.createNode(v15_6);
            }
            v13_1.disableReusing();
            long v15_7 = androidx.compose.runtime.Updater.constructor-impl(v13_1);
            androidx.compose.runtime.Updater.set-impl(v15_7, v7_5, v18_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_7, v10_11, v18_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_7, v12_7, v18_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_7, v14_6, v18_1.getSetViewConfiguration());
            v13_1.enableReusing();
            v9_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_1)), v13_1, Integer.valueOf(0));
            v13_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v8_3, v20_3.z2()), v13_1, 6);
            int v50_2 = v6_13;
            boolean v0_18 = v8_3;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p48, v13_1, (v11_0 & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v8_3, v20_3.D2()), 0, 0, 0, 0, v13_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_18, v20_3.z2()), v13_1, 6);
            v27_1 = v13_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(p47, 0, v24_2.O3(), v20_3.B2(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v27_1, ((v4_0 & 14) | 3456), 0, 65522);
            v27_1.endReplaceableGroup();
            v27_1.endNode();
            v27_1.endReplaceableGroup();
            v27_1.endReplaceableGroup();
            v27_1.endReplaceableGroup();
            v27_1.endNode();
            v27_1.endReplaceableGroup();
            v27_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_3 = v50_2;
        }
        int v7_9 = v27_1.endRestartGroup();
        if (v7_9 != 0) {
            v7_9.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt$KnowledgeCard$2(p47, p48, p49, v4_3, p52, p53));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$HostingKnowledgeSheetPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt.HostingKnowledgeSheetPreview(p0, p1);
        return;
    }

    public static final synthetic void access$KnowledgeCard(String p0, int p1, kotlin.jvm.functions.Function0 p2, androidx.compose.ui.Modifier p3, androidx.compose.runtime.Composer p4, int p5, int p6)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt.KnowledgeCard(p0, p1, p2, p3, p4, p5, p6);
        return;
    }
}
