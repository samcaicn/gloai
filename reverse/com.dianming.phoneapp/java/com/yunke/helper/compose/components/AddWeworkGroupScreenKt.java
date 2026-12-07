package com.yunke.helper.compose.components;
public final class AddWeworkGroupScreenKt {

    public static final void CustomInput-gwO9Abs(String p39, kotlin.jvm.functions.Function1 p40, String p41, float p42, androidx.compose.runtime.Composer p43, int p44)
    {
        int v7_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "value");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "onValueChange");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "hintText");
        androidx.compose.runtime.ScopeUpdateScope v6_2 = p43.startRestartGroup(551575712);
        if ((p44 & 14) != 0) {
            v7_3 = p44;
        } else {
            int v7_5;
            if (!v6_2.changed(p39)) {
                v7_5 = 2;
            } else {
                v7_5 = 4;
            }
            v7_3 = (v7_5 | p44);
        }
        if ((p44 & 112) == 0) {
            int v9_3;
            if (!v6_2.changedInstance(p40)) {
                v9_3 = 16;
            } else {
                v9_3 = 32;
            }
            v7_3 |= v9_3;
        }
        if ((p44 & 896) == 0) {
            int v9_6;
            if (!v6_2.changed(p41)) {
                v9_6 = 128;
            } else {
                v9_6 = 256;
            }
            v7_3 |= v9_6;
        }
        if ((p44 & 7168) == 0) {
            int v9_9;
            if (!v6_2.changed(p42)) {
                v9_9 = 1024;
            } else {
                v9_9 = 2048;
            }
            v7_3 |= v9_9;
        }
        if (((v7_3 & 5851) == 1170) && (v6_2.getSkipping())) {
            v6_2.skipToGroupEnd();
            androidx.compose.runtime.Composer v16_0 = v6_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(551575712, v7_3, -1, "com.yunke.helper.compose.components.CustomInput (AddWeworkGroupScreen.kt:89)");
            }
            int v5_14 = com.yunke.helper.compose.theme.AppColors.a;
            v16_0 = v6_2;
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(p39, p40, androidx.compose.foundation.layout.SizeKt.heightIn-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v5_14.Q3(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)))), p42, 0, 2, int v13), 0, 0, androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(((androidx.compose.ui.text.TextStyle) v6_2.consume(androidx.compose.material3.TextKt.getLocalTextStyle())), v5_14.O3(), com.yunke.helper.compose.theme.AppDimensions.a.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194300, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v6_2, 708748886, 1, new com.yunke.helper.compose.components.AddWeworkGroupScreenKt$a(p39, p41, v7_3)), v16_0, ((100663296 | (v7_3 & 14)) | (v7_3 & 112)), 196608, 32472);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v6_3 = v16_0.endRestartGroup();
        if (v6_3 != null) {
            v6_3.updateScope(new com.yunke.helper.compose.components.AddWeworkGroupScreenKt$b(p39, p40, p41, p42, p44));
            return;
        } else {
            return;
        }
    }

    public static final void TaskEditView-K-sg0BM(String p44, String p45, long p46, boolean p48, String p49, String p50, kotlin.jvm.functions.Function1 p51, float p52, androidx.compose.ui.Modifier p53, androidx.compose.runtime.Composer p54, int p55, int p56)
    {
        boolean v4_0;
        long v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p51, "onValueChange");
        androidx.compose.ui.Modifier v1_2 = p54.startRestartGroup(1314249435);
        androidx.compose.ui.Modifier v2_21 = (p56 & 1);
        if (v2_21 == null) {
            if ((p55 & 14) != 0) {
                v3_1 = p44;
                v4_0 = p55;
            } else {
                boolean v4_2;
                v3_1 = p44;
                if (!v1_2.changed(p44)) {
                    v4_2 = 2;
                } else {
                    v4_2 = 4;
                }
                v4_0 = (v4_2 | p55);
            }
        } else {
            v4_0 = (p55 | 6);
            v3_1 = p44;
        }
        String v6_1;
        androidx.compose.runtime.ScopeUpdateScope v5_3 = (p56 & 2);
        if (v5_3 == null) {
            if ((p55 & 112) != 0) {
                v6_1 = p45;
            } else {
                String v7_3;
                v6_1 = p45;
                if (!v1_2.changed(p45)) {
                    v7_3 = 16;
                } else {
                    v7_3 = 32;
                }
                v4_0 |= v7_3;
            }
        } else {
            v4_0 |= 48;
        }
        long v9_0;
        String v7_5 = (p56 & 4);
        if (v7_5 == null) {
            if ((p55 & 896) != 0) {
                v9_0 = p46;
            } else {
                float v13_6;
                v9_0 = p46;
                if (!v1_2.changed(p46)) {
                    v13_6 = 128;
                } else {
                    v13_6 = 256;
                }
                v4_0 |= v13_6;
            }
        } else {
            v4_0 |= 384;
        }
        int v14_15;
        float v13_8 = (p56 & 8);
        if (v13_8 == 0) {
            if ((p55 & 7168) != 0) {
                v14_15 = p48;
            } else {
                long v15_17;
                v14_15 = p48;
                if (!v1_2.changed(p48)) {
                    v15_17 = 1024;
                } else {
                    v15_17 = 2048;
                }
                v4_0 |= v15_17;
            }
        } else {
            v4_0 |= 3072;
        }
        long v15_18 = (p56 & 16);
        if (v15_18 == 0) {
            if ((p55 & 57344) == 0) {
                long v17_10;
                if (!v1_2.changed(p49)) {
                    v17_10 = 8192;
                } else {
                    v17_10 = 16384;
                }
                v4_0 |= v17_10;
            }
        } else {
            v4_0 |= 24576;
        }
        long v17_11 = (p56 & 32);
        if (v17_11 == 0) {
            if ((p55 & 458752) == 0) {
                float v18_8;
                if (!v1_2.changed(p50)) {
                    v18_8 = 65536;
                } else {
                    v18_8 = 131072;
                }
                v4_0 |= v18_8;
            }
        } else {
            v4_0 |= 196608;
        }
        float v18_0;
        if ((p56 & 64) == 0) {
            if ((p55 & 3670016) == 0) {
                if (!v1_2.changedInstance(p51)) {
                    v18_0 = 524288;
                    v4_0 |= v18_0;
                } else {
                    v18_0 = 1048576;
                }
            }
        } else {
            v18_0 = 1572864;
        }
        float v18_3;
        androidx.compose.ui.Modifier v0_0 = (p56 & 128);
        if (v0_0 == null) {
            if ((p55 & 29360128) != 0) {
                v18_3 = v0_0;
            } else {
                int v19_1;
                v18_3 = v0_0;
                if (!v1_2.changed(p52)) {
                    v19_1 = 4194304;
                } else {
                    v19_1 = 8388608;
                }
                v4_0 |= v19_1;
            }
        } else {
            v4_0 |= 12582912;
        }
        int v19_4;
        androidx.compose.ui.Modifier v0_2 = (p56 & 256);
        if (v0_2 == null) {
            if ((p55 & 234881024) != 0) {
                v19_4 = v0_2;
            } else {
                int v20_1;
                v19_4 = v0_2;
                if (!v1_2.changed(p53)) {
                    v20_1 = 33554432;
                } else {
                    v20_1 = 67108864;
                }
                v4_0 |= v20_1;
            }
        } else {
            v4_0 |= 100663296;
        }
        if (((v4_0 & 191739611) == 38347922) && (v1_2.getSkipping())) {
            v1_2.skipToGroupEnd();
            String v7_0 = p50;
            float v13_0 = p52;
            androidx.compose.ui.Modifier v0_6 = p53;
            androidx.compose.ui.Modifier v2_1 = v6_1;
            androidx.compose.runtime.ScopeUpdateScope v5_0 = v14_15;
            String v6_0 = p49;
        } else {
            androidx.compose.ui.Modifier v0_7 = "";
            if (v2_21 != null) {
                v3_1 = "";
            }
            if (v5_3 != null) {
                v6_1 = "";
            }
            if (v7_5 != null) {
                v9_0 = com.yunke.helper.compose.theme.AppColors.a.N3();
            }
            androidx.compose.runtime.ScopeUpdateScope v5_1;
            if (v13_8 == 0) {
                v5_1 = v14_15;
            } else {
                v5_1 = 0;
            }
            String v7_1;
            if (v15_18 == 0) {
                v7_1 = p49;
            } else {
                v7_1 = "";
            }
            if (v17_11 == 0) {
                v0_7 = p50;
            }
            float v38;
            if (v18_3 == 0) {
                v38 = p52;
            } else {
                v38 = com.yunke.helper.compose.theme.AppDimensions.a.xf();
            }
            float v13_3;
            if (v19_4 == 0) {
                v13_3 = p53;
            } else {
                v13_3 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1314249435, v4_0, -1, "com.yunke.helper.compose.components.TaskEditView (AddWeworkGroupScreen.kt:37)");
            }
            androidx.compose.ui.Modifier v2_5;
            if (v6_1.length() <= 0) {
                v2_5 = 0;
            } else {
                v2_5 = 1;
            }
            String v46_1 = v0_7;
            com.yunke.helper.compose.theme.AppColors v39 = com.yunke.helper.compose.theme.AppColors.a;
            com.yunke.helper.compose.theme.AppDimensions v40 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function1 v45_1 = v2_5;
            androidx.compose.ui.Modifier v0_11 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v13_3, 0, 1, 0), v39.G0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v40.Ne())), v40.Xe());
            v1_2.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v2_9 = androidx.compose.ui.Alignment.Companion;
            int v14_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_9.getTopStart(), 0, v1_2, 0);
            v1_2.startReplaceableGroup(-1323940314);
            long v15_6 = ((androidx.compose.ui.unit.Density) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v48_1 = v0_11;
            androidx.compose.ui.Modifier v0_14 = ((androidx.compose.ui.unit.LayoutDirection) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v49_1 = v2_9;
            androidx.compose.ui.Modifier v2_12 = ((androidx.compose.ui.platform.ViewConfiguration) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v16_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v54_2 = v3_1;
            long v3_3 = v16_1.getConstructor();
            androidx.compose.runtime.ScopeUpdateScope v41 = v5_1;
            androidx.compose.runtime.ScopeUpdateScope v5_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v48_1);
            if (v1_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_2.startReusableNode();
            if (!v1_2.getInserting()) {
                v1_2.useNode();
            } else {
                v1_2.createNode(v3_3);
            }
            v1_2.disableReusing();
            long v3_4 = androidx.compose.runtime.Updater.constructor-impl(v1_2);
            androidx.compose.ui.Modifier v42 = v6_1;
            androidx.compose.runtime.Updater.set-impl(v3_4, v14_5, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_4, v15_6, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_4, v0_14, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_4, v2_12, v16_1.getSetViewConfiguration());
            v1_2.enableReusing();
            v5_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_2)), v1_2, Integer.valueOf(0));
            v1_2.startReplaceableGroup(2058660585);
            v1_2.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier v2_15 = androidx.compose.ui.Modifier.Companion;
            long v3_5 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.runtime.ScopeUpdateScope v5_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v3_5.getTop(), v49_1.getStart(), v1_2, 0);
            v1_2.startReplaceableGroup(-1323940314);
            String v6_10 = ((androidx.compose.ui.unit.Density) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_8 = ((androidx.compose.ui.unit.LayoutDirection) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v15_10 = ((androidx.compose.ui.platform.ViewConfiguration) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v0_20 = v16_1.getConstructor();
            androidx.compose.foundation.layout.Arrangement v50_1 = v3_5;
            long v3_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_15);
            if (v1_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_2.startReusableNode();
            if (!v1_2.getInserting()) {
                v1_2.useNode();
            } else {
                v1_2.createNode(v0_20);
            }
            v1_2.disableReusing();
            androidx.compose.ui.Modifier v0_21 = androidx.compose.runtime.Updater.constructor-impl(v1_2);
            String v43 = v7_1;
            androidx.compose.runtime.Updater.set-impl(v0_21, v5_5, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_21, v6_10, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_21, v14_8, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_21, v15_10, v16_1.getSetViewConfiguration());
            v1_2.enableReusing();
            v3_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_2)), v1_2, Integer.valueOf(0));
            v1_2.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_15, v40.cf()), v1_2, 6);
            androidx.compose.ui.Modifier v0_27 = v49_1.getCenterVertically();
            v1_2.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v0_28 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v50_1.getStart(), v0_27, v1_2, 48);
            v1_2.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ScopeUpdateScope v5_14 = ((androidx.compose.ui.unit.Density) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            String v6_15 = ((androidx.compose.ui.unit.LayoutDirection) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            String v7_8 = ((androidx.compose.ui.platform.ViewConfiguration) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_9 = v16_1.getConstructor();
            long v15_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_15);
            if (v1_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_2.startReusableNode();
            if (!v1_2.getInserting()) {
                v1_2.useNode();
            } else {
                v1_2.createNode(v14_9);
            }
            v1_2.disableReusing();
            int v14_10 = androidx.compose.runtime.Updater.constructor-impl(v1_2);
            androidx.compose.runtime.Updater.set-impl(v14_10, v0_28, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_10, v5_14, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_10, v6_15, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_10, v7_8, v16_1.getSetViewConfiguration());
            v1_2.enableReusing();
            v15_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_2)), v1_2, Integer.valueOf(0));
            v1_2.startReplaceableGroup(2058660585);
            v0_6 = v13_3;
            float v13_5 = v54_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(v13_5, 0, v39.O3(), v40.Ag(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v1_2, ((v4_0 & 14) | 200064), 0, 131026);
            v3_1 = v13_5;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v2_15, v40.cf()), v1_2, 6);
            v1_2.startReplaceableGroup(620360289);
            if (v41 != null) {
                androidx.compose.material3.TextKt.Text--4IGK_g("*", 0, v39.M3(), v40.Ag(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v1_2, 3462, 0, 131058);
            }
            long v15_15;
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            v1_2.endNode();
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            v1_2.startReplaceableGroup(620360545);
            if (v45_1 == null) {
                v15_15 = v9_0;
            } else {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_15, v40.wf()), v1_2, 6);
                v15_15 = v9_0;
                androidx.compose.material3.TextKt.Text--4IGK_g(v42, 0, v15_15, v40.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v1_2, ((((v4_0 >> 3) & 14) | 3072) | (v4_0 & 896)), 0, 131058);
            }
            androidx.compose.runtime.ScopeUpdateScope v5_25;
            v1_2.endReplaceableGroup();
            if (v45_1 == null) {
                v5_25 = v40.Se();
            } else {
                v5_25 = v40.wf();
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_15, v5_25), v1_2, 0);
            androidx.compose.ui.Modifier v2_17 = (v4_0 >> 12);
            float v47 = v38;
            com.yunke.helper.compose.components.AddWeworkGroupScreenKt.CustomInput-gwO9Abs(v43, p51, v46_1, v47, v1_2, ((v2_17 & 7168) | (((v4_0 >> 9) & 896) | ((v2_17 & 14) | ((v4_0 >> 15) & 112)))));
            androidx.compose.ui.Modifier v2_20 = v46_1;
            v13_0 = v47;
            v1_2.endReplaceableGroup();
            v1_2.endNode();
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            v1_2.endNode();
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v7_0 = v2_20;
            v9_0 = v15_15;
            v5_0 = v41;
            v2_1 = v42;
            v6_0 = v43;
        }
        int v14_16 = v1_2.endRestartGroup();
        if (v14_16 != 0) {
            v14_16.updateScope(new com.yunke.helper.compose.components.AddWeworkGroupScreenKt$c(v3_1, v2_1, v9_0, v5_0, v6_0, v7_0, p51, v13_0, v0_6, p55, p56));
            return;
        } else {
            return;
        }
    }

    public static final void TaskSwitch(boolean p35, String p36, kotlin.jvm.functions.Function1 p37, androidx.compose.ui.Modifier p38, androidx.compose.runtime.Composer p39, int p40, int p41)
    {
        androidx.compose.runtime.ScopeUpdateScope v2_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "onCheckedChange");
        androidx.compose.ui.Modifier v4_0 = p39.startRestartGroup(-1921210614);
        if ((p41 & 1) == 0) {
            if ((p40 & 14) != 0) {
                v2_8 = p40;
            } else {
                androidx.compose.runtime.ScopeUpdateScope v2_14;
                if (!v4_0.changed(p35)) {
                    v2_14 = 2;
                } else {
                    v2_14 = 4;
                }
                v2_8 = (v2_14 | p40);
            }
        } else {
            v2_8 = (p40 | 6);
        }
        if ((p41 & 2) == 0) {
            if ((p40 & 112) == 0) {
                int v3_13;
                if (!v4_0.changed(p36)) {
                    v3_13 = 16;
                } else {
                    v3_13 = 32;
                }
                v2_8 |= v3_13;
            }
        } else {
            v2_8 |= 48;
        }
        if ((p41 & 4) == 0) {
            if ((p40 & 896) == 0) {
                int v3_17;
                if (!v4_0.changedInstance(p37)) {
                    v3_17 = 128;
                } else {
                    v3_17 = 256;
                }
                v2_8 |= v3_17;
            }
        } else {
            v2_8 |= 384;
        }
        com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v5_8;
        int v3_18 = (p41 & 8);
        if (v3_18 == 0) {
            if ((p40 & 7168) != 0) {
                v5_8 = p38;
            } else {
                androidx.compose.ui.Modifier v6_7;
                v5_8 = p38;
                if (!v4_0.changed(p38)) {
                    v6_7 = 1024;
                } else {
                    v6_7 = 2048;
                }
                v2_8 |= v6_7;
            }
        } else {
            v2_8 |= 3072;
        }
        int v10 = v2_8;
        if (((v10 & 5851) == 1170) && (v4_0.getSkipping())) {
            v4_0.skipToGroupEnd();
            androidx.compose.ui.Modifier v11 = v5_8;
        } else {
            if (v3_18 == 0) {
                v11 = v5_8;
            } else {
                v11 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1921210614, v10, -1, "com.yunke.helper.compose.components.TaskSwitch (AddWeworkGroupScreen.kt:133)");
            }
            com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v5_9 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v0_14 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.G0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v5_9.Ne())), v5_9.Xe());
            androidx.compose.runtime.ScopeUpdateScope v2_0 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v4_0.startReplaceableGroup(693286680);
            androidx.compose.runtime.ScopeUpdateScope v2_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v2_0, v4_0, 48);
            v4_0.startReplaceableGroup(-1323940314);
            int v3_6 = ((androidx.compose.ui.unit.Density) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v5_3 = ((androidx.compose.ui.unit.LayoutDirection) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.foundation.layout.RowScopeInstance v13_0 = v12_0.getConstructor();
            boolean v0_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_14);
            if (v4_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_0.startReusableNode();
            if (!v4_0.getInserting()) {
                v4_0.useNode();
            } else {
                v4_0.createNode(v13_0);
            }
            v4_0.disableReusing();
            androidx.compose.foundation.layout.RowScopeInstance v13_1 = androidx.compose.runtime.Updater.constructor-impl(v4_0);
            androidx.compose.runtime.Updater.set-impl(v13_1, v2_1, v12_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v3_6, v12_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v5_3, v12_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v6_2, v12_0.getSetViewConfiguration());
            v4_0.enableReusing();
            v0_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_0)), v4_0, Integer.valueOf(0));
            v4_0.startReplaceableGroup(2058660585);
            int v19 = (v10 >> 3);
            com.yunke.helper.compose.components.Texts.a.a(p36, 0, 0, v4_0, ((v19 & 14) | 3072), 6);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v4_0, 0);
            androidx.compose.ui.Modifier v6_4 = v4_0;
            com.yunke.helper.compose.components.Switch.a.a(p35, p37, 0, 1, new com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle(0, 0, 0, 0, 0, 0, 0, 0, 255, 0), v6_4, ((199680 | (v10 & 14)) | (v19 & 112)), 4);
            v4_0 = v6_4;
            v4_0.endReplaceableGroup();
            v4_0.endNode();
            v4_0.endReplaceableGroup();
            v4_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v7_2 = v4_0.endRestartGroup();
        if (v7_2 != 0) {
            v7_2.updateScope(new com.yunke.helper.compose.components.AddWeworkGroupScreenKt$d(p35, p36, p37, v11, p40, p41));
            return;
        } else {
            return;
        }
    }

    public static final void TaskTimeSelection(String p18, String p19, kotlin.jvm.functions.Function0 p20, kotlin.jvm.functions.Function0 p21, androidx.compose.ui.Modifier p22, androidx.compose.runtime.Composer p23, int p24, int p25)
    {
        androidx.compose.ui.Modifier v2_0;
        com.yunke.helper.compose.components.AddWeworkGroupScreenKt$e v3_0;
        androidx.compose.runtime.Composer v11 = p23.startRestartGroup(-778314619);
        String v1_14 = (p25 & 1);
        if (v1_14 == null) {
            if ((p24 & 14) != 0) {
                v2_0 = p18;
                v3_0 = p24;
            } else {
                com.yunke.helper.compose.components.AddWeworkGroupScreenKt$e v3_2;
                v2_0 = p18;
                if (!v11.changed(p18)) {
                    v3_2 = 2;
                } else {
                    v3_2 = 4;
                }
                v3_0 = (v3_2 | p24);
            }
        } else {
            v3_0 = (p24 | 6);
            v2_0 = p18;
        }
        androidx.compose.ui.Modifier v5_6;
        kotlin.jvm.functions.Function0 v4_1 = (p25 & 2);
        if (v4_1 == null) {
            if ((p24 & 112) != 0) {
                v5_6 = p19;
            } else {
                String v7_13;
                v5_6 = p19;
                if (!v11.changed(p19)) {
                    v7_13 = 16;
                } else {
                    v7_13 = 32;
                }
                v3_0 |= v7_13;
            }
        } else {
            v3_0 |= 48;
        }
        androidx.compose.ui.Modifier v8_4;
        String v7_16 = (p25 & 4);
        if (v7_16 == null) {
            if ((p24 & 896) != 0) {
                v8_4 = p20;
            } else {
                kotlin.jvm.functions.Function0 v9_13;
                v8_4 = p20;
                if (!v11.changedInstance(p20)) {
                    v9_13 = 128;
                } else {
                    v9_13 = 256;
                }
                v3_0 |= v9_13;
            }
        } else {
            v3_0 |= 384;
        }
        int v10_10;
        kotlin.jvm.functions.Function0 v9_14 = (p25 & 8);
        if (v9_14 == null) {
            if ((p24 & 7168) != 0) {
                v10_10 = p21;
            } else {
                int v12_10;
                v10_10 = p21;
                if (!v11.changedInstance(p21)) {
                    v12_10 = 1024;
                } else {
                    v12_10 = 2048;
                }
                v3_0 |= v12_10;
            }
        } else {
            v3_0 |= 3072;
        }
        int v13_8;
        int v12_11 = (p25 & 16);
        if (v12_11 == 0) {
            if ((57344 & p24) != 0) {
                v13_8 = p22;
            } else {
                androidx.compose.ui.Modifier v14_1;
                v13_8 = p22;
                if (!v11.changed(p22)) {
                    v14_1 = 8192;
                } else {
                    v14_1 = 16384;
                }
                v3_0 |= v14_1;
            }
        } else {
            v3_0 |= 24576;
        }
        if (((46811 & v3_0) == 9362) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
            String v1_13 = v2_0;
            androidx.compose.ui.Modifier v2_2 = v5_6;
            com.yunke.helper.compose.components.AddWeworkGroupScreenKt$e v3_5 = v8_4;
            kotlin.jvm.functions.Function0 v4_2 = v10_10;
            androidx.compose.ui.Modifier v5_8 = v13_8;
        } else {
            androidx.compose.ui.Modifier v14_5 = "";
            if (v1_14 != null) {
                v2_0 = "";
            }
            if (v4_1 == null) {
                v14_5 = v5_6;
            }
            if (v7_16 != null) {
                v8_4 = com.yunke.helper.compose.components.AddWeworkGroupScreenKt$e.a;
            }
            String v1_16;
            if (v9_14 == null) {
                v1_16 = v10_10;
            } else {
                v1_16 = com.yunke.helper.compose.components.AddWeworkGroupScreenKt$f.a;
            }
            kotlin.jvm.functions.Function0 v4_0;
            if (v12_11 == 0) {
                v4_0 = v13_8;
            } else {
                v4_0 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-778314619, v3_0, -1, "com.yunke.helper.compose.components.TaskTimeSelection (AddWeworkGroupScreen.kt:163)");
            }
            androidx.compose.ui.Modifier v5_4 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.compose.components.AddWeworkGroupScreenKt$e v0_4 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_0, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.G0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v5_4.Ne())), v5_4.Xe());
            v11.startReplaceableGroup(733328855);
            String v7_6 = androidx.compose.ui.Alignment.Companion;
            kotlin.jvm.functions.Function0 v9_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v7_6.getTopStart(), 0, v11, 0);
            v11.startReplaceableGroup(-1323940314);
            int v13_2 = ((androidx.compose.ui.unit.Density) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_2 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_3 = ((androidx.compose.ui.platform.ViewConfiguration) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v16 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_1 = v16.getConstructor();
            com.yunke.helper.compose.components.AddWeworkGroupScreenKt$e v0_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_4);
            if (v11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11.startReusableNode();
            if (!v11.getInserting()) {
                v11.useNode();
            } else {
                v11.createNode(v10_1);
            }
            v11.disableReusing();
            int v10_2 = androidx.compose.runtime.Updater.constructor-impl(v11);
            kotlin.jvm.functions.Function0 v20_1 = v1_16;
            androidx.compose.runtime.Updater.set-impl(v10_2, v9_2, v16.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_2, v13_2, v16.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_2, v15_2, v16.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_2, v12_3, v16.getSetViewConfiguration());
            v11.enableReusing();
            v0_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11)), v11, Integer.valueOf(0));
            v11.startReplaceableGroup(2058660585);
            v11.startReplaceableGroup(-483455358);
            String v1_7 = androidx.compose.ui.Modifier.Companion;
            String v7_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v7_6.getStart(), v11, 0);
            v11.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function0 v9_9 = ((androidx.compose.ui.unit.Density) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_6 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_6 = ((androidx.compose.ui.platform.ViewConfiguration) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_3 = v16.getConstructor();
            int v15_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_7);
            if (v11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11.startReusableNode();
            if (!v11.getInserting()) {
                v11.useNode();
            } else {
                v11.createNode(v13_3);
            }
            v11.disableReusing();
            int v13_4 = androidx.compose.runtime.Updater.constructor-impl(v11);
            androidx.compose.runtime.Updater.set-impl(v13_4, v7_8, v16.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_4, v9_9, v16.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_4, v10_6, v16.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_4, v12_6, v16.getSetViewConfiguration());
            v11.enableReusing();
            v15_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11)), v11, Integer.valueOf(0));
            v11.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_7, v5_4.cf()), v11, 6);
            kotlin.jvm.functions.Function0 v9_10 = v8_4;
            com.yunke.helper.compose.components.AddWeworkGroupScreenKt.TimeSelectionItem("开始时间", v2_0, v9_10, 0, v11, ((((v3_0 << 3) & 112) | 6) | (v3_0 & 896)), 8);
            com.yunke.helper.compose.components.AddWeworkGroupScreenKt$e v0_19 = v9_10;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_7, v5_4.af()), v11, 6);
            kotlin.jvm.functions.Function0 v9_11 = v20_1;
            androidx.compose.ui.Modifier v8_1 = v14_5;
            com.yunke.helper.compose.components.AddWeworkGroupScreenKt.TimeSelectionItem("结束时间", v8_1, v9_11, 0, v11, (((v3_0 & 112) | 6) | ((v3_0 >> 3) & 896)), 8);
            v11.endReplaceableGroup();
            v11.endNode();
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            v11.endNode();
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_5 = v0_19;
            v1_13 = v2_0;
            v5_8 = v4_0;
            v2_2 = v8_1;
            v4_2 = v9_11;
        }
        androidx.compose.ui.Modifier v8_2 = v11.endRestartGroup();
        if (v8_2 != null) {
            v8_2.updateScope(new com.yunke.helper.compose.components.AddWeworkGroupScreenKt$g(v1_13, v2_2, v3_5, v4_2, v5_8, p24, p25));
            return;
        } else {
            return;
        }
    }

    public static final void TimeSelectionItem(String p39, String p40, kotlin.jvm.functions.Function0 p41, androidx.compose.ui.Modifier p42, androidx.compose.runtime.Composer p43, int p44, int p45)
    {
        androidx.compose.ui.Modifier v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "title");
        androidx.compose.runtime.Composer v13_6 = p43.startRestartGroup(-560468647);
        if ((p45 & 1) == 0) {
            if ((p44 & 14) != 0) {
                v2_1 = p44;
            } else {
                androidx.compose.ui.Modifier v2_9;
                if (!v13_6.changed(p39)) {
                    v2_9 = 2;
                } else {
                    v2_9 = 4;
                }
                v2_1 = (v2_9 | p44);
            }
        } else {
            v2_1 = (p44 | 6);
        }
        androidx.compose.ui.Modifier v4_1;
        androidx.compose.runtime.ScopeUpdateScope v3_0 = (p45 & 2);
        if (v3_0 == null) {
            if ((p44 & 112) != 0) {
                v4_1 = p40;
            } else {
                androidx.compose.ui.graphics.painter.Painter v6_10;
                v4_1 = p40;
                if (!v13_6.changed(p40)) {
                    v6_10 = 16;
                } else {
                    v6_10 = 32;
                }
                v2_1 |= v6_10;
            }
        } else {
            v2_1 |= 48;
        }
        int v7_10;
        androidx.compose.ui.graphics.painter.Painter v6_14 = (p45 & 4);
        if (v6_14 == null) {
            if ((p44 & 896) != 0) {
                v7_10 = p41;
            } else {
                androidx.compose.ui.Modifier v8_20;
                v7_10 = p41;
                if (!v13_6.changedInstance(p41)) {
                    v8_20 = 128;
                } else {
                    v8_20 = 256;
                }
                v2_1 |= v8_20;
            }
        } else {
            v2_1 |= 384;
        }
        int v9_12;
        androidx.compose.ui.Modifier v8_25 = (p45 & 8);
        if (v8_25 == null) {
            if ((p44 & 7168) != 0) {
                v9_12 = p42;
            } else {
                int v10_15;
                v9_12 = p42;
                if (!v13_6.changed(p42)) {
                    v10_15 = 1024;
                } else {
                    v10_15 = 2048;
                }
                v2_1 |= v10_15;
            }
        } else {
            v2_1 |= 3072;
        }
        if (((v2_1 & 5851) == 1170) && (v13_6.getSkipping())) {
            v13_6.skipToGroupEnd();
            androidx.compose.ui.Modifier v2_12 = v4_1;
            androidx.compose.runtime.ScopeUpdateScope v3_1 = v7_10;
            androidx.compose.ui.Modifier v4_2 = v9_12;
            androidx.compose.runtime.Composer v27_1 = v13_6;
        } else {
            androidx.compose.runtime.ScopeUpdateScope v3_2;
            if (v3_0 == null) {
                v3_2 = v4_1;
            } else {
                v3_2 = "";
            }
            androidx.compose.ui.Modifier v4_3;
            if (v6_14 == null) {
                v4_3 = v7_10;
            } else {
                v4_3 = com.yunke.helper.compose.components.AddWeworkGroupScreenKt$h.a;
            }
            androidx.compose.ui.Modifier v31;
            if (v8_25 == null) {
                v31 = v9_12;
            } else {
                v31 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-560468647, v2_1, -1, "com.yunke.helper.compose.components.TimeSelectionItem (AddWeworkGroupScreen.kt:195)");
            }
            v13_6.startReplaceableGroup(-483455358);
            boolean v0_28 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v32 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v2_15 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v0_28.getTop(), v32.getStart(), v13_6, 0);
            v13_6.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v8_2 = ((androidx.compose.ui.unit.Density) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_2 = ((androidx.compose.ui.unit.LayoutDirection) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v33 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_0 = v33.getConstructor();
            int v12_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v31);
            if (v13_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_6.startReusableNode();
            if (!v13_6.getInserting()) {
                v13_6.useNode();
            } else {
                v13_6.createNode(v11_0);
            }
            v13_6.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v13_6);
            androidx.compose.runtime.Updater.set-impl(v11_1, v2_15, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_2, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_2, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v10_2, v33.getSetViewConfiguration());
            v13_6.enableReusing();
            v12_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_6)), v13_6, Integer.valueOf(0));
            v13_6.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v8_4 = v32.getCenterVertically();
            v13_6.startReplaceableGroup(693286680);
            int v15_0 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Modifier v8_5 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v0_28.getStart(), v8_4, v13_6, 48);
            v13_6.startReplaceableGroup(-1323940314);
            int v10_6 = ((androidx.compose.ui.unit.Density) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_3 = ((androidx.compose.ui.unit.LayoutDirection) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_5 = ((androidx.compose.ui.platform.ViewConfiguration) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.graphics.painter.Painter v6_0 = v33.getConstructor();
            int v7_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v15_0);
            if (v13_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_6.startReusableNode();
            if (!v13_6.getInserting()) {
                v13_6.useNode();
            } else {
                v13_6.createNode(v6_0);
            }
            v13_6.disableReusing();
            androidx.compose.ui.graphics.painter.Painter v6_1 = androidx.compose.runtime.Updater.constructor-impl(v13_6);
            androidx.compose.runtime.Updater.set-impl(v6_1, v8_5, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v10_6, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v12_3, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v14_5, v33.getSetViewConfiguration());
            v13_6.enableReusing();
            v7_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_6)), v13_6, Integer.valueOf(0));
            v13_6.startReplaceableGroup(2058660585);
            androidx.compose.ui.graphics.painter.Painter v6_5 = new StringBuilder();
            v6_5.append("任务");
            v6_5.append(p39);
            com.yunke.helper.compose.theme.AppDimensions v35 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.compose.theme.AppColors v36 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.runtime.Composer v27_0 = v13_6;
            androidx.compose.foundation.layout.Arrangement v40_1 = v0_28;
            androidx.compose.ui.Modifier v2_10 = v15_0;
            androidx.compose.material3.TextKt.Text--4IGK_g(v6_5.toString(), 0, v36.O3(), v35.Ag(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_0, 200064, 0, 131026);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v2_10, v35.cf()), v27_0, 6);
            androidx.compose.material3.TextKt.Text--4IGK_g("*", 0, v36.M3(), v35.Ag(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_0, 3462, 0, 131058);
            androidx.compose.runtime.Composer v13_3 = v27_0;
            v13_3.endReplaceableGroup();
            v13_3.endNode();
            v13_3.endReplaceableGroup();
            v13_3.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_10, v35.Se()), v13_3, 6);
            boolean v0_5 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_10, 0, 1, 0), v36.Q3(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)))), 0, 0, 0, v4_3, 7, 0), v35.Ve());
            v13_3.startReplaceableGroup(733328855);
            androidx.compose.ui.graphics.painter.Painter v6_20 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v32.getTopStart(), 0, v13_3, 0);
            v13_3.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v8_18 = ((androidx.compose.ui.unit.Density) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_7 = ((androidx.compose.ui.unit.LayoutDirection) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_11 = ((androidx.compose.ui.platform.ViewConfiguration) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_3 = v33.getConstructor();
            boolean v0_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_5);
            if (v13_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_3.startReusableNode();
            if (!v13_3.getInserting()) {
                v13_3.useNode();
            } else {
                v13_3.createNode(v11_3);
            }
            v13_3.disableReusing();
            int v11_4 = androidx.compose.runtime.Updater.constructor-impl(v13_3);
            androidx.compose.runtime.Updater.set-impl(v11_4, v6_20, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_4, v8_18, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_4, v9_7, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_4, v10_11, v33.getSetViewConfiguration());
            v13_3.enableReusing();
            v0_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_3)), v13_3, Integer.valueOf(0));
            v13_3.startReplaceableGroup(2058660585);
            boolean v0_9 = v32.getCenterVertically();
            v13_3.startReplaceableGroup(693286680);
            boolean v0_10 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v40_1.getStart(), v0_9, v13_3, 48);
            v13_3.startReplaceableGroup(-1323940314);
            androidx.compose.ui.graphics.painter.Painter v6_30 = ((androidx.compose.ui.unit.Density) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_13 = ((androidx.compose.ui.unit.LayoutDirection) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v8_24 = ((androidx.compose.ui.platform.ViewConfiguration) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_9 = v33.getConstructor();
            int v10_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_10);
            if (v13_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_3.startReusableNode();
            if (!v13_3.getInserting()) {
                v13_3.useNode();
            } else {
                v13_3.createNode(v9_9);
            }
            androidx.compose.ui.graphics.painter.Painter v6_32;
            v13_3.disableReusing();
            int v9_10 = androidx.compose.runtime.Updater.constructor-impl(v13_3);
            androidx.compose.runtime.Updater.set-impl(v9_10, v0_10, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_10, v6_30, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_10, v7_13, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_10, v8_24, v33.getSetViewConfiguration());
            v13_3.enableReusing();
            v10_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_3)), v13_3, Integer.valueOf(0));
            v13_3.startReplaceableGroup(2058660585);
            if (v3_2.length() != 0) {
                v6_32 = v3_2;
            } else {
                boolean v0_19 = new StringBuilder();
                v0_19.append("请选择");
                v0_19.append(p39);
                v6_32 = v0_19.toString();
            }
            int v7_15;
            int v10_13 = v35.xg();
            if (v3_2.length() != 0) {
                v7_15 = v36.O3();
            } else {
                v7_15 = v36.J3();
            }
            v27_1 = v13_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(v6_32, androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v2_10, 1065353216, 0, 2, 0), v7_15, v10_13, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_1, 3072, 0, 131056);
            androidx.compose.runtime.Composer v13_5 = v27_1;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231928, v13_5, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_10, v35.Ve()), 0, 0, 0, 0, v13_5, 440, 120);
            v27_1.endReplaceableGroup();
            v27_1.endNode();
            v27_1.endReplaceableGroup();
            v27_1.endReplaceableGroup();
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
            v2_12 = v3_2;
            v3_1 = v4_3;
            v4_2 = v31;
        }
        int v7_19 = v27_1.endRestartGroup();
        if (v7_19 != 0) {
            v7_19.updateScope(new com.yunke.helper.compose.components.AddWeworkGroupScreenKt$i(p39, v2_12, v3_1, v4_2, p44, p45));
            return;
        } else {
            return;
        }
    }

    public static final void showEditView(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.Composer v6 = p9.startRestartGroup(-782046376);
        if ((p10 == 0) && (v6.getSkipping())) {
            v6.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-782046376, p10, -1, "com.yunke.helper.compose.components.showEditView (AddWeworkGroupScreen.kt:242)");
            }
            com.yunke.helper.compose.components.AddWeworkGroupScreenKt.TaskTimeSelection(0, 0, 0, 0, 0, v6, 0, 31);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_3 = v6.endRestartGroup();
        if (v9_3 != null) {
            v9_3.updateScope(new com.yunke.helper.compose.components.AddWeworkGroupScreenKt$j(p10));
            return;
        } else {
            return;
        }
    }
}
