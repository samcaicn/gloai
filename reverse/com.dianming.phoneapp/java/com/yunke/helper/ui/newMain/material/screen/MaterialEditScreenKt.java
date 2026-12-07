package com.yunke.helper.ui.newMain.material.screen;
public final class MaterialEditScreenKt {
    private static final androidx.compose.ui.graphics.Brush MaterialEditGradient;

    static MaterialEditScreenKt()
    {
        java.util.List v1_0 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditGradient = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v1_0.K1()), androidx.compose.ui.graphics.Color.box-impl(v1_0.J1())})), 0, 0, 0, 14, 0);
        return;
    }

    private static final void EditTextField(String p40, kotlin.jvm.functions.Function1 p41, String p42, boolean p43, androidx.compose.runtime.Composer p44, int p45, int p46)
    {
        androidx.compose.runtime.ScopeUpdateScope v5_0;
        int v4_3 = p44.startRestartGroup(641849358);
        if ((p46 & 1) == 0) {
            if ((p45 & 14) != 0) {
                v5_0 = p45;
            } else {
                androidx.compose.runtime.ScopeUpdateScope v5_4;
                if (!v4_3.changed(p40)) {
                    v5_4 = 2;
                } else {
                    v5_4 = 4;
                }
                v5_0 = (v5_4 | p45);
            }
        } else {
            v5_0 = (p45 | 6);
        }
        if ((p46 & 2) == 0) {
            if ((p45 & 112) == 0) {
                int v7_4;
                if (!v4_3.changedInstance(p41)) {
                    v7_4 = 16;
                } else {
                    v7_4 = 32;
                }
                v5_0 |= v7_4;
            }
        } else {
            v5_0 |= 48;
        }
        if ((p46 & 4) == 0) {
            if ((p45 & 896) == 0) {
                int v7_8;
                if (!v4_3.changed(p42)) {
                    v7_8 = 128;
                } else {
                    v7_8 = 256;
                }
                v5_0 |= v7_8;
            }
        } else {
            v5_0 |= 384;
        }
        int v8_1;
        int v7_9 = (p46 & 8);
        if (v7_9 == 0) {
            if ((p45 & 7168) != 0) {
                v8_1 = p43;
            } else {
                int v9_3;
                v8_1 = p43;
                if (!v4_3.changed(p43)) {
                    v9_3 = 1024;
                } else {
                    v9_3 = 2048;
                }
                v5_0 |= v9_3;
            }
        } else {
            v5_0 |= 3072;
        }
        if (((v5_0 & 5851) == 1170) && (v4_3.getSkipping())) {
            v4_3.skipToGroupEnd();
            int v16_1 = v4_3;
        } else {
            if (v7_9 != 0) {
                v8_1 = 1;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(641849358, v5_0, -1, "com.yunke.helper.ui.newMain.material.screen.EditTextField (MaterialEditScreen.kt:660)");
            }
            int v10_2;
            int v3_8 = com.yunke.helper.compose.theme.AppColors.a;
            int v7_0 = androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(((androidx.compose.ui.text.TextStyle) v4_3.consume(androidx.compose.material3.TextKt.getLocalTextStyle())), v3_8.N1(), com.yunke.helper.compose.theme.AppDimensions.a.ea(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932156, 0);
            androidx.compose.ui.graphics.SolidColor v14_1 = new androidx.compose.ui.graphics.SolidColor(v3_8.I0(), 0);
            int v10_1 = androidx.compose.ui.text.input.ImeAction.Companion;
            if (v8_1 == 0) {
                v10_2 = v10_1.getDefault-eUduSuo();
            } else {
                v10_2 = v10_1.getNext-eUduSuo();
            }
            v16_1 = v4_3;
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(p40, p41, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, 0, v7_0, new androidx.compose.foundation.text.KeyboardOptions(0, 0, 0, v10_2, 7, 0), 0, v8_1, 0, 0, 0, 0, 0, v14_1, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4_3, 547949080, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$EditTextField$1(p40, v7_0, p42, v5_0)), v16_1, ((((v5_0 & 14) | 384) | (v5_0 & 112)) | ((v5_0 << 15) & 234881024)), 221184, 16024);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v4_1 = v8_1;
        int v7_2 = v16_1.endRestartGroup();
        if (v7_2 != 0) {
            v7_2.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$EditTextField$2(p40, p41, p42, v4_1, p45, p46));
            return;
        } else {
            return;
        }
    }

    private static final void FormCard(int p32, String p33, androidx.compose.ui.Modifier p34, kotlin.jvm.functions.Function3 p35, androidx.compose.runtime.Composer p36, int p37, int p38)
    {
        String v2_1;
        androidx.compose.runtime.Composer v13_1 = p36.startRestartGroup(1171773250);
        if ((p38 & 1) == 0) {
            if ((p37 & 14) != 0) {
                v2_1 = p37;
            } else {
                String v2_3;
                if (!v13_1.changed(p32)) {
                    v2_3 = 2;
                } else {
                    v2_3 = 4;
                }
                v2_1 = (v2_3 | p37);
            }
        } else {
            v2_1 = (p37 | 6);
        }
        if ((p38 & 2) == 0) {
            if ((p37 & 112) == 0) {
                int v7_3;
                if (!v13_1.changed(p33)) {
                    v7_3 = 16;
                } else {
                    v7_3 = 32;
                }
                v2_1 |= v7_3;
            }
        } else {
            v2_1 |= 48;
        }
        long v8_12;
        int v7_5 = (p38 & 4);
        if (v7_5 == 0) {
            if ((p37 & 896) != 0) {
                v8_12 = p34;
            } else {
                int v9_9;
                v8_12 = p34;
                if (!v13_1.changed(p34)) {
                    v9_9 = 128;
                } else {
                    v9_9 = 256;
                }
                v2_1 |= v9_9;
            }
        } else {
            v2_1 |= 384;
        }
        if ((p38 & 8) == 0) {
            if ((p37 & 7168) == 0) {
                int v9_13;
                if (!v13_1.changedInstance(p35)) {
                    v9_13 = 1024;
                } else {
                    v9_13 = 2048;
                }
                v2_1 |= v9_13;
            }
        } else {
            v2_1 |= 3072;
        }
        if (((v2_1 & 5851) == 1170) && (v13_1.getSkipping())) {
            v13_1.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v3_8 = v8_12;
        } else {
            int v7_7;
            if (v7_5 == 0) {
                v7_7 = v8_12;
            } else {
                v7_7 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1171773250, v2_1, -1, "com.yunke.helper.ui.newMain.material.screen.FormCard (MaterialEditScreen.kt:624)");
            }
            com.yunke.helper.compose.theme.AppDimensions v31 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v0_0 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v7_7, 0, 1, 0), v31.W9(), 0, 2, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v31.Y9())), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), v31.X9());
            v13_1.startReplaceableGroup(-483455358);
            androidx.compose.runtime.ScopeUpdateScope v3_1 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v9_0 = androidx.compose.ui.Alignment.Companion;
            long v8_1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v3_1.getTop(), v9_0.getStart(), v13_1, 0);
            v13_1.startReplaceableGroup(-1323940314);
            int v12_2 = ((androidx.compose.ui.unit.Density) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_2 = ((androidx.compose.ui.unit.LayoutDirection) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v15_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.ScopeUpdateScope v16_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_1 = v16_0.getConstructor();
            boolean v0_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_0);
            if (v13_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_1.startReusableNode();
            if (!v13_1.getInserting()) {
                v13_1.useNode();
            } else {
                v13_1.createNode(v11_1);
            }
            v13_1.disableReusing();
            int v11_2 = androidx.compose.runtime.Updater.constructor-impl(v13_1);
            androidx.compose.runtime.Updater.set-impl(v11_2, v8_1, v16_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_2, v12_2, v16_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_2, v14_2, v16_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_2, v15_2, v16_0.getSetViewConfiguration());
            v13_1.enableReusing();
            v0_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_1)), v13_1, Integer.valueOf(0));
            v13_1.startReplaceableGroup(2058660585);
            int v9_1 = v9_0.getCenterVertically();
            v13_1.startReplaceableGroup(693286680);
            long v10_5 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.runtime.ScopeUpdateScope v3_3 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v3_1.getStart(), v9_1, v13_1, 48);
            v13_1.startReplaceableGroup(-1323940314);
            int v9_5 = ((androidx.compose.ui.unit.Density) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_6 = ((androidx.compose.ui.unit.LayoutDirection) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_5 = ((androidx.compose.ui.platform.ViewConfiguration) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_3 = v16_0.getConstructor();
            long v15_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_5);
            if (v13_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_1.startReusableNode();
            if (!v13_1.getInserting()) {
                v13_1.useNode();
            } else {
                v13_1.createNode(v14_3);
            }
            v13_1.disableReusing();
            int v14_4 = androidx.compose.runtime.Updater.constructor-impl(v13_1);
            androidx.compose.runtime.Updater.set-impl(v14_4, v3_3, v16_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_4, v9_5, v16_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_4, v11_6, v16_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_4, v12_5, v16_0.getSetViewConfiguration());
            v13_1.enableReusing();
            v15_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_1)), v13_1, Integer.valueOf(0));
            v13_1.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ScopeUpdateScope v34_3 = v7_7;
            boolean v0_12 = v10_5;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p32, v13_1, (v2_1 & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v10_5, v31.ga()), 0, 0, 0, 0, v13_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_12, v31.ha()), v13_1, 6);
            androidx.compose.runtime.Composer v27_1 = v13_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(p33, 0, com.yunke.helper.compose.theme.AppColors.a.A3(), v31.ia(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_1, (((v2_1 >> 3) & 14) | 200064), 0, 131026);
            v13_1 = v27_1;
            v13_1.endReplaceableGroup();
            v13_1.endNode();
            v13_1.endReplaceableGroup();
            v13_1.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_12, v31.fa()), v13_1, 6);
            p35.invoke(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v13_1, Integer.valueOf((((v2_1 >> 6) & 112) | 6)));
            v13_1.endReplaceableGroup();
            v13_1.endNode();
            v13_1.endReplaceableGroup();
            v13_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_8 = v34_3;
        }
        int v7_6 = v13_1.endRestartGroup();
        if (v7_6 != 0) {
            v7_6.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$FormCard$2(p32, p33, v3_8, p35, p37, p38));
            return;
        } else {
            return;
        }
    }

    private static final void GroupField(String p34, kotlin.jvm.functions.Function0 p35, androidx.compose.runtime.Composer p36, int p37)
    {
        androidx.compose.ui.graphics.painter.Painter v4_5;
        androidx.compose.runtime.Composer v11_2 = p36.startRestartGroup(217942690);
        if ((p37 & 14) != 0) {
            v4_5 = p37;
        } else {
            androidx.compose.ui.graphics.painter.Painter v4_2;
            if (!v11_2.changed(p34)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_5 = (v4_2 | p37);
        }
        if ((p37 & 112) == 0) {
            int v5_5;
            if (!v11_2.changedInstance(p35)) {
                v5_5 = 16;
            } else {
                v5_5 = 32;
            }
            v4_5 |= v5_5;
        }
        if (((v4_5 & 91) == 18) && (v11_2.getSkipping())) {
            v11_2.skipToGroupEnd();
            androidx.compose.runtime.Composer v25 = v11_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(217942690, v4_5, -1, "com.yunke.helper.ui.newMain.material.screen.GroupField (MaterialEditScreen.kt:710)");
            }
            boolean v3_13 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            int v5_10 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v29 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v6_8 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.graphics.painter.Painter v4_15 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v5_10, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v29.da())), v6_8.L1(), 0, 2, 0), p35, v11_2, (v4_5 & 112)), v29.ba(), v29.ca());
            v11_2.startReplaceableGroup(693286680);
            boolean v3_14 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v3_13, v11_2, 48);
            v11_2.startReplaceableGroup(-1323940314);
            int v7_14 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_9 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_4 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_5 = v10_2.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v4_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_15);
            if (v11_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_2.startReusableNode();
            if (!v11_2.getInserting()) {
                v11_2.useNode();
            } else {
                v11_2.createNode(v12_5);
            }
            androidx.compose.ui.graphics.painter.Painter v4_4;
            v11_2.disableReusing();
            int v12_0 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
            androidx.compose.runtime.Updater.set-impl(v12_0, v3_14, v10_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_0, v7_14, v10_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_0, v8_9, v10_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_0, v9_4, v10_2.getSetViewConfiguration());
            v11_2.enableReusing();
            v4_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(0));
            v11_2.startReplaceableGroup(2058660585);
            if (p34.length() != 0) {
                v4_4 = p34;
            } else {
                v4_4 = "请选择分组";
            }
            int v12_1;
            int v8_1 = v29.ea();
            if (p34.length() != 0) {
                v12_1 = v6_8.N1();
            } else {
                v12_1 = v6_8.M1();
            }
            v25 = v11_2;
            androidx.compose.ui.Modifier$Companion v31 = v5_10;
            androidx.compose.material3.TextKt.Text--4IGK_g(v4_4, 0, v12_1, v8_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v25, 3072, 3072, 122866);
            androidx.compose.runtime.Composer v11_1 = v25;
            androidx.compose.ui.Modifier v6_2 = v31;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v6_2, 1065353216, 0, 2, 0), v11_1, 0);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231621, v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v6_2, v29.aa()), 0, 0, 0, 0, v11_1, 440, 120);
            v25.endReplaceableGroup();
            v25.endNode();
            v25.endReplaceableGroup();
            v25.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v3_10 = v25.endRestartGroup();
        if (v3_10) {
            v3_10.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$GroupField$2(p34, p35, p37));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialEditContent(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState p47, boolean p48, kotlin.jvm.functions.Function0 p49, kotlin.jvm.functions.Function0 p50, kotlin.jvm.functions.Function0 p51, kotlin.jvm.functions.Function1 p52, kotlin.jvm.functions.Function0 p53, kotlin.jvm.functions.Function0 p54, kotlin.jvm.functions.Function1 p55, kotlin.jvm.functions.Function1 p56, kotlin.jvm.functions.Function0 p57, kotlin.jvm.functions.Function1 p58, kotlin.jvm.functions.Function0 p59, kotlin.jvm.functions.Function0 p60, kotlin.jvm.functions.Function0 p61, kotlin.jvm.functions.Function1 p62, kotlin.jvm.functions.Function0 p63, kotlin.jvm.functions.Function0 p64, kotlin.jvm.functions.Function1 p65, kotlin.jvm.functions.Function2 p66, kotlin.jvm.functions.Function1 p67, kotlin.jvm.functions.Function0 p68, kotlin.jvm.functions.Function2 p69, kotlin.jvm.functions.Function1 p70, androidx.compose.runtime.Composer p71, int p72, int p73, int p74, int p75)
    {
        kotlin.jvm.functions.Function0 v17_22;
        kotlin.jvm.functions.Function0 v13_17 = p71.startRestartGroup(-886556172);
        int v16_7 = 4;
        if ((p75 & 1) == 0) {
            if ((p72 & 14) != 0) {
                v17_22 = p72;
            } else {
                kotlin.jvm.functions.Function0 v17_24;
                if (!v13_17.changed(p47)) {
                    v17_24 = 2;
                } else {
                    v17_24 = 4;
                }
                v17_22 = (p72 | v17_24);
            }
        } else {
            v17_22 = (p72 | 6);
        }
        kotlin.jvm.functions.Function0 v18_4 = (p75 & 2);
        kotlin.jvm.functions.Function1 v19_6 = 16;
        if (v18_4 == null) {
            if ((p72 & 112) == 0) {
                kotlin.jvm.functions.Function1 v21_7;
                if (!v13_17.changed(p48)) {
                    v21_7 = 16;
                } else {
                    v21_7 = 32;
                }
                v17_22 |= v21_7;
            }
        } else {
            v17_22 |= 48;
        }
        int v14_44;
        int v14_29 = v17_22;
        kotlin.jvm.functions.Function1 v21_3 = 128;
        if ((p75 & 4) == 0) {
            kotlin.jvm.functions.Function0 v17_35 = v14_29;
            if ((p72 & 896) != 0) {
                v14_44 = v17_35;
            } else {
                int v14_47;
                if (!v13_17.changedInstance(p49)) {
                    v14_47 = 128;
                } else {
                    v14_47 = 256;
                }
                v14_44 = (v17_35 | v14_47);
            }
        } else {
            v14_44 = (v14_29 | 384);
        }
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$10$1 v9_1;
        int v23_7 = 1024;
        if ((p75 & 8) == 0) {
            kotlin.jvm.functions.Function0 v17_39 = v14_44;
            if ((p72 & 7168) == 0) {
                int v25_19;
                if (!v13_17.changedInstance(p50)) {
                    v25_19 = 1024;
                } else {
                    v25_19 = 2048;
                }
                v17_39 |= v25_19;
            }
            v9_1 = v17_39;
        } else {
            v9_1 = (v14_44 | 3072);
        }
        if ((p75 & 16) == 0) {
            if ((p72 & 57344) == 0) {
                kotlin.jvm.functions.Function0 v17_50;
                if (!v13_17.changedInstance(p51)) {
                    v17_50 = 8192;
                } else {
                    v17_50 = 16384;
                }
                v9_1 |= v17_50;
            }
        } else {
            v9_1 |= 24576;
        }
        kotlin.jvm.functions.Function0 v17_0;
        if ((p75 & 32) == 0) {
            if ((p72 & 458752) == 0) {
                if (!v13_17.changedInstance(p52)) {
                    v17_0 = 65536;
                    v9_1 |= v17_0;
                } else {
                    v17_0 = 131072;
                }
            }
        } else {
            v17_0 = 196608;
        }
        if ((p75 & 64) == 0) {
            if ((p72 & 3670016) == 0) {
                kotlin.jvm.functions.Function0 v17_5;
                if (!v13_17.changedInstance(p53)) {
                    v17_5 = 524288;
                } else {
                    v17_5 = 1048576;
                }
                v9_1 |= v17_5;
            }
        } else {
            v9_1 |= 1572864;
        }
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$10$1 v9_5;
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$10$1 v9_8;
        kotlin.jvm.functions.Function0 v17_6 = v9_1;
        if ((p75 & 128) == 0) {
            if ((p72 & 29360128) != 0) {
                v9_5 = v17_6;
            } else {
                if (!v13_17.changedInstance(p54)) {
                    v9_8 = 4194304;
                    v9_5 = (v17_6 | v9_8);
                } else {
                    v9_8 = 8388608;
                }
            }
        } else {
            v9_8 = 12582912;
        }
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$10$1 v9_19;
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$10$1 v9_17;
        kotlin.jvm.functions.Function0 v17_10 = v9_5;
        if ((p75 & 256) == 0) {
            if ((p72 & 234881024) != 0) {
                v9_17 = v17_10;
            } else {
                if (!v13_17.changedInstance(p55)) {
                    v9_19 = 33554432;
                    v9_17 = (v17_10 | v9_19);
                } else {
                    v9_19 = 67108864;
                }
            }
        } else {
            v9_19 = 100663296;
        }
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$10$1 v9_31;
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$10$1 v9_28;
        kotlin.jvm.functions.Function0 v17_14 = v9_17;
        if ((p75 & 512) == 0) {
            if ((p72 & 1879048192) != 0) {
                v9_28 = v17_14;
            } else {
                if (!v13_17.changedInstance(p56)) {
                    v9_31 = 268435456;
                    v9_28 = (v17_14 | v9_31);
                } else {
                    v9_31 = 536870912;
                }
            }
        } else {
            v9_31 = 805306368;
        }
        kotlin.jvm.functions.Function0 v17_17;
        if ((p75 & 1024) == 0) {
            if ((p73 & 14) != 0) {
                v17_17 = p73;
            } else {
                kotlin.jvm.functions.Function0 v17_19;
                if (!v13_17.changedInstance(p57)) {
                    v17_19 = 2;
                } else {
                    v17_19 = 4;
                }
                v17_17 = (p73 | v17_19);
            }
        } else {
            v17_17 = (p73 | 6);
        }
        if ((p75 & 2048) == 0) {
            if ((p73 & 112) == 0) {
                int v25_8;
                if (!v13_17.changedInstance(p58)) {
                    v25_8 = 16;
                } else {
                    v25_8 = 32;
                }
                v17_17 |= v25_8;
            }
        } else {
            v17_17 |= 48;
        }
        kotlin.jvm.functions.Function0 v17_20;
        int v14_26 = v17_17;
        boolean v0_36 = (p75 & 4096);
        if (!v0_36) {
            v17_20 = v0_36;
            if ((p73 & 896) == 0) {
                int v25_10;
                if (!v13_17.changedInstance(p59)) {
                    v25_10 = 128;
                } else {
                    v25_10 = 256;
                }
                v14_26 |= v25_10;
            }
        } else {
            v14_26 |= 384;
            v17_20 = v0_36;
        }
        if ((p75 & 8192) == 0) {
            if ((p73 & 7168) == 0) {
                int v25_12;
                if (!v13_17.changedInstance(p60)) {
                    v25_12 = 1024;
                } else {
                    v25_12 = 2048;
                }
                v14_26 |= v25_12;
            }
        } else {
            v14_26 |= 3072;
        }
        if ((p75 & 16384) == 0) {
            if ((57344 & p73) == 0) {
                boolean v0_46;
                if (!v13_17.changedInstance(p61)) {
                    v0_46 = 8192;
                } else {
                    v0_46 = 16384;
                }
                v14_26 |= v0_46;
            }
        } else {
            v14_26 |= 24576;
        }
        boolean v0_52;
        if ((32768 & p75) == 0) {
            if ((458752 & p73) == 0) {
                if (!v13_17.changedInstance(p62)) {
                    v0_52 = 65536;
                    v14_26 |= v0_52;
                } else {
                    v0_52 = 131072;
                }
            }
        } else {
            v0_52 = 196608;
        }
        int v25_15;
        boolean v0_54 = (131072 & p75);
        if (!v0_54) {
            if ((p73 & 29360128) != 0) {
                v25_15 = v0_54;
            } else {
                int v26_3;
                v25_15 = v0_54;
                if (!v13_17.changedInstance(p64)) {
                    v26_3 = 4194304;
                } else {
                    v26_3 = 8388608;
                }
                v14_26 |= v26_3;
            }
        } else {
            v14_26 |= 12582912;
        }
        int v26_5 = (p75 & 262144);
        if (v26_5 == 0) {
            if ((p73 & 234881024) == 0) {
                int v28_6;
                if (!v13_17.changedInstance(p65)) {
                    v28_6 = 33554432;
                } else {
                    v28_6 = 67108864;
                }
                v14_26 |= v28_6;
            }
        } else {
            v14_26 |= 100663296;
        }
        int v28_9 = (p75 & 524288);
        if (v28_9 == 0) {
            if ((p73 & 1879048192) == 0) {
                androidx.compose.runtime.Composer$Companion v29_3;
                if (!v13_17.changedInstance(p66)) {
                    v29_3 = 268435456;
                } else {
                    v29_3 = 536870912;
                }
                v14_26 |= v29_3;
            }
        } else {
            v14_26 |= 805306368;
        }
        int v16_8;
        androidx.compose.runtime.Composer$Companion v29_6 = (p75 & 1048576);
        if (v29_6 == null) {
            if ((p74 & 14) != 0) {
                v16_8 = p74;
            } else {
                if (!v13_17.changedInstance(p67)) {
                    v16_7 = 2;
                }
                v16_8 = (p74 | v16_7);
            }
        } else {
            v16_8 = (p74 | 6);
        }
        kotlin.jvm.functions.Function0 v30_4 = (p75 & 2097152);
        if (v30_4 == null) {
            if ((p74 & 112) == 0) {
                if (v13_17.changedInstance(p68)) {
                    v19_6 = 32;
                }
                v16_8 |= v19_6;
            }
        } else {
            v16_8 |= 48;
        }
        boolean v0_64;
        boolean v0_61 = v16_8;
        int v16_10 = (p75 & 4194304);
        if (v16_10 == 0) {
            kotlin.jvm.functions.Function1 v19_7 = v0_61;
            if ((p74 & 896) == 0) {
                if (v13_17.changedInstance(p69)) {
                    v21_3 = 256;
                }
                v19_7 |= v21_3;
            }
            v0_64 = v19_7;
        } else {
            v0_64 = (v0_61 | 384);
        }
        int v7_12;
        kotlin.jvm.functions.Function1 v19_9 = (p75 & 8388608);
        if (v19_9 == null) {
            kotlin.jvm.functions.Function2 v20_5 = v0_64;
            if ((p74 & 7168) == 0) {
                if (v13_17.changedInstance(p70)) {
                    v23_7 = 2048;
                }
                v20_5 |= v23_7;
            }
            v7_12 = v20_5;
        } else {
            v7_12 = (v0_64 | 3072);
        }
        if (((v9_28 & 1533916891) == 306783378) && (((1531295451 & v14_26) == 306259090) && (((v7_12 & 5851) == 1170) && (v13_17.getSkipping())))) {
            v13_17.skipToGroupEnd();
            kotlin.jvm.functions.Function0 v38 = p48;
            kotlin.jvm.functions.Function0 v17_16 = p63;
            kotlin.jvm.functions.Function0 v18_3 = p64;
            kotlin.jvm.functions.Function1 v19_5 = p65;
            kotlin.jvm.functions.Function2 v20_3 = p66;
            kotlin.jvm.functions.Function1 v21_2 = p67;
            kotlin.jvm.functions.Function0 v22_5 = p68;
            int v23_6 = p69;
            int v24_4 = p70;
            kotlin.jvm.functions.Function0 v2_11 = p49;
            kotlin.jvm.functions.Function0 v12_2 = v13_17;
            kotlin.jvm.functions.Function0 v13_16 = p59;
            int v3_22 = p62;
        } else {
            int v8_25;
            if (v18_4 == null) {
                v8_25 = p48;
            } else {
                v8_25 = 0;
            }
            kotlin.jvm.functions.Function0 v31_2;
            if (v17_20 == null) {
                v31_2 = p59;
            } else {
                v31_2 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$1.a;
            }
            kotlin.jvm.functions.Function0 v32;
            if ((p75 & 65536) == 0) {
                v32 = p63;
            } else {
                v32 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$2.a;
            }
            kotlin.jvm.functions.Function0 v33;
            if (v25_15 == 0) {
                v33 = p64;
            } else {
                v33 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$3.a;
            }
            kotlin.jvm.functions.Function1 v34;
            if (v26_5 == 0) {
                v34 = p65;
            } else {
                v34 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$4.a;
            }
            int v26_6;
            int v7_13;
            if (v28_9 == 0) {
                v26_6 = v7_12;
                v7_13 = p66;
            } else {
                v26_6 = v7_12;
                v7_13 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$5.a;
            }
            androidx.compose.ui.platform.ViewConfiguration v10_7;
            if (v29_6 == null) {
                v10_7 = p67;
            } else {
                v10_7 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$6.a;
            }
            kotlin.jvm.functions.Function0 v35;
            if (v30_4 == null) {
                v35 = p68;
            } else {
                v35 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$7.a;
            }
            kotlin.jvm.functions.Function2 v36;
            if (v16_10 == 0) {
                v36 = p69;
            } else {
                v36 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$8.a;
            }
            kotlin.jvm.functions.Function1 v37;
            if (v19_9 == null) {
                v37 = p70;
            } else {
                v37 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$9.a;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-886556172, v9_28, v14_26, "com.yunke.helper.ui.newMain.material.screen.MaterialEditContent (MaterialEditScreen.kt:203)");
            }
            v13_17.startReplaceableGroup(-492369756);
            boolean v0_75 = v13_17.rememberedValue();
            androidx.compose.runtime.Composer$Companion v29_7 = androidx.compose.runtime.Composer.Companion;
            kotlin.jvm.functions.Function0 v30_5 = v14_26;
            if (v0_75 == v29_7.getEmpty()) {
                v0_75 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
                v13_17.updateRememberedValue(v0_75);
            }
            androidx.compose.runtime.Composer v11_18;
            v13_17.endReplaceableGroup();
            boolean v0_77 = ((androidx.compose.runtime.MutableState) v0_75);
            if ((!p47.y()) && ((v8_25 == 0) || ((p47.D()) || ((p47.B()) || ((p47.A()) || ((p47.C()) || ((p47.E()) || (com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditContent$lambda$22(v0_77))))))))) {
                v11_18 = 0;
            } else {
                v11_18 = 1;
            }
            v13_17.startReplaceableGroup(511388516);
            int v14_32 = (v13_17.changed(p47) | v13_17.changed(v0_77));
            kotlin.jvm.functions.Function0 v12_3 = v13_17.rememberedValue();
            if ((v14_32 != 0) || (v12_3 == v29_7.getEmpty())) {
                v12_3 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$10$1(p47, v0_77);
                v13_17.updateRememberedValue(v12_3);
            }
            v13_17.endReplaceableGroup();
            androidx.activity.compose.BackHandlerKt.BackHandler(v11_18, ((kotlin.jvm.functions.Function0) v12_3), v13_17, 0, 0);
            androidx.compose.runtime.Composer v11_19 = Boolean.valueOf(v8_25);
            v13_17.startReplaceableGroup(1157296644);
            androidx.compose.runtime.Composer v11_20 = v13_17.changed(v11_19);
            int v14_35 = v13_17.rememberedValue();
            if ((v11_20 != null) || (v14_35 == v29_7.getEmpty())) {
                v14_35 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$onBackClick$1$1(v8_25, p49, v0_77);
                v13_17.updateRememberedValue(v14_35);
            }
            v13_17.endReplaceableGroup();
            androidx.compose.runtime.Composer v11_22 = androidx.compose.ui.Modifier.Companion;
            v38 = v8_25;
            int v64_11 = ((kotlin.jvm.functions.Function0) v14_35);
            com.yunke.helper.compose.theme.AppColors v40 = com.yunke.helper.compose.theme.AppColors.a;
            kotlin.jvm.functions.Function0 v12_9 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v11_22, 0, 1, 0), v40.b3(), 0, 2, 0);
            v13_17.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v41 = androidx.compose.ui.Alignment.Companion;
            int v14_43 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v41.getTopStart(), 0, v13_17, 0);
            v13_17.startReplaceableGroup(-1323940314);
            int v8_31 = ((androidx.compose.ui.unit.Density) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v63_12 = v12_9;
            kotlin.jvm.functions.Function0 v12_12 = ((androidx.compose.ui.unit.LayoutDirection) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v3_26 = ((androidx.compose.ui.platform.ViewConfiguration) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v42 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.MutableState v43 = v0_77;
            boolean v0_78 = v42.getConstructor();
            kotlin.jvm.functions.Function0 v5_26 = androidx.compose.ui.layout.LayoutKt.materializerOf(v63_12);
            if (v13_17.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_17.startReusableNode();
            if (!v13_17.getInserting()) {
                v13_17.useNode();
            } else {
                v13_17.createNode(v0_78);
            }
            v13_17.disableReusing();
            boolean v0_79 = androidx.compose.runtime.Updater.constructor-impl(v13_17);
            androidx.compose.runtime.Updater.set-impl(v0_79, v14_43, v42.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_79, v8_31, v42.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_79, v12_12, v42.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_79, v3_26, v42.getSetViewConfiguration());
            v13_17.enableReusing();
            v5_26.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_17)), v13_17, Integer.valueOf(0));
            v13_17.startReplaceableGroup(2058660585);
            int v23_8 = v13_17;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v13_17, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_22, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v23_8, 25016, 104);
            v12_2 = v23_8;
            v12_2.startReplaceableGroup(-492369756);
            int v3_32 = v12_2.rememberedValue();
            if (v3_32 == v29_7.getEmpty()) {
                v3_32 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                v12_2.updateRememberedValue(v3_32);
            }
            v12_2.endReplaceableGroup();
            int v3_33 = ((androidx.compose.runtime.MutableState) v3_32);
            v12_2.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v5_30 = v12_2.rememberedValue();
            if (v5_30 == v29_7.getEmpty()) {
                v5_30 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$onBubbleToggle$1$1(v3_33);
                v12_2.updateRememberedValue(v5_30);
            }
            v12_2.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v18_7 = ((kotlin.jvm.functions.Function1) v5_30);
            v12_2.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v5_33 = v12_2.changed(v7_13);
            int v8_37 = v12_2.rememberedValue();
            if ((v5_33 != null) || (v8_37 == v29_7.getEmpty())) {
                v8_37 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$onMsgMoveUp$1$1(v7_13, v3_33);
                v12_2.updateRememberedValue(v8_37);
            }
            v12_2.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v19_13 = ((kotlin.jvm.functions.Function1) v8_37);
            v12_2.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v5_36 = v12_2.changed(v7_13);
            int v8_39 = v12_2.rememberedValue();
            if ((v5_36 != null) || (v8_39 == v29_7.getEmpty())) {
                v8_39 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$onMsgMoveDown$1$1(v7_13, v3_33);
                v12_2.updateRememberedValue(v8_39);
            }
            v12_2.endReplaceableGroup();
            kotlin.jvm.functions.Function2 v20_10 = ((kotlin.jvm.functions.Function1) v8_39);
            v12_2.startReplaceableGroup(1157296644);
            int v8_41 = v12_2.changed(v10_7);
            kotlin.jvm.functions.Function0 v13_18 = v12_2.rememberedValue();
            if ((v8_41 != 0) || (v13_18 == v29_7.getEmpty())) {
                v13_18 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$onMsgRemove$1$1(v10_7, v3_33);
                v12_2.updateRememberedValue(v13_18);
            }
            v12_2.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v21_10 = ((kotlin.jvm.functions.Function1) v13_18);
            kotlin.jvm.functions.Function0 v13_21 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v11_22, 0, 1, 0), v12_2, 6);
            v12_2.startReplaceableGroup(-483455358);
            int v14_53 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            kotlin.jvm.functions.Function0 v5_40 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v14_53.getTop(), v41.getStart(), v12_2, 0);
            v12_2.startReplaceableGroup(-1323940314);
            int v8_49 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function2 v15_16 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            boolean v0_85 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_19 = v3_33;
            int v3_34 = v42.getConstructor();
            kotlin.jvm.functions.Function0 v13_22 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_21);
            if (v12_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_2.startReusableNode();
            if (!v12_2.getInserting()) {
                v12_2.useNode();
            } else {
                v12_2.createNode(v3_34);
            }
            int v3_38;
            v12_2.disableReusing();
            int v3_35 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
            kotlin.jvm.functions.Function2 v44 = v7_13;
            androidx.compose.runtime.Updater.set-impl(v3_35, v5_40, v42.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_35, v8_49, v42.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_35, v15_16, v42.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_35, v0_85, v42.getSetViewConfiguration());
            v12_2.enableReusing();
            v13_22.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
            v12_2.startReplaceableGroup(2058660585);
            if (p47.x() != null) {
                v3_38 = "编辑素材";
            } else {
                v3_38 = "新建个人素材";
            }
            kotlin.jvm.functions.Function2 v15_5;
            com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw(v3_38, v64_11, 2131231884, 0, 0, 0, v12_2, 0, 56);
            if (!p47.v()) {
                v12_2.startReplaceableGroup(-1749359228);
                androidx.compose.ui.Modifier v63_14 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                int v64_12 = v11_22;
                androidx.compose.runtime.Composer v11_23 = v63_14;
                int v7_18 = v64_12;
                boolean v0_92 = androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.ColumnScope.weight$default(v63_14, v64_12, 1065353216, 0, 2, 0), 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v12_2, 0, 1), 0, 0, 0, 14, 0);
                v12_2.startReplaceableGroup(-483455358);
                int v3_46 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v14_53.getTop(), v41.getStart(), v12_2, 0);
                v12_2.startReplaceableGroup(-1323940314);
                kotlin.jvm.functions.Function2 v15_21 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                kotlin.jvm.functions.Function0 v5_47 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v8_55 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                kotlin.jvm.functions.Function0 v13_26 = v42.getConstructor();
                boolean v0_93 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_92);
                if (v12_2.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v12_2.startReusableNode();
                if (!v12_2.getInserting()) {
                    v12_2.useNode();
                } else {
                    v12_2.createNode(v13_26);
                }
                v12_2.disableReusing();
                kotlin.jvm.functions.Function0 v13_27 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
                androidx.compose.runtime.Updater.set-impl(v13_27, v3_46, v42.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v13_27, v15_21, v42.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v13_27, v5_47, v42.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v13_27, v8_55, v42.getSetViewConfiguration());
                v12_2.enableReusing();
                v0_93.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
                v12_2.startReplaceableGroup(2058660585);
                if (!p47.w().isEmpty()) {
                    v12_2.startReplaceableGroup(1175213586);
                    boolean v0_98 = com.yunke.helper.compose.theme.AppDimensions.a;
                    androidx.compose.ui.Modifier v63_16 = v7_18;
                    com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MessageCard(p47.w(), com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditContent$lambda$40$lambda$27(v16_19), v18_7, v19_13, v20_10, v21_10, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v63_16, 0, v0_98.Z9(), 0, 0, 13, 0), v12_2, 1573256, 0);
                    com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.MaterialDashAddButton--jt2gSs("添加消息", p50, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v63_16, 0, v0_98.na(), 0, 0, 13, 0), v0_98.U9(), v12_2, (((v9_28 >> 6) & 112) | 3462), 0);
                    v12_2.endReplaceableGroup();
                } else {
                    v12_2.startReplaceableGroup(1175213149);
                    boolean v0_101 = com.yunke.helper.compose.theme.AppDimensions.a;
                    com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.MaterialDashAddButton--jt2gSs("添加消息", p50, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v7_18, 0, v0_101.Z9(), 0, 0, 13, 0), v0_101.U9(), v12_2, (((v9_28 >> 6) & 112) | 3462), 0);
                    v12_2.endReplaceableGroup();
                }
                boolean v0_103 = com.yunke.helper.compose.theme.AppDimensions.a;
                com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.FormCard(2131231611, "素材标题", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v7_18, 0, v0_103.T9(), 0, 0, 13, 0), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v12_2, 1806058974, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$1$2$1(p47, p55, v9_28)), v12_2, 3504, 0);
                com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.FormCard(2131231610, "触发关键词", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v7_18, 0, v0_103.V9(), 0, 0, 13, 0), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v12_2, 1076875797, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$1$2$2(p47, p56, v9_28)), v12_2, 3504, 0);
                com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.FormCard(2131231609, "所属分组", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v7_18, 0, v0_103.V9(), 0, 0, 13, 0), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v12_2, -311583146, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$1$2$3(p47, p53, v9_28)), v12_2, 3504, 0);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.ColumnScope.weight$default(v11_23, v7_18, 1065353216, 0, 2, 0), v12_2, 0);
                androidx.compose.ui.Modifier v63_7 = v7_18;
                v15_5 = v63_7;
                com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.SaveButton(p54, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v63_7, 0, v0_103.qa(), 0, 0, 13, 0)), 0, 0, 0, v0_103.oa(), 7, 0), v12_2, ((v9_28 >> 21) & 14), 0);
                v12_2.endReplaceableGroup();
                v12_2.endNode();
                v12_2.endReplaceableGroup();
                v12_2.endReplaceableGroup();
                v12_2.endReplaceableGroup();
            } else {
                v12_2.startReplaceableGroup(-1749359485);
                boolean v0_3 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v11_22, 0, 1, 0);
                int v3_14 = v41.getCenter();
                v12_2.startReplaceableGroup(733328855);
                int v3_15 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_14, 0, v12_2, 6);
                v12_2.startReplaceableGroup(-1323940314);
                int v7_3 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v8_18 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                kotlin.jvm.functions.Function0 v13_8 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v14_10 = v42.getConstructor();
                boolean v0_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_3);
                if (v12_2.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v12_2.startReusableNode();
                if (!v12_2.getInserting()) {
                    v12_2.useNode();
                } else {
                    v12_2.createNode(v14_10);
                }
                v12_2.disableReusing();
                int v14_11 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
                androidx.compose.runtime.Updater.set-impl(v14_11, v3_15, v42.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v14_11, v7_3, v42.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v14_11, v8_18, v42.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v14_11, v13_8, v42.getSetViewConfiguration());
                v12_2.enableReusing();
                v0_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
                v12_2.startReplaceableGroup(2058660585);
                androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(0, v40.I0(), 0, 0, 0, v12_2, 48, 29);
                v12_2.endReplaceableGroup();
                v12_2.endNode();
                v12_2.endReplaceableGroup();
                v12_2.endReplaceableGroup();
                v12_2.endReplaceableGroup();
                v15_5 = v11_22;
            }
            v12_2.endReplaceableGroup();
            v12_2.endNode();
            v12_2.endReplaceableGroup();
            v12_2.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v39 = v10_7;
            androidx.compose.runtime.SkippableUpdater v1_1 = v26_6;
            v3_22 = p62;
            com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlay-hYmLsZ8(p47.D(), p51, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v12_2, 388955698, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$2(p52, p51, v9_28)), v12_2, (((v9_28 >> 9) & 112) | 1572864), 60);
            int v69_8 = v30_5;
            int v65_9 = v31_2;
            kotlin.jvm.functions.Function0 v30_0 = v65_9;
            kotlin.jvm.functions.Function0 v4_2 = v69_8;
            int v24_1 = v12_2;
            com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlay-hYmLsZ8(p47.B(), p57, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v12_2, -1478392983, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$3(p47, v65_9, p58, p60, p57, v69_8)), v24_1, (((v4_2 << 3) & 112) | 1572864), 60);
            boolean v0_12 = v4_2;
            com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlay-hYmLsZ8(p47.A(), p61, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v12_2, -1118978646, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$4(p62, p61, v4_2)), v12_2, (((v4_2 >> 9) & 112) | 1572864), 60);
            kotlin.jvm.functions.Function0 v5_23 = v33;
            kotlin.jvm.functions.Function1 v6_7 = v34;
            com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlay-hYmLsZ8(p47.C(), v5_23, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v12_2, -759564309, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$5(v6_7, v5_23, v0_12)), v24_1, (((v0_12 >> 18) & 112) | 1572864), 60);
            kotlin.jvm.functions.Function0 v4_6 = v35;
            int v7_10 = v36;
            int v8_20 = v37;
            com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlay-hYmLsZ8(p47.E(), v4_6, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v12_2, -400149972, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$6(v7_10, v4_6, v8_20, v1_1)), v24_1, ((v1_1 & 112) | 1572864), 60);
            v12_2.startReplaceableGroup(1776477735);
            if (p47.y()) {
                boolean v0_22 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v15_5, 0, 1, 0), v40.V1(), 0, 2, 0);
                androidx.compose.runtime.SkippableUpdater v1_3 = v41.getCenter();
                v12_2.startReplaceableGroup(733328855);
                androidx.compose.runtime.SkippableUpdater v1_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_3, 0, v12_2, 6);
                v12_2.startReplaceableGroup(-1323940314);
                kotlin.jvm.functions.Function0 v2_5 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$10$1 v9_16 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.ui.platform.ViewConfiguration v10_5 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.runtime.Composer v11_5 = v42.getConstructor();
                boolean v0_23 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_22);
                if (v12_2.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v12_2.startReusableNode();
                if (!v12_2.getInserting()) {
                    v12_2.useNode();
                } else {
                    v12_2.createNode(v11_5);
                }
                v12_2.disableReusing();
                androidx.compose.runtime.Composer v11_6 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
                androidx.compose.runtime.Updater.set-impl(v11_6, v1_4, v42.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v11_6, v2_5, v42.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v11_6, v9_16, v42.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v11_6, v10_5, v42.getSetViewConfiguration());
                v12_2.enableReusing();
                v0_23.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
                v12_2.startReplaceableGroup(2058660585);
                androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(0, v40.I0(), 0, 0, 0, v12_2, 48, 29);
                v12_2.endReplaceableGroup();
                v12_2.endNode();
                v12_2.endReplaceableGroup();
                v12_2.endReplaceableGroup();
            }
            v12_2.endReplaceableGroup();
            int v16_5 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditContent$lambda$22(v43);
            v12_2.startReplaceableGroup(1157296644);
            androidx.compose.runtime.SkippableUpdater v1_10 = v43;
            kotlin.jvm.functions.Function0 v2_7 = v12_2.changed(v1_10);
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$10$1 v9_20 = v12_2.rememberedValue();
            if ((v2_7 != null) || (v9_20 == v29_7.getEmpty())) {
                v9_20 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$8$1(v1_10);
                v12_2.updateRememberedValue(v9_20);
            }
            v12_2.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v18_2 = ((kotlin.jvm.functions.Function0) v9_20);
            v12_2.startReplaceableGroup(1157296644);
            boolean v0_26 = v12_2.changed(v1_10);
            kotlin.jvm.functions.Function0 v2_9 = v12_2.rememberedValue();
            if ((v0_26) || (v2_9 == v29_7.getEmpty())) {
                v2_9 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$9$1(v1_10);
                v12_2.updateRememberedValue(v2_9);
            }
            v12_2.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v19_4 = ((kotlin.jvm.functions.Function0) v2_9);
            v12_2.startReplaceableGroup(511388516);
            v2_11 = p49;
            boolean v0_30 = (v12_2.changed(v1_10) | v12_2.changed(p49));
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$10$1 v9_24 = v12_2.rememberedValue();
            if ((v0_30) || (v9_24 == v29_7.getEmpty())) {
                v9_24 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$11$10$1(p49, v1_10);
                v12_2.updateRememberedValue(v9_24);
            }
            v12_2.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt.MaterialConfirmDialog(v16_5, "这条素材的消息、标题或关键词已经改过了，返回将丢弃这些改动。", v18_2, v19_4, "继续编辑", "放弃修改", ((kotlin.jvm.functions.Function0) v9_24), v12_2, 221232, 0);
            v12_2.endReplaceableGroup();
            v12_2.endNode();
            v12_2.endReplaceableGroup();
            v12_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v22_5 = v4_6;
            v18_3 = v5_23;
            v19_5 = v6_7;
            v23_6 = v7_10;
            v24_4 = v8_20;
            v13_16 = v30_0;
            v17_16 = v32;
            v21_2 = v39;
            v20_3 = v44;
        }
        boolean v0_33 = v12_2.endRestartGroup();
        if (v0_33) {
            v0_33.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditContent$12(p47, v38, v2_11, p50, p51, p52, p53, p54, p55, p56, p57, p58, v13_16, p60, p61, v3_22, v17_16, v18_3, v19_5, v20_3, v21_2, v22_5, v23_6, v24_4, p72, p73, p74, p75));
            return;
        } else {
            return;
        }
    }

    private static final boolean MaterialEditContent$lambda$22(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void MaterialEditContent$lambda$23(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final Integer MaterialEditContent$lambda$40$lambda$27(androidx.compose.runtime.MutableState p0)
    {
        return ((Integer) p0.getValue());
    }

    private static final void MaterialEditContent$lambda$40$lambda$28(androidx.compose.runtime.MutableState p0, Integer p1)
    {
        p0.setValue(p1);
        return;
    }

    public static final void MaterialEditScreen(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p31, kotlin.jvm.functions.Function0 p32, kotlin.jvm.functions.Function0 p33, kotlin.jvm.functions.Function0 p34, kotlin.jvm.functions.Function1 p35, kotlin.jvm.functions.Function1 p36, androidx.compose.runtime.Composer p37, int p38)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "onGroupClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "onSaveClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "onShowToast");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "onFinish");
        androidx.compose.runtime.Composer v14_0 = p37.startRestartGroup(2089996474);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(2089996474, p38, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialEditScreen (MaterialEditScreen.kt:98)");
        }
        kotlin.jvm.functions.Function0 v3_13 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p31.x(), 0, 0, 0, v14_0, 8, 7);
        kotlin.jvm.functions.Function1 v6_6 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p31.z(), 0, 0, 0, v14_0, 8, 7);
        androidx.compose.runtime.EffectsKt.LaunchedEffect(p31, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$1(p31, p35, 0), v14_0, 72);
        androidx.compose.runtime.EffectsKt.LaunchedEffect(p31, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$2(p31, p36, 0), v14_0, 72);
        v14_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v10_4 = v14_0.rememberedValue();
        kotlin.jvm.functions.Function1 v11_6 = androidx.compose.runtime.Composer.Companion;
        if (v10_4 == v11_6.getEmpty()) {
            v10_4 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onTitleChange$1$1(p31);
            v14_0.updateRememberedValue(v10_4);
        }
        v14_0.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v10_6 = ((kotlin.reflect.KFunction) v10_4);
        v14_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v12_4 = v14_0.rememberedValue();
        if (v12_4 == v11_6.getEmpty()) {
            v12_4 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onKeywordsChange$1$1(p31);
            v14_0.updateRememberedValue(v12_4);
        }
        v14_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v12_6 = ((kotlin.reflect.KFunction) v12_4);
        v14_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v13_4 = v14_0.rememberedValue();
        if (v13_4 == v11_6.getEmpty()) {
            v13_4 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onShowTypeSheet$1$1(p31);
            v14_0.updateRememberedValue(v13_4);
        }
        v14_0.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v13_6 = ((kotlin.reflect.KFunction) v13_4);
        v14_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v15_4 = v14_0.rememberedValue();
        if (v15_4 == v11_6.getEmpty()) {
            v15_4 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onDismissTypeSheet$1$1(p31);
            v14_0.updateRememberedValue(v15_4);
        }
        v14_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v15_6 = ((kotlin.reflect.KFunction) v15_4);
        v14_0.startReplaceableGroup(-492369756);
        if (v14_0.rememberedValue() == v11_6.getEmpty()) {
            v14_0.updateRememberedValue(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onShowGroupSheet$1$1(p31));
        }
        v14_0.endReplaceableGroup();
        v14_0.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_1 = v14_0.rememberedValue();
        if (v0_1 == v11_6.getEmpty()) {
            v0_1 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onDismissGroupSheet$1$1(p31);
            v14_0.updateRememberedValue(v0_1);
        }
        v14_0.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_3 = ((kotlin.reflect.KFunction) v0_1);
        v14_0.startReplaceableGroup(-492369756);
        int v7_5 = v14_0.rememberedValue();
        kotlin.jvm.functions.Function0 v16_0 = v0_3;
        if (v7_5 == v11_6.getEmpty()) {
            v7_5 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onGroupSelect$1$1(p31);
            v14_0.updateRememberedValue(v7_5);
        }
        v14_0.endReplaceableGroup();
        int v7_7 = ((kotlin.reflect.KFunction) v7_5);
        v14_0.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_6 = v14_0.rememberedValue();
        if (v0_6 == v11_6.getEmpty()) {
            v0_6 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onShowCreateSheet$1$1(p31);
            v14_0.updateRememberedValue(v0_6);
        }
        v14_0.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_8 = ((kotlin.reflect.KFunction) v0_6);
        v14_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_2 = v14_0.rememberedValue();
        kotlin.jvm.functions.Function1 v17_0 = v0_8;
        if (v2_2 == v11_6.getEmpty()) {
            v2_2 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onDismissCreateSheet$1$1(p31);
            v14_0.updateRememberedValue(v2_2);
        }
        v14_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_4 = ((kotlin.reflect.KFunction) v2_2);
        v14_0.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_11 = v14_0.rememberedValue();
        kotlin.jvm.functions.Function0 v18_0 = v2_4;
        if (v0_11 == v11_6.getEmpty()) {
            v0_11 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onCreateGroup$1$1(p31);
            v14_0.updateRememberedValue(v0_11);
        }
        v14_0.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_13 = ((kotlin.reflect.KFunction) v0_11);
        v14_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_7 = v14_0.rememberedValue();
        kotlin.jvm.functions.Function0 v19_0 = v0_13;
        if (v2_7 == v11_6.getEmpty()) {
            v2_7 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onShowTextSheet$1$1(p31);
            v14_0.updateRememberedValue(v2_7);
        }
        v14_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_9 = ((kotlin.reflect.KFunction) v2_7);
        v14_0.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_16 = v14_0.rememberedValue();
        kotlin.jvm.functions.Function1 v20_0 = v2_9;
        if (v0_16 == v11_6.getEmpty()) {
            v0_16 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onDismissTextSheet$1$1(p31);
            v14_0.updateRememberedValue(v0_16);
        }
        v14_0.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_18 = ((kotlin.reflect.KFunction) v0_16);
        v14_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_12 = v14_0.rememberedValue();
        kotlin.jvm.functions.Function2 v21_0 = v0_18;
        if (v2_12 == v11_6.getEmpty()) {
            v2_12 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onAddTextMessage$1$1(p31);
            v14_0.updateRememberedValue(v2_12);
        }
        v14_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_14 = ((kotlin.reflect.KFunction) v2_12);
        v14_0.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_22 = v14_0.rememberedValue();
        kotlin.jvm.functions.Function1 v22_0 = v2_14;
        if (v0_22 == v11_6.getEmpty()) {
            v0_22 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onGroupsRetry$1$1(p31);
            v14_0.updateRememberedValue(v0_22);
        }
        v14_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v23_0 = ((kotlin.reflect.KFunction) v0_22);
        kotlin.jvm.functions.Function2 v24_0 = v3_13;
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_26 = com.yunke.helper.compose.components.MediaPickerKt.rememberLocalMediaPicker(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$picker$1(p31), com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$picker$2.a, v14_0, 48, 0);
        v14_0.startReplaceableGroup(1157296644);
        kotlin.jvm.functions.Function0 v3_5 = v14_0.changed(v0_26);
        kotlin.jvm.functions.Function0 v4_1 = v14_0.rememberedValue();
        if ((v3_5 != null) || (v4_1 == v11_6.getEmpty())) {
            v4_1 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onTypeSelect$1$1(p31, v0_26);
            v14_0.updateRememberedValue(v4_1);
        }
        v14_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v4_3 = ((kotlin.jvm.functions.Function1) v4_1);
        v14_0.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_28 = v14_0.rememberedValue();
        if (v0_28 == v11_6.getEmpty()) {
            v0_28 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onDismissVoiceSheet$1$1(p31);
            v14_0.updateRememberedValue(v0_28);
        }
        v14_0.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_30 = ((kotlin.reflect.KFunction) v0_28);
        v14_0.startReplaceableGroup(1157296644);
        kotlin.jvm.functions.Function0 v2_19 = v14_0.changed(p31);
        kotlin.jvm.functions.Function0 v3_8 = v14_0.rememberedValue();
        if ((v2_19 != null) || (v3_8 == v11_6.getEmpty())) {
            v3_8 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onAddVoiceMessage$1$1(p31);
            v14_0.updateRememberedValue(v3_8);
        }
        v14_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v3_10 = ((kotlin.jvm.functions.Function2) v3_8);
        kotlin.jvm.functions.Function0 v2_21 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditScreen$lambda$0(v24_0);
        kotlin.jvm.functions.Function1 v6_3 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditScreen$lambda$1(v6_6);
        kotlin.jvm.functions.Function1 v13_0 = ((kotlin.jvm.functions.Function0) v13_6);
        kotlin.jvm.functions.Function0 v15_0 = ((kotlin.jvm.functions.Function0) v15_6);
        kotlin.jvm.functions.Function1 v10_0 = ((kotlin.jvm.functions.Function1) v10_6);
        kotlin.jvm.functions.Function0 v12_0 = ((kotlin.jvm.functions.Function1) v12_6);
        kotlin.jvm.functions.Function0 v16_1 = ((kotlin.jvm.functions.Function0) v16_0);
        int v7_9 = ((kotlin.jvm.functions.Function1) v7_7);
        kotlin.jvm.functions.Function0 v23_1 = ((kotlin.jvm.functions.Function0) v23_0);
        kotlin.jvm.functions.Function1 v17_1 = ((kotlin.jvm.functions.Function0) v17_0);
        kotlin.jvm.functions.Function0 v18_1 = ((kotlin.jvm.functions.Function0) v18_0);
        kotlin.jvm.functions.Function0 v19_1 = ((kotlin.jvm.functions.Function1) v19_0);
        kotlin.jvm.functions.Function1 v20_1 = ((kotlin.jvm.functions.Function0) v20_0);
        kotlin.jvm.functions.Function2 v21_1 = ((kotlin.jvm.functions.Function0) v21_0);
        kotlin.jvm.functions.Function1 v22_1 = ((kotlin.jvm.functions.Function1) v22_0);
        kotlin.jvm.functions.Function2 v24_1 = v0_30;
        v14_0.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_32 = v14_0.rememberedValue();
        kotlin.jvm.functions.Function1 v25_0 = v2_21;
        if (v0_32 == v11_6.getEmpty()) {
            v0_32 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$3$1(p31);
            v14_0.updateRememberedValue(v0_32);
        }
        v14_0.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5 v0_34 = ((kotlin.jvm.functions.Function2) v0_32);
        v14_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_25 = v14_0.rememberedValue();
        if (v2_25 == v11_6.getEmpty()) {
            v2_25 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$4$1(p31);
            v14_0.updateRememberedValue(v2_25);
        }
        v14_0.endReplaceableGroup();
        kotlin.jvm.functions.Function2 v24_3 = (p38 << 12);
        androidx.compose.runtime.Composer v26_3 = v14_0;
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditContent(v25_0, v6_3, p32, v13_0, v15_0, v4_3, p33, p34, v10_0, v12_0, v16_1, v7_9, v23_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v0_34, ((kotlin.jvm.functions.Function1) v2_25), ((kotlin.jvm.functions.Function0) v24_1), v3_10, p35, v26_3, (((((p38 << 3) & 896) | 905997312) | (v24_3 & 3670016)) | (v24_3 & 29360128)), 920350134, (((p38 >> 3) & 7168) | 54), 0);
        androidx.compose.runtime.Composer v14_2 = v26_3;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v8_1 = v14_2.endRestartGroup();
        if (v8_1 != null) {
            v8_1.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$5(p31, p32, p33, p34, p35, p36, p38));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState MaterialEditScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p0.getValue());
    }

    private static final boolean MaterialEditScreen$lambda$1(androidx.compose.runtime.State p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void MaterialEditScreenEmptyPreview(androidx.compose.runtime.Composer p31, int p32)
    {
        androidx.compose.runtime.Composer v26 = p31.startRestartGroup(1430716296);
        if ((p32 == 0) && (v26.getSkipping())) {
            v26.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1430716296, p32, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenEmptyPreview (MaterialEditScreen.kt:776)");
            }
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$14 v2_2 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState;
            v2_2(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditContent(v2_2, 0, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$1.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$2.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$3.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$4.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$5.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$6.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$7.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$8.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$9.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$10.a, 0, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$11.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$12.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$13.a, 0, 0, 0, 0, 0, 0, 0, 0, v26, 920350086, 224310, 0, 16715778);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_2 = v26.endRestartGroup();
        if (v1_2 != null) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenEmptyPreview$14(p32));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialEditScreenGroupSheetPreview(androidx.compose.runtime.Composer p31, int p32)
    {
        androidx.compose.runtime.Composer v26 = p31.startRestartGroup(1395463825);
        if ((p32 == 0) && (v26.getSkipping())) {
            v26.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1395463825, p32, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenGroupSheetPreview (MaterialEditScreen.kt:826)");
            }
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$14 v2_2 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState;
            v2_2(0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 32255, 0);
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditContent(v2_2, 0, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$1.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$2.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$3.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$4.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$5.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$6.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$7.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$8.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$9.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$10.a, 0, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$11.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$12.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$13.a, 0, 0, 0, 0, 0, 0, 0, 0, v26, 920350086, 224310, 0, 16715778);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_2 = v26.endRestartGroup();
        if (v1_2 != null) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenGroupSheetPreview$14(p32));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialEditScreenHasMessagesPreview(androidx.compose.runtime.Composer p31, int p32)
    {
        androidx.compose.runtime.Composer v26 = p31.startRestartGroup(-107853439);
        if ((p32 == 0) && (v26.getSkipping())) {
            v26.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-107853439, p32, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenHasMessagesPreview (MaterialEditScreen.kt:798)");
            }
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$14 v2_2 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState;
            v2_2(kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, "有的，这个饵料试用反馈特别好", 0, 0, 0, 0, 0, 124, 0)), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32766, 0);
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditContent(v2_2, 0, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$1.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$2.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$3.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$4.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$5.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$6.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$7.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$8.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$9.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$10.a, 0, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$11.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$12.a, com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$13.a, 0, 0, 0, 0, 0, 0, 0, 0, v26, 920350086, 224310, 0, 16715778);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_2 = v26.endRestartGroup();
        if (v1_2 != null) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreenHasMessagesPreview$14(p32));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialMsgActionPopup(kotlin.jvm.functions.Function0 p25, kotlin.jvm.functions.Function0 p26, kotlin.jvm.functions.Function0 p27, kotlin.jvm.functions.Function0 p28, androidx.compose.runtime.Composer p29, int p30)
    {
        kotlin.jvm.functions.Function0 v1_3;
        int v2_4;
        androidx.compose.runtime.Composer v10 = p29.startRestartGroup(925098116);
        if ((p30 & 14) != 0) {
            v1_3 = p25;
            v2_4 = p30;
        } else {
            int v2_2;
            v1_3 = p25;
            if (!v10.changedInstance(p25)) {
                v2_2 = 2;
            } else {
                v2_2 = 4;
            }
            v2_4 = (v2_2 | p30);
        }
        if ((p30 & 112) == 0) {
            kotlin.jvm.functions.Function0 v3_3;
            if (!v10.changedInstance(p26)) {
                v3_3 = 16;
            } else {
                v3_3 = 32;
            }
            v2_4 |= v3_3;
        }
        kotlin.jvm.functions.Function0 v3_5;
        if ((p30 & 896) != 0) {
            v3_5 = p27;
        } else {
            kotlin.jvm.functions.Function0 v4_2;
            v3_5 = p27;
            if (!v10.changedInstance(p27)) {
                v4_2 = 128;
            } else {
                v4_2 = 256;
            }
            v2_4 |= v4_2;
        }
        if ((p30 & 7168) == 0) {
            kotlin.jvm.functions.Function0 v4_5;
            if (!v10.changedInstance(p28)) {
                v4_5 = 1024;
            } else {
                v4_5 = 2048;
            }
            v2_4 |= v4_5;
        }
        int v14 = v2_4;
        if (((v14 & 5851) == 1170) && (v10.getSkipping())) {
            v10.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(925098116, v14, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialMsgActionPopup (MaterialEditScreen.kt:515)");
            }
            boolean v0_11 = ((androidx.compose.ui.unit.Density) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v2_11 = androidx.compose.foundation.layout.WindowInsets_androidKt.getNavigationBars(androidx.compose.foundation.layout.WindowInsets.Companion, v10, 8).getBottom(v0_11);
            kotlin.jvm.functions.Function0 v4_9 = Integer.valueOf(v2_11);
            v10.startReplaceableGroup(511388516);
            kotlin.jvm.functions.Function0 v4_11 = (v10.changed(v4_9) | v10.changed(v0_11));
            com.yunke.helper.ui.newMain.material.components.AnchoredFlipProvider v6_3 = v10.rememberedValue();
            if ((v4_11 != null) || (v6_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                kotlin.jvm.functions.Function0 v4_14 = com.yunke.helper.compose.theme.AppDimensions.a;
                v6_3 = new com.yunke.helper.ui.newMain.material.components.AnchoredFlipProvider(v0_11.roundToPx-0680j_4(v4_14.uc()), (v0_11.roundToPx-0680j_4(v4_14.jc()) + v2_11));
                v10.updateRememberedValue(v6_3);
            }
            v10.endReplaceableGroup();
            androidx.compose.ui.window.AndroidPopup_androidKt.Popup(((com.yunke.helper.ui.newMain.material.components.AnchoredFlipProvider) v6_3), v1_3, new androidx.compose.ui.window.PopupProperties(1, 0, 0, 0, 0, 0, 62, 0), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v10, 1150626086, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialMsgActionPopup$1(androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.zc()), p28, v14, p26, v3_5)), v10, (((v14 << 3) & 112) | 3456), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        com.yunke.helper.ui.newMain.material.components.AnchoredFlipProvider v6_0 = v10.endRestartGroup();
        if (v6_0 != null) {
            v6_0.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialMsgActionPopup$2(p25, p26, p27, p28, p30));
            return;
        } else {
            return;
        }
    }

    private static final void MessageCard(java.util.List p18, Integer p19, kotlin.jvm.functions.Function1 p20, kotlin.jvm.functions.Function1 p21, kotlin.jvm.functions.Function1 p22, kotlin.jvm.functions.Function1 p23, androidx.compose.ui.Modifier p24, androidx.compose.runtime.Composer p25, int p26, int p27)
    {
        androidx.compose.ui.Modifier v11;
        kotlin.jvm.functions.Function1 v6_2 = p25.startRestartGroup(-1271261739);
        if ((p27 & 64) == 0) {
            v11 = p24;
        } else {
            v11 = androidx.compose.ui.Modifier.Companion;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1271261739, p26, -1, "com.yunke.helper.ui.newMain.material.screen.MessageCard (MaterialEditScreen.kt:467)");
        }
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$2 v0_9 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$2 v0_12 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v11, v0_9.W9(), 0, 2, 0), 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_9.Y9())), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), v0_9.la(), v0_9.ma(), v0_9.ka(), v0_9.ja());
        v6_2.startReplaceableGroup(-483455358);
        java.util.List v1_25 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v6_2, 0);
        v6_2.startReplaceableGroup(-1323940314);
        Integer v2_15 = ((androidx.compose.ui.unit.Density) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        kotlin.jvm.functions.Function1 v4_7 = ((androidx.compose.ui.unit.LayoutDirection) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        kotlin.jvm.functions.Function1 v5_5 = ((androidx.compose.ui.platform.ViewConfiguration) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v9_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
        androidx.compose.runtime.ScopeUpdateScope v10_2 = v9_2.getConstructor();
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$2 v0_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_12);
        if (v6_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v6_2.startReusableNode();
        if (!v6_2.getInserting()) {
            v6_2.useNode();
        } else {
            v6_2.createNode(v10_2);
        }
        v6_2.disableReusing();
        androidx.compose.runtime.ScopeUpdateScope v10_3 = androidx.compose.runtime.Updater.constructor-impl(v6_2);
        androidx.compose.runtime.Updater.set-impl(v10_3, v1_25, v9_2.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v10_3, v2_15, v9_2.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v10_3, v4_7, v9_2.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v10_3, v5_5, v9_2.getSetViewConfiguration());
        v6_2.enableReusing();
        v0_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_2)), v6_2, Integer.valueOf(0));
        v6_2.startReplaceableGroup(2058660585);
        int v8_1 = v6_2;
        com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialBubbleList(p18, 0, 2131231604, 0, p20, p19, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v6_2, -2128353514, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1(p20, p26, p21, p22, p23)), v8_1, ((((p26 << 6) & 57344) | 1572872) | ((p26 << 12) & 458752)), 10);
        v8_1.endReplaceableGroup();
        v8_1.endNode();
        v8_1.endReplaceableGroup();
        v8_1.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v10_1 = v8_1.endRestartGroup();
        if (v10_1 != null) {
            v10_1.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$2(p18, p19, p20, p21, p22, p23, v11, p26, p27));
            return;
        } else {
            return;
        }
    }

    private static final void PopupActionItem(int p33, String p34, kotlin.jvm.functions.Function0 p35, boolean p36, androidx.compose.runtime.Composer p37, int p38, int p39)
    {
        int v2_0;
        int v13_1 = p37.startRestartGroup(1583522461);
        if ((p39 & 1) == 0) {
            if ((p38 & 14) != 0) {
                v2_0 = p38;
            } else {
                int v2_2;
                if (!v13_1.changed(p33)) {
                    v2_2 = 2;
                } else {
                    v2_2 = 4;
                }
                v2_0 = (v2_2 | p38);
            }
        } else {
            v2_0 = (p38 | 6);
        }
        boolean v4_3;
        if ((p39 & 2) == 0) {
            if ((p38 & 112) != 0) {
                v4_3 = p34;
            } else {
                boolean v6_5;
                v4_3 = p34;
                if (!v13_1.changed(p34)) {
                    v6_5 = 16;
                } else {
                    v6_5 = 32;
                }
                v2_0 |= v6_5;
            }
        } else {
            v2_0 |= 48;
        }
        if ((p39 & 4) == 0) {
            if ((p38 & 896) == 0) {
                boolean v6_9;
                if (!v13_1.changedInstance(p35)) {
                    v6_9 = 128;
                } else {
                    v6_9 = 256;
                }
                v2_0 |= v6_9;
            }
        } else {
            v2_0 |= 384;
        }
        int v7_5;
        boolean v6_10 = (p39 & 8);
        if (!v6_10) {
            if ((p38 & 7168) != 0) {
                v7_5 = p36;
            } else {
                long v8_5;
                v7_5 = p36;
                if (!v13_1.changed(p36)) {
                    v8_5 = 1024;
                } else {
                    v8_5 = 2048;
                }
                v2_0 |= v8_5;
            }
        } else {
            v2_0 |= 3072;
        }
        if (((v2_0 & 5851) == 1170) && (v13_1.getSkipping())) {
            v13_1.skipToGroupEnd();
            boolean v4_2 = v7_5;
            androidx.compose.runtime.Composer v27 = v13_1;
        } else {
            boolean v31;
            if (!v6_10) {
                v31 = v7_5;
            } else {
                v31 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1583522461, v2_0, -1, "com.yunke.helper.ui.newMain.material.screen.PopupActionItem (MaterialEditScreen.kt:575)");
            }
            boolean v0_19 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            boolean v6_13 = androidx.compose.ui.Modifier.Companion;
            int v16 = (v2_0 >> 3);
            int v24_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v7_9 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v6_13, p35, v13_1, ((v16 & 112) | 6)), v24_1.Ac(), v24_1.Bc(), 0, v24_1.Bc(), 4, 0);
            v13_1.startReplaceableGroup(693286680);
            boolean v0_0 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v0_19, v13_1, 48);
            v13_1.startReplaceableGroup(-1323940314);
            long v10_4 = ((androidx.compose.ui.unit.Density) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_3 = ((androidx.compose.ui.unit.LayoutDirection) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v15_0 = v14_0.getConstructor();
            int v7_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_9);
            if (v13_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_1.startReusableNode();
            if (!v13_1.getInserting()) {
                v13_1.useNode();
            } else {
                v13_1.createNode(v15_0);
            }
            int v7_1;
            v13_1.disableReusing();
            long v15_1 = androidx.compose.runtime.Updater.constructor-impl(v13_1);
            androidx.compose.runtime.Updater.set-impl(v15_1, v0_0, v14_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_1, v10_4, v14_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_1, v11_3, v14_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_1, v12_2, v14_0.getSetViewConfiguration());
            v13_1.enableReusing();
            v7_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_1)), v13_1, Integer.valueOf(0));
            v13_1.startReplaceableGroup(2058660585);
            boolean v0_8 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(p33, v13_1, (v2_0 & 14));
            int v2_4 = androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v6_13, v24_1.xc());
            if (!v31) {
                v7_1 = 0;
            } else {
                v7_1 = 1127481344;
            }
            boolean v0_9 = v6_13;
            androidx.compose.foundation.ImageKt.Image(v0_8, 0, androidx.compose.ui.draw.RotateKt.rotate(v2_4, v7_1), 0, 0, 0, 0, v13_1, 56, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_9, v24_1.yc()), v13_1, 6);
            v27 = v13_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(v4_3, 0, com.yunke.helper.compose.theme.AppColors.a.y1(), v24_1.Cc(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27, ((v16 & 14) | 3456), 0, 131058);
            v27.endReplaceableGroup();
            v27.endNode();
            v27.endReplaceableGroup();
            v27.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_2 = v31;
        }
        int v7_3 = v27.endRestartGroup();
        if (v7_3 != 0) {
            v7_3.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$PopupActionItem$2(p33, p34, p35, v4_2, p38, p39));
            return;
        } else {
            return;
        }
    }

    private static final void PopupDivider(androidx.compose.runtime.Composer p8, int p9)
    {
        androidx.compose.runtime.ScopeUpdateScope v8_1 = p8.startRestartGroup(-1624827437);
        if ((p9 == 0) && (v8_1.getSkipping())) {
            v8_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1624827437, p9, -1, "com.yunke.helper.ui.newMain.material.screen.PopupDivider (MaterialEditScreen.kt:611)");
            }
            int v1_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.ui.Modifier.Companion, 0, v1_1.Bc(), 1, 0), v1_1.wc()), v1_1.vc()), com.yunke.helper.compose.theme.AppColors.a.j2(), 0, 2, 0), v8_1, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v8_2 = v8_1.endRestartGroup();
        if (v8_2 != null) {
            v8_2.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$PopupDivider$1(p9));
            return;
        } else {
            return;
        }
    }

    private static final void SaveButton(kotlin.jvm.functions.Function0 p29, androidx.compose.ui.Modifier p30, androidx.compose.runtime.Composer p31, int p32, int p33)
    {
        int v5_2;
        boolean v4_4 = p31.startRestartGroup(-615208836);
        if ((p33 & 1) == 0) {
            if ((p32 & 14) != 0) {
                v5_2 = p32;
            } else {
                int v5_5;
                if (!v4_4.changedInstance(p29)) {
                    v5_5 = 2;
                } else {
                    v5_5 = 4;
                }
                v5_2 = (v5_5 | p32);
            }
        } else {
            v5_2 = (p32 | 6);
        }
        long v8_2;
        androidx.compose.ui.Modifier v7_0 = (p33 & 2);
        if (v7_0 == null) {
            if ((p32 & 112) != 0) {
                v8_2 = p30;
            } else {
                androidx.compose.ui.unit.Density v9_1;
                v8_2 = p30;
                if (!v4_4.changed(p30)) {
                    v9_1 = 16;
                } else {
                    v9_1 = 32;
                }
                v5_2 |= v9_1;
            }
        } else {
            v5_2 |= 48;
        }
        if (((v5_2 & 91) == 18) && (v4_4.getSkipping())) {
            v4_4.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v25 = v4_4;
            androidx.compose.ui.Modifier v3_8 = v8_2;
        } else {
            androidx.compose.ui.Modifier v7_1;
            if (v7_0 == null) {
                v7_1 = v8_2;
            } else {
                v7_1 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-615208836, v5_2, -1, "com.yunke.helper.ui.newMain.material.screen.SaveButton (MaterialEditScreen.kt:749)");
            }
            androidx.compose.ui.Modifier v3_11 = androidx.compose.ui.Alignment.Companion.getCenter();
            long v8_5 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v5_13 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v7_1, v8_5.U9(), 0, 2, 0), 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50)), com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditGradient, 0, 0, 6, 0), p29, v4_4, ((v5_2 << 3) & 112)), 0, v8_5.pa(), 1, 0);
            v4_4.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v3_12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_11, 0, v4_4, 6);
            v4_4.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v9_11 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_1 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.text.font.FontWeight v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v13_0 = v12_0.getConstructor();
            int v5_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_13);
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
            androidx.compose.runtime.Updater.set-impl(v13_1, v3_12, v12_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v9_11, v12_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_1, v12_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v11_2, v12_0.getSetViewConfiguration());
            v4_4.enableReusing();
            v5_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(0));
            v4_4.startReplaceableGroup(2058660585);
            v25 = v4_4;
            v3_8 = v7_1;
            androidx.compose.material3.TextKt.Text--4IGK_g("保 存", 0, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v8_5.S9(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25, 200070, 0, 131026);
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
            v4_2.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$SaveButton$2(p29, v3_8, p32, p33));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$EditTextField(String p0, kotlin.jvm.functions.Function1 p1, String p2, boolean p3, androidx.compose.runtime.Composer p4, int p5, int p6)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.EditTextField(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$FormCard(int p0, String p1, androidx.compose.ui.Modifier p2, kotlin.jvm.functions.Function3 p3, androidx.compose.runtime.Composer p4, int p5, int p6)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.FormCard(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$GroupField(String p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.GroupField(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MaterialEditContent(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState p0, boolean p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function0 p7, kotlin.jvm.functions.Function1 p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function0 p10, kotlin.jvm.functions.Function1 p11, kotlin.jvm.functions.Function0 p12, kotlin.jvm.functions.Function0 p13, kotlin.jvm.functions.Function0 p14, kotlin.jvm.functions.Function1 p15, kotlin.jvm.functions.Function0 p16, kotlin.jvm.functions.Function0 p17, kotlin.jvm.functions.Function1 p18, kotlin.jvm.functions.Function2 p19, kotlin.jvm.functions.Function1 p20, kotlin.jvm.functions.Function0 p21, kotlin.jvm.functions.Function2 p22, kotlin.jvm.functions.Function1 p23, androidx.compose.runtime.Composer p24, int p25, int p26, int p27, int p28)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditContent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28);
        return;
    }

    public static final synthetic void access$MaterialEditContent$lambda$23(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditContent$lambda$23(p0, p1);
        return;
    }

    public static final synthetic Integer access$MaterialEditContent$lambda$40$lambda$27(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditContent$lambda$40$lambda$27(p0);
    }

    public static final synthetic void access$MaterialEditContent$lambda$40$lambda$28(androidx.compose.runtime.MutableState p0, Integer p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditContent$lambda$40$lambda$28(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialEditScreenEmptyPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditScreenEmptyPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialEditScreenGroupSheetPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditScreenGroupSheetPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialEditScreenHasMessagesPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditScreenHasMessagesPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialMsgActionPopup(kotlin.jvm.functions.Function0 p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialMsgActionPopup(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$MessageCard(java.util.List p0, Integer p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function1 p5, androidx.compose.ui.Modifier p6, androidx.compose.runtime.Composer p7, int p8, int p9)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MessageCard(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static final synthetic void access$PopupActionItem(int p0, String p1, kotlin.jvm.functions.Function0 p2, boolean p3, androidx.compose.runtime.Composer p4, int p5, int p6)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.PopupActionItem(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$PopupDivider(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.PopupDivider(p0, p1);
        return;
    }

    public static final synthetic void access$SaveButton(kotlin.jvm.functions.Function0 p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.SaveButton(p0, p1, p2, p3, p4);
        return;
    }
}
