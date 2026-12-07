package com.yunke.helper.ui.newMain.screen;
public final class TaskCardComponentsKt {
    private static final androidx.compose.foundation.shape.RoundedCornerShape TaskActionShape;
    private static final androidx.compose.foundation.shape.RoundedCornerShape TaskBarShape;
    private static final androidx.compose.ui.graphics.Brush TaskBrandBrush;
    private static final androidx.compose.foundation.shape.RoundedCornerShape TaskCardShape;
    private static final androidx.compose.ui.graphics.Brush TaskGlassCardBrush;
    private static final androidx.compose.ui.graphics.Brush TaskNeedBtnBrush;
    private static final androidx.compose.foundation.shape.RoundedCornerShape TaskTagShape;
    private static final androidx.compose.ui.graphics.Brush TaskTitleBrush;
    private static final androidx.compose.ui.graphics.Brush TaskTodoBarBrush;

    static TaskCardComponentsKt()
    {
        androidx.compose.foundation.shape.RoundedCornerShape v0_0 = androidx.compose.ui.graphics.Brush.Companion;
        com.yunke.helper.compose.theme.AppColors v7 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskGlassCardBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.S3()), androidx.compose.ui.graphics.Color.box-impl(v7.R3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskTitleBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.X3()), androidx.compose.ui.graphics.Color.box-impl(v7.A3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskBrandBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.K0()), androidx.compose.ui.graphics.Color.box-impl(v7.J0())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskTodoBarBrush = androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.K0()), androidx.compose.ui.graphics.Color.box-impl(v7.J0())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskNeedBtnBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.Z2()), androidx.compose.ui.graphics.Color.box-impl(v7.Y2())})), 0, 0, 0, 14, 0);
        androidx.compose.foundation.shape.RoundedCornerShape v0_4 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskCardShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_4.Of());
        com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskTagShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50);
        com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskActionShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50);
        com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskBarShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_4.Jf());
        return;
    }

    public static final void TaskActionButton-OadGlvw(String p38, long p39, androidx.compose.ui.graphics.Brush p41, int p42, kotlin.jvm.functions.Function0 p43, androidx.compose.ui.Modifier p44, androidx.compose.runtime.Composer p45, int p46, int p47)
    {
        androidx.compose.ui.graphics.painter.Painter v4_7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "textBrush");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "onClick");
        androidx.compose.runtime.Composer v11_0 = p45.startRestartGroup(838857516);
        if ((p47 & 1) == 0) {
            if ((p46 & 14) != 0) {
                v4_7 = p46;
            } else {
                androidx.compose.ui.graphics.painter.Painter v4_15;
                if (!v11_0.changed(p38)) {
                    v4_15 = 2;
                } else {
                    v4_15 = 4;
                }
                v4_7 = (v4_15 | p46);
            }
        } else {
            v4_7 = (p46 | 6);
        }
        int v13_7;
        if ((p47 & 2) == 0) {
            v13_7 = p39;
            if ((p46 & 112) == 0) {
                int v5_14;
                if (!v11_0.changed(p39)) {
                    v5_14 = 16;
                } else {
                    v5_14 = 32;
                }
                v4_7 |= v5_14;
            }
        } else {
            v4_7 |= 48;
            v13_7 = p39;
        }
        if ((p47 & 4) == 0) {
            if ((p46 & 896) == 0) {
                int v5_18;
                if (!v11_0.changed(p41)) {
                    v5_18 = 128;
                } else {
                    v5_18 = 256;
                }
                v4_7 |= v5_18;
            }
        } else {
            v4_7 |= 384;
        }
        if ((p47 & 8) == 0) {
            if ((p46 & 7168) == 0) {
                int v5_22;
                if (!v11_0.changed(p42)) {
                    v5_22 = 1024;
                } else {
                    v5_22 = 2048;
                }
                v4_7 |= v5_22;
            }
        } else {
            v4_7 |= 3072;
        }
        if ((p47 & 16) == 0) {
            if ((57344 & p46) == 0) {
                int v5_27;
                if (!v11_0.changedInstance(p43)) {
                    v5_27 = 8192;
                } else {
                    v5_27 = 16384;
                }
                v4_7 |= v5_27;
            }
        } else {
            v4_7 |= 24576;
        }
        int v7_13;
        int v5_28 = (p47 & 32);
        if (v5_28 == 0) {
            if ((458752 & p46) != 0) {
                v7_13 = p44;
            } else {
                int v8_7;
                v7_13 = p44;
                if (!v11_0.changed(p44)) {
                    v8_7 = 65536;
                } else {
                    v8_7 = 131072;
                }
                v4_7 |= v8_7;
            }
        } else {
            v4_7 |= 196608;
        }
        if (((374491 & v4_7) == 74898) && (v11_0.getSkipping())) {
            v11_0.skipToGroupEnd();
            int v2_2 = p42;
        } else {
            int v5_0;
            if (v5_28 == 0) {
                v5_0 = v7_13;
            } else {
                v5_0 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(838857516, v4_7, -1, "com.yunke.helper.ui.newMain.screen.TaskActionButton (TaskCardComponents.kt:262)");
            }
            androidx.compose.ui.graphics.Brush v33 = v4_7;
            int v34 = v5_0;
            float v3_5 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(v5_0, 0, 0, 3, 0), com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskActionShape), v13_7, 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 11)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 6)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), 0, 0, 0, p43, 7, 0);
            androidx.compose.ui.graphics.painter.Painter v4_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getCenter();
            int v5_3 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v11_0.startReplaceableGroup(693286680);
            androidx.compose.ui.graphics.painter.Painter v4_5 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v4_4, v5_3, v11_0, 54);
            v11_0.startReplaceableGroup(-1323940314);
            int v5_7 = ((androidx.compose.ui.unit.Density) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v6_5 = ((androidx.compose.ui.unit.LayoutDirection) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_11 = ((androidx.compose.ui.platform.ViewConfiguration) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_3 = v8_3.getConstructor();
            float v3_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_5);
            if (v11_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_0.startReusableNode();
            if (!v11_0.getInserting()) {
                v11_0.useNode();
            } else {
                v11_0.createNode(v9_3);
            }
            v11_0.disableReusing();
            int v9_4 = androidx.compose.runtime.Updater.constructor-impl(v11_0);
            androidx.compose.runtime.Updater.set-impl(v9_4, v4_5, v8_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_4, v5_7, v8_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_4, v6_5, v8_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_4, v7_11, v8_3.getSetViewConfiguration());
            v11_0.enableReusing();
            v3_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_0)), v11_0, Integer.valueOf(0));
            v11_0.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppDimensions v35 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.runtime.Composer v21_2 = v11_0;
            androidx.compose.material.TextKt.Text--4IGK_g(p38, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(p41, 0, v35.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554426, 0), v21_2, (v33 & 14), 0, 65534);
            v11_0 = v21_2;
            boolean v0_1 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_1, v35.cf()), v11_0, 6);
            v2_2 = p42;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p42, v11_0, ((v33 >> 9) & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v0_1, v35.Gf(), v35.Ff()), 0, 0, 0, 0, v11_0, 440, 120);
            v11_0.endReplaceableGroup();
            v11_0.endNode();
            v11_0.endReplaceableGroup();
            v11_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v7_13 = v34;
        }
        int v10_2 = v11_0.endRestartGroup();
        if (v10_2 != 0) {
            v10_2.updateScope(new com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt$TaskActionButton$2(p38, p39, p41, v2_2, p43, v7_13, p46, p47));
            return;
        } else {
            return;
        }
    }

    public static final void TaskCard(com.yunke.helper.ui.newMain.model.TaskCardUiModel p75, String p76, boolean p77, kotlin.jvm.functions.Function1 p78, boolean p79, String p80, androidx.compose.ui.Modifier p81, androidx.compose.runtime.Composer p82, int p83, int p84)
    {
        String v6_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p75, "card");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p76, "tagText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p78, "onTaskAction");
        boolean v5_2 = p82.startRestartGroup(-269136656);
        if ((p84 & 1) == 0) {
            if ((p83 & 14) != 0) {
                v6_0 = p83;
            } else {
                String v6_9;
                if (!v5_2.changed(p75)) {
                    v6_9 = 2;
                } else {
                    v6_9 = 4;
                }
                v6_0 = (v6_9 | p83);
            }
        } else {
            v6_0 = (p83 | 6);
        }
        if ((p84 & 2) == 0) {
            if ((p83 & 112) == 0) {
                androidx.compose.ui.Modifier v7_5;
                if (!v5_2.changed(p76)) {
                    v7_5 = 16;
                } else {
                    v7_5 = 32;
                }
                v6_0 |= v7_5;
            }
        } else {
            v6_0 |= 48;
        }
        if ((p84 & 4) == 0) {
            if ((p83 & 896) == 0) {
                androidx.compose.ui.Modifier v7_22;
                if (!v5_2.changed(p77)) {
                    v7_22 = 128;
                } else {
                    v7_22 = 256;
                }
                v6_0 |= v7_22;
            }
        } else {
            v6_0 |= 384;
        }
        if ((p84 & 8) == 0) {
            if ((p83 & 7168) == 0) {
                androidx.compose.ui.Modifier v7_26;
                if (!v5_2.changedInstance(p78)) {
                    v7_26 = 1024;
                } else {
                    v7_26 = 2048;
                }
                v6_0 |= v7_26;
            }
        } else {
            v6_0 |= 3072;
        }
        String v9_7;
        androidx.compose.ui.Modifier v7_27 = (p84 & 16);
        if (v7_27 == null) {
            if ((57344 & p83) != 0) {
                v9_7 = p79;
            } else {
                int v10_16;
                v9_7 = p79;
                if (!v5_2.changed(p79)) {
                    v10_16 = 8192;
                } else {
                    v10_16 = 16384;
                }
                v6_0 |= v10_16;
            }
        } else {
            v6_0 |= 24576;
        }
        long v11_26;
        int v10_20 = (p84 & 32);
        if (v10_20 == 0) {
            if ((458752 & p83) != 0) {
                v11_26 = p80;
            } else {
                int v12_43;
                v11_26 = p80;
                if (!v5_2.changed(p80)) {
                    v12_43 = 65536;
                } else {
                    v12_43 = 131072;
                }
                v6_0 |= v12_43;
            }
        } else {
            v6_0 |= 196608;
        }
        long v13_1;
        int v12_46 = (p84 & 64);
        if (v12_46 == 0) {
            if ((3670016 & p83) != 0) {
                v13_1 = p81;
            } else {
                int v14_30;
                v13_1 = p81;
                if (!v5_2.changed(p81)) {
                    v14_30 = 524288;
                } else {
                    v14_30 = 1048576;
                }
                v6_0 |= v14_30;
            }
        } else {
            v6_0 |= 1572864;
        }
        if (((2995931 & v6_0) == 599186) && (v5_2.getSkipping())) {
            v5_2.skipToGroupEnd();
            boolean v30_0 = v5_2;
            boolean v5_0 = v9_7;
            String v6_1 = v11_26;
            androidx.compose.ui.Modifier v7_0 = v13_1;
        } else {
            androidx.compose.ui.Modifier v7_1;
            if (v7_27 == null) {
                v7_1 = v9_7;
            } else {
                v7_1 = 1;
            }
            String v9_0;
            if (v10_20 == 0) {
                v9_0 = v11_26;
            } else {
                v9_0 = "";
            }
            int v10_0;
            if (v12_46 == 0) {
                v10_0 = v13_1;
            } else {
                v10_0 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-269136656, v6_0, -1, "com.yunke.helper.ui.newMain.screen.TaskCard (TaskCardComponents.kt:88)");
            }
            com.yunke.helper.compose.theme.AppDimensions v34 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v17_0 = com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskCardShape;
            com.yunke.helper.compose.theme.AppColors v35 = com.yunke.helper.compose.theme.AppColors.a;
            int v12_3 = androidx.compose.foundation.layout.IntrinsicKt.height(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v10_0, 0, 1, 0), v34.jg(), v17_0, 0, v35.R0(), v35.R0(), 4, 0), v17_0), v35.a3(), 0, 2, 0), androidx.compose.foundation.layout.IntrinsicSize.Min);
            v5_2.startReplaceableGroup(693286680);
            androidx.compose.foundation.layout.Arrangement v36 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v37 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v80_1 = v12_3;
            long v13_6 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v36.getStart(), v37.getTop(), v5_2, 0);
            v5_2.startReplaceableGroup(-1323940314);
            int v15_7 = ((androidx.compose.ui.unit.Density) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_7 = ((androidx.compose.ui.unit.LayoutDirection) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            boolean v0_4 = ((androidx.compose.ui.platform.ViewConfiguration) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v38 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v11_3 = v38.getConstructor();
            int v14_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v80_1);
            if (v5_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_2.startReusableNode();
            if (!v5_2.getInserting()) {
                v5_2.useNode();
            } else {
                v5_2.createNode(v11_3);
            }
            v5_2.disableReusing();
            long v11_4 = androidx.compose.runtime.Updater.constructor-impl(v5_2);
            String v39 = v6_0;
            androidx.compose.runtime.Updater.set-impl(v11_4, v13_6, v38.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_4, v15_7, v38.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_4, v12_7, v38.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_4, v0_4, v38.getSetViewConfiguration());
            v5_2.enableReusing();
            v14_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_2)), v5_2, Integer.valueOf(0));
            v5_2.startReplaceableGroup(2058660585);
            long v18_4 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            v5_2.startReplaceableGroup(-665984741);
            if (v7_1 != null) {
                boolean v0_11;
                long v11_5 = androidx.compose.ui.Modifier.Companion;
                int v19_2 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(v11_5, 0, 1, 0), 0, v34.If(), 1, 0), v34.Kf()), com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskBarShape);
                if (!p77) {
                    v0_11 = com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskTodoBarBrush;
                } else {
                    v0_11 = new androidx.compose.ui.graphics.SolidColor(v35.u3(), 0);
                }
                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background$default(v19_2, v0_11, 0, 0, 6, 0), v5_2, 0);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v11_5, v34.Hf()), v5_2, 6);
            }
            int v12_15;
            v5_2.endReplaceableGroup();
            int v19_3 = androidx.compose.ui.Modifier.Companion;
            boolean v0_16 = androidx.compose.foundation.layout.RowScope.weight$default(v18_4, v19_3, 1065353216, 0, 2, 0);
            long v11_6 = v19_3;
            if (v7_1 == null) {
                v12_15 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 14));
            } else {
                v12_15 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 0));
            }
            boolean v0_17 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(v0_16, v12_15, v34.Nf(), v34.Mf(), v34.Lf());
            v5_2.startReplaceableGroup(-483455358);
            int v12_19 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v36.getTop(), v37.getStart(), v5_2, 0);
            v5_2.startReplaceableGroup(-1323940314);
            long v13_14 = ((androidx.compose.ui.unit.Density) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_10 = ((androidx.compose.ui.unit.LayoutDirection) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_12 = ((androidx.compose.ui.platform.ViewConfiguration) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            String v6_13 = v38.getConstructor();
            boolean v0_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_17);
            if (v5_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_2.startReusableNode();
            if (!v5_2.getInserting()) {
                v5_2.useNode();
            } else {
                v5_2.createNode(v6_13);
            }
            v5_2.disableReusing();
            String v6_14 = androidx.compose.runtime.Updater.constructor-impl(v5_2);
            boolean v40 = v7_1;
            androidx.compose.runtime.Updater.set-impl(v6_14, v12_19, v38.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_14, v13_14, v38.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_14, v14_10, v38.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_14, v15_12, v38.getSetViewConfiguration());
            v5_2.enableReusing();
            v0_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_2)), v5_2, Integer.valueOf(0));
            v5_2.startReplaceableGroup(2058660585);
            boolean v0_20 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_6, 0, 1, 0);
            String v6_17 = v37.getCenterVertically();
            v5_2.startReplaceableGroup(693286680);
            String v6_18 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v36.getStart(), v6_17, v5_2, 48);
            v5_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v7_17 = ((androidx.compose.ui.unit.Density) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_15 = ((androidx.compose.ui.unit.LayoutDirection) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_24 = ((androidx.compose.ui.platform.ViewConfiguration) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_12 = v38.getConstructor();
            boolean v0_21 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_20);
            if (v5_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_2.startReusableNode();
            if (!v5_2.getInserting()) {
                v5_2.useNode();
            } else {
                v5_2.createNode(v14_12);
            }
            v5_2.disableReusing();
            int v14_13 = androidx.compose.runtime.Updater.constructor-impl(v5_2);
            androidx.compose.runtime.Updater.set-impl(v14_13, v6_18, v38.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_13, v7_17, v38.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_13, v15_15, v38.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_13, v12_24, v38.getSetViewConfiguration());
            v5_2.enableReusing();
            v0_21.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_2)), v5_2, Integer.valueOf(0));
            v5_2.startReplaceableGroup(2058660585);
            int v19_8 = v11_6;
            boolean v0_23 = androidx.compose.foundation.layout.RowScope.weight$default(v18_4, v19_8, 1065353216, 0, 2, 0);
            String v6_24 = v18_4;
            androidx.compose.ui.Modifier v7_21 = v19_8;
            long v11_7 = v37.getCenterVertically();
            v5_2.startReplaceableGroup(693286680);
            long v11_8 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v36.getStart(), v11_7, v5_2, 48);
            v5_2.startReplaceableGroup(-1323940314);
            int v15_18 = ((androidx.compose.ui.unit.Density) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_29 = ((androidx.compose.ui.unit.LayoutDirection) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v13_22 = ((androidx.compose.ui.platform.ViewConfiguration) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_15 = v38.getConstructor();
            boolean v0_24 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_23);
            if (v5_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_2.startReusableNode();
            if (!v5_2.getInserting()) {
                v5_2.useNode();
            } else {
                v5_2.createNode(v14_15);
            }
            v5_2.disableReusing();
            int v14_16 = androidx.compose.runtime.Updater.constructor-impl(v5_2);
            androidx.compose.runtime.Updater.set-impl(v14_16, v11_8, v38.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_16, v15_18, v38.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_16, v12_29, v38.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_16, v13_22, v38.getSetViewConfiguration());
            v5_2.enableReusing();
            v0_24.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_2)), v5_2, Integer.valueOf(0));
            v5_2.startReplaceableGroup(2058660585);
            String v8_8 = v9_0;
            boolean v30_1 = v5_2;
            boolean v5_3 = v10_0;
            androidx.compose.material.TextKt.Text--4IGK_g(p75.k(), v6_24.weight(v7_21, 1065353216, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskTitleBrush, 0, v34.Ag(), androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0), v30_1, 0, 3120, 55292);
            String v9_2 = v30_1;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v7_21, v34.tf()), v9_2, 6);
            com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskTagCapsule(p76, p77, v9_2, ((v39 >> 3) & 126));
            v9_2.endReplaceableGroup();
            v9_2.endNode();
            v9_2.endReplaceableGroup();
            v9_2.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v7_21, v34.tf()), v9_2, 6);
            int v10_8 = p75.j();
            long v11_15 = new StringBuilder();
            v11_15.append(v10_8);
            v11_15.append(v8_8);
            androidx.compose.material.TextKt.Text--4IGK_g(v11_15.toString(), 0, v35.y3(), v34.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v30_1, 3456, 3072, 122866);
            String v9_6 = v30_1;
            v9_6.endReplaceableGroup();
            v9_6.endNode();
            v9_6.endReplaceableGroup();
            v9_6.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v7_21, v34.zf()), v9_6, 6);
            androidx.compose.material.TextKt.Text--4IGK_g(p75.l(), 0, v35.o3(), v34.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v30_1, 3456, 0, 131058);
            String v9_9 = v30_1;
            boolean v0_31 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v7_21, 0, 1, 0);
            v9_9.startReplaceableGroup(733328855);
            String v6_29 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v37.getTopStart(), 0, v9_9, 0);
            v9_9.startReplaceableGroup(-1323940314);
            int v12_34 = ((androidx.compose.ui.unit.Density) v9_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v13_29 = ((androidx.compose.ui.unit.LayoutDirection) v9_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_20 = ((androidx.compose.ui.platform.ViewConfiguration) v9_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_21 = v38.getConstructor();
            boolean v0_32 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_31);
            if (v9_9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_9.startReusableNode();
            if (!v9_9.getInserting()) {
                v9_9.useNode();
            } else {
                v9_9.createNode(v15_21);
            }
            String v6_35;
            int v10_19;
            int v12_35;
            int v14_21;
            v9_9.disableReusing();
            int v15_22 = androidx.compose.runtime.Updater.constructor-impl(v9_9);
            androidx.compose.runtime.Updater.set-impl(v15_22, v6_29, v38.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_22, v12_34, v38.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_22, v13_29, v38.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_22, v14_20, v38.getSetViewConfiguration());
            v9_9.enableReusing();
            v0_32.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_9)), v9_9, Integer.valueOf(0));
            v9_9.startReplaceableGroup(2058660585);
            boolean v0_35 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            if (!p77) {
                v12_35 = v35.X2();
                v6_35 = com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskBrandBrush;
                v10_19 = "去完成";
                v14_21 = 2131231885;
            } else {
                v12_35 = v35.W2();
                v6_35 = com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskNeedBtnBrush;
                v10_19 = "去处理";
                v14_21 = 2131231887;
            }
            int v12_36 = v6_35;
            String v6_36 = v14_21;
            long v13_30 = v12_35;
            v9_9.startReplaceableGroup(511388516);
            int v15_25 = (v9_9.changed(p75) | v9_9.changed(p78));
            long v11_20 = v9_9.rememberedValue();
            if ((v15_25 != 0) || (v11_20 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v11_20 = new com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt$TaskCard$1$1$2$onActionClick$1$1(p78, p75);
                v9_9.updateRememberedValue(v11_20);
            }
            v9_9.endReplaceableGroup();
            int v16_6 = v9_9;
            com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskActionButton-OadGlvw(v10_19, v13_30, v12_36, v6_36, ((kotlin.jvm.functions.Function0) v11_20), v0_35.align(v7_21, v37.getCenterEnd()), v16_6, 0, 0);
            String v9_11 = v16_6;
            boolean v0_38 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v0_35.align(v7_21, v37.getCenterStart()), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)), 0, 0, 13, 0);
            int v10_23 = v37.getCenterVertically();
            v9_11.startReplaceableGroup(693286680);
            int v10_24 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v36.getStart(), v10_23, v9_11, 48);
            v9_11.startReplaceableGroup(-1323940314);
            String v6_40 = ((androidx.compose.ui.unit.Density) v9_11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v11_30 = ((androidx.compose.ui.unit.LayoutDirection) v9_11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_42 = ((androidx.compose.ui.platform.ViewConfiguration) v9_11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v13_33 = v38.getConstructor();
            boolean v0_39 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_38);
            if (v9_11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_11.startReusableNode();
            if (!v9_11.getInserting()) {
                v9_11.useNode();
            } else {
                v9_11.createNode(v13_33);
            }
            v9_11.disableReusing();
            long v13_34 = androidx.compose.runtime.Updater.constructor-impl(v9_11);
            androidx.compose.runtime.Updater.set-impl(v13_34, v10_24, v38.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_34, v6_40, v38.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_34, v11_30, v38.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_34, v12_42, v38.getSetViewConfiguration());
            v9_11.enableReusing();
            v0_39.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_11)), v9_11, Integer.valueOf(0));
            v9_11.startReplaceableGroup(2058660585);
            int v16_8 = v9_11;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231889, v9_11, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v7_21, v34.Vf()), 0, 0, 0, 0, v16_8, 440, 120);
            String v9_13 = v16_8;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v7_21, v34.nf()), v9_13, 6);
            v30_0 = v9_13;
            androidx.compose.material.TextKt.Text--4IGK_g(p75.h(), 0, v35.y3(), v34.vg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v30_0, 3456, 0, 131058);
            v30_0.endReplaceableGroup();
            v30_0.endNode();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            v30_0.endNode();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            v30_0.endNode();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            v30_0.endNode();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v7_0 = v5_3;
            v6_1 = v8_8;
            v5_0 = v40;
        }
        int v10_28 = v30_0.endRestartGroup();
        if (v10_28 != 0) {
            v10_28.updateScope(new com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt$TaskCard$2(p75, p76, p77, p78, v5_0, v6_1, v7_0, p83, p84));
            return;
        } else {
            return;
        }
    }

    private static final void TaskCardPreview(androidx.compose.runtime.Composer p16, int p17)
    {
        androidx.compose.runtime.Composer v9 = p16.startRestartGroup(1309885018);
        if ((p17 == 0) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1309885018, p17, -1, "com.yunke.helper.ui.newMain.screen.TaskCardPreview (TaskCardComponents.kt:304)");
            }
            com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt$TaskCardPreview$2 v2_4 = new com.yunke.helper.ui.newMain.model.TaskCardUiModel;
            v2_4("key_preview", "七夕客户关怀", "素材快捷群发", "今日09:00", "李经理");
            boolean v1_7 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.b3(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)));
            String v3_13 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)));
            v9.startReplaceableGroup(-483455358);
            String v3_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v3_13, androidx.compose.ui.Alignment.Companion.getStart(), v9, 6);
            v9.startReplaceableGroup(-1323940314);
            int v4_15 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt$TaskCardPreview$1$3 v5_7 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_3 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            String v7_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v8_1 = v7_3.getConstructor();
            boolean v1_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_7);
            if (v9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9.startReusableNode();
            if (!v9.getInserting()) {
                v9.useNode();
            } else {
                v9.createNode(v8_1);
            }
            v9.disableReusing();
            int v8_2 = androidx.compose.runtime.Updater.constructor-impl(v9);
            androidx.compose.runtime.Updater.set-impl(v8_2, v3_14, v7_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v4_15, v7_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v5_7, v7_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v6_3, v7_3.getSetViewConfiguration());
            v9.enableReusing();
            v1_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
            v9.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskCard(v2_4, "执行异常", 1, com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt$TaskCardPreview$1$1.a, 0, " 截止", 0, v9, 200118, 80);
            com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskCard(v2_4, "待执行", 0, com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt$TaskCardPreview$1$2.a, 0, " 截止", 0, v9, 200118, 80);
            com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskCard(v2_4, "执行异常", 1, com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt$TaskCardPreview$1$3.a, 0, " 截止", 0, v9, 224694, 64);
            v9.endReplaceableGroup();
            v9.endNode();
            v9.endReplaceableGroup();
            v9.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_3 = v9.endRestartGroup();
        if (v1_3) {
            v1_3.updateScope(new com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt$TaskCardPreview$2(p17));
            return;
        } else {
            return;
        }
    }

    public static final void TaskTagCapsule(String p27, boolean p28, androidx.compose.runtime.Composer p29, int p30)
    {
        long v4_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "text");
        boolean v3_2 = p29.startRestartGroup(2099321358);
        if ((p30 & 14) != 0) {
            v4_0 = p30;
        } else {
            long v4_3;
            if (!v3_2.changed(p27)) {
                v4_3 = 2;
            } else {
                v4_3 = 4;
            }
            v4_0 = (p30 | v4_3);
        }
        if ((p30 & 112) == 0) {
            int v6_3;
            if (!v3_2.changed(p28)) {
                v6_3 = 16;
            } else {
                v6_3 = 32;
            }
            v4_0 |= v6_3;
        }
        if (((v4_0 & 91) == 18) && (v3_2.getSkipping())) {
            v3_2.skipToGroupEnd();
            boolean v21 = v3_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2099321358, v4_0, -1, "com.yunke.helper.ui.newMain.screen.TaskTagCapsule (TaskCardComponents.kt:234)");
            }
            long v9_2;
            int v6_8 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v8_1 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, v6_8.mg()), com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskTagShape);
            long v2_11 = com.yunke.helper.compose.theme.AppColors.a;
            if (!p28) {
                v9_2 = v2_11.x3();
            } else {
                v9_2 = v2_11.v3();
            }
            long v2_13 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(v8_1, v9_2, 0, 2, 0), v6_8.ng(), 0, 2, 0);
            long v5_7 = androidx.compose.ui.Alignment.Companion.getCenter();
            v3_2.startReplaceableGroup(733328855);
            long v5_8 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_7, 0, v3_2, 6);
            v3_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.text.font.FontWeight v7_13 = ((androidx.compose.ui.unit.Density) v3_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v9_6 = ((androidx.compose.ui.unit.LayoutDirection) v3_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) v3_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_3 = v11_2.getConstructor();
            long v2_14 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_13);
            if (v3_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_2.startReusableNode();
            if (!v3_2.getInserting()) {
                v3_2.useNode();
            } else {
                v3_2.createNode(v12_3);
            }
            androidx.compose.ui.text.font.FontWeight v7_1;
            v3_2.disableReusing();
            int v12_0 = androidx.compose.runtime.Updater.constructor-impl(v3_2);
            androidx.compose.runtime.Updater.set-impl(v12_0, v5_8, v11_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_0, v7_13, v11_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_0, v9_6, v11_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_0, v10_2, v11_2.getSetViewConfiguration());
            v3_2.enableReusing();
            v2_14.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_2)), v3_2, Integer.valueOf(0));
            v3_2.startReplaceableGroup(2058660585);
            long v2_1 = com.yunke.helper.compose.theme.AppColors.a;
            if (!p28) {
                v7_1 = v2_1.w3();
            } else {
                v7_1 = v2_1.u3();
            }
            v21 = v3_2;
            androidx.compose.material.TextKt.Text--4IGK_g(p27, 0, v7_1, v6_8.ug(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v21, ((v4_0 & 14) | 199680), 3072, 122834);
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
            v1_3.updateScope(new com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt$TaskTagCapsule$2(p27, p28, p30));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$TaskCardPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskCardPreview(p0, p1);
        return;
    }

    public static final androidx.compose.foundation.shape.RoundedCornerShape getTaskActionShape()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskActionShape;
    }

    public static final androidx.compose.foundation.shape.RoundedCornerShape getTaskBarShape()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskBarShape;
    }

    public static final androidx.compose.ui.graphics.Brush getTaskBrandBrush()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskBrandBrush;
    }

    public static final androidx.compose.foundation.shape.RoundedCornerShape getTaskCardShape()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskCardShape;
    }

    public static final androidx.compose.ui.graphics.Brush getTaskGlassCardBrush()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskGlassCardBrush;
    }

    public static final androidx.compose.ui.graphics.Brush getTaskNeedBtnBrush()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskNeedBtnBrush;
    }

    public static final androidx.compose.foundation.shape.RoundedCornerShape getTaskTagShape()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskTagShape;
    }

    public static final androidx.compose.ui.graphics.Brush getTaskTitleBrush()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskTitleBrush;
    }

    public static final androidx.compose.ui.graphics.Brush getTaskTodoBarBrush()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskTodoBarBrush;
    }
}
