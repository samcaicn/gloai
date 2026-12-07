package com.yunke.helper.ui.newMain.material.components;
public final class MaterialConfirmDialogKt {
    private static final androidx.compose.ui.graphics.Brush ConfirmButtonBrush;

    static MaterialConfirmDialogKt()
    {
        java.util.List v1_0 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt.ConfirmButtonBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v1_0.I1()), androidx.compose.ui.graphics.Color.box-impl(v1_0.H1())})), 0, 0, 0, 14, 0);
        return;
    }

    private static final void DialogButton-fWhpE4E(String p30, kotlin.jvm.functions.Function0 p31, androidx.compose.ui.graphics.Brush p32, long p33, boolean p35, androidx.compose.ui.Modifier p36, androidx.compose.runtime.Composer p37, int p38, int p39)
    {
        String v5_3;
        long v9_2 = p37.startRestartGroup(1976215215);
        if ((p39 & 1) == 0) {
            if ((p38 & 14) != 0) {
                v5_3 = p38;
            } else {
                String v5_7;
                if (!v9_2.changed(p30)) {
                    v5_7 = 2;
                } else {
                    v5_7 = 4;
                }
                v5_3 = (v5_7 | p38);
            }
        } else {
            v5_3 = (p38 | 6);
        }
        if ((p39 & 2) == 0) {
            if ((p38 & 112) == 0) {
                int v6_13;
                if (!v9_2.changedInstance(p31)) {
                    v6_13 = 16;
                } else {
                    v6_13 = 32;
                }
                v5_3 |= v6_13;
            }
        } else {
            v5_3 |= 48;
        }
        if ((p39 & 4) == 0) {
            if ((p38 & 896) == 0) {
                int v6_17;
                if (!v9_2.changed(p32)) {
                    v6_17 = 128;
                } else {
                    v6_17 = 256;
                }
                v5_3 |= v6_17;
            }
        } else {
            v5_3 |= 384;
        }
        if ((p39 & 8) == 0) {
            if ((p38 & 7168) == 0) {
                int v6_21;
                if (!v9_2.changed(p33)) {
                    v6_21 = 1024;
                } else {
                    v6_21 = 2048;
                }
                v5_3 |= v6_21;
            }
        } else {
            v5_3 |= 3072;
        }
        if ((p39 & 16) == 0) {
            if ((57344 & p38) == 0) {
                int v6_26;
                if (!v9_2.changed(p35)) {
                    v6_26 = 8192;
                } else {
                    v6_26 = 16384;
                }
                v5_3 |= v6_26;
            }
        } else {
            v5_3 |= 24576;
        }
        androidx.compose.ui.Modifier v7_8;
        int v6_27 = (p39 & 32);
        if (v6_27 == 0) {
            if ((458752 & p38) != 0) {
                v7_8 = p36;
            } else {
                androidx.compose.ui.platform.ViewConfiguration v8_9;
                v7_8 = p36;
                if (!v9_2.changed(p36)) {
                    v8_9 = 65536;
                } else {
                    v8_9 = 131072;
                }
                v5_3 |= v8_9;
            }
        } else {
            v5_3 |= 196608;
        }
        int v13_1 = v5_3;
        if (((374491 & v13_1) == 74898) && (v9_2.getSkipping())) {
            v9_2.skipToGroupEnd();
            int v26 = v9_2;
        } else {
            long v14_1;
            if (v6_27 == 0) {
                v14_1 = v7_8;
            } else {
                v14_1 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1976215215, v13_1, -1, "com.yunke.helper.ui.newMain.material.components.DialogButton (MaterialConfirmDialog.kt:123)");
            }
            boolean v1_0;
            androidx.compose.ui.Modifier v0_0;
            int v3_2;
            androidx.compose.ui.node.ComposeUiNode$Companion v10_1;
            androidx.compose.runtime.Composer v15_0 = androidx.compose.ui.Alignment.Companion.getCenter();
            androidx.compose.ui.Modifier v7_1 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14_1, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50));
            if (p32 == null) {
                v1_0 = 0;
                v10_1 = 1;
                v0_0 = v7_1;
                v3_2 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppColors.a.F1(), 0, 2, 0);
            } else {
                v1_0 = 0;
                v0_0 = v7_1;
                v10_1 = 1;
                v3_2 = androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.Modifier.Companion, p32, 0, 0, 6, 0);
            }
            int v3_5 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v0_3 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v0_0.then(v3_2), p31, v9_2, (v13_1 & 112)), v1_0, v3_5.C9(), v10_1, 0);
            v9_2.startReplaceableGroup(733328855);
            int v4_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v15_0, 0, v9_2, 6);
            v9_2.startReplaceableGroup(-1323940314);
            int v6_6 = ((androidx.compose.ui.unit.Density) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v7_5 = ((androidx.compose.ui.unit.LayoutDirection) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v8_6 = ((androidx.compose.ui.platform.ViewConfiguration) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v10_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v15_1 = v10_2.getConstructor();
            androidx.compose.ui.Modifier v0_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_3);
            if (v9_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_2.startReusableNode();
            if (!v9_2.getInserting()) {
                v9_2.useNode();
            } else {
                v9_2.createNode(v15_1);
            }
            int v6_8;
            v9_2.disableReusing();
            androidx.compose.runtime.Composer v15_2 = androidx.compose.runtime.Updater.constructor-impl(v9_2);
            androidx.compose.runtime.Updater.set-impl(v15_2, v4_5, v10_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_2, v6_6, v10_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_2, v7_5, v10_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_2, v8_6, v10_2.getSetViewConfiguration());
            v9_2.enableReusing();
            v0_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_2)), v9_2, Integer.valueOf(0));
            v9_2.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v0_7 = v3_5.E9();
            if (!p35) {
                v6_8 = 0;
            } else {
                v6_8 = androidx.compose.ui.text.font.FontWeight.Companion.getMedium();
            }
            v26 = v9_2;
            androidx.compose.ui.Modifier v0_8 = v14_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(p30, 0, p33, v0_7, 0, v6_8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26, (((v13_1 & 14) | 3072) | ((v13_1 >> 3) & 896)), 0, 131026);
            v26.endReplaceableGroup();
            v26.endNode();
            v26.endReplaceableGroup();
            v26.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v7_8 = v0_8;
        }
        androidx.compose.ui.node.ComposeUiNode$Companion v10_3 = v26.endRestartGroup();
        if (v10_3 != null) {
            v10_3.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt$DialogButton$2(p30, p31, p32, p33, p35, v7_8, p38, p39));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialConfirmDialog(boolean p16, String p17, kotlin.jvm.functions.Function0 p18, kotlin.jvm.functions.Function0 p19, String p20, String p21, kotlin.jvm.functions.Function0 p22, androidx.compose.runtime.Composer p23, int p24, int p25)
    {
        int v9_1;
        int v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "onDismiss");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "onConfirm");
        int v8_0 = p23.startRestartGroup(-262771482);
        if ((p25 & 1) == 0) {
            v9_1 = p16;
            if ((p24 & 14) != 0) {
                v2_0 = p24;
            } else {
                int v2_9;
                if (!v8_0.changed(p16)) {
                    v2_9 = 2;
                } else {
                    v2_9 = 4;
                }
                v2_0 = (v2_9 | p24);
            }
        } else {
            v2_0 = (p24 | 6);
            v9_1 = p16;
        }
        if ((p25 & 2) == 0) {
            if ((p24 & 112) == 0) {
                long v3_9;
                if (!v8_0.changed(p17)) {
                    v3_9 = 16;
                } else {
                    v3_9 = 32;
                }
                v2_0 |= v3_9;
            }
        } else {
            v2_0 |= 48;
        }
        if ((p25 & 4) == 0) {
            if ((p24 & 896) == 0) {
                long v3_13;
                if (!v8_0.changedInstance(p18)) {
                    v3_13 = 128;
                } else {
                    v3_13 = 256;
                }
                v2_0 |= v3_13;
            }
        } else {
            v2_0 |= 384;
        }
        if ((p25 & 8) == 0) {
            if ((p24 & 7168) == 0) {
                long v3_17;
                if (!v8_0.changedInstance(p19)) {
                    v3_17 = 1024;
                } else {
                    v3_17 = 2048;
                }
                v2_0 |= v3_17;
            }
        } else {
            v2_0 |= 3072;
        }
        kotlin.jvm.functions.Function0 v4_5;
        long v3_18 = (p25 & 16);
        if (v3_18 == 0) {
            if ((57344 & p24) != 0) {
                v4_5 = p20;
            } else {
                kotlin.jvm.functions.Function0 v5_7;
                v4_5 = p20;
                if (!v8_0.changed(p20)) {
                    v5_7 = 8192;
                } else {
                    v5_7 = 16384;
                }
                v2_0 |= v5_7;
            }
        } else {
            v2_0 |= 24576;
        }
        int v10_0;
        kotlin.jvm.functions.Function0 v5_8 = (p25 & 32);
        if (v5_8 == null) {
            if ((458752 & p24) != 0) {
                v10_0 = p21;
            } else {
                androidx.compose.ui.Alignment v12_3;
                v10_0 = p21;
                if (!v8_0.changed(p21)) {
                    v12_3 = 65536;
                } else {
                    v12_3 = 131072;
                }
                v2_0 |= v12_3;
            }
        } else {
            v2_0 |= 196608;
        }
        kotlin.jvm.functions.Function0 v13_1;
        androidx.compose.ui.Alignment v12_4 = (p25 & 64);
        if (v12_4 == null) {
            if ((3670016 & p24) != 0) {
                v13_1 = p22;
            } else {
                String v14_0;
                v13_1 = p22;
                if (!v8_0.changedInstance(p22)) {
                    v14_0 = 524288;
                } else {
                    v14_0 = 1048576;
                }
                v2_0 |= v14_0;
            }
        } else {
            v2_0 |= 1572864;
        }
        if (((2995931 & v2_0) == 599186) && (v8_0.getSkipping())) {
            v8_0.skipToGroupEnd();
            kotlin.jvm.functions.Function0 v5_0 = v4_5;
            String v6_0 = v10_0;
            kotlin.jvm.functions.Function0 v7_1 = v13_1;
        } else {
            long v3_0;
            if (v3_18 == 0) {
                v3_0 = v4_5;
            } else {
                v3_0 = "确定";
            }
            if (v5_8 != null) {
                v10_0 = "取消";
            }
            kotlin.jvm.functions.Function0 v4_1;
            if (v12_4 == null) {
                v4_1 = v13_1;
            } else {
                v4_1 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-262771482, v2_0, -1, "com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialog (MaterialConfirmDialog.kt:46)");
            }
            kotlin.jvm.functions.Function0 v5_3 = v3_0;
            long v3_1 = v10_0;
            String v14_4 = v3_1;
            kotlin.jvm.functions.Function0 v15_1 = v4_1;
            kotlin.jvm.functions.Function0 v13_2 = v5_3;
            com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlay-hYmLsZ8(v9_1, p18, 0, 0, androidx.compose.ui.Alignment.Companion.getCenter(), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v8_0, -856719714, 1, new com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt$MaterialConfirmDialog$1(p17, v2_0, v3_1, v4_1, v5_3, p19)), v8_0, ((1597440 | (v2_0 & 14)) | ((v2_0 >> 3) & 112)), 44);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v5_0 = v13_2;
            v6_0 = v14_4;
            v7_1 = v15_1;
        }
        int v10_2 = v8_0.endRestartGroup();
        if (v10_2 != 0) {
            v10_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt$MaterialConfirmDialog$2(p16, p17, p18, p19, v5_0, v6_0, v7_1, p24, p25));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$DialogButton-fWhpE4E(String p0, kotlin.jvm.functions.Function0 p1, androidx.compose.ui.graphics.Brush p2, long p3, boolean p5, androidx.compose.ui.Modifier p6, androidx.compose.runtime.Composer p7, int p8, int p9)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt.DialogButton-fWhpE4E(p0, p1, p2, p3, p5, p6, p7, p8, p9);
        return;
    }

    public static final synthetic androidx.compose.ui.graphics.Brush access$getConfirmButtonBrush$p()
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt.ConfirmButtonBrush;
    }
}
