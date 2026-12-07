package com.yunke.helper.compose.components;
public final class FunctionFirstKt {

    public static final void FunctionFirst(boolean p34, String p35, kotlin.jvm.functions.Function1 p36, androidx.compose.ui.Modifier p37, androidx.compose.runtime.Composer p38, int p39, int p40)
    {
        androidx.compose.runtime.ScopeUpdateScope v2_9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "titleText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "onCheckedChange");
        androidx.compose.ui.Modifier v4_0 = p38.startRestartGroup(-2117621794);
        if ((p40 & 1) == 0) {
            if ((p39 & 14) != 0) {
                v2_9 = p39;
            } else {
                androidx.compose.runtime.ScopeUpdateScope v2_14;
                if (!v4_0.changed(p34)) {
                    v2_14 = 2;
                } else {
                    v2_14 = 4;
                }
                v2_9 = (v2_14 | p39);
            }
        } else {
            v2_9 = (p39 | 6);
        }
        if ((p40 & 2) == 0) {
            if ((p39 & 112) == 0) {
                int v3_6;
                if (!v4_0.changed(p35)) {
                    v3_6 = 16;
                } else {
                    v3_6 = 32;
                }
                v2_9 |= v3_6;
            }
        } else {
            v2_9 |= 48;
        }
        if ((p40 & 4) == 0) {
            if ((p39 & 896) == 0) {
                int v3_10;
                if (!v4_0.changedInstance(p36)) {
                    v3_10 = 128;
                } else {
                    v3_10 = 256;
                }
                v2_9 |= v3_10;
            }
        } else {
            v2_9 |= 384;
        }
        int v10 = v2_9;
        if (((v10 & 731) == 146) && (v4_0.getSkipping())) {
            v4_0.skipToGroupEnd();
            androidx.compose.ui.Modifier v11 = p37;
        } else {
            if ((p40 & 8) == 0) {
                v11 = p37;
            } else {
                v11 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2117621794, v10, -1, "com.yunke.helper.compose.components.FunctionFirst (FunctionFirst.kt:16)");
            }
            androidx.compose.ui.Modifier$Companion v13 = androidx.compose.ui.Modifier.Companion;
            boolean v0_12 = com.yunke.helper.compose.theme.ModifierExtensions.a.a(v13, com.yunke.helper.compose.theme.ViewStyles.a.a());
            androidx.compose.runtime.ScopeUpdateScope v2_25 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v4_0.startReplaceableGroup(693286680);
            androidx.compose.runtime.ScopeUpdateScope v2_27 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v2_25, v4_0, 48);
            v4_0.startReplaceableGroup(-1323940314);
            int v3_19 = ((androidx.compose.ui.unit.Density) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v5_6 = ((androidx.compose.ui.unit.LayoutDirection) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v6_1 = ((androidx.compose.ui.platform.ViewConfiguration) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.foundation.layout.RowScopeInstance v12_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_0 = v12_0.getConstructor();
            boolean v0_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_12);
            if (v4_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_0.startReusableNode();
            if (!v4_0.getInserting()) {
                v4_0.useNode();
            } else {
                v4_0.createNode(v14_0);
            }
            v4_0.disableReusing();
            int v14_1 = androidx.compose.runtime.Updater.constructor-impl(v4_0);
            androidx.compose.runtime.Updater.set-impl(v14_1, v2_27, v12_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_1, v3_19, v12_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_1, v5_6, v12_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_1, v6_1, v12_0.getSetViewConfiguration());
            v4_0.enableReusing();
            v0_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_0)), v4_0, Integer.valueOf(0));
            v4_0.startReplaceableGroup(2058660585);
            int v18 = (v10 >> 3);
            com.yunke.helper.compose.components.Texts.a.a(p35, 0, 0, v4_0, ((v18 & 14) | 3072), 6);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v13, 1065353216, 0, 2, 0), v4_0, 0);
            androidx.compose.ui.Modifier v6_3 = v4_0;
            com.yunke.helper.compose.components.Switch.a.a(p34, p36, 0, 1, new com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle(0, 0, 0, 0, 0, 0, 0, 0, 255, 0), v6_3, ((199680 | (v10 & 14)) | (v18 & 112)), 4);
            v4_0 = v6_3;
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
            v7_2.updateScope(new com.yunke.helper.compose.components.FunctionFirstKt$a(p34, p35, p36, v11, p39, p40));
            return;
        } else {
            return;
        }
    }

    public static final void FunctionFirstPreview(androidx.compose.runtime.Composer p8, int p9)
    {
        androidx.compose.runtime.Composer v5 = p8.startRestartGroup(-814279145);
        if ((p9 == 0) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-814279145, p9, -1, "com.yunke.helper.compose.components.FunctionFirstPreview (FunctionFirst.kt:43)");
            }
            v5.startReplaceableGroup(-492369756);
            boolean v8_3 = v5.rememberedValue();
            Object v0_1 = androidx.compose.runtime.Composer.Companion;
            if (v8_3 == v0_1.getEmpty()) {
                v8_3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
                v5.updateRememberedValue(v8_3);
            }
            v5.endReplaceableGroup();
            boolean v8_5 = ((androidx.compose.runtime.MutableState) v8_3);
            boolean v1_3 = com.yunke.helper.compose.components.FunctionFirstKt.FunctionFirstPreview$lambda$2(v8_5);
            v5.startReplaceableGroup(1157296644);
            String v2_2 = v5.changed(v8_5);
            kotlin.jvm.functions.Function1 v3_0 = v5.rememberedValue();
            if ((v2_2 != null) || (v3_0 == v0_1.getEmpty())) {
                v3_0 = new com.yunke.helper.compose.components.FunctionFirstKt$b(v8_5);
                v5.updateRememberedValue(v3_0);
            }
            v5.endReplaceableGroup();
            com.yunke.helper.compose.components.FunctionFirstKt.FunctionFirst(v1_3, "先发送图片视频", ((kotlin.jvm.functions.Function1) v3_0), 0, v5, 48, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v8_8 = v5.endRestartGroup();
        if (v8_8) {
            v8_8.updateScope(new com.yunke.helper.compose.components.FunctionFirstKt$c(p9));
            return;
        } else {
            return;
        }
    }

    private static final boolean FunctionFirstPreview$lambda$2(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void FunctionFirstPreview$lambda$3(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    public static final synthetic void access$FunctionFirstPreview$lambda$3(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.compose.components.FunctionFirstKt.FunctionFirstPreview$lambda$3(p0, p1);
        return;
    }
}
