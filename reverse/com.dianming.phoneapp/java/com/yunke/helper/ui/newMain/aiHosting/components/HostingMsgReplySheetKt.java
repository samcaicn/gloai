package com.yunke.helper.ui.newMain.aiHosting.components;
public final class HostingMsgReplySheetKt {
    private static final int MSG_REPLY_SHEET_TOP_RESERVE = 100;
    private static final androidx.compose.foundation.shape.RoundedCornerShape MsgReplySectionShape;
    private static final androidx.compose.ui.graphics.Brush MsgReplySectionTitleBrush;
    private static final androidx.compose.foundation.shape.RoundedCornerShape StepperShape;

    static HostingMsgReplySheetKt()
    {
        androidx.compose.foundation.shape.RoundedCornerShape v1_0 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.MsgReplySectionTitleBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v1_0.U()), androidx.compose.ui.graphics.Color.box-impl(v1_0.T())})), 0, 0, 0, 14, 0);
        androidx.compose.foundation.shape.RoundedCornerShape v0_2 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.StepperShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_2.n3());
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.MsgReplySectionShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_2.d3());
        return;
    }

    private static final void BadgeChip(String p17, boolean p18, kotlin.jvm.functions.Function0 p19, androidx.compose.runtime.Composer p20, int p21)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$BadgeChip$1$1 v4_0;
        String v0_0 = p17;
        androidx.compose.runtime.Composer v7 = p20.startRestartGroup(1216830054);
        if ((p21 & 14) != 0) {
            v4_0 = p21;
        } else {
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$BadgeChip$1$1 v4_4;
            if (!v7.changed(p17)) {
                v4_4 = 2;
            } else {
                v4_4 = 4;
            }
            v4_0 = (v4_4 | p21);
        }
        if ((p21 & 112) == 0) {
            int v5_4;
            if (!v7.changed(p18)) {
                v5_4 = 16;
            } else {
                v5_4 = 32;
            }
            v4_0 |= v5_4;
        }
        if ((p21 & 896) == 0) {
            int v5_7;
            if (!v7.changedInstance(p19)) {
                v5_7 = 128;
            } else {
                v5_7 = 256;
            }
            v4_0 |= v5_7;
        }
        if (((v4_0 & 731) == 146) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1216830054, v4_0, -1, "com.yunke.helper.ui.newMain.aiHosting.components.BadgeChip (HostingMsgReplySheet.kt:320)");
            }
            boolean v3_9 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.shape.RoundedCornerShape v6_2 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v3_9.X2());
            androidx.compose.ui.Modifier$Companion v11 = androidx.compose.ui.Modifier.Companion;
            int v5_13 = androidx.compose.ui.draw.ClipKt.clip(v11, v6_2);
            v7.startReplaceableGroup(733328855);
            int v8_7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v7, 0);
            v7.startReplaceableGroup(-1323940314);
            androidx.compose.foundation.layout.BoxScopeInstance v12_4 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v13_2 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v15 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_2 = v15.getConstructor();
            int v5_14 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_13);
            if (v7.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7.startReusableNode();
            if (!v7.getInserting()) {
                v7.useNode();
            } else {
                v7.createNode(v9_2);
            }
            v7.disableReusing();
            int v9_3 = androidx.compose.runtime.Updater.constructor-impl(v7);
            androidx.compose.runtime.Updater.set-impl(v9_3, v8_7, v15.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_3, v12_4, v15.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_3, v13_2, v15.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_3, v14_2, v15.getSetViewConfiguration());
            v7.enableReusing();
            v5_14.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(0));
            v7.startReplaceableGroup(2058660585);
            v0_0 = p17;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt.HostingGradientChip-3GLzNTs(p17, p18, p19, 0, v3_9.u2(), v3_9.W2(), v6_2, v7, (((221184 | (v4_0 & 14)) | (v4_0 & 112)) | (v4_0 & 896)), 8);
            v7.startReplaceableGroup(1154335912);
            if (p18) {
                androidx.compose.foundation.CanvasKt.Canvas(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.matchParentSize(v11), com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$BadgeChip$1$1.a, v7, 48);
            }
            v7.endReplaceableGroup();
            v7.endReplaceableGroup();
            v7.endNode();
            v7.endReplaceableGroup();
            v7.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v3_7 = v7.endRestartGroup();
        if (v3_7) {
            v3_7.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$BadgeChip$2(v0_0, p18, p19, p21));
            return;
        } else {
            return;
        }
    }

    private static final void HostingMsgReplySectionCard(String p12, String p13, boolean p14, kotlin.jvm.functions.Function2 p15, androidx.compose.runtime.Composer p16, int p17, int p18)
    {
        int v2_2;
        String v1_1 = p16.startRestartGroup(1407589146);
        if ((p18 & 1) == 0) {
            if ((p17 & 14) != 0) {
                v2_2 = p17;
            } else {
                int v2_1;
                if (!v1_1.changed(p12)) {
                    v2_1 = 2;
                } else {
                    v2_1 = 4;
                }
                v2_2 = (v2_1 | p17);
            }
        } else {
            v2_2 = (p17 | 6);
        }
        int v3_0 = (p18 & 2);
        if (v3_0 == 0) {
            if ((p17 & 112) == 0) {
                kotlin.jvm.functions.Function2 v4_2;
                if (!v1_1.changed(p13)) {
                    v4_2 = 16;
                } else {
                    v4_2 = 32;
                }
                v2_2 |= v4_2;
            }
        } else {
            v2_2 |= 48;
        }
        kotlin.jvm.functions.Function2 v4_3 = (p18 & 4);
        if (v4_3 == null) {
            if ((p17 & 896) == 0) {
                com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySectionCard$1 v6_2;
                if (!v1_1.changed(p14)) {
                    v6_2 = 128;
                } else {
                    v6_2 = 256;
                }
                v2_2 |= v6_2;
            }
        } else {
            v2_2 |= 384;
        }
        if ((p18 & 8) == 0) {
            if ((p17 & 7168) == 0) {
                com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySectionCard$1 v6_6;
                if (!v1_1.changedInstance(p15)) {
                    v6_6 = 1024;
                } else {
                    v6_6 = 2048;
                }
                v2_2 |= v6_6;
            }
        } else {
            v2_2 |= 3072;
        }
        int v8 = v2_2;
        if (((v8 & 5851) == 1170) && (v1_1.getSkipping())) {
            v1_1.skipToGroupEnd();
            int v2_6 = p13;
            int v3_1 = p14;
        } else {
            if (v3_0 != 0) {
                p13 = 0;
            }
            if (v4_3 != null) {
                p14 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1407589146, v8, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySectionCard (HostingMsgReplySheet.kt:247)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.MsgReplySectionShell(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v1_1, 150685371, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySectionCard$1(p15, v8, p14, p12, p13)), v1_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_1 = p14;
            v2_6 = p13;
        }
        boolean v13_6 = v1_1.endRestartGroup();
        if (v13_6) {
            v13_6.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySectionCard$2(p12, v2_6, v3_1, p15, p17, p18));
            return;
        } else {
            return;
        }
    }

    public static final void HostingMsgReplySheet(com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p16, kotlin.jvm.functions.Function0 p17, kotlin.jvm.functions.Function0 p18, kotlin.jvm.functions.Function0 p19, kotlin.jvm.functions.Function1 p20, kotlin.jvm.functions.Function1 p21, kotlin.jvm.functions.Function1 p22, kotlin.jvm.functions.Function1 p23, kotlin.jvm.functions.Function1 p24, kotlin.jvm.functions.Function0 p25, androidx.compose.runtime.Composer p26, int p27)
    {
        kotlin.jvm.functions.Function1 v11_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "onDismiss");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "onToggleSingle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "onToggleGroup");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "onToggleGroupMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "onToggleReceive");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "onSelectChatSplit");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "onAdjustContextCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "onAdjustInterval");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onConfirm");
        androidx.compose.runtime.ScopeUpdateScope v13_1 = p26.startRestartGroup(1923576143);
        if ((p27 & 14) != 0) {
            v11_0 = p27;
        } else {
            kotlin.jvm.functions.Function1 v11_6;
            if (!v13_1.changed(p16)) {
                v11_6 = 2;
            } else {
                v11_6 = 4;
            }
            v11_0 = (v11_6 | p27);
        }
        if ((p27 & 112) == 0) {
            int v14_17;
            if (!v13_1.changedInstance(p17)) {
                v14_17 = 16;
            } else {
                v14_17 = 32;
            }
            v11_0 |= v14_17;
        }
        if ((p27 & 896) == 0) {
            int v14_20;
            if (!v13_1.changedInstance(p18)) {
                v14_20 = 128;
            } else {
                v14_20 = 256;
            }
            v11_0 |= v14_20;
        }
        if ((p27 & 7168) == 0) {
            int v14_23;
            if (!v13_1.changedInstance(p19)) {
                v14_23 = 1024;
            } else {
                v14_23 = 2048;
            }
            v11_0 |= v14_23;
        }
        if ((57344 & p27) == 0) {
            int v14_27;
            if (!v13_1.changedInstance(p20)) {
                v14_27 = 8192;
            } else {
                v14_27 = 16384;
            }
            v11_0 |= v14_27;
        }
        if ((458752 & p27) == 0) {
            int v14_31;
            if (!v13_1.changedInstance(p21)) {
                v14_31 = 65536;
            } else {
                v14_31 = 131072;
            }
            v11_0 |= v14_31;
        }
        if ((3670016 & p27) == 0) {
            int v14_35;
            if (!v13_1.changedInstance(p22)) {
                v14_35 = 524288;
            } else {
                v14_35 = 1048576;
            }
            v11_0 |= v14_35;
        }
        if ((29360128 & p27) == 0) {
            int v14_0;
            if (!v13_1.changedInstance(p23)) {
                v14_0 = 4194304;
            } else {
                v14_0 = 8388608;
            }
            v11_0 |= v14_0;
        }
        if ((234881024 & p27) == 0) {
            int v14_4;
            if (!v13_1.changedInstance(p24)) {
                v14_4 = 33554432;
            } else {
                v14_4 = 67108864;
            }
            v11_0 |= v14_4;
        }
        if ((1879048192 & p27) == 0) {
            int v14_8;
            if (!v13_1.changedInstance(p25)) {
                v14_8 = 268435456;
            } else {
                v14_8 = 536870912;
            }
            v11_0 |= v14_8;
        }
        if (((1533916891 & v11_0) == 306783378) && (v13_1.getSkipping())) {
            v13_1.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v5_0 = v13_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1923576143, v11_0, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheet (HostingMsgReplySheet.kt:55)");
            }
            int v15_2;
            if (p16 == null) {
                v15_2 = 0;
            } else {
                v15_2 = 1;
            }
            int v3_3 = v11_0;
            v5_0 = v13_1;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt.HostingOverlay(v15_2, p17, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v13_1, -556737770, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1(p16, p17, v3_3, p25, p18, p19, p20, p22, p21, p23, p24)), v5_0, ((v3_3 & 112) | 24576), 12);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v13_0 = v5_0.endRestartGroup();
        if (v13_0 != null) {
            v13_0.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$2(p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p27));
            return;
        } else {
            return;
        }
    }

    private static final void HostingMsgReplySheetMotoPreview(androidx.compose.runtime.Composer p30, int p31)
    {
        androidx.compose.runtime.Composer v12 = p30.startRestartGroup(-1266955457);
        if ((p31 == 0) && (v12.getSkipping())) {
            v12.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1266955457, p31, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetMotoPreview (HostingMsgReplySheet.kt:491)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetMotoPreview$10 v2_2 = new com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState;
            v2_2("wechat", 1, 1, 1, 1, 1, 0, 0, 1, 1, 1, 0, 0, 1, 0, 1000);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.HostingMsgReplySheet(v2_2, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetMotoPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetMotoPreview$2.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetMotoPreview$3.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetMotoPreview$4.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetMotoPreview$5.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetMotoPreview$6.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetMotoPreview$7.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetMotoPreview$8.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetMotoPreview$9.a, v12, 920350134);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_2 = v12.endRestartGroup();
        if (v1_2 != null) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetMotoPreview$10(p31));
            return;
        } else {
            return;
        }
    }

    private static final void HostingMsgReplySheetPreview(androidx.compose.runtime.Composer p30, int p31)
    {
        androidx.compose.runtime.Composer v12 = p30.startRestartGroup(-1374530148);
        if ((p31 == 0) && (v12.getSkipping())) {
            v12.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1374530148, p31, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetPreview (HostingMsgReplySheet.kt:455)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetPreview$10 v2_2 = new com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState;
            v2_2("wechat", 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 0, 1, 10, 1000);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.HostingMsgReplySheet(v2_2, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetPreview$2.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetPreview$3.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetPreview$4.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetPreview$5.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetPreview$6.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetPreview$7.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetPreview$8.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetPreview$9.a, v12, 920350134);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_2 = v12.endRestartGroup();
        if (v1_2 != null) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheetPreview$10(p31));
            return;
        } else {
            return;
        }
    }

    private static final void MsgReplySectionShell(kotlin.jvm.functions.Function2 p18, androidx.compose.runtime.Composer p19, int p20)
    {
        int v4_2;
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$MsgReplySectionShell$2 v3_3 = p19.startRestartGroup(-1996637804);
        if ((p20 & 14) != 0) {
            v4_2 = p20;
        } else {
            int v4_1;
            if (!v3_3.changedInstance(p18)) {
                v4_1 = 2;
            } else {
                v4_1 = 4;
            }
            v4_2 = (v4_1 | p20);
        }
        if (((v4_2 & 11) == 2) && (v3_3.getSkipping())) {
            v3_3.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1996637804, v4_2, -1, "com.yunke.helper.ui.newMain.aiHosting.components.MsgReplySectionShell (HostingMsgReplySheet.kt:221)");
            }
            androidx.compose.ui.node.ComposeUiNode$Companion v10_0 = com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.MsgReplySectionShape;
            boolean v2_8 = com.yunke.helper.compose.theme.AppColors.a;
            boolean v2_11 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), com.yunke.helper.compose.theme.AppDimensions.a.l(), v10_0, 0, v2_8.U1(), v2_8.U1(), 4, 0), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v10_0), v10_0);
            v3_3.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v5_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v3_3, 0);
            v3_3.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v7_4 = ((androidx.compose.ui.unit.Density) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v8_3 = ((androidx.compose.ui.unit.LayoutDirection) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v9_3 = ((androidx.compose.ui.platform.ViewConfiguration) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v10_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v11_1 = v10_1.getConstructor();
            boolean v2_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_11);
            if (v3_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_3.startReusableNode();
            if (!v3_3.getInserting()) {
                v3_3.useNode();
            } else {
                v3_3.createNode(v11_1);
            }
            v3_3.disableReusing();
            androidx.compose.runtime.Composer v11_2 = androidx.compose.runtime.Updater.constructor-impl(v3_3);
            androidx.compose.runtime.Updater.set-impl(v11_2, v5_14, v10_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_2, v7_4, v10_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_2, v8_3, v10_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_2, v9_3, v10_1.getSetViewConfiguration());
            v3_3.enableReusing();
            v2_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_3)), v3_3, Integer.valueOf(0));
            v3_3.startReplaceableGroup(2058660585);
            p18.invoke(v3_3, Integer.valueOf((v4_2 & 14)));
            v3_3.endReplaceableGroup();
            v3_3.endNode();
            v3_3.endReplaceableGroup();
            v3_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_4 = v3_3.endRestartGroup();
        if (v2_4) {
            v2_4.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$MsgReplySectionShell$2(p18, p20));
            return;
        } else {
            return;
        }
    }

    private static final void PillFlowRow(kotlin.jvm.functions.Function2 p12, androidx.compose.runtime.Composer p13, int p14)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$PillFlowRow$1 v13_2;
        androidx.compose.runtime.Composer v9 = p13.startRestartGroup(-1155356783);
        if ((p14 & 14) != 0) {
            v13_2 = p14;
        } else {
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$PillFlowRow$1 v13_1;
            if (!v9.changedInstance(p12)) {
                v13_1 = 2;
            } else {
                v13_1 = 4;
            }
            v13_2 = (v13_1 | p14);
        }
        if (((v13_2 & 11) == 2) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
            kotlin.jvm.functions.Function2 v8 = p12;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1155356783, v13_2, -1, "com.yunke.helper.ui.newMain.aiHosting.components.PillFlowRow (HostingMsgReplySheet.kt:304)");
            }
            int v0_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            v8 = p12;
            com.google.accompanist.flowlayout.FlowKt.FlowRow-07r0xoM(0, 0, 0, v0_1.U2(), 0, v0_1.V2(), 0, p12, v9, (((v13_2 << 21) & 29360128) | 199680), 87);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v12_2 = v9.endRestartGroup();
        if (v12_2 != null) {
            v12_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$PillFlowRow$1(v8, p14));
            return;
        } else {
            return;
        }
    }

    private static final void StepButton(String p42, kotlin.jvm.functions.Function0 p43, androidx.compose.runtime.Composer p44, int p45)
    {
        long v4_2;
        kotlin.jvm.functions.Function0 v3_2 = p44.startRestartGroup(-767450899);
        if ((p45 & 14) != 0) {
            v4_2 = p45;
        } else {
            long v4_1;
            if (!v3_2.changed(p42)) {
                v4_1 = 2;
            } else {
                v4_1 = 4;
            }
            v4_2 = (p45 | v4_1);
        }
        if ((p45 & 112) == 0) {
            long v5_8;
            if (!v3_2.changedInstance(p43)) {
                v5_8 = 16;
            } else {
                v5_8 = 32;
            }
            v4_2 |= v5_8;
        }
        if (((v4_2 & 91) == 18) && (v3_2.getSkipping())) {
            v3_2.skipToGroupEnd();
            kotlin.jvm.functions.Function0 v21 = v3_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-767450899, v4_2, -1, "com.yunke.helper.ui.newMain.aiHosting.components.StepButton (HostingMsgReplySheet.kt:388)");
            }
            v3_2.startReplaceableGroup(-492369756);
            long v2_9 = v3_2.rememberedValue();
            if (v2_9 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v3_2.updateRememberedValue(p43);
                v2_9 = p43;
            }
            v3_2.endReplaceableGroup();
            long v2_10 = ((kotlin.jvm.functions.Function0) v2_9);
            long v5_16 = androidx.compose.ui.Alignment.Companion.getCenter();
            androidx.compose.ui.text.font.FontWeight v7_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v8_2 = com.yunke.helper.compose.theme.AppColors.a;
            long v2_12 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(androidx.compose.ui.Modifier.Companion, v7_2.l3()), v8_2.V(), com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.StepperShape), v2_10, v3_2, 48), 0, v7_2.k3(), 1, 0);
            v3_2.startReplaceableGroup(733328855);
            long v5_17 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_16, 0, v3_2, 6);
            v3_2.startReplaceableGroup(-1323940314);
            int v6_13 = ((androidx.compose.ui.unit.Density) v3_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.text.TextStyle v10_7 = ((androidx.compose.ui.unit.LayoutDirection) v3_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_6 = ((androidx.compose.ui.platform.ViewConfiguration) v3_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v13_2 = v12_1.getConstructor();
            long v2_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_12);
            if (v3_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_2.startReusableNode();
            if (!v3_2.getInserting()) {
                v3_2.useNode();
            } else {
                v3_2.createNode(v13_2);
            }
            v3_2.disableReusing();
            long v13_0 = androidx.compose.runtime.Updater.constructor-impl(v3_2);
            androidx.compose.runtime.Updater.set-impl(v13_0, v5_17, v12_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_0, v6_13, v12_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_0, v10_7, v12_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_0, v11_6, v12_1.getSetViewConfiguration());
            v3_2.enableReusing();
            v2_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_2)), v3_2, Integer.valueOf(0));
            v3_2.startReplaceableGroup(2058660585);
            v21 = v3_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(p42, 0, v8_2.O3(), v7_2.p3(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v21, ((v4_2 & 14) | 200064), 0, 65490);
            v21.endReplaceableGroup();
            v21.endNode();
            v21.endReplaceableGroup();
            v21.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_3 = v21.endRestartGroup();
        if (v1_3) {
            v1_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$StepButton$2(p42, p43, p45));
            return;
        } else {
            return;
        }
    }

    private static final void StepSlot(int p58, androidx.compose.ui.Modifier p59, androidx.compose.runtime.Composer p60, int p61, int p62)
    {
        int v5_0;
        boolean v4_4 = p60.startRestartGroup(1837055906);
        if ((p62 & 1) == 0) {
            if ((p61 & 14) != 0) {
                v5_0 = p61;
            } else {
                int v5_2;
                if (!v4_4.changed(p58)) {
                    v5_2 = 2;
                } else {
                    v5_2 = 4;
                }
                v5_0 = (v5_2 | p61);
            }
        } else {
            v5_0 = (p61 | 6);
        }
        kotlin.jvm.functions.Function3 v7_1;
        long v6_1 = (p62 & 2);
        if (v6_1 == 0) {
            if ((p61 & 112) != 0) {
                v7_1 = p59;
            } else {
                long v8_5;
                v7_1 = p59;
                if (!v4_4.changed(p59)) {
                    v8_5 = 16;
                } else {
                    v8_5 = 32;
                }
                v5_0 |= v8_5;
            }
        } else {
            v5_0 |= 48;
        }
        if (((v5_0 & 91) == 18) && (v4_4.getSkipping())) {
            v4_4.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v25 = v4_4;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$StepSlot$2 v3_8 = v7_1;
        } else {
            int v5_8;
            if (v6_1 == 0) {
                v5_8 = v7_1;
            } else {
                v5_8 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1837055906, p61, -1, "com.yunke.helper.ui.newMain.aiHosting.components.StepSlot (HostingMsgReplySheet.kt:414)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$StepSlot$2 v3_11 = androidx.compose.ui.Alignment.Companion.getCenter();
            long v6_4 = com.yunke.helper.compose.theme.AppColors.a;
            long v8_7 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function3 v7_5 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU(v5_8, v6_4.V(), com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.StepperShape), 0, v8_7.o3(), 1, 0);
            v4_4.startReplaceableGroup(733328855);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$StepSlot$2 v3_12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_11, 0, v4_4, 6);
            v4_4.startReplaceableGroup(-1323940314);
            int v10_8 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.text.font.FontWeight v11_5 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_4 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v13_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v14_1 = v13_1.getConstructor();
            kotlin.jvm.functions.Function3 v7_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_5);
            if (v4_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_4.startReusableNode();
            if (!v4_4.getInserting()) {
                v4_4.useNode();
            } else {
                v4_4.createNode(v14_1);
            }
            v4_4.disableReusing();
            androidx.compose.runtime.Composer v14_0 = androidx.compose.runtime.Updater.constructor-impl(v4_4);
            androidx.compose.runtime.Updater.set-impl(v14_0, v3_12, v13_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_0, v10_8, v13_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_0, v11_5, v13_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_0, v12_4, v13_1.getSetViewConfiguration());
            v4_4.enableReusing();
            v7_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(0));
            v4_4.startReplaceableGroup(2058660585);
            v25 = v4_4;
            boolean v4_0 = String.valueOf(p58);
            long v6_0 = v6_4.O3();
            int v10_1 = v8_7.q3();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$StepSlot$2 v3_7 = androidx.compose.ui.text.font.FontWeight.Companion.getMedium();
            androidx.compose.ui.text.TextStyle v24 = new androidx.compose.ui.text.TextStyle;
            v24(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
            v3_8 = v5_8;
            androidx.compose.material3.TextKt.Text--4IGK_g(v4_0, 0, v6_0, v10_1, 0, v3_7, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24, v25, 200064, 0, 65490);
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
            v4_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$StepSlot$2(p58, v3_8, p61, p62));
            return;
        } else {
            return;
        }
    }

    private static final void StepperRow(int p11, kotlin.jvm.functions.Function0 p12, kotlin.jvm.functions.Function0 p13, androidx.compose.runtime.Composer p14, int p15)
    {
        String v1_1;
        androidx.compose.runtime.ScopeUpdateScope v14_2 = p14.startRestartGroup(1446658672);
        if ((p15 & 14) != 0) {
            v1_1 = p15;
        } else {
            String v1_0;
            if (!v14_2.changed(p11)) {
                v1_0 = 2;
            } else {
                v1_0 = 4;
            }
            v1_1 = (v1_0 | p15);
        }
        if ((p15 & 112) == 0) {
            int v2_4;
            if (!v14_2.changedInstance(p12)) {
                v2_4 = 16;
            } else {
                v2_4 = 32;
            }
            v1_1 |= v2_4;
        }
        if ((p15 & 896) == 0) {
            int v2_7;
            if (!v14_2.changedInstance(p13)) {
                v2_7 = 128;
            } else {
                v2_7 = 256;
            }
            v1_1 |= v2_7;
        }
        if (((v1_1 & 731) == 146) && (v14_2.getSkipping())) {
            v14_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1446658672, v1_1, -1, "com.yunke.helper.ui.newMain.aiHosting.components.StepperRow (HostingMsgReplySheet.kt:370)");
            }
            boolean v0_17 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.m3());
            androidx.compose.ui.Modifier$Companion v3_2 = androidx.compose.ui.Modifier.Companion;
            int v2_15 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_2, 0, 1, 0);
            v14_2.startReplaceableGroup(693286680);
            boolean v0_18 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v0_17, androidx.compose.ui.Alignment.Companion.getTop(), v14_2, 6);
            v14_2.startReplaceableGroup(-1323940314);
            int v4_10 = ((androidx.compose.ui.unit.Density) v14_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v5_4 = ((androidx.compose.ui.unit.LayoutDirection) v14_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_3 = ((androidx.compose.ui.platform.ViewConfiguration) v14_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v7_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_1 = v7_1.getConstructor();
            int v2_16 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_15);
            if (v14_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v14_2.startReusableNode();
            if (!v14_2.getInserting()) {
                v14_2.useNode();
            } else {
                v14_2.createNode(v9_1);
            }
            v14_2.disableReusing();
            int v9_2 = androidx.compose.runtime.Updater.constructor-impl(v14_2);
            androidx.compose.runtime.Updater.set-impl(v9_2, v0_18, v7_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_2, v4_10, v7_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_2, v5_4, v7_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_2, v6_3, v7_1.getSetViewConfiguration());
            v14_2.enableReusing();
            v2_16.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14_2)), v14_2, Integer.valueOf(0));
            v14_2.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.StepButton("-", p12, v14_2, ((v1_1 & 112) | 6));
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.StepSlot(p11, androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v3_2, 1065353216, 0, 2, 0), v14_2, (v1_1 & 14), 0);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.StepButton("+", p13, v14_2, (((v1_1 >> 3) & 112) | 6));
            v14_2.endReplaceableGroup();
            v14_2.endNode();
            v14_2.endReplaceableGroup();
            v14_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v14_1 = v14_2.endRestartGroup();
        if (v14_1 != null) {
            v14_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$StepperRow$2(p11, p12, p13, p15));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$BadgeChip(String p0, boolean p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.BadgeChip(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$HostingMsgReplySectionCard(String p0, String p1, boolean p2, kotlin.jvm.functions.Function2 p3, androidx.compose.runtime.Composer p4, int p5, int p6)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.HostingMsgReplySectionCard(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$HostingMsgReplySheetMotoPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.HostingMsgReplySheetMotoPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingMsgReplySheetPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.HostingMsgReplySheetPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MsgReplySectionShell(kotlin.jvm.functions.Function2 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.MsgReplySectionShell(p0, p1, p2);
        return;
    }

    public static final synthetic void access$PillFlowRow(kotlin.jvm.functions.Function2 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.PillFlowRow(p0, p1, p2);
        return;
    }

    public static final synthetic void access$StepButton(String p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.StepButton(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$StepSlot(int p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.StepSlot(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$StepperRow(int p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.StepperRow(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic androidx.compose.ui.graphics.Brush access$getMsgReplySectionTitleBrush$p()
    {
        return com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.MsgReplySectionTitleBrush;
    }
}
