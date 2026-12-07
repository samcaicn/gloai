package com.yunke.helper.compose.components;
public final class FunctionOperationPromptKt {

    public static final void FunctionOperationPrompt(String p30, androidx.compose.runtime.Composer p31, int p32)
    {
        int v3_0;
        String v0_0 = p30;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "message");
        long v2_6 = p31.startRestartGroup(324705362);
        if ((p32 & 14) != 0) {
            v3_0 = p32;
        } else {
            int v3_3;
            if (!v2_6.changed(p30)) {
                v3_3 = 2;
            } else {
                v3_3 = 4;
            }
            v3_0 = (p32 | v3_3);
        }
        if (((v3_0 & 11) == 2) && (v2_6.getSkipping())) {
            v2_6.skipToGroupEnd();
            com.yunke.helper.compose.components.FunctionOperationPromptKt$a v21_2 = v2_6;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(324705362, v3_0, -1, "com.yunke.helper.compose.components.FunctionOperationPrompt (FunctionOperationPrompt.kt:18)");
            }
            boolean v1_10 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
            long v4_5 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v27 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function3 v5_3 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v4_5, v27.ff(), 0, v27.ff(), 0, 10, 0);
            v2_6.startReplaceableGroup(-483455358);
            boolean v1_11 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v1_10, v2_6, 48);
            v2_6.startReplaceableGroup(-1323940314);
            int v6_12 = ((androidx.compose.ui.unit.Density) v2_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_5 = ((androidx.compose.ui.unit.LayoutDirection) v2_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_5 = ((androidx.compose.ui.platform.ViewConfiguration) v2_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v9_4 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_3 = v9_4.getConstructor();
            kotlin.jvm.functions.Function3 v5_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_3);
            if (v2_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_6.startReusableNode();
            if (!v2_6.getInserting()) {
                v2_6.useNode();
            } else {
                v2_6.createNode(v10_3);
            }
            v2_6.disableReusing();
            int v10_4 = androidx.compose.runtime.Updater.constructor-impl(v2_6);
            androidx.compose.runtime.Updater.set-impl(v10_4, v1_11, v9_4.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_4, v6_12, v9_4.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_4, v7_5, v9_4.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_4, v8_5, v9_4.getSetViewConfiguration());
            v2_6.enableReusing();
            v5_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_6)), v2_6, Integer.valueOf(0));
            v2_6.startReplaceableGroup(2058660585);
            boolean v1_4 = com.yunke.helper.compose.theme.AppColors.a;
            int v23_1 = v2_6;
            int v28 = v3_0;
            String v0_1 = v4_5;
            androidx.compose.material3.TextKt.Text--4IGK_g("操作提示", 0, v1_4.G3(), v27.xg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v23_1, 3462, 0, 131058);
            long v2_1 = v23_1;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_1, v27.Se()), v2_1, 6);
            v21_2 = v2_1;
            v0_0 = p30;
            androidx.compose.material3.TextKt.Text--4IGK_g(p30, 0, v1_4.L3(), v27.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_2, ((v28 & 14) | 3456), 0, 131058);
            v21_2.endReplaceableGroup();
            v21_2.endNode();
            v21_2.endReplaceableGroup();
            v21_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_7 = v21_2.endRestartGroup();
        if (v1_7) {
            v1_7.updateScope(new com.yunke.helper.compose.components.FunctionOperationPromptKt$a(v0_0, p32));
            return;
        } else {
            return;
        }
    }

    private static final void FunctionSmallEditPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-777516069);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-777516069, p4, -1, "com.yunke.helper.compose.components.FunctionSmallEditPreview (FunctionOperationPrompt.kt:29)");
            }
            com.yunke.helper.compose.components.FunctionOperationPromptKt.FunctionOperationPrompt("将微信首页未读消息标记为已读状态。", v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.compose.components.FunctionOperationPromptKt$b(p4));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$FunctionSmallEditPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.FunctionOperationPromptKt.FunctionSmallEditPreview(p0, p1);
        return;
    }
}
