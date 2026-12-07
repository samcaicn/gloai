package com.yunke.helper.ui.newMain.aiHosting.components;
public final class HostingCardKt {
    private static final androidx.compose.foundation.shape.RoundedCornerShape HostingCardShape;
    private static final androidx.compose.foundation.shape.RoundedCornerShape HostingInnerRowShape;

    static HostingCardKt()
    {
        androidx.compose.foundation.shape.RoundedCornerShape v0_0 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCardShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_0.o());
        com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingInnerRowShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_0.r2());
        return;
    }

    public static final void HostingCard(kotlin.jvm.functions.Function0 p20, androidx.compose.ui.Modifier p21, kotlin.jvm.functions.Function3 p22, androidx.compose.runtime.Composer p23, int p24, int p25)
    {
        int v5_1;
        Integer v6_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "content");
        int v1_2 = p23.startRestartGroup(852023110);
        androidx.compose.ui.Modifier v2_2 = (p25 & 1);
        if (v2_2 == null) {
            if ((p24 & 14) != 0) {
                v5_1 = p20;
                v6_0 = p24;
            } else {
                Integer v6_7;
                v5_1 = p20;
                if (!v1_2.changedInstance(p20)) {
                    v6_7 = 2;
                } else {
                    v6_7 = 4;
                }
                v6_0 = (v6_7 | p24);
            }
        } else {
            v6_0 = (p24 | 6);
            v5_1 = p20;
        }
        if ((p25 & 4) == 0) {
            if ((p24 & 896) == 0) {
                int v7_9;
                if (!v1_2.changedInstance(p22)) {
                    v7_9 = 128;
                } else {
                    v7_9 = 256;
                }
                v6_0 |= v7_9;
            }
        } else {
            v6_0 |= 384;
        }
        if (((v6_0 & 651) == 130) && (v1_2.getSkipping())) {
            v1_2.skipToGroupEnd();
            androidx.compose.ui.Modifier v2_0 = p21;
        } else {
            if (v2_2 != null) {
                v5_1 = 0;
            }
            if ((p25 & 2) == 0) {
                v2_0 = p21;
            } else {
                v2_0 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(852023110, v6_0, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingCard (HostingCard.kt:29)");
            }
            androidx.compose.ui.node.ComposeUiNode$Companion v12_1 = com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCardShape;
            boolean v0_10 = com.yunke.helper.compose.theme.AppColors.a;
            boolean v0_13 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), com.yunke.helper.compose.theme.AppDimensions.a.l(), v12_1, 0, v0_10.U1(), v0_10.U1(), 4, 0), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v12_1), v12_1);
            v1_2.startReplaceableGroup(-261911715);
            if (v5_1 != 0) {
                v0_13 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v0_13, v5_1, v1_2, ((v6_0 << 3) & 112));
            }
            v1_2.endReplaceableGroup();
            v1_2.startReplaceableGroup(733328855);
            int v7_21 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v1_2, 0);
            v1_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v9_2 = ((androidx.compose.ui.unit.Density) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v10_2 = ((androidx.compose.ui.unit.LayoutDirection) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v12_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v13_0 = v12_0.getConstructor();
            boolean v0_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_13);
            if (v1_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_2.startReusableNode();
            if (!v1_2.getInserting()) {
                v1_2.useNode();
            } else {
                v1_2.createNode(v13_0);
            }
            v1_2.disableReusing();
            androidx.compose.runtime.Composer v13_1 = androidx.compose.runtime.Updater.constructor-impl(v1_2);
            androidx.compose.runtime.Updater.set-impl(v13_1, v7_21, v12_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v9_2, v12_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_2, v12_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v11_2, v12_0.getSetViewConfiguration());
            v1_2.enableReusing();
            v0_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_2)), v1_2, Integer.valueOf(0));
            v1_2.startReplaceableGroup(2058660585);
            p22.invoke(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE, v1_2, Integer.valueOf((((v6_0 >> 3) & 112) | 6)));
            v1_2.endReplaceableGroup();
            v1_2.endNode();
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        Integer v6_6 = v1_2.endRestartGroup();
        if (v6_6 != null) {
            v6_6.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt$HostingCard$2(v5_1, v2_0, p22, p24, p25));
            return;
        } else {
            return;
        }
    }

    private static final void HostingCardPreview(androidx.compose.runtime.Composer p7, int p8)
    {
        androidx.compose.runtime.Composer v4 = p7.startRestartGroup(-601199778);
        if ((p8 == 0) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-601199778, p8, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingCardPreview (HostingCard.kt:52)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, com.yunke.helper.ui.newMain.aiHosting.components.ComposableSingletons$HostingCardKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), v4, 384, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_4 = v4.endRestartGroup();
        if (v7_4 != null) {
            v7_4.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt$HostingCardPreview$1(p8));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$HostingCardPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCardPreview(p0, p1);
        return;
    }

    public static final androidx.compose.foundation.shape.RoundedCornerShape getHostingCardShape()
    {
        return com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCardShape;
    }

    public static final androidx.compose.foundation.shape.RoundedCornerShape getHostingInnerRowShape()
    {
        return com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingInnerRowShape;
    }
}
